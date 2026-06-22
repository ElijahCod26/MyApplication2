package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ForgotPasswordActivity : AppCompatActivity() {

    private lateinit var emailField: EditText
    private lateinit var newPasswordField: EditText
    private lateinit var dbHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_forgot_password)

        dbHelper = DatabaseHelper(this)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.forgot_main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        emailField = findViewById(R.id.etForgotEmail)
        newPasswordField = findViewById(R.id.etNewPassword)

        findViewById<Button>(R.id.btnResetPassword).setOnClickListener {
            handleReset()
        }

        findViewById<Button>(R.id.btnCancel).setOnClickListener {
            finish()
        }
    }

    private fun handleReset() {
        val email = emailField.text.toString().trim()
        val newPass = newPasswordField.text.toString().trim()

        if (email.isEmpty() || newPass.isEmpty()) {
            toast(getString(R.string.error_empty_fields))
            return
        }

        if (dbHelper.updatePassword(email, newPass)) {
            toast("Password updated successfully")
            finish()
        } else {
            toast("Email not found")
        }
    }
}