package p4;

import android.app.Activity;
import android.content.Context;
import android.widget.Toast;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends s4.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f2884a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Activity c;

    public f(Activity activity, i iVar, boolean z10) {
        this.f2884a = iVar;
        this.b = z10;
        this.c = activity;
    }

    @Override // s4.a
    public final void a(Context context, ArrayList arrayList) {
        if (this.b) {
            Toast.makeText(this.c, "Please allow permission..!!", 0).show();
        } else {
            this.f2884a.d();
        }
    }

    @Override // s4.a
    public final void b() {
        this.f2884a.d();
    }
}
