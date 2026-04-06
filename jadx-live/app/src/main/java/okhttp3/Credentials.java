package okhttp3;

import ba.c;
import java.nio.charset.Charset;
import kotlin.jvm.internal.s;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class Credentials {
    public static final Credentials INSTANCE = new Credentials();

    private Credentials() {
    }

    public static final String basic(String username, String password) {
        s.g(username, "username");
        s.g(password, "password");
        return basic$default(username, password, null, 4, null);
    }

    public static /* synthetic */ String basic$default(String str, String str2, Charset charset, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            charset = c.d;
        }
        return basic(str, str2, charset);
    }

    public static final String basic(String username, String password, Charset charset) {
        s.g(username, "username");
        s.g(password, "password");
        s.g(charset, "charset");
        return a5.a.j("Basic ", ByteString.Companion.encodeString(username + ':' + password, charset).base64());
    }
}
