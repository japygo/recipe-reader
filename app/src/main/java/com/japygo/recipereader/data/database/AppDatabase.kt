package com.japygo.recipereader.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.japygo.recipereader.data.dao.ContactDao
import com.japygo.recipereader.data.entity.ContactEntity

@Database(entities = [ContactEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun contactDao(): ContactDao
}