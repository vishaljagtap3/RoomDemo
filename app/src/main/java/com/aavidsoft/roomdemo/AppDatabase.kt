package com.aavidsoft.roomdemo

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [User::class, Message::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UsersDao
    abstract fun messagesDao() : MessagesDao
}