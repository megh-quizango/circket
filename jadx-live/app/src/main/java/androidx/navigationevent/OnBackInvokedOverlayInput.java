package androidx.navigationevent;

import android.window.OnBackInvokedDispatcher;
import androidx.annotation.RequiresApi;
import androidx.media3.common.PlaybackException;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@RequiresApi(33)
public final class OnBackInvokedOverlayInput extends OnBackInvokedInput {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnBackInvokedOverlayInput(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        super(onBackInvokedDispatcher, PlaybackException.CUSTOM_ERROR_CODE_BASE, null);
        s.g(onBackInvokedDispatcher, "onBackInvokedDispatcher");
    }
}
