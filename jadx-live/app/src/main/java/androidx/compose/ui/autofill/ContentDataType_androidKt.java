package androidx.compose.ui.autofill;

import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ContentDataType_androidKt {
    public static final ContentDataType ContentDataType(int i10) {
        return AndroidContentDataType.m3628boximpl(AndroidContentDataType.m3629constructorimpl(i10));
    }

    public static final int getDataType(ContentDataType contentDataType) {
        s.e(contentDataType, "null cannot be cast to non-null type androidx.compose.ui.autofill.AndroidContentDataType");
        return ((AndroidContentDataType) contentDataType).m3634unboximpl();
    }
}
