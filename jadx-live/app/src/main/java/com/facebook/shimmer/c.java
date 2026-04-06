package com.facebook.shimmer;

import android.content.res.TypedArray;
import androidx.core.view.ViewCompat;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class c extends b {
    public c() {
        this.f1047a.p = false;
    }

    @Override // com.facebook.shimmer.b
    public final b b(TypedArray typedArray) {
        super.b(typedArray);
        boolean zHasValue = typedArray.hasValue(R$styleable.ShimmerFrameLayout_shimmer_base_color);
        d dVar = this.f1047a;
        if (zHasValue) {
            int color = typedArray.getColor(R$styleable.ShimmerFrameLayout_shimmer_base_color, dVar.e);
            dVar.e = (color & ViewCompat.MEASURED_SIZE_MASK) | (dVar.e & ViewCompat.MEASURED_STATE_MASK);
        }
        if (typedArray.hasValue(R$styleable.ShimmerFrameLayout_shimmer_highlight_color)) {
            dVar.d = typedArray.getColor(R$styleable.ShimmerFrameLayout_shimmer_highlight_color, dVar.d);
        }
        return this;
    }

    @Override // com.facebook.shimmer.b
    public final b c() {
        return this;
    }
}
