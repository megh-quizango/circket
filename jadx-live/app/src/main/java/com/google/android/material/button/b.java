package com.google.android.material.button;

import a4.g;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RestrictTo;
import b3.a0;
import b3.b0;
import b3.c0;
import b3.d;
import b3.d0;
import b3.n;
import b3.z;
import com.google.android.material.R$attr;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import f2.c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.TreeMap;
import org.xmlpull.v1.XmlPullParserException;
import s2.i0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class b extends LinearLayout {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f1197t = R$style.Widget_Material3_MaterialButtonGroup;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f1198j;
    public final ArrayList k;
    public final g l;
    public final c m;
    public Integer[] n;
    public z o;
    public b0 p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1199q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public d0 f1200r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f1201s;

    public b(@NonNull Context context) {
        this(context, null);
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            if (c(i10)) {
                return i10;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (c(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    private void setGeneratedIdIfNeeded(@NonNull MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            materialButton.setId(View.generateViewId());
        }
    }

    public final void a() {
        int iMin;
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        if (firstVisibleChildIndex == -1) {
            return;
        }
        for (int i10 = firstVisibleChildIndex + 1; i10 < getChildCount(); i10++) {
            MaterialButton materialButton = (MaterialButton) getChildAt(i10);
            MaterialButton materialButton2 = (MaterialButton) getChildAt(i10 - 1);
            if (this.f1199q <= 0) {
                iMin = Math.min(materialButton.getStrokeWidth(), materialButton2.getStrokeWidth());
                materialButton.setShouldDrawSurfaceColorStroke(true);
                materialButton2.setShouldDrawSurfaceColorStroke(true);
            } else {
                materialButton.setShouldDrawSurfaceColorStroke(false);
                materialButton2.setShouldDrawSurfaceColorStroke(false);
                iMin = 0;
            }
            ViewGroup.LayoutParams layoutParams = materialButton.getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : new LinearLayout.LayoutParams(layoutParams.width, layoutParams.height);
            if (getOrientation() == 0) {
                layoutParams2.setMarginEnd(0);
                layoutParams2.setMarginStart(this.f1199q - iMin);
                layoutParams2.topMargin = 0;
            } else {
                layoutParams2.bottomMargin = 0;
                layoutParams2.topMargin = this.f1199q - iMin;
                layoutParams2.setMarginStart(0);
            }
            materialButton.setLayoutParams(layoutParams2);
        }
        if (getChildCount() == 0 || firstVisibleChildIndex == -1) {
            return;
        }
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) ((MaterialButton) getChildAt(firstVisibleChildIndex)).getLayoutParams();
        if (getOrientation() == 1) {
            layoutParams3.topMargin = 0;
            layoutParams3.bottomMargin = 0;
        } else {
            layoutParams3.setMarginEnd(0);
            layoutParams3.setMarginStart(0);
            layoutParams3.leftMargin = 0;
            layoutParams3.rightMargin = 0;
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            Log.e("MButtonGroup", "Child views must be of type MaterialButton.");
            return;
        }
        d();
        this.f1201s = true;
        super.addView(view, i10, layoutParams);
        MaterialButton materialButton = (MaterialButton) view;
        setGeneratedIdIfNeeded(materialButton);
        materialButton.setOnPressedChangeListenerInternal(this.l);
        this.f1198j.add(materialButton.getShapeAppearanceModel());
        this.k.add(materialButton.getStateListShapeAppearanceModel());
        materialButton.setEnabled(isEnabled());
    }

    public final void b() {
        MaterialButton materialButton;
        MaterialButton materialButton2;
        float fMax;
        if (this.f1200r == null || getChildCount() == 0) {
            return;
        }
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        int iMin = Integer.MAX_VALUE;
        for (int i10 = firstVisibleChildIndex; i10 <= lastVisibleChildIndex; i10++) {
            if (c(i10)) {
                if (c(i10) && this.f1200r != null) {
                    MaterialButton materialButton3 = (MaterialButton) getChildAt(i10);
                    d0 d0Var = this.f1200r;
                    int width = materialButton3.getWidth();
                    int i11 = -width;
                    for (int i12 = 0; i12 < d0Var.f847a; i12++) {
                        c0 c0Var = (c0) d0Var.d[i12].k;
                        int i13 = c0Var.f846a;
                        float f = c0Var.b;
                        if (i13 == 2) {
                            fMax = Math.max(i11, f);
                        } else if (i13 == 1) {
                            fMax = Math.max(i11, width * f);
                        }
                        i11 = (int) fMax;
                    }
                    int iMax = Math.max(0, i11);
                    int i14 = i10 - 1;
                    while (true) {
                        materialButton = null;
                        if (i14 < 0) {
                            materialButton2 = null;
                            break;
                        } else {
                            if (c(i14)) {
                                materialButton2 = (MaterialButton) getChildAt(i14);
                                break;
                            }
                            i14--;
                        }
                    }
                    int allowedWidthDecrease = materialButton2 == null ? 0 : materialButton2.getAllowedWidthDecrease();
                    int childCount = getChildCount();
                    int i15 = i10 + 1;
                    while (true) {
                        if (i15 >= childCount) {
                            break;
                        }
                        if (c(i15)) {
                            materialButton = (MaterialButton) getChildAt(i15);
                            break;
                        }
                        i15++;
                    }
                    iMin = Math.min(iMax, allowedWidthDecrease + (materialButton != null ? materialButton.getAllowedWidthDecrease() : 0));
                }
                if (i10 != firstVisibleChildIndex && i10 != lastVisibleChildIndex) {
                    iMin /= 2;
                }
                iMin = Math.min(iMin, iMin);
            }
        }
        int i16 = firstVisibleChildIndex;
        while (i16 <= lastVisibleChildIndex) {
            if (c(i16)) {
                ((MaterialButton) getChildAt(i16)).setSizeChange(this.f1200r);
                ((MaterialButton) getChildAt(i16)).setWidthChangeMax((i16 == firstVisibleChildIndex || i16 == lastVisibleChildIndex) ? iMin : iMin * 2);
            }
            i16++;
        }
    }

    public final boolean c(int i10) {
        return getChildAt(i10).getVisibility() != 8;
    }

    public final void d() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            MaterialButton materialButton = (MaterialButton) getChildAt(i10);
            LinearLayout.LayoutParams layoutParams = materialButton.B;
            if (layoutParams != null) {
                materialButton.setLayoutParams(layoutParams);
                materialButton.B = null;
                materialButton.f1188y = -1.0f;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        TreeMap treeMap = new TreeMap(this.m);
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            treeMap.put((MaterialButton) getChildAt(i10), Integer.valueOf(i10));
        }
        this.n = (Integer[]) treeMap.values().toArray(new Integer[0]);
        super.dispatchDraw(canvas);
    }

    public final void e() {
        int i10;
        if (!(this.o == null && this.p == null) && this.f1201s) {
            this.f1201s = false;
            int childCount = getChildCount();
            int firstVisibleChildIndex = getFirstVisibleChildIndex();
            int lastVisibleChildIndex = getLastVisibleChildIndex();
            int i11 = 0;
            while (i11 < childCount) {
                MaterialButton materialButton = (MaterialButton) getChildAt(i11);
                if (materialButton.getVisibility() != 8) {
                    boolean z10 = i11 == firstVisibleChildIndex;
                    boolean z11 = i11 == lastVisibleChildIndex;
                    b0 b0Var = this.p;
                    if (b0Var == null || (!z10 && !z11)) {
                        b0Var = (b0) this.k.get(i11);
                    }
                    a0 a0Var = b0Var == null ? new a0((n) this.f1198j.get(i11)) : new a0(b0Var);
                    boolean z12 = getOrientation() == 0;
                    boolean z13 = getLayoutDirection() == 1;
                    if (z12) {
                        i10 = z10 ? 5 : 0;
                        if (z11) {
                            i10 |= 10;
                        }
                        if (z13) {
                            i10 = ((i10 & 5) << 1) | ((i10 & 10) >> 1);
                        }
                    } else {
                        i10 = z10 ? 3 : 0;
                        if (z11) {
                            i10 |= 12;
                        }
                    }
                    int i12 = ~i10;
                    z zVar = this.o;
                    if ((i12 | 1) == i12) {
                        a0Var.e = zVar;
                    }
                    if ((i12 | 2) == i12) {
                        a0Var.f = zVar;
                    }
                    if ((i12 | 4) == i12) {
                        a0Var.g = zVar;
                    }
                    if ((i12 | 8) == i12) {
                        a0Var.h = zVar;
                    }
                    b0 b0Var2 = a0Var.f842a == 0 ? null : new b0(a0Var);
                    if (b0Var2.d()) {
                        materialButton.setStateListShapeAppearanceModel(b0Var2);
                    } else {
                        materialButton.setShapeAppearanceModel(b0Var2.c());
                    }
                }
                i11++;
            }
        }
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public d0 getButtonSizeChange() {
        return this.f1200r;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i10, int i11) {
        Integer[] numArr = this.n;
        if (numArr != null && i11 < numArr.length) {
            return numArr[i11].intValue();
        }
        Log.w("MButtonGroup", "Child order wasn't updated");
        return i11;
    }

    @NonNull
    public d getInnerCornerSize() {
        return this.o.b;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public z getInnerCornerSizeStateList() {
        return this.o;
    }

    @Nullable
    public n getShapeAppearance() {
        b0 b0Var = this.p;
        if (b0Var == null) {
            return null;
        }
        return b0Var.c();
    }

    @Px
    public int getSpacing() {
        return this.f1199q;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public b0 getStateListShapeAppearance() {
        return this.p;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10) {
            d();
            b();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        e();
        a();
        super.onMeasure(i10, i11);
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            ((MaterialButton) view).setOnPressedChangeListenerInternal(null);
        }
        int iIndexOfChild = indexOfChild(view);
        if (iIndexOfChild >= 0) {
            this.f1198j.remove(iIndexOfChild);
            this.k.remove(iIndexOfChild);
        }
        this.f1201s = true;
        e();
        d();
        a();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setButtonSizeChange(@NonNull d0 d0Var) {
        if (this.f1200r != d0Var) {
            this.f1200r = d0Var;
            b();
            requestLayout();
            invalidate();
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            ((MaterialButton) getChildAt(i10)).setEnabled(z10);
        }
    }

    public void setInnerCornerSize(@NonNull d dVar) {
        this.o = z.b(dVar);
        this.f1201s = true;
        e();
        invalidate();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setInnerCornerSizeStateList(@NonNull z zVar) {
        this.o = zVar;
        this.f1201s = true;
        e();
        invalidate();
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i10) {
        if (getOrientation() != i10) {
            this.f1201s = true;
        }
        super.setOrientation(i10);
    }

    public void setShapeAppearance(@Nullable n nVar) {
        a0 a0Var = new a0(nVar);
        this.p = a0Var.f842a == 0 ? null : new b0(a0Var);
        this.f1201s = true;
        e();
        invalidate();
    }

    public void setSpacing(@Px int i10) {
        this.f1199q = i10;
        invalidate();
        requestLayout();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setStateListShapeAppearance(@Nullable b0 b0Var) {
        this.p = b0Var;
        this.f1201s = true;
        e();
        invalidate();
    }

    public b(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.materialButtonGroupStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        z zVarB;
        XmlResourceParser xml;
        int next;
        d0 d0Var;
        AttributeSet attributeSetAsAttributeSet;
        int next2;
        int i11 = f1197t;
        super(i3.a.a(context, attributeSet, i10, i11), attributeSet, i10);
        this.f1198j = new ArrayList();
        this.k = new ArrayList();
        this.l = new g(this, 7);
        this.m = new c(this, 0);
        this.f1201s = true;
        Context context2 = getContext();
        TypedArray typedArrayD = i0.d(context2, attributeSet, R$styleable.MaterialButtonGroup, i10, i11, new int[0]);
        if (typedArrayD.hasValue(R$styleable.MaterialButtonGroup_buttonSizeChange)) {
            int resourceId = typedArrayD.getResourceId(R$styleable.MaterialButtonGroup_buttonSizeChange, 0);
            if (resourceId != 0 && context2.getResources().getResourceTypeName(resourceId).equals("xml")) {
                try {
                    xml = context2.getResources().getXml(resourceId);
                    try {
                        d0Var = new d0();
                        attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                        do {
                            next2 = xml.next();
                            if (next2 == 2) {
                                break;
                            }
                        } while (next2 != 1);
                    } finally {
                    }
                } catch (Resources.NotFoundException | IOException | XmlPullParserException unused) {
                    d0Var = null;
                }
                if (next2 == 2) {
                    if (xml.getName().equals("selector")) {
                        d0Var.a(context2, xml, attributeSetAsAttributeSet, context2.getTheme());
                    }
                    xml.close();
                    this.f1200r = d0Var;
                } else {
                    throw new XmlPullParserException("No start tag found");
                }
            } else {
                d0Var = null;
                this.f1200r = d0Var;
            }
        }
        if (typedArrayD.hasValue(R$styleable.MaterialButtonGroup_shapeAppearance)) {
            b0 b0VarB = b0.b(context2, typedArrayD, R$styleable.MaterialButtonGroup_shapeAppearance);
            this.p = b0VarB;
            if (b0VarB == null) {
                a0 a0Var = new a0(n.a(context2, typedArrayD.getResourceId(R$styleable.MaterialButtonGroup_shapeAppearance, 0), typedArrayD.getResourceId(R$styleable.MaterialButtonGroup_shapeAppearanceOverlay, 0)).a());
                this.p = a0Var.f842a != 0 ? new b0(a0Var) : null;
            }
        }
        if (typedArrayD.hasValue(R$styleable.MaterialButtonGroup_innerCornerSize)) {
            int i12 = R$styleable.MaterialButtonGroup_innerCornerSize;
            b3.a aVar = new b3.a(0.0f);
            int resourceId2 = typedArrayD.getResourceId(i12, 0);
            if (resourceId2 == 0 || !context2.getResources().getResourceTypeName(resourceId2).equals("xml")) {
                zVarB = z.b(n.e(typedArrayD, i12, aVar));
            } else {
                try {
                    xml = context2.getResources().getXml(resourceId2);
                    try {
                        z zVar = new z();
                        AttributeSet attributeSetAsAttributeSet2 = Xml.asAttributeSet(xml);
                        do {
                            next = xml.next();
                            if (next == 2) {
                                break;
                            }
                        } while (next != 1);
                        if (next == 2) {
                            if (xml.getName().equals("selector")) {
                                zVar.d(context2, xml, attributeSetAsAttributeSet2, context2.getTheme());
                            }
                            xml.close();
                            zVarB = zVar;
                        } else {
                            throw new XmlPullParserException("No start tag found");
                        }
                    } finally {
                    }
                } catch (Resources.NotFoundException | IOException | XmlPullParserException unused2) {
                    zVarB = z.b(aVar);
                }
            }
            this.o = zVarB;
        }
        this.f1199q = typedArrayD.getDimensionPixelSize(R$styleable.MaterialButtonGroup_android_spacing, 0);
        setChildrenDrawingOrderEnabled(true);
        setEnabled(typedArrayD.getBoolean(R$styleable.MaterialButtonGroup_android_enabled, true));
        typedArrayD.recycle();
    }
}
