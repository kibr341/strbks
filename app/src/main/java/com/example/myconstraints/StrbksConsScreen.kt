package com.example.myconstraints

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun StrbksConsScreen() {
    val name = remember { mutableStateOf("ALL") }

    // Use a parent Column to stack elements vertically and prevent overlapping
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Header Section
        Text(
            text = "Your Duties",
            modifier = Modifier.fillMaxWidth(),
            fontSize = 34.sp
        )
        Text(
            text = "you have 3 task remaining",
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)
        )

        // Filter Tabs Section
        // Replaced Text elements with Buttons to provide a clickable format
        Row(
            modifier = Modifier.fillMaxWidth(),
            // spacedBy adds a gap between the buttons
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(onClick = { name.value = "ALL" }, modifier = Modifier.weight(1f)) {
                Text("ALL")
            }
            Button(onClick = { name.value = "Today" }, modifier = Modifier.weight(1f)) {
                Text("Today")
            }
            Button(onClick = { name.value = "Upcoming" }, modifier = Modifier.weight(1f)) {
                Text("Upcoming")
            }
        }

        //Colum(modifier = Modifier.fillMaxWidth().padding(top = 16.dp)) {
            Column {
                Button(onClick = {}) {
                    TaskItem(
                        title = "Safety Compliance",
                        subtitle = "Assigned by HR • Priority",
                        icon = Icons.Filled.Warning,
                        color = Color(0xFFFFC107),
                        dueText = "Due 5 p.m",
                        hasNotification = true
                    )
                }
                Spacer(Modifier.fillMaxWidth().padding(top=26.dp))

                Button(onClick = {}) {
                    TaskItem(
                        title = "Daily Report",
                        subtitle = "Recurring • Self",
                        icon = Icons.Filled.Check,
                        color = Color(0xFF2196F3),
                        dueText = "Today",
                        hasNotification = false
                    )
                }
                Spacer(Modifier.fillMaxWidth().padding(top=26.dp))
                Button(onClick = {}) {
                    TaskItem(
                        title = "Monthly review",
                        subtitle = "Manager Request",
                        icon = Icons.Filled.DateRange,
                        color = Color(0xFF4CAF50),
                        dueText = "October 30",
                        hasNotification = false
                    )
                }
            }
        }
    }
//}

@Composable
fun TaskItem(
    title: String,
    subtitle: String,
    icon: ImageVector,
    color: Color,
    dueText: String,
    hasNotification: Boolean

) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = color,
            modifier = Modifier.size(24.dp)
        )
        Column(modifier = Modifier.weight(1f)) {
            Text(text = title, fontSize = 18.sp)
            Text(text = subtitle, fontSize = 14.sp, color = Color.Gray)
        }
        Text(text = dueText, fontSize = 14.sp)
    }
}
