package com.jcoding.kwatch.core.util

import java.util.regex.Pattern

fun isValidEmail(email: String): Boolean {
    return email.isNotEmpty() && Pattern.compile(Constant.EMAIL_REGEX).matcher(email).matches()
}

fun isValidPassword(password: String): Boolean {
    return password.isNotEmpty() && password.length >= 6
}