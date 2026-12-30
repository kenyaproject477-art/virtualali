package com.coolappstore.everdialer.by.svhp

import android.app.Activity
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.util.Log
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import top.niunaijun.blackbox.app.configuration.AppLifecycleCallback

class VirtualNavigationOverlay : AppLifecycleCallback() {
    override fun onActivityResumed(activity: Activity) {
        activity.window.decorView.post {
            runCatching { showControls(activity) }
                .onFailure { Log.e(TAG, "Unable to show virtual navigation controls", it) }
        }
    }

    override fun onActivityPaused(activity: Activity) {
        controlsView(activity)?.visibility = View.GONE
    }

    override fun onActivityDestroyed(activity: Activity) {
        val content = activity.findViewById<ViewGroup>(android.R.id.content) ?: return
        controlsView(activity)?.let(content::removeView)
    }

    private fun showControls(activity: Activity) {
        val content = activity.findViewById<ViewGroup>(android.R.id.content) ?: return
        val existing = controlsView(activity)
        if (existing != null) {
            existing.visibility = View.VISIBLE
            return
        }

        val overlay = FrameLayout(activity).apply {
            tag = CONTROLS_TAG
            clipChildren = false
            clipToPadding = false
        }
        val bar = LinearLayout(activity).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
            setPadding(dp(activity, 6), dp(activity, 6), dp(activity, 6), dp(activity, 6))
            background = GradientDrawable().apply {
                setColor(Color.argb(232, 27, 31, 39))
                cornerRadius = dp(activity, 28).toFloat()
                setStroke(dp(activity, 1), Color.argb(90, 255, 255, 255))
            }
            elevation = dp(activity, 8).toFloat()
        }

        bar.addView(
            createButton(activity, "Back", "Go back in the virtual app") {
                dispatchBack(activity)
            },
            LinearLayout.LayoutParams(dp(activity, 88), dp(activity, 48))
        )
        bar.addView(
            createButton(activity, "Home", "Return to the virtual home screen") {
                if (!VirtualAppManager.launchVirtualApp(VirtualAppManager.DESKTOP_LAUNCHER_PACKAGE)) {
                    Log.w(TAG, "Unable to launch the virtual home screen")
                    activity.moveTaskToBack(true)
                }
            },
            LinearLayout.LayoutParams(dp(activity, 88), dp(activity, 48)).apply {
                marginStart = dp(activity, 6)
            }
        )

        val insets = ViewCompat.getRootWindowInsets(content)
        val navigationInset = insets
            ?.getInsets(WindowInsetsCompat.Type.navigationBars())
            ?.bottom ?: 0
        val params = FrameLayout.LayoutParams(
            ViewGroup.LayoutParams.WRAP_CONTENT,
            ViewGroup.LayoutParams.WRAP_CONTENT,
            Gravity.BOTTOM or Gravity.CENTER_HORIZONTAL
        ).apply {
            bottomMargin = maxOf(dp(activity, 12), navigationInset + dp(activity, 8))
        }
        overlay.addView(bar, params)
        content.addView(
            overlay,
            ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
            )
        )
    }

    private fun createButton(
        activity: Activity,
        label: String,
        description: String,
        onClick: () -> Unit
    ): TextView = TextView(activity).apply {
        text = label
        contentDescription = description
        gravity = Gravity.CENTER
        textSize = 14f
        setTextColor(Color.WHITE)
        isClickable = true
        isFocusable = true
        setBackgroundColor(Color.TRANSPARENT)
        setOnClickListener { onClick() }
    }

    private fun controlsView(activity: Activity): View? {
        val content = activity.findViewById<ViewGroup>(android.R.id.content) ?: return null
        return content.findViewWithTag(CONTROLS_TAG)
    }

    private fun dp(activity: Activity, value: Int): Int =
        (value * activity.resources.displayMetrics.density).toInt()

    @Suppress("DEPRECATION")
    private fun dispatchBack(activity: Activity) {
        activity.onBackPressed()
    }

    private companion object {
        const val TAG = "VirtualNavigationOverlay"
        const val CONTROLS_TAG = "virtual-navigation-controls"
    }
}
