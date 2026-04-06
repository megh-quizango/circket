package androidx.compose.foundation.pager;

import java.util.List;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import s9.a;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class DefaultPagerState$Companion$Saver$2 extends t implements c {
    public static final DefaultPagerState$Companion$Saver$2 INSTANCE = new DefaultPagerState$Companion$Saver$2();

    /* JADX INFO: renamed from: androidx.compose.foundation.pager.DefaultPagerState$Companion$Saver$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements a {
        final /* synthetic */ List<Object> $it;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(List<? extends Object> list) {
            super(0);
            this.$it = list;
        }

        @Override // s9.a
        public final Integer invoke() {
            Object obj = this.$it.get(2);
            s.e(obj, "null cannot be cast to non-null type kotlin.Int");
            return (Integer) obj;
        }
    }

    public DefaultPagerState$Companion$Saver$2() {
        super(1);
    }

    @Override // s9.c
    public final DefaultPagerState invoke(List<? extends Object> list) {
        Object obj = list.get(0);
        s.e(obj, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) obj).intValue();
        Object obj2 = list.get(1);
        s.e(obj2, "null cannot be cast to non-null type kotlin.Float");
        return new DefaultPagerState(iIntValue, ((Float) obj2).floatValue(), new AnonymousClass1(list));
    }
}
