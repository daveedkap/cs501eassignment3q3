package com.example.assignment3q3.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.assignment3q3.ui.theme.Assignment3Q3Theme

/**
 * Q3: FlowRow / FlowColumn – Tag Browser + Filters
 *
 * Requirements:
 * - FlowRow for tags (chips) that wrap; second section with FlowColumn (filters or selected tags)
 * - "Selected Tags" area that updates when user taps chips
 * - FilterChip or AssistChip + at least 4 more M3 components
 * - Modifiers: Arrangement.spacedBy, fillMaxWidth, padding, visual selected state (color/elevation/border)
 */
@Composable
fun TagBrowserScreen() {
    Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
        Text("Build FlowRow of chips, FlowColumn section, and Selected Tags state.", style = MaterialTheme.typography.bodyMedium)
    }
}

@Preview(showBackground = true)
@Composable
fun TagBrowserScreenPreview() { Assignment3Q3Theme { TagBrowserScreen() } }
