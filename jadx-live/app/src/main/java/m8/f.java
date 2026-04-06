package m8;

import android.view.View;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class f implements Comparator {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2644j;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f2644j) {
            case 0:
                return ((Comparable) obj).compareTo(obj2);
            default:
                return ((View) obj).getTop() - ((View) obj2).getTop();
        }
    }
}
