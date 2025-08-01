package com.amit.contactapproomdemo.features.home.presentation

import com.amit.contactapproomdemo.core.database.entity.ContactEntity

data class HomeState(
    val contactList:List<ContactEntity> = emptyList<ContactEntity>(),
    val firstName: String = "",
    val lastname: String = "",
    val phoneNumber: String = "",
    val isSaving: Boolean = false,
    val isAddingContact: Boolean = false,
    val sortType: SortType = SortType.FIRST_NAME
)

enum class SortType{
    FIRST_NAME,
    LAST_NAME,
    PHONE
}