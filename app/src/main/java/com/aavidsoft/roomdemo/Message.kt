package com.aavidsoft.roomdemo

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "messages")
class Message(
    @PrimaryKey
    val id : Int,
    val body : String,
    @ColumnInfo(name = "is_read")
    var isRead : Boolean
)