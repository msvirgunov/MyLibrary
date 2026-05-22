package com.example.mylibrary.data.local

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.mylibrary.data.local.AppDatabase // Перевірте назву вашого класу бази даних

object DatabaseProvider {
    @Volatile
    private var INSTANCE: AppDatabase? = null

    fun getDatabase(context: Context): AppDatabase {
        // Якщо екземпляр вже створено — повертаємо його, якщо ні — створюємо асинхронно
        return INSTANCE ?: synchronized(this) {
            val instance = Room.databaseBuilder(
                context.applicationContext,
                AppDatabase::class.java,
                "my_library_database" // Назва файлу бази даних
            )
                // Милиця на випадок, якщо ви змінили структуру бази (Entity), але не змінили версію схеми
                .fallbackToDestructiveMigration()
                .build()

            INSTANCE = instance
            instance
        }
    }
}