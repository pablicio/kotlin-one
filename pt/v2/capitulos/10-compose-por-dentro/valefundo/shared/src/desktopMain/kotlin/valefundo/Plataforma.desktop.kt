package valefundo

actual fun plataforma(): String =
    "desktop, " + System.getProperty("os.name")
