package androidx.compose.foundation.lazy.grid;

import java.util.List;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class LazyGridState$Companion$Saver$2 extends t implements c {
    public static final LazyGridState$Companion$Saver$2 INSTANCE = new LazyGridState$Companion$Saver$2();

    public LazyGridState$Companion$Saver$2() {
        super(1);
    }

    @Override // s9.c
    public final LazyGridState invoke(List<Integer> list) {
        return new LazyGridState(list.get(0).intValue(), list.get(1).intValue());
    }
}
