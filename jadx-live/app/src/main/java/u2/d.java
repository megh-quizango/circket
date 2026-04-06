package u2;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import androidx.activity.BackEventCompat;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d implements OnBackAnimationCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f3760a;
    public final /* synthetic */ e b;

    public d(e eVar, b bVar) {
        this.b = eVar;
        this.f3760a = bVar;
    }

    public final void onBackCancelled() {
        if (this.b.f3759a != null) {
            this.f3760a.a();
        }
    }

    public final void onBackInvoked() {
        this.f3760a.d();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        if (this.b.f3759a != null) {
            this.f3760a.c(new BackEventCompat(backEvent));
        }
    }

    public final void onBackStarted(BackEvent backEvent) {
        if (this.b.f3759a != null) {
            this.f3760a.b(new BackEventCompat(backEvent));
        }
    }
}
