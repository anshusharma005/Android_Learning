package com.example.androidlearning.sqlite

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class NotesDbHelper(context: Context) :
    SQLiteOpenHelper(context.applicationContext, DB_NAME, null, DB_VERSION) {

    override fun onCreate(db: SQLiteDatabase?) {
        db?.execSQL(
            """
            CREATE TABLE $TABLE_NOTES (
                $COL_ID INTEGER PRIMARY KEY AUTOINCREMENT, 
                $COL_TITLE TEXT NOT NULL
            )
            """.trimIndent()
        )
    }

    override fun onUpgrade(
        db: SQLiteDatabase?, oldVersion: Int, newVersion: Int
    ) {
        db?.execSQL("DROP TABLE IF EXISTS $TABLE_NOTES")
        onCreate(db)
    }

    fun insertNote(title: String): Long {
        val contentValue = ContentValues().apply {
            put(COL_TITLE, title)
        }
        return writableDatabase.insert(TABLE_NOTES, null, contentValue)
    }

    fun deleteNote(id: Long): Int {
        return writableDatabase.delete(TABLE_NOTES, "$COL_ID = ?", arrayOf(id.toString()))
    }

    fun getAllNotes(): List<Pair<Long, String>> {
        val notes = mutableListOf<Pair<Long, String>>()
        val cursor = readableDatabase.query(
            TABLE_NOTES, arrayOf(COL_ID, COL_TITLE), null, null, null, null, "$COL_ID DESC"
        )
        cursor.use {
            val idIdx = it.getColumnIndexOrThrow(COL_ID)
            val titleIdx = it.getColumnIndexOrThrow(COL_TITLE)
            while (it.moveToNext()) {
                notes.add(it.getLong(idIdx) to it.getString(titleIdx))
            }
        }
        return notes
    }

    companion object {
        private const val DB_NAME = "app_learning_notes.db"
        private const val DB_VERSION = 1
        private const val TABLE_NOTES = "notes"
        private const val COL_ID = "id"
        private const val COL_TITLE = "title"
    }
}