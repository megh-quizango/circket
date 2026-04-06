package com.tbuonomo.viewpagerdotsindicator;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import com.tbuonomo.viewpagerdotsindicator.DotsIndicator;
import d8.b;
import d8.c;
import d8.d;
import d8.f;
import d9.e;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred(parameters = 0)
public final class DotsIndicator extends com.tbuonomo.viewpagerdotsindicator.a {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ int f1763x = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final LinearLayout f1764r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final float f1765s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f1766t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final float f1767u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f1768v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ArgbEvaluator f1769w;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a {
        public a(k kVar) {
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DotsIndicator(Context context) {
        this(context, null, 0, 6, null);
        s.g(context, "context");
    }

    @Override // com.tbuonomo.viewpagerdotsindicator.a
    public final void a(final int i10) {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R$layout.dot_layout, (ViewGroup) this, false);
        ImageView imageView = (ImageView) viewInflate.findViewById(R$id.dot);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        s.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        viewInflate.setLayoutDirection(0);
        int dotsSize = (int) getDotsSize();
        layoutParams2.height = dotsSize;
        layoutParams2.width = dotsSize;
        layoutParams2.setMargins((int) getDotsSpacing(), 0, (int) getDotsSpacing(), 0);
        d dVar = new d();
        dVar.setCornerRadius(getDotsCornerRadius());
        if (isInEditMode()) {
            dVar.setColor(i10 == 0 ? this.f1768v : getDotsColor());
        } else {
            b pager = getPager();
            s.d(pager);
            dVar.setColor(pager.a() == i10 ? this.f1768v : getDotsColor());
        }
        imageView.setBackground(dVar);
        viewInflate.setOnClickListener(new View.OnClickListener() { // from class: d8.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i11 = DotsIndicator.f1763x;
                DotsIndicator dotsIndicator = this.f1811j;
                if (dotsIndicator.getDotsClickable()) {
                    b pager2 = dotsIndicator.getPager();
                    int count = pager2 != null ? pager2.getCount() : 0;
                    int i12 = i10;
                    if (i12 < count) {
                        b pager3 = dotsIndicator.getPager();
                        s.d(pager3);
                        pager3.b(i12);
                    }
                }
            }
        });
        int i11 = (int) (this.f1767u * 0.8f);
        viewInflate.setPadding(i11, viewInflate.getPaddingTop(), i11, viewInflate.getPaddingBottom());
        int i12 = (int) (this.f1767u * 2);
        viewInflate.setPadding(viewInflate.getPaddingLeft(), i12, viewInflate.getPaddingRight(), i12);
        imageView.setElevation(this.f1767u);
        this.f1771j.add(imageView);
        LinearLayout linearLayout = this.f1764r;
        if (linearLayout != null) {
            linearLayout.addView(viewInflate);
        } else {
            s.o("linearLayout");
            throw null;
        }
    }

    @Override // com.tbuonomo.viewpagerdotsindicator.a
    public final f b() {
        return new f(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0042  */
    @Override // com.tbuonomo.viewpagerdotsindicator.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(int r4) {
        /*
            r3 = this;
            java.util.ArrayList r0 = r3.f1771j
            java.lang.Object r0 = r0.get(r4)
            java.lang.String r1 = "get(...)"
            kotlin.jvm.internal.s.f(r0, r1)
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            android.graphics.drawable.Drawable r1 = r0.getBackground()
            boolean r2 = r1 instanceof d8.d
            if (r2 == 0) goto L18
            d8.d r1 = (d8.d) r1
            goto L19
        L18:
            r1 = 0
        L19:
            if (r1 == 0) goto L47
            d8.b r2 = r3.getPager()
            kotlin.jvm.internal.s.d(r2)
            int r2 = r2.a()
            if (r4 == r2) goto L42
            boolean r2 = r3.f1766t
            if (r2 == 0) goto L3a
            d8.b r2 = r3.getPager()
            kotlin.jvm.internal.s.d(r2)
            int r2 = r2.a()
            if (r4 >= r2) goto L3a
            goto L42
        L3a:
            int r4 = r3.getDotsColor()
            r1.setColor(r4)
            goto L47
        L42:
            int r4 = r3.f1768v
            r1.setColor(r4)
        L47:
            r0.setBackground(r1)
            r0.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tbuonomo.viewpagerdotsindicator.DotsIndicator.c(int):void");
    }

    @Override // com.tbuonomo.viewpagerdotsindicator.a
    public final void f() {
        LinearLayout linearLayout = this.f1764r;
        if (linearLayout == null) {
            s.o("linearLayout");
            throw null;
        }
        if (linearLayout == null) {
            s.o("linearLayout");
            throw null;
        }
        linearLayout.removeViewAt(linearLayout.getChildCount() - 1);
        this.f1771j.remove(r0.size() - 1);
    }

    public final int getSelectedDotColor() {
        return this.f1768v;
    }

    @Override // com.tbuonomo.viewpagerdotsindicator.a
    public c getType() {
        return c.f1808q;
    }

    public final void setSelectedDotColor(int i10) {
        this.f1768v = i10;
        e();
    }

    @e
    public final void setSelectedPointColor(int i10) {
        setSelectedDotColor(i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DotsIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        s.g(context, "context");
    }

    public /* synthetic */ DotsIndicator(Context context, AttributeSet attributeSet, int i10, int i11, k kVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DotsIndicator(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        s.g(context, "context");
        this.f1769w = new ArgbEvaluator();
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.f1764r = linearLayout;
        linearLayout.setOrientation(0);
        LinearLayout linearLayout2 = this.f1764r;
        if (linearLayout2 != null) {
            addView(linearLayout2, -2, -2);
            this.f1765s = 2.5f;
            if (attributeSet != null) {
                TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.DotsIndicator);
                s.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
                setSelectedDotColor(typedArrayObtainStyledAttributes.getColor(R$styleable.DotsIndicator_selectedDotColor, -16711681));
                float f = typedArrayObtainStyledAttributes.getFloat(R$styleable.DotsIndicator_dotsWidthFactor, 2.5f);
                this.f1765s = f;
                if (f < 1.0f) {
                    Log.w("DotsIndicator", "The dotsWidthFactor can't be set under 1.0f, please set an higher value");
                    this.f1765s = 1.0f;
                }
                this.f1766t = typedArrayObtainStyledAttributes.getBoolean(R$styleable.DotsIndicator_progressMode, false);
                this.f1767u = typedArrayObtainStyledAttributes.getDimension(R$styleable.DotsIndicator_dotsElevation, 0.0f);
                typedArrayObtainStyledAttributes.recycle();
            }
            if (isInEditMode()) {
                for (int i11 = 0; i11 < 5; i11++) {
                    a(i11);
                }
                d();
                return;
            }
            return;
        }
        s.o("linearLayout");
        throw null;
    }
}
