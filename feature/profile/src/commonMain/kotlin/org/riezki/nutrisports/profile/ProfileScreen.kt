package org.riezki.nutrisports.profile

import ContentWithMessageBar
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.jetbrains.compose.resources.painterResource
import org.koin.compose.koinInject
import org.riezki.nutrisports.shared.BebasNeueFont
import org.riezki.nutrisports.shared.FontSize
import org.riezki.nutrisports.shared.IconPrimary
import org.riezki.nutrisports.shared.Resources
import org.riezki.nutrisports.shared.Surface
import org.riezki.nutrisports.shared.SurfaceBrand
import org.riezki.nutrisports.shared.SurfaceError
import org.riezki.nutrisports.shared.TextPrimary
import org.riezki.nutrisports.shared.TextWhite
import org.riezki.nutrisports.shared.component.InfoCard
import org.riezki.nutrisports.shared.component.LoadingCard
import org.riezki.nutrisports.shared.component.PrimaryButton
import org.riezki.nutrisports.shared.component.ProfileForm
import org.riezki.nutrisports.shared.utils.DisplayResult
import rememberMessageBarState

/**
 * @author riezky maisyar
 */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    modifier: Modifier = Modifier,
    navigateBack: () -> Unit
) {
    //todo ViewModel Injection
    val viewModel = koinInject<ProfileScreenVIewModel>()
    val screenReady = viewModel.screenReady
    val state by viewModel.state.collectAsStateWithLifecycle()
    val isFormValid = state.isFormValid
    val messageBarState = rememberMessageBarState()



    Scaffold(
        containerColor = Surface,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "My Profile",
                        fontFamily = BebasNeueFont(),
                        fontSize = FontSize.LARGE,
                        color = TextPrimary
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = navigateBack
                    ) {
                        Icon(
                            painter = painterResource(Resources.Icon.BackArrow),
                            contentDescription = "Back arrow icon",
                            tint = IconPrimary
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Surface,
                    scrolledContainerColor = Surface,
                    navigationIconContentColor = IconPrimary,
                    titleContentColor = TextPrimary,
                    actionIconContentColor = IconPrimary
                )
            )
        }
    ) { padding ->
        ContentWithMessageBar(
            contentBackgroundColor = Surface,
            modifier = modifier.padding(
                top = padding.calculateTopPadding(),
                bottom = padding.calculateBottomPadding()
            ),
            messageBarState = messageBarState,
            errorMaxLines = 2,
            errorContainerColor = SurfaceError,
            errorContentColor = TextWhite,
            successContainerColor = SurfaceBrand,
            successContentColor = TextPrimary
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 24.dp)
                    .padding(
                        top = 12.dp,
                        bottom = 24.dp
                    )
                    .imePadding()
            ) {
                //todo Content
                screenReady.DisplayResult(
                    onLoading = {
                        LoadingCard(modifier = Modifier.fillMaxSize())
                    },
                    onSuccess = {
                        Column(modifier = Modifier.fillMaxSize()) {
                            ProfileForm(
                                modifier = Modifier.weight(1f),
                                country = state.country,
                                onCountrySelect = viewModel::updateCountry,
                                firstName = state.firstName,
                                onFirstNameChange = viewModel::updateFirstName,
                                lastName = state.lastName,
                                onLastNameChange = viewModel::updateLastName,
                                email = state.email,
                                city = state.city,
                                onCityChange = viewModel::updateCity,
                                postalCode = state.postalCode,
                                onPostalCodeChange = viewModel::updatePostalCode,
                                address = state.address,
                                onAddressChange = viewModel::updateAddress,
                                phoneNumber = state.phoneNumber?.number,
                                onPhoneNumberChange = viewModel::updateNumberPhone
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            PrimaryButton(
                                text = "Update",
                                icon = Resources.Icon.Checkmark,
                                enabled = isFormValid,
                                onClick = {
                                    viewModel.updateCustomer(
                                        onSuccess = {
                                            messageBarState.addSuccess("Successfully Updated!")
                                        },
                                        onError = { message ->
                                            messageBarState.addError(message)
                                        }
                                    )
                                }
                            )
                        }
                    },
                    onError = { message ->
                        InfoCard(
                            image = Resources.Image.Cat,
                            title = "Opps!",
                            subtitle = message
                        )
                    }
                )
            }
        }
    }
}