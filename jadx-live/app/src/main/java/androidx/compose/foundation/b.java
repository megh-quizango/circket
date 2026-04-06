package androidx.compose.foundation;

import androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection;
import androidx.compose.foundation.text.selection.BaseTextPreparedSelection;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.snapshots.SnapshotStateMapKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.platform.ValueElementSequence;
import androidx.compose.ui.unit.Dp;
import d9.i;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class b {
    public static void A(Composer composer, int i10, e eVar) {
        eVar.invoke(composer, Integer.valueOf(i10));
        composer.endNode();
    }

    public static void B(StringBuilder sb, String str, int i10, String str2, int i11) {
        sb.append(str);
        sb.append(i10);
        sb.append(str2);
        sb.append(i11);
    }

    public static void C(StringBuilder sb, String str, long j10, String str2) {
        sb.append(str);
        sb.append(j10);
        sb.append(str2);
    }

    public static int D(Placeable placeable, int i10, int i11) {
        return (i10 - placeable.getWidth()) / i11;
    }

    public static float a(float f, float f8, float f10, float f11) {
        return (f10 - (f * f8)) * f11;
    }

    public static int b(float f, int i10, int i11) {
        return (Dp.m6845hashCodeimpl(f) + i10) * i11;
    }

    public static int c(int i10, int i11, int i12) {
        return (Integer.hashCode(i10) + i11) * i12;
    }

    public static int d(int i10, int i11, String str) {
        return (str.hashCode() + i10) * i11;
    }

    public static int e(long j10, int i10, int i11) {
        return (Color.m4139hashCodeimpl(j10) + i10) * i11;
    }

    public static int f(TextFieldPreparedSelection textFieldPreparedSelection, TextFieldPreparedSelection textFieldPreparedSelection2) {
        textFieldPreparedSelection.textPreparedSelectionState.resetCachedX();
        return textFieldPreparedSelection2.text.length();
    }

    public static int g(BaseTextPreparedSelection baseTextPreparedSelection) {
        baseTextPreparedSelection.getState().resetCachedX();
        return baseTextPreparedSelection.getText$foundation_release().length();
    }

    public static int h(Placeable placeable, int i10, int i11) {
        return (i10 - placeable.getHeight()) / i11;
    }

    public static int i(LayoutNode layoutNode) {
        return layoutNode.getNodes$ui_release().getHead$ui_release().getAggregateChildKindSet$ui_release();
    }

    public static ValueElementSequence j(float f, ValueElementSequence valueElementSequence, String str, InspectorInfo inspectorInfo) {
        valueElementSequence.set(str, Dp.m6837boximpl(f));
        return inspectorInfo.getProperties();
    }

    public static i k() {
        SnapshotStateMapKt.unsupported();
        return new i();
    }

    public static i l(String str) {
        InlineClassHelperKt.throwIllegalStateExceptionForNullCheck(str);
        return new i();
    }

    public static Object m(MutableVector mutableVector, int i10) {
        return mutableVector.removeAt(mutableVector.getSize() - i10);
    }

    public static String n(char c, String str, StringBuilder sb) {
        sb.append(str);
        sb.append(c);
        return sb.toString();
    }

    public static String o(int i10, int i11, String str, String str2, String str3) {
        return str + i10 + str2 + i11 + str3;
    }

    public static String p(int i10, String str, String str2) {
        return str + i10 + str2;
    }

    public static String q(long j10, String str) {
        return str + j10;
    }

    public static String r(String str, int i10, String str2, int i11) {
        return str + i10 + str2 + i11;
    }

    public static String s(String str, String str2) {
        return str + str2;
    }

    public static String t(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String u(StringBuilder sb, String str, int i10) {
        sb.append(i10);
        sb.append(str);
        return sb.toString();
    }

    public static String v(StringBuilder sb, String str, int i10, String str2, int i11) {
        sb.append(str);
        sb.append(i10);
        sb.append(str2);
        sb.append(i11);
        return sb.toString();
    }

    public static String w(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static StringBuilder x(long j10, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(j10);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder y(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        return sb;
    }

    public static void z(long j10, String str, StringBuilder sb) {
        sb.append((Object) Color.m4140toStringimpl(j10));
        sb.append(str);
    }
}
