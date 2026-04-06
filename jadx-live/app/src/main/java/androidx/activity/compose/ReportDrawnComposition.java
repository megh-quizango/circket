package androidx.activity.compose;

import androidx.activity.FullyDrawnReporter;
import androidx.compose.runtime.snapshots.SnapshotStateObserver;
import d9.r0;
import kotlin.jvm.internal.h0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class ReportDrawnComposition implements s9.a {
    private final s9.c checkReporter;
    private final FullyDrawnReporter fullyDrawnReporter;
    private final s9.a predicate;
    private final SnapshotStateObserver snapshotStateObserver;

    public ReportDrawnComposition(FullyDrawnReporter fullyDrawnReporter, s9.a aVar) {
        this.fullyDrawnReporter = fullyDrawnReporter;
        this.predicate = aVar;
        SnapshotStateObserver snapshotStateObserver = new SnapshotStateObserver(new j(0));
        snapshotStateObserver.start();
        this.snapshotStateObserver = snapshotStateObserver;
        this.checkReporter = new ReportDrawnComposition$checkReporter$1(this);
        fullyDrawnReporter.addOnReportDrawnListener(this);
        if (fullyDrawnReporter.isFullyDrawnReported()) {
            return;
        }
        fullyDrawnReporter.addReporter();
        observeReporter(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void observeReporter(s9.a aVar) {
        h0 h0Var = new h0();
        this.snapshotStateObserver.observeReads(aVar, this.checkReporter, new c(h0Var, aVar, 2));
        if (h0Var.f2474j) {
            removeReporter();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r0 observeReporter$lambda$0(h0 h0Var, s9.a aVar) {
        h0Var.f2474j = ((Boolean) aVar.invoke()).booleanValue();
        return r0.f1833a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r0 snapshotStateObserver$lambda$0(s9.a aVar) {
        aVar.invoke();
        return r0.f1833a;
    }

    @Override // s9.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m0invoke();
        return r0.f1833a;
    }

    public final void removeReporter() {
        this.snapshotStateObserver.clear(this.predicate);
        if (!this.fullyDrawnReporter.isFullyDrawnReported()) {
            this.fullyDrawnReporter.removeReporter();
        }
        m0invoke();
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public void m0invoke() {
        this.snapshotStateObserver.clear();
        this.snapshotStateObserver.stop();
    }
}
