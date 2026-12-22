package com.scoreup.wear

import android.Manifest
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.rule.GrantPermissionRule
import com.scoreup.shared.ScoreRuntime
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/** Runs on a Wear OS emulator: launches the real activity and scores with the big buttons. */
@RunWith(AndroidJUnit4::class)
class WearE2ETest {
    // Granted before the activity starts: the first-launch heart-rate prompt would cover the app and leave nothing to test.
    @get:Rule(order = 0) val heartRate: GrantPermissionRule = GrantPermissionRule.grant(Manifest.permission.BODY_SENSORS)
    @get:Rule(order = 1) val rule = createAndroidComposeRule<MainActivity>()

    @Before fun fresh() { rule.runOnUiThread { ScoreRuntime.get().engine.resetMatch() }; rule.waitForIdle() }

    @Test fun scoreBothTeamsAndUndo() {
        rule.onNodeWithTag("watch_home").performClick()
        rule.onNodeWithTag("watch_away").performClick()
        rule.waitForIdle()
        rule.onNodeWithTag("watch_score_home", useUnmergedTree = true).assertTextEquals("1")
        rule.onNodeWithTag("watch_score_away", useUnmergedTree = true).assertTextEquals("1")
        rule.onNodeWithTag("watch_undo").performClick()
        rule.waitForIdle()
        rule.onNodeWithTag("watch_score_away", useUnmergedTree = true).assertTextEquals("0")
    }
}
