package g3;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.material.search.SearchView;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class i implements View.OnTouchListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2128j;
    public final /* synthetic */ Object k;

    public /* synthetic */ i(Object obj, int i10) {
        this.f2128j = i10;
        this.k = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i10 = this.f2128j;
        Object obj = this.k;
        switch (i10) {
            case 0:
                l lVar = (l) obj;
                if (motionEvent.getAction() == 1) {
                    long jUptimeMillis = SystemClock.uptimeMillis() - lVar.o;
                    if (jUptimeMillis < 0 || jUptimeMillis > 300) {
                        lVar.m = false;
                    }
                    lVar.t();
                    lVar.m = true;
                    lVar.o = SystemClock.uptimeMillis();
                }
                break;
            default:
                SearchView searchView = (SearchView) obj;
                int i11 = SearchView.N;
                if (searchView.h()) {
                    searchView.f();
                }
                break;
        }
        return false;
    }
}
