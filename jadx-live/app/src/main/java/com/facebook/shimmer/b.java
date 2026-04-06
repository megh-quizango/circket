package com.facebook.shimmer;

import android.content.res.TypedArray;
import androidx.core.view.ViewCompat;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f1047a = new d();

    public final d a() {
        d dVar = this.f1047a;
        int[] iArr = dVar.b;
        int i10 = dVar.f;
        if (i10 != 1) {
            int i11 = dVar.e;
            iArr[0] = i11;
            int i12 = dVar.d;
            iArr[1] = i12;
            iArr[2] = i12;
            iArr[3] = i11;
        } else {
            int i13 = dVar.d;
            iArr[0] = i13;
            iArr[1] = i13;
            int i14 = dVar.e;
            iArr[2] = i14;
            iArr[3] = i14;
        }
        float[] fArr = dVar.f1048a;
        if (i10 != 1) {
            fArr[0] = Math.max(((1.0f - dVar.k) - dVar.l) / 2.0f, 0.0f);
            fArr[1] = Math.max(((1.0f - dVar.k) - 0.001f) / 2.0f, 0.0f);
            fArr[2] = Math.min(((dVar.k + 1.0f) + 0.001f) / 2.0f, 1.0f);
            fArr[3] = Math.min(((dVar.k + 1.0f) + dVar.l) / 2.0f, 1.0f);
            return dVar;
        }
        fArr[0] = 0.0f;
        fArr[1] = Math.min(dVar.k, 1.0f);
        fArr[2] = Math.min(dVar.k + dVar.l, 1.0f);
        fArr[3] = 1.0f;
        return dVar;
    }

    public b b(TypedArray typedArray) {
        boolean zHasValue = typedArray.hasValue(R$styleable.ShimmerFrameLayout_shimmer_clip_to_children);
        d dVar = this.f1047a;
        if (zHasValue) {
            dVar.n = typedArray.getBoolean(R$styleable.ShimmerFrameLayout_shimmer_clip_to_children, dVar.n);
        }
        if (typedArray.hasValue(R$styleable.ShimmerFrameLayout_shimmer_auto_start)) {
            dVar.o = typedArray.getBoolean(R$styleable.ShimmerFrameLayout_shimmer_auto_start, dVar.o);
        }
        if (typedArray.hasValue(R$styleable.ShimmerFrameLayout_shimmer_base_alpha)) {
            dVar.e = (((int) (Math.min(1.0f, Math.max(0.0f, typedArray.getFloat(R$styleable.ShimmerFrameLayout_shimmer_base_alpha, 0.3f))) * 255.0f)) << 24) | (dVar.e & ViewCompat.MEASURED_SIZE_MASK);
        }
        if (typedArray.hasValue(R$styleable.ShimmerFrameLayout_shimmer_highlight_alpha)) {
            dVar.d = (((int) (Math.min(1.0f, Math.max(0.0f, typedArray.getFloat(R$styleable.ShimmerFrameLayout_shimmer_highlight_alpha, 1.0f))) * 255.0f)) << 24) | (16777215 & dVar.d);
        }
        if (typedArray.hasValue(R$styleable.ShimmerFrameLayout_shimmer_duration)) {
            long j10 = typedArray.getInt(R$styleable.ShimmerFrameLayout_shimmer_duration, (int) dVar.f1053s);
            if (j10 < 0) {
                throw new IllegalArgumentException(androidx.compose.foundation.b.q(j10, "Given a negative duration: "));
            }
            dVar.f1053s = j10;
        }
        if (typedArray.hasValue(R$styleable.ShimmerFrameLayout_shimmer_repeat_count)) {
            dVar.f1051q = typedArray.getInt(R$styleable.ShimmerFrameLayout_shimmer_repeat_count, dVar.f1051q);
        }
        if (typedArray.hasValue(R$styleable.ShimmerFrameLayout_shimmer_repeat_delay)) {
            long j11 = typedArray.getInt(R$styleable.ShimmerFrameLayout_shimmer_repeat_delay, (int) dVar.f1054t);
            if (j11 < 0) {
                throw new IllegalArgumentException(androidx.compose.foundation.b.q(j11, "Given a negative repeat delay: "));
            }
            dVar.f1054t = j11;
        }
        if (typedArray.hasValue(R$styleable.ShimmerFrameLayout_shimmer_repeat_mode)) {
            dVar.f1052r = typedArray.getInt(R$styleable.ShimmerFrameLayout_shimmer_repeat_mode, dVar.f1052r);
        }
        if (typedArray.hasValue(R$styleable.ShimmerFrameLayout_shimmer_direction)) {
            int i10 = typedArray.getInt(R$styleable.ShimmerFrameLayout_shimmer_direction, dVar.c);
            if (i10 == 1) {
                dVar.c = 1;
            } else if (i10 == 2) {
                dVar.c = 2;
            } else if (i10 != 3) {
                dVar.c = 0;
            } else {
                dVar.c = 3;
            }
        }
        if (typedArray.hasValue(R$styleable.ShimmerFrameLayout_shimmer_shape)) {
            if (typedArray.getInt(R$styleable.ShimmerFrameLayout_shimmer_shape, dVar.f) != 1) {
                dVar.f = 0;
            } else {
                dVar.f = 1;
            }
        }
        if (typedArray.hasValue(R$styleable.ShimmerFrameLayout_shimmer_dropoff)) {
            float f = typedArray.getFloat(R$styleable.ShimmerFrameLayout_shimmer_dropoff, dVar.l);
            if (f < 0.0f) {
                throw new IllegalArgumentException("Given invalid dropoff value: " + f);
            }
            dVar.l = f;
        }
        if (typedArray.hasValue(R$styleable.ShimmerFrameLayout_shimmer_fixed_width)) {
            int dimensionPixelSize = typedArray.getDimensionPixelSize(R$styleable.ShimmerFrameLayout_shimmer_fixed_width, dVar.g);
            if (dimensionPixelSize < 0) {
                throw new IllegalArgumentException(a5.a.h(dimensionPixelSize, "Given invalid width: "));
            }
            dVar.g = dimensionPixelSize;
        }
        if (typedArray.hasValue(R$styleable.ShimmerFrameLayout_shimmer_fixed_height)) {
            int dimensionPixelSize2 = typedArray.getDimensionPixelSize(R$styleable.ShimmerFrameLayout_shimmer_fixed_height, dVar.h);
            if (dimensionPixelSize2 < 0) {
                throw new IllegalArgumentException(a5.a.h(dimensionPixelSize2, "Given invalid height: "));
            }
            dVar.h = dimensionPixelSize2;
        }
        if (typedArray.hasValue(R$styleable.ShimmerFrameLayout_shimmer_intensity)) {
            float f8 = typedArray.getFloat(R$styleable.ShimmerFrameLayout_shimmer_intensity, dVar.k);
            if (f8 < 0.0f) {
                throw new IllegalArgumentException("Given invalid intensity value: " + f8);
            }
            dVar.k = f8;
        }
        if (typedArray.hasValue(R$styleable.ShimmerFrameLayout_shimmer_width_ratio)) {
            float f10 = typedArray.getFloat(R$styleable.ShimmerFrameLayout_shimmer_width_ratio, dVar.f1049i);
            if (f10 < 0.0f) {
                throw new IllegalArgumentException("Given invalid width ratio: " + f10);
            }
            dVar.f1049i = f10;
        }
        if (typedArray.hasValue(R$styleable.ShimmerFrameLayout_shimmer_height_ratio)) {
            float f11 = typedArray.getFloat(R$styleable.ShimmerFrameLayout_shimmer_height_ratio, dVar.f1050j);
            if (f11 < 0.0f) {
                throw new IllegalArgumentException("Given invalid height ratio: " + f11);
            }
            dVar.f1050j = f11;
        }
        if (typedArray.hasValue(R$styleable.ShimmerFrameLayout_shimmer_tilt)) {
            dVar.m = typedArray.getFloat(R$styleable.ShimmerFrameLayout_shimmer_tilt, dVar.m);
        }
        return c();
    }

    public abstract b c();
}
