package androidx.compose.foundation.layout;

import androidx.compose.foundation.b;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class WindowInsetsSides {
    private static final int AllowLeftInLtr;
    private static final int AllowLeftInRtl;
    private static final int AllowRightInLtr;
    private static final int AllowRightInRtl;
    private static final int Bottom;
    public static final Companion Companion = new Companion(null);
    private static final int End;
    private static final int Horizontal;
    private static final int Left;
    private static final int Right;
    private static final int Start;
    private static final int Top;
    private static final int Vertical;
    private final int value;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        /* JADX INFO: renamed from: getAllowLeftInLtr-JoeWqyM$foundation_layout_release, reason: not valid java name */
        public final int m780getAllowLeftInLtrJoeWqyM$foundation_layout_release() {
            return WindowInsetsSides.AllowLeftInLtr;
        }

        /* JADX INFO: renamed from: getAllowLeftInRtl-JoeWqyM$foundation_layout_release, reason: not valid java name */
        public final int m781getAllowLeftInRtlJoeWqyM$foundation_layout_release() {
            return WindowInsetsSides.AllowLeftInRtl;
        }

        /* JADX INFO: renamed from: getAllowRightInLtr-JoeWqyM$foundation_layout_release, reason: not valid java name */
        public final int m782getAllowRightInLtrJoeWqyM$foundation_layout_release() {
            return WindowInsetsSides.AllowRightInLtr;
        }

        /* JADX INFO: renamed from: getAllowRightInRtl-JoeWqyM$foundation_layout_release, reason: not valid java name */
        public final int m783getAllowRightInRtlJoeWqyM$foundation_layout_release() {
            return WindowInsetsSides.AllowRightInRtl;
        }

        /* JADX INFO: renamed from: getBottom-JoeWqyM, reason: not valid java name */
        public final int m784getBottomJoeWqyM() {
            return WindowInsetsSides.Bottom;
        }

        /* JADX INFO: renamed from: getEnd-JoeWqyM, reason: not valid java name */
        public final int m785getEndJoeWqyM() {
            return WindowInsetsSides.End;
        }

        /* JADX INFO: renamed from: getHorizontal-JoeWqyM, reason: not valid java name */
        public final int m786getHorizontalJoeWqyM() {
            return WindowInsetsSides.Horizontal;
        }

        /* JADX INFO: renamed from: getLeft-JoeWqyM, reason: not valid java name */
        public final int m787getLeftJoeWqyM() {
            return WindowInsetsSides.Left;
        }

        /* JADX INFO: renamed from: getRight-JoeWqyM, reason: not valid java name */
        public final int m788getRightJoeWqyM() {
            return WindowInsetsSides.Right;
        }

        /* JADX INFO: renamed from: getStart-JoeWqyM, reason: not valid java name */
        public final int m789getStartJoeWqyM() {
            return WindowInsetsSides.Start;
        }

        /* JADX INFO: renamed from: getTop-JoeWqyM, reason: not valid java name */
        public final int m790getTopJoeWqyM() {
            return WindowInsetsSides.Top;
        }

        /* JADX INFO: renamed from: getVertical-JoeWqyM, reason: not valid java name */
        public final int m791getVerticalJoeWqyM() {
            return WindowInsetsSides.Vertical;
        }

        private Companion() {
        }
    }

    static {
        int iM771constructorimpl = m771constructorimpl(8);
        AllowLeftInLtr = iM771constructorimpl;
        int iM771constructorimpl2 = m771constructorimpl(4);
        AllowRightInLtr = iM771constructorimpl2;
        int iM771constructorimpl3 = m771constructorimpl(2);
        AllowLeftInRtl = iM771constructorimpl3;
        int iM771constructorimpl4 = m771constructorimpl(1);
        AllowRightInRtl = iM771constructorimpl4;
        Start = m776plusgK_yJZ4(iM771constructorimpl, iM771constructorimpl4);
        End = m776plusgK_yJZ4(iM771constructorimpl2, iM771constructorimpl3);
        int iM771constructorimpl5 = m771constructorimpl(16);
        Top = iM771constructorimpl5;
        int iM771constructorimpl6 = m771constructorimpl(32);
        Bottom = iM771constructorimpl6;
        int iM776plusgK_yJZ4 = m776plusgK_yJZ4(iM771constructorimpl, iM771constructorimpl3);
        Left = iM776plusgK_yJZ4;
        int iM776plusgK_yJZ42 = m776plusgK_yJZ4(iM771constructorimpl2, iM771constructorimpl4);
        Right = iM776plusgK_yJZ42;
        Horizontal = m776plusgK_yJZ4(iM776plusgK_yJZ4, iM776plusgK_yJZ42);
        Vertical = m776plusgK_yJZ4(iM771constructorimpl5, iM771constructorimpl6);
    }

    private /* synthetic */ WindowInsetsSides(int i10) {
        this.value = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ WindowInsetsSides m770boximpl(int i10) {
        return new WindowInsetsSides(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    private static int m771constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m772equalsimpl(int i10, Object obj) {
        return (obj instanceof WindowInsetsSides) && i10 == ((WindowInsetsSides) obj).m779unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m773equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hasAny-bkgdKaI$foundation_layout_release, reason: not valid java name */
    public static final boolean m774hasAnybkgdKaI$foundation_layout_release(int i10, int i11) {
        return (i10 & i11) != 0;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m775hashCodeimpl(int i10) {
        return Integer.hashCode(i10);
    }

    /* JADX INFO: renamed from: plus-gK_yJZ4, reason: not valid java name */
    public static final int m776plusgK_yJZ4(int i10, int i11) {
        return m771constructorimpl(i10 | i11);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m777toStringimpl(int i10) {
        return b.n(')', m778valueToStringimpl(i10), new StringBuilder("WindowInsetsSides("));
    }

    /* JADX INFO: renamed from: valueToString-impl, reason: not valid java name */
    private static final String m778valueToStringimpl(int i10) {
        StringBuilder sb = new StringBuilder();
        int i11 = Start;
        if ((i10 & i11) == i11) {
            valueToString_impl$lambda$0$appendPlus(sb, "Start");
        }
        int i12 = Left;
        if ((i10 & i12) == i12) {
            valueToString_impl$lambda$0$appendPlus(sb, "Left");
        }
        int i13 = Top;
        if ((i10 & i13) == i13) {
            valueToString_impl$lambda$0$appendPlus(sb, "Top");
        }
        int i14 = End;
        if ((i10 & i14) == i14) {
            valueToString_impl$lambda$0$appendPlus(sb, "End");
        }
        int i15 = Right;
        if ((i10 & i15) == i15) {
            valueToString_impl$lambda$0$appendPlus(sb, "Right");
        }
        int i16 = Bottom;
        if ((i10 & i16) == i16) {
            valueToString_impl$lambda$0$appendPlus(sb, "Bottom");
        }
        String string = sb.toString();
        s.f(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    private static final void valueToString_impl$lambda$0$appendPlus(StringBuilder sb, String str) {
        if (sb.length() > 0) {
            sb.append('+');
        }
        sb.append(str);
    }

    public boolean equals(Object obj) {
        return m772equalsimpl(this.value, obj);
    }

    public int hashCode() {
        return m775hashCodeimpl(this.value);
    }

    public String toString() {
        return m777toStringimpl(this.value);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m779unboximpl() {
        return this.value;
    }
}
