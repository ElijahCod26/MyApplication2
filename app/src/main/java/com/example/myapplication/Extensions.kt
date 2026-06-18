package com.example.myapplication

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.widget.Toast

fun Context.startActivity(clazz: Class<*>, shouldFinish: Boolean = false) {
    val intent = Intent(this, clazz)
    startActivity(intent)
    if (shouldFinish && this is Activity) {
        finish()
    }
}

fun Context.toast(message: String) {
    Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
}