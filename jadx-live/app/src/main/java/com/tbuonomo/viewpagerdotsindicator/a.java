package com.tbuonomo.viewpagerdotsindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager2.widget.ViewPager2;
import d8.b;
import d8.c;
import d8.f;
import d9.e;
import e8.j;
import java.util.ArrayList;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a extends FrameLayout {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f1770q = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f1771j;
    public boolean k;
    public int l;
    public float m;
    public float n;
    public float o;
    public b p;

    /* JADX INFO: renamed from: com.tbuonomo.viewpagerdotsindicator.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C0225a {
        public C0225a(k kVar) {
        }
    }

    static {
        new C0225a(null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(Context context) {
        this(context, null, 0, 6, null);
        s.g(context, "context");
    }

    public abstract void a(int i10);

    public abstract f b();

    public abstract void c(int i10);

    public final void d() {
        if (this.p == null) {
            return;
        }
        post(new d8.a(this, 1));
    }

    public final void e() {
        int size = this.f1771j.size();
        for (int i10 = 0; i10 < size; i10++) {
            c(i10);
        }
    }

    public abstract void f();

    public final boolean getDotsClickable() {
        return this.k;
    }

    public final int getDotsColor() {
        return this.l;
    }

    public final float getDotsCornerRadius() {
        return this.n;
    }

    public final float getDotsSize() {
        return this.m;
    }

    public final float getDotsSpacing() {
        return this.o;
    }

    public final b getPager() {
        return this.p;
    }

    public abstract c getType();

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        post(new d8.a(this, 0));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (getLayoutDirection() == 1) {
            setLayoutDirection(0);
            setRotation(180.0f);
            requestLayout();
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(parcelable);
        post(new d8.a(this, 2));
    }

    public final void setDotsClickable(boolean z10) {
        this.k = z10;
    }

    public final void setDotsColor(int i10) {
        this.l = i10;
        e();
    }

    public final void setDotsCornerRadius(float f) {
        this.n = f;
    }

    public final void setDotsSize(float f) {
        this.m = f;
    }

    public final void setDotsSpacing(float f) {
        this.o = f;
    }

    public final void setPager(b bVar) {
        this.p = bVar;
    }

    @e
    public final void setPointsColor(int i10) {
        setDotsColor(i10);
        e();
    }

    @e
    public final void setViewPager(ViewPager viewPager) {
        s.g(viewPager, "viewPager");
        new j().d(this, viewPager);
    }

    @e
    public final void setViewPager2(ViewPager2 viewPager2) {
        s.g(viewPager2, "viewPager2");
        new e8.f().d(this, viewPager2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        s.g(context, "context");
    }

    public /* synthetic */ a(Context context, AttributeSet attributeSet, int i10, int i11, k kVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        s.g(context, "context");
        this.f1771j = new ArrayList();
        this.k = true;
        this.l = -16711681;
        getType().getClass();
        float f = getContext().getResources().getDisplayMetrics().density * 16.0f;
        this.m = f;
        this.n = f / 2.0f;
        this.o = getContext().getResources().getDisplayMetrics().density * getType().f1810j;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, getType().k);
            s.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            setDotsColor(typedArrayObtainStyledAttributes.getColor(getType().l, -16711681));
            this.m = typedArrayObtainStyledAttributes.getDimension(getType().m, this.m);
            this.n = typedArrayObtainStyledAttributes.getDimension(getType().o, this.n);
            this.o = typedArrayObtainStyledAttributes.getDimension(getType().n, this.o);
            this.k = typedArrayObtainStyledAttributes.getBoolean(getType().p, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
