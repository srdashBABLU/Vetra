package com.truelokal.vetra.data.manager

import platform.UIKit.UIImpactFeedbackGenerator
import platform.UIKit.UIImpactFeedbackStyle
import platform.UIKit.UINotificationFeedbackGenerator
import platform.UIKit.UINotificationFeedbackType
import platform.UIKit.UISelectionFeedbackGenerator

actual object HapticManager {

    actual fun vibrate(platformContext: Any?) {
        val generator = UIImpactFeedbackGenerator(
            style = UIImpactFeedbackStyle.UIImpactFeedbackStyleMedium
        )

        generator.prepare()
        generator.impactOccurred()
    }

    fun light() {
        UIImpactFeedbackGenerator(UIImpactFeedbackStyle.UIImpactFeedbackStyleLight).apply {
            prepare()
            impactOccurred()
        }
    }

    fun medium() {
        UIImpactFeedbackGenerator(UIImpactFeedbackStyle.UIImpactFeedbackStyleMedium).apply {
            prepare()
            impactOccurred()
        }
    }

    fun heavy() {
        UIImpactFeedbackGenerator(UIImpactFeedbackStyle.UIImpactFeedbackStyleHeavy).apply {
            prepare()
            impactOccurred()
        }
    }

    fun success() {
        UINotificationFeedbackGenerator().apply {
            prepare()
            notificationOccurred(UINotificationFeedbackType.UINotificationFeedbackTypeSuccess)
        }
    }

    fun warning() {
        UINotificationFeedbackGenerator().apply {
            prepare()
            notificationOccurred(UINotificationFeedbackType.UINotificationFeedbackTypeWarning)
        }
    }

    fun error() {
        UINotificationFeedbackGenerator().apply {
            prepare()
            notificationOccurred(UINotificationFeedbackType.UINotificationFeedbackTypeError)
        }
    }

    fun selection() {
        UISelectionFeedbackGenerator().apply {
            prepare()
            selectionChanged()
        }
    }
}