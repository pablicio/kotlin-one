package valefundo

import platform.UIKit.UIDevice

actual fun plataforma(): String {
    val d = UIDevice.currentDevice
    return d.systemName + " " + d.systemVersion
}
