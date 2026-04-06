package androidx.compose.foundation.pager;

import androidx.compose.runtime.saveable.SaverScope;
import e9.d0;
import java.util.List;
import kotlin.jvm.internal.t;
import s9.e;
import y9.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class DefaultPagerState$Companion$Saver$1 extends t implements e {
    public static final DefaultPagerState$Companion$Saver$1 INSTANCE = new DefaultPagerState$Companion$Saver$1();

    public DefaultPagerState$Companion$Saver$1() {
        super(2);
    }

    @Override // s9.e
    public final List<Object> invoke(SaverScope saverScope, DefaultPagerState defaultPagerState) {
        return d0.i(Integer.valueOf(defaultPagerState.getCurrentPage()), Float.valueOf(h.b(defaultPagerState.getCurrentPageOffsetFraction(), -0.5f, 0.5f)), Integer.valueOf(defaultPagerState.getPageCount()));
    }
}
