package androidx.activity;

import androidx.activity.result.ActivityResultRegistry;
import androidx.compose.runtime.tooling.CompositionErrorContextKt;
import androidx.compose.runtime.tooling.InspectionTablesKt;
import androidx.compose.ui.text.SpanStyleKt;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.savedstate.compose.LocalSavedStateRegistryOwnerKt;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import d9.r0;
import ua.x;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p implements s9.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f196j;

    public /* synthetic */ p(int i10) {
        this.f196j = i10;
    }

    @Override // s9.a
    public final Object invoke() {
        switch (this.f196j) {
            case 0:
                return ImmLeaksCleaner.cleaner_delegate$lambda$0();
            case 1:
                return ActivityResultRegistry.generateRandomNumber$lambda$0();
            case 2:
                return CompositionErrorContextKt.LocalCompositionErrorContext$lambda$0();
            case 3:
                return InspectionTablesKt.LocalInspectionTables$lambda$0();
            case 4:
                return SpanStyleKt.DefaultColorForegroundStyle;
            case 5:
                return CreationExtras.Empty.INSTANCE;
            case 6:
                return LocalLifecycleOwnerKt.LocalLifecycleOwner$lambda$0$1();
            case 7:
                return r0.f1833a;
            case 8:
                return CrashlyticsWorkers.Companion.checkBackgroundThread$lambda$2();
            case 9:
                return CrashlyticsWorkers.Companion.checkNotMainThread$lambda$0();
            case 10:
                return CrashlyticsWorkers.Companion.checkBlockingThread$lambda$1();
            case 11:
                return LocalSavedStateRegistryOwnerKt.LocalSavedStateRegistryOwner$lambda$3$lambda$2();
            case 12:
                return x.b;
            case 13:
                return ua.s.b;
            case 14:
                return ua.o.b;
            case 15:
                return ua.v.b;
            default:
                return ua.e.b;
        }
    }
}
