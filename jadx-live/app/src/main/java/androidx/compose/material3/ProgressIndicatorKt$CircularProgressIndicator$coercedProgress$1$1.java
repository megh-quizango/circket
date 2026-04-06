package androidx.compose.material3;

import kotlin.jvm.internal.t;
import y9.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ProgressIndicatorKt$CircularProgressIndicator$coercedProgress$1$1 extends t implements s9.a {
    final /* synthetic */ s9.a $progress;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProgressIndicatorKt$CircularProgressIndicator$coercedProgress$1$1(s9.a aVar) {
        super(0);
        this.$progress = aVar;
    }

    @Override // s9.a
    public final Float invoke() {
        return Float.valueOf(h.b(((Number) this.$progress.invoke()).floatValue(), 0.0f, 1.0f));
    }
}
