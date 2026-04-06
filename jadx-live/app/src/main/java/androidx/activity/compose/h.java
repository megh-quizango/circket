package androidx.activity.compose;

import d9.r0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements s9.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f180j;

    public /* synthetic */ h(int i10) {
        this.f180j = i10;
    }

    @Override // s9.a
    public final Object invoke() {
        switch (this.f180j) {
            case 0:
                return r0.f1833a;
            case 1:
                return ActivityResultRegistryKt.rememberLauncherForActivityResult$lambda$0$0();
            case 2:
                return LocalActivityResultRegistryOwner.LocalComposition$lambda$0();
            case 3:
                return LocalFullyDrawnReporterOwner.LocalFullyDrawnReporterOwner$lambda$0();
            case 4:
                return LocalOnBackPressedDispatcherOwner.LocalOnBackPressedDispatcherOwner$lambda$0();
            default:
                return Boolean.valueOf(ReportDrawnKt.ReportDrawn$lambda$0$0());
        }
    }
}
