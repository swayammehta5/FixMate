package com.fixmate.app.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector

data class Booking(
    val id: Int,
    val serviceName: String,
    val providerName: String,
    val date: String,
    val time: String,
    val status: String,
    val price: String
)

data class Service(
    val id: Int,
    val name: String,
    val icon: ImageVector,
    val category: String,
    val rating: Float,
    val price: String,
    val description: String,
    val imageUrl: String
)

data class JobRequest(
    val id: Int,
    val userName: String,
    val serviceType: String,
    val address: String,
    val time: String,
    val status: String
)

object DummyData {

    // USER DETAILS
    val userName = "Swayam Mehta"
    val userEmail = "swayam@gmail.com"

    val categories = listOf(
        "Plumbing",
        "Electrician",
        "Cleaning",
        "Carpentry",
        "Painting"
    )

    val services = listOf(

        Service(
            1,
            "Deep House Cleaning",
            Icons.Default.CleaningServices,
            "Cleaning",
            4.8f,
            "$50/hr",
            "Professional deep cleaning for your entire home.",
            ""
        ),

        Service(
            2,
            "Kitchen Pipe Repair",
            Icons.Default.Plumbing,
            "Plumbing",
            4.5f,
            "$40/hr",
            "Fixing leaks and unclogging kitchen pipes.",
            ""
        ),

        Service(
            3,
            "Full Home Painting",
            Icons.Default.FormatPaint,
            "Painting",
            4.9f,
            "$200/room",
            "High-quality painting with premium finishes.",
            ""
        ),

        Service(
            4,
            "Electrical Wiring",
            Icons.Default.ElectricalServices,
            "Electrician",
            4.7f,
            "$60/hr",
            "Safe and reliable electrical wiring services.",
            ""
        ),

        Service(
            5,
            "Furniture Assembly",
            Icons.Default.Carpenter,
            "Carpentry",
            4.6f,
            "$35/hr",
            "Expert assembly for all types of furniture.",
            ""
        )
    )

    val bookings = listOf(

        Booking(
            1,
            "Deep House Cleaning",
            "Swayam Mehta",
            "2026-05-10",
            "10:00 AM",
            "Completed",
            "$50"
        ),

        Booking(
            2,
            "Kitchen Pipe Repair",
            "Swayam Mehta",
            "2026-05-12",
            "02:00 PM",
            "Pending",
            "$40"
        )
    )

    val jobRequests = listOf(

        JobRequest(
            1,
            "Swayam Mehta",
            "Cleaning",
            "LPU Punjab",
            "Tomorrow, 10 AM",
            "Pending"
        ),

        JobRequest(
            2,
            "Swayam Mehta",
            "Plumbing",
            "LPU Punjab",
            "May 15, 3 PM",
            "Pending"
        )
    )
}