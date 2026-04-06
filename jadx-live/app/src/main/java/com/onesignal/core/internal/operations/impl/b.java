package com.onesignal.core.internal.operations.impl;

import d9.r0;
import e9.d0;
import e9.m0;
import ea.c0;
import ea.f0;
import ea.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l0;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements l5.f, p5.b {
    private final com.onesignal.core.internal.config.b _configModelStore;
    private final y7.a _newRecordState;
    private final com.onesignal.core.internal.operations.impl.a _operationModelStore;
    private final q5.a _time;
    private c0 coroutineScope;
    private int enqueueIntoBucket;
    private final Map<String, l5.d> executorsMap;
    private final r initialized;
    private boolean paused;
    private final List<C0172b> queue;
    private final com.onesignal.common.threading.d retryWaiter;
    private final com.onesignal.common.threading.d waiter;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class c extends k9.j implements s9.e {
        int label;

        public c(i9.e<? super c> eVar) {
            super(2, eVar);
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            return b.this.new c(eVar);
        }

        @Override // s9.e
        public final Object invoke(c0 c0Var, i9.e<? super a> eVar) {
            return ((c) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            j9.a aVar = j9.a.f2417j;
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                com.bumptech.glide.d.p0(obj);
                return obj;
            }
            com.bumptech.glide.d.p0(obj);
            com.onesignal.common.threading.d dVar = b.this.retryWaiter;
            this.label = 1;
            Object objWaitForWake = dVar.waitForWake(this);
            return objWaitForWake == aVar ? aVar : objWaitForWake;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class d extends k9.c {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public d(i9.e<? super d> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return b.this.delayForPostCreate(0L, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class e extends k9.j implements s9.c {
        final /* synthetic */ boolean $flush;
        final /* synthetic */ l5.g $operation;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(l5.g gVar, boolean z10, i9.e<? super e> eVar) {
            super(1, eVar);
            this.$operation = gVar;
            this.$flush = z10;
        }

        @Override // k9.a
        public final i9.e<r0> create(i9.e<?> eVar) {
            return b.this.new e(this.$operation, this.$flush, eVar);
        }

        @Override // s9.c
        public final Object invoke(i9.e<? super r0> eVar) {
            return ((e) create(eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            j9.a aVar = j9.a.f2417j;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            com.bumptech.glide.d.p0(obj);
            b bVar = b.this;
            b.internalEnqueue$default(bVar, new C0172b(this.$operation, null, bVar.enqueueIntoBucket, 0, 10, null), this.$flush, true, null, 8, null);
            return r0.f1833a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class f extends k9.c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public f(i9.e<? super f> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return b.this.executeOperations$com_onesignal_core(null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class g extends k9.c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public g(i9.e<? super g> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return b.this.processQueueForever(this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class h extends k9.j implements s9.e {
        int label;

        public h(i9.e<? super h> eVar) {
            super(2, eVar);
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            return b.this.new h(eVar);
        }

        @Override // s9.e
        public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
            return ((h) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            j9.a aVar = j9.a.f2417j;
            int i10 = this.label;
            if (i10 == 0) {
                com.bumptech.glide.d.p0(obj);
                b.this.loadSavedOperations$com_onesignal_core();
                b bVar = b.this;
                this.label = 1;
                if (bVar.processQueueForever(this) == aVar) {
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

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class i extends k9.c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public i(i9.e<? super i> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return b.this.waitForNewOperationAndExecutionInterval(this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class j extends k9.j implements s9.e {
        final /* synthetic */ l0 $wakeMessage;
        Object L$0;
        int label;
        final /* synthetic */ b this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(l0 l0Var, b bVar, i9.e<? super j> eVar) {
            super(2, eVar);
            this.$wakeMessage = l0Var;
            this.this$0 = bVar;
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            return new j(this.$wakeMessage, this.this$0, eVar);
        }

        @Override // s9.e
        public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
            return ((j) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            l0 l0Var;
            j9.a aVar = j9.a.f2417j;
            int i10 = this.label;
            if (i10 == 0) {
                com.bumptech.glide.d.p0(obj);
                l0 l0Var2 = this.$wakeMessage;
                com.onesignal.common.threading.d dVar = this.this$0.waiter;
                this.L$0 = l0Var2;
                this.label = 1;
                Object objWaitForWake = dVar.waitForWake(this);
                if (objWaitForWake == aVar) {
                    return aVar;
                }
                l0Var = l0Var2;
                obj = objWaitForWake;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l0Var = (l0) this.L$0;
                com.bumptech.glide.d.p0(obj);
            }
            l0Var.f2480j = obj;
            return r0.f1833a;
        }
    }

    public b(List<? extends l5.d> executors, com.onesignal.core.internal.operations.impl.a _operationModelStore, com.onesignal.core.internal.config.b _configModelStore, q5.a _time, y7.a _newRecordState) {
        s.g(executors, "executors");
        s.g(_operationModelStore, "_operationModelStore");
        s.g(_configModelStore, "_configModelStore");
        s.g(_time, "_time");
        s.g(_newRecordState, "_newRecordState");
        this._operationModelStore = _operationModelStore;
        this._configModelStore = _configModelStore;
        this._time = _time;
        this._newRecordState = _newRecordState;
        this.queue = new ArrayList();
        this.waiter = new com.onesignal.common.threading.d();
        this.retryWaiter = new com.onesignal.common.threading.d();
        this.coroutineScope = com.bumptech.glide.d.b(f0.L("OpRepo"));
        this.initialized = f0.b();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (l5.d dVar : executors) {
            Iterator<String> it = dVar.getOperations().iterator();
            while (it.hasNext()) {
                linkedHashMap.put(it.next(), dVar);
            }
        }
        this.executorsMap = linkedHashMap;
    }

    private final int getExecuteBucket() {
        int i10 = this.enqueueIntoBucket;
        if (i10 == 0) {
            return 0;
        }
        return i10 - 1;
    }

    private final List<C0172b> getGroupableOperations(C0172b c0172b) throws Exception {
        ArrayList arrayListJ = d0.j(c0172b);
        if (c0172b.getOperation().getGroupComparisonType() != l5.c.NONE) {
            String createComparisonKey = c0172b.getOperation().getGroupComparisonType() == l5.c.CREATE ? c0172b.getOperation().getCreateComparisonKey() : c0172b.getOperation().getModifyComparisonKey();
            for (C0172b c0172b2 : m0.S(this.queue)) {
                String createComparisonKey2 = c0172b.getOperation().getGroupComparisonType() == l5.c.CREATE ? c0172b2.getOperation().getCreateComparisonKey() : c0172b2.getOperation().getModifyComparisonKey();
                if (s.b(createComparisonKey2, "") && s.b(createComparisonKey, "")) {
                    throw new Exception("Both comparison keys can not be blank!");
                }
                if (this._newRecordState.canAccess(c0172b2.getOperation().getApplyToRecordId()) && s.b(createComparisonKey2, createComparisonKey)) {
                    this.queue.remove(c0172b2);
                    arrayListJ.add(c0172b2);
                }
            }
        }
        return arrayListJ;
    }

    private final void internalEnqueue(C0172b c0172b, boolean z10, boolean z11, Integer num) {
        synchronized (this.queue) {
            try {
                List<C0172b> list = this.queue;
                if (list == null || !list.isEmpty()) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        if (s.b(((C0172b) it.next()).getOperation().getId(), c0172b.getOperation().getId())) {
                            com.onesignal.debug.internal.logging.b.debug$default("OperationRepo: internalEnqueue - operation.id: " + c0172b.getOperation().getId() + " already exists in the queue.", null, 2, null);
                            return;
                        }
                    }
                }
                if (num != null) {
                    this.queue.add(num.intValue(), c0172b);
                } else {
                    this.queue.add(c0172b);
                }
                if (z11) {
                    com.onesignal.common.modeling.b.add$default(this._operationModelStore, c0172b.getOperation(), null, 2, null);
                }
                this.waiter.wake(new a(z10, 0L));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ void internalEnqueue$default(b bVar, C0172b c0172b, boolean z10, boolean z11, Integer num, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            num = null;
        }
        bVar.internalEnqueue(c0172b, z10, z11, num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00bb, code lost:
    
        if (r2.waitForNewOperationAndExecutionInterval(r0) == r1) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0069 A[PHI: r2
  0x0069: PHI (r2v4 com.onesignal.core.internal.operations.impl.b) = 
  (r2v2 com.onesignal.core.internal.operations.impl.b)
  (r2v3 com.onesignal.core.internal.operations.impl.b)
  (r2v5 com.onesignal.core.internal.operations.impl.b)
  (r2v11 com.onesignal.core.internal.operations.impl.b)
 binds: [B:24:0x0064, B:35:0x00b0, B:40:0x00be, B:17:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00b0 -> B:25:0x0069). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00bb -> B:40:0x00be). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object processQueueForever(i9.e<? super d9.r0> r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof com.onesignal.core.internal.operations.impl.b.g
            if (r0 == 0) goto L13
            r0 = r11
            com.onesignal.core.internal.operations.impl.b$g r0 = (com.onesignal.core.internal.operations.impl.b.g) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.onesignal.core.internal.operations.impl.b$g r0 = new com.onesignal.core.internal.operations.impl.b$g
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.result
            j9.a r1 = j9.a.f2417j
            int r2 = r0.label
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L55
            if (r2 == r6) goto L4d
            if (r2 == r5) goto L45
            if (r2 == r4) goto L3d
            if (r2 != r3) goto L35
            java.lang.Object r2 = r0.L$0
            com.onesignal.core.internal.operations.impl.b r2 = (com.onesignal.core.internal.operations.impl.b) r2
            com.bumptech.glide.d.p0(r11)
            goto Lbe
        L35:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L3d:
            java.lang.Object r2 = r0.L$0
            com.onesignal.core.internal.operations.impl.b r2 = (com.onesignal.core.internal.operations.impl.b) r2
            com.bumptech.glide.d.p0(r11)
            goto L69
        L45:
            java.lang.Object r2 = r0.L$0
            com.onesignal.core.internal.operations.impl.b r2 = (com.onesignal.core.internal.operations.impl.b) r2
            com.bumptech.glide.d.p0(r11)
            goto L9c
        L4d:
            java.lang.Object r2 = r0.L$0
            com.onesignal.core.internal.operations.impl.b r2 = (com.onesignal.core.internal.operations.impl.b) r2
            com.bumptech.glide.d.p0(r11)
            goto L64
        L55:
            com.bumptech.glide.d.p0(r11)
            r0.L$0 = r10
            r0.label = r6
            java.lang.Object r11 = r10.waitForNewOperationAndExecutionInterval(r0)
            if (r11 != r1) goto L63
            goto Lbd
        L63:
            r2 = r10
        L64:
            int r11 = r2.enqueueIntoBucket
            int r11 = r11 + r6
            r2.enqueueIntoBucket = r11
        L69:
            boolean r11 = r2.paused
            r7 = 0
            if (r11 == 0) goto L76
            java.lang.String r11 = "OperationRepo is paused"
            com.onesignal.debug.internal.logging.b.debug$default(r11, r7, r5, r7)
            d9.r0 r11 = d9.r0.f1833a
            return r11
        L76:
            int r11 = r2.getExecuteBucket()
            java.util.List r11 = r2.getNextOps$com_onesignal_core(r11)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "processQueueForever:ops:\n"
            r8.<init>(r9)
            r8.append(r11)
            java.lang.String r8 = r8.toString()
            com.onesignal.debug.internal.logging.b.debug$default(r8, r7, r5, r7)
            if (r11 == 0) goto Lb3
            r0.L$0 = r2
            r0.label = r5
            java.lang.Object r11 = r2.executeOperations$com_onesignal_core(r11, r0)
            if (r11 != r1) goto L9c
            goto Lbd
        L9c:
            com.onesignal.core.internal.config.b r11 = r2._configModelStore
            com.onesignal.common.modeling.i r11 = r11.getModel()
            com.onesignal.core.internal.config.a r11 = (com.onesignal.core.internal.config.a) r11
            long r7 = r11.getOpRepoPostWakeDelay()
            r0.L$0 = r2
            r0.label = r4
            java.lang.Object r11 = ea.f0.o(r7, r0)
            if (r11 != r1) goto L69
            goto Lbd
        Lb3:
            r0.L$0 = r2
            r0.label = r3
            java.lang.Object r11 = r2.waitForNewOperationAndExecutionInterval(r0)
            if (r11 != r1) goto Lbe
        Lbd:
            return r1
        Lbe:
            int r11 = r2.enqueueIntoBucket
            int r11 = r11 + r6
            r2.enqueueIntoBucket = r11
            goto L69
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.core.internal.operations.impl.b.processQueueForever(i9.e):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009a, code lost:
    
        if (r11 == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x009a -> B:26:0x009d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object waitForNewOperationAndExecutionInterval(i9.e<? super d9.r0> r11) throws java.lang.Throwable {
        /*
            r10 = this;
            boolean r0 = r11 instanceof com.onesignal.core.internal.operations.impl.b.i
            if (r0 == 0) goto L13
            r0 = r11
            com.onesignal.core.internal.operations.impl.b$i r0 = (com.onesignal.core.internal.operations.impl.b.i) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.onesignal.core.internal.operations.impl.b$i r0 = new com.onesignal.core.internal.operations.impl.b$i
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.result
            j9.a r1 = j9.a.f2417j
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4a
            if (r2 == r4) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r2 = r0.L$1
            kotlin.jvm.internal.l0 r2 = (kotlin.jvm.internal.l0) r2
            java.lang.Object r4 = r0.L$0
            com.onesignal.core.internal.operations.impl.b r4 = (com.onesignal.core.internal.operations.impl.b) r4
            com.bumptech.glide.d.p0(r11)
            goto L9d
        L32:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L3a:
            java.lang.Object r2 = r0.L$2
            kotlin.jvm.internal.l0 r2 = (kotlin.jvm.internal.l0) r2
            java.lang.Object r4 = r0.L$1
            kotlin.jvm.internal.l0 r4 = (kotlin.jvm.internal.l0) r4
            java.lang.Object r5 = r0.L$0
            com.onesignal.core.internal.operations.impl.b r5 = (com.onesignal.core.internal.operations.impl.b) r5
            com.bumptech.glide.d.p0(r11)
            goto L65
        L4a:
            com.bumptech.glide.d.p0(r11)
            kotlin.jvm.internal.l0 r2 = new kotlin.jvm.internal.l0
            r2.<init>()
            com.onesignal.common.threading.d r11 = r10.waiter
            r0.L$0 = r10
            r0.L$1 = r2
            r0.L$2 = r2
            r0.label = r4
            java.lang.Object r11 = r11.waitForWake(r0)
            if (r11 != r1) goto L63
            goto L9c
        L63:
            r5 = r10
            r4 = r2
        L65:
            r2.f2480j = r11
            com.onesignal.core.internal.config.b r11 = r5._configModelStore
            com.onesignal.common.modeling.i r11 = r11.getModel()
            com.onesignal.core.internal.config.a r11 = (com.onesignal.core.internal.config.a) r11
            long r6 = r11.getOpRepoExecutionInterval()
            java.lang.Object r11 = r4.f2480j
            com.onesignal.core.internal.operations.impl.b$a r11 = (com.onesignal.core.internal.operations.impl.b.a) r11
            long r8 = r11.getPreviousWaitedTime()
            long r6 = r6 - r8
            r2 = r4
            r4 = r5
        L7e:
            java.lang.Object r11 = r2.f2480j
            com.onesignal.core.internal.operations.impl.b$a r11 = (com.onesignal.core.internal.operations.impl.b.a) r11
            boolean r11 = r11.getForce()
            if (r11 != 0) goto Lad
            com.onesignal.core.internal.operations.impl.b$j r11 = new com.onesignal.core.internal.operations.impl.b$j
            r5 = 0
            r11.<init>(r2, r4, r5)
            r0.L$0 = r4
            r0.L$1 = r2
            r0.L$2 = r5
            r0.label = r3
            java.lang.Object r11 = com.bumptech.glide.d.x0(r6, r11, r0)
            if (r11 != r1) goto L9d
        L9c:
            return r1
        L9d:
            if (r11 != 0) goto La0
            goto Lad
        La0:
            com.onesignal.core.internal.config.b r11 = r4._configModelStore
            com.onesignal.common.modeling.i r11 = r11.getModel()
            com.onesignal.core.internal.config.a r11 = (com.onesignal.core.internal.config.a) r11
            long r6 = r11.getOpRepoExecutionInterval()
            goto L7e
        Lad:
            d9.r0 r11 = d9.r0.f1833a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.core.internal.operations.impl.b.waitForNewOperationAndExecutionInterval(i9.e):java.lang.Object");
    }

    @Override // l5.f
    public Object awaitInitialized(i9.e<? super r0> eVar) {
        Object objA0 = ((ea.s) this.initialized).a0(eVar);
        return objA0 == j9.a.f2417j ? objA0 : r0.f1833a;
    }

    @Override // l5.f
    public <T extends l5.g> boolean containsInstanceOf(z9.c type) {
        boolean z10;
        s.g(type, "type");
        synchronized (this.queue) {
            try {
                List<C0172b> list = this.queue;
                z10 = false;
                if (list == null || !list.isEmpty()) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (((kotlin.jvm.internal.j) type).d(((C0172b) it.next()).getOperation())) {
                            z10 = true;
                            break;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    public final Object delayBeforeNextExecution(int i10, Integer num, i9.e<? super r0> eVar) throws Throwable {
        com.onesignal.debug.internal.logging.b.debug$default("retryAfterSeconds: " + num, null, 2, null);
        long jMax = Math.max(((com.onesignal.core.internal.config.a) this._configModelStore.getModel()).getOpRepoDefaultFailRetryBackoff() * ((long) i10), (num != null ? num.intValue() : 0L) * ((long) 1000));
        r0 r0Var = r0.f1833a;
        if (jMax < 1) {
            return r0Var;
        }
        com.onesignal.debug.internal.logging.b.error$default("Operations being delay for: " + jMax + " ms", null, 2, null);
        Object objX0 = com.bumptech.glide.d.x0(jMax, new c(null), eVar);
        return objX0 == j9.a.f2417j ? objX0 : r0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object delayForPostCreate(long r5, i9.e<? super d9.r0> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.onesignal.core.internal.operations.impl.b.d
            if (r0 == 0) goto L13
            r0 = r7
            com.onesignal.core.internal.operations.impl.b$d r0 = (com.onesignal.core.internal.operations.impl.b.d) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.onesignal.core.internal.operations.impl.b$d r0 = new com.onesignal.core.internal.operations.impl.b$d
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            j9.a r1 = j9.a.f2417j
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            long r5 = r0.J$0
            java.lang.Object r0 = r0.L$0
            com.onesignal.core.internal.operations.impl.b r0 = (com.onesignal.core.internal.operations.impl.b) r0
            com.bumptech.glide.d.p0(r7)
            goto L46
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            com.bumptech.glide.d.p0(r7)
            r0.L$0 = r4
            r0.J$0 = r5
            r0.label = r3
            java.lang.Object r7 = ea.f0.o(r5, r0)
            if (r7 != r1) goto L45
            return r1
        L45:
            r0 = r4
        L46:
            java.util.List<com.onesignal.core.internal.operations.impl.b$b> r7 = r0.queue
            monitor-enter(r7)
            java.util.List<com.onesignal.core.internal.operations.impl.b$b> r1 = r0.queue     // Catch: java.lang.Throwable -> L5d
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L5d
            if (r1 != 0) goto L5f
            com.onesignal.common.threading.d r0 = r0.waiter     // Catch: java.lang.Throwable -> L5d
            com.onesignal.core.internal.operations.impl.b$a r1 = new com.onesignal.core.internal.operations.impl.b$a     // Catch: java.lang.Throwable -> L5d
            r2 = 0
            r1.<init>(r2, r5)     // Catch: java.lang.Throwable -> L5d
            r0.wake(r1)     // Catch: java.lang.Throwable -> L5d
            goto L5f
        L5d:
            r5 = move-exception
            goto L63
        L5f:
            monitor-exit(r7)
            d9.r0 r5 = d9.r0.f1833a
            return r5
        L63:
            monitor-exit(r7)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.core.internal.operations.impl.b.delayForPostCreate(long, i9.e):java.lang.Object");
    }

    @Override // l5.f
    public void enqueue(l5.g operation, boolean z10) {
        s.g(operation, "operation");
        com.onesignal.debug.internal.logging.b.log(s5.c.DEBUG, "OperationRepo.enqueue(operation: " + operation + ", flush: " + z10 + ')');
        String string = UUID.randomUUID().toString();
        s.f(string, "toString(...)");
        operation.setId(string);
        com.onesignal.common.threading.a.INSTANCE.execute(new e(operation, z10, null));
    }

    @Override // l5.f
    public Object enqueueAndWait(l5.g gVar, boolean z10, i9.e<? super Boolean> eVar) {
        com.onesignal.debug.internal.logging.b.log(s5.c.DEBUG, "OperationRepo.enqueueAndWait(operation: " + gVar + ", force: " + z10 + ')');
        String string = UUID.randomUUID().toString();
        s.f(string, "toString(...)");
        gVar.setId(string);
        com.onesignal.common.threading.d dVar = new com.onesignal.common.threading.d();
        internalEnqueue$default(this, new C0172b(gVar, dVar, this.enqueueIntoBucket, 0, 8, null), z10, true, null, 8, null);
        return dVar.waitForWake(eVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:165:0x037d, code lost:
    
        if (r0 == r5) goto L166;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0200 A[Catch: all -> 0x0116, TryCatch #3 {all -> 0x0116, blocks: (B:44:0x00da, B:46:0x00fa, B:47:0x00fe, B:49:0x0104, B:52:0x0119, B:53:0x011b, B:61:0x013c, B:62:0x013d, B:63:0x014b, B:65:0x0151, B:66:0x015d, B:67:0x015e, B:68:0x015f, B:69:0x0171, B:143:0x02e5, B:145:0x02eb, B:146:0x02ed, B:154:0x0342, B:156:0x0344, B:157:0x0345, B:158:0x0346, B:71:0x0176, B:72:0x018e, B:80:0x01ab, B:82:0x01ae, B:83:0x01af, B:84:0x01b0, B:85:0x01c6, B:96:0x01fb, B:98:0x01fe, B:99:0x01ff, B:100:0x0200, B:102:0x0213, B:103:0x0218, B:104:0x021a, B:119:0x0258, B:121:0x025b, B:122:0x025c, B:123:0x025d, B:124:0x0275, B:126:0x027b, B:127:0x028f, B:128:0x0293, B:130:0x0299, B:132:0x02a5, B:133:0x02ab, B:134:0x02af, B:136:0x02b5, B:137:0x02c9, B:138:0x02cd, B:140:0x02d3, B:142:0x02df, B:147:0x02ee, B:148:0x02fa, B:150:0x0300, B:86:0x01c7, B:87:0x01cf, B:89:0x01d5, B:91:0x01eb, B:94:0x01f4, B:73:0x018f, B:74:0x0197, B:76:0x019d, B:54:0x011c, B:55:0x0122, B:57:0x0128, B:105:0x021b, B:106:0x0224, B:108:0x022a, B:110:0x0237, B:114:0x023e, B:115:0x0246, B:117:0x024c), top: B:186:0x00da, inners: #1, #2, #4, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x025d A[Catch: all -> 0x0116, TryCatch #3 {all -> 0x0116, blocks: (B:44:0x00da, B:46:0x00fa, B:47:0x00fe, B:49:0x0104, B:52:0x0119, B:53:0x011b, B:61:0x013c, B:62:0x013d, B:63:0x014b, B:65:0x0151, B:66:0x015d, B:67:0x015e, B:68:0x015f, B:69:0x0171, B:143:0x02e5, B:145:0x02eb, B:146:0x02ed, B:154:0x0342, B:156:0x0344, B:157:0x0345, B:158:0x0346, B:71:0x0176, B:72:0x018e, B:80:0x01ab, B:82:0x01ae, B:83:0x01af, B:84:0x01b0, B:85:0x01c6, B:96:0x01fb, B:98:0x01fe, B:99:0x01ff, B:100:0x0200, B:102:0x0213, B:103:0x0218, B:104:0x021a, B:119:0x0258, B:121:0x025b, B:122:0x025c, B:123:0x025d, B:124:0x0275, B:126:0x027b, B:127:0x028f, B:128:0x0293, B:130:0x0299, B:132:0x02a5, B:133:0x02ab, B:134:0x02af, B:136:0x02b5, B:137:0x02c9, B:138:0x02cd, B:140:0x02d3, B:142:0x02df, B:147:0x02ee, B:148:0x02fa, B:150:0x0300, B:86:0x01c7, B:87:0x01cf, B:89:0x01d5, B:91:0x01eb, B:94:0x01f4, B:73:0x018f, B:74:0x0197, B:76:0x019d, B:54:0x011c, B:55:0x0122, B:57:0x0128, B:105:0x021b, B:106:0x0224, B:108:0x022a, B:110:0x0237, B:114:0x023e, B:115:0x0246, B:117:0x024c), top: B:186:0x00da, inners: #1, #2, #4, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02ab A[Catch: all -> 0x0116, TryCatch #3 {all -> 0x0116, blocks: (B:44:0x00da, B:46:0x00fa, B:47:0x00fe, B:49:0x0104, B:52:0x0119, B:53:0x011b, B:61:0x013c, B:62:0x013d, B:63:0x014b, B:65:0x0151, B:66:0x015d, B:67:0x015e, B:68:0x015f, B:69:0x0171, B:143:0x02e5, B:145:0x02eb, B:146:0x02ed, B:154:0x0342, B:156:0x0344, B:157:0x0345, B:158:0x0346, B:71:0x0176, B:72:0x018e, B:80:0x01ab, B:82:0x01ae, B:83:0x01af, B:84:0x01b0, B:85:0x01c6, B:96:0x01fb, B:98:0x01fe, B:99:0x01ff, B:100:0x0200, B:102:0x0213, B:103:0x0218, B:104:0x021a, B:119:0x0258, B:121:0x025b, B:122:0x025c, B:123:0x025d, B:124:0x0275, B:126:0x027b, B:127:0x028f, B:128:0x0293, B:130:0x0299, B:132:0x02a5, B:133:0x02ab, B:134:0x02af, B:136:0x02b5, B:137:0x02c9, B:138:0x02cd, B:140:0x02d3, B:142:0x02df, B:147:0x02ee, B:148:0x02fa, B:150:0x0300, B:86:0x01c7, B:87:0x01cf, B:89:0x01d5, B:91:0x01eb, B:94:0x01f4, B:73:0x018f, B:74:0x0197, B:76:0x019d, B:54:0x011c, B:55:0x0122, B:57:0x0128, B:105:0x021b, B:106:0x0224, B:108:0x022a, B:110:0x0237, B:114:0x023e, B:115:0x0246, B:117:0x024c), top: B:186:0x00da, inners: #1, #2, #4, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02eb A[Catch: all -> 0x0116, TryCatch #3 {all -> 0x0116, blocks: (B:44:0x00da, B:46:0x00fa, B:47:0x00fe, B:49:0x0104, B:52:0x0119, B:53:0x011b, B:61:0x013c, B:62:0x013d, B:63:0x014b, B:65:0x0151, B:66:0x015d, B:67:0x015e, B:68:0x015f, B:69:0x0171, B:143:0x02e5, B:145:0x02eb, B:146:0x02ed, B:154:0x0342, B:156:0x0344, B:157:0x0345, B:158:0x0346, B:71:0x0176, B:72:0x018e, B:80:0x01ab, B:82:0x01ae, B:83:0x01af, B:84:0x01b0, B:85:0x01c6, B:96:0x01fb, B:98:0x01fe, B:99:0x01ff, B:100:0x0200, B:102:0x0213, B:103:0x0218, B:104:0x021a, B:119:0x0258, B:121:0x025b, B:122:0x025c, B:123:0x025d, B:124:0x0275, B:126:0x027b, B:127:0x028f, B:128:0x0293, B:130:0x0299, B:132:0x02a5, B:133:0x02ab, B:134:0x02af, B:136:0x02b5, B:137:0x02c9, B:138:0x02cd, B:140:0x02d3, B:142:0x02df, B:147:0x02ee, B:148:0x02fa, B:150:0x0300, B:86:0x01c7, B:87:0x01cf, B:89:0x01d5, B:91:0x01eb, B:94:0x01f4, B:73:0x018f, B:74:0x0197, B:76:0x019d, B:54:0x011c, B:55:0x0122, B:57:0x0128, B:105:0x021b, B:106:0x0224, B:108:0x022a, B:110:0x0237, B:114:0x023e, B:115:0x0246, B:117:0x024c), top: B:186:0x00da, inners: #1, #2, #4, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0364 A[Catch: all -> 0x003f, TRY_LEAVE, TryCatch #9 {all -> 0x003f, blocks: (B:14:0x003a, B:162:0x035e, B:164:0x0364), top: B:198:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x03b7 A[LOOP:0: B:170:0x03b1->B:172:0x03b7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00fa A[Catch: all -> 0x0116, TryCatch #3 {all -> 0x0116, blocks: (B:44:0x00da, B:46:0x00fa, B:47:0x00fe, B:49:0x0104, B:52:0x0119, B:53:0x011b, B:61:0x013c, B:62:0x013d, B:63:0x014b, B:65:0x0151, B:66:0x015d, B:67:0x015e, B:68:0x015f, B:69:0x0171, B:143:0x02e5, B:145:0x02eb, B:146:0x02ed, B:154:0x0342, B:156:0x0344, B:157:0x0345, B:158:0x0346, B:71:0x0176, B:72:0x018e, B:80:0x01ab, B:82:0x01ae, B:83:0x01af, B:84:0x01b0, B:85:0x01c6, B:96:0x01fb, B:98:0x01fe, B:99:0x01ff, B:100:0x0200, B:102:0x0213, B:103:0x0218, B:104:0x021a, B:119:0x0258, B:121:0x025b, B:122:0x025c, B:123:0x025d, B:124:0x0275, B:126:0x027b, B:127:0x028f, B:128:0x0293, B:130:0x0299, B:132:0x02a5, B:133:0x02ab, B:134:0x02af, B:136:0x02b5, B:137:0x02c9, B:138:0x02cd, B:140:0x02d3, B:142:0x02df, B:147:0x02ee, B:148:0x02fa, B:150:0x0300, B:86:0x01c7, B:87:0x01cf, B:89:0x01d5, B:91:0x01eb, B:94:0x01f4, B:73:0x018f, B:74:0x0197, B:76:0x019d, B:54:0x011c, B:55:0x0122, B:57:0x0128, B:105:0x021b, B:106:0x0224, B:108:0x022a, B:110:0x0237, B:114:0x023e, B:115:0x0246, B:117:0x024c), top: B:186:0x00da, inners: #1, #2, #4, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0174 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0176 A[Catch: all -> 0x0116, TryCatch #3 {all -> 0x0116, blocks: (B:44:0x00da, B:46:0x00fa, B:47:0x00fe, B:49:0x0104, B:52:0x0119, B:53:0x011b, B:61:0x013c, B:62:0x013d, B:63:0x014b, B:65:0x0151, B:66:0x015d, B:67:0x015e, B:68:0x015f, B:69:0x0171, B:143:0x02e5, B:145:0x02eb, B:146:0x02ed, B:154:0x0342, B:156:0x0344, B:157:0x0345, B:158:0x0346, B:71:0x0176, B:72:0x018e, B:80:0x01ab, B:82:0x01ae, B:83:0x01af, B:84:0x01b0, B:85:0x01c6, B:96:0x01fb, B:98:0x01fe, B:99:0x01ff, B:100:0x0200, B:102:0x0213, B:103:0x0218, B:104:0x021a, B:119:0x0258, B:121:0x025b, B:122:0x025c, B:123:0x025d, B:124:0x0275, B:126:0x027b, B:127:0x028f, B:128:0x0293, B:130:0x0299, B:132:0x02a5, B:133:0x02ab, B:134:0x02af, B:136:0x02b5, B:137:0x02c9, B:138:0x02cd, B:140:0x02d3, B:142:0x02df, B:147:0x02ee, B:148:0x02fa, B:150:0x0300, B:86:0x01c7, B:87:0x01cf, B:89:0x01d5, B:91:0x01eb, B:94:0x01f4, B:73:0x018f, B:74:0x0197, B:76:0x019d, B:54:0x011c, B:55:0x0122, B:57:0x0128, B:105:0x021b, B:106:0x0224, B:108:0x022a, B:110:0x0237, B:114:0x023e, B:115:0x0246, B:117:0x024c), top: B:186:0x00da, inners: #1, #2, #4, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01b0 A[Catch: all -> 0x0116, TryCatch #3 {all -> 0x0116, blocks: (B:44:0x00da, B:46:0x00fa, B:47:0x00fe, B:49:0x0104, B:52:0x0119, B:53:0x011b, B:61:0x013c, B:62:0x013d, B:63:0x014b, B:65:0x0151, B:66:0x015d, B:67:0x015e, B:68:0x015f, B:69:0x0171, B:143:0x02e5, B:145:0x02eb, B:146:0x02ed, B:154:0x0342, B:156:0x0344, B:157:0x0345, B:158:0x0346, B:71:0x0176, B:72:0x018e, B:80:0x01ab, B:82:0x01ae, B:83:0x01af, B:84:0x01b0, B:85:0x01c6, B:96:0x01fb, B:98:0x01fe, B:99:0x01ff, B:100:0x0200, B:102:0x0213, B:103:0x0218, B:104:0x021a, B:119:0x0258, B:121:0x025b, B:122:0x025c, B:123:0x025d, B:124:0x0275, B:126:0x027b, B:127:0x028f, B:128:0x0293, B:130:0x0299, B:132:0x02a5, B:133:0x02ab, B:134:0x02af, B:136:0x02b5, B:137:0x02c9, B:138:0x02cd, B:140:0x02d3, B:142:0x02df, B:147:0x02ee, B:148:0x02fa, B:150:0x0300, B:86:0x01c7, B:87:0x01cf, B:89:0x01d5, B:91:0x01eb, B:94:0x01f4, B:73:0x018f, B:74:0x0197, B:76:0x019d, B:54:0x011c, B:55:0x0122, B:57:0x0128, B:105:0x021b, B:106:0x0224, B:108:0x022a, B:110:0x0237, B:114:0x023e, B:115:0x0246, B:117:0x024c), top: B:186:0x00da, inners: #1, #2, #4, #5, #6 }] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.onesignal.core.internal.operations.impl.b] */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object executeOperations$com_onesignal_core(java.util.List<com.onesignal.core.internal.operations.impl.b.C0172b> r24, i9.e<? super d9.r0> r25) {
        /*
            Method dump skipped, instruction units count: 1020
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.core.internal.operations.impl.b.executeOperations$com_onesignal_core(java.util.List, i9.e):java.lang.Object");
    }

    @Override // l5.f
    public void forceExecuteOperations() {
        int i10 = 2;
        k kVar = null;
        long j10 = 0;
        this.retryWaiter.wake(new a(true, j10, i10, kVar));
        this.waiter.wake(new a(false, j10, i10, kVar));
    }

    public final List<C0172b> getNextOps$com_onesignal_core(int i10) {
        List<C0172b> groupableOperations;
        Object next;
        synchronized (this.queue) {
            try {
                Iterator<T> it = this.queue.iterator();
                while (true) {
                    groupableOperations = null;
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    C0172b c0172b = (C0172b) next;
                    if (c0172b.getOperation().getCanStartExecute() && this._newRecordState.canAccess(c0172b.getOperation().getApplyToRecordId()) && c0172b.getBucket() <= i10) {
                        break;
                    }
                }
                C0172b c0172b2 = (C0172b) next;
                if (c0172b2 != null) {
                    this.queue.remove(c0172b2);
                    groupableOperations = getGroupableOperations(c0172b2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return groupableOperations;
    }

    public final List<C0172b> getQueue$com_onesignal_core() {
        return this.queue;
    }

    public final void loadSavedOperations$com_onesignal_core() {
        this._operationModelStore.loadOperations();
        Iterator it = m0.M(this._operationModelStore.list()).iterator();
        while (it.hasNext()) {
            internalEnqueue(new C0172b((l5.g) it.next(), null, this.enqueueIntoBucket, 0, 10, null), false, false, 0);
        }
        ((ea.s) this.initialized).N(r0.f1833a);
    }

    @Override // p5.b
    public void start() {
        this.paused = false;
        f0.J(this.coroutineScope, null, new h(null), 3);
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a {
        private final boolean force;
        private final long previousWaitedTime;

        public a(boolean z10, long j10) {
            this.force = z10;
            this.previousWaitedTime = j10;
        }

        public final boolean getForce() {
            return this.force;
        }

        public final long getPreviousWaitedTime() {
            return this.previousWaitedTime;
        }

        public /* synthetic */ a(boolean z10, long j10, int i10, k kVar) {
            this(z10, (i10 & 2) != 0 ? 0L : j10);
        }
    }

    /* JADX INFO: renamed from: com.onesignal.core.internal.operations.impl.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C0172b {
        private final int bucket;
        private final l5.g operation;
        private int retries;
        private final com.onesignal.common.threading.d waiter;

        public C0172b(l5.g operation, com.onesignal.common.threading.d dVar, int i10, int i11) {
            s.g(operation, "operation");
            this.operation = operation;
            this.waiter = dVar;
            this.bucket = i10;
            this.retries = i11;
        }

        public final int getBucket() {
            return this.bucket;
        }

        public final l5.g getOperation() {
            return this.operation;
        }

        public final int getRetries() {
            return this.retries;
        }

        public final com.onesignal.common.threading.d getWaiter() {
            return this.waiter;
        }

        public final void setRetries(int i10) {
            this.retries = i10;
        }

        public String toString() {
            return "bucket:" + this.bucket + ", retries:" + this.retries + ", operation:" + this.operation + '\n';
        }

        public /* synthetic */ C0172b(l5.g gVar, com.onesignal.common.threading.d dVar, int i10, int i11, int i12, k kVar) {
            this(gVar, (i12 & 2) != 0 ? null : dVar, i10, (i12 & 8) != 0 ? 0 : i11);
        }
    }
}
