package com.thekrdev.klyx.tslsp

import com.klyx.api.plugin.Author
import com.klyx.api.plugin.KlyxPlugin
import com.klyx.api.plugin.Links
import com.klyx.api.plugin.PluginManifest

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
    override suspend fun onLoad() {

    }

    override suspend fun onStart() {

    }

    override suspend fun onStop() {

    }

    override suspend fun onUnload() {

    }
}