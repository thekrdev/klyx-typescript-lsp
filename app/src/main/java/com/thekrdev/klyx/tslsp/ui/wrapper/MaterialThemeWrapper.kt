package com.thekrdev.klyx.tslsp.ui.wrapper

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import com.klyx.api.ui.Content
import com.klyx.api.ui.theme.GoogleSansTypography

@Composable
fun MaterialThemeWrapper(content: Content) {
    MaterialTheme(typography = GoogleSansTypography, content = content)
}