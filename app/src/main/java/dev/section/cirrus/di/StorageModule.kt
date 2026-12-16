package dev.section.cirrus.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.core.DataStoreFactory
import androidx.datastore.dataStoreFile
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStoreFile
import androidx.room.Room
import com.google.crypto.tink.Aead
import com.google.crypto.tink.KeyTemplates
import com.google.crypto.tink.RegistryConfiguration
import com.google.crypto.tink.aead.AeadConfig
import com.google.crypto.tink.integration.android.AndroidKeysetManager
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import dev.section.cirrus.data.local.CirrusDatabase
import dev.section.cirrus.data.local.dao.ForecastCacheDao
import dev.section.cirrus.data.local.secure.ApiKeyData
import dev.section.cirrus.data.local.secure.encryptedApiKeySerializer
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object StorageModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): CirrusDatabase =
        Room.databaseBuilder(context, CirrusDatabase::class.java, "cirrus.db").build()

    @Provides
    fun provideForecastCacheDao(database: CirrusDatabase): ForecastCacheDao =
        database.forecastCacheDao()

    @Provides
    @Singleton
    fun provideDataStore(@ApplicationContext context: Context): DataStore<Preferences> =
        PreferenceDataStoreFactory.create { context.preferencesDataStoreFile("settings") }

    @Provides
    @Singleton
    fun provideAead(@ApplicationContext context: Context): Aead {
        AeadConfig.register()
        return AndroidKeysetManager.Builder()
            .withSharedPref(context, "cirrus_keyset", "cirrus_keyset_prefs")
            .withKeyTemplate(KeyTemplates.get("AES256_GCM"))
            .withMasterKeyUri("android-keystore://cirrus_master_key")
            .build()
            .keysetHandle
            .getPrimitive(RegistryConfiguration.get(), Aead::class.java)
    }

    @Provides
    @Singleton
    fun provideApiKeyStore(
        @ApplicationContext context: Context,
        aead: Aead
    ): DataStore<ApiKeyData> =
        DataStoreFactory.create(
            serializer = encryptedApiKeySerializer(aead),
            produceFile = { context.dataStoreFile("api_key.pb") },
        )
}
