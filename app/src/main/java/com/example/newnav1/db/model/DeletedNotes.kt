package com.example.newnav1.db.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.newnav1.db.DbHandler

@Entity(tableName = DbHandler.DELETED_NOTES_TABLE)
data class DeletedNotes(
    @PrimaryKey(autoGenerate = false) var id: Int,
    @ColumnInfo var title: String,
    @ColumnInfo var description: String
)
