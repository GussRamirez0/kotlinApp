package com.example.clase7

import android.content.Context
import android.util.Patterns

<<<<<<< HEAD
=======
<<<<<<< HEAD
>>>>>>> 0c90454 (Proyecto Completo)
fun validateEmail (value: String, context: Context): Pair<Boolean, String> {
    return when {
        value.isEmpty() -> Pair(false, context.getString(R.string.login_screen_validation_email_empty))
        !Patterns.EMAIL_ADDRESS.matcher(value).matches() -> Pair(false, context.getString(R.string.login_screen_validation_email_invalid))
        else -> Pair(true, "")
<<<<<<< HEAD
=======
=======
fun validateEmail(value: String, context: Context): Pair<Boolean, String> {
    return when {
        value.isEmpty() -> false to context.getString(R.string.login_screen_validation_email_empty)
        !Patterns.EMAIL_ADDRESS.matcher(value).matches() ->
            false to context.getString(R.string.login_screen_validation_email_invalid)
        else -> true to ""
>>>>>>> 83d1632 (Proyecto Completo)
>>>>>>> 0c90454 (Proyecto Completo)
    }
}

fun validatePassword(value: String, context: Context): Pair<Boolean, String> {
    return when {
<<<<<<< HEAD
=======
<<<<<<< HEAD
>>>>>>> 0c90454 (Proyecto Completo)
        value.isEmpty() -> Pair(false, context.getString(R.string.login_screen_validation_password_empty))
        value.length < 6 -> Pair(false, context.getString(R.string.login_screen_validation_password_invalid))
        else -> Pair(true, "")
    }
<<<<<<< HEAD
}
=======
}
=======
        value.isEmpty() -> false to context.getString(R.string.login_screen_validation_password_empty)
        value.length < 6 -> false to context.getString(R.string.login_screen_validation_password_invalid)
        else -> true to ""
    }
}
>>>>>>> 83d1632 (Proyecto Completo)
>>>>>>> 0c90454 (Proyecto Completo)
