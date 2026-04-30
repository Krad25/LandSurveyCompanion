package com.example.landsurveycompanion.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.landsurveycompanion.data.SurveyDataSource
import com.example.landsurveycompanion.model.SurveyPoint

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MapPointsScreen(projectId: Int) {
    val project = SurveyDataSource.projects.firstOrNull { it.id == projectId }
    val points = SurveyDataSource.surveyPoints.filter { it.projectId == projectId }

    var showPointList by rememberSaveable { mutableStateOf(false) }
    var selectedPointId by rememberSaveable { mutableStateOf(points.firstOrNull()?.id ?: 0) }

    val selectedPoint = points.firstOrNull { it.id == selectedPointId }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = project?.name ?: "Survey Map",
            style = MaterialTheme.typography.headlineSmall
        )

        Text(
            text = "Tap a point on the map to view survey details.",
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(260.dp)
                .background(
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    shape = MaterialTheme.shapes.large
                )
        ) {
            Text(
                text = "Mock Survey Map",
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(12.dp),
                style = MaterialTheme.typography.titleMedium
            )

            points.forEachIndexed { index, point ->
                SurveyMapPoint(
                    point = point,
                    modifier = Modifier
                        .align(Alignment.Center)
                        .offset(
                            x = when (index) {
                                0 -> (-70).dp
                                1 -> 65.dp
                                2 -> (-20).dp
                                else -> 80.dp
                            },
                            y = when (index) {
                                0 -> (-45).dp
                                1 -> (-20).dp
                                2 -> 55.dp
                                else -> 70.dp
                            }
                        ),
                    onClick = {
                        selectedPointId = point.id
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                showPointList = !showPointList
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = if (showPointList) "Hide Point Listing" else "Toggle Point Listing"
            )
        }

        if (showPointList) {
            FlowRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                points.forEach { point ->
                    Button(
                        onClick = {
                            selectedPointId = point.id
                        }
                    ) {
                        Text(point.label)
                    }
                }
            }
        }

        selectedPoint?.let {
            PointDetailsCard(point = it)
        }
    }
}

@Composable
fun SurveyMapPoint(
    point: SurveyPoint,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Column(
        modifier = modifier.clickable { onClick() },
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .background(
                    color = MaterialTheme.colorScheme.primary,
                    shape = CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.LocationOn,
                contentDescription = point.label,
                tint = MaterialTheme.colorScheme.onPrimary
            )
        }

        Text(
            text = point.label,
            style = MaterialTheme.typography.labelMedium
        )
    }
}

@Composable
fun PointDetailsCard(point: SurveyPoint) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = point.label,
                style = MaterialTheme.typography.titleLarge
            )

            Text("Type: ${point.pointType}")
            Text("Latitude: ${point.latitude}")
            Text("Longitude: ${point.longitude}")
            Text("Elevation: ${point.elevation}")
            Text("Status: ${point.status}")

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = point.description,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}