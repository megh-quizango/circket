package androidx.compose.ui.graphics;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.view.autofill.AutofillId;
import java.io.File;
import java.io.FileDescriptor;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class e {
    public static /* synthetic */ void D() {
    }

    public static /* synthetic */ Typeface.Builder g(AssetManager assetManager, String str) {
        return new Typeface.Builder(assetManager, str);
    }

    public static /* synthetic */ Typeface.Builder i(File file) {
        return new Typeface.Builder(file);
    }

    public static /* synthetic */ Typeface.Builder j(FileDescriptor fileDescriptor) {
        return new Typeface.Builder(fileDescriptor);
    }

    public static /* synthetic */ FontVariationAxis m(float f) {
        return new FontVariationAxis("wght", f);
    }

    public static /* synthetic */ FontVariationAxis n(String str, float f) {
        return new FontVariationAxis(str, f);
    }

    public static /* bridge */ /* synthetic */ AutofillId p(Object obj) {
        return (AutofillId) obj;
    }

    public static /* synthetic */ void q() {
    }
}
