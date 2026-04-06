package com.instagram.common.viewpoint.core;

import com.google.common.collect.ParametricNullness;
import java.util.Comparator;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Be, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class C0946Be extends AbstractC2402ns {
    public C0946Be() {
        super(null);
    }

    private final AbstractC2402ns A00(int result) {
        if (result < 0) {
            return AbstractC2402ns.A02;
        }
        if (result > 0) {
            return AbstractC2402ns.A01;
        }
        return AbstractC2402ns.A00;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2402ns
    public final int A05() {
        return 0;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2402ns
    public final AbstractC2402ns A06(int left, int right) {
        return A00(Integer.compare(left, right));
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2402ns
    public final AbstractC2402ns A07(long left, long right) {
        return A00(Long.compare(left, right));
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2402ns
    public final <T> AbstractC2402ns A08(@ParametricNullness T left, @ParametricNullness T right, Comparator<T> comparator) {
        return A00(comparator.compare(left, right));
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2402ns
    public final AbstractC2402ns A09(boolean left, boolean right) {
        return A00(Boolean.compare(left, right));
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2402ns
    public final AbstractC2402ns A0A(boolean left, boolean right) {
        return A00(Boolean.compare(right, left));
    }
}
