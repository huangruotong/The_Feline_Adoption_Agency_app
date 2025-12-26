package uk.ac.aber.dcs.cs31620.faa.ui.authentication

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import uk.ac.aber.dcs.cs31620.faa.R
import uk.ac.aber.dcs.cs31620.faa.model.CatsViewModel
import uk.ac.aber.dcs.cs31620.faa.ui.theme.FAATheme

/**
 * Example login screen that is required for the Workshop 8
 * exercise. This is a start but would of course require
 * the behaviour (e.g. to Firebase authentication) to be implemented
 * and the inclusion of a Register button.
 * @param navController To pass through the NavHostController since navigation will be required
 * @param modifier To pass Modifier constraints through, such as inner padding
 * @author Chris Loftus
 */
@Composable
fun LoginScreen(
    navController: NavHostController,
    modifier: Modifier = Modifier,
    catsViewModel: CatsViewModel,
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    ConstraintLayout(
        modifier = modifier.padding(start = 8.dp, end = 8.dp)
    ) {
        val (emailField, passwordField, cancelButton, loginButton) = createRefs()

        OutlinedTextField(
            value = email,
            label = {
                Text(text = stringResource(R.string.login_email))
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            onValueChange = { email = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp)
                .constrainAs(emailField) {
                    top.linkTo(parent.top)
                    start.linkTo(parent.start)
                }
        )

        OutlinedTextField(
            value = password,
            label = {
                Text(text = "Password:")
            },
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            onValueChange = { password = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp)
                .constrainAs(passwordField) {
                    start.linkTo(parent.start)
                    top.linkTo(emailField.bottom)
                }
        )

        Button(
            onClick = {
                catsViewModel.loginAsAdopter()
                navController.navigateUp()
            },
            modifier = Modifier
                .padding(end = 8.dp)
                .constrainAs(loginButton) {
                    start.linkTo(parent.start)
                    top.linkTo(passwordField.bottom)
                }
        ) {
            Text(stringResource(id = R.string.login))
        }

        Button(
            onClick = { navController.navigateUp() },
            modifier = Modifier
                .constrainAs(cancelButton) {
                    start.linkTo(loginButton.end)
                    top.linkTo(passwordField.bottom)
                }
        ) {
            Text(stringResource(R.string.cancel))
        }
    }
}

@Composable
@Preview
private fun LoginScreenPreview() {
    val navController = rememberNavController()
    FAATheme(dynamicColor = false) {
        //LoginScreen(navController)
    }
}