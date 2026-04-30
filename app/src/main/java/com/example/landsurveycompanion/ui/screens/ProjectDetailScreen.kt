package com.example.landsurveycompanion.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.landsurveycompanion.data.SurveyDataSource
import com.example.landsurveycompanion.model.Measurement

@Composable
fun ProjectDetailScreen(
    projectId: Int,
    onViewMapPoints: (Int) -> Unit
) {
    val project = SurveyDataSource.projects.firstOrNull { it.id == projectId }
    val projectMeasurements = SurveyDataSource.measurements.filter { it.projectId == projectId }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        if (project != null) {
            Text(
                text = project.name,
                style = MaterialTheme.typography.headlineSmall
            )

            Text(
                text = project.location,
                style = MaterialTheme.typography.bodyLarge
            )

            Text(
                text = project.description,
                modifier = Modifier.padding(top = 8.dp, bottom = 16.dp)
            )

            Button(
                onClick = {
                    onViewMapPoints(project.id)
                },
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
                text = "Measurements",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(top = 16.dp, bottom = 8.dp)
            )

            LazyColumn {
                items(projectMeasurements) { measurement ->
                    MeasurementCard(measurement = measurement)
                }
            }
        } else {
            Text("Project not found.")
        }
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
            headlineContent = {
                Text(measurement.type)
            },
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