package r2;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c2.c f3053a;
    public final /* synthetic */ FloatingActionButton b;

    public j(FloatingActionButton floatingActionButton, c2.c cVar) {
        this.b = floatingActionButton;
        this.f3053a = cVar;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof j) && ((j) obj).f3053a.equals(this.f3053a);
    }

    public final int hashCode() {
        return this.f3053a.hashCode();
    }
}
