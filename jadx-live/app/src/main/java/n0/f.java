package n0;

import java.io.File;
import java.util.Iterator;
import o3.w;
import o3.y;
import o3.z;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements g, y {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f2658j;

    @Override // o3.y
    public Iterator c(z zVar, CharSequence charSequence) {
        return new w(this, zVar, charSequence, 1);
    }

    @Override // n0.g
    public File d() {
        return new File(this.f2658j);
    }
}
