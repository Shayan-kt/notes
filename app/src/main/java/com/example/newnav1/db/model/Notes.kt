package com.example.newnav1.db.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.newnav1.db.DbHandler

@Entity(
    tableName = DbHandler.NOTE_TABLE
)
data class Notes (
    @PrimaryKey(autoGenerate = true) val id : Int = 0,
    @ColumnInfo val title: String,
    @ColumnInfo val description : String
)