package androidx.activity.result;

import androidx.activity.result.contract.ActivityResultContract;
import d9.r0;
import kotlin.jvm.internal.s;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ActivityResultCallerKt {
    public static final <I, O> ActivityResultLauncher<r0> registerForActivityResult(ActivityResultCaller activityResultCaller, ActivityResultContract<I, O> contract, I i10, ActivityResultRegistry registry, c callback) {
        s.g(activityResultCaller, "<this>");
        s.g(contract, "contract");
        s.g(registry, "registry");
        s.g(callback, "callback");
        return new ActivityResultCallerLauncher(activityResultCaller.registerForActivityResult(contract, registry, new a(callback, 0)), contract, i10);
    }

    public static final <I, O> ActivityResultLauncher<r0> registerForActivityResult(ActivityResultCaller activityResultCaller, ActivityResultContract<I, O> contract, I i10, c callback) {
        s.g(activityResultCaller, "<this>");
        s.g(contract, "contract");
        s.g(callback, "callback");
        return new ActivityResultCallerLauncher(activityResultCaller.registerForActivityResult(contract, new a(callback, 1)), contract, i10);
    }
}
