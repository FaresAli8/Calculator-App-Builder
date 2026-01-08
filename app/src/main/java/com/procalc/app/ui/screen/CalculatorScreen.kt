package com.procalc.app.ui.screen

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Backspace
import androidx.compose.material.icons.filled.History
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.procalc.app.R
import com.procalc.app.ui.theme.OrangeOperator
import com.procalc.app.viewmodel.CalculatorAction
import com.procalc.app.viewmodel.CalculatorState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalculatorScreen(
    state: CalculatorState,
    onAction: (CalculatorAction) -> Unit
) {
    var showHistory by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.app_name)) },
                actions = {
                    IconButton(onClick = { showHistory = true }) {
                        Icon(Icons.Default.History, contentDescription = "History")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(MaterialTheme.colorScheme.background)
        ) {
            // Display Area
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.Bottom,
                horizontalAlignment = Alignment.End
            ) {
                Text(
                    text = state.expression,
                    style = MaterialTheme.typography.displayMedium,
                    textAlign = TextAlign.End,
                    maxLines = 2,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = state.result,
                    style = MaterialTheme.typography.displayLarge,
                    textAlign = TextAlign.End,
                    maxLines = 1,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            Divider(color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f))

            // Keypad Area
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    CalcButton("AC", MaterialTheme.colorScheme.errorContainer, MaterialTheme.colorScheme.onErrorContainer, modifier = Modifier.weight(1f)) { onAction(CalculatorAction.Clear) }
                    CalcButton("√", modifier = Modifier.weight(1f)) { onAction(CalculatorAction.Operator("√")) }
                    CalcButton("^", modifier = Modifier.weight(1f)) { onAction(CalculatorAction.Operator("^")) }
                    CalcButton("÷", OrangeOperator, Color.White, modifier = Modifier.weight(1f)) { onAction(CalculatorAction.Operator("÷")) }
                }
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    CalcButton("7", modifier = Modifier.weight(1f)) { onAction(CalculatorAction.Number("7")) }
                    CalcButton("8", modifier = Modifier.weight(1f)) { onAction(CalculatorAction.Number("8")) }
                    CalcButton("9", modifier = Modifier.weight(1f)) { onAction(CalculatorAction.Number("9")) }
                    CalcButton("×", OrangeOperator, Color.White, modifier = Modifier.weight(1f)) { onAction(CalculatorAction.Operator("×")) }
                }
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    CalcButton("4", modifier = Modifier.weight(1f)) { onAction(CalculatorAction.Number("4")) }
                    CalcButton("5", modifier = Modifier.weight(1f)) { onAction(CalculatorAction.Number("5")) }
                    CalcButton("6", modifier = Modifier.weight(1f)) { onAction(CalculatorAction.Number("6")) }
                    CalcButton("-", OrangeOperator, Color.White, modifier = Modifier.weight(1f)) { onAction(CalculatorAction.Operator("-")) }
                }
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    CalcButton("1", modifier = Modifier.weight(1f)) { onAction(CalculatorAction.Number("1")) }
                    CalcButton("2", modifier = Modifier.weight(1f)) { onAction(CalculatorAction.Number("2")) }
                    CalcButton("3", modifier = Modifier.weight(1f)) { onAction(CalculatorAction.Number("3")) }
                    CalcButton("+", OrangeOperator, Color.White, modifier = Modifier.weight(1f)) { onAction(CalculatorAction.Operator("+")) }
                }
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    CalcButton("%", modifier = Modifier.weight(1f)) { onAction(CalculatorAction.Operator("%")) }
                    CalcButton("0", modifier = Modifier.weight(1f)) { onAction(CalculatorAction.Number("0")) }
                    CalcButton(".", modifier = Modifier.weight(1f)) { onAction(CalculatorAction.Number(".")) }
                    CalcButton("=", MaterialTheme.colorScheme.primary, MaterialTheme.colorScheme.onPrimary, modifier = Modifier.weight(1f)) { onAction(CalculatorAction.Calculate) }
                }
                 Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    CalcButton("(", modifier = Modifier.weight(1f)) { onAction(CalculatorAction.Operator("(")) }
                    CalcButton(")", modifier = Modifier.weight(1f)) { onAction(CalculatorAction.Operator(")")) }
                    // Backspace Button
                    Box(
                         modifier = Modifier
                             .weight(2f)
                             .height(70.dp)
                             .clip(CircleShape)
                             .background(MaterialTheme.colorScheme.secondaryContainer)
                             .clickable { onAction(CalculatorAction.Delete) },
                         contentAlignment = Alignment.Center
                    ) {
                        Icon(
                             imageVector = Icons.Default.Backspace,
                             contentDescription = "Delete",
                             tint = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                }
            }
        }

        if (showHistory) {
            HistorySheet(
                history = state.history,
                onDismiss = { showHistory = false },
                onClear = { onAction(CalculatorAction.ClearHistory) },
                onItemClick = { item ->
                    onAction(CalculatorAction.UseHistoryItem(item))
                    showHistory = false
                }
            )
        }
    }
}

@Composable
fun CalcButton(
    text: String,
    containerColor: Color = MaterialTheme.colorScheme.surfaceVariant,
    contentColor: Color = MaterialTheme.colorScheme.onSurfaceVariant,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Box(
        modifier = modifier
            .height(70.dp)
            .clip(CircleShape)
            .background(containerColor)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            fontSize = 28.sp,
            fontWeight = FontWeight.Medium,
            color = contentColor
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistorySheet(
    history: List<String>,
    onDismiss: () -> Unit,
    onClear: () -> Unit,
    onItemClick: (String) -> Unit
) {
    ModalBottomSheet(onDismissRequest = onDismiss) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(R.string.history),
                    style = MaterialTheme.typography.titleLarge
                )
                TextButton(onClick = onClear) {
                    Text(stringResource(R.string.clear_history))
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            if (history.isEmpty()) {
                Text(
                    text = stringResource(R.string.no_history),
                    modifier = Modifier.align(Alignment.CenterHorizontally),
                    color = Color.Gray
                )
            } else {
                LazyColumn {
                    items(history) { item ->
                        Text(
                            text = item,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onItemClick(item) }
                                .padding(vertical = 12.dp),
                            style = MaterialTheme.typography.bodyLarge
                        )
                        Divider()
                    }
                }
            }
            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}