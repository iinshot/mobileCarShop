package com.example.carshopapp.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.carshopapp.R
import com.example.carshopapp.data.local.SessionStore
import com.example.carshopapp.ui.theme.RoleAdmin
import com.example.carshopapp.ui.theme.RoleGuest
import com.example.carshopapp.ui.theme.RoleUser

@Composable
fun RoleBadge(role: String, modifier: Modifier = Modifier) {
    val (color, labelRes) = when (role) {
        SessionStore.ROLE_ADMIN -> RoleAdmin to R.string.role_admin
        SessionStore.ROLE_USER -> RoleUser to R.string.role_user
        else -> RoleGuest to R.string.role_guest
    }
    Text(
        text = stringResource(labelRes),
        color = Color.White,
        maxLines = 1,
        softWrap = false,
        style = MaterialTheme.typography.labelLarge,
        modifier = modifier
            .clip(RoundedCornerShape(50))
            .background(color)
            .padding(horizontal = 12.dp, vertical = 6.dp)
    )
}
