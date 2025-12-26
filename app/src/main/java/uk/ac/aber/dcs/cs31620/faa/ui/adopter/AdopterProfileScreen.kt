package uk.ac.aber.dcs.cs31620.faa.ui.adopter

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import uk.ac.aber.dcs.cs31620.faa.model.CatsViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdopterProfileScreen(
    navController: NavHostController,
    catsViewModel: CatsViewModel
){
    var address by remember { mutableStateOf(catsViewModel.adopterAddress) }
    var phone by remember { mutableStateOf(catsViewModel.adopterPhone) }
    var region by remember { mutableStateOf(catsViewModel.adopterRegion) }
    var lat by remember { mutableStateOf(catsViewModel.adopterLatitude.toString()) }
    var lon by remember { mutableStateOf(catsViewModel.adopterLongitude.toString()) }

    Scaffold (
        topBar = {
            CenterAlignedTopAppBar(
                title = {Text ("Update Profile")},
                navigationIcon = {
                    IconButton(onClick = {navController.navigateUp()}) {
                        Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) {padding ->
        Column (
            modifier = Modifier
            .padding(padding)
            .padding(16.dp)
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ){
        OutlinedTextField(value = address, onValueChange = { address = it }, label = { Text("Address") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = phone, onValueChange = { phone = it }, label = { Text("Phone Number") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = region, onValueChange = { region = it }, label = { Text("Region") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = lat, onValueChange = { lat = it }, label = { Text("Latitude") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = lon, onValueChange = { lon = it }, label = { Text("Longitude") }, modifier = Modifier.fillMaxWidth())

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                catsViewModel.updateAdopterDetails(
                    address,
                    phone,
                    region,
                    lat.toDoubleOrNull() ?: 52.415,
                    lon.toDoubleOrNull() ?: -4.083
                )
                navController.navigateUp()
            },
            modifier = Modifier.fillMaxWidth()
        ){
            Text("Save Changes")
        }
    }
    }
}