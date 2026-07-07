package com.aslan.shawarmadelviry.conf

import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Component

@Component
class AuthUtils(
    private val passwordEncoder: PasswordEncoder
) {
    fun encodePassword(rawPassword: String) = passwordEncoder.encode(rawPassword)

    fun authenticate(rawPawword: String, encodePassword: String)
        = passwordEncoder.matches(rawPawword, encodePassword)
}