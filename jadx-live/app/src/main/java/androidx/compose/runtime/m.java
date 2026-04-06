package androidx.compose.runtime;

import androidx.compose.runtime.Recomposer;
import androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt;
import androidx.compose.runtime.snapshots.Snapshot;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements s9.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f370j;
    public final /* synthetic */ Object k;

    public /* synthetic */ m(Object obj, int i10) {
        this.f370j = i10;
        this.k = obj;
    }

    @Override // s9.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f370j) {
            case 0:
                return Recomposer.C06112.invokeSuspend$lambda$2((Recomposer) this.k, (Set) obj, (Snapshot) obj2);
            case 1:
                return SnapshotStateKt__SnapshotFlowKt.AnonymousClass1.invokeSuspend$lambda$2((ga.c) this.k, (Set) obj, (Snapshot) obj2);
            default:
                return ComposerKt.removeCurrentGroup$lambda$2((RememberManager) this.k, ((Integer) obj).intValue(), obj2);
        }
    }
}
