package com.onesignal.session.internal;

import com.bumptech.glide.d;
import d9.r0;
import i9.e;
import k9.j;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class a implements l7.a {
    private final o7.b _outcomeController;

    /* JADX INFO: renamed from: com.onesignal.session.internal.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C0216a extends j implements s9.c {
        final /* synthetic */ String $name;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0216a(String str, e<? super C0216a> eVar) {
            super(1, eVar);
            this.$name = str;
        }

        @Override // k9.a
        public final e<r0> create(e<?> eVar) {
            return a.this.new C0216a(this.$name, eVar);
        }

        @Override // s9.c
        public final Object invoke(e<? super r0> eVar) {
            return ((C0216a) create(eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            j9.a aVar = j9.a.f2417j;
            int i10 = this.label;
            if (i10 == 0) {
                d.p0(obj);
                o7.b bVar = a.this._outcomeController;
                String str = this.$name;
                this.label = 1;
                if (bVar.sendOutcomeEvent(str, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                d.p0(obj);
            }
            return r0.f1833a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class b extends j implements s9.c {
        final /* synthetic */ String $name;
        final /* synthetic */ float $value;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, float f, e<? super b> eVar) {
            super(1, eVar);
            this.$name = str;
            this.$value = f;
        }

        @Override // k9.a
        public final e<r0> create(e<?> eVar) {
            return a.this.new b(this.$name, this.$value, eVar);
        }

        @Override // s9.c
        public final Object invoke(e<? super r0> eVar) {
            return ((b) create(eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            j9.a aVar = j9.a.f2417j;
            int i10 = this.label;
            if (i10 == 0) {
                d.p0(obj);
                o7.b bVar = a.this._outcomeController;
                String str = this.$name;
                float f = this.$value;
                this.label = 1;
                if (bVar.sendOutcomeEventWithValue(str, f, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                d.p0(obj);
            }
            return r0.f1833a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class c extends j implements s9.c {
        final /* synthetic */ String $name;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, e<? super c> eVar) {
            super(1, eVar);
            this.$name = str;
        }

        @Override // k9.a
        public final e<r0> create(e<?> eVar) {
            return a.this.new c(this.$name, eVar);
        }

        @Override // s9.c
        public final Object invoke(e<? super r0> eVar) {
            return ((c) create(eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            j9.a aVar = j9.a.f2417j;
            int i10 = this.label;
            if (i10 == 0) {
                d.p0(obj);
                o7.b bVar = a.this._outcomeController;
                String str = this.$name;
                this.label = 1;
                if (bVar.sendUniqueOutcomeEvent(str, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                d.p0(obj);
            }
            return r0.f1833a;
        }
    }

    public a(o7.b _outcomeController) {
        s.g(_outcomeController, "_outcomeController");
        this._outcomeController = _outcomeController;
    }

    @Override // l7.a
    public void addOutcome(String name) {
        s.g(name, "name");
        com.onesignal.debug.internal.logging.b.log(s5.c.DEBUG, "sendOutcome(name: " + name + ')');
        com.onesignal.common.threading.b.suspendifyOnThread$default(0, new C0216a(name, null), 1, null);
    }

    @Override // l7.a
    public void addOutcomeWithValue(String name, float f) {
        s.g(name, "name");
        com.onesignal.debug.internal.logging.b.log(s5.c.DEBUG, "sendOutcomeWithValue(name: " + name + ", value: " + f + ')');
        com.onesignal.common.threading.b.suspendifyOnThread$default(0, new b(name, f, null), 1, null);
    }

    @Override // l7.a
    public void addUniqueOutcome(String name) {
        s.g(name, "name");
        com.onesignal.debug.internal.logging.b.log(s5.c.DEBUG, "sendUniqueOutcome(name: " + name + ')');
        com.onesignal.common.threading.b.suspendifyOnThread$default(0, new c(name, null), 1, null);
    }
}
