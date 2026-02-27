package org.delcom.pam_p3_ifs23010.ui.components

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Key
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import org.delcom.pam_p3_ifs23010.helper.ConstHelper
import org.delcom.pam_p3_ifs23010.helper.RouteHelper
import org.delcom.pam_p3_ifs23010.ui.theme.DelcomTheme
import androidx.compose.foundation.border

import org.delcom.pam_p3_ifs23010.ui.theme.ForestGreen
import org.delcom.pam_p3_ifs23010.ui.theme.InkBlack
import org.delcom.pam_p3_ifs23010.ui.theme.LeatherBrown
import org.delcom.pam_p3_ifs23010.ui.theme.OldParchment
import org.delcom.pam_p3_ifs23010.ui.theme.PaperWhite


data class TopAppBarMenuItem(
    val text: String,
    val icon: ImageVector,
    val route: String? = null,
    val onClick: (() -> Unit)? = null,
    val isDestructive: Boolean = false
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopAppBarComponent(
    navController: NavHostController,
    title: String = "Home",
    showBackButton: Boolean = true,
    showMenu: Boolean = true,
    customMenuItems: List<TopAppBarMenuItem>? = null,
    onBackClick: (() -> Unit)? = null,
    elevation: Int = 4,
    withSearch: Boolean = false,
    searchQuery: String = "",
    onSearchQueryChange: (String) -> Unit = {},
) {
    var expanded by remember { mutableStateOf(false) }
    var isSearching by remember { mutableStateOf(false) }
    val queryFocusRequester = remember { FocusRequester() }

    fun setExpandState(state: Boolean) { expanded = state }
    fun setSearchState(state: Boolean) { isSearching = state }

    val defaultMenuItems = listOf(
        TopAppBarMenuItem(
            text = "Profile",
            icon = Icons.Filled.Person,
            route = ConstHelper.RouteNames.Profile.path
        ),
    )

    val menuItems = customMenuItems ?: defaultMenuItems

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(
                elevation = elevation.dp,
                shape = RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp),
                spotColor = LeatherBrown.copy(alpha = 0.3f) // Shadow hangat
            ),
        shape = RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp),
        color = OldParchment, // Menggunakan warna kertas tua
        tonalElevation = elevation.dp
    ) {
        TopAppBar(
            title = {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Start
                ) {
                    if (showBackButton && !isSearching) {
                        IconButton(
                            onClick = { onBackClick?.invoke() ?: RouteHelper.back(navController) },
                            modifier = Modifier.size(40.dp)
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Back",
                                tint = InkBlack
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                    }

                    if (isSearching) {
                        TextField(
                            value = searchQuery,
                            onValueChange = { onSearchQueryChange(it) },
                            placeholder = {
                                Text("Search scrolls...", color = InkBlack.copy(alpha = 0.4f))
                            },
                            singleLine = true,
                            modifier = Modifier
                                .fillMaxWidth()
                                .focusRequester(queryFocusRequester),
                            colors = TextFieldDefaults.colors(
                                focusedTextColor = InkBlack,
                                unfocusedTextColor = InkBlack,
                                focusedContainerColor = Color.Transparent,
                                unfocusedContainerColor = Color.Transparent,
                                focusedIndicatorColor = LeatherBrown,
                                unfocusedIndicatorColor = InkBlack.copy(alpha = 0.2f),
                                cursorColor = LeatherBrown
                            )
                        )

                        SideEffect { queryFocusRequester.requestFocus() }
                    } else {
                        Text(
                            text = title,
                            style = MaterialTheme.typography.headlineSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = InkBlack
                            )
                        )
                    }
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = OldParchment,
                titleContentColor = InkBlack,
                actionIconContentColor = InkBlack
            ),
            actions = {
                if (isSearching) {
                    IconButton(onClick = { setSearchState(false); onSearchQueryChange("") }) {
                        Icon(Icons.Filled.Close, "Close", tint = InkBlack)
                    }
                } else {
                    if (withSearch) {
                        IconButton(onClick = { setSearchState(true) }) {
                            Icon(Icons.Filled.Search, "Search", tint = InkBlack)
                        }
                    }

                    if (showMenu) {
                        Box {
                            IconButton(onClick = { expanded = true }) {
                                Icon(Icons.Filled.MoreVert, "Menu", tint = InkBlack)
                            }

                            DropdownMenu(
                                expanded = expanded,
                                onDismissRequest = { setExpandState(false) },
                                containerColor = PaperWhite, // Background menu putih gading kontras
                                modifier = Modifier
                                    .padding(end = 8.dp)
                                    .border(0.5.dp, LeatherBrown.copy(0.2f), RoundedCornerShape(8.dp))
                            ) {
                                menuItems.forEachIndexed { index, item ->
                                    DropdownMenuItem(
                                        text = {
                                            Row(
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                                            ) {
                                                Icon(
                                                    imageVector = item.icon,
                                                    contentDescription = item.text,
                                                    modifier = Modifier.size(20.dp),
                                                    tint = if (item.isDestructive) ForestGreen else LeatherBrown
                                                )
                                                Text(
                                                    text = item.text,
                                                    color = if (item.isDestructive) ForestGreen else InkBlack,
                                                    fontWeight = FontWeight.Medium
                                                )
                                            }
                                        },
                                        onClick = {
                                            setExpandState(false)
                                            item.route?.let { RouteHelper.to(navController, it, true) }
                                            item.onClick?.invoke()
                                        }
                                    )
                                    if (index < menuItems.size - 1) {
                                        HorizontalDivider(color = InkBlack.copy(alpha = 0.05f))
                                    }
                                }
                            }
                        }
                    }
                }
            }
        )
    }
}

@Preview(showBackground = true, name = "Ancient Library - Top Bar")
@Composable
fun PreviewTopAppBarWithBackComponent() {
    val navController = rememberNavController()
    DelcomTheme(darkTheme = false) {
        Surface(color = OldParchment) {
            TopAppBarComponent(
                navController = navController,
                title = "Ancient Archive",
                withSearch = true
            )
        }
    }
}