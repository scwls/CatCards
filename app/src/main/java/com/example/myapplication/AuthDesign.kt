package com.example.myapplication

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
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
import com.example.myapplication.ui.theme.AppTheme
import com.example.myapplication.ui.theme.LocalAppTheme

@Composable
internal fun AuthForm(content: @Composable ColumnScope.() -> Unit) {
    val c = MaterialTheme.colorScheme
    Column(
        Modifier.fillMaxSize().imePadding().verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Column(Modifier.widthIn(max = 440.dp).fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Добро пожаловать в", color = c.onSurface.copy(.84f), fontSize = 25.sp,
                lineHeight = 31.sp, letterSpacing = (-.6).sp, fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center)
            Text("CatCards!", color = c.onSurface, fontSize = 27.sp, lineHeight = 34.sp,
                fontWeight = FontWeight.ExtraBold, letterSpacing = (-.6).sp)
            Spacer(Modifier.height(24.dp))
            content()
        }
    }
}

@Composable
internal fun AuthTabs(signUp: Boolean, enabled: Boolean, onSelect: (Boolean) -> Unit) {
    val ink = MaterialTheme.colorScheme.onSurface
    val highlight = if (LocalAppTheme.current == AppTheme.BLUE) Color(0xFF91B6DB)
        else Color(0xFFBCABD9)
    Row(Modifier.fillMaxWidth().selectableGroup().clip(CircleShape)
        .background(ink.copy(.09f)).border(1.dp, ink.copy(.18f), CircleShape).padding(4.dp),
        verticalAlignment = Alignment.CenterVertically) {
        listOf(false, true).forEach { registration ->
            val active = registration == signUp
            val selected = Modifier.background(Brush.verticalGradient(listOf(
                highlight.copy(.39f), highlight.copy(.19f), highlight.copy(.29f)
            ))).border(1.dp, ink.copy(.18f), CircleShape)
            Row(Modifier.weight(1f).clip(CircleShape).then(if (active) selected else Modifier)
                .selectable(active, enabled = enabled, role = Role.Tab) { onSelect(registration) }
                .heightIn(min = 40.dp).padding(horizontal = 4.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
                if (active) {
                    Icon(Icons.Outlined.Check, null, Modifier.size(18.dp), tint = ink)
                    Spacer(Modifier.width(6.dp))
                }
                Text(if (registration) "Регистрация" else "Вход", fontWeight = FontWeight.Bold,
                    color = ink.copy(if (active) 1f else .62f), fontSize = 14.sp, textAlign = TextAlign.Center)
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
    val shape = RoundedCornerShape(15.dp)
    OutlinedTextField(
        value = value, onValueChange = onChange, singleLine = true,
        modifier = Modifier.fillMaxWidth().heightIn(min = 58.dp)
            .background(Brush.linearGradient(listOf(ink.copy(.13f), ink.copy(.075f))), shape)
            .semantics { contentDescription = hint },
        shape = shape,
        placeholder = { Text(hint, fontSize = 16.sp, color = ink.copy(.65f)) },
        leadingIcon = { Icon(icon, null, tint = ink.copy(.68f)) },
        trailingIcon = if (toggle == null) null else ({
            IconButton(onClick = toggle) {
                Icon(if (visible) Icons.Outlined.VisibilityOff else Icons.Outlined.Visibility,
                    if (visible) "Скрыть пароль" else "Показать пароль", tint = ink.copy(.72f))
            }
        }),
        visualTransformation = if (toggle != null && !visible) PasswordVisualTransformation() else VisualTransformation.None,
        keyboardOptions = KeyboardOptions(keyboardType = type,
            imeAction = if (toggle != null) ImeAction.Done else ImeAction.Next),
        colors = OutlinedTextFieldDefaults.colors(unfocusedBorderColor = ink.copy(.19f),
            focusedBorderColor = c.primary, focusedContainerColor = c.primary.copy(.05f),
            unfocusedContainerColor = Color.Transparent)
    )
}

@Composable
internal fun AuthFields(
    signUp: Boolean, name: String, email: String, password: String, visible: Boolean,
    onName: (String) -> Unit, onEmail: (String) -> Unit, onPassword: (String) -> Unit, toggle: () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(if (signUp) 14.dp else 22.dp)) {
        if (signUp) AuthField(name, onName, "Имя пользователя", Icons.Outlined.Person, KeyboardType.Text)
        AuthField(email, onEmail, "Электронная почта", Icons.Outlined.Email, KeyboardType.Email)
        AuthField(password, onPassword, "Пароль", Icons.Outlined.Lock, KeyboardType.Password, visible, toggle)
    }
}

@Composable
internal fun AuthAction(enabled: Boolean, google: Boolean = false, onClick: () -> Unit, label: String) {
    val ink = MaterialTheme.colorScheme.onSurface
    val gradient = when {
        google -> listOf(ink.copy(.15f), ink.copy(.07f), ink.copy(.10f))
        LocalAppTheme.current == AppTheme.BLUE -> listOf(Color(0xFF30557D), Color(0xFF4883AB))
        else -> listOf(Color(0xFFC52C80), Color(0xFFEA527E), Color(0xFFFF737B))
    }
    val glow = if (google || !enabled) Modifier else Modifier.shadow(14.dp, CircleShape,
        ambientColor = gradient.first(), spotColor = gradient.last())
    Button(onClick = onClick, enabled = enabled,
        modifier = Modifier.fillMaxWidth().heightIn(min = 50.dp).then(glow)
            .background(Brush.horizontalGradient(gradient), CircleShape)
            .border(1.dp, ink.copy(.18f), CircleShape),
        colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent,
            contentColor = if (google) ink else Color.White, disabledContainerColor = Color.Black.copy(.18f),
            disabledContentColor = if (google) ink.copy(.65f) else Color.White.copy(.8f)),
        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 12.dp)
    ) {
        Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
            if (google) Image(painterResource(R.drawable.auth_google), null,
                Modifier.align(Alignment.CenterStart).size(23.dp))
            Text(label, Modifier.padding(horizontal = if (google) 28.dp else 0.dp),
                fontSize = 15.sp, lineHeight = 20.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
        }
    }
}
