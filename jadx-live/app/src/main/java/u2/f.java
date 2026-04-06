package u2;

import android.os.Build;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f3761a;
    public final b b;
    public final View c;

    public <T extends View & b> f(@NonNull T t2) {
        this(t2, t2);
    }

    public final void a(boolean z10) {
        c cVar = this.f3761a;
        if (cVar != null) {
            cVar.b(this.b, this.c, z10);
        }
    }

    public final void b() {
        c cVar = this.f3761a;
        if (cVar != null) {
            cVar.c(this.c);
        }
    }

    public f(@NonNull b bVar, @NonNull View view) {
        int i10 = Build.VERSION.SDK_INT;
        this.f3761a = i10 >= 34 ? new e() : i10 >= 33 ? new c() : null;
        this.b = bVar;
        this.c = view;
    }
}
