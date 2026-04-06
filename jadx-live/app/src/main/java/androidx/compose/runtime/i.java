package androidx.compose.runtime;

import androidx.collection.MutableScatterSet;
import androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements s9.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f260j;
    public final /* synthetic */ Object k;

    public /* synthetic */ i(Object obj, int i10) {
        this.f260j = i10;
        this.k = obj;
    }

    @Override // s9.c
    public final Object invoke(Object obj) {
        switch (this.f260j) {
            case 0:
                return Boolean.valueOf(NestedContentMap.usedContainer$lambda$2$lambda$1((MovableContentStateReference) this.k, (NestedMovableContent) obj));
            case 1:
                return SnapshotStateKt__SnapshotFlowKt.AnonymousClass1.invokeSuspend$lambda$0((MutableScatterSet) this.k, obj);
            case 2:
                return Boolean.valueOf(ComposerImpl.stackTraceForValue$lambda$43(this.k, obj));
            case 3:
                return MovableContentState.extractNestedStates$lambda$1((MovableContentState) this.k, (MovableContentStateReference) obj);
            case 4:
                return Recomposer.readObserverOf$lambda$86((ControlledComposition) this.k, obj);
            case 5:
                return Recomposer.effectJob$lambda$10$lambda$9((Recomposer) this.k, (Throwable) obj);
            case 6:
                return SnapshotMutableDoubleStateImpl.component2$lambda$4((SnapshotMutableDoubleStateImpl) this.k, ((Double) obj).doubleValue());
            case 7:
                return SnapshotMutableFloatStateImpl.component2$lambda$4((SnapshotMutableFloatStateImpl) this.k, ((Float) obj).floatValue());
            case 8:
                return SnapshotMutableIntStateImpl.component2$lambda$4((SnapshotMutableIntStateImpl) this.k, ((Integer) obj).intValue());
            case 9:
                return SnapshotMutableLongStateImpl.component2$lambda$4((SnapshotMutableLongStateImpl) this.k, ((Long) obj).longValue());
            default:
                return SnapshotMutableStateImpl.component2$lambda$6((SnapshotMutableStateImpl) this.k, obj);
        }
    }
}
