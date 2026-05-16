package com.example.sahyadrisamrakshane.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sahyadrisamrakshane.model.Screen
import com.example.sahyadrisamrakshane.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SamrakshaneScaffold(
    title: String,
    onBack: (() -> Unit)? = null,
    onLogout: (() -> Unit)? = null,
    content: @Composable (PaddingValues) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(title, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    if (onBack != null) {
                        TextButton(onClick = onBack) {
                            Text("‹", color = Color.White, fontSize = 30.sp)
                        }
                    }
                },
                actions = {
                    if (onLogout != null) {
                        TextButton(onClick = onLogout) {
                            Text("Logout", color = Color.White)
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = ForestGreen,
                    titleContentColor = Color.White
                )
            )
        },
        containerColor = Cream,
        content = content
    )
}

@Composable
fun MainAppScaffold(
    title: String,
    activeScreen: Screen,
    onNavTab: (Screen) -> Unit,
    onLogout: (() -> Unit)? = null,
    fab: (@Composable () -> Unit)? = null,
    content: @Composable (PaddingValues) -> Unit
) {
    SamrakshaneScaffold(title, onLogout = onLogout) { outerPadding ->
        Scaffold(
            modifier = Modifier.padding(outerPadding),
            containerColor = Cream,
            floatingActionButton = { fab?.invoke() },
            bottomBar = {
                BottomAppBar(containerColor = Color.White, tonalElevation = 4.dp) {
                    BottomNavItem("🏠", "Home",       activeScreen == Screen.Home)       { onNavTab(Screen.Home) }
                    BottomNavItem("📋", "My Alerts",  activeScreen == Screen.MyAlerts)  { onNavTab(Screen.MyAlerts) }
                    BottomNavItem("🌿", "Eco Tips",   activeScreen == Screen.EcoTips)   { onNavTab(Screen.EcoTips) }
                    BottomNavItem("🛡️", "Guard",     activeScreen == Screen.GuardPanel) { onNavTab(Screen.GuardPanel) }
                }
            },
            content = content
        )
    }
}

@Composable
fun RowScope.BottomNavItem(icon: String, label: String, active: Boolean, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .weight(1f)
            .clickable(onClick = onClick)
            .padding(vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(icon, fontSize = 20.sp)
        Text(
            label,
            color = if (active) ForestGreen else MediumGrey,
            fontSize = 10.sp,
            fontWeight = if (active) FontWeight.Bold else FontWeight.Normal
        )
        if (active) {
            Spacer(Modifier.height(2.dp))
            Box(Modifier.size(4.dp).background(ForestGreen, RoundedCornerShape(999.dp)))
        }
    }
}

@Composable
fun StepScaffold(
    title: String,
    stepNumber: Int,
    totalSteps: Int = 5,
    onBack: () -> Unit,
    content: @Composable () -> Unit
) {
    SamrakshaneScaffold(title, onBack) { padding ->
        ScrollableContent(padding) {
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Step $stepNumber / $totalSteps", color = MediumGrey, fontWeight = FontWeight.Bold)
                Text("${stepNumber * 100 / totalSteps}%", color = MediumGrey, fontWeight = FontWeight.Bold)
            }
            LinearProgressIndicator(
                progress = { stepNumber.toFloat() / totalSteps.toFloat() },
                modifier = Modifier.fillMaxWidth().height(8.dp),
                color = ForestGreen,
                trackColor = LightGreen
            )
            Spacer(Modifier.height(8.dp))
            content()
        }
    }
}

@Composable
fun ScrollableContent(padding: PaddingValues, content: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding)
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        content = content
    )
}
