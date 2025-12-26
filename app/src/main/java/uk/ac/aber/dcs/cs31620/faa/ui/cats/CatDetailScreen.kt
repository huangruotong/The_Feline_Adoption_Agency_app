package uk.ac.aber.dcs.cs31620.faa.ui.cats
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import uk.ac.aber.dcs.cs31620.faa.model.CatsViewModel
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.StarBorder
import androidx.compose.ui.Alignment
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.sp
import uk.ac.aber.dcs.cs31620.faa.R
import uk.ac.aber.dcs.cs31620.faa.model.Cat


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CatDetailScreenTopLevel(
    catId : Int,
    viewModel : CatsViewModel,
    navController: NavHostController
) {
    val cat = viewModel.getCatById(catId)

    Scaffold (
        topBar = {
            CenterAlignedTopAppBar(
                title = {Text(cat?.name ?:"Cat Details")},
                navigationIcon = {
                    IconButton(onClick = {navController.navigateUp()}) {
                        Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = {
                        /* g更多功能 option detail*/
                    }) {
                        Icon(imageVector = Icons.Default.MoreVert, contentDescription = null )
                    }
                }
            )
        }
    ) { innerPadding ->
        cat?.let {
            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
            ) {
                //cat pictrue
                androidx.compose.foundation.Image(
                    painter = painterResource(id = R.drawable.cat1),
                    contentDescription = null,
                    modifier = Modifier.fillMaxWidth().height(300.dp),
                    contentScale = ContentScale.Crop
                )

                //Icon
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = it.name, fontSize = 48.sp, fontWeight = FontWeight.Normal)
                        Spacer(modifier = Modifier.weight(1f))
                        Icon(
                            Icons.Outlined.FavoriteBorder,
                            contentDescription = null,
                            modifier = Modifier.size(32.dp)
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Icon(
                            Icons.Outlined.StarBorder,
                            contentDescription = null,
                            modifier = Modifier.size(32.dp)
                        )
                    }

                    //location
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Default.LocationOn,
                            contentDescription = null,
                            tint = Color.Gray,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(text = " Penglais, Aberystwyth", color = Color.Gray, fontSize = 14.sp)
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                        //information
                        Text(
                            text = "Information",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.SemiBold
                        )
                        Box(
                            modifier = Modifier.fillMaxWidth().border(1.dp, Color.Black)
                                .padding(8.dp)
                        ) {
                            Column {
                                Text("Breed: ${it.breed}")
                                Text("Gender: ${it.gender}")
                                Text("Age: ${if (it.isKitten()) "Kitten" else "Adult"}")
                                Text("Health Staus: Healthy")
                            }
                        }

                        //description
                        Text(
                            text = "Description",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.SemiBold
                        )
                        Box(
                            modifier = Modifier.fillMaxWidth().height(100.dp)
                                .border(1.dp, Color.Black).padding(8.dp)
                        ) {
                            Text(
                                text = it.description,
                                style = MaterialTheme.typography.bodyLarge,
                                lineHeight = 24.sp
                            )
                        }
                        Spacer(modifier = Modifier.height(16.dp))

                        //fosterer link
                    if (viewModel.isAdopterLoggedIn) {
                        Row {
                            Text("Fosterer: ", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                            Text(
                                text = "Ruotong",
                                modifier = Modifier.clickable {
                                    navController.navigate("fosterer_cats/${it.fostererId}")
                                },
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp,
                                textDecoration = TextDecoration.Underline
                            )
                        }
                    } else {
                        Text("Log in to see fosterer details",
                            color = Color.Gray,
                            fontSize = 14.sp)
                    }
                        /*Row {
                            Text("Fosterer: ", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                            Text(
                                text = "Ruotong",
                                modifier = Modifier.clickable{
                                    navController.navigate("fosterer_cats/${it.fostererId}")
                                },
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp,
                                textDecoration = TextDecoration.Underline
                            )
                        }*/
                    }
                }
            }
    }
}

@Composable
fun InfoCard(label: String, value: String){
    Surface (
        tonalElevation = 2.dp,
        shape = MaterialTheme.shapes.medium,
        modifier = Modifier.width(150.dp)
    ){
        Column (modifier = Modifier.padding(12.dp)){
            Text(text = label, style = MaterialTheme.typography.labelMedium)
            Text(text = value, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        }
    }
}


