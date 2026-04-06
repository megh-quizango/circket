package a5;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.platform.ValueElementSequence;
import androidx.compose.ui.unit.Dp;
import ea.c0;
import kotlin.jvm.internal.s;
import s9.e;
import z4.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class a {
    public static void A(c cVar, Class cls, Class cls2, Class cls3, Class cls4) {
        cVar.register(cls).provides(cls2);
        cVar.register(cls3).provides(cls4);
    }

    public static boolean B(Composer composer) {
        composer.endReplaceGroup();
        composer.endNode();
        return ComposerKt.isTraceInProgress();
    }

    public static boolean C(Composer composer, int i10, e eVar) {
        eVar.invoke(composer, Integer.valueOf(i10));
        composer.endNode();
        return ComposerKt.isTraceInProgress();
    }

    public static float D(float f, float f8, float f10, float f11) {
        return ((f * f8) + f10) * f11;
    }

    public static float a(float f, float f8, float f10, float f11) {
        return ((f - f8) * f10) + f11;
    }

    public static int b(float f, int i10, int i11) {
        return (Float.hashCode(f) + i10) * i11;
    }

    public static int c(int i10, int i11, int i12, int i13) {
        return i10 + i11 + i12 + i13;
    }

    public static int d(int i10, int i11, boolean z10) {
        return (Boolean.hashCode(z10) + i10) * i11;
    }

    public static CompositionScopedCoroutineScopeCanceller e(c0 c0Var, Composer composer) {
        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(c0Var);
        composer.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
        return compositionScopedCoroutineScopeCanceller;
    }

    public static ValueElementSequence f(boolean z10, ValueElementSequence valueElementSequence, String str, InspectorInfo inspectorInfo) {
        valueElementSequence.set(str, Boolean.valueOf(z10));
        return inspectorInfo.getProperties();
    }

    public static String g(char c, String str, StringBuilder sb) {
        sb.append(c);
        String string = sb.toString();
        s.f(string, str);
        return string;
    }

    public static String h(int i10, String str) {
        return str + i10;
    }

    public static String i(String str, int i10, char c) {
        return str + i10 + c;
    }

    public static String j(String str, String str2) {
        return str + str2;
    }

    public static String k(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String l(StringBuilder sb, float f, char c) {
        sb.append(f);
        sb.append(c);
        return sb.toString();
    }

    public static String m(StringBuilder sb, int i10, char c) {
        sb.append(i10);
        sb.append(c);
        return sb.toString();
    }

    public static String n(StringBuilder sb, boolean z10, char c) {
        sb.append(z10);
        sb.append(c);
        return sb.toString();
    }

    public static StringBuilder o(int i10, int i11, String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i10);
        sb.append(str2);
        sb.append(i11);
        sb.append(str3);
        return sb;
    }

    public static StringBuilder p(int i10, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i10);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder q(CharSequence charSequence, String str, CharSequence charSequence2, String str2, CharSequence charSequence3) {
        s.g(charSequence, str);
        s.g(charSequence2, str2);
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence3);
        return sb;
    }

    public static StringBuilder r(CharSequence charSequence, String str, s9.c cVar, String str2, CharSequence charSequence2) {
        s.g(charSequence, str);
        s.g(cVar, str2);
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence2);
        return sb;
    }

    public static StringBuilder s(CharSequence charSequence, String str, e eVar, String str2, CharSequence charSequence2) {
        s.g(charSequence, str);
        s.g(eVar, str2);
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence2);
        return sb;
    }

    public static StringBuilder t(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder u(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        return sb;
    }

    public static e v(ComposeUiNode.Companion companion, Composer composer, MeasurePolicy measurePolicy, Composer composer2, CompositionLocalMap compositionLocalMap) {
        Updater.m3474setimpl(composer, measurePolicy, companion.getSetMeasurePolicy());
        Updater.m3474setimpl(composer2, compositionLocalMap, companion.getSetResolvedCompositionLocals());
        return companion.getSetCompositeKeyHash();
    }

    public static void w(int i10, int i11, s9.c cVar) {
        cVar.invoke(Integer.valueOf(i10 + i11));
    }

    public static void x(DrawContext drawContext, long j10) {
        drawContext.getCanvas().restore();
        drawContext.mo4622setSizeuvyYCjk(j10);
    }

    public static void y(StringBuilder sb, String str, float f) {
        sb.append((Object) Dp.m6850toStringimpl(f));
        sb.append(str);
    }

    public static void z(e eVar, int i10, Composer composer, int i11) {
        composer.updateRememberedValue(Integer.valueOf(i10));
        composer.apply(Integer.valueOf(i11), eVar);
    }
}
