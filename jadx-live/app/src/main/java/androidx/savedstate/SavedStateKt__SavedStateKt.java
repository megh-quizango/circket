package androidx.savedstate;

import android.os.Bundle;
import kotlin.jvm.internal.s;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class SavedStateKt__SavedStateKt {
    public static final <T> T read(Bundle bundle, c block) {
        s.g(bundle, "<this>");
        s.g(block, "block");
        return (T) block.invoke(SavedStateReader.m7165boximpl(SavedStateReader.m7166constructorimpl(bundle)));
    }

    public static final <T> T write(Bundle bundle, c block) {
        s.g(bundle, "<this>");
        s.g(block, "block");
        return (T) block.invoke(SavedStateWriter.m7250boximpl(SavedStateWriter.m7252constructorimpl(bundle)));
    }
}
