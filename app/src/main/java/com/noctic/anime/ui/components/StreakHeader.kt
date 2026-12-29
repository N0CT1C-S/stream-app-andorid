package com.noctic.anime.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Bolt
import androidx.compose.material.icons.outlined.LocalFireDepartment
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.noctic.anime.ui.theme.BorderSubtle
import com.noctic.anime.ui.theme.PureBlack
import com.noctic.anime.ui.theme.PureWhite
import com.noctic.anime.ui.theme.SurfaceDark

@Composable
fun StreakHeader(
    logoResId: Int,
    streakDays: Int,
    level: Int,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(PureBlack)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Image(
            painter = painterResource(id = logoResId),
            contentDescription = "Logo",
            colorFilter = ColorFilter.tint(PureWhite),
            modifier = Modifier.size(28.dp)
        )

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            StatBadge(
                icon = Icons.Outlined.LocalFireDepartment,
                label = "${streakDays}D"
            )
            StatBadge(
                icon = Icons.Outlined.Bolt,
                label = "LVL $level"
            )
        }
    }
}

@Composable
private fun StatBadge(
    icon: ImageVector,
    label: String
) {
    Surface(
        color = SurfaceDark,
        shape = RoundedCornerShape(4.dp),
        border = BorderStroke(1.dp, BorderSubtle)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = PureWhite,
                modifier = Modifier.size(14.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium
            )
        }
    }
}
