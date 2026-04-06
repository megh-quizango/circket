package androidx.datastore.core;

import ea.r;
import i9.j;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class Message<T> {

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Read<T> extends Message<T> {
        private final State<T> lastState;

        public Read(State<T> state) {
            super(null);
            this.lastState = state;
        }

        @Override // androidx.datastore.core.Message
        public State<T> getLastState() {
            return this.lastState;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Update<T> extends Message<T> {
        private final r ack;
        private final j callerContext;
        private final State<T> lastState;
        private final e transform;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Update(e transform, r ack, State<T> state, j callerContext) {
            super(null);
            s.g(transform, "transform");
            s.g(ack, "ack");
            s.g(callerContext, "callerContext");
            this.transform = transform;
            this.ack = ack;
            this.lastState = state;
            this.callerContext = callerContext;
        }

        public final r getAck() {
            return this.ack;
        }

        public final j getCallerContext() {
            return this.callerContext;
        }

        @Override // androidx.datastore.core.Message
        public State<T> getLastState() {
            return this.lastState;
        }

        public final e getTransform() {
            return this.transform;
        }
    }

    public /* synthetic */ Message(k kVar) {
        this();
    }

    public abstract State<T> getLastState();

    private Message() {
    }
}
