package com.google.firebase.database.connection;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.webkit.ProxyConfig;
import java.net.URI;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class HostInfo {
    private static final String LAST_SESSION_ID_PARAM = "ls";
    private static final String VERSION_PARAM = "v";
    private final String host;
    private final String namespace;
    private final boolean secure;

    public HostInfo(String str, String str2, boolean z10) {
        this.host = str;
        this.namespace = str2;
        this.secure = z10;
    }

    public static URI getConnectionUrl(String str, boolean z10, String str2, String str3) {
        String strT = (z10 ? "wss" : "ws") + "://" + str + "/.ws?ns=" + str2 + "&v=5";
        if (str3 != null) {
            strT = androidx.compose.foundation.b.t(strT, "&ls=", str3);
        }
        return URI.create(strT);
    }

    public String getHost() {
        return this.host;
    }

    public String getNamespace() {
        return this.namespace;
    }

    public boolean isSecure() {
        return this.secure;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(ProxyConfig.MATCH_HTTP);
        sb.append(this.secure ? CmcdData.STREAMING_FORMAT_SS : "");
        sb.append("://");
        sb.append(this.host);
        return sb.toString();
    }
}
