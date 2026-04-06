package androidx.compose.runtime;

import androidx.compose.runtime.saveable.SaverScope;
import androidx.compose.runtime.saveable.serialization.SerializableSaverKt;
import androidx.savedstate.serialization.SavedStateConfiguration;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements s9.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f257j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    public /* synthetic */ e(int i10, Object obj, Object obj2) {
        this.f257j = i10;
        this.k = obj;
        this.l = obj2;
    }

    @Override // s9.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f257j) {
            case 0:
                return ComposerKt.deactivateCurrentGroup$lambda$3((RememberManager) this.k, (SlotWriter) this.l, ((Integer) obj).intValue(), obj2);
            default:
                return SerializableSaverKt.serializableSaver$lambda$0((pa.b) this.k, (SavedStateConfiguration) this.l, (SaverScope) obj, obj2);
        }
    }
}
