package com.google.android.material.tabs;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.tabs.TabLayout;
import s2.o0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class a {
    public static RectF a(TabLayout tabLayout, View view) {
        if (view == null) {
            return new RectF();
        }
        if (tabLayout.O || !(view instanceof TabLayout.c)) {
            return new RectF(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
        TabLayout.c cVar = (TabLayout.c) view;
        int contentWidth = cVar.getContentWidth();
        int contentHeight = cVar.getContentHeight();
        int iC = (int) o0.c(cVar.getContext(), 24);
        if (contentWidth < iC) {
            contentWidth = iC;
        }
        int right = (cVar.getRight() + cVar.getLeft()) / 2;
        int bottom = (cVar.getBottom() + cVar.getTop()) / 2;
        int i10 = contentWidth / 2;
        return new RectF(right - i10, bottom - (contentHeight / 2), i10 + right, (right / 2) + bottom);
    }

    public void b(TabLayout tabLayout, View view, View view2, float f, Drawable drawable) {
        RectF rectFA = a(tabLayout, view);
        RectF rectFA2 = a(tabLayout, view2);
        drawable.setBounds(y1.a.c((int) rectFA.left, (int) rectFA2.left, f), drawable.getBounds().top, y1.a.c((int) rectFA.right, (int) rectFA2.right, f), drawable.getBounds().bottom);
    }
}
