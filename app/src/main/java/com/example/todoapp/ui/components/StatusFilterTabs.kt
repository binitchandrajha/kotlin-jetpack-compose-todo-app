package com.example.todoapp.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.HourglassEmpty
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.todoapp.model.TodoFilter
import com.example.todoapp.ui.theme.AppPrimary
import com.example.todoapp.ui.theme.FilterTabBackground

private data class FilterTabSpec(val filter: TodoFilter, val label: String, val icon: ImageVector)

private val filterTabs = listOf(
    FilterTabSpec(TodoFilter.ALL, "All", Icons.Default.Assignment),
    FilterTabSpec(TodoFilter.DONE, "Done", Icons.Default.CheckCircle),
    FilterTabSpec(TodoFilter.PENDING, "Pending", Icons.Default.HourglassEmpty)
)

@Composable
fun StatusFilterTabs(
    selected: TodoFilter,
    onSelect: (TodoFilter) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(FilterTabBackground, RoundedCornerShape(12.dp))
            .padding(4.dp)
    ) {
        filterTabs.forEach { tab ->
            val isSelected = tab.filter == selected
            Row(
                modifier = Modifier
                    .weight(1f)
                    .clickable { onSelect(tab.filter) }
                    .background(
                        if (isSelected) Color.White else Color.Transparent,
                        RoundedCornerShape(10.dp)
                    )
                    .padding(vertical = 10.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = tab.icon,
                    contentDescription = tab.label,
                    tint = if (isSelected) AppPrimary else Color.Gray,
                    modifier = Modifier.size(18.dp)
                )
                Text(
                    text = tab.label,
                    color = if (isSelected) AppPrimary else Color.Gray,
                    fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(start = 6.dp)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun StatusFilterTabsPreview() {
    StatusFilterTabs(selected = TodoFilter.ALL, onSelect = {})
}
