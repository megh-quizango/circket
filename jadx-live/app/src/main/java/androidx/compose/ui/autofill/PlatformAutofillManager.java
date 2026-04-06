package androidx.compose.ui.autofill;

import android.graphics.Rect;
import android.view.View;
import android.view.autofill.AutofillValue;
import androidx.annotation.RequiresApi;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi(26)
public interface PlatformAutofillManager {
    void cancel();

    void commit();

    void notifyValueChanged(View view, int i10, AutofillValue autofillValue);

    void notifyViewEntered(View view, int i10, Rect rect);

    void notifyViewExited(View view, int i10);

    void notifyViewVisibilityChanged(View view, int i10, boolean z10);

    void requestAutofill(View view, int i10, Rect rect);
}
