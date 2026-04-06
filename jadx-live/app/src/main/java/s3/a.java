package s3;

import a4.g;
import androidx.media3.common.MimeTypes;
import androidx.webkit.ProxyConfig;
import com.onesignal.inAppMessages.internal.d;
import ea.f0;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import o3.b;
import o3.c;
import o3.f;
import o3.j;
import o3.k;
import o3.m;
import o3.x;
import p3.a0;
import p3.c2;
import p3.i0;
import p3.k2;
import p3.m0;
import p3.p0;
import p3.s0;
import p3.t0;
import p3.u0;
import p3.v;
import p3.w0;
import p3.y;
import p3.y1;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a {
    public static final u0 f;
    public static final b g;
    public static final HashMap h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f3243i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final g f3244j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3245a;
    public final String b;
    public final u0 c;
    public String d;
    public int e;

    static {
        u0 u0Var;
        String strF0 = f0.f0(StandardCharsets.UTF_8.name());
        t0 t0Var = new t0();
        v.b("charset", strF0);
        a0 a0VarA = t0Var.f2826a;
        if (a0VarA == null) {
            a0VarA = a0.a();
            t0Var.f2826a = a0VarA;
        }
        m0 m0VarI = (m0) a0VarA.get("charset");
        if (m0VarI == null) {
            m0VarI = s0.i(4);
            a0 a0VarA2 = t0Var.f2826a;
            if (a0VarA2 == null) {
                a0VarA2 = a0.a();
                t0Var.f2826a = a0VarA2;
            }
            a0VarA2.put("charset", m0VarI);
        }
        m0VarI.a(strF0);
        a0 a0Var = t0Var.f2826a;
        if (a0Var == null) {
            u0Var = i0.p;
        } else {
            Collection collectionEntrySet = a0Var.entrySet();
            if (((AbstractCollection) collectionEntrySet).isEmpty()) {
                u0Var = i0.p;
            } else {
                y<Map.Entry> yVar = (y) collectionEntrySet;
                w0 w0Var = new w0(yVar.k.size());
                int i10 = 0;
                for (Map.Entry entry : yVar) {
                    Object key = entry.getKey();
                    k2 k2VarG = ((p0) entry.getValue()).g();
                    w0Var.b(key, k2VarG);
                    i10 += k2VarG.m;
                }
                u0Var = new u0(w0Var.a(true), i10);
            }
        }
        f = u0Var;
        c cVar = c.m;
        c cVar2 = c.n;
        cVar2.getClass();
        j jVar = new j(cVar2);
        cVar.getClass();
        g = new b(new b(new b(cVar, jVar), new f(' ', 1)), k.b("()<>@,;:\\\"/[]?=").d());
        k.b("\"\\\r").d().getClass();
        k.b(" \t\r\n");
        h = new HashMap();
        a(ProxyConfig.MATCH_ALL_SCHEMES, ProxyConfig.MATCH_ALL_SCHEMES);
        a("text", ProxyConfig.MATCH_ALL_SCHEMES);
        a("image", ProxyConfig.MATCH_ALL_SCHEMES);
        a(MimeTypes.BASE_TYPE_AUDIO, ProxyConfig.MATCH_ALL_SCHEMES);
        a(MimeTypes.BASE_TYPE_VIDEO, ProxyConfig.MATCH_ALL_SCHEMES);
        a(MimeTypes.BASE_TYPE_APPLICATION, ProxyConfig.MATCH_ALL_SCHEMES);
        a("font", ProxyConfig.MATCH_ALL_SCHEMES);
        b("text", "cache-manifest");
        b("text", "css");
        b("text", "csv");
        b("text", d.HTML);
        b("text", "calendar");
        b("text", "markdown");
        b("text", "plain");
        b("text", "javascript");
        b("text", "tab-separated-values");
        b("text", "vcard");
        b("text", "vnd.wap.wml");
        b("text", "xml");
        b("text", "vtt");
        a("image", "bmp");
        a("image", "x-canon-crw");
        a("image", "gif");
        a("image", "vnd.microsoft.icon");
        a("image", "jpeg");
        a("image", "png");
        a("image", "vnd.adobe.photoshop");
        b("image", "svg+xml");
        a("image", "tiff");
        a("image", "webp");
        a("image", "heif");
        a("image", "jp2");
        a(MimeTypes.BASE_TYPE_AUDIO, "mp4");
        a(MimeTypes.BASE_TYPE_AUDIO, "mpeg");
        a(MimeTypes.BASE_TYPE_AUDIO, "ogg");
        a(MimeTypes.BASE_TYPE_AUDIO, "webm");
        a(MimeTypes.BASE_TYPE_AUDIO, "l16");
        a(MimeTypes.BASE_TYPE_AUDIO, "l24");
        a(MimeTypes.BASE_TYPE_AUDIO, "basic");
        a(MimeTypes.BASE_TYPE_AUDIO, "aac");
        a(MimeTypes.BASE_TYPE_AUDIO, "vorbis");
        a(MimeTypes.BASE_TYPE_AUDIO, "x-ms-wma");
        a(MimeTypes.BASE_TYPE_AUDIO, "x-ms-wax");
        a(MimeTypes.BASE_TYPE_AUDIO, "vnd.rn-realaudio");
        a(MimeTypes.BASE_TYPE_AUDIO, "vnd.wave");
        a(MimeTypes.BASE_TYPE_VIDEO, "mp4");
        a(MimeTypes.BASE_TYPE_VIDEO, "mpeg");
        a(MimeTypes.BASE_TYPE_VIDEO, "ogg");
        a(MimeTypes.BASE_TYPE_VIDEO, "quicktime");
        a(MimeTypes.BASE_TYPE_VIDEO, "webm");
        a(MimeTypes.BASE_TYPE_VIDEO, "x-ms-wmv");
        a(MimeTypes.BASE_TYPE_VIDEO, "x-flv");
        a(MimeTypes.BASE_TYPE_VIDEO, "3gpp");
        a(MimeTypes.BASE_TYPE_VIDEO, "3gpp2");
        b(MimeTypes.BASE_TYPE_APPLICATION, "xml");
        b(MimeTypes.BASE_TYPE_APPLICATION, "atom+xml");
        a(MimeTypes.BASE_TYPE_APPLICATION, "x-bzip2");
        b(MimeTypes.BASE_TYPE_APPLICATION, "dart");
        a(MimeTypes.BASE_TYPE_APPLICATION, "vnd.apple.pkpass");
        a(MimeTypes.BASE_TYPE_APPLICATION, "vnd.ms-fontobject");
        a(MimeTypes.BASE_TYPE_APPLICATION, "epub+zip");
        a(MimeTypes.BASE_TYPE_APPLICATION, "x-www-form-urlencoded");
        a(MimeTypes.BASE_TYPE_APPLICATION, "pkcs12");
        a(MimeTypes.BASE_TYPE_APPLICATION, "binary");
        a(MimeTypes.BASE_TYPE_APPLICATION, "geo+json");
        a(MimeTypes.BASE_TYPE_APPLICATION, "x-gzip");
        a(MimeTypes.BASE_TYPE_APPLICATION, "hal+json");
        b(MimeTypes.BASE_TYPE_APPLICATION, "javascript");
        a(MimeTypes.BASE_TYPE_APPLICATION, "jose");
        a(MimeTypes.BASE_TYPE_APPLICATION, "jose+json");
        f3243i = b(MimeTypes.BASE_TYPE_APPLICATION, "json");
        a(MimeTypes.BASE_TYPE_APPLICATION, "jwt");
        b(MimeTypes.BASE_TYPE_APPLICATION, "manifest+json");
        a(MimeTypes.BASE_TYPE_APPLICATION, "vnd.google-earth.kml+xml");
        a(MimeTypes.BASE_TYPE_APPLICATION, "vnd.google-earth.kmz");
        a(MimeTypes.BASE_TYPE_APPLICATION, "mbox");
        a(MimeTypes.BASE_TYPE_APPLICATION, "x-apple-aspen-config");
        a(MimeTypes.BASE_TYPE_APPLICATION, "vnd.ms-excel");
        a(MimeTypes.BASE_TYPE_APPLICATION, "vnd.ms-outlook");
        a(MimeTypes.BASE_TYPE_APPLICATION, "vnd.ms-powerpoint");
        a(MimeTypes.BASE_TYPE_APPLICATION, "msword");
        a(MimeTypes.BASE_TYPE_APPLICATION, "dash+xml");
        a(MimeTypes.BASE_TYPE_APPLICATION, "wasm");
        a(MimeTypes.BASE_TYPE_APPLICATION, "x-nacl");
        a(MimeTypes.BASE_TYPE_APPLICATION, "x-pnacl");
        a(MimeTypes.BASE_TYPE_APPLICATION, "octet-stream");
        a(MimeTypes.BASE_TYPE_APPLICATION, "ogg");
        a(MimeTypes.BASE_TYPE_APPLICATION, "vnd.openxmlformats-officedocument.wordprocessingml.document");
        a(MimeTypes.BASE_TYPE_APPLICATION, "vnd.openxmlformats-officedocument.presentationml.presentation");
        a(MimeTypes.BASE_TYPE_APPLICATION, "vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        a(MimeTypes.BASE_TYPE_APPLICATION, "vnd.oasis.opendocument.graphics");
        a(MimeTypes.BASE_TYPE_APPLICATION, "vnd.oasis.opendocument.presentation");
        a(MimeTypes.BASE_TYPE_APPLICATION, "vnd.oasis.opendocument.spreadsheet");
        a(MimeTypes.BASE_TYPE_APPLICATION, "vnd.oasis.opendocument.text");
        b(MimeTypes.BASE_TYPE_APPLICATION, "opensearchdescription+xml");
        a(MimeTypes.BASE_TYPE_APPLICATION, "pdf");
        a(MimeTypes.BASE_TYPE_APPLICATION, "postscript");
        a(MimeTypes.BASE_TYPE_APPLICATION, "protobuf");
        b(MimeTypes.BASE_TYPE_APPLICATION, "rdf+xml");
        b(MimeTypes.BASE_TYPE_APPLICATION, "rtf");
        a(MimeTypes.BASE_TYPE_APPLICATION, "font-sfnt");
        a(MimeTypes.BASE_TYPE_APPLICATION, "x-shockwave-flash");
        a(MimeTypes.BASE_TYPE_APPLICATION, "vnd.sketchup.skp");
        b(MimeTypes.BASE_TYPE_APPLICATION, "soap+xml");
        a(MimeTypes.BASE_TYPE_APPLICATION, "x-tar");
        a(MimeTypes.BASE_TYPE_APPLICATION, "font-woff");
        a(MimeTypes.BASE_TYPE_APPLICATION, "font-woff2");
        b(MimeTypes.BASE_TYPE_APPLICATION, "xhtml+xml");
        b(MimeTypes.BASE_TYPE_APPLICATION, "xrd+xml");
        a(MimeTypes.BASE_TYPE_APPLICATION, "zip");
        a("font", "collection");
        a("font", "otf");
        a("font", "sfnt");
        a("font", "ttf");
        a("font", "woff");
        a("font", "woff2");
        f3244j = new g(new m("; "), 29);
    }

    public a(String str, String str2, u0 u0Var) {
        this.f3245a = str;
        this.b = str2;
        this.c = u0Var;
    }

    public static void a(String str, String str2) {
        a aVar = new a(str, str2, i0.p);
        h.put(aVar, aVar);
    }

    public static a b(String str, String str2) {
        a aVar = new a(str, str2, f);
        h.put(aVar, aVar);
        StandardCharsets.UTF_8.getClass();
        return aVar;
    }

    public final y1 c() {
        return new y1(this.c.b(), new x(new androidx.media3.common.b(20), 2));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f3245a.equals(aVar.f3245a) && this.b.equals(aVar.b) && c().equals(aVar.c());
    }

    public final int hashCode() {
        int i10 = this.e;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = Arrays.hashCode(new Object[]{this.f3245a, this.b, c()});
        this.e = iHashCode;
        return iHashCode;
    }

    public final String toString() {
        String str = this.d;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.f3245a);
        sb.append('/');
        sb.append(this.b);
        u0 u0Var = this.c;
        if (!u0Var.isEmpty()) {
            sb.append("; ");
            Collection collectionA = new c2(u0Var, new x(new androidx.media3.common.b(19), 2)).a();
            g gVar = f3244j;
            gVar.getClass();
            try {
                gVar.a(sb, collectionA.iterator());
            } catch (IOException e) {
                throw new AssertionError(e);
            }
        }
        String string = sb.toString();
        this.d = string;
        return string;
    }
}
