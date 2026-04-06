package aa;

import androidx.activity.result.ActivityResultCallerLauncher;
import androidx.compose.runtime.snapshots.SnapshotStateObserver;
import androidx.compose.ui.text.platform.style.ShaderBrushSpan;
import androidx.savedstate.SavedStateRegistryController;
import androidx.savedstate.SavedStateRegistryOwner;
import kotlin.jvm.internal.l0;
import okhttp3.Handshake;
import okhttp3.internal.connection.ConnectPlan;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.ws.RealWebSocket;
import okhttp3.internal.ws.WebSocketWriter;
import okio.internal.ResourceFileSystem;
import ta.u0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class n implements s9.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f157j;
    public final /* synthetic */ Object k;

    public /* synthetic */ n(Object obj, int i10) {
        this.f157j = i10;
        this.k = obj;
    }

    @Override // s9.a
    public final Object invoke() {
        switch (this.f157j) {
            case 0:
                return this.k;
            case 1:
                return ActivityResultCallerLauncher.resultContract_delegate$lambda$0((ActivityResultCallerLauncher) this.k);
            case 2:
                return SnapshotStateObserver.sendNotifications$lambda$5((SnapshotStateObserver) this.k);
            case 3:
                return SavedStateRegistryController.Companion.create$lambda$0((SavedStateRegistryOwner) this.k);
            case 4:
                return kotlin.jvm.internal.s.l((Object[]) this.k);
            case 5:
                return ShaderBrushSpan.shaderState$lambda$0((ShaderBrushSpan) this.k);
            case 6:
                return Handshake.peerCertificates_delegate$lambda$0((s9.a) this.k);
            case 7:
                return ConnectPlan.connectTls$lambda$1((Handshake) this.k);
            case 8:
                return Http2Connection.sendDegradedPingLater$lambda$1((Http2Connection) this.k);
            case 9:
                return RealWebSocket.writeOneFrame$lambda$0$0((RealWebSocket) this.k);
            case 10:
                return RealWebSocket.finishReader$lambda$0$0((WebSocketWriter) this.k);
            case 11:
                return RealWebSocket.failWebSocket$lambda$0$0((l0) this.k);
            case 12:
                return ResourceFileSystem.roots_delegate$lambda$0((ResourceFileSystem) this.k);
            case 13:
                pa.d dVar = (pa.d) this.k;
                ra.q qVarE = pa.e.e("kotlinx.serialization.Polymorphic", ra.c.f3117a, new ra.p[0], new o(dVar, 11));
                z9.c context = dVar.f2895a;
                kotlin.jvm.internal.s.g(context, "context");
                return new ra.b(qVarE, context);
            default:
                ra.q qVar = (ra.q) this.k;
                return Integer.valueOf(u0.d(qVar, qVar.k));
        }
    }
}
