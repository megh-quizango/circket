package com.tbuonomo.viewpagerdotsindicator

import android.content.Context
import android.graphics.drawable.GradientDrawable
import android.util.AttributeSet
import android.view.View
import android.widget.LinearLayout
import androidx.core.content.ContextCompat
import androidx.viewpager.widget.ViewPager
import com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates.R

class DotsIndicator @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : LinearLayout(context, attrs, defStyleAttr) {

    private var dotsColor: Int = ContextCompat.getColor(context, android.R.color.darker_gray)
    private var selectedDotColor: Int = ContextCompat.getColor(context, android.R.color.white)
    private var dotsSizePx: Int = dpToPx(10)
    private var dotsSpacingPx: Int = dpToPx(3)
    private var dotsCornerRadiusPx: Float = dpToPx(8).toFloat()
    private var dotsWidthFactor: Float = 2.5f
    private var attachedViewPager: ViewPager? = null

    private val pageChangeListener = object : ViewPager.SimpleOnPageChangeListener() {
        override fun onPageSelected(position: Int) {
            renderDots(position)
        }
    }

    init {
        orientation = HORIZONTAL
        gravity = android.view.Gravity.CENTER
        readAttrs(attrs)
    }

    fun setViewPager(viewPager: ViewPager) {
        attachedViewPager?.removeOnPageChangeListener(pageChangeListener)
        attachedViewPager = viewPager
        viewPager.addOnPageChangeListener(pageChangeListener)
        renderDots(viewPager.currentItem)
    }

    private fun readAttrs(attrs: AttributeSet?) {
        if (attrs == null) return

        val dotsColorAttr = context.obtainStyledAttributes(attrs, intArrayOf(R.attr.dotsColor))
        dotsColor = dotsColorAttr.getColor(0, dotsColor)
        dotsColorAttr.recycle()

        val selectedDotColorAttr = context.obtainStyledAttributes(attrs, intArrayOf(R.attr.selectedDotColor))
        selectedDotColor = selectedDotColorAttr.getColor(0, selectedDotColor)
        selectedDotColorAttr.recycle()

        val dotsSizeAttr = context.obtainStyledAttributes(attrs, intArrayOf(R.attr.dotsSize))
        dotsSizePx = dotsSizeAttr.getDimensionPixelSize(0, dotsSizePx)
        dotsSizeAttr.recycle()

        val dotsSpacingAttr = context.obtainStyledAttributes(attrs, intArrayOf(R.attr.dotsSpacing))
        dotsSpacingPx = dotsSpacingAttr.getDimensionPixelSize(0, dotsSpacingPx)
        dotsSpacingAttr.recycle()

        val dotsCornerAttr = context.obtainStyledAttributes(attrs, intArrayOf(R.attr.dotsCornerRadius))
        dotsCornerRadiusPx = dotsCornerAttr.getDimension(0, dotsCornerRadiusPx)
        dotsCornerAttr.recycle()

        val widthFactorAttr = context.obtainStyledAttributes(attrs, intArrayOf(R.attr.dotsWidthFactor))
        dotsWidthFactor = widthFactorAttr.getFloat(0, dotsWidthFactor)
        widthFactorAttr.recycle()
    }

    private fun renderDots(selectedIndex: Int) {
        val count = attachedViewPager?.adapter?.count ?: 0
        if (count <= 0) {
            removeAllViews()
            return
        }

        if (childCount != count) {
            removeAllViews()
            repeat(count) { addView(createDotView()) }
        }

        for (index in 0 until childCount) {
            val isSelected = index == selectedIndex
            val width = if (isSelected) (dotsSizePx * dotsWidthFactor).toInt() else dotsSizePx
            val params = getChildAt(index).layoutParams as LayoutParams
            params.width = width
            params.height = dotsSizePx
            params.marginStart = dotsSpacingPx
            params.marginEnd = dotsSpacingPx
            getChildAt(index).layoutParams = params
            (getChildAt(index).background as GradientDrawable).apply {
                cornerRadius = dotsCornerRadiusPx
                setColor(if (isSelected) selectedDotColor else dotsColor)
            }
        }
    }

    private fun createDotView(): View {
        return View(context).apply {
            layoutParams = LayoutParams(dotsSizePx, dotsSizePx)
            background = GradientDrawable().apply {
                shape = GradientDrawable.RECTANGLE
                cornerRadius = dotsCornerRadiusPx
                setColor(dotsColor)
            }
        }
    }

    private fun dpToPx(dp: Int): Int = (dp * resources.displayMetrics.density).toInt()
}
