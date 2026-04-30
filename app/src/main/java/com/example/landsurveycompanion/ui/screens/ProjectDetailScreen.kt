package com.example.landsurveycompanion.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Straighten
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onPreviewKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.example.landsurveycompanion.model.Measurement
import com.example.landsurveycompanion.model.SurveyProject

@Composable
fun ProjectDetailScreen(
    projectId: Int,
    projects: List<SurveyProject>,
    measurements: List<Measurement>,
    onAddMeasurement: (Measurement) -> Unit,
    onViewMapPoints: (Int) -> Unit
) {
    val focusManager = LocalFocusManager.current
    val scrollState = rememberScrollState()

    val project = projects.firstOrNull { it.id == projectId }
    val projectMeasurements = measurements.filter { it.projectId == projectId }

    var measurementType by rememberSaveable { mutableStateOf("") }
    var distance by rememberSaveable { mutableStateOf("") }
    var angle by rememberSaveable { mutableStateOf("") }
    var notes by rememberSaveable { mutableStateOf("") }
    var errorMessage by rememberSaveable { mutableStateOf("") }

    fun tabToNext(): Boolean {
        focusManager.moveFocus(FocusDirection.Down)
        return true
    }

    fun saveMeasurement() {
        if (project == null) return

        if (measurementType.isBlank()) {
            errorMessage = "Please enter a measurement type."
            return
        }

        onAddMeasurement(
            Measurement(
                id = System.currentTimeMillis().toInt(),
                projectId = project.id,
                type = measurementType,
                distance = distance.ifBlank { "Not entered" },
                angle = angle.ifBlank { "Not entered" },
                notes = notes.ifBlank { "No notes entered." }
            )
        )

        measurementType = ""
        distance = ""
        angle = ""
        notes = ""
        errorMessage = ""
        focusManager.clearFocus()
    }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .imePadding()
                .navigationBarsPadding()
                .padding(start = 16.dp, top = 16.dp, end = 28.dp, bottom = 180.dp)
        ) {
            if (project != null) {
                Text(project.name, style = MaterialTheme.typography.headlineSmall)
                Text(project.location, style = MaterialTheme.typography.bodyLarge)
                Text(project.status, modifier = Modifier.padding(top = 4.dp))
                Text(
                    text = project.description,
                    modifier = Modifier.padding(top = 8.dp, bottom = 16.dp)
                )

                Button(
                    onClick = { onViewMapPoints(project.id) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Map,
                        contentDescription = null,
                        modifier = Modifier.padding(end = 8.dp)
                    )
                    Text("View Map Points")
                }

                HorizontalDivider()

                Text(
                    text = "Add Measurement",
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.padding(top = 16.dp, bottom = 8.dp)
                )

                OutlinedTextField(
                    value = measurementType,
                    onValueChange = {
                        measurementType = it
                        errorMessage = ""
                    },
                    label = { Text("Measurement Type") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                    keyboardActions = KeyboardActions(onNext = { tabToNext() }),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp)
                        .onPreviewKeyEvent {
                            if (it.key == Key.Tab && it.type == KeyEventType.KeyDown) tabToNext() else false
                        }
                )

                OutlinedTextField(
                    value = distance,
                    onValueChange = {
                        distance = it
                        errorMessage = ""
                    },
                    label = { Text("Distance") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                    keyboardActions = KeyboardActions(onNext = { tabToNext() }),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp)
                        .onPreviewKeyEvent {
                            if (it.key == Key.Tab && it.type == KeyEventType.KeyDown) tabToNext() else false
                        }
                )

                OutlinedTextField(
                    value = angle,
                    onValueChange = {
                        angle = it
                        errorMessage = ""
                    },
                    label = { Text("Angle") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                    keyboardActions = KeyboardActions(onNext = { tabToNext() }),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp)
                        .onPreviewKeyEvent {
                            if (it.key == Key.Tab && it.type == KeyEventType.KeyDown) tabToNext() else false
                        }
                )

                OutlinedTextField(
                    value = notes,
                    onValueChange = {
                        notes = it
                        errorMessage = ""
                    },
                    label = { Text("Measurement Notes") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                    keyboardActions = KeyboardActions(onDone = { saveMeasurement() }),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp)
                        .onPreviewKeyEvent {
                            if (it.key == Key.Tab && it.type == KeyEventType.KeyDown) {
                                focusManager.clearFocus()
                                true
                            } else {
                                false
                            }
                        }
                )

                Button(
                    onClick = { saveMeasurement() },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Add Measurement")
                }

                if (errorMessage.isNotBlank()) {
                    Text(
                        text = errorMessage,
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }

                HorizontalDivider(modifier = Modifier.padding(top = 16.dp, bottom = 8.dp))

                Text(
                    text = "Measurements",
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                if (projectMeasurements.isEmpty()) {
                    Text("No measurements have been added for this project yet.")
                } else {
                    projectMeasurements.forEach { measurement ->
                        MeasurementCard(measurement = measurement)
                    }
                }

                Spacer(modifier = Modifier.height(220.dp))
            } else {
                Text("Project not found.")
            }
        }

        VerticalScrollBar(
            scrollState = scrollState,
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .fillMaxHeight()
                .padding(end = 6.dp, top = 8.dp, bottom = 8.dp)
        )
    }
}

@Composable
fun MeasurementCard(measurement: Measurement) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        ListItem(
            headlineContent = { Text(measurement.type) },
            supportingContent = {
                Column {
                    Text("Distance: ${measurement.distance}")
                    Text("Angle: ${measurement.angle}")
                    Text("Notes: ${measurement.notes}")
                }
            },
            leadingContent = {
                Icon(
                    imageVector = Icons.Default.Straighten,
                    contentDescription = null
                )
            }
        )
    }
}

@Composable
fun VerticalScrollBar(
    scrollState: ScrollState,
    modifier: Modifier = Modifier
) {
    if (scrollState.maxValue > 0) {
        val thumbColor = MaterialTheme.colorScheme.primary
        val trackColor = Color.Gray.copy(alpha = 0.25f)

        Canvas(
            modifier = modifier.width(10.dp)
        ) {
            val trackWidth = 4.dp.toPx()
            val minThumbHeight = 48.dp.toPx()

            val thumbHeight = (size.height * size.height / (size.height + scrollState.maxValue))
                .coerceAtLeast(minThumbHeight)

            val maxThumbOffset = size.height - thumbHeight
            val thumbOffset = maxThumbOffset *
                    (scrollState.value / scrollState.maxValue.toFloat())

            drawRoundRect(
                color = trackColor,
                topLeft = Offset((size.width - trackWidth) / 2f, 0f),
                size = Size(trackWidth, size.height),
                cornerRadius = CornerRadius(trackWidth / 2f, trackWidth / 2f)
            )

            drawRoundRect(
                color = thumbColor,
                topLeft = Offset((size.width - trackWidth) / 2f, thumbOffset),
                size = Size(trackWidth, thumbHeight),
                cornerRadius = CornerRadius(trackWidth / 2f, trackWidth / 2f)
            )
        }
    }
}