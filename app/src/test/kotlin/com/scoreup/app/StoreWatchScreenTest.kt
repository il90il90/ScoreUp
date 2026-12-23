package com.scoreup.app

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.google.common.truth.Truth.assertThat
import com.scoreup.app.ui.settings.SettingsScreen
import com.scoreup.app.ui.watch.StoreWatchScreen
import com.scoreup.app.data.SettingsState
import com.scoreup.shared.WearSync
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config

/** What the Google Play build shows instead of the watch installer and the self-update button. */
@RunWith(AndroidJUnit4::class)
@Config(sdk = [34], qualifiers = "w411dp-h891dp-port")
class StoreWatchScreenTest {
    @get:Rule val rule = createComposeRule()

    @Test fun pointsToGooglePlayAndHasNoInstaller() {
        var syncs = 0
        rule.setContent { StoreWatchScreen(emptyList(), WearSync.Diagnostics(), onSyncNow = { syncs++ }, onBack = {}) }
        rule.onNodeWithTag("store_watch").assertIsDisplayed()
        rule.onNodeWithTag("wiz_step_1").assertDoesNotExist()
        rule.onNodeWithTag("install_button").assertDoesNotExist()
        rule.onNodeWithTag("sync_now").performClick()
        assertThat(syncs).isEqualTo(1)
    }

    @Test fun settingsHideTheUpdateButtonWhenPlayUpdatesTheApp() {
        rule.setContent { SettingsScreen(SettingsState(), onBack = {}, onCheckUpdates = null) {} }
        rule.onNodeWithTag("version").assertExists()
        rule.onNodeWithTag("check_updates").assertDoesNotExist()
    }
}
