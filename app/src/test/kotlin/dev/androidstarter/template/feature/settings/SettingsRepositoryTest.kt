package dev.androidstarter.template.feature.settings

import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

class SettingsRepositoryTest {
    @get:Rule
    val temp = TemporaryFolder()

    @Test
    fun defaultsToLightAndSavesChanges() = runBlocking {
        val scope = CoroutineScope(Dispatchers.IO + SupervisorJob())
        try {
            val store = PreferenceDataStoreFactory.create(scope = scope) { temp.root.resolve("test.preferences_pb") }
            val repository = SettingsRepository(store)

            assertNull(repository.darkTheme.first())
            repository.setDarkTheme(true)
            assertEquals(true, repository.darkTheme.first())
        } finally {
            scope.cancel()
        }
    }
}
