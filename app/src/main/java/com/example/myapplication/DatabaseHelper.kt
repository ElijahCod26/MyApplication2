package com.example.myapplication

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "UserApp.db"
        private const val DATABASE_VERSION = 1
        
        private const val TABLE_USERS = "users"
        private const val COL_ID = "id"
        private const val COL_NAME = "name"
        private const val COL_EMAIL = "email"
        private const val COL_PASSWORD = "password"
    }

    override fun onCreate(db: SQLiteDatabase?) {
        val createTable = ("CREATE TABLE $TABLE_USERS (" +
                "$COL_ID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "$COL_NAME TEXT, " +
                "$COL_EMAIL TEXT UNIQUE, " +
                "$COL_PASSWORD TEXT)")
        db?.execSQL(createTable)
    }

    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        db?.execSQL("DROP TABLE IF EXISTS $TABLE_USERS")
        onCreate(db)
    }

    fun addUser(name: String, email: String, pass: String): Boolean {
        val db = this.writableDatabase
        val hashedPassword = SecurityUtils.hashPassword(pass)
        val values = ContentValues().apply {
            put(COL_NAME, name)
            put(COL_EMAIL, email)
            put(COL_PASSWORD, hashedPassword)
        }
        val result = db.insert(TABLE_USERS, null, values)
        return result != -1L
    }

    fun checkUser(email: String, pass: String): Boolean {
        val db = this.readableDatabase
        val hashedPassword = SecurityUtils.hashPassword(pass)
        val query = "SELECT * FROM $TABLE_USERS WHERE $COL_EMAIL = ? AND $COL_PASSWORD = ?"
        val cursor = db.rawQuery(query, arrayOf(email, hashedPassword))
        val exists = cursor.count > 0
        cursor.close()
        return exists
    }

    fun getUserName(email: String): String {
        val db = this.readableDatabase
        val query = "SELECT $COL_NAME FROM $TABLE_USERS WHERE $COL_EMAIL = ?"
        val cursor = db.rawQuery(query, arrayOf(email))
        var name = "User"
        if (cursor.moveToFirst()) {
            name = cursor.getString(0)
        }
        cursor.close()
        return name
    }

    fun getAllUsers(): String {
        val db = this.readableDatabase
        val cursor = db.rawQuery("SELECT * FROM $TABLE_USERS", null)
        val sb = StringBuilder()
        
        if (cursor.moveToFirst()) {
            do {
                val id = cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID))
                val name = cursor.getString(cursor.getColumnIndexOrThrow(COL_NAME))
                val email = cursor.getString(cursor.getColumnIndexOrThrow(COL_EMAIL))
                sb.append("ID: $id\nName: $name\nEmail: $email\n\n")
            } while (cursor.moveToNext())
        }
        cursor.close()
        return if (sb.isEmpty()) "No users registered yet." else sb.toString()
    }

    fun deleteUser(email: String): Boolean {
        val db = this.writableDatabase
        val result = db.delete(TABLE_USERS, "$COL_EMAIL = ?", arrayOf(email))
        return result > 0
    }

    fun deleteAllUsers() {
        val db = this.writableDatabase
        db.delete(TABLE_USERS, null, null)
    }

    fun updatePassword(email: String, newPass: String): Boolean {
        val db = this.writableDatabase
        val hashedPassword = SecurityUtils.hashPassword(newPass)
        val values = ContentValues().apply {
            put(COL_PASSWORD, hashedPassword)
        }
        val result = db.update(TABLE_USERS, values, "$COL_EMAIL = ?", arrayOf(email))
        return result > 0
    }
}