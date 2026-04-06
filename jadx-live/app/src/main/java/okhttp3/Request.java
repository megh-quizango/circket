package okhttp3;

import androidx.browser.trusted.sharing.ShareTarget;
import ba.y;
import d9.e;
import d9.q;
import e9.d0;
import java.io.IOException;
import java.net.URL;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.m0;
import kotlin.jvm.internal.s;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.internal.EmptyTags;
import okhttp3.internal.IsProbablyUtf8Kt;
import okhttp3.internal.Tags;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal.http.GzipRequestBody;
import okhttp3.internal.http.HttpMethod;
import okio.Buffer;
import z9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class Request {
    private final RequestBody body;
    private final HttpUrl cacheUrlOverride;
    private final Headers headers;
    private CacheControl lazyCacheControl;
    private final String method;
    private final Tags tags;
    private final HttpUrl url;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class Builder {
        private RequestBody body;
        private HttpUrl cacheUrlOverride;
        private Headers.Builder headers;
        private String method;
        private Tags tags;
        private HttpUrl url;

        public Builder() {
            this.tags = EmptyTags.INSTANCE;
            this.method = ShareTarget.METHOD_GET;
            this.headers = new Headers.Builder();
        }

        private final String canonicalUrl(String str) {
            if (y.s(str, "ws:", true)) {
                String strSubstring = str.substring(3);
                s.f(strSubstring, "substring(...)");
                return "http:".concat(strSubstring);
            }
            if (!y.s(str, "wss:", true)) {
                return str;
            }
            String strSubstring2 = str.substring(4);
            s.f(strSubstring2, "substring(...)");
            return "https:".concat(strSubstring2);
        }

        public static /* synthetic */ Builder delete$default(Builder builder, RequestBody requestBody, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: delete");
            }
            if ((i10 & 1) != 0) {
                requestBody = RequestBody.EMPTY;
            }
            return builder.delete(requestBody);
        }

        public Builder addHeader(String name, String value) {
            s.g(name, "name");
            s.g(value, "value");
            this.headers.add(name, value);
            return this;
        }

        public Request build() {
            return new Request(this);
        }

        public Builder cacheControl(CacheControl cacheControl) {
            s.g(cacheControl, "cacheControl");
            String string = cacheControl.toString();
            return string.length() == 0 ? removeHeader("Cache-Control") : header("Cache-Control", string);
        }

        public final Builder cacheUrlOverride(HttpUrl httpUrl) {
            this.cacheUrlOverride = httpUrl;
            return this;
        }

        public final Builder delete() {
            return delete$default(this, null, 1, null);
        }

        public Builder get() {
            return method(ShareTarget.METHOD_GET, null);
        }

        public final RequestBody getBody$okhttp() {
            return this.body;
        }

        public final HttpUrl getCacheUrlOverride$okhttp() {
            return this.cacheUrlOverride;
        }

        public final Headers.Builder getHeaders$okhttp() {
            return this.headers;
        }

        public final String getMethod$okhttp() {
            return this.method;
        }

        public final Tags getTags$okhttp() {
            return this.tags;
        }

        public final HttpUrl getUrl$okhttp() {
            return this.url;
        }

        public final Builder gzip() {
            RequestBody requestBody = this.body;
            if (requestBody == null) {
                throw new IllegalStateException("cannot gzip a request that has no body");
            }
            String str = this.headers.get("Content-Encoding");
            if (str != null) {
                throw new IllegalStateException(a5.a.j("Content-Encoding already set: ", str).toString());
            }
            this.headers.add("Content-Encoding", "gzip");
            this.body = new GzipRequestBody(requestBody);
            return this;
        }

        public Builder head() {
            return method("HEAD", null);
        }

        public Builder header(String name, String value) {
            s.g(name, "name");
            s.g(value, "value");
            this.headers.set(name, value);
            return this;
        }

        public Builder headers(Headers headers) {
            s.g(headers, "headers");
            this.headers = headers.newBuilder();
            return this;
        }

        public Builder method(String method, RequestBody requestBody) {
            s.g(method, "method");
            if (method.length() <= 0) {
                throw new IllegalArgumentException("method.isEmpty() == true");
            }
            if (requestBody == null) {
                if (HttpMethod.requiresRequestBody(method)) {
                    throw new IllegalArgumentException(a5.a.k("method ", method, " must have a request body.").toString());
                }
            } else if (!HttpMethod.permitsRequestBody(method)) {
                throw new IllegalArgumentException(a5.a.k("method ", method, " must not have a request body.").toString());
            }
            this.method = method;
            this.body = requestBody;
            return this;
        }

        public Builder patch(RequestBody body) {
            s.g(body, "body");
            return method("PATCH", body);
        }

        public Builder post(RequestBody body) {
            s.g(body, "body");
            return method("POST", body);
        }

        public Builder put(RequestBody body) {
            s.g(body, "body");
            return method("PUT", body);
        }

        public Builder query(RequestBody body) {
            s.g(body, "body");
            return method("QUERY", body);
        }

        public final <T> Builder reifiedTag(T t2) {
            s.n();
            throw null;
        }

        public Builder removeHeader(String name) {
            s.g(name, "name");
            this.headers.removeAll(name);
            return this;
        }

        public final void setBody$okhttp(RequestBody requestBody) {
            this.body = requestBody;
        }

        public final void setCacheUrlOverride$okhttp(HttpUrl httpUrl) {
            this.cacheUrlOverride = httpUrl;
        }

        public final void setHeaders$okhttp(Headers.Builder builder) {
            s.g(builder, "<set-?>");
            this.headers = builder;
        }

        public final void setMethod$okhttp(String str) {
            s.g(str, "<set-?>");
            this.method = str;
        }

        public final void setTags$okhttp(Tags tags) {
            s.g(tags, "<set-?>");
            this.tags = tags;
        }

        public final void setUrl$okhttp(HttpUrl httpUrl) {
            this.url = httpUrl;
        }

        public <T> Builder tag(Class<? super T> type, T t2) {
            s.g(type, "type");
            return tag(m0.a(type), t2);
        }

        public Builder url(HttpUrl url) {
            s.g(url, "url");
            this.url = url;
            return this;
        }

        public Builder delete(RequestBody requestBody) {
            return method("DELETE", requestBody);
        }

        public Builder url(String url) {
            s.g(url, "url");
            return url(HttpUrl.Companion.get(canonicalUrl(url)));
        }

        public final <T> Builder tag(c type, T t2) {
            s.g(type, "type");
            this.tags = this.tags.plus(type, t2);
            return this;
        }

        public Builder url(URL url) {
            s.g(url, "url");
            HttpUrl.Companion companion = HttpUrl.Companion;
            String string = url.toString();
            s.f(string, "toString(...)");
            return url(companion.get(string));
        }

        public Builder tag(Object obj) {
            return tag(m0.a(Object.class), obj);
        }

        public Builder(Request request) {
            s.g(request, "request");
            this.tags = EmptyTags.INSTANCE;
            this.url = request.url();
            this.method = request.method();
            this.body = request.body();
            this.tags = request.getTags$okhttp();
            this.headers = request.headers().newBuilder();
            this.cacheUrlOverride = request.cacheUrlOverride();
        }
    }

    public Request(Builder builder) {
        s.g(builder, "builder");
        HttpUrl url$okhttp = builder.getUrl$okhttp();
        if (url$okhttp == null) {
            throw new IllegalStateException("url == null");
        }
        this.url = url$okhttp;
        this.method = builder.getMethod$okhttp();
        this.headers = builder.getHeaders$okhttp().build();
        this.body = builder.getBody$okhttp();
        this.cacheUrlOverride = builder.getCacheUrlOverride$okhttp();
        this.tags = builder.getTags$okhttp();
    }

    private final String shellEscape(String str) {
        return "'" + y.q(str, "'", "'\\''") + '\'';
    }

    public static /* synthetic */ String toCurl$default(Request request, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return request.toCurl(z10);
    }

    @e
    /* JADX INFO: renamed from: -deprecated_body, reason: not valid java name */
    public final RequestBody m7459deprecated_body() {
        return this.body;
    }

    @e
    /* JADX INFO: renamed from: -deprecated_cacheControl, reason: not valid java name */
    public final CacheControl m7460deprecated_cacheControl() {
        return cacheControl();
    }

    @e
    /* JADX INFO: renamed from: -deprecated_headers, reason: not valid java name */
    public final Headers m7461deprecated_headers() {
        return this.headers;
    }

    @e
    /* JADX INFO: renamed from: -deprecated_method, reason: not valid java name */
    public final String m7462deprecated_method() {
        return this.method;
    }

    @e
    /* JADX INFO: renamed from: -deprecated_url, reason: not valid java name */
    public final HttpUrl m7463deprecated_url() {
        return this.url;
    }

    public final RequestBody body() {
        return this.body;
    }

    public final CacheControl cacheControl() {
        CacheControl cacheControl = this.lazyCacheControl;
        if (cacheControl != null) {
            return cacheControl;
        }
        CacheControl cacheControl2 = CacheControl.Companion.parse(this.headers);
        this.lazyCacheControl = cacheControl2;
        return cacheControl2;
    }

    public final HttpUrl cacheUrlOverride() {
        return this.cacheUrlOverride;
    }

    public final Tags getTags$okhttp() {
        return this.tags;
    }

    public final String header(String name) {
        s.g(name, "name");
        return this.headers.get(name);
    }

    public final Headers headers() {
        return this.headers;
    }

    public final boolean isHttps() {
        return this.url.isHttps();
    }

    public final String method() {
        return this.method;
    }

    public final Builder newBuilder() {
        return new Builder(this);
    }

    public final <T> T reifiedTag() {
        s.n();
        throw null;
    }

    public final <T> T tag(Class<? extends T> type) {
        s.g(type, "type");
        return (T) tag(m0.a(type));
    }

    public final String toCurl() {
        return toCurl$default(this, false, 1, null);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(32);
        sb.append("Request{method=");
        sb.append(this.method);
        sb.append(", url=");
        sb.append(this.url);
        if (this.headers.size() != 0) {
            sb.append(", headers=[");
            int i10 = 0;
            for (q qVar : this.headers) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    d0.m();
                    throw null;
                }
                q qVar2 = qVar;
                String str = (String) qVar2.f1832j;
                String str2 = (String) qVar2.k;
                if (i10 > 0) {
                    sb.append(", ");
                }
                sb.append(str);
                sb.append(':');
                if (_UtilCommonKt.isSensitiveHeader(str)) {
                    str2 = "██";
                }
                sb.append(str2);
                i10 = i11;
            }
            sb.append(']');
        }
        if (!s.b(this.tags, EmptyTags.INSTANCE)) {
            sb.append(", tags=");
            sb.append(this.tags);
        }
        sb.append('}');
        return sb.toString();
    }

    public final HttpUrl url() {
        return this.url;
    }

    public final List<String> headers(String name) {
        s.g(name, "name");
        return this.headers.values(name);
    }

    public final String toCurl(boolean z10) throws IOException {
        MediaType mediaTypeContentType;
        StringBuilder sb = new StringBuilder();
        sb.append("curl " + shellEscape(this.url.toString()));
        RequestBody requestBody = this.body;
        String string = (requestBody == null || (mediaTypeContentType = requestBody.contentType()) == null) ? null : mediaTypeContentType.toString();
        if (!s.b(this.method, (!z10 || this.body == null) ? ShareTarget.METHOD_GET : "POST")) {
            sb.append(" \\\n  -X " + shellEscape(this.method));
        }
        for (q qVar : this.headers) {
            String str = (String) qVar.f1832j;
            String str2 = (String) qVar.k;
            if (string == null || !y.l(str, "Content-Type")) {
                sb.append(" \\\n  -H " + shellEscape(androidx.compose.foundation.b.t(str, ": ", str2)));
            }
        }
        if (string != null) {
            sb.append(" \\\n  -H " + shellEscape("Content-Type: ".concat(string)));
        }
        if (z10 && this.body != null) {
            Buffer buffer = new Buffer();
            this.body.writeTo(buffer);
            if (IsProbablyUtf8Kt.isProbablyUtf8$default(buffer, 0L, 1, null)) {
                sb.append(" \\\n  --data " + shellEscape(buffer.readUtf8()));
            } else {
                sb.append(" \\\n  --data-binary " + shellEscape(buffer.readByteString().hex()));
            }
        }
        return sb.toString();
    }

    public final <T> T tag(c type) {
        s.g(type, "type");
        return (T) pa.e.C(type).cast(this.tags.get(type));
    }

    public final Object tag() {
        return tag(m0.a(Object.class));
    }

    public /* synthetic */ Request(HttpUrl httpUrl, Headers headers, String str, RequestBody requestBody, int i10, k kVar) {
        this(httpUrl, (i10 & 2) != 0 ? Headers.Companion.of(new String[0]) : headers, (i10 & 4) != 0 ? "\u0000" : str, (i10 & 8) != 0 ? null : requestBody);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Request(HttpUrl url, Headers headers, String method, RequestBody requestBody) {
        s.g(url, "url");
        s.g(headers, "headers");
        s.g(method, "method");
        Builder builderHeaders = new Builder().url(url).headers(headers);
        if (method.equals("\u0000")) {
            if (requestBody != null) {
                method = "POST";
            } else {
                method = ShareTarget.METHOD_GET;
            }
        }
        this(builderHeaders.method(method, requestBody));
    }
}
