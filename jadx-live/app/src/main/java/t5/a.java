package t5;

import kotlin.jvm.internal.s;
import s5.b;
import s5.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements s5.a {
    public a() {
        setLogLevel(c.WARN);
        setAlertLevel(c.NONE);
    }

    @Override // s5.a
    public void addLogListener(b listener) {
        s.g(listener, "listener");
        com.onesignal.debug.internal.logging.b.INSTANCE.addListener(listener);
    }

    @Override // s5.a
    public c getAlertLevel() {
        return com.onesignal.debug.internal.logging.b.getVisualLogLevel();
    }

    @Override // s5.a
    public c getLogLevel() {
        return com.onesignal.debug.internal.logging.b.getLogLevel();
    }

    @Override // s5.a
    public void removeLogListener(b listener) {
        s.g(listener, "listener");
        com.onesignal.debug.internal.logging.b.INSTANCE.removeListener(listener);
    }

    @Override // s5.a
    public void setAlertLevel(c value) {
        s.g(value, "value");
        com.onesignal.debug.internal.logging.b.setVisualLogLevel(value);
    }

    @Override // s5.a
    public void setLogLevel(c value) {
        s.g(value, "value");
        com.onesignal.debug.internal.logging.b.setLogLevel(value);
    }
}
