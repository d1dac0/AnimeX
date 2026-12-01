package com.anilili.ui.settings

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.anilili.data.auth.AuthManager
import com.anilili.data.auth.MalAuthManager
import com.anilili.data.auth.SimklAuthManager
import com.anilili.data.library.LibraryStore
import com.anilili.data.settings.SettingsStore
import com.anilili.ui.dialogs.MidnightDialogHost
import com.anilili.ui.dialogs.MidnightFilledAction
import com.anilili.ui.dialogs.MidnightInlineNotice
import com.anilili.ui.dialogs.MidnightMediaHeader
import com.anilili.ui.dialogs.MidnightSettingSwitchRow
import com.anilili.ui.dialogs.midnightInitialFocus
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

@Composable
internal fun AccountSyncChoiceHost() {
    val pending by SettingsStore.accountSyncChoicePending.collectAsState()
    if (!pending) return
    val aniListToken by AuthManager.token.collectAsState()
    val mal by MalAuthManager.loggedIn.collectAsState()
    val simkl by SimklAuthManager.loggedIn.collectAsState()
    val services = listOfNotNull(
        "AniList".takeIf { aniListToken != null },
        "MyAnimeList".takeIf { mal && aniListToken == null },
        "Simkl".takeIf { simkl },
    )
    if (services.isEmpty()) return

    val scope = rememberCoroutineScope()
    var progress by rememberSaveable { mutableStateOf(false) }
    var watchlist by rememberSaveable { mutableStateOf(false) }
    var busy by remember { mutableStateOf(false) }
    var failed by rememberSaveable { mutableStateOf(false) }
    val recipients = services.joinToString()
    MidnightDialogHost(
        onDismiss = {},
        canDismiss = false,
        header = {
            MidnightMediaHeader(
                kicker = recipients,
                title = "Choose what to sync",
                metadata = "These choices apply to connected accounts on this profile.",
                onDismiss = null,
            )
        },
        footer = {
            MidnightFilledAction(
                text = "Save choices",
                modifier = Modifier.fillMaxWidth().midnightInitialFocus(),
                enabled = !busy,
                onClick = {
                    busy = true
                    failed = false
                    scope.launch {
                        try {
                            SettingsStore.saveAccountSyncChoice(progress, watchlist)
                            if (watchlist) {
                                LibraryStore.syncSavedToRemote()
                            }
                            if (progress || watchlist) LibraryStore.refreshRemoteLibrary(force = true)
                        } catch (error: CancellationException) {
                            throw error
                        } catch (_: Exception) {
                            failed = true
                        } finally {
                            busy = false
                        }
                    }
                },
            )
        },
    ) {
        MidnightSettingSwitchRow(
            title = "Sync episode progress",
            description = "Send watched episode counts and completed titles to $recipients",
            checked = progress,
            enabled = !busy,
            onCheckedChange = { progress = it },
        )
        MidnightSettingSwitchRow(
            title = "Sync watchlist",
            description = "Send watchlist changes to $recipients",
            checked = watchlist,
            enabled = !busy,
            onCheckedChange = { watchlist = it },
        )
        if (failed) MidnightInlineNotice("Couldn’t save your choices. Try again.")
    }
}
