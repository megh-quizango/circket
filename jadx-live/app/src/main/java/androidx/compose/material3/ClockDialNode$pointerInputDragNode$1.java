package androidx.compose.material3;

import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.unit.IntOffset;
import com.bumptech.glide.d;
import d9.r0;
import ea.c0;
import ea.f0;
import k9.e;
import k9.j;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.material3.ClockDialNode$pointerInputDragNode$1", f = "TimePicker.kt", l = {1456}, m = "invokeSuspend")
public final class ClockDialNode$pointerInputDragNode$1 extends j implements s9.e {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ClockDialNode this$0;

    /* JADX INFO: renamed from: androidx.compose.material3.ClockDialNode$pointerInputDragNode$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements s9.a {
        final /* synthetic */ ClockDialNode this$0;

        /* JADX INFO: renamed from: androidx.compose.material3.ClockDialNode$pointerInputDragNode$1$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        @e(c = "androidx.compose.material3.ClockDialNode$pointerInputDragNode$1$1$1", f = "TimePicker.kt", l = {1462}, m = "invokeSuspend")
        public static final class C00721 extends j implements s9.e {
            int label;
            final /* synthetic */ ClockDialNode this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00721(ClockDialNode clockDialNode, i9.e<? super C00721> eVar) {
                super(2, eVar);
                this.this$0 = clockDialNode;
            }

            @Override // k9.a
            public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
                return new C00721(this.this$0, eVar);
            }

            @Override // s9.e
            public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
                return ((C00721) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
            }

            @Override // k9.a
            public final Object invokeSuspend(Object obj) {
                j9.a aVar = j9.a.f2417j;
                int i10 = this.label;
                if (i10 == 0) {
                    d.p0(obj);
                    if (this.this$0.autoSwitchToMinute) {
                        this.this$0.state.mo1495setSelection6_8s6DQ(TimePickerSelectionMode.Companion.m2519getMinuteyecRtBI());
                    }
                    AnalogTimePickerState analogTimePickerState = this.this$0.state;
                    this.label = 1;
                    if (analogTimePickerState.onGestureEnd(this) == aVar) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ClockDialNode clockDialNode) {
            super(0);
            this.this$0 = clockDialNode;
        }

        @Override // s9.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m1621invoke();
            return r0.f1833a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m1621invoke() {
            f0.J(this.this$0.getCoroutineScope(), null, new C00721(this.this$0, null), 3);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.material3.ClockDialNode$pointerInputDragNode$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass2 extends t implements s9.e {
        final /* synthetic */ ClockDialNode this$0;

        /* JADX INFO: renamed from: androidx.compose.material3.ClockDialNode$pointerInputDragNode$1$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        @e(c = "androidx.compose.material3.ClockDialNode$pointerInputDragNode$1$2$1", f = "TimePicker.kt", l = {1469}, m = "invokeSuspend")
        public static final class AnonymousClass1 extends j implements s9.e {
            final /* synthetic */ long $dragAmount;
            int label;
            final /* synthetic */ ClockDialNode this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(ClockDialNode clockDialNode, long j10, i9.e<? super AnonymousClass1> eVar) {
                super(2, eVar);
                this.this$0 = clockDialNode;
                this.$dragAmount = j10;
            }

            @Override // k9.a
            public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
                return new AnonymousClass1(this.this$0, this.$dragAmount, eVar);
            }

            @Override // s9.e
            public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
                return ((AnonymousClass1) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
            }

            @Override // k9.a
            public final Object invokeSuspend(Object obj) {
                j9.a aVar = j9.a.f2417j;
                int i10 = this.label;
                if (i10 == 0) {
                    d.p0(obj);
                    ClockDialNode clockDialNode = this.this$0;
                    clockDialNode.offsetX = Offset.m3888getXimpl(this.$dragAmount) + clockDialNode.offsetX;
                    ClockDialNode clockDialNode2 = this.this$0;
                    clockDialNode2.offsetY = Offset.m3889getYimpl(this.$dragAmount) + clockDialNode2.offsetY;
                    AnalogTimePickerState analogTimePickerState = this.this$0.state;
                    float fAtan = TimePickerKt.atan(this.this$0.offsetY - IntOffset.m6968getYimpl(this.this$0.center), this.this$0.offsetX - IntOffset.m6967getXimpl(this.this$0.center));
                    this.label = 1;
                    if (AnalogTimePickerState.rotateTo$default(analogTimePickerState, fAtan, false, this, 2, null) == aVar) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ClockDialNode clockDialNode) {
            super(2);
            this.this$0 = clockDialNode;
        }

        @Override // s9.e
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m1622invokeUv8p0NA((PointerInputChange) obj, ((Offset) obj2).m3898unboximpl());
            return r0.f1833a;
        }

        /* JADX INFO: renamed from: invoke-Uv8p0NA, reason: not valid java name */
        public final void m1622invokeUv8p0NA(PointerInputChange pointerInputChange, long j10) {
            f0.J(this.this$0.getCoroutineScope(), null, new AnonymousClass1(this.this$0, j10, null), 3);
            TimePickerKt.m2493moveSelectord3b8Pxo(this.this$0.state, this.this$0.offsetX, this.this$0.offsetY, this.this$0.getMaxDist(), this.this$0.center);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClockDialNode$pointerInputDragNode$1(ClockDialNode clockDialNode, i9.e<? super ClockDialNode$pointerInputDragNode$1> eVar) {
        super(2, eVar);
        this.this$0 = clockDialNode;
    }

    @Override // k9.a
    public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
        ClockDialNode$pointerInputDragNode$1 clockDialNode$pointerInputDragNode$1 = new ClockDialNode$pointerInputDragNode$1(this.this$0, eVar);
        clockDialNode$pointerInputDragNode$1.L$0 = obj;
        return clockDialNode$pointerInputDragNode$1;
    }

    @Override // s9.e
    public final Object invoke(PointerInputScope pointerInputScope, i9.e<? super r0> eVar) {
        return ((ClockDialNode$pointerInputDragNode$1) create(pointerInputScope, eVar)).invokeSuspend(r0.f1833a);
    }

    @Override // k9.a
    public final Object invokeSuspend(Object obj) {
        j9.a aVar = j9.a.f2417j;
        int i10 = this.label;
        if (i10 == 0) {
            d.p0(obj);
            PointerInputScope pointerInputScope = (PointerInputScope) this.L$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0);
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0);
            this.label = 1;
            if (DragGestureDetectorKt.detectDragGestures$default(pointerInputScope, null, anonymousClass1, null, anonymousClass2, this, 5, null) == aVar) {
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
