package com.thekrdev.klyx.tslsp

import com.klyx.api.lsp.LanguageServerProvider
import com.klyx.api.system.ProcessHandle
import com.klyx.api.system.Stdin
import com.klyx.api.system.Stdio
import com.klyx.api.system.command
import com.klyx.lsp.server.LanguageClient
import com.klyx.lsp.server.LanguageServer

class VtslsLsp : LanguageServerProvider {
    private val runningLsp = mutableListOf<ProcessHandle>()
    override suspend fun startServer(client: LanguageClient): LanguageServer {
        val process = command("vtsls", "--stdio")
            .stdin(Stdin.Pipe)
            .stdout(Stdio.Capture)
            .stderr(Stdio.Capture)
            .spawn()
        runningLsp += process

        return LanguageServer(
            client = client,
            stdin = process.stdin,
            stdout = process.stdout
        )
    }

    fun stopLsp() {
        runningLsp.forEach { process ->
            if (process.isRunning) process.terminate()
        }
        runningLsp.clear()
    }
}