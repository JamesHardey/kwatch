package com.jcoding.kwatch.screens.onboarding

import android.app.Application
import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import androidx.lifecycle.AndroidViewModel
import com.jcoding.kwatch.screens.OnboardingPreferences
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "onboarding_prefs")

//class OnBoardingViewModel(application: Application) : AndroidViewModel(application) {
//
//    val onboardingPreferencesFlow: Flow<OnboardingPreferences> = application.dataStore.data
//        .map { preferences ->
//            val isOnboardingComplete = preferences[PreferencesKeys.ONBOARDING_COMPLETE] ?: false
//            OnboardingPreferences(isOnboardingComplete)
//        }
//
//    suspend fun setOnboardingComplete() {
//        application.dataStore.edit {
//
//        }
//        application.dataStore.edit { preferences ->
//            preferences[PreferencesKeys.ONBOARDING_COMPLETE] = true
//        }
//    }
//}
//
//class PreferencesKeys {
//    companion object {
//        val ONBOARDING_COMPLETE: Preferences.Key<Boolean?>
//    }
//
//}
