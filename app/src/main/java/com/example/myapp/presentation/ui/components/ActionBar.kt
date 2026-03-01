package com.example.myapp.presentation.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.myapp.R
import com.example.myapp.presentation.navigation.Screen


@Preview(showBackground = true)
@Composable
fun ActionBarPreview() {

}
@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun ActionBar(
    navController: NavController,
    route: String?
)  {
    BottomAppBar(
        actions = {
            Row (
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                Image(
                    modifier = Modifier
                        .size(75.dp)
                        .clickable(
                            onClick = {
                                if (route != Screen.Main.route) {
                                    navController.navigate(Screen.Main.route)
                                }
                            }
                        ),
                    painter = painterResource(
                        id = if (route == Screen.Main.route) {
                            R.drawable.group11
                        }
                        else {
                            R.drawable.group12
                        }
                    ),
                    contentDescription = "Imagen de ejemplo",
                    contentScale = ContentScale.FillWidth
                )
                Image(
                    modifier = Modifier
                        .size(75.dp)
                        .clickable(
                            onClick = {
                                if (route != Screen.Cupones.route) {
                                    navController.navigate(Screen.Cupones.route)
                                }
                            }
                        ),
                    painter = painterResource(
                        id = if (route == Screen.Cupones.route) {
                            R.drawable.group17
                        }
                        else {
                            R.drawable.group8
                        }
                    ),
                    contentDescription = "Imagen de ejemplo",
                    contentScale = ContentScale.FillWidth

                )
                Image(
                    modifier = Modifier.
                        size(75.dp)
                        .clickable(
                            onClick = {
                                if (route != Screen.Pedir.route) {
                                    navController.navigate(Screen.Pedir.route)
                                }
                            }
                        ),
                    painter = painterResource(
                        id = if (route == Screen.Pedir.route) {
                            R.drawable.group18
                        }
                        else {
                            R.drawable.group9
                        }
                    ),
                    contentDescription = "Imagen de ejemplo",
                    contentScale = ContentScale.FillWidth

                )
                Image(
                    modifier = Modifier
                        .size(75.dp)
                        .clickable(
                            onClick = {
                                if (route != Screen.Menu.route) {
                                    navController.navigate(Screen.Menu.route)
                                }
                            }
                        ),
                    painter = painterResource(
                        id = if (route == Screen.Menu.route) {
                            R.drawable.group16
                        }
                        else {
                            R.drawable.group7
                        }
                    ),
                    contentDescription = "Imagen de ejemplo",
                    contentScale = ContentScale.FillWidth

                )
                Image(
                    modifier = Modifier
                        .size(75.dp)
                        .clickable(
                            onClick = {
                                if (route != Screen.MasMenu.route) {
                                    navController.navigate(Screen.MasMenu.route)
                                }
                            }
                        ),
                    painter = painterResource(
                        id = if (route == Screen.MasMenu.route) {
                            R.drawable.group19
                        }
                        else {
                            R.drawable.group10
                        }
                    ),
                    contentDescription = "Imagen de ejemplo",
                    contentScale = ContentScale.FillWidth,
                )
            }
        }
    )
}