package androidx.compose.ui.platform;

import android.view.View;
import android.view.ViewParent;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.platform.coreshims.ContentCaptureSessionCompat;
import androidx.compose.ui.platform.coreshims.ViewCompatShims;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidComposeView_androidKt {
    private static final long ONE_FRAME_120_HERTZ_IN_MILLISECONDS = 8;
    private static s9.c platformTextInputServiceInterceptor = AndroidComposeView_androidKt$platformTextInputServiceInterceptor$1.INSTANCE;

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean containsDescendant(View view, View view2) {
        if (s.b(view2, view)) {
            return false;
        }
        for (ViewParent parent = view2.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == view) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: dot-p89u6pk, reason: not valid java name */
    private static final float m5974dotp89u6pk(float[] fArr, int i10, float[] fArr2, int i11) {
        int i12 = i10 * 4;
        return (fArr[i12 + 3] * fArr2[12 + i11]) + (fArr[i12 + 2] * fArr2[8 + i11]) + (fArr[i12 + 1] * fArr2[4 + i11]) + (fArr[i12] * fArr2[i11]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ContentCaptureSessionCompat getContentCaptureSessionCompat(View view) {
        ViewCompatShims.setImportantForContentCapture(view, 1);
        return ViewCompatShims.getContentCaptureSession(view);
    }

    public static final s9.c getPlatformTextInputServiceInterceptor() {
        return platformTextInputServiceInterceptor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: preTransform-JiSxe2E, reason: not valid java name */
    public static final void m5975preTransformJiSxe2E(float[] fArr, float[] fArr2) {
        float fM5974dotp89u6pk = m5974dotp89u6pk(fArr2, 0, fArr, 0);
        float fM5974dotp89u6pk2 = m5974dotp89u6pk(fArr2, 0, fArr, 1);
        float fM5974dotp89u6pk3 = m5974dotp89u6pk(fArr2, 0, fArr, 2);
        float fM5974dotp89u6pk4 = m5974dotp89u6pk(fArr2, 0, fArr, 3);
        float fM5974dotp89u6pk5 = m5974dotp89u6pk(fArr2, 1, fArr, 0);
        float fM5974dotp89u6pk6 = m5974dotp89u6pk(fArr2, 1, fArr, 1);
        float fM5974dotp89u6pk7 = m5974dotp89u6pk(fArr2, 1, fArr, 2);
        float fM5974dotp89u6pk8 = m5974dotp89u6pk(fArr2, 1, fArr, 3);
        float fM5974dotp89u6pk9 = m5974dotp89u6pk(fArr2, 2, fArr, 0);
        float fM5974dotp89u6pk10 = m5974dotp89u6pk(fArr2, 2, fArr, 1);
        float fM5974dotp89u6pk11 = m5974dotp89u6pk(fArr2, 2, fArr, 2);
        float fM5974dotp89u6pk12 = m5974dotp89u6pk(fArr2, 2, fArr, 3);
        float fM5974dotp89u6pk13 = m5974dotp89u6pk(fArr2, 3, fArr, 0);
        float fM5974dotp89u6pk14 = m5974dotp89u6pk(fArr2, 3, fArr, 1);
        float fM5974dotp89u6pk15 = m5974dotp89u6pk(fArr2, 3, fArr, 2);
        float fM5974dotp89u6pk16 = m5974dotp89u6pk(fArr2, 3, fArr, 3);
        fArr[0] = fM5974dotp89u6pk;
        fArr[1] = fM5974dotp89u6pk2;
        fArr[2] = fM5974dotp89u6pk3;
        fArr[3] = fM5974dotp89u6pk4;
        fArr[4] = fM5974dotp89u6pk5;
        fArr[5] = fM5974dotp89u6pk6;
        fArr[6] = fM5974dotp89u6pk7;
        fArr[7] = fM5974dotp89u6pk8;
        fArr[8] = fM5974dotp89u6pk9;
        fArr[9] = fM5974dotp89u6pk10;
        fArr[10] = fM5974dotp89u6pk11;
        fArr[11] = fM5974dotp89u6pk12;
        fArr[12] = fM5974dotp89u6pk13;
        fArr[13] = fM5974dotp89u6pk14;
        fArr[14] = fM5974dotp89u6pk15;
        fArr[15] = fM5974dotp89u6pk16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: preTranslate-cG2Xzmc, reason: not valid java name */
    public static final void m5976preTranslatecG2Xzmc(float[] fArr, float f, float f8, float[] fArr2) {
        Matrix.m4382resetimpl(fArr2);
        Matrix.m4395translateimpl$default(fArr2, f, f8, 0.0f, 4, null);
        m5975preTransformJiSxe2E(fArr, fArr2);
    }

    public static final void setPlatformTextInputServiceInterceptor(s9.c cVar) {
        platformTextInputServiceInterceptor = cVar;
    }
}
