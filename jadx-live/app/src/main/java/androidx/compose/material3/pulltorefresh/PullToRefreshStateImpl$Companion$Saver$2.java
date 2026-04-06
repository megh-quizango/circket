package androidx.compose.material3.pulltorefresh;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.VectorConvertersKt;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class PullToRefreshStateImpl$Companion$Saver$2 extends t implements c {
    public static final PullToRefreshStateImpl$Companion$Saver$2 INSTANCE = new PullToRefreshStateImpl$Companion$Saver$2();

    public PullToRefreshStateImpl$Companion$Saver$2() {
        super(1);
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Number) obj).floatValue());
    }

    public final PullToRefreshStateImpl invoke(float f) {
        return new PullToRefreshStateImpl(new Animatable(Float.valueOf(f), VectorConvertersKt.getVectorConverter(l.f2479a), null, null, 12, null), null);
    }
}
