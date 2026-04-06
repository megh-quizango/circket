package androidx.savedstate;

import android.os.Bundle;
import androidx.core.os.BundleKt;
import d9.q;
import d9.r0;
import e9.q0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import kotlin.jvm.internal.s;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class SavedStateKt__SavedState_androidKt {
    public static final Bundle savedState(Map<String, ? extends Object> initialState, c builderAction) {
        q[] qVarArr;
        s.g(initialState, "initialState");
        s.g(builderAction, "builderAction");
        if (initialState.isEmpty()) {
            qVarArr = new q[0];
        } else {
            ArrayList arrayList = new ArrayList(initialState.size());
            for (Map.Entry<String, ? extends Object> entry : initialState.entrySet()) {
                arrayList.add(new q(entry.getKey(), entry.getValue()));
            }
            qVarArr = (q[]) arrayList.toArray(new q[0]);
        }
        Bundle bundleBundleOf = BundleKt.bundleOf((q[]) Arrays.copyOf(qVarArr, qVarArr.length));
        builderAction.invoke(SavedStateWriter.m7250boximpl(SavedStateWriter.m7252constructorimpl(bundleBundleOf)));
        return bundleBundleOf;
    }

    public static /* synthetic */ Bundle savedState$default(Bundle initialState, c builderAction, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            builderAction = new c() { // from class: androidx.savedstate.SavedStateKt__SavedState_androidKt.savedState.3
                @Override // s9.c
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    m7164invokexApjlu4(((SavedStateWriter) obj2).m7290unboximpl());
                    return r0.f1833a;
                }

                /* JADX INFO: renamed from: invoke-xApjlu4, reason: not valid java name */
                public final void m7164invokexApjlu4(Bundle bundle) {
                    s.g(bundle, "<this>");
                }
            };
        }
        s.g(initialState, "initialState");
        s.g(builderAction, "builderAction");
        Bundle bundle = new Bundle(initialState);
        builderAction.invoke(SavedStateWriter.m7250boximpl(SavedStateWriter.m7252constructorimpl(bundle)));
        return bundle;
    }

    public static Bundle savedState$default(Map initialState, c builderAction, int i10, Object obj) {
        q[] qVarArr;
        if ((i10 & 1) != 0) {
            initialState = q0.f1917j;
        }
        if ((i10 & 2) != 0) {
            builderAction = new c() { // from class: androidx.savedstate.SavedStateKt__SavedState_androidKt.savedState.1
                @Override // s9.c
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    m7163invokexApjlu4(((SavedStateWriter) obj2).m7290unboximpl());
                    return r0.f1833a;
                }

                /* JADX INFO: renamed from: invoke-xApjlu4, reason: not valid java name */
                public final void m7163invokexApjlu4(Bundle bundle) {
                    s.g(bundle, "<this>");
                }
            };
        }
        s.g(initialState, "initialState");
        s.g(builderAction, "builderAction");
        if (initialState.isEmpty()) {
            qVarArr = new q[0];
        } else {
            ArrayList arrayList = new ArrayList(initialState.size());
            for (Map.Entry entry : initialState.entrySet()) {
                arrayList.add(new q((String) entry.getKey(), entry.getValue()));
            }
            qVarArr = (q[]) arrayList.toArray(new q[0]);
        }
        Bundle bundleBundleOf = BundleKt.bundleOf((q[]) Arrays.copyOf(qVarArr, qVarArr.length));
        builderAction.invoke(SavedStateWriter.m7250boximpl(SavedStateWriter.m7252constructorimpl(bundleBundleOf)));
        return bundleBundleOf;
    }

    public static final Bundle savedState(Bundle initialState, c builderAction) {
        s.g(initialState, "initialState");
        s.g(builderAction, "builderAction");
        Bundle bundle = new Bundle(initialState);
        builderAction.invoke(SavedStateWriter.m7250boximpl(SavedStateWriter.m7252constructorimpl(bundle)));
        return bundle;
    }
}
