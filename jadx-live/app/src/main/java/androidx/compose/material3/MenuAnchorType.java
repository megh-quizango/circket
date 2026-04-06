package androidx.compose.material3;

import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class MenuAnchorType {
    private final String name;
    public static final Companion Companion = new Companion(null);
    private static final String PrimaryNotEditable = m1970constructorimpl("PrimaryNotEditable");
    private static final String PrimaryEditable = m1970constructorimpl("PrimaryEditable");
    private static final String SecondaryEditable = m1970constructorimpl("SecondaryEditable");

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        /* JADX INFO: renamed from: getPrimaryEditable-Mg6Rgbw, reason: not valid java name */
        public final String m1976getPrimaryEditableMg6Rgbw() {
            return MenuAnchorType.PrimaryEditable;
        }

        /* JADX INFO: renamed from: getPrimaryNotEditable-Mg6Rgbw, reason: not valid java name */
        public final String m1977getPrimaryNotEditableMg6Rgbw() {
            return MenuAnchorType.PrimaryNotEditable;
        }

        /* JADX INFO: renamed from: getSecondaryEditable-Mg6Rgbw, reason: not valid java name */
        public final String m1978getSecondaryEditableMg6Rgbw() {
            return MenuAnchorType.SecondaryEditable;
        }

        private Companion() {
        }
    }

    private /* synthetic */ MenuAnchorType(String str) {
        this.name = str;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ MenuAnchorType m1969boximpl(String str) {
        return new MenuAnchorType(str);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    private static String m1970constructorimpl(String str) {
        return str;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m1971equalsimpl(String str, Object obj) {
        return (obj instanceof MenuAnchorType) && s.b(str, ((MenuAnchorType) obj).m1975unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m1972equalsimpl0(String str, String str2) {
        return s.b(str, str2);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m1973hashCodeimpl(String str) {
        return str.hashCode();
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m1974toStringimpl(String str) {
        return str;
    }

    public boolean equals(Object obj) {
        return m1971equalsimpl(this.name, obj);
    }

    public int hashCode() {
        return m1973hashCodeimpl(this.name);
    }

    public String toString() {
        return m1974toStringimpl(this.name);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ String m1975unboximpl() {
        return this.name;
    }
}
