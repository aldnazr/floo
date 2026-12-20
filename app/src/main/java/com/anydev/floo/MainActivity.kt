package com.anydev.floo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import com.anydev.floo.core.icons.iconChatFilled
import com.anydev.floo.core.icons.iconChatOutlined
import com.anydev.floo.core.icons.iconContractFilled
import com.anydev.floo.core.icons.iconContractOutlined
import com.anydev.floo.core.icons.iconHomeFilled
import com.anydev.floo.core.icons.iconHomeOutlined
import com.anydev.floo.core.icons.iconPersonFilled
import com.anydev.floo.core.icons.iconPersonOutlined
import com.anydev.floo.core.theme.FlooTheme
import com.anydev.floo.ui.screen.HomeScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FlooTheme {
                MainApp()
            }
        }
    }
}

data class BottomNavItem(
    val label: String,
    val icon: ImageVector,
)


@Composable
fun MainApp() {
    var selectedIndex by remember() { mutableIntStateOf(0) }

    val bottomNavItems = listOf(
        BottomNavItem(
            "Beranda", if (selectedIndex == 0) iconHomeFilled
            else iconHomeOutlined
        ),
        BottomNavItem(
            "Pesanan", if (selectedIndex == 1) iconContractFilled
            else iconContractOutlined
        ),
        BottomNavItem(
            "Chat", if (selectedIndex == 2) iconChatFilled
            else iconChatOutlined
        ),
        BottomNavItem(
            "Profil", if (selectedIndex == 3) iconPersonFilled
            else iconPersonOutlined
        ),
    )

    Scaffold(modifier = Modifier.fillMaxSize(), bottomBar = {
        NavigationBar() {
            bottomNavItems.forEachIndexed { index, (val label, val icon) ->
                NavigationBarItem(
                    selectedIndex == index,
                    { selectedIndex = index },
                    { Icon(icon, label) },
                    label = { Text(label) })
            }
        }
    }) { innerPadding ->
        Box(
            Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            when (selectedIndex) {
                0 -> HomeScreen()
                1 -> Text("ABC")
                2 -> Text("BCA")
                3 -> Text("DCB")
            }
        }
    }
}