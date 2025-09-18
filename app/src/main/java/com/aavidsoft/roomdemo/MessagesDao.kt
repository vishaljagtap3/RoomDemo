package com.aavidsoft.roomdemo

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface MessagesDao {

    @Query("select * from messages")
    fun fetchMessages() : List<Message>

    @Insert
    fun addMessage(message: Message)
}