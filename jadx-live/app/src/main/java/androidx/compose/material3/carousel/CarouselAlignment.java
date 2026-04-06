package androidx.compose.material3.carousel;

import a5.a;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class CarouselAlignment {
    private final int value;
    public static final Companion Companion = new Companion(null);
    private static final int Start = m2637constructorimpl(-1);
    private static final int Center = m2637constructorimpl(0);
    private static final int End = m2637constructorimpl(1);

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        /* JADX INFO: renamed from: getCenter-NUL3oTo, reason: not valid java name */
        public final int m2643getCenterNUL3oTo() {
            return CarouselAlignment.Center;
        }

        /* JADX INFO: renamed from: getEnd-NUL3oTo, reason: not valid java name */
        public final int m2644getEndNUL3oTo() {
            return CarouselAlignment.End;
        }

        /* JADX INFO: renamed from: getStart-NUL3oTo, reason: not valid java name */
        public final int m2645getStartNUL3oTo() {
            return CarouselAlignment.Start;
        }

        private Companion() {
        }
    }

    private /* synthetic */ CarouselAlignment(int i10) {
        this.value = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ CarouselAlignment m2636boximpl(int i10) {
        return new CarouselAlignment(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    private static int m2637constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2638equalsimpl(int i10, Object obj) {
        return (obj instanceof CarouselAlignment) && i10 == ((CarouselAlignment) obj).m2642unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2639equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2640hashCodeimpl(int i10) {
        return Integer.hashCode(i10);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2641toStringimpl(int i10) {
        return a.i("CarouselAlignment(value=", i10, ')');
    }

    public boolean equals(Object obj) {
        return m2638equalsimpl(this.value, obj);
    }

    public int hashCode() {
        return m2640hashCodeimpl(this.value);
    }

    public String toString() {
        return m2641toStringimpl(this.value);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m2642unboximpl() {
        return this.value;
    }
}
