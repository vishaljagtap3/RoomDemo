package com.aavidsoft.roomdemo

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.room.Room

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val appDatabase = Room.databaseBuilder(
            this,
            AppDatabase::class.java,
            "my_db"
        ).allowMainThreadQueries()
            .build()


        val usersDao = appDatabase.userDao()
        val messagesDao = appDatabase.messagesDao()

        /*usersDao.insertAll(
            User(1, "x", "y"),
            User(2, "a", "b"),
            User(3, "c", "d")
        )*/

        var users = usersDao.getAll()
        for (user in users) {
            Log.e("tag", user.toString())
        }

        usersDao.delete(User(1, "x", "y"))

        users = usersDao.getAll()
        for (user in users) {
            Log.e("tag", user.toString())
        }
    }
}