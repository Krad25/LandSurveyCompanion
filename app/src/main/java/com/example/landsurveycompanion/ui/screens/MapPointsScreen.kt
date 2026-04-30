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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.landsurveycompanion.model.SurveyPoint
import com.example.landsurveycompanion.model.SurveyProject

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MapPointsScreen(
    projectId: Int,
    projects: List<SurveyProject>,
    surveyPoints: List<SurveyPoint>
) {
    val project = projects.firstOrNull { it.id == projectId }
    val points = surveyPoints.filter { it.projectId == projectId }

    var showPointList by rememberSaveable { mutableStateOf(false) }
    var selectedPointId by rememberSaveable { mutableStateOf(0) }

    LaunchedEffect(points.size, projectId) {
        if (selectedPointId == 0 || points.none { it.id == selectedPointId }) {
            selectedPointId = points.firstOrNull()?.id ?: 0
        }
    }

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

            if (points.isEmpty()) {
                Text(
                    text = "No map points added yet.",
                    modifier = Modifier.align(Alignment.Center),
                    style = MaterialTheme.typography.bodyMedium
                )
            } else {
                points.forEachIndexed { index, point ->
                    SurveyMapPoint(
                        point = point,
                        modifier = Modifier
                            .align(Alignment.Center)
                            .offset(
                                x = when (index % 6) {
                                    0 -> (-80).dp
                                    1 -> 70.dp
                                    2 -> (-25).dp
                                    3 -> 85.dp
                                    4 -> (-95).dp
                                    else -> 20.dp
                                },
                                y = when (index % 6) {
                                    0 -> (-55).dp
                                    1 -> (-25).dp
                                    2 -> 55.dp
                                    3 -> 75.dp
                                    4 -> 45.dp
                                    else -> (-90).dp
                                }
                            ),
                        onClick = {
                            selectedPointId = point.id
                            showPointList = true
                        }
                    )
                }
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
                text = if (showPointList) {
                    "Hide Point Listing"
                } else {
                    "Toggle Point Listing"
                }
            )
        }

        if (showPointList && points.isNotEmpty()) {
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