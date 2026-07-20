package dev.ketoy.hoichoi.data

import java.util.concurrent.atomic.AtomicBoolean

/**
 * Mock auth / subscription state — TVMaze has no accounts or payments, so the
 * login (OTP) and subscribe flows are faked locally. Any OTP "works"; subscribing
 * just flips a flag. Backed by atomics so capability lambdas can read/write it
 * from any thread.
 */
class MockSessionStore {
    private val loggedIn = AtomicBoolean(false)
    private val subscribed = AtomicBoolean(false)

    val isLoggedIn: Boolean get() = loggedIn.get()
    val isSubscribed: Boolean get() = subscribed.get()

    fun login() {
        loggedIn.set(true)
    }

    fun logout() {
        loggedIn.set(false)
        subscribed.set(false)
    }

    fun subscribe() {
        subscribed.set(true)
    }
}
