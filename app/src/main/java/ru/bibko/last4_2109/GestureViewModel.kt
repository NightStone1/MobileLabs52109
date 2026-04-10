package ru.bibko.last4_2109

import androidx.lifecycle.ViewModel

class GestureViewModel : ViewModel() {
    var tapCount = 0
    var doubleTapCount = 0
    var longPressCount = 0
    var scrollCount = 0
    var flingCount = 0
    var statusText = "Последний жест: нет"

    fun resetCounters() {
        tapCount = 0
        doubleTapCount = 0
        longPressCount = 0
        scrollCount = 0
        flingCount = 0
        statusText = "Последний жест: счётчики сброшены свайпом влево"
    }
}