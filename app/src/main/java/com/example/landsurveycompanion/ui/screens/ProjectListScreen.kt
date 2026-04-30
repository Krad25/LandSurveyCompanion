package com.example.landsurveycompanion.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Map
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.landsurveycompanion.model.SurveyProject

@Composable
fun ProjectListScreen(
    projects: List<SurveyProject>,
    onProjectClick: (Int) -> Unit,
    onDeleteProject: (SurveyProject) -> Unit
) {
    if (projects.isEmpty()) {
        Text(
            text = "No survey projects yet. Tap + to add one.",
            modifier = Modifier.padding(16.dp),
            style = MaterialTheme.typography.bodyLarge
        )
    } else {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp)
        ) {
            items(
                items = projects,
                key = { project -> project.id }
            ) { project ->
                ProjectCard(
                    project = project,
                    onClick = { onProjectClick(project.id) },
                    onDeleteClick = { onDeleteProject(project) }
                )
            }
        }
    }
}

@Composable
fun ProjectCard(
    project: SurveyProject,
    onClick: () -> Unit,
    onDeleteClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp)
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        ListItem(
            headlineContent = {
                Text(
                    text = project.name,
                    style = MaterialTheme.typography.titleMedium
                )
            },
            supportingContent = {
                Column {
                    Text(project.location)
                    Text(project.status)
                    Text(project.description)
                }
            },
            leadingContent = {
                Icon(
                    imageVector = Icons.Default.Map,
                    contentDescription = null
                )
            },
            trailingContent = {
                IconButton(
                    onClick = onDeleteClick
                ) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Delete Survey Project"
                    )
                }
            }
        )
    }
}