package com.example.landsurveycompanion.data

import com.example.landsurveycompanion.model.Measurement
import com.example.landsurveycompanion.model.SurveyPoint
import com.example.landsurveycompanion.model.SurveyProject

object SurveyDataSource {

    val projects = listOf(
        SurveyProject(
            id = 1,
            name = "Residential Boundary Survey",
            location = "Detroit, MI",
            status = "In Progress",
            description = "Boundary survey for a residential property line verification."
        ),
        SurveyProject(
            id = 2,
            name = "Topographic Site Survey",
            location = "Southfield, MI",
            status = "Pending Review",
            description = "Elevation and terrain survey for a future building site."
        ),
        SurveyProject(
            id = 3,
            name = "Roadway Layout Survey",
            location = "Royal Oak, MI",
            status = "Completed",
            description = "Survey layout for roadway alignment and construction staking."
        )
    )

    val measurements = listOf(
        Measurement(
            id = 1,
            projectId = 1,
            type = "Boundary Line",
            distance = "125.5 ft",
            angle = "90°",
            notes = "Measured from northeast property corner."
        ),
        Measurement(
            id = 2,
            projectId = 1,
            type = "Setback Check",
            distance = "35.2 ft",
            angle = "45°",
            notes = "Distance from structure to rear lot line."
        ),
        Measurement(
            id = 3,
            projectId = 2,
            type = "Elevation Point",
            distance = "88.7 ft",
            angle = "12°",
            notes = "Recorded near drainage area."
        ),
        Measurement(
            id = 4,
            projectId = 3,
            type = "Road Centerline",
            distance = "300 ft",
            angle = "180°",
            notes = "Centerline measurement along proposed roadway."
        )
    )

    val surveyPoints = listOf(
        SurveyPoint(
            id = 1,
            projectId = 1,
            label = "CP-101",
            pointType = "Control Point",
            latitude = "42.3314",
            longitude = "-83.0458",
            elevation = "612 ft",
            description = "Northeast property corner marker.",
            status = "Verified"
        ),
        SurveyPoint(
            id = 2,
            projectId = 1,
            label = "BM-204",
            pointType = "Boundary Marker",
            latitude = "42.3321",
            longitude = "-83.0465",
            elevation = "610 ft",
            description = "Rear lot line boundary marker.",
            status = "Needs Review"
        ),
        SurveyPoint(
            id = 3,
            projectId = 2,
            label = "TP-330",
            pointType = "Topographic Point",
            latitude = "42.4734",
            longitude = "-83.2219",
            elevation = "701 ft",
            description = "Low drainage area near proposed building site.",
            status = "Recorded"
        ),
        SurveyPoint(
            id = 4,
            projectId = 3,
            label = "CL-500",
            pointType = "Centerline Point",
            latitude = "42.4895",
            longitude = "-83.1446",
            elevation = "648 ft",
            description = "Roadway centerline layout control point.",
            status = "Completed"
        )
    )
}