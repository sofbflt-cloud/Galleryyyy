package com.example.amoledgallery.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.text.TextUtils
import android.view.View
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.Policy
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Send
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.amoledgallery.AppIdentity
import com.example.amoledgallery.R
import com.example.amoledgallery.ui.design.bottomBarContentPadding
import com.example.amoledgallery.ui.i18n.strings
import com.example.amoledgallery.ui.theme.LocalAppTheme
import com.example.amoledgallery.ui.theme.onAccent
import java.util.Locale

/** Shared About content used by every settings design language. */
@Composable
internal fun AboutAppContent(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val palette = LocalAppTheme.current.palette
    val layoutDirection = if (
        TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == View.LAYOUT_DIRECTION_RTL
    ) LayoutDirection.Rtl else LayoutDirection.Ltr

    fun copyToClipboard(label: String, value: String) {
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        clipboard.setPrimaryClip(ClipData.newPlainText(label, value))
        Toast.makeText(context, strings.copiedToClipboard, Toast.LENGTH_SHORT).show()
    }

    CompositionLocalProvider(LocalLayoutDirection provides layoutDirection) {
        Box(modifier = modifier.fillMaxWidth(), contentAlignment = Alignment.TopCenter) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 560.dp)
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(28.dp),
                    colors = CardDefaults.cardColors(containerColor = palette.surfaceVariant),
                    border = androidx.compose.foundation.BorderStroke(1.dp, palette.cardBorder)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 22.dp, vertical = 24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .size(92.dp)
                                .clip(RoundedCornerShape(26.dp))
                                .background(Color.Black),
                            contentAlignment = Alignment.Center
                        ) {
                            // The same white rosette used by the launcher icon, shown over its black background.
                            Image(
                                painter = painterResource(R.drawable.ic_launcher_foreground),
                                contentDescription = AppIdentity.NAME,
                                modifier = Modifier.fillMaxSize().padding(3.dp)
                            )
                        }
                        Spacer(Modifier.height(16.dp))
                        Text(
                            text = AppIdentity.NAME,
                            color = palette.onBackground,
                            fontSize = 25.sp,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = AppIdentity.DESCRIPTION,
                            color = palette.textMuted,
                            fontSize = 15.sp,
                            lineHeight = 22.sp,
                            textAlign = TextAlign.Center
                        )
                        Spacer(Modifier.height(15.dp))
                        Box(
                            modifier = Modifier
                                .clip(CircleShape)
                                .background(palette.accent.copy(alpha = 0.14f))
                                .padding(horizontal = 15.dp, vertical = 7.dp)
                        ) {
                            Text(
                                text = "${strings.appVersion}: ${AppIdentity.VERSION_NAME}",
                                color = palette.accent,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = palette.surface),
                    border = androidx.compose.foundation.BorderStroke(1.dp, palette.cardBorder)
                ) {
                    Column(modifier = Modifier.padding(horizontal = 18.dp, vertical = 8.dp)) {
                        AboutCopyRow(
                            title = strings.developerLabel,
                            leadingIcon = Icons.Rounded.Person,
                            value = AppIdentity.DEVELOPER_HANDLE,
                            onCopy = { copyToClipboard(strings.developerLabel, AppIdentity.DEVELOPER_HANDLE) }
                        )
                        HorizontalDivider(color = palette.cardBorder)
                        AboutCopyRow(
                            title = strings.telegramChannel,
                            value = AppIdentity.TELEGRAM_CHANNEL,
                            leadingIcon = Icons.Rounded.Send,
                            onCopy = { copyToClipboard(strings.telegramChannel, AppIdentity.TELEGRAM_CHANNEL) }
                        )
                    }
                }

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = palette.surface),
                    border = androidx.compose.foundation.BorderStroke(1.dp, palette.cardBorder)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        AboutCopyRow(
                            title = strings.contactEmail,
                            value = AppIdentity.DEVELOPER_EMAIL,
                            leadingIcon = Icons.Rounded.Email,
                            onCopy = { copyToClipboard(strings.contactEmail, AppIdentity.DEVELOPER_EMAIL) }
                        )
                        Spacer(Modifier.height(10.dp))
                        Button(
                            onClick = { openEmail(context) },
                            modifier = Modifier.fillMaxWidth().heightIn(min = 50.dp),
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = palette.accent,
                                contentColor = palette.onAccent
                            )
                        ) {
                            Icon(Icons.Rounded.Email, contentDescription = null)
                            Spacer(Modifier.width(9.dp))
                            Text(strings.sendEmail, fontWeight = FontWeight.SemiBold)
                        }
                    }
                }

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = palette.surface),
                    border = androidx.compose.foundation.BorderStroke(1.dp, palette.cardBorder)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Button(
                            onClick = {
                                openWebLink(context, AppIdentity.TELEGRAM_URL)
                            },
                            modifier = Modifier.fillMaxWidth().heightIn(min = 50.dp),
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = palette.surfaceVariant,
                                contentColor = palette.onBackground
                            )
                        ) {
                            Icon(Icons.Rounded.Send, contentDescription = null)
                            Spacer(Modifier.width(9.dp))
                            Text(strings.visitTelegram, fontWeight = FontWeight.SemiBold)
                        }
                        Spacer(Modifier.height(10.dp))
                        Button(
                            onClick = {
                                openWebLink(context, AppIdentity.PRIVACY_POLICY_URL)
                            },
                            modifier = Modifier.fillMaxWidth().heightIn(min = 50.dp),
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = palette.surfaceVariant,
                                contentColor = palette.onBackground
                            )
                        ) {
                            Icon(Icons.Rounded.Policy, contentDescription = null)
                            Spacer(Modifier.width(9.dp))
                            Text(strings.viewPrivacyPolicy, fontWeight = FontWeight.SemiBold)
                        }
                    }
                }

                Text(
                    text = AppIdentity.NAME,
                    color = palette.textMuted,
                    fontSize = 12.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth().padding(top = 2.dp, bottom = 8.dp)
                )
            }
        }
    }
}

@Composable
private fun AboutCopyRow(
    title: String,
    value: String,
    onCopy: () -> Unit,
    leadingIcon: androidx.compose.ui.graphics.vector.ImageVector
) {
    val palette = LocalAppTheme.current.palette
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onCopy)
            .padding(vertical = 13.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(palette.surfaceVariant),
            contentAlignment = Alignment.Center
        ) {
            Icon(leadingIcon, contentDescription = null, tint = palette.accent, modifier = Modifier.size(22.dp))
        }
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(title, color = palette.textMuted, fontSize = 12.sp)
            Spacer(Modifier.height(3.dp))
            Text(
                value,
                color = palette.onBackground,
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
        IconButton(onClick = onCopy) {
            Icon(Icons.Rounded.ContentCopy, contentDescription = strings.copyToClipboard, tint = palette.textMuted)
        }
    }
}

@Composable
internal fun AboutSettingsPage(onBack: () -> Unit) {
    val palette = LocalAppTheme.current.palette
    val layoutDirection = if (
        TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == View.LAYOUT_DIRECTION_RTL
    ) LayoutDirection.Rtl else LayoutDirection.Ltr
    CompositionLocalProvider(LocalLayoutDirection provides layoutDirection) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .statusBarsPadding()
                .padding(bottom = bottomBarContentPadding(24.dp))
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp)
                    .padding(horizontal = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack) {
                    Icon(
                        Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = strings.back,
                        tint = palette.onBackground
                    )
                }
                Spacer(Modifier.width(8.dp))
                Text(
                    text = strings.aboutGallery,
                    color = palette.onBackground,
                    fontSize = 23.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.weight(1f)
                )
            }
            AboutAppContent()
        }
    }
}

private fun openEmail(context: Context) {
    val intent = Intent(Intent.ACTION_SENDTO).apply {
        data = Uri.parse("mailto:${AppIdentity.DEVELOPER_EMAIL}")
    }
    try {
        context.startActivity(intent)
    } catch (_: Exception) {
        showLinkError(context)
    }
}

private fun openWebLink(context: Context, url: String) {
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
    try {
        context.startActivity(intent)
    } catch (_: Exception) {
        showLinkError(context)
    }
}

private fun showLinkError(context: Context) {
    Toast.makeText(context, strings.linkOpenFailed, Toast.LENGTH_LONG).show()
}
