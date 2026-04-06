package h6;

import c5.f;
import d9.r0;
import e5.b;
import i9.e;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements b {
    private final f _applicationService;
    private final i6.a _capturer;
    private final g6.a _locationManager;
    private final m6.a _prefs;
    private final q5.a _time;

    public a(f _applicationService, g6.a _locationManager, m6.a _prefs, i6.a _capturer, q5.a _time) {
        s.g(_applicationService, "_applicationService");
        s.g(_locationManager, "_locationManager");
        s.g(_prefs, "_prefs");
        s.g(_capturer, "_capturer");
        s.g(_time, "_time");
        this._applicationService = _applicationService;
        this._locationManager = _locationManager;
        this._prefs = _prefs;
        this._capturer = _capturer;
        this._time = _time;
    }

    @Override // e5.b
    public Object backgroundRun(e<? super r0> eVar) {
        this._capturer.captureLastLocation();
        return r0.f1833a;
    }

    @Override // e5.b
    public Long getScheduleBackgroundRunIn() {
        if (!this._locationManager.isShared()) {
            com.onesignal.debug.internal.logging.b.debug$default("LocationController scheduleUpdate not possible, location shared not enabled", null, 2, null);
            return null;
        }
        if (k6.b.INSTANCE.hasLocationPermission(this._applicationService.getAppContext())) {
            return Long.valueOf(600000 - (this._time.getCurrentTimeMillis() - this._prefs.getLastLocationTime()));
        }
        com.onesignal.debug.internal.logging.b.debug$default("LocationController scheduleUpdate not possible, location permission not enabled", null, 2, null);
        return null;
    }
}
