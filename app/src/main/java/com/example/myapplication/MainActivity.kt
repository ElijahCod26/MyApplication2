package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val userEmail = intent.getStringExtra("USER_EMAIL") ?: ""
        if (userEmail.isNotEmpty()) {
            val dbHelper = DatabaseHelper(this)
            val name = dbHelper.getUserName(userEmail)
            findViewById<TextView>(R.id.tvWelcome).text = "Hello, $name!"
        }

        findViewById<Button>(R.id.btnViewUsers).setOnClickListener {
            startActivity(UserListActivity::class.java)
        }

        findViewById<Button>(R.id.btnLogout).setOnClickListener {
            startActivity(LoginActivity::class.java, shouldFinish = true)
        }

        findViewById<Button>(R.id.btnDeleteAccount).setOnClickListener {
            showDeleteConfirmation(userEmail)
        }
    }

    private fun showDeleteConfirmation(email: String) {
        androidx.appcompat.app.AlertDialog.Builder(this)
            .setTitle("Delete Account")
            .setMessage("Are you sure you want to delete your account? This action cannot be undone.")
            .setPositiveButton("Delete") { _, _ ->
                val dbHelper = DatabaseHelper(this)
                if (dbHelper.deleteUser(email)) {
                    toast("Account deleted successfully")
                    startActivity(RegisterActivity::class.java, shouldFinish = true)
                } else {
                    toast("Error deleting account")
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
}