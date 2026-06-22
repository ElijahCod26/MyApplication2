package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class UserListActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_user_list)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val dbHelper = DatabaseHelper(this)
        val dataDisplay = findViewById<TextView>(R.id.tvUserListData)
        
        dataDisplay.text = dbHelper.getAllUsers()

        findViewById<Button>(R.id.btnClearDb).setOnClickListener {
            dbHelper.deleteAllUsers()
            dataDisplay.text = dbHelper.getAllUsers()
            toast("Database cleared")
        }

        findViewById<Button>(R.id.btnBack).setOnClickListener {
            finish()
        }
    }
}