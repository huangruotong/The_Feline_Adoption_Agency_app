package uk.ac.aber.dcs.cs31620.faa.ui.cats
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import uk.ac.aber.dcs.cs31620.faa.model.CatsViewModel


@Composable
fun CatDetailScreenTopLevel(
    catId : Int,
    viewModel : CatsViewModel,
    navController: NavHostController
) {
    val cat = viewModel.getCatById(catId)

    Column(modifier = Modifier.padding(16.dp)) {
        Text(text = "Name: ${cat?.name}", style = MaterialTheme.typography.headlineLarge)
        Text(text = "Breed: ${cat?.breed}")
        Text(text = "Gender: ${cat?.gender}")
        Text(text = "Description: ${cat?.description}")
        Text(text = "DOB: ${cat?.dob}")
    }



}