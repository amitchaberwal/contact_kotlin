package com.amit.contactapproomdemo.core.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Upsert
import com.amit.contactapproomdemo.core.database.entity.ContactEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ContactDao {

    //upsert => Insert with replace data if id exists.
    @Upsert
    suspend fun insertContact(contact: ContactEntity)

    @Delete
    suspend fun deleteContact(contact: ContactEntity)

    @Query("SELECT * FROM contactentity ORDER BY firstName ASC")
    suspend fun getContactByFirstName(): Flow<List<ContactEntity>>

    @Query("SELECT * FROM contactentity ORDER BY lastName ASC")
    suspend fun getContactByLastName(): Flow<List<ContactEntity>>

    @Query("SELECT * FROM contactentity ORDER BY phoneNumber ASC")
    suspend fun getContactByPhoneNumber(): Flow<List<ContactEntity>>
}