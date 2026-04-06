package p4;

import android.app.Activity;
import com.google.android.gms.tasks.OnFailureListener;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements OnFailureListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2876j;
    public final /* synthetic */ Activity k;

    public /* synthetic */ b(Activity activity, int i10) {
        this.f2876j = i10;
        this.k = activity;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        switch (this.f2876j) {
            case 0:
                Activity activity = this.k;
                c.a(activity, activity.getPackageName());
                break;
            default:
                Activity activity2 = this.k;
                c.a(activity2, activity2.getPackageName());
                break;
        }
    }
}
