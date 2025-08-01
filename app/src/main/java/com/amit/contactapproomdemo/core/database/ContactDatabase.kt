package com.amit.contactapproomdemo.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.amit.contactapproomdemo.core.database.entity.ContactEntity

@Database(
    entities = [ContactEntity::class],
    version = 1,
)
abstract class ContactDatabase: RoomDatabase() {
    //Define all Dao
    abstract val contactDao: ContactDao
}