package com.amit.contactapproomdemo.features.home.presentation

import com.amit.contactapproomdemo.core.database.entity.ContactEntity

sealed interface HomeEvent {
    object SaveContact : HomeEvent
    data class SetFirstName(val firstName: String): HomeEvent
    data class SetLastName(val lastName: String) : HomeEvent
    data class SetPhoneNumber(val phoneNumber: String): HomeEvent
    data class SortContacts(val sortType: SortType): HomeEvent
    data class DeleteContact(val contact: ContactEntity): HomeEvent
    object ShowDialog: HomeEvent
    object HideDialog: HomeEvent
}

