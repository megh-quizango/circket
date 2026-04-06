package androidx.compose.ui.layout;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import androidx.collection.IntObjectMap;
import androidx.collection.MutableIntObjectMap;
import androidx.collection.MutableObjectList;
import androidx.collection.MutableScatterMap;
import androidx.collection.ScatterMap;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.layout.WindowInsetsRulers;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.core.graphics.Insets;
import androidx.core.view.DisplayCutoutCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsAnimationCompat;
import androidx.core.view.WindowInsetsCompat;
import java.util.List;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class InsetsListener extends WindowInsetsAnimationCompat.Callback implements Runnable, OnApplyWindowInsetsListener, View.OnAttachStateChangeListener {
    public static final int $stable = 8;
    private final AndroidComposeView composeView;
    private final SnapshotStateList<RectRulers> displayCutoutRulers;
    private final MutableObjectList<MutableState<Rect>> displayCutouts;
    private final MutableIntState generation;
    private final ScatterMap<Object, WindowWindowInsetsAnimationValues> insetsValues;
    private boolean prepared;
    private int runningAnimationMask;
    private WindowInsetsCompat savedInsets;

    public InsetsListener(AndroidComposeView androidComposeView) {
        super(1);
        this.composeView = androidComposeView;
        MutableScatterMap mutableScatterMap = new MutableScatterMap(9);
        WindowInsetsRulers.Companion companion = WindowInsetsRulers.Companion;
        mutableScatterMap.set(companion.getCaptionBar(), new WindowWindowInsetsAnimationValues("caption bar"));
        mutableScatterMap.set(companion.getDisplayCutout(), new WindowWindowInsetsAnimationValues("display cutout"));
        mutableScatterMap.set(companion.getIme(), new WindowWindowInsetsAnimationValues("ime"));
        mutableScatterMap.set(companion.getMandatorySystemGestures(), new WindowWindowInsetsAnimationValues("mandatory system gestures"));
        mutableScatterMap.set(companion.getNavigationBars(), new WindowWindowInsetsAnimationValues("navigation bars"));
        mutableScatterMap.set(companion.getStatusBars(), new WindowWindowInsetsAnimationValues("status bars"));
        mutableScatterMap.set(companion.getSystemGestures(), new WindowWindowInsetsAnimationValues("system gestures"));
        mutableScatterMap.set(companion.getTappableElement(), new WindowWindowInsetsAnimationValues("tappable element"));
        mutableScatterMap.set(companion.getWaterfall(), new WindowWindowInsetsAnimationValues("waterfall"));
        this.insetsValues = mutableScatterMap;
        this.generation = SnapshotIntStateKt.mutableIntStateOf(0);
        this.displayCutouts = new MutableObjectList<>(4);
        this.displayCutoutRulers = SnapshotStateKt.mutableStateListOf();
    }

    private final void stopAnimationForRuler(WindowWindowInsetsAnimationValues windowWindowInsetsAnimationValues) {
        windowWindowInsetsAnimationValues.setAnimating(false);
        windowWindowInsetsAnimationValues.m5673setSourceValueInsetsYnlvx88(ValueInsets_androidKt.getUnsetValueInsets());
        windowWindowInsetsAnimationValues.m5674setTargetValueInsetsYnlvx88(ValueInsets_androidKt.getUnsetValueInsets());
    }

    private final void updateInsetAnimationInfo(WindowWindowInsetsAnimationValues windowWindowInsetsAnimationValues, WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
        windowWindowInsetsAnimationValues.setFraction(windowInsetsAnimationCompat.getInterpolatedFraction());
        windowWindowInsetsAnimationValues.setAlpha(windowInsetsAnimationCompat.getAlpha());
        windowWindowInsetsAnimationValues.setDurationMillis(windowInsetsAnimationCompat.getDurationMillis());
    }

    private final void updateInsets(WindowInsetsCompat windowInsetsCompat) {
        long j10;
        boolean z10;
        long j11;
        char c;
        char c10;
        char c11;
        char c12;
        int i10;
        boolean z11;
        boolean z12;
        long jM5655constructorimpl;
        long[] jArr;
        int[] iArr;
        long[] jArr2;
        int[] iArr2;
        long[] jArr3;
        int[] iArr3;
        long[] jArr4;
        int[] iArr4;
        int i11;
        long j12;
        int i12;
        IntObjectMap intObjectMap = WindowInsetsRulers_androidKt.WindowInsetsTypeMap;
        int[] iArr5 = intObjectMap.keys;
        Object[] objArr = intObjectMap.values;
        long[] jArr5 = intObjectMap.metadata;
        int i13 = 2;
        int length = jArr5.length - 2;
        long j13 = -9187201950435737472L;
        int i14 = 8;
        if (length >= 0) {
            int i15 = 0;
            z11 = false;
            z12 = false;
            z10 = true;
            j11 = 255;
            while (true) {
                long j14 = jArr5[i15];
                c = 7;
                c10 = 16;
                if ((((~j14) << 7) & j14 & j13) != j13) {
                    int i16 = 8 - ((~(i15 - length)) >>> 31);
                    int i17 = 0;
                    while (i17 < i16) {
                        if ((j14 & 255) < 128) {
                            int i18 = (i15 << 3) + i17;
                            int i19 = iArr5[i18];
                            WindowInsetsRulers windowInsetsRulers = (WindowInsetsRulers) objArr[i18];
                            Insets insets = windowInsetsCompat.getInsets(i19);
                            j12 = j13;
                            i12 = i13;
                            i11 = i14;
                            jArr4 = jArr5;
                            iArr4 = iArr5;
                            long jM5655constructorimpl2 = ValueInsets.m5655constructorimpl((((long) insets.top) << 32) | (((long) insets.left) << 48) | (((long) insets.right) << 16) | ((long) insets.bottom));
                            WindowWindowInsetsAnimationValues windowWindowInsetsAnimationValues = this.insetsValues.get(windowInsetsRulers);
                            s.d(windowWindowInsetsAnimationValues);
                            WindowWindowInsetsAnimationValues windowWindowInsetsAnimationValues2 = windowWindowInsetsAnimationValues;
                            if (!ValueInsets.m5657equalsimpl0(jM5655constructorimpl2, windowWindowInsetsAnimationValues2.m5667getCurrenthdzbrEE())) {
                                windowWindowInsetsAnimationValues2.m5671setCurrentYnlvx88(jM5655constructorimpl2);
                                z11 = true;
                                if (!ValueInsets.m5657equalsimpl0(jM5655constructorimpl2, ValueInsets_androidKt.getZeroValueInsets())) {
                                    z12 = true;
                                }
                            }
                        } else {
                            jArr4 = jArr5;
                            iArr4 = iArr5;
                            i11 = i14;
                            j12 = j13;
                            i12 = i13;
                        }
                        j14 >>= i11;
                        i17++;
                        i13 = i12;
                        i14 = i11;
                        j13 = j12;
                        iArr5 = iArr4;
                        jArr5 = jArr4;
                    }
                    jArr3 = jArr5;
                    iArr3 = iArr5;
                    j10 = j13;
                    c11 = ' ';
                    c12 = '0';
                    i10 = i13;
                    if (i16 != i14) {
                        break;
                    }
                } else {
                    jArr3 = jArr5;
                    iArr3 = iArr5;
                    j10 = j13;
                    c11 = ' ';
                    c12 = '0';
                    i10 = i13;
                }
                if (i15 == length) {
                    break;
                }
                i15++;
                i13 = i10;
                j13 = j10;
                iArr5 = iArr3;
                jArr5 = jArr3;
                i14 = 8;
            }
        } else {
            j10 = -9187201950435737472L;
            z10 = true;
            j11 = 255;
            c = 7;
            c10 = 16;
            c11 = ' ';
            c12 = '0';
            i10 = 2;
            z11 = false;
            z12 = false;
        }
        MutableIntObjectMap mutableIntObjectMap = WindowInsetsRulers_androidKt.AnimatableRulers;
        int[] iArr6 = mutableIntObjectMap.keys;
        Object[] objArr2 = mutableIntObjectMap.values;
        long[] jArr6 = mutableIntObjectMap.metadata;
        int length2 = jArr6.length - 2;
        if (length2 >= 0) {
            int i20 = 0;
            while (true) {
                long j15 = jArr6[i20];
                if ((((~j15) << c) & j15 & j10) != j10) {
                    int i21 = 8 - ((~(i20 - length2)) >>> 31);
                    int i22 = 0;
                    while (i22 < i21) {
                        if ((j15 & j11) < 128) {
                            int i23 = (i20 << 3) + i22;
                            int i24 = iArr6[i23];
                            WindowWindowInsetsAnimationValues windowWindowInsetsAnimationValues3 = this.insetsValues.get((WindowInsetsRulers) objArr2[i23]);
                            s.d(windowWindowInsetsAnimationValues3);
                            WindowWindowInsetsAnimationValues windowWindowInsetsAnimationValues4 = windowWindowInsetsAnimationValues3;
                            if (i24 != WindowInsetsCompat.Type.ime()) {
                                Insets insetsIgnoringVisibility = windowInsetsCompat.getInsetsIgnoringVisibility(i24);
                                jArr2 = jArr6;
                                iArr2 = iArr6;
                                long jM5655constructorimpl3 = ValueInsets.m5655constructorimpl((((long) insetsIgnoringVisibility.top) << c11) | (((long) insetsIgnoringVisibility.left) << c12) | (((long) insetsIgnoringVisibility.right) << c10) | ((long) insetsIgnoringVisibility.bottom));
                                if (!ValueInsets.m5657equalsimpl0(windowWindowInsetsAnimationValues4.m5668getMaximumhdzbrEE(), jM5655constructorimpl3)) {
                                    windowWindowInsetsAnimationValues4.m5672setMaximumYnlvx88(jM5655constructorimpl3);
                                    z11 = z10;
                                    if (!ValueInsets.m5657equalsimpl0(jM5655constructorimpl3, ValueInsets_androidKt.getZeroValueInsets())) {
                                        z12 = z11;
                                    }
                                }
                            } else {
                                jArr2 = jArr6;
                                iArr2 = iArr6;
                            }
                            windowWindowInsetsAnimationValues4.setVisible(windowInsetsCompat.isVisible(i24));
                        } else {
                            jArr2 = jArr6;
                            iArr2 = iArr6;
                        }
                        j15 >>= 8;
                        i22++;
                        jArr6 = jArr2;
                        iArr6 = iArr2;
                    }
                    jArr = jArr6;
                    iArr = iArr6;
                    if (i21 != 8) {
                        break;
                    }
                } else {
                    jArr = jArr6;
                    iArr = iArr6;
                }
                if (i20 == length2) {
                    break;
                }
                i20++;
                jArr6 = jArr;
                iArr6 = iArr;
            }
        }
        DisplayCutoutCompat displayCutout = windowInsetsCompat.getDisplayCutout();
        if (displayCutout == null) {
            jM5655constructorimpl = ValueInsets_androidKt.getZeroValueInsets();
        } else {
            Insets waterfallInsets = displayCutout.getWaterfallInsets();
            jM5655constructorimpl = ValueInsets.m5655constructorimpl((((long) waterfallInsets.left) << c12) | (((long) waterfallInsets.top) << c11) | (((long) waterfallInsets.right) << c10) | ((long) waterfallInsets.bottom));
        }
        ScatterMap<Object, WindowWindowInsetsAnimationValues> scatterMap = this.insetsValues;
        WindowInsetsRulers.Companion companion = WindowInsetsRulers.Companion;
        WindowWindowInsetsAnimationValues windowWindowInsetsAnimationValues5 = scatterMap.get(companion.getWaterfall());
        s.d(windowWindowInsetsAnimationValues5);
        WindowWindowInsetsAnimationValues windowWindowInsetsAnimationValues6 = windowWindowInsetsAnimationValues5;
        if (!ValueInsets.m5657equalsimpl0(windowWindowInsetsAnimationValues6.m5667getCurrenthdzbrEE(), jM5655constructorimpl)) {
            windowWindowInsetsAnimationValues6.m5671setCurrentYnlvx88(jM5655constructorimpl);
            windowWindowInsetsAnimationValues6.m5672setMaximumYnlvx88(jM5655constructorimpl);
            z11 = z10;
            if (!ValueInsets.m5657equalsimpl0(jM5655constructorimpl, ValueInsets_androidKt.getZeroValueInsets())) {
                z12 = z11;
            }
        }
        long zeroValueInsets = displayCutout == null ? ValueInsets_androidKt.getZeroValueInsets() : ValueInsets.m5655constructorimpl((((long) displayCutout.getSafeInsetTop()) << c11) | (((long) displayCutout.getSafeInsetLeft()) << c12) | (((long) displayCutout.getSafeInsetRight()) << c10) | ((long) displayCutout.getSafeInsetBottom()));
        WindowWindowInsetsAnimationValues windowWindowInsetsAnimationValues7 = this.insetsValues.get(companion.getDisplayCutout());
        s.d(windowWindowInsetsAnimationValues7);
        WindowWindowInsetsAnimationValues windowWindowInsetsAnimationValues8 = windowWindowInsetsAnimationValues7;
        if (!ValueInsets.m5657equalsimpl0(zeroValueInsets, windowWindowInsetsAnimationValues8.m5667getCurrenthdzbrEE())) {
            windowWindowInsetsAnimationValues8.m5671setCurrentYnlvx88(zeroValueInsets);
            windowWindowInsetsAnimationValues8.m5672setMaximumYnlvx88(zeroValueInsets);
            z11 = z10;
            if (!ValueInsets.m5657equalsimpl0(zeroValueInsets, ValueInsets_androidKt.getZeroValueInsets())) {
                z12 = z11;
            }
        }
        if (displayCutout != null) {
            List<Rect> boundingRects = displayCutout.getBoundingRects();
            if (boundingRects.size() < this.displayCutouts.getSize()) {
                this.displayCutouts.removeRange(boundingRects.size(), this.displayCutouts.getSize());
                this.displayCutoutRulers.removeRange(boundingRects.size(), this.displayCutoutRulers.size());
                z11 = z10;
            } else {
                int size = boundingRects.size() - this.displayCutouts.getSize();
                int i25 = 0;
                while (i25 < size) {
                    MutableObjectList<MutableState<Rect>> mutableObjectList = this.displayCutouts;
                    mutableObjectList.add(SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(boundingRects.get(mutableObjectList.getSize()), null, i10, null));
                    this.displayCutoutRulers.add(RectRulersKt.RectRulers("display cutout rect " + this.displayCutouts.getSize()));
                    i25++;
                    z11 = z10;
                }
            }
            int size2 = boundingRects.size();
            for (int i26 = 0; i26 < size2; i26++) {
                Rect rect = boundingRects.get(i26);
                MutableState<Rect> mutableState = this.displayCutouts.get(i26);
                if (!s.b(mutableState.getValue(), rect)) {
                    mutableState.setValue(rect);
                    z11 = z10;
                }
            }
            if (!boundingRects.isEmpty()) {
                z12 = z10;
            }
        } else if (this.displayCutouts.getSize() > 0) {
            this.displayCutouts.clear();
            this.displayCutoutRulers.clear();
            z11 = z10;
        }
        if ((z12 || this.generation.getIntValue() != 0) && z11) {
            MutableIntState mutableIntState = this.generation;
            mutableIntState.setIntValue(mutableIntState.getIntValue() + 1);
            Snapshot.Companion.sendApplyNotifications();
        }
    }

    public final AndroidComposeView getComposeView() {
        return this.composeView;
    }

    public final SnapshotStateList<RectRulers> getDisplayCutoutRulers() {
        return this.displayCutoutRulers;
    }

    public final MutableObjectList<MutableState<Rect>> getDisplayCutouts() {
        return this.displayCutouts;
    }

    public final MutableIntState getGeneration() {
        return this.generation;
    }

    public final ScatterMap<Object, WindowWindowInsetsAnimationValues> getInsetsValues() {
        return this.insetsValues;
    }

    @Override // androidx.core.view.OnApplyWindowInsetsListener
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        if (this.prepared) {
            this.savedInsets = windowInsetsCompat;
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
                return windowInsetsCompat;
            }
        } else if (this.runningAnimationMask == 0) {
            updateInsets(windowInsetsCompat);
        }
        return windowInsetsCompat;
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    public void onEnd(WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
        this.prepared = false;
        int typeMask = windowInsetsAnimationCompat.getTypeMask();
        this.runningAnimationMask &= ~typeMask;
        this.savedInsets = null;
        WindowInsetsRulers windowInsetsRulers = (WindowInsetsRulers) WindowInsetsRulers_androidKt.AnimatableRulers.get(typeMask);
        if (windowInsetsRulers != null) {
            WindowWindowInsetsAnimationValues windowWindowInsetsAnimationValues = this.insetsValues.get(windowInsetsRulers);
            s.d(windowWindowInsetsAnimationValues);
            WindowWindowInsetsAnimationValues windowWindowInsetsAnimationValues2 = windowWindowInsetsAnimationValues;
            windowWindowInsetsAnimationValues2.setFraction(0.0f);
            windowWindowInsetsAnimationValues2.setAlpha(1.0f);
            windowWindowInsetsAnimationValues2.setDurationMillis(0L);
            windowWindowInsetsAnimationValues2.setFraction(0.0f);
            stopAnimationForRuler(windowWindowInsetsAnimationValues2);
            MutableIntState mutableIntState = this.generation;
            mutableIntState.setIntValue(mutableIntState.getIntValue() + 1);
            Snapshot.Companion.sendApplyNotifications();
        }
        super.onEnd(windowInsetsAnimationCompat);
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    public void onPrepare(WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
        this.prepared = true;
        super.onPrepare(windowInsetsAnimationCompat);
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    public WindowInsetsCompat onProgress(WindowInsetsCompat windowInsetsCompat, List<WindowInsetsAnimationCompat> list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            WindowInsetsAnimationCompat windowInsetsAnimationCompat = list.get(i10);
            WindowInsetsRulers windowInsetsRulers = (WindowInsetsRulers) WindowInsetsRulers_androidKt.AnimatableRulers.get(windowInsetsAnimationCompat.getTypeMask());
            if (windowInsetsRulers != null) {
                WindowWindowInsetsAnimationValues windowWindowInsetsAnimationValues = this.insetsValues.get(windowInsetsRulers);
                s.d(windowWindowInsetsAnimationValues);
                WindowWindowInsetsAnimationValues windowWindowInsetsAnimationValues2 = windowWindowInsetsAnimationValues;
                if (windowWindowInsetsAnimationValues2.isAnimating()) {
                    updateInsetAnimationInfo(windowWindowInsetsAnimationValues2, windowInsetsAnimationCompat);
                }
            }
        }
        updateInsets(windowInsetsCompat);
        return windowInsetsCompat;
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    public WindowInsetsAnimationCompat.BoundsCompat onStart(WindowInsetsAnimationCompat windowInsetsAnimationCompat, WindowInsetsAnimationCompat.BoundsCompat boundsCompat) {
        WindowInsetsCompat windowInsetsCompat = this.savedInsets;
        this.prepared = false;
        this.savedInsets = null;
        if (windowInsetsAnimationCompat.getDurationMillis() > 0 && windowInsetsCompat != null) {
            int typeMask = windowInsetsAnimationCompat.getTypeMask();
            this.runningAnimationMask |= typeMask;
            WindowInsetsRulers windowInsetsRulers = (WindowInsetsRulers) WindowInsetsRulers_androidKt.AnimatableRulers.get(typeMask);
            if (windowInsetsRulers != null) {
                WindowWindowInsetsAnimationValues windowWindowInsetsAnimationValues = this.insetsValues.get(windowInsetsRulers);
                s.d(windowWindowInsetsAnimationValues);
                WindowWindowInsetsAnimationValues windowWindowInsetsAnimationValues2 = windowWindowInsetsAnimationValues;
                Insets insets = windowInsetsCompat.getInsets(typeMask);
                long jM5655constructorimpl = ValueInsets.m5655constructorimpl(((long) insets.bottom) | (((long) insets.left) << 48) | (((long) insets.top) << 32) | (((long) insets.right) << 16));
                long jM5667getCurrenthdzbrEE = windowWindowInsetsAnimationValues2.m5667getCurrenthdzbrEE();
                if (!ValueInsets.m5657equalsimpl0(jM5655constructorimpl, jM5667getCurrenthdzbrEE)) {
                    windowWindowInsetsAnimationValues2.m5673setSourceValueInsetsYnlvx88(jM5667getCurrenthdzbrEE);
                    windowWindowInsetsAnimationValues2.m5674setTargetValueInsetsYnlvx88(jM5655constructorimpl);
                    windowWindowInsetsAnimationValues2.setAnimating(true);
                    updateInsetAnimationInfo(windowWindowInsetsAnimationValues2, windowInsetsAnimationCompat);
                    MutableIntState mutableIntState = this.generation;
                    mutableIntState.setIntValue(mutableIntState.getIntValue() + 1);
                    Snapshot.Companion.sendApplyNotifications();
                }
            }
        }
        return super.onStart(windowInsetsAnimationCompat, boundsCompat);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        ViewCompat.setOnApplyWindowInsetsListener(view, this);
        ViewCompat.setWindowInsetsAnimationCallback(view, this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        ViewCompat.setOnApplyWindowInsetsListener(view, null);
        ViewCompat.setWindowInsetsAnimationCallback(view, null);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.prepared) {
            this.runningAnimationMask = 0;
            this.prepared = false;
            WindowInsetsCompat windowInsetsCompat = this.savedInsets;
            if (windowInsetsCompat != null) {
                updateInsets(windowInsetsCompat);
                this.savedInsets = null;
            }
        }
    }
}
