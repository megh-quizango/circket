package androidx.fragment.app;

import android.os.Bundle;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class FragmentKt {
    public static final void clearFragmentResult(Fragment fragment, String requestKey) {
        s.g(fragment, "<this>");
        s.g(requestKey, "requestKey");
        fragment.getParentFragmentManager().clearFragmentResult(requestKey);
    }

    public static final void clearFragmentResultListener(Fragment fragment, String requestKey) {
        s.g(fragment, "<this>");
        s.g(requestKey, "requestKey");
        fragment.getParentFragmentManager().clearFragmentResultListener(requestKey);
    }

    public static final void setFragmentResult(Fragment fragment, String requestKey, Bundle result) {
        s.g(fragment, "<this>");
        s.g(requestKey, "requestKey");
        s.g(result, "result");
        fragment.getParentFragmentManager().setFragmentResult(requestKey, result);
    }

    public static final void setFragmentResultListener(Fragment fragment, String requestKey, s9.e listener) {
        s.g(fragment, "<this>");
        s.g(requestKey, "requestKey");
        s.g(listener, "listener");
        fragment.getParentFragmentManager().setFragmentResultListener(requestKey, fragment, new androidx.activity.compose.b(listener, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setFragmentResultListener$lambda$0(s9.e tmp0, String p02, Bundle p12) {
        s.g(tmp0, "$tmp0");
        s.g(p02, "p0");
        s.g(p12, "p1");
        tmp0.invoke(p02, p12);
    }
}
