package org.delcom.pam_p3_ifs23010.ui.components

import android.content.res.Configuration
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Nature
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Nature
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import org.delcom.pam_p3_ifs23010.helper.ConstHelper
import org.delcom.pam_p3_ifs23010.helper.RouteHelper
import org.delcom.pam_p3_ifs23010.ui.theme.DelcomTheme
import org.delcom.pam_p3_ifs23010.ui.theme.ForestGreen
import org.delcom.pam_p3_ifs23010.ui.theme.InkBlack
import org.delcom.pam_p3_ifs23010.ui.theme.LeatherBrown
import org.delcom.pam_p3_ifs23010.ui.theme.OldParchment
import org.delcom.pam_p3_ifs23010.ui.theme.PaperWhite



sealed class MenuBottomNav(
    val route: String,
    val title: String,
    val icon: ImageVector,
    val iconActive: ImageVector,
) {
    object Home : MenuBottomNav(ConstHelper.RouteNames.Home.path, "Home", Icons.Outlined.Home, Icons.Filled.Home)
    object Novels : MenuBottomNav(ConstHelper.RouteNames.Novels.path, "Novels", Icons.Outlined.Nature, Icons.Filled.Nature)
    object Profile : MenuBottomNav(ConstHelper.RouteNames.Profile.path, "Profile", Icons.Outlined.Person, Icons.Filled.Person)
}

@Composable
fun BottomNavComponent(navController: NavHostController) {
    val items: List<MenuBottomNav> = listOf(
        MenuBottomNav.Home,
        MenuBottomNav.Novels,
        MenuBottomNav.Profile,
    )

    val currentRoute = navController.currentDestination?.route

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(
                elevation = 16.dp,
                shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
                spotColor = LeatherBrown.copy(alpha = 0.4f) // Shadow kecokelatan hangat
            ),
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
        color = OldParchment // Menggunakan warna kertas tua
    ) {
        NavigationBar(
            containerColor = OldParchment,
            modifier = Modifier.height(100.dp),
            tonalElevation = 0.dp
        ) {
            items.forEachIndexed { _, screen ->
                val selected = currentRoute?.contains(screen.route) == true

                val animatedHeight by animateDpAsState(
                    targetValue = if (selected) 56.dp else 48.dp,
                    label = "navigationHeight"
                )

                NavigationBarItem(
                    selected = selected,
                    onClick = {
                        RouteHelper.to(navController, screen.route, true)
                    },
                    icon = {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            NavigationIcon(
                                selected = selected,
                                screen = screen,
                                hasNotification = false
                            )
                        }
                    },
                    modifier = Modifier
                        .height(animatedHeight)
                        .padding(vertical = if (selected) 0.dp else 4.dp),
                    alwaysShowLabel = true,
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = LeatherBrown,
                        selectedTextColor = LeatherBrown,
                        unselectedIconColor = InkBlack.copy(alpha = 0.4f),
                        unselectedTextColor = InkBlack.copy(alpha = 0.4f),
                        indicatorColor = Color.Transparent
                    )
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NavigationIcon(
    selected: Boolean,
    screen: MenuBottomNav,
    hasNotification: Boolean = false
) {
    Box(
        modifier = Modifier.size(48.dp),
        contentAlignment = Alignment.Center
    ) {
        // Efek "Stamp" atau penekanan untuk icon aktif
        if (selected) {
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .clip(RoundedCornerShape(12.dp))
                    .background(
                        PaperWhite // Warna kertas yang lebih bersih saat aktif
                    )
                    .border(
                        width = 1.5.dp,
                        color = LeatherBrown.copy(alpha = 0.6f),
                        shape = RoundedCornerShape(12.dp)
                    )
            )
        }

        BadgedBox(
            badge = {
                if (hasNotification && !selected) {
                    Badge(
                        modifier = Modifier
                            .size(8.dp)
                            .offset(x = 6.dp, y = (-6).dp),
                        containerColor = ForestGreen // Badge hijau hutan
                    )
                }
            }
        ) {
            Icon(
                imageVector = if (selected) screen.iconActive else screen.icon,
                contentDescription = screen.title,
                modifier = Modifier.size(24.dp),
                tint = if (selected) LeatherBrown else InkBlack
            )
        }
    }
}

// --- Preview Section ---

@Preview(showBackground = true, name = "Ancient Library Theme")
@Composable
fun PreviewBottomNavComponent() {
    val navController = rememberNavController()

    DelcomTheme(darkTheme = false) { // Tema ini lebih cocok di Light Mode
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = OldParchment
        ) {
            Column(
                modifier = Modifier.background(OldParchment)
            ) {
                Box(modifier = Modifier.weight(1f).fillMaxWidth())

                BottomNavComponent(
                    navController = navController
                )
            }
        }
    }
}