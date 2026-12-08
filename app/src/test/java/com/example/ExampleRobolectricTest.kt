package com.example

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.aistudio.skoolzzhs.shared.data.DocumentPerspectiveHelper
import com.example.data.local.CeFolderEntity
import com.example.data.local.SkoolzzDatabase
import com.example.kiosk.DeviceConfigurationManager
import com.example.kiosk.TabletOperatingMode
import com.example.kiosk.TabletStateManager
import com.example.ui.PokeballStealthState
import com.example.ui.components.PokeballStealthOverlay
import com.example.ui.screens.FachbuchCatalog
import com.example.ui.screens.OnboardingSetupOverlay
import com.example.ui.theme.SkoolzzTheme
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun `read string from context`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("\$koolZZ HS", appName)
    }

    @Test
    fun `room database starts empty with zero CEs and created folder assigns chapter to fachbuch`() =
        runBlocking {
            val context = ApplicationProvider.getApplicationContext<Context>()
            val db = Room.inMemoryDatabaseBuilder(context, SkoolzzDatabase::class.java)
                .allowMainThreadQueries()
                .build()
            try {
                assertTrue(db.ceFolderDao().observeAllFolders().first().isEmpty())
                assertTrue(db.learningMaterialDao().observeAllMaterials().first().isEmpty())
                assertTrue(db.homeworkDao().observeAllHomework().first().isEmpty())
                assertTrue(db.subjectPeriodDao().observeAllPeriods().first().isEmpty())
                assertTrue(db.glossaryDao().observeAllEntries().first().isEmpty())

                db.ceFolderDao().insert(
                    CeFolderEntity(
                        subjectName = "Mobilisation",
                        ceCode = "CE 05",
                        chapterTitle = "Kinästhetik & Prophylaxen",
                        startPage = 277,
                        endPage = 344,
                        notes = "Lagerung & Transfer"
                    )
                )

                val folders = db.ceFolderDao().observeAllFolders().first()
                assertEquals(1, folders.size)
                val units = FachbuchCatalog.unitsFromFolders(folders)
                assertEquals(1, units.size)
                assertEquals("CE 05", FachbuchCatalog.unitForPage(280, units)?.ceCode)
                assertNull(FachbuchCatalog.unitForPage(50, units))
            } finally {
                db.close()
            }
        }

    @Test
    fun `kiosk tablet state manager enforces loop guard and checklist status`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val stateManager = TabletStateManager(context)
        stateManager.clearRecoveryLoopBlock()
        stateManager.setOperatingMode(TabletOperatingMode.SCHULMODUS_AKTIV)
        assertTrue(stateManager.shouldAutoStartOnBoot())

        val t0 = 1_700_000_000_000L
        assertTrue(stateManager.recordCrashAndCanRelaunch(t0))
        assertTrue(stateManager.recordCrashAndCanRelaunch(t0 + 5_000L))
        assertFalse(stateManager.recordCrashAndCanRelaunch(t0 + 10_000L))
        assertTrue(stateManager.isRecoveryLoopBlocked())

        stateManager.clearRecoveryLoopBlock()
        assertFalse(stateManager.isRecoveryLoopBlocked())

        val checklist = DeviceConfigurationManager(context).buildChecklist(pinConfigured = true)
        assertEquals(3, checklist.size)
        assertTrue(checklist.first().isReady)
    }

    @Test
    fun `document perspective helper warps real android bitmap with poly matrix`() {
        val width = 400
        val height = 400
        val bmp = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
        val desk = Color.rgb(25, 28, 32)
        val pixels = IntArray(width * height) { idx ->
            val x = idx % width
            val y = idx / width
            val inPaper = x in 55..345 && y in 50..355
            if (inPaper) Color.WHITE else desk
        }
        bmp.setPixels(pixels, 0, width, 0, 0, width, height)

        val outcome = DocumentPerspectiveHelper.straightenDocumentBitmap(bmp)
        assertTrue(outcome.quad.wasAdjusted)
        assertTrue(outcome.quad.confidencePercent >= 75)
        assertNotNull(outcome.straightenedBitmap)
        assertTrue(outcome.straightenedBitmap.width >= 240)
        assertTrue(outcome.straightenedBitmap.height >= 240)
    }

    @Test
    fun `onboarding compose overlay renders registration and sign in flow cleanly`() {
        composeRule.setContent {
            SkoolzzTheme {
                OnboardingSetupOverlay(
                    onCompleteSetup = { _, _, _, _, _, _, _, _, _, _ -> },
                    onSignIn = { _, _, _, _, cb -> cb(true, "OK") }
                )
            }
        }
        composeRule.waitForIdle()
        composeRule.onNodeWithText("Registrieren").assertIsDisplayed()
        composeRule.onNodeWithText("Anmelden").assertIsDisplayed()

        composeRule.onNodeWithText("Anmelden").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("auth_login_button").performScrollTo().assertIsDisplayed()
    }

    @Test
    fun `pokeball stealth overlay supports one-time app link fullscreen catch and minimize`() {
        var linkedApp by mutableStateOf("")
        var isRunning by mutableStateOf(false)
        var state by mutableStateOf(PokeballStealthState())

        composeRule.setContent {
            SkoolzzTheme {
                PokeballStealthOverlay(
                    isRunning = isRunning,
                    linkedAppName = linkedApp,
                    state = state,
                    onTogglePokeball = { state = state.copy(isWindowOpen = !state.isWindowOpen) },
                    onLinkAndStart = { chosen ->
                        linkedApp = chosen
                        isRunning = true
                        state = state.copy(isWindowOpen = true, isCrashed = false)
                    },
                    onCloseSelectionOnly = { state = state.copy(isWindowOpen = false) },
                    onResetLinkedApp = { linkedApp = "" },
                    onMinimize = { state = state.copy(isWindowOpen = false) },
                    onCatchPokemon = {
                        state = state.copy(
                            caughtCount = state.caughtCount + 1,
                            encounterIndex = (state.encounterIndex + 1) % 4,
                            feedbackText = "Evoli gefangen! Weiter im Hintergrund…"
                        )
                    },
                    onStop = {
                        isRunning = false
                        state = PokeballStealthState()
                    },
                    onSimulateCrash = {
                        isRunning = false
                        state = state.copy(isCrashed = true, isWindowOpen = false)
                    }
                )
            }
        }
        composeRule.waitForIdle()

        // 1. Open floating Pokéball -> opens one-time app link setup
        composeRule.onNodeWithTag("floating_pokeball_button").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithText("App mit Pokéball verknüpfen").assertIsDisplayed()

        // 2. Select Pokémon TCG Pocket and confirm link
        composeRule.onNodeWithTag("pokeball_option_Pokémon TCG Pocket").performScrollTo().performClick()
        composeRule.onNodeWithTag("pokeball_confirm_link_button").performScrollTo().performClick()
        composeRule.waitForIdle()

        // 3. Verify linked fullscreen live view + catch interaction
        composeRule.onNodeWithText("Pokémon TCG Pocket").assertIsDisplayed()
        composeRule.onNodeWithTag("pokeball_catch_button").performScrollTo().performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithText("Gefangen: 1").assertIsDisplayed()

        // 4. Minimize keeps live background badge active on floating Pokéball
        composeRule.onNodeWithTag("pokeball_minimize_button").performScrollTo().performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("floating_pokeball_button").assertIsDisplayed()
        composeRule.onNodeWithTag("pokeball_live_dot").assertIsDisplayed()
    }
}
