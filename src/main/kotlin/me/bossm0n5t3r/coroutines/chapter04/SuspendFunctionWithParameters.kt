package me.bossm0n5t3r.coroutines.chapter04

import java.util.concurrent.Executors
import java.util.concurrent.TimeUnit
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext
import kotlin.coroutines.resume

fun printUser(token: String, continuation: Continuation<Unit>): Any =
    PrintUserContinuation(continuation, token).run()

class PrintUserContinuation(val completion: Continuation<Unit>, val token: String) :
    Continuation<String> {
    override val context: CoroutineContext
        get() = completion.context

    var label = 0
    var result: Result<String>? = null
    var userId: String? = null

    override fun resumeWith(result: Result<String>) {
        this.result = result
        val res =
            try {
                val r = run()
                if (r == COROUTINE_SUSPENDED) return
                Result.success(r as Unit)
            } catch (e: Throwable) {
                Result.failure(e)
            }
        completion.resumeWith(res)
    }

    fun run(): Any {
        var result: Result<Any>? = this.result
        var userId: String? = this.userId
        val userName: String

        if (label == 0) {
            println("Before")
            label = 1
            val res = getUserId(token, this)
            if (res == COROUTINE_SUSPENDED) {
                return COROUTINE_SUSPENDED
            }
            result = Result.success(res)
        }
        if (label == 1) {
            userId = result!!.getOrThrow() as String
            println("Got userId: $userId")
            label = 2
            this.userId = userId
            val res = getUserName(userId, this)
            if (res == COROUTINE_SUSPENDED) {
                return COROUTINE_SUSPENDED
            }
            result = Result.success(res)
        }
        if (label == 2) {
            userName = result!!.getOrThrow() as String
            println(User(userId as String, userName))
            println("After")
            return Unit
        }
        error("Impossible")
    }
}

fun main() {
    toStart()
}

private val executor = Executors.newSingleThreadScheduledExecutor {
    Thread(it, "scheduler").apply { isDaemon = true }
}

data class User(val id: String, val name: String)

class ApiException : Throwable("Fake API exception")

fun getUserId(token: String, continuation: Continuation<String>): Any {
    executor.schedule({ continuation.resume("SomeId") }, 1000, TimeUnit.MILLISECONDS)
    return COROUTINE_SUSPENDED
}

fun getUserName(userId: String, continuation: Continuation<String>): Any {
    executor.schedule(
        {
            continuation.resume("SomeName")
            //        continuation.resumeWithException(ApiException)
        },
        1000,
        TimeUnit.MILLISECONDS,
    )
    return COROUTINE_SUSPENDED
}

fun toStart() {
    val emptyContinuation =
        object : Continuation<Unit> {
            override val context: CoroutineContext = EmptyCoroutineContext

            override fun resumeWith(result: Result<Unit>) {
                if (result.isFailure) {
                    result.exceptionOrNull()?.printStackTrace()
                }
            }
        }
    printUser("SomeToken", emptyContinuation)
    Thread.sleep(3000)
    // Needed to prevent the function from finishing immediately.
}

private fun Result<*>.throwOnFailure() {
    if (isFailure) throw exceptionOrNull()!!
}

private val COROUTINE_SUSPENDED = Any()
