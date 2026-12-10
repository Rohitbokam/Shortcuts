package com.example.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.unit.dp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Widgets
import androidx.compose.material.icons.filled.Settings
import androidx.compose.animation.Crossfade
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.graphics.Color

import androidx.compose.material.icons.filled.Alarm

enum class DashboardTab {
    SHORTCUTS,
    AUTOMATION,
    GALLERY,
    SETTINGS
}

@Composable
fun DashboardScreen(
    viewModel: ShortcutViewModel,
    onCreateShortcut: () -> Unit,
    onEditShortcut: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedTab by rememberSaveable { mutableStateOf(DashboardTab.SHORTCUTS) }
    val undoState by viewModel.undoState.collectAsState()

    Scaffold(
        bottomBar = {
            Surface(color = MaterialTheme.colorScheme.surface, tonalElevation = 0.dp) {
                Column {
                    HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f))
                    Row(Modifier.fillMaxWidth().navigationBarsPadding().padding(horizontal = 12.dp, vertical = 6.dp), horizontalArrangement = Arrangement.SpaceEvenly) {
                        DashboardTab.values().forEach { tab ->
                            val interaction = remember { MutableInteractionSource() }
                            val pressed by interaction.collectIsPressedAsState()
                            val scale by animateFloatAsState(if (pressed) 0.97f else 1f, spring(dampingRatio = 1f), label = "press")
                            val tint = if (selectedTab == tab) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                            val icon = when (tab) {
                                DashboardTab.SHORTCUTS -> Icons.Default.Widgets
                                DashboardTab.AUTOMATION -> Icons.Default.Alarm
                                DashboardTab.GALLERY -> Icons.Default.AutoAwesome
                                DashboardTab.SETTINGS -> Icons.Default.Settings
                            }
                            val name = when (tab) {
                                DashboardTab.SHORTCUTS -> "Shortcuts"
                                DashboardTab.AUTOMATION -> "Automation"
                                DashboardTab.GALLERY -> "Gallery"
                                DashboardTab.SETTINGS -> "Settings"
                            }
                            Column(Modifier.weight(1f).heightIn(min = 48.dp).graphicsLayer { scaleX = scale; scaleY = scale }.clip(RoundedCornerShape(18.dp)).selectable(selected = selectedTab == tab, interactionSource = interaction, indication = null, role = Role.Tab, onClick = { selectedTab = tab }).padding(vertical = 5.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                                Icon(icon, contentDescription = null, tint = tint, modifier = Modifier.size(25.dp))
                                Spacer(Modifier.height(3.dp))
                                Text(name, color = tint, fontSize = 11.sp, fontWeight = if (selectedTab == tab) FontWeight.SemiBold else FontWeight.Normal)
                            }
                        }
                    }
                }
            }
        },
        modifier = modifier.fillMaxSize()
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            Crossfade(
                targetState = selectedTab,
                modifier = Modifier.fillMaxSize(),
                label = "TabTransition"
            ) { tab ->
                when (tab) {
                    DashboardTab.SHORTCUTS -> MyShortcutsTab(
                        viewModel = viewModel,
                        onEditShortcut = onEditShortcut,
                        onCreateShortcut = onCreateShortcut
                    )
                    DashboardTab.AUTOMATION -> AutomationTab(
                        viewModel = viewModel,
                        onEditShortcut = onEditShortcut,
                        onCreateShortcut = onCreateShortcut
                    )
                    DashboardTab.GALLERY -> GalleryTab(
                        viewModel = viewModel
                    )
                    DashboardTab.SETTINGS -> SettingsTab(
                        viewModel = viewModel
                    )
                }
            }

            // Global 5-second Undo Overlay Banner
            undoState?.let { state ->
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(16.dp)
                ) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 48.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.inverseSurface,
                            contentColor = MaterialTheme.colorScheme.inverseOnSurface
                        ),
                        shape = RoundedCornerShape(12.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = state.message,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.inverseOnSurface,
                                modifier = Modifier.weight(1f)
                            )
                            
                            Spacer(modifier = Modifier.width(8.dp))
                            
                            // Undo button with 5s countdown
                            TextButton(
                                onClick = {
                                    viewModel.undoLastDelete()
                                },
                                colors = ButtonDefaults.textButtonColors(
                                    contentColor = MaterialTheme.colorScheme.inversePrimary
                                )
                            ) {
                                Text("Undo (${state.secondsLeft}s)", fontWeight = FontWeight.Bold)
                            }
                            
                            IconButton(
                                onClick = { viewModel.dismissUndo() },
                                modifier = Modifier.size(28.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Close,
                                    contentDescription = "Dismiss",
                                    tint = MaterialTheme.colorScheme.inverseOnSurface.copy(alpha = 0.6f),
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
