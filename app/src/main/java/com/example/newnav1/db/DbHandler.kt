package com.example.newnav1.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.newnav1.db.dao.DeletedNotesDao
import com.example.newnav1.db.dao.NoteDao
import com.example.newnav1.db.model.DeletedNotes
import com.example.newnav1.db.model.Notes

@Database(
    entities = [Notes::class,DeletedNotes::class],
    version = DbHandler.DATABASE_VERSION
)
abstract class DbHandler:RoomDatabase() {

    abstract fun noteDao() : NoteDao
    abstract fun deleteNoteDao():DeletedNotesDao

    companion object{
        private const val DATABASE_NAME = "notesDatabase"
        const val DATABASE_VERSION = 3
        const val NOTE_TABLE = "NoteTable"
        const val DELETED_NOTES_TABLE ="DeletedNotesTable"
        private var instance :DbHandler?=null
        fun getDatabase(context:Context):DbHandler{
            if (instance==null){
                instance = Room.databaseBuilder(
                    name = DATABASE_NAME,
                    klass = DbHandler::class.java,
                    context = context
                )
                    .fallbackToDestructiveMigration()
                    .build()
            }
            return instance!!
        }
    }
}