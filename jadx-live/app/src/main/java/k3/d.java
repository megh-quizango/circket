package k3;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends ResultReceiver {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f2457j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Handler handler, TaskCompletionSource taskCompletionSource) {
        super(handler);
        this.f2457j = taskCompletionSource;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i10, Bundle bundle) {
        this.f2457j.trySetResult(null);
    }
}
