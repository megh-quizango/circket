package androidx.compose.ui.node;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class NodeKind<T> {
    private final int mask;

    private /* synthetic */ NodeKind(int i10) {
        this.mask = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ NodeKind m5855boximpl(int i10) {
        return new NodeKind(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static <T> int m5856constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m5857equalsimpl(int i10, Object obj) {
        return (obj instanceof NodeKind) && i10 == ((NodeKind) obj).m5863unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m5858equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m5859hashCodeimpl(int i10) {
        return Integer.hashCode(i10);
    }

    /* JADX INFO: renamed from: or-H91voCI, reason: not valid java name */
    public static final int m5860orH91voCI(int i10, int i11) {
        return i10 | i11;
    }

    /* JADX INFO: renamed from: or-impl, reason: not valid java name */
    public static final int m5861orimpl(int i10, int i11) {
        return i10 | i11;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m5862toStringimpl(int i10) {
        return a5.a.i("NodeKind(mask=", i10, ')');
    }

    public boolean equals(Object obj) {
        return m5857equalsimpl(this.mask, obj);
    }

    public final int getMask() {
        return this.mask;
    }

    public int hashCode() {
        return m5859hashCodeimpl(this.mask);
    }

    public String toString() {
        return m5862toStringimpl(this.mask);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m5863unboximpl() {
        return this.mask;
    }
}
