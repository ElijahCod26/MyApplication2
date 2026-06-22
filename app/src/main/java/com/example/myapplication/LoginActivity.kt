package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class LoginActivity : AppCompatActivity() {

    private lateinit var emailField: EditText
    private lateinit var passwordField: EditText

    private lateinit var dbHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setupWindow()
        setContentView(R.layout.activity_login)
        
        dbHelper = DatabaseHelper(this)
        initViews()
    }

    private fun setupWindow() {
        enableEdgeToEdge()
    }

    private fun initViews() {
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.login_main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        emailField = findViewById(R.id.etEmail)
        passwordField = findViewById(R.id.etPassword)

        findViewById<Button>(R.id.btnLogin).setOnClickListener {
            if (validateInputs()) {
                handleLogin()
            }
        }

        findViewById<TextView>(R.id.tvRegister).setOnClickListener {
            startActivity(RegisterActivity::class.java, shouldFinish = true)
        }

        findViewById<TextView>(R.id.tvForgotPassword).setOnClickListener {
            startActivity(ForgotPasswordActivity::class.java)
        }

        findViewById<Button>(R.id.btnGoogleLogin).setOnClickListener {
            toast("Google Sign-In integration required (Firebase/OAuth)")
        }

        findViewById<Button>(R.id.btnIcloudLogin).setOnClickListener {
            toast("iCloud Sign-In integration required (Apple Developer)")
        }
    }

    private fun validateInputs(): Boolean {
        var isValid = true
        val email = emailField.text.toString().trim()
        val pass = passwordField.text.toString().trim()

        val tilEmail = findViewById<com.google.android.material.textfield.TextInputLayout>(R.id.tilEmail)
        val tilPass = findViewById<com.google.android.material.textfield.TextInputLayout>(R.id.tilPassword)

        if (email.isEmpty() || !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            tilEmail.error = "Valid email is required"
            isValid = false
        } else {
            tilEmail.error = null
        }

        if (pass.isEmpty()) {
            tilPass.error = "Password is required"
            isValid = false
        } else {
            tilPass.error = null
        }

        return isValid
    }

    private fun handleLogin() {
        val email = emailField.text.toString().trim()
        val pass = passwordField.text.toString().trim()

        if (dbHelper.checkUser(email, pass)) {
            val intent = android.content.Intent(this, MainActivity::class.java)
            intent.putExtra("USER_EMAIL", email)
            startActivity(intent)
            finish()
        } else {
            toast("Invalid email or password")
        }
    }
}