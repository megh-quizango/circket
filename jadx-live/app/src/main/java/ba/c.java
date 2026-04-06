package ba;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f904a;
    public static final Charset b;
    public static final Charset c;
    public static final Charset d;
    public static volatile Charset e;
    public static volatile Charset f;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        kotlin.jvm.internal.s.f(charsetForName, "forName(...)");
        f904a = charsetForName;
        kotlin.jvm.internal.s.f(Charset.forName("UTF-16"), "forName(...)");
        Charset charsetForName2 = Charset.forName("UTF-16BE");
        kotlin.jvm.internal.s.f(charsetForName2, "forName(...)");
        b = charsetForName2;
        Charset charsetForName3 = Charset.forName("UTF-16LE");
        kotlin.jvm.internal.s.f(charsetForName3, "forName(...)");
        c = charsetForName3;
        kotlin.jvm.internal.s.f(Charset.forName("US-ASCII"), "forName(...)");
        Charset charsetForName4 = Charset.forName("ISO-8859-1");
        kotlin.jvm.internal.s.f(charsetForName4, "forName(...)");
        d = charsetForName4;
    }
}
