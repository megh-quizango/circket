package androidx.core.content.res;

import android.view.View;
import androidx.core.content.res.ResourcesCompat;
import androidx.media3.exoplayer.audio.AudioRendererEventListener;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f463j;
    public final /* synthetic */ int k;
    public final /* synthetic */ Object l;

    public /* synthetic */ a(Object obj, int i10, int i11) {
        this.f463j = i11;
        this.l = obj;
        this.k = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f463j) {
            case 0:
                ((ResourcesCompat.FontCallback) this.l).lambda$callbackFailAsync$1(this.k);
                break;
            case 1:
                ((AudioRendererEventListener.EventDispatcher) this.l).lambda$audioSessionIdChanged$12(this.k);
                break;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.l;
                View view = (View) sideSheetBehavior.f1333y.get();
                if (view != null) {
                    sideSheetBehavior.h(view, this.k, false);
                }
                break;
        }
    }
}
