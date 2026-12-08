package valefundo

import android.os.Build

actual fun plataforma(): String =
    "Android " + Build.VERSION.RELEASE
