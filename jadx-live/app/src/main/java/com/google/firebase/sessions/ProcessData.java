package com.google.firebase.sessions;

import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;
import ra.p;
import ta.e1;
import ta.u0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class ProcessData {
    public static final Companion Companion = new Companion(null);
    private final int pid;
    private final String uuid;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        private Companion() {
        }

        public final pa.b serializer() {
            return ProcessData$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(k kVar) {
            this();
        }
    }

    public /* synthetic */ ProcessData(int i10, int i11, String str, e1 e1Var) {
        if (3 != (i10 & 3)) {
            u0.e(ProcessData$$serializer.INSTANCE.getDescriptor(), i10, 3);
            throw null;
        }
        this.pid = i11;
        this.uuid = str;
    }

    public static /* synthetic */ ProcessData copy$default(ProcessData processData, int i10, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = processData.pid;
        }
        if ((i11 & 2) != 0) {
            str = processData.uuid;
        }
        return processData.copy(i10, str);
    }

    public static final /* synthetic */ void write$Self$com_google_firebase_firebase_sessions(ProcessData processData, sa.d dVar, p pVar) {
        dVar.encodeIntElement(pVar, 0, processData.pid);
        dVar.encodeStringElement(pVar, 1, processData.uuid);
    }

    public final int component1() {
        return this.pid;
    }

    public final String component2() {
        return this.uuid;
    }

    public final ProcessData copy(int i10, String uuid) {
        s.g(uuid, "uuid");
        return new ProcessData(i10, uuid);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProcessData)) {
            return false;
        }
        ProcessData processData = (ProcessData) obj;
        return this.pid == processData.pid && s.b(this.uuid, processData.uuid);
    }

    public final int getPid() {
        return this.pid;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public int hashCode() {
        return this.uuid.hashCode() + (Integer.hashCode(this.pid) * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ProcessData(pid=");
        sb.append(this.pid);
        sb.append(", uuid=");
        return androidx.compose.foundation.b.n(')', this.uuid, sb);
    }

    public ProcessData(int i10, String uuid) {
        s.g(uuid, "uuid");
        this.pid = i10;
        this.uuid = uuid;
    }
}
