package okhttp3.internal.connection;

import java.io.IOException;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;
import okhttp3.Call;
import okhttp3.Connection;
import okhttp3.Route;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ConnectionListener {
    public static final Companion Companion = new Companion(null);
    private static final ConnectionListener NONE = new ConnectionListener() { // from class: okhttp3.internal.connection.ConnectionListener$Companion$NONE$1
    };

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        public final ConnectionListener getNONE() {
            return ConnectionListener.NONE;
        }

        private Companion() {
        }
    }

    public void connectEnd(Connection connection, Route route, Call call) {
        s.g(connection, "connection");
        s.g(route, "route");
        s.g(call, "call");
    }

    public void connectFailed(Route route, Call call, IOException failure) {
        s.g(route, "route");
        s.g(call, "call");
        s.g(failure, "failure");
    }

    public void connectStart(Route route, Call call) {
        s.g(route, "route");
        s.g(call, "call");
    }

    public void connectionAcquired(Connection connection, Call call) {
        s.g(connection, "connection");
        s.g(call, "call");
    }

    public void connectionClosed(Connection connection) {
        s.g(connection, "connection");
    }

    public void connectionReleased(Connection connection, Call call) {
        s.g(connection, "connection");
        s.g(call, "call");
    }

    public void noNewExchanges(Connection connection) {
        s.g(connection, "connection");
    }
}
