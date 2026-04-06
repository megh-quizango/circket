package androidx.webkit.internal;

import androidx.work.impl.utils.IdGenerator;
import com.google.firebase.crashlytics.internal.common.CrashlyticsCore;
import com.google.firebase.installations.FirebaseInstallations;
import com.google.firebase.remoteconfig.internal.ConfigStorageClient;
import java.io.ByteArrayInputStream;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewRendererBoundaryInterface;
import r.m;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Callable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f796j;
    public final /* synthetic */ Object k;

    public /* synthetic */ b(Object obj, int i10) {
        this.f796j = i10;
        this.k = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f796j) {
            case 0:
                return JavaScriptReplyProxyImpl.lambda$forInvocationHandler$0((JsReplyProxyBoundaryInterface) this.k);
            case 1:
                return WebViewRenderProcessImpl.lambda$forInvocationHandler$0((WebViewRendererBoundaryInterface) this.k);
            case 2:
                return IdGenerator.nextAlarmManagerId$lambda$1((IdGenerator) this.k);
            case 3:
                return ((CrashlyticsCore) this.k).lambda$checkForPreviousCrash$10();
            case 4:
                return ((FirebaseInstallations) this.k).deleteFirebaseInstallationId();
            case 5:
                return ((ConfigStorageClient) this.k).read();
            default:
                return m.d(null, (ByteArrayInputStream) this.k);
        }
    }
}
