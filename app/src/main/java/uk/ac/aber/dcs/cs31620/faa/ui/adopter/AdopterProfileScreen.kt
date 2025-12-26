package uk.ac.aber.dcs.cs31620.faa.ui.adopter

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import uk.ac.aber.dcs.cs31620.faa.model.CatsViewModel
import uk.ac.aber.dcs.cs31620.faa.R
import uk.ac.aber.dcs.cs31620.faa.model.*



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdopterProfileScreen(
    navController: NavHostController,
    catsViewModel: CatsViewModel
) {
    var address by remember { mutableStateOf(catsViewModel.adopterAddress) }
    var phone by remember { mutableStateOf(catsViewModel.adopterPhone) }
    var region by remember { mutableStateOf(catsViewModel.adopterRegion) }
    var lat by remember {
        mutableStateOf(if (catsViewModel.adopterAddress.isEmpty()) "" else catsViewModel.adopterLatitude.toString())
    }
    var lon by remember {
        mutableStateOf(if (catsViewModel.adopterAddress.isEmpty()) "" else catsViewModel.adopterLongitude.toString())
    }

    var showCoordinates by remember { mutableStateOf(true) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Edit Profile") },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(horizontal = 24.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(16.dp))
            //headpictrue
            Image(
                painter = painterResource(id = R.drawable.kitten_small),
                contentDescription = "Profile Picture",
                modifier = Modifier
                    .size(100.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(32.dp))

            ProfileInputField(label = "Username", value = "Ruotong", onValueChange = {})
            ProfileInputField(label = "Number", value = phone, onValueChange = { phone = it })
            ProfileInputField(label = "Email", value = "ruh23@aber.ac.uk", onValueChange = {})

            ProfileInputField(
                label = "Location",
                value = address,
                onValueChange = { address = it },
                trailingIcon = {
                    IconButton(onClick = {
                        address = "Aberystwyth University"
                        lat = "52.415"
                        lon = "-4.083"
                        showCoordinates = true
                    }) {
                        Icon(
                            imageVector = Icons.Default.MyLocation,
                            contentDescription = "Locate",
                            tint = Color.Gray
                        )
                    }
                }
            )

            if (showCoordinates) {
                ProfileInputField(label = "Lat", value = lat, onValueChange = { lat = it })
                ProfileInputField(label = "Long", value = lon, onValueChange = { lon = it })
            }

            Spacer(modifier = Modifier.weight(1f))

            //save button
            Button(
                onClick = {
                    catsViewModel.updateAdopterDetails(
                        address, phone, region,
                        lat.toDoubleOrNull() ?: 52.415,
                        lon.toDoubleOrNull() ?: -4.083
                    )
                    navController.navigateUp()
                },
                modifier = Modifier
                    .padding(vertical = 32.dp)
                    .height(50.dp)
                    .width(120.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Black),
                shape = RoundedCornerShape(25.dp)
            ) {
                Text("Save", color = Color.White, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun ProfileInputField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    trailingIcon: @Composable (() -> Unit)? = null
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            modifier = Modifier.width(100.dp),
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp
        )
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            trailingIcon = trailingIcon,
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color.Gray,
                unfocusedBorderColor = Color.LightGray
            )
        )
    }
}


            /*
            OutlinedTextField(
                value = address,
                onValueChange = { address = it },
                label = { Text("Address / Location") },
                modifier = Modifier.fillMaxWidth(),
                trailingIcon = {
                    IconButton(onClick = {
                        lat = "52.415" // 默认纬度
                        lon = "-4.083" // 默认经度
                        showCoordinates = true
                    }) {
                        Icon(
                            imageVector = Icons.Default.MyLocation,
                            contentDescription = "Locate Me"
                        )
                    }
                }
            )

            OutlinedTextField(value = phone, onValueChange = { phone = it }, label = { Text("Phone Number") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = region, onValueChange = { region = it }, label = { Text("Region") }, modifier = Modifier.fillMaxWidth())

        OutlinedTextField(value = address, onValueChange = { address = it }, label = { Text("Address") }, modifier = Modifier.fillMaxWidth())

        OutlinedTextField(value = lat, onValueChange = { lat = it }, label = { Text("Latitude") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = lon, onValueChange = { lon = it }, label = { Text("Longitude") }, modifier = Modifier.fillMaxWidth())


            if (showCoordinates || (lat != "0.0" && lon != "0.0")) {
                OutlinedTextField(
                    value = lat,
                    onValueChange = { lat = it },
                    label = { Text("Latitude") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = lon,
                    onValueChange = { lon = it },
                    label = { Text("Longitude") },
                    modifier = Modifier.fillMaxWidth()
                )
            }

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
        }*/
