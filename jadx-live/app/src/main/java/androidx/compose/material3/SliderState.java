package androidx.compose.material3;

import androidx.annotation.IntRange;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.MutatorMutex;
import androidx.compose.foundation.gestures.DragScope;
import androidx.compose.foundation.gestures.DraggableState;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Offset;
import com.bumptech.glide.d;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import d9.r0;
import ea.c0;
import k9.e;
import k9.j;
import kotlin.jvm.internal.k;
import y9.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
@ExperimentalMaterial3Api
public final class SliderState implements DraggableState {
    public static final int $stable = 8;
    private final DragScope dragScope;
    private final s9.a gestureEndAction;
    private final MutableState isDragging$delegate;
    private boolean isRtl;
    private s9.c onValueChange;
    private s9.a onValueChangeFinished;
    private final MutableFloatState pressOffset$delegate;
    private final MutableFloatState rawOffset$delegate;
    private final MutatorMutex scrollMutex;
    private final int steps;
    private final MutableFloatState thumbWidth$delegate;
    private final float[] tickFractions;
    private final MutableIntState totalWidth$delegate;
    private final MutableFloatState trackHeight$delegate;
    private final y9.b valueRange;
    private final MutableFloatState valueState$delegate;

    /* JADX INFO: renamed from: androidx.compose.material3.SliderState$drag$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @e(c = "androidx.compose.material3.SliderState$drag$2", f = "Slider.kt", l = {1972}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends j implements s9.e {
        final /* synthetic */ s9.e $block;
        final /* synthetic */ MutatePriority $dragPriority;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(MutatePriority mutatePriority, s9.e eVar, i9.e<? super AnonymousClass2> eVar2) {
            super(2, eVar2);
            this.$dragPriority = mutatePriority;
            this.$block = eVar;
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            return SliderState.this.new AnonymousClass2(this.$dragPriority, this.$block, eVar);
        }

        @Override // s9.e
        public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
            return ((AnonymousClass2) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            j9.a aVar = j9.a.f2417j;
            int i10 = this.label;
            if (i10 == 0) {
                d.p0(obj);
                SliderState.this.setDragging(true);
                MutatorMutex mutatorMutex = SliderState.this.scrollMutex;
                DragScope dragScope = SliderState.this.dragScope;
                MutatePriority mutatePriority = this.$dragPriority;
                s9.e eVar = this.$block;
                this.label = 1;
                if (mutatorMutex.mutateWith(dragScope, mutatePriority, eVar, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                d.p0(obj);
            }
            SliderState.this.setDragging(false);
            return r0.f1833a;
        }
    }

    public SliderState() {
        this(0.0f, 0, null, null, 15, null);
    }

    private final float getPressOffset() {
        return this.pressOffset$delegate.getFloatValue();
    }

    private final float getRawOffset() {
        return this.rawOffset$delegate.getFloatValue();
    }

    private final int getTotalWidth() {
        return this.totalWidth$delegate.getIntValue();
    }

    private final float getValueState() {
        return this.valueState$delegate.getFloatValue();
    }

    private final float scaleToOffset(float f, float f8, float f10) {
        return SliderKt.scale(Float.valueOf(((y9.a) this.valueRange).f4029j).floatValue(), Float.valueOf(((y9.a) this.valueRange).k).floatValue(), f10, f, f8);
    }

    private final float scaleToUserValue(float f, float f8, float f10) {
        return SliderKt.scale(f, f8, f10, Float.valueOf(((y9.a) this.valueRange).f4029j).floatValue(), Float.valueOf(((y9.a) this.valueRange).k).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setDragging(boolean z10) {
        this.isDragging$delegate.setValue(Boolean.valueOf(z10));
    }

    private final void setPressOffset(float f) {
        this.pressOffset$delegate.setFloatValue(f);
    }

    private final void setRawOffset(float f) {
        this.rawOffset$delegate.setFloatValue(f);
    }

    private final void setTotalWidth(int i10) {
        this.totalWidth$delegate.setIntValue(i10);
    }

    private final void setValueState(float f) {
        this.valueState$delegate.setFloatValue(f);
    }

    @Override // androidx.compose.foundation.gestures.DraggableState
    public void dispatchRawDelta(float f) {
        float f8 = 2;
        float fMax = Math.max(getTotalWidth() - (getThumbWidth$material3_release() / f8), 0.0f);
        float fMin = Math.min(getThumbWidth$material3_release() / f8, fMax);
        setRawOffset(getRawOffset() + f + getPressOffset());
        setPressOffset(0.0f);
        float fScaleToUserValue = scaleToUserValue(fMin, fMax, SliderKt.snapValueToTick(getRawOffset(), this.tickFractions, fMin, fMax));
        if (fScaleToUserValue == getValue()) {
            return;
        }
        s9.c cVar = this.onValueChange;
        if (cVar == null) {
            setValue(fScaleToUserValue);
        } else if (cVar != null) {
            cVar.invoke(Float.valueOf(fScaleToUserValue));
        }
    }

    @Override // androidx.compose.foundation.gestures.DraggableState
    public Object drag(MutatePriority mutatePriority, s9.e eVar, i9.e<? super r0> eVar2) throws Throwable {
        Object objB = d.B(new AnonymousClass2(mutatePriority, eVar, null), eVar2);
        return objB == j9.a.f2417j ? objB : r0.f1833a;
    }

    public final float getCoercedValueAsFraction$material3_release() {
        return SliderKt.calcFraction(Float.valueOf(((y9.a) this.valueRange).f4029j).floatValue(), Float.valueOf(((y9.a) this.valueRange).k).floatValue(), h.b(getValue(), Float.valueOf(((y9.a) this.valueRange).f4029j).floatValue(), Float.valueOf(((y9.a) this.valueRange).k).floatValue()));
    }

    public final s9.a getGestureEndAction$material3_release() {
        return this.gestureEndAction;
    }

    public final s9.c getOnValueChange$material3_release() {
        return this.onValueChange;
    }

    public final s9.a getOnValueChangeFinished() {
        return this.onValueChangeFinished;
    }

    public final int getSteps() {
        return this.steps;
    }

    public final float getThumbWidth$material3_release() {
        return this.thumbWidth$delegate.getFloatValue();
    }

    public final float[] getTickFractions$material3_release() {
        return this.tickFractions;
    }

    public final float getTrackHeight$material3_release() {
        return this.trackHeight$delegate.getFloatValue();
    }

    public final float getValue() {
        return getValueState();
    }

    public final y9.b getValueRange() {
        return this.valueRange;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean isDragging$material3_release() {
        return ((Boolean) this.isDragging$delegate.getValue()).booleanValue();
    }

    public final boolean isRtl$material3_release() {
        return this.isRtl;
    }

    /* JADX INFO: renamed from: onPress-k-4lQ0M$material3_release, reason: not valid java name */
    public final void m2284onPressk4lQ0M$material3_release(long j10) {
        setPressOffset((this.isRtl ? getTotalWidth() - Offset.m3888getXimpl(j10) : Offset.m3888getXimpl(j10)) - getRawOffset());
    }

    public final void setOnValueChange$material3_release(s9.c cVar) {
        this.onValueChange = cVar;
    }

    public final void setOnValueChangeFinished(s9.a aVar) {
        this.onValueChangeFinished = aVar;
    }

    public final void setRtl$material3_release(boolean z10) {
        this.isRtl = z10;
    }

    public final void setThumbWidth$material3_release(float f) {
        this.thumbWidth$delegate.setFloatValue(f);
    }

    public final void setTrackHeight$material3_release(float f) {
        this.trackHeight$delegate.setFloatValue(f);
    }

    public final void setValue(float f) {
        setValueState(SliderKt.snapValueToTick(h.b(f, Float.valueOf(((y9.a) this.valueRange).f4029j).floatValue(), Float.valueOf(((y9.a) this.valueRange).k).floatValue()), this.tickFractions, Float.valueOf(((y9.a) this.valueRange).f4029j).floatValue(), Float.valueOf(((y9.a) this.valueRange).k).floatValue()));
    }

    public final void updateDimensions$material3_release(float f, int i10) {
        setTrackHeight$material3_release(f);
        setTotalWidth(i10);
    }

    public SliderState(float f, int i10, s9.a aVar, y9.b bVar, int i11, k kVar) {
        this((i11 & 1) != 0 ? 0.0f : f, (i11 & 2) != 0 ? 0 : i10, (i11 & 4) != 0 ? null : aVar, (i11 & 8) != 0 ? new y9.a(0.0f, 1.0f) : bVar);
    }

    public SliderState(float f, @IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG) int i10, s9.a aVar, y9.b bVar) {
        this.steps = i10;
        this.onValueChangeFinished = aVar;
        this.valueRange = bVar;
        this.valueState$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(f);
        this.tickFractions = SliderKt.stepsToTickFractions(i10);
        this.totalWidth$delegate = SnapshotIntStateKt.mutableIntStateOf(0);
        this.trackHeight$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
        this.thumbWidth$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
        this.isDragging$delegate = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        this.gestureEndAction = new SliderState$gestureEndAction$1(this);
        this.rawOffset$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(scaleToOffset(0.0f, 0.0f, f));
        this.pressOffset$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
        this.dragScope = new DragScope() { // from class: androidx.compose.material3.SliderState$dragScope$1
            @Override // androidx.compose.foundation.gestures.DragScope
            public void dragBy(float f8) {
                this.this$0.dispatchRawDelta(f8);
            }
        };
        this.scrollMutex = new MutatorMutex();
    }
}
