package com.example.amoledgallery

/**
 * The single source of truth for the user-facing app identity and official contact links.
 * VERSION_NAME is supplied by the Android Gradle configuration to avoid a second hard-coded value.
 */
object AppIdentity {
    const val NAME = "iGallery | م"
    const val DESCRIPTION = "تطبيق محلي لإدارة الصور والوسائط."
    const val DEVELOPER_HANDLE = "@mouhamed_ma"
    const val TELEGRAM_CHANNEL = "illctil"
    const val TELEGRAM_URL = "https://t.me/illctil"
    const val DEVELOPER_EMAIL = "mouhamed.support@gmail.com"
    const val PRIVACY_POLICY_URL = "https://igallery-m-privacy.mouhamed-support.workers.dev/"

    val VERSION_NAME: String
        get() = BuildConfig.VERSION_NAME
}
