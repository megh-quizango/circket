package androidx.compose.material3;

import java.util.List;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class BottomAppBarState$Companion$Saver$2 extends t implements s9.c {
    public static final BottomAppBarState$Companion$Saver$2 INSTANCE = new BottomAppBarState$Companion$Saver$2();

    public BottomAppBarState$Companion$Saver$2() {
        super(1);
    }

    @Override // s9.c
    public final BottomAppBarState invoke(List<Float> list) {
        return AppBarKt.BottomAppBarState(list.get(0).floatValue(), list.get(1).floatValue(), list.get(2).floatValue());
    }
}
