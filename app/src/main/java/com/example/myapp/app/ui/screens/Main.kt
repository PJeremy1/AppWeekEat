package com.example.myapp.app.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.myapp.app.navigation.Screen
import com.example.myapp.app.ui.components.ExpandableItem
import com.example.myapp.app.viewmodel.MainScreenViewModel


@Preview(showBackground = true)
@Composable
fun MainPreview() {
    Main(rememberNavController())
}
@Composable
fun Main() {

}