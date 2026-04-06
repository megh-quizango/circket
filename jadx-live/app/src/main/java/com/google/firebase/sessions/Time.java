package com.google.firebase.sessions;

import ea.f0;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;
import ra.p;
import ta.e1;
import ta.u0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class Time {
    public static final Companion Companion = new Companion(null);
    private final long ms;
    private final long seconds;
    private final long us;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        private Companion() {
        }

        public final pa.b serializer() {
            return Time$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(k kVar) {
            this();
        }
    }

    public /* synthetic */ Time(int i10, long j10, long j11, long j12, e1 e1Var) {
        if (1 != (i10 & 1)) {
            u0.e(Time$$serializer.INSTANCE.getDescriptor(), i10, 1);
            throw null;
        }
        this.ms = j10;
        this.us = (i10 & 2) == 0 ? ((long) 1000) * j10 : j11;
        if ((i10 & 4) == 0) {
            this.seconds = j10 / ((long) 1000);
        } else {
            this.seconds = j12;
        }
    }

    public static /* synthetic */ Time copy$default(Time time, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = time.ms;
        }
        return time.copy(j10);
    }

    public static final /* synthetic */ void write$Self$com_google_firebase_firebase_sessions(Time time, sa.d dVar, p pVar) {
        dVar.encodeLongElement(pVar, 0, time.ms);
        if (dVar.shouldEncodeElementDefault(pVar, 1) || time.us != time.ms * ((long) 1000)) {
            dVar.encodeLongElement(pVar, 1, time.us);
        }
        if (!dVar.shouldEncodeElementDefault(pVar, 2) && time.seconds == time.ms / ((long) 1000)) {
            return;
        }
        dVar.encodeLongElement(pVar, 2, time.seconds);
    }

    public final long component1() {
        return this.ms;
    }

    public final Time copy(long j10) {
        return new Time(j10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Time) && this.ms == ((Time) obj).ms;
    }

    public final long getMs() {
        return this.ms;
    }

    public final long getSeconds() {
        return this.seconds;
    }

    public final long getUs() {
        return this.us;
    }

    public int hashCode() {
        return Long.hashCode(this.ms);
    }

    /* JADX INFO: renamed from: minus-5sfh64U, reason: not valid java name */
    public final long m7295minus5sfh64U(Time time) {
        s.g(time, "time");
        ca.a aVar = ca.b.k;
        return f0.e0(this.ms - time.ms, ca.d.l);
    }

    public String toString() {
        return "Time(ms=" + this.ms + ')';
    }

    public Time(long j10) {
        this.ms = j10;
        long j11 = 1000;
        this.us = j10 * j11;
        this.seconds = j10 / j11;
    }
}
