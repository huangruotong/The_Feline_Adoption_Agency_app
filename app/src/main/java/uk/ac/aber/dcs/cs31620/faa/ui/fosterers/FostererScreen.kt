package uk.ac.aber.dcs.cs31620.faa.ui.fosterers

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import uk.ac.aber.dcs.cs31620.faa.model.CatsViewModel
import uk.ac.aber.dcs.cs31620.faa.ui.components.FostererItem
import uk.ac.aber.dcs.cs31620.faa.ui.components.TopLevelScaffold
import androidx.compose.runtime.getValue
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.filled.LibraryAddCheck
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.navigation.NavHostController
import uk.ac.aber.dcs.cs31620.faa.model.Fosterer
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp


@Composable
fun FostererScreen(
    navController: NavHostController,
    catsViewModel: CatsViewModel
){
    val fosterers by catsViewModel.fostererList.observeAsState(listOf())
    val coroutineScope = androidx.compose.runtime.rememberCoroutineScope()
    //val sortedFosterer = catsViewModel.getSortedFosterers(fosterers)
    var showRadiusDialog by remember { mutableStateOf(false)}
    var selectRadius by remember{ mutableStateOf(10) }

    val displayedFosterers = remember(fosterers, selectRadius) {
        fosterers.filter { fosterer ->
            catsViewModel.calculateDistanceTo(fosterer) <= selectRadius
        }.sortedBy {
            catsViewModel.calculateDistanceTo(it)
        }
    }

    TopLevelScaffold(
        navController = navController,
        catsViewModel = catsViewModel,
        coroutineScope = coroutineScope
    ){
        innerPadding ->
        Column (modifier = Modifier.padding(innerPadding)
        ){
            Surface(
                modifier = Modifier.padding(start = 20.dp, top = 16.dp, bottom = 8.dp).clickable{ showRadiusDialog = true},
                shape = RoundedCornerShape(20.dp),
                color = Color(0xFFFFEBE6)
            ) {
                Text(
                    text = "Search: ${selectRadius}mi",
                    style = MaterialTheme.typography.labelLarge.copy(
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    ),
                    modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp),
                )
            }

            LazyColumn (
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = 16.dp)
            ){
                items(displayedFosterers) { fosterer ->
                    FostererItem(
                        fosterer = fosterer,
                        onClick = {
                            navController.navigate("fosterer_cats/${fosterer.id}")
                        }
                    )
                }
            }
        }
    }

    if (showRadiusDialog){
        var tempRadius by remember { mutableStateOf(selectRadius.toFloat()) }

        AlertDialog(
            onDismissRequest = {showRadiusDialog = false},
            icon = {
                androidx.compose.material3.Icon(
                    imageVector = androidx.compose.material.icons.Icons.Default.LibraryAddCheck,
                    contentDescription = null
                )
            },
            title = {
                Text(
                    text = "Distance to travel",
                    style = MaterialTheme.typography.headlineSmall
                )
            },
            text = {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "indcate how far",
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )
                    Text(
                        text = "${tempRadius.toInt()} miles",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.primary
                    )

                    androidx.compose.material3.Slider(
                        value = tempRadius,
                        onValueChange = { tempRadius = it },
                        valueRange = 0f..100f,
                        steps = 19,
                        modifier = Modifier.padding(horizontal = 8.dp)
                    )
                }
            },

            confirmButton = {
                TextButton(onClick = {
                    selectRadius = tempRadius.toInt()
                    showRadiusDialog = false
                }) {
                    Text("confirm", fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = {showRadiusDialog = false}) {
                    Text("Dismiss")
                }
            }
        )
    }
}
