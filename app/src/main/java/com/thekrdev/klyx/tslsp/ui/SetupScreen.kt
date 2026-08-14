package com.thekrdev.klyx.tslsp.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.plus
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.LargeTopAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.klyx.api.Navigator
import com.klyx.api.system.ProcessEvent
import com.klyx.api.system.command
import com.klyx.api.system.commandExists
import com.klyx.api.system.pipe
import com.klyx.api.system.which
import com.klyx.api.ui.theme.GoogleSansRounded
import com.klyx.api.ui.theme.GoogleSansTypography
import com.klyx.api.ui.theme.JetBrainsMonoFontFamily
import com.thekrdev.klyx.tslsp.icon.action_key
import com.thekrdev.klyx.tslsp.icon.arrow_back
import com.thekrdev.klyx.tslsp.icon.deployed_code_update
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SetupScreen(navigator: Navigator) {
    var logs by rememberSaveable { mutableStateOf(listOf<String>()) }
    val scope = rememberCoroutineScope()

    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()

    val logsListState = rememberLazyListState()
    LaunchedEffect(logs.size) {
        if (logs.isNotEmpty()) logsListState.animateScrollToItem(logs.size - 1)
    }
    MaterialTheme(typography = GoogleSansTypography) {
        Scaffold(
            modifier = Modifier
                .fillMaxSize()
                .nestedScroll(scrollBehavior.nestedScrollConnection),
            topBar = {
                LargeTopAppBar(
                    title = { Text("Setup Typescript LSP") },
                    scrollBehavior = scrollBehavior,
                    navigationIcon = {
                        FilledIconButton(
                            modifier = Modifier.padding(start = 12.dp, top = 4.dp),
                            onClick = { navigator.navigateBack() },
                            colors = IconButtonDefaults.filledIconButtonColors(
                                containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                                contentColor = MaterialTheme.colorScheme.onSurface
                            )
                        ) {
                            Icon(
                                imageVector = arrow_back,
                                contentDescription = "Back"
                            )
                        }
                    }
                )
            }
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(
                        innerPadding + PaddingValues(
                            16.dp, 8.dp, 16.dp, 16.dp
                        )
                    )
            ) {
                SettingsSubsection(title = "Setup") {
                    SettingsItem(
                        title = "Install Node.js",
                        subtitle = "Install latest nodejs in your environment.",
                        leadingIcon = {
                            Icon(
                                imageVector = deployed_code_update,
                                contentDescription = null
                            )
                        },
                        onClick = {
                            scope.launch {
                                installNodeJs { line ->
                                    logs += line
                                }
                            }
                        }
                    )
                    SettingsItem(
                        title = "Install Typescript LSP",
                        subtitle = "Install Typescript language server (vtsls).",
                        leadingIcon = {
                            Icon(
                                imageVector = action_key,
                                contentDescription = null
                            )
                        },
                        onClick = {
                            scope.launch {
                                installVTSLS { line ->
                                    logs += line
                                }
                            }
                        }
                    )
                }

                SettingsSubsection(title = "Logs") {
                    Column(
                        modifier = Modifier
                            .clip(RoundedCornerShape(24.dp))
                            .background(Color.Transparent),
                    ) {
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceContainer,
                            modifier = Modifier
                                .clip(RoundedCornerShape(10.dp))
                        ) {
                            if (logs.isNotEmpty()) {
                                LazyColumn(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .padding(4.dp),
                                    contentPadding = PaddingValues(16.dp),
                                    state = logsListState
                                ) {
                                    items(logs) { log ->
                                        Text(
                                            text = log,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            fontFamily = JetBrainsMonoFontFamily
                                        )
                                    }
                                }
                            } else {
                                Box(
                                    modifier = Modifier.fillMaxSize(),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "No logs",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

private suspend fun installNodeJs(onLogs: (String) -> Unit) {
    if (commandExists("node")) return onLogs("Node.js already installed.\n")

    onLogs("Installing Node.js 24 from nodesource...\n")

    command("curl", "-fsSL", "https://deb.nodesource.com/setup_24.x")
        .pipe(command("bash", "-")).execute()

    val updateCmd = command("apt", "update", "-y").spawn()
    updateCmd.flow().collect { event ->
        when (event) {
            is ProcessEvent.Stdout -> onLogs(event.text)
            is ProcessEvent.Stderr -> onLogs(event.text)
            is ProcessEvent.ExitCode -> onLogs("Exit code: ${event.code}")
        }
    }

    val nodejs = command("apt", "install", "nodejs", "-y").spawn()
    nodejs.flow().collect { event ->
        when (event) {
            is ProcessEvent.Stdout -> onLogs(event.text)
            is ProcessEvent.Stderr -> onLogs(event.text)
            is ProcessEvent.ExitCode -> onLogs("Exit code: ${event.code}")
        }
    }
}

private suspend fun installVTSLS(onLogs: (String) -> Unit) {
    if (!which("vtsls").isNullOrEmpty()) return onLogs("vtsls already installed.\n")
    if (which("npm").isNullOrEmpty()) return onLogs("npm not installed, please install nodejs and npm inside the terminal.\n")

    onLogs("Installing vtsls Typescript language server...\n")

    val updateCmd = command("npm", "install", "-g", "@vtsls/language-server").spawn()
    updateCmd.flow().collect { event ->
        when (event) {
            is ProcessEvent.Stdout -> onLogs(event.text)
            is ProcessEvent.Stderr -> onLogs(event.text)
            is ProcessEvent.ExitCode -> onLogs("Exit code: ${event.code}")
        }
    }
}

@Composable
fun SettingsSubsection(
    modifier: Modifier = Modifier,
    title: String,
    addBottomSpace: Boolean = true,
    content: @Composable () -> Unit
) {
    SettingsSubsectionHeader(title)
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(Color.Transparent),
        verticalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        content()
    }
    if (addBottomSpace) {
        Spacer(modifier = Modifier.height(10.dp))
    }
}

@Composable
fun SettingsSubsectionHeader(title: String) {
    Text(
        text = title,
        style = TextStyle(
            fontFamily = GoogleSansRounded,
            fontWeight = FontWeight.Medium,
            fontSize = 14.sp,
            lineHeight = 16.sp,
            letterSpacing = 0.5.sp
        ),
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier.padding(start = 12.dp, top = 8.dp, bottom = 4.dp)
    )
}

@Composable
fun SettingsItem(
    title: String,
    subtitle: String,
    leadingIcon: (@Composable () -> Unit)? = null,
    trailingIcon: (@Composable () -> Unit)? = null,
    onClick: () -> Unit = {}
) {
    Surface(
        color = MaterialTheme.colorScheme.surfaceContainer,
        modifier =
            Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(10.dp))
                .clickable(onClick = onClick)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth()
        ) {
            if (leadingIcon != null) {
                Box(
                    modifier = Modifier
                        .padding(end = 16.dp)
                        .size(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    leadingIcon()
                }
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 8.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            if (trailingIcon != null) {
                Box(modifier = Modifier.size(24.dp), contentAlignment = Alignment.Center) {
                    trailingIcon()
                }
            }
        }
    }
}