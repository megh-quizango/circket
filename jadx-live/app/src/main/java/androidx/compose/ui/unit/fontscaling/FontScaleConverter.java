package androidx.compose.ui.unit.fontscaling;

import androidx.annotation.RestrictTo;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public interface FontScaleConverter {
    float convertDpToSp(float f);

    float convertSpToDp(float f);
}
