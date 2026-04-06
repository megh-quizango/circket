package androidx.compose.runtime;

import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class CompositeKeyHashCode_jvmKt {
    public static final int CompositeKeyHashSizeBits = 64;
    public static final long EmptyCompositeKeyHashCode = 0;

    public static final long CompositeKeyHashCode(int i10) {
        return i10;
    }

    public static final long bottomUpCompoundWith(long j10, int i10, int i11) {
        return j10 ^ Long.rotateLeft(i10, i11);
    }

    public static final long compoundWith(long j10, int i10, int i11) {
        return Long.rotateLeft(j10, i11) ^ ((long) i10);
    }

    public static final long toLong(long j10) {
        return j10;
    }

    public static final String toString(long j10, int i10) {
        ba.a.a(i10);
        String string = Long.toString(j10, i10);
        s.f(string, "toString(...)");
        return string;
    }

    public static final long unCompoundWith(long j10, int i10, int i11) {
        return Long.rotateRight(j10 ^ ((long) i10), i11);
    }

    public static final long bottomUpCompoundWith(long j10, long j11, int i10) {
        return j10 ^ Long.rotateLeft(j11, i10);
    }
}
