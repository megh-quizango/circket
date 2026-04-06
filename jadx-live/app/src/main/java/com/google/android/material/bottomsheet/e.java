package com.google.android.material.bottomsheet;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.StyleRes;
import androidx.appcompat.app.AppCompatDialog;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import com.google.android.material.R$attr;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import com.google.android.material.R$style;
import java.util.ArrayList;
import u2.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class e extends AppCompatDialog {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public BottomSheetBehavior f1174j;
    public FrameLayout k;
    public CoordinatorLayout l;
    public FrameLayout m;
    public boolean n;
    public boolean o;
    public boolean p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public d f1175q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f1176r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public f f1177s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final c f1178t;

    public e(@NonNull Context context) {
        this(context, 0);
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(new int[]{R$attr.enableEdgeToEdge});
        this.f1176r = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
        if (this.f1174j == null) {
            d();
        }
        super.cancel();
    }

    public final void d() {
        if (this.k == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), R$layout.design_bottom_sheet_dialog, null);
            this.k = frameLayout;
            this.l = (CoordinatorLayout) frameLayout.findViewById(R$id.coordinator);
            FrameLayout frameLayout2 = (FrameLayout) this.k.findViewById(R$id.design_bottom_sheet);
            this.m = frameLayout2;
            BottomSheetBehavior bottomSheetBehaviorJ = BottomSheetBehavior.j(frameLayout2);
            this.f1174j = bottomSheetBehaviorJ;
            ArrayList arrayList = bottomSheetBehaviorJ.f1150h0;
            c cVar = this.f1178t;
            if (!arrayList.contains(cVar)) {
                arrayList.add(cVar);
            }
            this.f1174j.o(this.n);
            this.f1177s = new f(this.f1174j, this.m);
        }
    }

    public final FrameLayout e(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        d();
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.k.findViewById(R$id.coordinator);
        if (i10 != 0 && view == null) {
            view = getLayoutInflater().inflate(i10, (ViewGroup) coordinatorLayout, false);
        }
        if (this.f1176r) {
            ViewCompat.setOnApplyWindowInsetsListener(this.k, new b(this));
        }
        this.m.removeAllViews();
        if (layoutParams == null) {
            this.m.addView(view);
        } else {
            this.m.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(R$id.touch_outside).setOnClickListener(new e2.e(this, 0));
        ViewCompat.setAccessibilityDelegate(this.m, new e2.f(this, 0));
        this.m.setOnTouchListener(new d3.c(1));
        return this.k;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            boolean z10 = this.f1176r && Color.alpha(window.getNavigationBarColor()) < 255;
            FrameLayout frameLayout = this.k;
            if (frameLayout != null) {
                frameLayout.setFitsSystemWindows(!z10);
            }
            CoordinatorLayout coordinatorLayout = this.l;
            if (coordinatorLayout != null) {
                coordinatorLayout.setFitsSystemWindows(!z10);
            }
            WindowCompat.setDecorFitsSystemWindows(window, !z10);
            d dVar = this.f1175q;
            if (dVar != null) {
                dVar.e(window);
            }
        }
        f fVar = this.f1177s;
        if (fVar == null) {
            return;
        }
        if (this.n) {
            fVar.a(false);
        } else {
            fVar.b();
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, androidx.activity.ComponentDialog, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setStatusBarColor(0);
            window.addFlags(Integer.MIN_VALUE);
            window.setLayout(-1, -1);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        d dVar = this.f1175q;
        if (dVar != null) {
            dVar.e(null);
        }
        f fVar = this.f1177s;
        if (fVar != null) {
            fVar.b();
        }
    }

    @Override // androidx.activity.ComponentDialog, android.app.Dialog
    public final void onStart() {
        super.onStart();
        BottomSheetBehavior bottomSheetBehavior = this.f1174j;
        if (bottomSheetBehavior == null || bottomSheetBehavior.W != 5) {
            return;
        }
        bottomSheetBehavior.q(4);
    }

    @Override // android.app.Dialog
    public final void setCancelable(boolean z10) {
        f fVar;
        super.setCancelable(z10);
        if (this.n != z10) {
            this.n = z10;
            BottomSheetBehavior bottomSheetBehavior = this.f1174j;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.o(z10);
            }
            if (getWindow() == null || (fVar = this.f1177s) == null) {
                return;
            }
            if (this.n) {
                fVar.a(false);
            } else {
                fVar.b();
            }
        }
    }

    @Override // android.app.Dialog
    public final void setCanceledOnTouchOutside(boolean z10) {
        super.setCanceledOnTouchOutside(z10);
        if (z10 && !this.n) {
            this.n = true;
        }
        this.o = z10;
        this.p = true;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, androidx.activity.ComponentDialog, android.app.Dialog
    public final void setContentView(int i10) {
        super.setContentView(e(null, i10, null));
    }

    @Override // androidx.appcompat.app.AppCompatDialog, androidx.activity.ComponentDialog, android.app.Dialog
    public final void setContentView(View view) {
        super.setContentView(e(view, 0, null));
    }

    @Override // androidx.appcompat.app.AppCompatDialog, androidx.activity.ComponentDialog, android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(e(view, 0, layoutParams));
    }

    public e(@NonNull Context context, @StyleRes int i10) {
        if (i10 == 0) {
            TypedValue typedValue = new TypedValue();
            if (context.getTheme().resolveAttribute(R$attr.bottomSheetDialogTheme, typedValue, true)) {
                i10 = typedValue.resourceId;
            } else {
                i10 = R$style.Theme_Design_Light_BottomSheetDialog;
            }
        }
        super(context, i10);
        this.n = true;
        this.o = true;
        this.f1178t = new c(this);
        supportRequestWindowFeature(1);
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(new int[]{R$attr.enableEdgeToEdge});
        this.f1176r = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
    }
}
