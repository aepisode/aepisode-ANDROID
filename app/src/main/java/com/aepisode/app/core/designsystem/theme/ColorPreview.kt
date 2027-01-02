package com.aepisode.app.core.designsystem.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

/** Color, ComponentColor 프리뷰에서 같이 쓰는 색상칩 목록입니다. */
@Composable
internal fun ColorGroupPreview(
    colorGroups: List<Pair<String, List<Pair<String, Color>>>>,
) {
    Column(
        modifier = Modifier
            .background(AepisodeTheme.colors.backgroundWhite)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        colorGroups.forEach { (groupName, items) ->
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(text = groupName, style = AepisodeTheme.typography.body16B)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items.forEach { (name, color) ->
                        Column {
                            Box(
                                modifier = Modifier
                                    .size(64.dp)
                                    .background(color = color, shape = RoundedCornerShape(8.dp))
                                    .border(
                                        width = 1.dp,
                                        color = AepisodeTheme.colors.lineDivider,
                                        shape = RoundedCornerShape(8.dp),
                                    ),
                            )
                            Text(text = name, style = AepisodeTheme.typography.caption12R)
                        }
                    }
                }
            }
        }
    }
}
