package ai.hemton.dreamsky

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                DreamSkyHome()
            }
        }
    }
}

@Composable
private fun DreamSkyHome() {
    val skyTop = Color(0xFFEAF7FF)
    val skyBottom = Color(0xFF9DD8F5)
    val ink = Color(0xFF173B55)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(skyTop, Color(0xFFC8EAFE), skyBottom)))
    ) {
        Box(
            modifier = Modifier
                .size(220.dp)
                .align(Alignment.TopEnd)
                .padding(top = 34.dp, end = 18.dp)
                .clip(CircleShape)
                .background(Color.White.copy(alpha = 0.24f))
                .blur(28.dp)
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 34.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "SUNDAY, DECEMBER 6",
                color = ink.copy(alpha = 0.72f),
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                letterSpacing = 2.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "10:08",
                color = ink,
                fontSize = 68.sp,
                fontWeight = FontWeight.Light,
                letterSpacing = (-2).sp
            )

            Spacer(modifier = Modifier.height(28.dp))

            GlassPanel {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.Start
                ) {
                    Text(
                        text = "DREAM SKY",
                        color = ink.copy(alpha = 0.66f),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 2.sp
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "A calmer space.",
                        color = ink,
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Medium
                    )
                    Text(
                        text = "Your day, beautifully organised.",
                        color = ink.copy(alpha = 0.72f),
                        fontSize = 14.sp
                    )
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            GlassPanel {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    DockItem("Phone", "P", ink)
                    DockItem("Messages", "M", ink)
                    DockItem("Browser", "B", ink)
                    DockItem("Camera", "C", ink)
                }
            }

            Spacer(modifier = Modifier.height(14.dp))
            Text(
                text = "HEMTON OS",
                color = ink.copy(alpha = 0.55f),
                fontSize = 10.sp,
                fontWeight = FontWeight.SemiBold,
                letterSpacing = 2.sp
            )
        }
    }
}

@Composable
private fun GlassPanel(content: @Composable () -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(28.dp),
        color = Color.White.copy(alpha = 0.38f),
        shadowElevation = 8.dp,
        tonalElevation = 0.dp
    ) {
        Box(
            modifier = Modifier
                .background(Color.White.copy(alpha = 0.10f))
                .padding(20.dp)
        ) {
            content()
        }
    }
}

@Composable
private fun DockItem(label: String, symbol: String, ink: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(Color.White.copy(alpha = 0.62f)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = symbol,
                color = ink,
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(text = label, color = ink.copy(alpha = 0.78f), fontSize = 10.sp)
    }
}
