package uk.ac.aber.dcs.cs31620.faa.ui.fosterers

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.room.util.TableInfo
import uk.ac.aber.dcs.cs31620.faa.model.Cat
import uk.ac.aber.dcs.cs31620.faa.model.CatsViewModel
import uk.ac.aber.dcs.cs31620.faa.model.Fosterer
import uk.ac.aber.dcs.cs31620.faa.ui.components.TopLevelScaffold
import uk.ac.aber.dcs.cs31620.faa.ui.navigation.Screen
import androidx.compose.foundation.lazy.items
import uk.ac.aber.dcs.cs31620.faa.ui.components.CatCard


@Composable
fun FostererCatsScreen(
    navController: NavHostController,
    catsViewModel: CatsViewModel,
    fostererId: Int
){
    val cats = catsViewModel.getCatsByFosterer(fostererId)
    val coroutineScope = rememberCoroutineScope()

    TopLevelScaffold(
        navController = navController,
        coroutineScope = coroutineScope
    ){
        innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding).fillMaxSize()
        ){
            Text(
                text = "cats cards for by",
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.padding(16.dp)
            )

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ){
                items(cats){ cat ->
                    CatCard(
                        cat = cat,
                        selectAction = {
                            navController.navigate(Screen.CatDetail.route + "/${cat.id}")
                        }
                    )
                }

            }
        }
    }
}



