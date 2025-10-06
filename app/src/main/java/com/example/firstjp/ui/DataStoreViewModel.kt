package com.example.firstjp.ui

import android.content.Context
import android.util.Log

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.firstjp.Utils
import com.example.firstjp.data.model.ItemTodo
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DataStoreViewModel : ViewModel() {
    private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(TODO_STORE_SAVE)

    private val _listTodo = MutableStateFlow<List<ItemTodo>?>(null)
    val listTodo: StateFlow<List<ItemTodo>?> = _listTodo.asStateFlow()

    private val _isDarkMode = MutableStateFlow(false)
    val isDarkMode: StateFlow<Boolean> = _isDarkMode.asStateFlow()

    private val _notifyState = MutableStateFlow<String?>(null)
    val notifyState: StateFlow<String?> = _notifyState.asStateFlow()

    private val _isLoading = MutableStateFlow<Boolean>(true)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    fun setLoading(isLoading: Boolean) {
        _isLoading.value = isLoading
    }

    fun setDarkMode(context: Context, isDarkMode: Boolean) {
        viewModelScope.launch {
            context.dataStore.edit { pref ->
                pref[KEY_DARK_MODE] = isDarkMode
                _isDarkMode.value = isDarkMode
            }
        }
    }

    fun addItemTodo(itemTodo: ItemTodo) {
        if (_listTodo.value == null) {
            _listTodo.value = listOf(itemTodo)
            return
        }

        val lst = _listTodo.value!!.toMutableList()
        lst.add(itemTodo)
        _listTodo.value = lst
    }

    fun removeItemTodo(id: Int) {
        if (_listTodo.value == null) return
        val lst = mutableListOf<ItemTodo>()

        for (item in _listTodo.value!!) {
            if (item.id != id) {
                lst.add(item)
            }
        }

        _listTodo.value = lst
    }

    fun getListTodo(context: Context) {
        viewModelScope.launch {
            context.dataStore.edit { pref ->
                val data = pref[KEY_LIST_TODO]
                if (data != null) {
                    val lst = mutableListOf<ItemTodo>()
                    data.split(" ").forEach { item ->
                        try {
                            Utils.getItemTodoById(item.toInt())?.let { lst.add(it) }
                        } catch (_: NumberFormatException) {
                        } catch (_: Exception) {
                        }
                    }
                    delay(800)
                    setLoading(false)
                    _listTodo.value = lst
                }
            }
        }
    }

    fun saveListTodo(context: Context) {
        Log.d("SVU", "SAVE")
        if (_listTodo.value == null) return

        viewModelScope.launch {
            val concat = StringBuilder()
            for (item in _listTodo.value!!) {
                concat.append(item.id).append(" ")
            }
            context.dataStore.edit { pref ->
                pref[KEY_LIST_TODO] = concat.toString()
                _notifyState.value = "Save successfully!"
            }
        }
    }

    companion object {
        const val TODO_STORE_SAVE = "TODO_STORE_SAVE"
        val KEY_LIST_TODO = stringPreferencesKey("KEY_LIST_TODO")
        val KEY_DARK_MODE = booleanPreferencesKey("KEY_DARK_MODE")
    }
}