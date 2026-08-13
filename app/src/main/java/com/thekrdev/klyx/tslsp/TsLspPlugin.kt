package com.thekrdev.klyx.tslsp

import com.klyx.api.NavDestination
import com.klyx.api.Navigator
import com.klyx.api.plugin.Author
import com.klyx.api.plugin.KlyxPlugin
import com.klyx.api.plugin.Links
import com.klyx.api.plugin.PluginManifest
import com.klyx.api.plugin.plugin
import com.klyx.api.system.commandExists
import com.klyx.api.system.which
import com.klyx.api.ui.Screen
import com.klyx.api.ui.ScreenId
import com.klyx.api.ui.ScreenRegistry
import com.klyx.api.ui.ToolbarAction
import com.klyx.api.ui.ToolbarCategory
import com.klyx.api.ui.ToolbarRegistry
import com.thekrdev.klyx.tslsp.ui.SetupScreen

@PluginManifest(
    id = "com.thekrdev.klyx.tslsp",
    version = "1.0.0",
    name = "TypeScript LSP",
    minAppVersion = "4.2.0",
    description = "JavaScript and TypeScript language server provider plugin for Klyx (vtsls).",
    author = Author(
        name = "TheKR",
        url = "https://thekr.is-a.dev",
        github = "thekrdev"
    ),
    links = Links(
        source = "https://github.com/thekrdev/klyx-typescript-lsp",
        issues = "https://github.com/thekrdev/klyx-typescript-lsp/issues"
    ),
    license = "MIT"
)

class TsLspPlugin : KlyxPlugin {
    private val toolbar: ToolbarRegistry by plugin()
    private val screens: ScreenRegistry by plugin()
    private val navigator: Navigator by plugin()

    override suspend fun onLoad() {
        if (!commandExists("node") || which("vtsls").isNullOrEmpty()) {
            toolbar.register(
                ToolbarAction(
                    id = "tslsp.setup.action",
                    label = "Setup TypeScript LSP",
                    category = ToolbarCategory("TypeScript LSP"),
                    priority = 1,
                    onClick = { navigator.navigateTo(NavDestination.Custom(ScreenId("tslsp.setup.screen"))) }
                )
            )

            screens.register(
                Screen(
                    id = ScreenId("tslsp.setup.screen"),
                    content = { SetupScreen(navigator) }
                )
            )

        }
    }

    override suspend fun onStart() {

    }

    override suspend fun onStop() {

    }

    override suspend fun onUnload() {
        if (!commandExists("node") || which("vtsls").isNullOrEmpty()) {
            toolbar.unregister("tslsp.setup.action")
            screens.unregister(ScreenId("tslsp.setup.screen"))
        }
    }
}