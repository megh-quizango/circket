package s1;

import androidx.compose.material3.internal.CalendarModelKt;
import androidx.work.WorkRequest;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import javax.inject.Provider;
import k1.f;
import t1.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements Provider {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Provider f3169j;

    public d(Provider<w1.a> provider) {
        this.f3169j = provider;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        w1.a aVar = (w1.a) this.f3169j.get();
        e.a aVar2 = new e.a();
        t1.b bVar = new t1.b();
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            throw new NullPointerException("Null flags");
        }
        bVar.c = set;
        bVar.f3643a = Long.valueOf(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
        Long lValueOf = Long.valueOf(CalendarModelKt.MillisecondsIn24Hours);
        bVar.b = lValueOf;
        aVar2.b.put(f.f2449j, bVar.a());
        t1.b bVar2 = new t1.b();
        if (set == null) {
            throw new NullPointerException("Null flags");
        }
        bVar2.c = set;
        bVar2.f3643a = 1000L;
        bVar2.b = lValueOf;
        aVar2.b.put(f.l, bVar2.a());
        t1.b bVar3 = new t1.b();
        if (set == null) {
            throw new NullPointerException("Null flags");
        }
        bVar3.c = set;
        bVar3.f3643a = lValueOf;
        bVar3.b = lValueOf;
        Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(t1.f.k)));
        if (setUnmodifiableSet == null) {
            throw new NullPointerException("Null flags");
        }
        bVar3.c = setUnmodifiableSet;
        aVar2.b.put(f.k, bVar3.a());
        aVar2.f3646a = aVar;
        if (aVar == null) {
            throw new NullPointerException("missing required property: clock");
        }
        if (aVar2.b.keySet().size() < f.values().length) {
            throw new IllegalStateException("Not all priorities have been configured");
        }
        HashMap map = aVar2.b;
        aVar2.b = new HashMap();
        return new t1.a(aVar2.f3646a, map);
    }
}
