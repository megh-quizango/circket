package androidx.fragment.app;

import androidx.collection.ArrayMap;
import androidx.fragment.app.SpecialEffectsController;
import com.google.firebase.crashlytics.internal.common.SessionReportingCoordinator;
import com.google.firebase.crashlytics.internal.metadata.EventMetadata;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f506j = 0;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    public /* synthetic */ c(SpecialEffectsController.Operation operation, SpecialEffectsController.Operation operation2, boolean z10, ArrayMap arrayMap) {
        this.l = operation;
        this.m = operation2;
        this.k = z10;
        this.n = arrayMap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f506j) {
            case 0:
                DefaultSpecialEffectsController.startTransitions$lambda$9((SpecialEffectsController.Operation) this.l, (SpecialEffectsController.Operation) this.m, this.k, (ArrayMap) this.n);
                break;
            default:
                ((SessionReportingCoordinator) this.l).lambda$persistEvent$0((CrashlyticsReport.Session.Event) this.m, (EventMetadata) this.n, this.k);
                break;
        }
    }

    public /* synthetic */ c(SessionReportingCoordinator sessionReportingCoordinator, CrashlyticsReport.Session.Event event, EventMetadata eventMetadata, boolean z10) {
        this.l = sessionReportingCoordinator;
        this.m = event;
        this.n = eventMetadata;
        this.k = z10;
    }
}
