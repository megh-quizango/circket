package okhttp3;

import ba.c;
import d9.e;
import e9.a1;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class Challenge {
    private final Map<String, String> authParams;
    private final String scheme;

    public Challenge(String scheme, Map<String, String> authParams) {
        String lowerCase;
        s.g(scheme, "scheme");
        s.g(authParams, "authParams");
        this.scheme = scheme;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : authParams.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (key != null) {
                Locale US = Locale.US;
                s.f(US, "US");
                lowerCase = key.toLowerCase(US);
                s.f(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            linkedHashMap.put(lowerCase, value);
        }
        Map<String, String> mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        s.f(mapUnmodifiableMap, "unmodifiableMap(...)");
        this.authParams = mapUnmodifiableMap;
    }

    @e
    /* JADX INFO: renamed from: -deprecated_authParams, reason: not valid java name */
    public final Map<String, String> m7363deprecated_authParams() {
        return this.authParams;
    }

    @e
    /* JADX INFO: renamed from: -deprecated_charset, reason: not valid java name */
    public final Charset m7364deprecated_charset() {
        return charset();
    }

    @e
    /* JADX INFO: renamed from: -deprecated_realm, reason: not valid java name */
    public final String m7365deprecated_realm() {
        return realm();
    }

    @e
    /* JADX INFO: renamed from: -deprecated_scheme, reason: not valid java name */
    public final String m7366deprecated_scheme() {
        return this.scheme;
    }

    public final Map<String, String> authParams() {
        return this.authParams;
    }

    public final Charset charset() {
        String str = this.authParams.get("charset");
        if (str != null) {
            try {
                Charset charsetForName = Charset.forName(str);
                s.f(charsetForName, "forName(...)");
                return charsetForName;
            } catch (Exception unused) {
            }
        }
        return c.d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Challenge)) {
            return false;
        }
        Challenge challenge = (Challenge) obj;
        return s.b(challenge.scheme, this.scheme) && s.b(challenge.authParams, this.authParams);
    }

    public int hashCode() {
        return this.authParams.hashCode() + androidx.compose.foundation.b.d(899, 31, this.scheme);
    }

    public final String realm() {
        return this.authParams.get("realm");
    }

    public final String scheme() {
        return this.scheme;
    }

    public String toString() {
        return this.scheme + " authParams=" + this.authParams;
    }

    public final Challenge withCharset(Charset charset) {
        s.g(charset, "charset");
        LinkedHashMap linkedHashMapL = a1.l(this.authParams);
        linkedHashMapL.put("charset", charset.name());
        return new Challenge(this.scheme, linkedHashMapL);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Challenge(String scheme, String realm) {
        s.g(scheme, "scheme");
        s.g(realm, "realm");
        Map mapSingletonMap = Collections.singletonMap("realm", realm);
        s.f(mapSingletonMap, "singletonMap(...)");
        this(scheme, (Map<String, String>) mapSingletonMap);
    }
}
