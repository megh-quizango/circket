package okhttp3.internal.platform.android;

import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.s;
import okhttp3.Protocol;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public interface SocketAdapter {

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class DefaultImpls {
        @Deprecated
        public static boolean matchesSocketFactory(SocketAdapter socketAdapter, SSLSocketFactory sslSocketFactory) {
            s.g(sslSocketFactory, "sslSocketFactory");
            return SocketAdapter.super.matchesSocketFactory(sslSocketFactory);
        }

        @Deprecated
        public static X509TrustManager trustManager(SocketAdapter socketAdapter, SSLSocketFactory sslSocketFactory) {
            s.g(sslSocketFactory, "sslSocketFactory");
            return SocketAdapter.super.trustManager(sslSocketFactory);
        }
    }

    void configureTlsExtensions(SSLSocket sSLSocket, String str, List<? extends Protocol> list);

    String getSelectedProtocol(SSLSocket sSLSocket);

    boolean isSupported();

    boolean matchesSocket(SSLSocket sSLSocket);

    default boolean matchesSocketFactory(SSLSocketFactory sslSocketFactory) {
        s.g(sslSocketFactory, "sslSocketFactory");
        return false;
    }

    default X509TrustManager trustManager(SSLSocketFactory sslSocketFactory) {
        s.g(sslSocketFactory, "sslSocketFactory");
        return null;
    }
}
