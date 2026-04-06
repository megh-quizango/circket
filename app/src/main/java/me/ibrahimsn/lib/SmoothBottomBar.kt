package me.ibrahimsn.lib

import android.content.Context
import android.content.res.ColorStateList
import android.util.AttributeSet
import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.annotation.ColorInt
import com.google.android.material.navigation.NavigationBarView
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.cricketlive.star.cricketsports.freewatchmatches.fastcricketupdates.R

class SmoothBottomBar @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : FrameLayout(context, attrs, defStyleAttr) {
    private val navigationView = BottomNavigationView(context)
    private var itemIds: List<Int> = emptyList()
    private var listener: ((Int) -> Unit)? = null
    private var suppressCallback = false

    init {
        val typedArray = context.obtainStyledAttributes(attrs, R.styleable.SmoothBottomBar)
        val menuRes = typedArray.getResourceId(R.styleable.SmoothBottomBar_menu, 0)
        @ColorInt val background = typedArray.getColor(R.styleable.SmoothBottomBar_backgroundColor, 0)
        val tint = typedArray.getColorStateList(R.styleable.SmoothBottomBar_textColor)
        typedArray.recycle()

        navigationView.layoutParams = LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.MATCH_PARENT,
        )
        if (menuRes != 0) {
            navigationView.inflateMenu(menuRes)
            itemIds = buildList {
                for (index in 0 until navigationView.menu.size()) {
                    add(navigationView.menu.getItem(index).itemId)
                }
            }
        }
        if (background != 0) {
            navigationView.setBackgroundColor(background)
        }
        tint?.let {
            navigationView.itemIconTintList = it
            navigationView.itemTextColor = it
        } ?: run {
            val fallback = ColorStateList.valueOf(0xFFFFFFFF.toInt())
            navigationView.itemIconTintList = fallback
            navigationView.itemTextColor = fallback
        }
        navigationView.labelVisibilityMode = NavigationBarView.LABEL_VISIBILITY_LABELED
        navigationView.setOnItemSelectedListener { item ->
            if (suppressCallback) {
                return@setOnItemSelectedListener true
            }
            val index = itemIds.indexOf(item.itemId).coerceAtLeast(0)
            listener?.invoke(index)
            true
        }
        addView(navigationView)
    }

    fun setOnItemSelectedListener(listener: (Int) -> Unit) {
        this.listener = listener
    }

    fun setItemActiveIndex(index: Int) {
        itemIds.getOrNull(index)?.let { targetId ->
            if (navigationView.selectedItemId == targetId) return
            suppressCallback = true
            navigationView.selectedItemId = targetId
            suppressCallback = false
        }
    }
}
