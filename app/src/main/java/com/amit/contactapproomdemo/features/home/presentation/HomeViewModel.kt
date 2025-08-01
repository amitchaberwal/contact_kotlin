package com.amit.contactapproomdemo.features.home.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.amit.contactapproomdemo.core.database.ContactDao
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val dao: ContactDao
) : ViewModel() {
    private val _sortType = MutableStateFlow<SortType>(SortType.FIRST_NAME)
    private val _state = MutableStateFlow<HomeState>(HomeState())

    fun onEvent(event: HomeEvent){
        when(event){
            is HomeEvent.DeleteContact -> {
                viewModelScope.launch {
                    dao.deleteContact(contact = event.contact)
                }
            }
            HomeEvent.HideDialog -> {
                _state.update { it.copy(isAddingContact = false) }
            }
            HomeEvent.SaveContact -> {

            }
            is HomeEvent.SetFirstName -> {
                _state.update { it.copy(firstName = event.firstName) }
            }
            is HomeEvent.SetLastName -> {
                _state.update { it.copy(lastname = event.lastName) }
            }
            is HomeEvent.SetPhoneNumber -> {
                _state.update { it.copy(phoneNumber = event.phoneNumber) }
            }
            HomeEvent.ShowDialog -> {
                _state.update { it.copy(isAddingContact = true) }
            }
            is HomeEvent.SortContacts -> {
                _sortType.value = event.sortType
            }
        }
    }
}