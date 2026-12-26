package com.example.myapplication

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.res.stringResource

@Composable
internal fun AuthForm(content: @Composable ColumnScope.() -> Unit) {
    val c = MaterialTheme.colorScheme
    Column(
        Modifier.fillMaxSize().imePadding().verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Column(Modifier.widthIn(max = 440.dp).fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(stringResource(R.string.welcome_to), color = c.onSurface.copy(.84f), fontSize = 25.sp,
                lineHeight = 31.sp, letterSpacing = (-.6).sp, fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center)
            Text(stringResource(R.string.app_name_excl), color = c.onSurface, fontSize = 27.sp, lineHeight = 34.sp,
                fontWeight = FontWeight.ExtraBold, letterSpacing = (-.6).sp)
            Spacer(Modifier.height(24.dp))
            content()
        }
    }
}

@Composable
internal fun AuthTabs(signUp: Boolean, enabled: Boolean, onSelect: (Boolean) -> Unit) {
    DeckTabs {
        listOf(false, true).forEach { registration ->
            val active = registration == signUp
            DeckTab(active, onClick = { onSelect(registration) }, enabled = enabled) {
                if (active) {
                    Icon(Icons.Outlined.Check, null, Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                }
                Text(if (registration) stringResource(R.string.registration) else stringResource(R.string.login), fontWeight = FontWeight.Bold,
                    fontSize = 14.sp, textAlign = TextAlign.Center)
            }
        }
    }
    Spacer(Modifier.height(if (signUp) 22.dp else 38.dp))
}

@Composable
private fun AuthField(
    value: String, onChange: (String) -> Unit, hint: String, icon: ImageVector,
    type: KeyboardType, visible: Boolean = false, toggle: (() -> Unit)? = null
) {
    val c = MaterialTheme.colorScheme
    val ink = c.onSurface
    val shape = RoundedCornerShape(20.dp)
    OutlinedTextField(
        value = value, onValueChange = onChange, singleLine = true,
        modifier = Modifier.fillMaxWidth().heightIn(min = 58.dp)
            .semantics { contentDescription = hint },
        shape = shape,
        placeholder = { Text(hint, fontSize = 16.sp, color = ink.copy(.65f)) },
        leadingIcon = { Icon(icon, null, tint = ink.copy(.68f)) },
        trailingIcon = if (toggle == null) null else ({
            IconButton(onClick = toggle) {
                Icon(if (visible) Icons.Outlined.VisibilityOff else Icons.Outlined.Visibility,
                    if (visible) stringResource(R.string.label_hide_password) else stringResource(R.string.label_show_password), tint = ink.copy(.72f))
            }
        }),
        visualTransformation = if (toggle != null && !visible) PasswordVisualTransformation() else VisualTransformation.None,
        keyboardOptions = KeyboardOptions(keyboardType = type,
            imeAction = if (toggle != null) ImeAction.Done else ImeAction.Next),
        colors = glassFieldColors()
    )
}

@Composable
internal fun AuthFields(
    signUp: Boolean, name: String, email: String, password: String, visible: Boolean,
    onName: (String) -> Unit, onEmail: (String) -> Unit, onPassword: (String) -> Unit, toggle: () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(if (signUp) 14.dp else 22.dp)) {
        if (signUp) AuthField(name, onName, stringResource(R.string.username), Icons.Outlined.Person, KeyboardType.Text)
        AuthField(email, onEmail, stringResource(R.string.label_email), Icons.Outlined.Email, KeyboardType.Email)
        AuthField(password, onPassword, stringResource(R.string.password), Icons.Outlined.Lock, KeyboardType.Password, visible, toggle)
    }
}

@Composable
internal fun AuthAction(enabled: Boolean, google: Boolean = false, onClick: () -> Unit, label: String) {
    val modifier = Modifier.fillMaxWidth().heightIn(min = 50.dp)
    val action: @Composable RowScope.() -> Unit = {
        Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
            if (google) Image(painterResource(R.drawable.auth_google), null,
                Modifier.align(Alignment.CenterStart).size(23.dp))
            Text(label, Modifier.padding(horizontal = if (google) 28.dp else 0.dp),
                fontSize = 15.sp, lineHeight = 20.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
        }
    }
    if (google) GlassOutlinedButton(onClick, modifier, enabled, content = action)
    else GlassButton(onClick, modifier, enabled, content = action)
}

@Composable
internal fun RegistrationDetails(
    age: String, onAgeChange: (String) -> Unit,
    gender: String, onGenderChange: (String) -> Unit
) {
    val shape = RoundedCornerShape(17.dp)
    OutlinedTextField(
        value = age,
        onValueChange = { onAgeChange(it.filter(Char::isDigit).take(3)) },
        modifier = Modifier.fillMaxWidth(),
        label = { Text(stringResource(R.string.registration_age)) },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = shape,
        colors = glassFieldColors()
    )
    Spacer(Modifier.height(12.dp))
    Text(stringResource(R.string.registration_gender), style = MaterialTheme.typography.labelLarge)
    Spacer(Modifier.height(6.dp))
    DeckTabs(shape = shape) {
        listOf(
            "unspecified" to R.string.registration_gender_skip,
            "male" to R.string.registration_gender_male,
            "female" to R.string.registration_gender_female
        ).forEach { (value, label) ->
            DeckTab(selected = gender == value, onClick = { onGenderChange(value) },
                shape = shape) {
                Text(stringResource(label), maxLines = 2, textAlign = TextAlign.Center,
                    fontSize = 12.sp, lineHeight = 15.sp)
            }
        }
    }
}
