package com.example.landsurveycompanion.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.landsurveycompanion.data.SurveyDataSource
import com.example.landsurveycompanion.model.SurveyPoint
import com.example.landsurveycompanion.ui.screens.AddMeasurementScreen
import com.example.landsurveycompanion.ui.screens.MapPointsScreen
import com.example.landsurveycompanion.ui.screens.ProjectDetailScreen
import com.example.landsurveycompanion.ui.screens.ProjectListScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SurveyMateApp() {
    var darkMode by rememberSaveable { mutableStateOf(false) }

    val projects = remember {
        mutableStateListOf(*SurveyDataSource.projects.toTypedArray())
    }

    val measurements = remember {
        mutableStateListOf(*SurveyDataSource.measurements.toTypedArray())
    }

    val surveyPoints = remember {
        mutableStateListOf(*SurveyDataSource.surveyPoints.toTypedArray())
    }

    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: "project_list"

    MaterialTheme(
        colorScheme = if (darkMode) darkColorScheme() else lightColorScheme()
    ) {
        Surface(color = MaterialTheme.colorScheme.background) {
            Scaffold(
                topBar = {
                    TopAppBar(
                        title = {
                            Text(
                                text = when (currentRoute) {
                                    "project_list" -> "Survey Projects"
                                    "add_project" -> "Add Survey Project"
                                    "project_detail/{projectId}" -> "Project Details"
                                    "map_points/{projectId}" -> "Map Points"
                                    else -> "Land Survey Companion"
                                }
                            )
                        },
                        navigationIcon = {
                            if (currentRoute != "project_list") {
                                IconButton(
                                    onClick = { navController.popBackStack() }
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.ArrowBack,
                                        contentDescription = "Back"
                                    )
                                }
                            }
                        },
                        actions = {
                            IconButton(onClick = { darkMode = !darkMode }) {
                                Icon(
                                    imageVector = if (darkMode) {
                                        Icons.Default.LightMode
                                    } else {
                                        Icons.Default.DarkMode
                                    },
                                    contentDescription = "Toggle Dark Mode"
                                )
                            }
                        }
                    )
                },
                floatingActionButton = {
                    if (currentRoute != "add_project") {
                        FloatingActionButton(
                            onClick = { navController.navigate("add_project") }
                        ) {
                            Icon(
                                imageVector = Icons.Default.Add,
                                contentDescription = "Add Survey Project"
                            )
                        }
                    }
                }
            ) { innerPadding ->
                NavHost(
                    navController = navController,
                    startDestination = "project_list",
                    modifier = Modifier.padding(innerPadding)
                ) {
                    composable("project_list") {
                        ProjectListScreen(
                            projects = projects,
                            onProjectClick = { projectId ->
                                navController.navigate("project_detail/$projectId")
                            },
                            onDeleteProject = { projectToDelete ->
                                projects.remove(projectToDelete)
                                measurements.removeAll { it.projectId == projectToDelete.id }
                                surveyPoints.removeAll { it.projectId == projectToDelete.id }
                            }
                        )
                    }

                    composable("add_project") {
                        AddMeasurementScreen(
                            onSaveProject = { newProject ->
                                projects.add(0, newProject)

                                surveyPoints.add(
                                    SurveyPoint(
                                        id = System.currentTimeMillis().toInt(),
                                        projectId = newProject.id,
                                        label = "CP-${newProject.id.toString().takeLast(3)}",
                                        pointType = "Control Point",
                                        latitude = "Pending field data",
                                        longitude = "Pending field data",
                                        elevation = "Pending",
                                        description = "Default control point created for this new survey project.",
                                        status = "Needs Field Verification"
                                    )
                                )

                                navController.navigate("project_list") {
                                    popUpTo("project_list") {
                                        inclusive = false
                                    }
                                    launchSingleTop = true
                                }
                            }
                        )
                    }

                    composable(
                        route = "project_detail/{projectId}",
                        arguments = listOf(
                            navArgument("projectId") {
                                type = NavType.IntType
                            }
                        )
                    ) { backStackEntry ->
                        val projectId = backStackEntry.arguments?.getInt("projectId") ?: 1

                        ProjectDetailScreen(
                            projectId = projectId,
                            projects = projects,
                            measurements = measurements,
                            onAddMeasurement = { newMeasurement ->
                                measurements.add(0, newMeasurement)
                            },
                            onViewMapPoints = { selectedProjectId ->
                                navController.navigate("map_points/$selectedProjectId")
                            }
                        )
                    }

                    composable(
                        route = "map_points/{projectId}",
                        arguments = listOf(
                            navArgument("projectId") {
                                type = NavType.IntType
                            }
                        )
                    ) { backStackEntry ->
                        val projectId = backStackEntry.arguments?.getInt("projectId") ?: 1

                        MapPointsScreen(
                            projectId = projectId,
                            projects = projects,
                            surveyPoints = surveyPoints
                        )
                    }
                }
            }
        }
    }
}