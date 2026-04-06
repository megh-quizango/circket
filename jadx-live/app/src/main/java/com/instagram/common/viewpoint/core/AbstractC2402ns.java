package com.instagram.common.viewpoint.core;

import com.google.common.collect.ElementTypesAreNonnullByDefault;
import com.google.common.collect.ParametricNullness;
import java.util.Comparator;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ns, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
@ElementTypesAreNonnullByDefault
public abstract class AbstractC2402ns {
    public static final AbstractC2402ns A00 = new C0946Be();
    public static final AbstractC2402ns A02 = new C0944Bc(-1);
    public static final AbstractC2402ns A01 = new C0944Bc(1);

    public abstract int A05();

    public abstract AbstractC2402ns A06(int left, int right);

    public abstract AbstractC2402ns A07(long left, long right);

    public abstract <T> AbstractC2402ns A08(@ParametricNullness T left, @ParametricNullness T right, Comparator<T> comparator);

    public abstract AbstractC2402ns A09(boolean left, boolean right);

    public abstract AbstractC2402ns A0A(boolean left, boolean right);

    public AbstractC2402ns() {
    }

    public /* synthetic */ AbstractC2402ns(C0946Be c0946Be) {
        this();
    }

    public static AbstractC2402ns A01() {
        return A00;
    }
}
