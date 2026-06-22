package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class RegisterActivity : AppCompatActivity() {

    private lateinit var nameField: EditText
    private lateinit var emailField: EditText
    private lateinit var passwordField: EditText

    private lateinit var dbHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_register)

        dbHelper = DatabaseHelper(this)
        setupInsets()
        initViews()
    }

    private fun setupInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.register_main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun initViews() {
        nameField = findViewById(R.id.etFullName)
        emailField = findViewById(R.id.etRegEmail)
        passwordField = findViewById(R.id.etRegPassword)

        findViewById<Button>(R.id.btnRegister).setOnClickListener {
            if (validateInputs()) {
                handleSignUp()
            }
        }

        findViewById<TextView>(R.id.tvLogin).setOnClickListener {
            startActivity(LoginActivity::class.java, shouldFinish = true)
        }

        findViewById<Button>(R.id.btnGoogleRegister).setOnClickListener {
            toast("Google Sign-Up integration required")
        }

        findViewById<Button>(R.id.btnIcloudRegister).setOnClickListener {
            toast("iCloud Sign-Up integration required")
        }
    }

    private fun validateInputs(): Boolean {
        var isValid = true
        val name = nameField.text.toString().trim()
        val email = emailField.text.toString().trim()
        val pass = passwordField.text.toString().trim()

        val tilName = findViewById<com.google.android.material.textfield.TextInputLayout>(R.id.tilFullName)
        val tilEmail = findViewById<com.google.android.material.textfield.TextInputLayout>(R.id.tilRegEmail)
        val tilPass = findViewById<com.google.android.material.textfield.TextInputLayout>(R.id.tilRegPassword)

        if (name.isEmpty()) {
            tilName.error = "Name is required"
            isValid = false
        } else {
            tilName.error = null
        }

        if (email.isEmpty() || !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            tilEmail.error = "Valid email is required"
            isValid = false
        } else {
            tilEmail.error = null
        }

        if (pass.length < 6) {
            tilPass.error = "Password must be at least 6 characters"
            isValid = false
        } else {
            tilPass.error = null
        }

        return isValid
    }

    private fun handleSignUp() {
        val name = nameField.text.toString().trim()
        val email = emailField.text.toString().trim()
        val pass = passwordField.text.toString().trim()

        val success = dbHelper.addUser(name, email, pass)
        if (success) {
            toast(getString(R.string.toast_reg_success))
            startActivity(LoginActivity::class.java, shouldFinish = true)
        } else {
            toast("Email already registered or error occurred")
        }
    }
}