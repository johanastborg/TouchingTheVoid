package com.example.schrodingerscat

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import android.view.SurfaceHolder
import android.view.SurfaceView

class GameView(context: Context, attrs: AttributeSet? = null) : SurfaceView(context, attrs), SurfaceHolder.Callback, Runnable {

    private var thread: Thread? = null
    private var isPlaying = false
    private val paint = Paint()
    private var surfaceHolder: SurfaceHolder = holder

    // Game state
    private var catX = 100f
    private var catY = 100f
    private var catSpeedX = 5f
    private var catSpeedY = 5f

    // Mesh world parameters
    private val meshSpacing = 100

    // Dark matter
    private var darkMatterX = 500f
    private var darkMatterY = 500f

    init {
        holder.addCallback(this)
        paint.color = Color.WHITE
        paint.textSize = 60f
    }

    override fun run() {
        while (isPlaying) {
            update()
            draw()
            control()
        }
    }

    private fun update() {
        // Simple bounce logic
        catX += catSpeedX
        catY += catSpeedY

        if (catX <= 0 || catX >= width) catSpeedX = -catSpeedX
        if (catY <= 0 || catY >= height) catSpeedY = -catSpeedY

        // Check for collision with dark matter (simple distance check)
        val dx = catX - darkMatterX
        val dy = catY - darkMatterY
        if (Math.sqrt((dx * dx + dy * dy).toDouble()) < 50) {
            // Found dark matter! Move it randomly
            darkMatterX = (Math.random() * width).toFloat()
            darkMatterY = (Math.random() * height).toFloat()
        }
    }

    private fun draw() {
        if (surfaceHolder.surface.isValid) {
            val canvas: Canvas = surfaceHolder.lockCanvas()

            // Clear screen
            canvas.drawColor(Color.BLACK)

            // Draw Mesh World
            paint.color = Color.DKGRAY
            paint.strokeWidth = 2f

            // Vertical lines
            for (x in 0..width step meshSpacing) {
                canvas.drawLine(x.toFloat(), 0f, x.toFloat(), height.toFloat(), paint)
            }
            // Horizontal lines
            for (y in 0..height step meshSpacing) {
                canvas.drawLine(0f, y.toFloat(), width.toFloat(), y.toFloat(), paint)
            }

            // Draw Schrödinger's Cat (represented as a box for now, maybe state 'Alive' or 'Dead'?)
            paint.color = Color.GREEN
            paint.style = Paint.Style.FILL
            canvas.drawRect(catX, catY, catX + 50, catY + 50, paint)

            // Draw Dark Matter
            paint.color = Color.MAGENTA
            canvas.drawCircle(darkMatterX, darkMatterY, 20f, paint)

            // Draw HUD
            paint.color = Color.WHITE
            canvas.drawText("Schrödinger's Cat: Searching...", 50f, 100f, paint)

            surfaceHolder.unlockCanvasAndPost(canvas)
        }
    }

    private fun control() {
        try {
            Thread.sleep(17) // ~60 FPS
        } catch (e: InterruptedException) {
            e.printStackTrace()
        }
    }

    fun pause() {
        isPlaying = false
        try {
            thread?.join()
        } catch (e: InterruptedException) {
            e.printStackTrace()
        }
    }

    fun resume() {
        isPlaying = true
        thread = Thread(this)
        thread?.start()
    }

    override fun surfaceCreated(holder: SurfaceHolder) {
        // Thread management is handled by Activity lifecycle
    }

    override fun surfaceChanged(holder: SurfaceHolder, format: Int, width: Int, height: Int) {
        // Handle screen resize
    }

    override fun surfaceDestroyed(holder: SurfaceHolder) {
        // Thread management is handled by Activity lifecycle
    }
}
