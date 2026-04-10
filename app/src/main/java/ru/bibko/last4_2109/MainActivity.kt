package ru.bibko.last4_2109

import android.os.Bundle
import android.view.GestureDetector
import android.view.MotionEvent
import android.widget.FrameLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import kotlin.math.abs

class MainActivity : AppCompatActivity() {

    companion object {
        const val V = 1600
        const val STEP = 5
    }

    private lateinit var gestureDetector: GestureDetector
    private lateinit var viewModel: GestureViewModel

    private lateinit var tvStatus: TextView
    private lateinit var tvTapCount: TextView
    private lateinit var tvDoubleTapCount: TextView
    private lateinit var tvLongPressCount: TextView
    private lateinit var tvScrollCount: TextView
    private lateinit var tvFlingCount: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        viewModel = ViewModelProvider(this)[GestureViewModel::class.java]

        tvStatus = findViewById(R.id.tvStatus)
        tvTapCount = findViewById(R.id.tvTapCount)
        tvDoubleTapCount = findViewById(R.id.tvDoubleTapCount)
        tvLongPressCount = findViewById(R.id.tvLongPressCount)
        tvScrollCount = findViewById(R.id.tvScrollCount)
        tvFlingCount = findViewById(R.id.tvFlingCount)

        gestureDetector = GestureDetector(this, GestureListener())

        val gestureArea = findViewById<FrameLayout>(R.id.gestureArea)
        gestureArea.setOnTouchListener { _, event ->
            gestureDetector.onTouchEvent(event)
            true
        }

        updateCounters()
    }

    private fun updateCounters() {
        tvStatus.text = viewModel.statusText
        tvTapCount.text = "Tap: ${viewModel.tapCount}"
        tvDoubleTapCount.text = "Double Tap: ${viewModel.doubleTapCount}"
        tvLongPressCount.text = "Long Press: ${viewModel.longPressCount}"
        tvScrollCount.text = "Scroll: ${viewModel.scrollCount}"
        tvFlingCount.text = "Fling: ${viewModel.flingCount}"
    }

    inner class GestureListener : GestureDetector.SimpleOnGestureListener() {

        override fun onDown(e: MotionEvent): Boolean {
            return true
        }

        override fun onSingleTapConfirmed(e: MotionEvent): Boolean {
            viewModel.tapCount++
            viewModel.statusText = "Последний жест: Tap"
            updateCounters()
            return true
        }

        override fun onDoubleTap(e: MotionEvent): Boolean {
            viewModel.doubleTapCount += STEP
            viewModel.statusText = "Последний жест: Double Tap (+$STEP)"
            updateCounters()
            return true
        }

        override fun onLongPress(e: MotionEvent) {
            viewModel.longPressCount++
            viewModel.statusText = "Последний жест: Long Press"
            updateCounters()
        }

        override fun onScroll(
            e1: MotionEvent?,
            e2: MotionEvent,
            distanceX: Float,
            distanceY: Float
        ): Boolean {
            viewModel.scrollCount++
            viewModel.statusText = "Последний жест: Scroll"
            updateCounters()
            return true
        }

        override fun onFling(
            e1: MotionEvent?,
            e2: MotionEvent,
            velocityX: Float,
            velocityY: Float
        ): Boolean {
            val deltaX = e2.x - (e1?.x ?: 0f)
            val absVelocityX = abs(velocityX)

            if (absVelocityX >= V) {
                viewModel.flingCount++
                viewModel.statusText = "Последний жест: Fling"
                updateCounters()

                if (deltaX < 0) {
                    viewModel.resetCounters()
                    updateCounters()
                }

                return true
            }
            return false
        }
    }
}