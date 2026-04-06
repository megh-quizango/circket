package androidx.activity.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.EffectsKt;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements s9.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f183j;
    public final /* synthetic */ d9.h k;
    public final /* synthetic */ int l;

    public /* synthetic */ k(d9.h hVar, int i10, int i11) {
        this.f183j = i11;
        this.k = hVar;
        this.l = i10;
    }

    @Override // s9.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f183j) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                return ReportDrawnKt.ReportDrawnWhen$lambda$0((s9.a) this.k, this.l, (Composer) obj, iIntValue);
            case 1:
                int iIntValue2 = ((Integer) obj2).intValue();
                return ReportDrawnKt.ReportDrawnWhen$lambda$2((s9.a) this.k, this.l, (Composer) obj, iIntValue2);
            default:
                int iIntValue3 = ((Integer) obj2).intValue();
                return EffectsKt.LaunchedEffect$lambda$4((s9.e) this.k, this.l, (Composer) obj, iIntValue3);
        }
    }
}
