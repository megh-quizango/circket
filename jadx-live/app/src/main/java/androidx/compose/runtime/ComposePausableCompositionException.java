package androidx.compose.runtime;

import aa.t;
import androidx.collection.IntList;
import androidx.collection.ObjectList;
import ba.r;
import d9.r0;
import e9.m0;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import kotlin.jvm.internal.p0;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class ComposePausableCompositionException extends Exception {
    private final ObjectList<Object> instances;
    private final int lastOperation;
    private final IntList operations;
    private final ObjectList<Object> reused;

    /* JADX INFO: renamed from: androidx.compose.runtime.ComposePausableCompositionException$operationsSequence$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @k9.e(c = "androidx.compose.runtime.ComposePausableCompositionException$operationsSequence$1", f = "PausableComposition.kt", l = {554}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends k9.i implements s9.e {
        int I$0;
        int I$1;
        int I$2;
        private /* synthetic */ Object L$0;
        int label;

        public AnonymousClass1(i9.e<? super AnonymousClass1> eVar) {
            super(2, eVar);
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            AnonymousClass1 anonymousClass1 = ComposePausableCompositionException.this.new AnonymousClass1(eVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // s9.e
        public final Object invoke(aa.j jVar, i9.e<? super r0> eVar) {
            return ((AnonymousClass1) create(jVar, eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            aa.j jVar;
            int i10;
            int i11;
            int i12;
            String strH;
            int i13;
            int i14;
            j9.a aVar = j9.a.f2417j;
            int i15 = this.label;
            if (i15 == 0) {
                com.bumptech.glide.d.p0(obj);
                jVar = (aa.j) this.L$0;
                i10 = 0;
                i11 = 0;
                i12 = 0;
            } else {
                if (i15 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i10 = this.I$2;
                i11 = this.I$1;
                i12 = this.I$0;
                jVar = (aa.j) this.L$0;
                com.bumptech.glide.d.p0(obj);
            }
            if (i12 >= Math.min(ComposePausableCompositionException.this.lastOperation, ComposePausableCompositionException.this.operations._size)) {
                return r0.f1833a;
            }
            int i16 = i12 + 1;
            int i17 = ComposePausableCompositionException.this.operations.get(i12);
            switch (i17) {
                case 0:
                    strH = "up";
                    break;
                case 1:
                    strH = "down " + ComposePausableCompositionException.this.instances.get(i11);
                    i11++;
                    break;
                case 2:
                    strH = "remove " + ComposePausableCompositionException.this.operations.get(i16) + ' ' + ComposePausableCompositionException.this.operations.get(i12 + 2);
                    i16 = i12 + 3;
                    break;
                case 3:
                    strH = "move " + ComposePausableCompositionException.this.operations.get(i16) + ' ' + ComposePausableCompositionException.this.operations.get(i12 + 2) + ' ' + ComposePausableCompositionException.this.operations.get(i12 + 3);
                    i16 = i12 + 4;
                    break;
                case 4:
                    strH = "clear";
                    break;
                case 5:
                    i13 = i12 + 2;
                    i14 = i11 + 1;
                    strH = "insertBottomUp " + ComposePausableCompositionException.this.operations.get(i16) + ' ' + ComposePausableCompositionException.this.instances.get(i11);
                    i16 = i13;
                    i11 = i14;
                    break;
                case 6:
                    i13 = i12 + 2;
                    i14 = i11 + 1;
                    strH = "insertTopDown " + ComposePausableCompositionException.this.operations.get(i16) + ' ' + ComposePausableCompositionException.this.instances.get(i11);
                    i16 = i13;
                    i11 = i14;
                    break;
                case 7:
                    int i18 = i11 + 1;
                    Object obj2 = ComposePausableCompositionException.this.instances.get(i11);
                    s.e(obj2, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
                    p0.d(2, obj2);
                    i11 += 2;
                    strH = "apply " + ((s9.e) obj2) + ' ' + ComposePausableCompositionException.this.instances.get(i18);
                    break;
                case 8:
                    strH = "reuse " + ComposePausableCompositionException.this.reused.get(i10);
                    i10++;
                    break;
                default:
                    strH = a5.a.h(i17, "unknown op: ");
                    break;
            }
            this.L$0 = jVar;
            this.I$0 = i16;
            this.I$1 = i11;
            this.I$2 = i10;
            this.label = 1;
            jVar.a(this, i12 + ": " + strH);
            return aVar;
        }
    }

    public ComposePausableCompositionException(ObjectList<Object> objectList, ObjectList<Object> objectList2, IntList intList, int i10, Throwable th) {
        super(th);
        this.instances = objectList;
        this.reused = objectList2;
        this.operations = intList;
        this.lastOperation = i10;
    }

    public static /* synthetic */ void getMessage$annotations() {
    }

    private final aa.h operationsSequence() {
        return new aa.k(new AnonymousClass1(null));
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        List listS;
        StringBuilder sb = new StringBuilder("\n            |Exception while applying pausable composition. Last 10 operations:\n            |");
        List listC = t.c(operationsSequence());
        int size = listC.size();
        if (10 >= size) {
            listS = m0.S(listC);
        } else {
            ArrayList arrayList = new ArrayList(10);
            if (listC instanceof RandomAccess) {
                for (int i10 = size - 10; i10 < size; i10++) {
                    arrayList.add(listC.get(i10));
                }
            } else {
                ListIterator listIterator = listC.listIterator(size - 10);
                while (listIterator.hasNext()) {
                    arrayList.add(listIterator.next());
                }
            }
            listS = arrayList;
        }
        sb.append(m0.G(listS, "\n", null, null, null, 62));
        sb.append("\n            ");
        return r.c(sb.toString());
    }
}
