package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList;
import java.util.Collection;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements s9.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f386j;
    public final /* synthetic */ Collection k;

    public /* synthetic */ c(Collection collection, int i10) {
        this.f386j = i10;
        this.k = collection;
    }

    @Override // s9.c
    public final Object invoke(Object obj) {
        boolean zRetainAll$lambda$10;
        switch (this.f386j) {
            case 0:
                zRetainAll$lambda$10 = SnapshotStateList.retainAll$lambda$10(this.k, (List) obj);
                break;
            case 1:
                zRetainAll$lambda$10 = SnapshotStateSet.retainAll$lambda$5(this.k, (Set) obj);
                break;
            case 2:
                zRetainAll$lambda$10 = AbstractPersistentList.retainAll$lambda$3(this.k, obj);
                break;
            case 3:
                zRetainAll$lambda$10 = this.k.contains(obj);
                break;
            default:
                zRetainAll$lambda$10 = this.k.contains(obj);
                break;
        }
        return Boolean.valueOf(zRetainAll$lambda$10);
    }
}
