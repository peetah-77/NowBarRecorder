package com.now.bar.recorder.di

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStoreFile
import com.now.bar.recorder.data.settings.local.datastore.AppDataStore
import com.now.bar.recorder.data.settings.repository.AppSettingsRepositoryImpl
import com.now.bar.recorder.domain.settings.repository.AppSettingsRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

val settingsModule = module {
    single<CoroutineScope> {
        CoroutineScope(SupervisorJob() + Dispatchers.Default)
    }

    single<DataStore<Preferences>> {
        PreferenceDataStoreFactory.create(
            produceFile = {
                androidContext().preferencesDataStoreFile("app_settings")
            }
        )
    }

    singleOf(::AppDataStore)

    singleOf(::AppSettingsRepositoryImpl) { bind<AppSettingsRepository>() }

}
