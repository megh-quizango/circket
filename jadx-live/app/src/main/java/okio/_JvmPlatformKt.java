package okio;

import ba.c;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.s;
import s9.a;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class _JvmPlatformKt {
    public static final byte[] asUtf8ToByteArray(String str) {
        s.g(str, "<this>");
        byte[] bytes = str.getBytes(c.f904a);
        s.f(bytes, "getBytes(...)");
        return bytes;
    }

    public static final ReentrantLock newLock() {
        return new ReentrantLock();
    }

    public static final String toUtf8String(byte[] bArr) {
        s.g(bArr, "<this>");
        return new String(bArr, c.f904a);
    }

    public static final <T> T withLock(ReentrantLock reentrantLock, a action) {
        s.g(reentrantLock, "<this>");
        s.g(action, "action");
        reentrantLock.lock();
        try {
            return (T) action.invoke();
        } finally {
            reentrantLock.unlock();
        }
    }
}
