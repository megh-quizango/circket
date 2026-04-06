package com.onesignal.common.threading;

import d9.r0;
import ea.c0;
import ea.f0;
import ea.p0;
import i9.k;
import ja.p;
import k9.j;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b {

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a extends j implements e {
        final /* synthetic */ s9.c $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(s9.c cVar, i9.e<? super a> eVar) {
            super(2, eVar);
            this.$block = cVar;
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            return new a(this.$block, eVar);
        }

        @Override // s9.e
        public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
            return ((a) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            j9.a aVar = j9.a.f2417j;
            int i10 = this.label;
            if (i10 == 0) {
                com.bumptech.glide.d.p0(obj);
                s9.c cVar = this.$block;
                this.label = 1;
                if (cVar.invoke(this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                com.bumptech.glide.d.p0(obj);
            }
            return r0.f1833a;
        }
    }

    /* JADX INFO: renamed from: com.onesignal.common.threading.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C0159b extends t implements s9.a {
        final /* synthetic */ s9.c $block;

        /* JADX INFO: renamed from: com.onesignal.common.threading.b$b$a */
        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        public static final class a extends j implements e {
            final /* synthetic */ s9.c $block;
            int label;

            /* JADX INFO: renamed from: com.onesignal.common.threading.b$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
            public static final class C0160a extends j implements e {
                final /* synthetic */ s9.c $block;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0160a(s9.c cVar, i9.e<? super C0160a> eVar) {
                    super(2, eVar);
                    this.$block = cVar;
                }

                @Override // k9.a
                public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
                    return new C0160a(this.$block, eVar);
                }

                @Override // s9.e
                public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
                    return ((C0160a) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
                }

                @Override // k9.a
                public final Object invokeSuspend(Object obj) {
                    j9.a aVar = j9.a.f2417j;
                    int i10 = this.label;
                    if (i10 == 0) {
                        com.bumptech.glide.d.p0(obj);
                        s9.c cVar = this.$block;
                        this.label = 1;
                        if (cVar.invoke(this) == aVar) {
                            return aVar;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        com.bumptech.glide.d.p0(obj);
                    }
                    return r0.f1833a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(s9.c cVar, i9.e<? super a> eVar) {
                super(2, eVar);
                this.$block = cVar;
            }

            @Override // k9.a
            public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
                return new a(this.$block, eVar);
            }

            @Override // s9.e
            public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
                return ((a) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
            }

            @Override // k9.a
            public final Object invokeSuspend(Object obj) {
                j9.a aVar = j9.a.f2417j;
                int i10 = this.label;
                if (i10 == 0) {
                    com.bumptech.glide.d.p0(obj);
                    la.d dVar = p0.f1961a;
                    fa.d dVar2 = p.f2435a;
                    C0160a c0160a = new C0160a(this.$block, null);
                    this.label = 1;
                    if (f0.j0(dVar2, c0160a, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    com.bumptech.glide.d.p0(obj);
                }
                return r0.f1833a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0159b(s9.c cVar) {
            super(0);
            this.$block = cVar;
        }

        @Override // s9.a
        public /* bridge */ /* synthetic */ Object invoke() throws Throwable {
            m7301invoke();
            return r0.f1833a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m7301invoke() throws Throwable {
            try {
                f0.U(k.f2339j, new a(this.$block, null));
            } catch (Exception e) {
                com.onesignal.debug.internal.logging.b.error("Exception on thread with switch to main", e);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class c extends t implements s9.a {
        final /* synthetic */ s9.c $block;
        final /* synthetic */ s9.a $onComplete;

        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        public static final class a extends j implements e {
            final /* synthetic */ s9.c $block;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(s9.c cVar, i9.e<? super a> eVar) {
                super(2, eVar);
                this.$block = cVar;
            }

            @Override // k9.a
            public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
                return new a(this.$block, eVar);
            }

            @Override // s9.e
            public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
                return ((a) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
            }

            @Override // k9.a
            public final Object invokeSuspend(Object obj) {
                j9.a aVar = j9.a.f2417j;
                int i10 = this.label;
                if (i10 == 0) {
                    com.bumptech.glide.d.p0(obj);
                    s9.c cVar = this.$block;
                    this.label = 1;
                    if (cVar.invoke(this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    com.bumptech.glide.d.p0(obj);
                }
                return r0.f1833a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(s9.a aVar, s9.c cVar) {
            super(0);
            this.$onComplete = aVar;
            this.$block = cVar;
        }

        @Override // s9.a
        public /* bridge */ /* synthetic */ Object invoke() throws Throwable {
            m7302invoke();
            return r0.f1833a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m7302invoke() throws Throwable {
            try {
                f0.U(k.f2339j, new a(this.$block, null));
                s9.a aVar = this.$onComplete;
                if (aVar != null) {
                    aVar.invoke();
                }
            } catch (Exception e) {
                com.onesignal.debug.internal.logging.b.error("Exception on thread", e);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class d extends t implements s9.a {
        final /* synthetic */ s9.c $block;
        final /* synthetic */ String $name;

        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        public static final class a extends j implements e {
            final /* synthetic */ s9.c $block;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(s9.c cVar, i9.e<? super a> eVar) {
                super(2, eVar);
                this.$block = cVar;
            }

            @Override // k9.a
            public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
                return new a(this.$block, eVar);
            }

            @Override // s9.e
            public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
                return ((a) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
            }

            @Override // k9.a
            public final Object invokeSuspend(Object obj) {
                j9.a aVar = j9.a.f2417j;
                int i10 = this.label;
                if (i10 == 0) {
                    com.bumptech.glide.d.p0(obj);
                    s9.c cVar = this.$block;
                    this.label = 1;
                    if (cVar.invoke(this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    com.bumptech.glide.d.p0(obj);
                }
                return r0.f1833a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, s9.c cVar) {
            super(0);
            this.$name = str;
            this.$block = cVar;
        }

        @Override // s9.a
        public /* bridge */ /* synthetic */ Object invoke() throws Throwable {
            m7303invoke();
            return r0.f1833a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m7303invoke() throws Throwable {
            try {
                f0.U(k.f2339j, new a(this.$block, null));
            } catch (Exception e) {
                com.onesignal.debug.internal.logging.b.error("Exception on thread '" + this.$name + '\'', e);
            }
        }
    }

    public static final void suspendifyBlocking(s9.c block) throws Throwable {
        s.g(block, "block");
        f0.U(k.f2339j, new a(block, null));
    }

    public static final void suspendifyOnMain(s9.c block) {
        s.g(block, "block");
        f0.a0(null, 0, new C0159b(block), 31);
    }

    public static final void suspendifyOnThread(int i10, s9.c block) {
        s.g(block, "block");
        suspendifyOnThread(i10, block, (s9.a) null);
    }

    public static /* synthetic */ void suspendifyOnThread$default(int i10, s9.c cVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = -1;
        }
        suspendifyOnThread(i10, cVar);
    }

    public static final void suspendifyOnThread(int i10, s9.c block, s9.a aVar) {
        s.g(block, "block");
        f0.a0(null, i10, new c(aVar, block), 15);
    }

    public static /* synthetic */ void suspendifyOnThread$default(int i10, s9.c cVar, s9.a aVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = -1;
        }
        if ((i11 & 4) != 0) {
            aVar = null;
        }
        suspendifyOnThread(i10, cVar, aVar);
    }

    public static final void suspendifyOnThread(String name, int i10, s9.c block) {
        s.g(name, "name");
        s.g(block, "block");
        f0.a0(name, i10, new d(name, block), 7);
    }

    public static /* synthetic */ void suspendifyOnThread$default(String str, int i10, s9.c cVar, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = -1;
        }
        suspendifyOnThread(str, i10, cVar);
    }
}
