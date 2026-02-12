package com.example.signallightproject

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import android.view.View
import kotlin.math.min
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SignalLights(context: Context, attrs: AttributeSet? = null) : View(context, attrs) {
    private val shapePaint = Paint(Paint.ANTI_ALIAS_FLAG)
    private val textPaint = Paint(Paint.ANTI_ALIAS_FLAG)

    // State to track which light is currently active
    private var currentLight = TrafficLight.RED
    private var animationJob: Job? = null
    private val scope = CoroutineScope(Dispatchers.Main)
    private var counter = 0
    private var lightRadius = 0f
    private var lightSpacing = 0f
    private var housingPadding = 0f
    private var housingWidth = 0f
    private var housingCornerRadius = 0f
    private var boxWidth = 0f
    private var boxHeight = 0f
    private var boxPadding = 0f

    enum class TrafficLight {
        RED, YELLOW, GREEN
    }

    init {
        textPaint.color = Color.BLACK
        textPaint.textAlign = Paint.Align.CENTER
    }

    init {
        // Start animation when view is attached to the window
        addOnAttachStateChangeListener(object : OnAttachStateChangeListener {
            override fun onViewAttachedToWindow(v: View) {
                startBlinking()
            }

            override fun onViewDetachedFromWindow(v: View) {
                stopBlinking()
            }
        })
    }

    private fun startBlinking() {
        animationJob = scope.launch {
            while (true) {
                // Red light - 15 seconds
                currentLight = TrafficLight.RED
                for (i in 5 downTo 1) {
                    counter = i
                    invalidate()
                    delay(1000)
                }

                // Green light - 15 seconds
                currentLight = TrafficLight.GREEN
                for (i in 5 downTo 1) {
                    counter = i
                    invalidate()
                    delay(1000)
                }

                // Yellow light - 5 seconds
                currentLight = TrafficLight.YELLOW
                for (i in 5 downTo 1) {
                    counter = i
                    invalidate()
                    delay(1000)
                }
            }
        }
    }

    private fun stopBlinking() {
        animationJob?.cancel()
        animationJob = null
    }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        val minDim = min(w, h).toFloat()

        lightRadius = minDim * 0.1f
        lightSpacing = lightRadius * 2.2f
        housingPadding = lightRadius * 0.6f
        housingWidth = lightRadius * 2.6f
        housingCornerRadius = lightRadius * 0.35f

        textPaint.textSize = lightRadius * 0.9f
        boxPadding = lightRadius * 0.35f
        boxWidth = lightRadius * 2.6f + boxPadding * 2f
        boxHeight = lightRadius * 1.4f + boxPadding * 2f
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val centerX = width / 2f
        val centerY = height / 2f

        val topLightY = centerY - lightSpacing
        val middleLightY = centerY
        val bottomLightY = centerY + lightSpacing

        val housingLeft = centerX - housingWidth / 2f
        val housingRight = centerX + housingWidth / 2f
        val housingTop = topLightY - lightRadius - housingPadding
        val housingBottom = bottomLightY + lightRadius + housingPadding

        // Draw a rectangle covering the lights
        shapePaint.style = Paint.Style.FILL
        shapePaint.color = Color.GRAY
        canvas.drawRoundRect(
            housingLeft,
            housingTop,
            housingRight,
            housingBottom,
            housingCornerRadius,
            housingCornerRadius,
            shapePaint
        )

        // Draw counter box above the lights
        val counterText = counter.toString()
        val boxCenterY = housingTop - lightRadius * 0.9f
        val boxLeft = centerX - boxWidth / 2f
        val boxRight = centerX + boxWidth / 2f
        val boxTop = boxCenterY - boxHeight / 2f
        val boxBottom = boxCenterY + boxHeight / 2f

        shapePaint.color = Color.LTGRAY
        canvas.drawRect(boxLeft, boxTop, boxRight, boxBottom, shapePaint)

        shapePaint.style = Paint.Style.STROKE
        shapePaint.color = Color.DKGRAY
        shapePaint.strokeWidth = lightRadius * 0.08f
        canvas.drawRect(boxLeft, boxTop, boxRight, boxBottom, shapePaint)

        val textBaseline = boxCenterY - (textPaint.fontMetrics.ascent + textPaint.fontMetrics.descent) / 2f
        canvas.drawText(counterText, centerX, textBaseline, textPaint)

        // Draw red light (always drawn, but dimmed if not active)
        shapePaint.style = Paint.Style.FILL
        shapePaint.color = if (currentLight == TrafficLight.RED) Color.RED else Color.DKGRAY
        canvas.drawCircle(centerX, topLightY, lightRadius, shapePaint)

        // Draw yellow light (always drawn, but dimmed if not active)
        shapePaint.color = if (currentLight == TrafficLight.YELLOW) Color.YELLOW else Color.DKGRAY
        canvas.drawCircle(centerX, middleLightY, lightRadius, shapePaint)

        // Draw green light (always drawn, but dimmed if not active)
        shapePaint.color = if (currentLight == TrafficLight.GREEN) Color.GREEN else Color.DKGRAY
        canvas.drawCircle(centerX, bottomLightY, lightRadius, shapePaint)
    }

    override fun onDetachedFromWindow() {
        super.onDetachedFromWindow()
        stopBlinking()
    }
}