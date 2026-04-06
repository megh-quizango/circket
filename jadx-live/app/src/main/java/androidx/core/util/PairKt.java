package androidx.core.util;

import android.annotation.SuppressLint;
import d9.q;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class PairKt {
    @SuppressLint({"UnknownNullness"})
    public static final <F, S> F component1(Pair<F, S> pair) {
        return pair.first;
    }

    @SuppressLint({"UnknownNullness"})
    public static final <F, S> S component2(Pair<F, S> pair) {
        return pair.second;
    }

    public static final <F, S> android.util.Pair<F, S> toAndroidPair(q qVar) {
        return new android.util.Pair<>(qVar.f1832j, qVar.k);
    }

    public static final <F, S> Pair<F, S> toAndroidXPair(q qVar) {
        return new Pair<>(qVar.f1832j, qVar.k);
    }

    public static final <F, S> q toKotlinPair(Pair<F, S> pair) {
        return new q(pair.first, pair.second);
    }

    @SuppressLint({"UnknownNullness"})
    public static final <F, S> F component1(android.util.Pair<F, S> pair) {
        return (F) pair.first;
    }

    @SuppressLint({"UnknownNullness"})
    public static final <F, S> S component2(android.util.Pair<F, S> pair) {
        return (S) pair.second;
    }

    public static final <F, S> q toKotlinPair(android.util.Pair<F, S> pair) {
        return new q(pair.first, pair.second);
    }
}
