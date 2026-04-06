package ba;

import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class n implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matcher f915a;
    public final CharSequence b;
    public final m c;
    public l d;

    public n(Matcher matcher, CharSequence input) {
        kotlin.jvm.internal.s.g(matcher, "matcher");
        kotlin.jvm.internal.s.g(input, "input");
        this.f915a = matcher;
        this.b = input;
        this.c = new m(this);
    }

    public final y9.f a() {
        Matcher matcher = this.f915a;
        return y9.h.h(matcher.start(), matcher.end());
    }
}
