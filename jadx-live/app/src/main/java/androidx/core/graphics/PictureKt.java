package androidx.core.graphics;

import android.graphics.Picture;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class PictureKt {
    public static final Picture record(Picture picture, int i10, int i11, c cVar) {
        try {
            cVar.invoke(picture.beginRecording(i10, i11));
            return picture;
        } finally {
            picture.endRecording();
        }
    }
}
