package com.example.landsurveycompanion.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onPreviewKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.example.landsurveycompanion.model.SurveyProject

@Composable
fun AddMeasurementScreen(
    onSaveProject: (SurveyProject) -> Unit
) {
    val focusManager = LocalFocusManager.current

    var projectName by rememberSaveable { mutableStateOf("") }
    var zipCode by rememberSaveable { mutableStateOf("") }
    var cityState by rememberSaveable { mutableStateOf("") }
    var surveyType by rememberSaveable { mutableStateOf("") }
    var notes by rememberSaveable { mutableStateOf("") }
    var errorMessage by rememberSaveable { mutableStateOf("") }

    fun tabToNext(): Boolean {
        focusManager.moveFocus(FocusDirection.Down)
        return true
    }

    fun saveProject() {
        if (projectName.isBlank()) {
            errorMessage = "Please enter a project name."
            return
        }

        val locationText = when {
            cityState.isNotBlank() && zipCode.isNotBlank() -> "$cityState, $zipCode"
            cityState.isNotBlank() -> cityState
            zipCode.isNotBlank() -> zipCode
            else -> "Location not provided"
        }

        val descriptionText = when {
            surveyType.isNotBlank() && notes.isNotBlank() -> "$surveyType - $notes"
            surveyType.isNotBlank() -> surveyType
            notes.isNotBlank() -> notes
            else -> "New survey project added by user."
        }

        onSaveProject(
            SurveyProject(
                id = System.currentTimeMillis().toInt(),
                name = projectName,
                location = locationText,
                status = "In Progress",
                description = descriptionText
            )
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(
            text = "Add Survey Project",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        OutlinedTextField(
            value = projectName,
            onValueChange = {
                projectName = it
                errorMessage = ""
            },
            label = { Text("Project Name") },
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
            value = zipCode,
            onValueChange = {
                zipCode = it
                errorMessage = ""
            },
            label = { Text("Zip Code") },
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
            value = cityState,
            onValueChange = {
                cityState = it
                errorMessage = ""
            },
            label = { Text("City, State") },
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
            value = surveyType,
            onValueChange = {
                surveyType = it
                errorMessage = ""
            },
            label = { Text("Survey Type") },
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
            label = { Text("Field Notes") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
            keyboardActions = KeyboardActions(onDone = { saveProject() }),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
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
            onClick = { saveProject() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save Project")
        }

        if (errorMessage.isNotBlank()) {
            Text(
                text = errorMessage,
                modifier = Modifier.padding(top = 16.dp),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.error
            )
        }
    }
}