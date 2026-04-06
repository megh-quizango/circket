package n6;

import kotlin.jvm.internal.s;
import o5.b;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements m6.a {
    private final b _prefs;

    public a(b _prefs) {
        s.g(_prefs, "_prefs");
        this._prefs = _prefs;
    }

    @Override // m6.a
    public long getLastLocationTime() {
        Long l = this._prefs.getLong("OneSignal", "OS_LAST_LOCATION_TIME", -600000L);
        s.d(l);
        return l.longValue();
    }

    @Override // m6.a
    public void setLastLocationTime(long j10) {
        this._prefs.saveLong("OneSignal", "OS_LAST_LOCATION_TIME", Long.valueOf(j10));
    }
}
