package com.example.sahyadrisamrakshane.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sahyadrisamrakshane.ui.theme.*

/** Leaf icon used on the login / splash screen */
@Composable
fun SahyadriMark(size: Int = 80) {
    Box(
        modifier = Modifier.size(size.dp).background(ForestGreen, CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.size((size * 0.65f).dp)) {
            val w = this.size.width
            val h = this.size.height
            // Leaf shape
            val leaf = Path().apply {
                moveTo(w / 2f, 0f)
                cubicTo(w * 0.18f, h * 0.3f, 0f, h * 0.52f, w * 0.22f, h * 0.65f)
                cubicTo(w * 0.36f, h * 0.72f, w * 0.46f, h * 0.52f, w / 2f, h * 0.40f)
                cubicTo(w * 0.54f, h * 0.52f, w * 0.64f, h * 0.72f, w * 0.78f, h * 0.65f)
                cubicTo(w, h * 0.52f, w * 0.82f, h * 0.3f, w / 2f, 0f)
                close()
            }
            drawPath(leaf, Cream)
            // Stem
            drawLine(Cream, Offset(w / 2f, h * 0.4f), Offset(w / 2f, h), strokeWidth = 7f)
        }
    }
}

@Composable
fun SectionHeading(text: String) {
    Spacer(Modifier.height(6.dp))
    Text(
        text.uppercase(),
        color = ForestGreen,
        fontSize = 13.sp,
        fontWeight = FontWeight.Bold,
        letterSpacing = androidx.compose.ui.unit.TextUnit(1.2f, androidx.compose.ui.unit.TextUnitType.Sp)
    )
}

@Composable
fun HorizontalDividerLabel(label: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Box(Modifier.weight(1f).height(1.dp).background(LightGreen))
        Text(label, color = MediumGrey, fontSize = 12.sp, fontWeight = FontWeight.Bold)
        Box(Modifier.weight(1f).height(1.dp).background(LightGreen))
    }
}
