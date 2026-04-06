package okhttp3;

import ba.a0;
import ba.j;
import ba.l;
import ba.m;
import ba.n;
import ba.o;
import ba.y;
import d9.e;
import ea.f0;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class MediaType {
    private static final String QUOTED = "\"([^\"]*)\"";
    private static final String TOKEN = "([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)";
    private final String mediaType;
    private final String[] parameterNamesAndValues;
    private final String subtype;
    private final String type;
    public static final Companion Companion = new Companion(null);
    private static final o TYPE_SUBTYPE = new o("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");
    private static final o PARAMETER = new o(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        @e
        /* JADX INFO: renamed from: -deprecated_get, reason: not valid java name */
        public final MediaType m7417deprecated_get(String mediaType) {
            s.g(mediaType, "mediaType");
            return get(mediaType);
        }

        @e
        /* JADX INFO: renamed from: -deprecated_parse, reason: not valid java name */
        public final MediaType m7418deprecated_parse(String mediaType) {
            s.g(mediaType, "mediaType");
            return parse(mediaType);
        }

        public final MediaType get(String str) {
            s.g(str, "<this>");
            n nVarB = MediaType.TYPE_SUBTYPE.b(0, str);
            if (nVarB == null) {
                throw new IllegalArgumentException(androidx.compose.ui.graphics.vector.a.h('\"', "No subtype found for: \"", str));
            }
            if (nVarB.d == null) {
                nVarB.d = new l(nVarB);
            }
            l lVar = nVarB.d;
            s.d(lVar);
            String str2 = (String) lVar.get(1);
            Locale locale = Locale.ROOT;
            String lowerCase = str2.toLowerCase(locale);
            s.f(lowerCase, "toLowerCase(...)");
            if (nVarB.d == null) {
                nVarB.d = new l(nVarB);
            }
            l lVar2 = nVarB.d;
            s.d(lVar2);
            String lowerCase2 = ((String) lVar2.get(2)).toLowerCase(locale);
            s.f(lowerCase2, "toLowerCase(...)");
            ArrayList arrayList = new ArrayList();
            int i10 = nVarB.a().k;
            while (true) {
                int i11 = i10 + 1;
                if (i11 >= str.length()) {
                    return new MediaType(str, lowerCase, lowerCase2, (String[]) arrayList.toArray(new String[0]));
                }
                n nVarB2 = MediaType.PARAMETER.b(i11, str);
                if (nVarB2 == null) {
                    StringBuilder sb = new StringBuilder("Parameter is not formatted correctly: \"");
                    String strSubstring = str.substring(i11);
                    s.f(strSubstring, "substring(...)");
                    sb.append(strSubstring);
                    sb.append("\" for: \"");
                    throw new IllegalArgumentException(androidx.compose.foundation.b.n('\"', str, sb).toString());
                }
                m mVar = nVarB2.c;
                j jVarA = mVar.a(1);
                String str3 = jVarA != null ? jVarA.f912a : null;
                if (str3 == null) {
                    i10 = nVarB2.a().k;
                } else {
                    j jVarA2 = mVar.a(2);
                    String strSubstring2 = jVarA2 != null ? jVarA2.f912a : null;
                    if (strSubstring2 == null) {
                        j jVarA3 = mVar.a(3);
                        s.d(jVarA3);
                        strSubstring2 = jVarA3.f912a;
                    } else if (a0.O(strSubstring2, '\'') && strSubstring2.length() > 0 && ba.b.d(strSubstring2.charAt(a0.w(strSubstring2)), '\'', false) && strSubstring2.length() > 2) {
                        strSubstring2 = strSubstring2.substring(1, strSubstring2.length() - 1);
                        s.f(strSubstring2, "substring(...)");
                    }
                    arrayList.add(str3);
                    arrayList.add(strSubstring2);
                    i10 = nVarB2.a().k;
                }
            }
        }

        public final MediaType parse(String str) {
            s.g(str, "<this>");
            try {
                return get(str);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        private Companion() {
        }
    }

    public MediaType(String mediaType, String type, String subtype, String[] parameterNamesAndValues) {
        s.g(mediaType, "mediaType");
        s.g(type, "type");
        s.g(subtype, "subtype");
        s.g(parameterNamesAndValues, "parameterNamesAndValues");
        this.mediaType = mediaType;
        this.type = type;
        this.subtype = subtype;
        this.parameterNamesAndValues = parameterNamesAndValues;
    }

    public static /* synthetic */ Charset charset$default(MediaType mediaType, Charset charset, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            charset = null;
        }
        return mediaType.charset(charset);
    }

    public static final MediaType get(String str) {
        return Companion.get(str);
    }

    public static final MediaType parse(String str) {
        return Companion.parse(str);
    }

    @e
    /* JADX INFO: renamed from: -deprecated_subtype, reason: not valid java name */
    public final String m7415deprecated_subtype() {
        return this.subtype;
    }

    @e
    /* JADX INFO: renamed from: -deprecated_type, reason: not valid java name */
    public final String m7416deprecated_type() {
        return this.type;
    }

    public final Charset charset() {
        return charset$default(this, null, 1, null);
    }

    public boolean equals(Object obj) {
        return (obj instanceof MediaType) && s.b(((MediaType) obj).mediaType, this.mediaType);
    }

    public final String getMediaType$okhttp() {
        return this.mediaType;
    }

    public int hashCode() {
        return this.mediaType.hashCode();
    }

    public final String parameter(String name) {
        s.g(name, "name");
        int i10 = 0;
        int iZ = f0.z(0, this.parameterNamesAndValues.length - 1, 2);
        if (iZ < 0) {
            return null;
        }
        while (!y.l(this.parameterNamesAndValues[i10], name)) {
            if (i10 == iZ) {
                return null;
            }
            i10 += 2;
        }
        return this.parameterNamesAndValues[i10 + 1];
    }

    public final String subtype() {
        return this.subtype;
    }

    public String toString() {
        return this.mediaType;
    }

    public final String type() {
        return this.type;
    }

    public final Charset charset(Charset charset) {
        String strParameter = parameter("charset");
        if (strParameter == null) {
            return charset;
        }
        try {
            return Charset.forName(strParameter);
        } catch (IllegalArgumentException unused) {
            return charset;
        }
    }
}
