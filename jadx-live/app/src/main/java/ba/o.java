package ba;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class o implements Serializable {
    public static final a k = new a(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Pattern f916j;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a {
        public a(kotlin.jvm.internal.k kVar) {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public o(String pattern, p option) {
        kotlin.jvm.internal.s.g(pattern, "pattern");
        kotlin.jvm.internal.s.g(option, "option");
        int i10 = option.f917j;
        k.getClass();
        Pattern patternCompile = Pattern.compile(pattern, (i10 & 2) != 0 ? i10 | 64 : i10);
        kotlin.jvm.internal.s.f(patternCompile, "compile(...)");
        this(patternCompile);
    }

    public static n a(o oVar, CharSequence input) {
        kotlin.jvm.internal.s.g(input, "input");
        Matcher matcher = oVar.f916j.matcher(input);
        kotlin.jvm.internal.s.f(matcher, "matcher(...)");
        if (matcher.find(0)) {
            return new n(matcher, input);
        }
        return null;
    }

    public final n b(int i10, String input) {
        kotlin.jvm.internal.s.g(input, "input");
        Matcher matcherRegion = this.f916j.matcher(input).useAnchoringBounds(false).useTransparentBounds(true).region(i10, input.length());
        if (matcherRegion.lookingAt()) {
            return new n(matcherRegion, input);
        }
        return null;
    }

    public final boolean c(String input) {
        kotlin.jvm.internal.s.g(input, "input");
        return this.f916j.matcher(input).matches();
    }

    public final String d(String str, CharSequence input) {
        kotlin.jvm.internal.s.g(input, "input");
        String strReplaceAll = this.f916j.matcher(input).replaceAll(str);
        kotlin.jvm.internal.s.f(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }

    public final String e(String input, s9.c cVar) {
        kotlin.jvm.internal.s.g(input, "input");
        n nVarA = a(this, input);
        if (nVarA == null) {
            return input.toString();
        }
        int length = input.length();
        StringBuilder sb = new StringBuilder(length);
        int i10 = 0;
        do {
            sb.append((CharSequence) input, i10, nVarA.a().f4030j);
            sb.append((CharSequence) cVar.invoke(nVarA));
            i10 = nVarA.a().k + 1;
            CharSequence charSequence = nVarA.b;
            Matcher matcher = nVarA.f915a;
            int iEnd = matcher.end() + (matcher.end() != matcher.start() ? 0 : 1);
            n nVar = null;
            if (iEnd <= charSequence.length()) {
                Matcher matcher2 = matcher.pattern().matcher(charSequence);
                kotlin.jvm.internal.s.f(matcher2, "matcher(...)");
                if (matcher2.find(iEnd)) {
                    nVar = new n(matcher2, charSequence);
                }
            }
            nVarA = nVar;
            if (i10 >= length) {
                break;
            }
        } while (nVarA != null);
        if (i10 < length) {
            sb.append((CharSequence) input, i10, length);
        }
        String string = sb.toString();
        kotlin.jvm.internal.s.f(string, "toString(...)");
        return string;
    }

    public final String toString() {
        String string = this.f916j.toString();
        kotlin.jvm.internal.s.f(string, "toString(...)");
        return string;
    }

    public o(Pattern nativePattern) {
        kotlin.jvm.internal.s.g(nativePattern, "nativePattern");
        this.f916j = nativePattern;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public o(String pattern) {
        kotlin.jvm.internal.s.g(pattern, "pattern");
        Pattern patternCompile = Pattern.compile(pattern);
        kotlin.jvm.internal.s.f(patternCompile, "compile(...)");
        this(patternCompile);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public o(String pattern, Set<? extends p> options) {
        kotlin.jvm.internal.s.g(pattern, "pattern");
        kotlin.jvm.internal.s.g(options, "options");
        Iterator<T> it = options.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            i10 |= ((p) ((f) it.next())).f917j;
        }
        k.getClass();
        Pattern patternCompile = Pattern.compile(pattern, (i10 & 2) != 0 ? i10 | 64 : i10);
        kotlin.jvm.internal.s.f(patternCompile, "compile(...)");
        this(patternCompile);
    }
}
