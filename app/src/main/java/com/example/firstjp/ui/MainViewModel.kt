package com.example.firstjp.ui

import android.content.Context
import android.preference.PreferenceDataStore
import androidx.compose.runtime.collectAsState
import androidx.datastore.core.DataStore
import androidx.datastore.dataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainViewModel : ViewModel() {
    val Context.dataStore: DataStore<Preferences> by preferencesDataStore(DATA_STORE)
    val keyUiMode = booleanPreferencesKey(KEY_UI_MODE)

    fun changeUiMode(context: Context, isDarkMode: Boolean) {
        viewModelScope.launch {
            context.dataStore.edit { pref ->
                pref[keyUiMode] = isDarkMode
            }
        }
    }

    fun readDataStore(context: Context) = context.dataStore.data

    companion object {
        const val DATA_STORE = "STORE_PREF"
        const val KEY_UI_MODE = "KEY_UI_MODE"
    }
}