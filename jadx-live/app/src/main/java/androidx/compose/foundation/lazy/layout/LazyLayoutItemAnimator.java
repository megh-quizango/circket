package androidx.compose.foundation.lazy.layout;

import androidx.collection.MutableScatterMap;
import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterMapKt;
import androidx.collection.ScatterSetKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.GraphicsContext;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.graphics.layer.GraphicsLayerKt;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.DrawModifierNodeKt;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import e9.h0;
import e9.m0;
import e9.t;
import ea.c0;
import g9.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class LazyLayoutItemAnimator<T extends LazyLayoutMeasuredItem> {
    public static final int $stable = 8;
    private DrawModifierNode displayingNode;
    private int firstVisibleIndex;
    private LazyLayoutKeyIndexMap keyIndexMap;
    private final MutableScatterMap<Object, LazyLayoutItemAnimator<T>.ItemInfo> keyToItemInfoMap = ScatterMapKt.mutableScatterMapOf();
    private final MutableScatterSet<Object> movingAwayKeys = ScatterSetKt.mutableScatterSetOf();
    private final List<T> movingInFromStartBound = new ArrayList();
    private final List<T> movingInFromEndBound = new ArrayList();
    private final List<T> movingAwayToStartBound = new ArrayList();
    private final List<T> movingAwayToEndBound = new ArrayList();
    private final List<LazyLayoutItemAnimation> disappearingItems = new ArrayList();
    private final Modifier modifier = new DisplayingDisappearingItemsElement(this);

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class DisplayingDisappearingItemsElement extends ModifierNodeElement<DisplayingDisappearingItemsNode> {
        private final LazyLayoutItemAnimator<?> animator;

        public DisplayingDisappearingItemsElement(LazyLayoutItemAnimator<?> lazyLayoutItemAnimator) {
            this.animator = lazyLayoutItemAnimator;
        }

        private final LazyLayoutItemAnimator<?> component1() {
            return this.animator;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DisplayingDisappearingItemsElement copy$default(DisplayingDisappearingItemsElement displayingDisappearingItemsElement, LazyLayoutItemAnimator lazyLayoutItemAnimator, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                lazyLayoutItemAnimator = displayingDisappearingItemsElement.animator;
            }
            return displayingDisappearingItemsElement.copy(lazyLayoutItemAnimator);
        }

        public final DisplayingDisappearingItemsElement copy(LazyLayoutItemAnimator<?> lazyLayoutItemAnimator) {
            return new DisplayingDisappearingItemsElement(lazyLayoutItemAnimator);
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof DisplayingDisappearingItemsElement) && s.b(this.animator, ((DisplayingDisappearingItemsElement) obj).animator);
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public int hashCode() {
            return this.animator.hashCode();
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public void inspectableProperties(InspectorInfo inspectorInfo) {
            inspectorInfo.setName("DisplayingDisappearingItemsElement");
        }

        public String toString() {
            return "DisplayingDisappearingItemsElement(animator=" + this.animator + ')';
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public DisplayingDisappearingItemsNode create() {
            return new DisplayingDisappearingItemsNode(this.animator);
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public void update(DisplayingDisappearingItemsNode displayingDisappearingItemsNode) {
            displayingDisappearingItemsNode.setAnimator(this.animator);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class DisplayingDisappearingItemsNode extends Modifier.Node implements DrawModifierNode {
        private LazyLayoutItemAnimator<?> animator;

        public DisplayingDisappearingItemsNode(LazyLayoutItemAnimator<?> lazyLayoutItemAnimator) {
            this.animator = lazyLayoutItemAnimator;
        }

        private final LazyLayoutItemAnimator<?> component1() {
            return this.animator;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DisplayingDisappearingItemsNode copy$default(DisplayingDisappearingItemsNode displayingDisappearingItemsNode, LazyLayoutItemAnimator lazyLayoutItemAnimator, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                lazyLayoutItemAnimator = displayingDisappearingItemsNode.animator;
            }
            return displayingDisappearingItemsNode.copy(lazyLayoutItemAnimator);
        }

        public final DisplayingDisappearingItemsNode copy(LazyLayoutItemAnimator<?> lazyLayoutItemAnimator) {
            return new DisplayingDisappearingItemsNode(lazyLayoutItemAnimator);
        }

        @Override // androidx.compose.ui.node.DrawModifierNode
        public void draw(ContentDrawScope contentDrawScope) {
            List list = ((LazyLayoutItemAnimator) this.animator).disappearingItems;
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                LazyLayoutItemAnimation lazyLayoutItemAnimation = (LazyLayoutItemAnimation) list.get(i10);
                GraphicsLayer layer = lazyLayoutItemAnimation.getLayer();
                if (layer != null) {
                    float fM6967getXimpl = IntOffset.m6967getXimpl(lazyLayoutItemAnimation.m850getFinalOffsetnOccac());
                    float fM6967getXimpl2 = fM6967getXimpl - IntOffset.m6967getXimpl(layer.m4793getTopLeftnOccac());
                    float fM6968getYimpl = IntOffset.m6968getYimpl(lazyLayoutItemAnimation.m850getFinalOffsetnOccac()) - IntOffset.m6968getYimpl(layer.m4793getTopLeftnOccac());
                    contentDrawScope.getDrawContext().getTransform().translate(fM6967getXimpl2, fM6968getYimpl);
                    try {
                        GraphicsLayerKt.drawLayer(contentDrawScope, layer);
                    } finally {
                        contentDrawScope.getDrawContext().getTransform().translate(-fM6967getXimpl2, -fM6968getYimpl);
                    }
                }
            }
            contentDrawScope.drawContent();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof DisplayingDisappearingItemsNode) && s.b(this.animator, ((DisplayingDisappearingItemsNode) obj).animator);
        }

        public int hashCode() {
            return this.animator.hashCode();
        }

        @Override // androidx.compose.ui.Modifier.Node
        public void onAttach() {
            ((LazyLayoutItemAnimator) this.animator).displayingNode = this;
        }

        @Override // androidx.compose.ui.Modifier.Node
        public void onDetach() {
            this.animator.reset();
        }

        public final void setAnimator(LazyLayoutItemAnimator<?> lazyLayoutItemAnimator) {
            if (s.b(this.animator, lazyLayoutItemAnimator) || !getNode().isAttached()) {
                return;
            }
            this.animator.reset();
            ((LazyLayoutItemAnimator) lazyLayoutItemAnimator).displayingNode = this;
            this.animator = lazyLayoutItemAnimator;
        }

        public String toString() {
            return "DisplayingDisappearingItemsNode(animator=" + this.animator + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public final class ItemInfo {
        private Constraints constraints;
        private int crossAxisOffset;
        private int lane;
        private int layoutMaxOffset;
        private int layoutMinOffset;
        private LazyLayoutItemAnimation[] animations = LazyLayoutItemAnimatorKt.EmptyArray;
        private int span = 1;

        public ItemInfo() {
        }

        private final boolean isRunningPlacement() {
            for (LazyLayoutItemAnimation lazyLayoutItemAnimation : this.animations) {
                if (lazyLayoutItemAnimation != null && lazyLayoutItemAnimation.isRunningMovingAwayAnimation()) {
                    return true;
                }
            }
            return false;
        }

        public static /* synthetic */ void updateAnimation$default(ItemInfo itemInfo, LazyLayoutMeasuredItem lazyLayoutMeasuredItem, c0 c0Var, GraphicsContext graphicsContext, int i10, int i11, int i12, int i13, Object obj) {
            if ((i13 & 32) != 0) {
                i12 = LazyLayoutItemAnimator.this.getCrossAxisOffset(lazyLayoutMeasuredItem);
            }
            itemInfo.updateAnimation(lazyLayoutMeasuredItem, c0Var, graphicsContext, i10, i11, i12);
        }

        public final LazyLayoutItemAnimation[] getAnimations() {
            return this.animations;
        }

        /* JADX INFO: renamed from: getConstraints-DWUhwKw, reason: not valid java name */
        public final Constraints m860getConstraintsDWUhwKw() {
            return this.constraints;
        }

        public final int getCrossAxisOffset() {
            return this.crossAxisOffset;
        }

        public final int getLane() {
            return this.lane;
        }

        public final int getLayoutMaxOffset() {
            return this.layoutMaxOffset;
        }

        public final int getLayoutMinOffset() {
            return this.layoutMinOffset;
        }

        public final int getSpan() {
            return this.span;
        }

        /* JADX INFO: renamed from: setConstraints-_Sx5XlM, reason: not valid java name */
        public final void m861setConstraints_Sx5XlM(Constraints constraints) {
            this.constraints = constraints;
        }

        public final void setCrossAxisOffset(int i10) {
            this.crossAxisOffset = i10;
        }

        public final void setLane(int i10) {
            this.lane = i10;
        }

        public final void setSpan(int i10) {
            this.span = i10;
        }

        public final void updateAnimation(T t2, c0 c0Var, GraphicsContext graphicsContext, int i10, int i11, int i12) {
            if (!isRunningPlacement()) {
                this.layoutMinOffset = i10;
                this.layoutMaxOffset = i11;
            }
            int length = this.animations.length;
            for (int placeablesCount = t2.getPlaceablesCount(); placeablesCount < length; placeablesCount++) {
                LazyLayoutItemAnimation lazyLayoutItemAnimation = this.animations[placeablesCount];
                if (lazyLayoutItemAnimation != null) {
                    lazyLayoutItemAnimation.release();
                }
            }
            if (this.animations.length != t2.getPlaceablesCount()) {
                Object[] objArrCopyOf = Arrays.copyOf(this.animations, t2.getPlaceablesCount());
                s.f(objArrCopyOf, "copyOf(this, newSize)");
                this.animations = (LazyLayoutItemAnimation[]) objArrCopyOf;
            }
            this.constraints = Constraints.m6779boximpl(t2.mo804getConstraintsmsEJaDk());
            this.crossAxisOffset = i12;
            this.lane = t2.getLane();
            this.span = t2.getSpan();
            int placeablesCount2 = t2.getPlaceablesCount();
            LazyLayoutItemAnimator<T> lazyLayoutItemAnimator = LazyLayoutItemAnimator.this;
            for (int i13 = 0; i13 < placeablesCount2; i13++) {
                LazyLayoutAnimationSpecsNode specs = LazyLayoutItemAnimatorKt.getSpecs(t2.getParentData(i13));
                if (specs == null) {
                    LazyLayoutItemAnimation lazyLayoutItemAnimation2 = this.animations[i13];
                    if (lazyLayoutItemAnimation2 != null) {
                        lazyLayoutItemAnimation2.release();
                    }
                    this.animations[i13] = null;
                } else {
                    LazyLayoutItemAnimation lazyLayoutItemAnimation3 = this.animations[i13];
                    if (lazyLayoutItemAnimation3 == null) {
                        lazyLayoutItemAnimation3 = new LazyLayoutItemAnimation(c0Var, graphicsContext, new LazyLayoutItemAnimator$ItemInfo$updateAnimation$1$animation$1(lazyLayoutItemAnimator));
                        this.animations[i13] = lazyLayoutItemAnimation3;
                    }
                    lazyLayoutItemAnimation3.setFadeInSpec(specs.getFadeInSpec());
                    lazyLayoutItemAnimation3.setPlacementSpec(specs.getPlacementSpec());
                    lazyLayoutItemAnimation3.setFadeOutSpec(specs.getFadeOutSpec());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getCrossAxisOffset(LazyLayoutMeasuredItem lazyLayoutMeasuredItem) {
        long jMo805getOffsetBjo55l4 = lazyLayoutMeasuredItem.mo805getOffsetBjo55l4(0);
        return !lazyLayoutMeasuredItem.isVertical() ? IntOffset.m6968getYimpl(jMo805getOffsetBjo55l4) : IntOffset.m6967getXimpl(jMo805getOffsetBjo55l4);
    }

    private final boolean getHasAnimations(T t2) {
        int placeablesCount = t2.getPlaceablesCount();
        for (int i10 = 0; i10 < placeablesCount; i10++) {
            if (LazyLayoutItemAnimatorKt.getSpecs(t2.getParentData(i10)) != null) {
                return true;
            }
        }
        return false;
    }

    private final int getMainAxisOffset(LazyLayoutMeasuredItem lazyLayoutMeasuredItem) {
        long jMo805getOffsetBjo55l4 = lazyLayoutMeasuredItem.mo805getOffsetBjo55l4(0);
        return lazyLayoutMeasuredItem.isVertical() ? IntOffset.m6968getYimpl(jMo805getOffsetBjo55l4) : IntOffset.m6967getXimpl(jMo805getOffsetBjo55l4);
    }

    private final void initializeAnimation(T t2, int i10, LazyLayoutItemAnimator<T>.ItemInfo itemInfo) {
        int i11 = 0;
        long jMo805getOffsetBjo55l4 = t2.mo805getOffsetBjo55l4(0);
        long jM6963copyiSbpLlY$default = t2.isVertical() ? IntOffset.m6963copyiSbpLlY$default(jMo805getOffsetBjo55l4, 0, i10, 1, null) : IntOffset.m6963copyiSbpLlY$default(jMo805getOffsetBjo55l4, i10, 0, 2, null);
        LazyLayoutItemAnimation[] animations = itemInfo.getAnimations();
        int length = animations.length;
        int i12 = 0;
        while (i11 < length) {
            LazyLayoutItemAnimation lazyLayoutItemAnimation = animations[i11];
            int i13 = i12 + 1;
            if (lazyLayoutItemAnimation != null) {
                lazyLayoutItemAnimation.m856setRawOffsetgyyYBs(IntOffset.m6971plusqkQi6aY(jM6963copyiSbpLlY$default, IntOffset.m6970minusqkQi6aY(t2.mo805getOffsetBjo55l4(i12), jMo805getOffsetBjo55l4)));
            }
            i11++;
            i12 = i13;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void initializeAnimation$default(LazyLayoutItemAnimator lazyLayoutItemAnimator, LazyLayoutMeasuredItem lazyLayoutMeasuredItem, int i10, ItemInfo itemInfo, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            LazyLayoutItemAnimator<T>.ItemInfo itemInfo2 = lazyLayoutItemAnimator.keyToItemInfoMap.get(lazyLayoutMeasuredItem.getKey());
            s.d(itemInfo2);
            itemInfo = itemInfo2;
        }
        lazyLayoutItemAnimator.initializeAnimation(lazyLayoutMeasuredItem, i10, itemInfo);
    }

    private final void removeInfoForKey(Object obj) {
        LazyLayoutItemAnimation[] animations;
        LazyLayoutItemAnimator<T>.ItemInfo itemInfoRemove = this.keyToItemInfoMap.remove(obj);
        if (itemInfoRemove == null || (animations = itemInfoRemove.getAnimations()) == null) {
            return;
        }
        for (LazyLayoutItemAnimation lazyLayoutItemAnimation : animations) {
            if (lazyLayoutItemAnimation != null) {
                lazyLayoutItemAnimation.release();
            }
        }
    }

    private final void startPlacementAnimationsIfNeeded(T t2, boolean z10) {
        LazyLayoutItemAnimator<T>.ItemInfo itemInfo = this.keyToItemInfoMap.get(t2.getKey());
        s.d(itemInfo);
        LazyLayoutItemAnimation[] animations = itemInfo.getAnimations();
        int length = animations.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            LazyLayoutItemAnimation lazyLayoutItemAnimation = animations[i10];
            int i12 = i11 + 1;
            if (lazyLayoutItemAnimation != null) {
                long jMo805getOffsetBjo55l4 = t2.mo805getOffsetBjo55l4(i11);
                long jM853getRawOffsetnOccac = lazyLayoutItemAnimation.m853getRawOffsetnOccac();
                if (!IntOffset.m6966equalsimpl0(jM853getRawOffsetnOccac, LazyLayoutItemAnimation.Companion.m858getNotInitializednOccac()) && !IntOffset.m6966equalsimpl0(jM853getRawOffsetnOccac, jMo805getOffsetBjo55l4)) {
                    lazyLayoutItemAnimation.m849animatePlacementDeltaar5cAso(IntOffset.m6970minusqkQi6aY(jMo805getOffsetBjo55l4, jM853getRawOffsetnOccac), z10);
                }
                lazyLayoutItemAnimation.m856setRawOffsetgyyYBs(jMo805getOffsetBjo55l4);
            }
            i10++;
            i11 = i12;
        }
    }

    public static /* synthetic */ void startPlacementAnimationsIfNeeded$default(LazyLayoutItemAnimator lazyLayoutItemAnimator, LazyLayoutMeasuredItem lazyLayoutMeasuredItem, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        lazyLayoutItemAnimator.startPlacementAnimationsIfNeeded(lazyLayoutMeasuredItem, z10);
    }

    private final int updateAndReturnOffsetFor(int[] iArr, T t2) {
        int lane = t2.getLane();
        int span = t2.getSpan() + lane;
        int iMax = 0;
        while (lane < span) {
            int mainAxisSizeWithSpacings = t2.getMainAxisSizeWithSpacings() + iArr[lane];
            iArr[lane] = mainAxisSizeWithSpacings;
            iMax = Math.max(iMax, mainAxisSizeWithSpacings);
            lane++;
        }
        return iMax;
    }

    public final LazyLayoutItemAnimation getAnimation(Object obj, int i10) {
        LazyLayoutItemAnimation[] animations;
        LazyLayoutItemAnimator<T>.ItemInfo itemInfo = this.keyToItemInfoMap.get(obj);
        if (itemInfo == null || (animations = itemInfo.getAnimations()) == null) {
            return null;
        }
        return animations[i10];
    }

    /* JADX INFO: renamed from: getMinSizeToFitDisappearingItems-YbymL2g, reason: not valid java name */
    public final long m859getMinSizeToFitDisappearingItemsYbymL2g() {
        long jM7015getZeroYbymL2g = IntSize.Companion.m7015getZeroYbymL2g();
        List<LazyLayoutItemAnimation> list = this.disappearingItems;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            LazyLayoutItemAnimation lazyLayoutItemAnimation = list.get(i10);
            GraphicsLayer layer = lazyLayoutItemAnimation.getLayer();
            if (layer != null) {
                jM7015getZeroYbymL2g = IntSizeKt.IntSize(Math.max(IntSize.m7010getWidthimpl(jM7015getZeroYbymL2g), IntSize.m7010getWidthimpl(layer.m4791getSizeYbymL2g()) + IntOffset.m6967getXimpl(lazyLayoutItemAnimation.m853getRawOffsetnOccac())), Math.max(IntSize.m7009getHeightimpl(jM7015getZeroYbymL2g), IntSize.m7009getHeightimpl(layer.m4791getSizeYbymL2g()) + IntOffset.m6968getYimpl(lazyLayoutItemAnimation.m853getRawOffsetnOccac())));
            }
        }
        return jM7015getZeroYbymL2g;
    }

    public final Modifier getModifier() {
        return this.modifier;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v24, types: [androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$ItemInfo] */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v58 */
    /* JADX WARN: Type inference failed for: r34v1, types: [androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$ItemInfo] */
    /* JADX WARN: Type inference failed for: r46v0, types: [java.util.List, java.util.List<T extends androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem>] */
    public final void onMeasured(int i10, int i11, int i12, List<T> list, final LazyLayoutKeyIndexMap lazyLayoutKeyIndexMap, LazyLayoutMeasuredItemProvider<T> lazyLayoutMeasuredItemProvider, boolean z10, boolean z11, int i13, boolean z12, int i14, int i15, c0 c0Var, GraphicsContext graphicsContext) {
        int i16;
        int i17;
        int i18;
        Object[] objArr;
        long[] jArr;
        int i19;
        Object[] objArr2;
        long[] jArr2;
        int i20;
        LazyLayoutItemAnimation[] lazyLayoutItemAnimationArr;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        long[] jArr3;
        long[] jArr4;
        int i26;
        int i27 = i13;
        final LazyLayoutKeyIndexMap lazyLayoutKeyIndexMap2 = this.keyIndexMap;
        this.keyIndexMap = lazyLayoutKeyIndexMap;
        int size = list.size();
        int i28 = 0;
        while (true) {
            if (i28 >= size) {
                if (this.keyToItemInfoMap.isEmpty()) {
                    reset();
                    return;
                }
            } else if (getHasAnimations((LazyLayoutMeasuredItem) list.get(i28))) {
                break;
            } else {
                i28++;
            }
        }
        int i29 = this.firstVisibleIndex;
        LazyLayoutMeasuredItem lazyLayoutMeasuredItem = (LazyLayoutMeasuredItem) m0.C(list);
        this.firstVisibleIndex = lazyLayoutMeasuredItem != null ? lazyLayoutMeasuredItem.getIndex() : 0;
        long jIntOffset = z10 ? IntOffsetKt.IntOffset(0, i10) : IntOffsetKt.IntOffset(i10, 0);
        boolean z13 = z11 || !z12;
        MutableScatterMap<Object, LazyLayoutItemAnimator<T>.ItemInfo> mutableScatterMap = this.keyToItemInfoMap;
        Object[] objArr3 = mutableScatterMap.keys;
        long[] jArr5 = mutableScatterMap.metadata;
        int length = jArr5.length - 2;
        if (length >= 0) {
            int i30 = 0;
            while (true) {
                long j10 = jArr5[i30];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i31 = 8 - ((~(i30 - length)) >>> 31);
                    int i32 = 0;
                    while (i32 < i31) {
                        if ((j10 & 255) < 128) {
                            jArr4 = jArr5;
                            i26 = i32;
                            this.movingAwayKeys.add(objArr3[(i30 << 3) + i32]);
                        } else {
                            jArr4 = jArr5;
                            i26 = i32;
                        }
                        j10 >>= 8;
                        i32 = i26 + 1;
                        jArr5 = jArr4;
                    }
                    jArr3 = jArr5;
                    if (i31 != 8) {
                        break;
                    }
                } else {
                    jArr3 = jArr5;
                }
                if (i30 == length) {
                    break;
                }
                i30++;
                jArr5 = jArr3;
            }
        }
        int size2 = list.size();
        int i33 = 0;
        while (i33 < size2) {
            LazyLayoutMeasuredItem lazyLayoutMeasuredItem2 = (LazyLayoutMeasuredItem) list.get(i33);
            this.movingAwayKeys.remove(lazyLayoutMeasuredItem2.getKey());
            if (getHasAnimations(lazyLayoutMeasuredItem2)) {
                LazyLayoutItemAnimator<T>.ItemInfo itemInfo = this.keyToItemInfoMap.get(lazyLayoutMeasuredItem2.getKey());
                int index = lazyLayoutKeyIndexMap2 != null ? lazyLayoutKeyIndexMap2.getIndex(lazyLayoutMeasuredItem2.getKey()) : -1;
                boolean z14 = index == -1 && lazyLayoutKeyIndexMap2 != null;
                if (itemInfo == null) {
                    LazyLayoutItemAnimator<T>.ItemInfo itemInfo2 = new ItemInfo();
                    ItemInfo.updateAnimation$default(itemInfo2, lazyLayoutMeasuredItem2, c0Var, graphicsContext, i14, i15, 0, 32, null);
                    i21 = size2;
                    this.keyToItemInfoMap.set(lazyLayoutMeasuredItem2.getKey(), itemInfo2);
                    if (lazyLayoutMeasuredItem2.getIndex() == index || index == -1) {
                        long jMo805getOffsetBjo55l4 = lazyLayoutMeasuredItem2.mo805getOffsetBjo55l4(0);
                        initializeAnimation(lazyLayoutMeasuredItem2, lazyLayoutMeasuredItem2.isVertical() ? IntOffset.m6968getYimpl(jMo805getOffsetBjo55l4) : IntOffset.m6967getXimpl(jMo805getOffsetBjo55l4), itemInfo2);
                        if (z14) {
                            LazyLayoutItemAnimation[] animations = itemInfo2.getAnimations();
                            for (LazyLayoutItemAnimation lazyLayoutItemAnimation : animations) {
                                if (lazyLayoutItemAnimation != null) {
                                    lazyLayoutItemAnimation.animateAppearance();
                                }
                            }
                        }
                    } else if (index < i29) {
                        this.movingInFromStartBound.add((T) lazyLayoutMeasuredItem2);
                    } else {
                        this.movingInFromEndBound.add((T) lazyLayoutMeasuredItem2);
                    }
                } else {
                    i21 = size2;
                    if (z13) {
                        ItemInfo.updateAnimation$default(itemInfo, lazyLayoutMeasuredItem2, c0Var, graphicsContext, i14, i15, 0, 32, null);
                        LazyLayoutItemAnimation[] animations2 = itemInfo.getAnimations();
                        int length2 = animations2.length;
                        int i34 = 0;
                        while (i34 < length2) {
                            LazyLayoutItemAnimation lazyLayoutItemAnimation2 = animations2[i34];
                            LazyLayoutItemAnimation[] lazyLayoutItemAnimationArr2 = animations2;
                            int i35 = i29;
                            if (lazyLayoutItemAnimation2 != null) {
                                i24 = i33;
                                i25 = length2;
                                if (!IntOffset.m6966equalsimpl0(lazyLayoutItemAnimation2.m853getRawOffsetnOccac(), LazyLayoutItemAnimation.Companion.m858getNotInitializednOccac())) {
                                    lazyLayoutItemAnimation2.m856setRawOffsetgyyYBs(IntOffset.m6971plusqkQi6aY(lazyLayoutItemAnimation2.m853getRawOffsetnOccac(), jIntOffset));
                                }
                            } else {
                                i24 = i33;
                                i25 = length2;
                            }
                            i34++;
                            animations2 = lazyLayoutItemAnimationArr2;
                            i29 = i35;
                            i33 = i24;
                            length2 = i25;
                        }
                        i22 = i29;
                        i23 = i33;
                        if (z14) {
                            for (LazyLayoutItemAnimation lazyLayoutItemAnimation3 : itemInfo.getAnimations()) {
                                if (lazyLayoutItemAnimation3 != null) {
                                    if (lazyLayoutItemAnimation3.isDisappearanceAnimationInProgress()) {
                                        this.disappearingItems.remove(lazyLayoutItemAnimation3);
                                        DrawModifierNode drawModifierNode = this.displayingNode;
                                        if (drawModifierNode != null) {
                                            DrawModifierNodeKt.invalidateDraw(drawModifierNode);
                                        }
                                    }
                                    lazyLayoutItemAnimation3.animateAppearance();
                                }
                            }
                        }
                        startPlacementAnimationsIfNeeded$default(this, lazyLayoutMeasuredItem2, false, 2, null);
                    }
                }
                i22 = i29;
                i23 = i33;
            } else {
                i21 = size2;
                i22 = i29;
                i23 = i33;
                removeInfoForKey(lazyLayoutMeasuredItem2.getKey());
            }
            i33 = i23 + 1;
            i29 = i22;
            size2 = i21;
        }
        int i36 = 2;
        int[] iArr = new int[i27];
        for (int i37 = 0; i37 < i27; i37++) {
            iArr[i37] = 0;
        }
        if (!z13 || lazyLayoutKeyIndexMap2 == null) {
            i16 = 2;
        } else {
            if (this.movingInFromStartBound.isEmpty()) {
                i16 = 2;
            } else {
                List<T> list2 = this.movingInFromStartBound;
                if (list2.size() > 1) {
                    h0.p(list2, new Comparator() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$onMeasured$$inlined$sortByDescending$1
                        @Override // java.util.Comparator
                        public final int compare(T t2, T t10) {
                            return a.a(Integer.valueOf(lazyLayoutKeyIndexMap2.getIndex(((LazyLayoutMeasuredItem) t10).getKey())), Integer.valueOf(lazyLayoutKeyIndexMap2.getIndex(((LazyLayoutMeasuredItem) t2).getKey())));
                        }
                    });
                }
                List<T> list3 = this.movingInFromStartBound;
                int size3 = list3.size();
                int i38 = 0;
                while (i38 < size3) {
                    T t2 = list3.get(i38);
                    int i39 = i36;
                    initializeAnimation$default(this, t2, i14 - updateAndReturnOffsetFor(iArr, t2), null, 4, null);
                    startPlacementAnimationsIfNeeded$default(this, t2, false, i39, null);
                    i38++;
                    i36 = i39;
                }
                i16 = i36;
                t.s(iArr, 0, 0, 6);
            }
            if (!this.movingInFromEndBound.isEmpty()) {
                List<T> list4 = this.movingInFromEndBound;
                if (list4.size() > 1) {
                    h0.p(list4, new Comparator() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$onMeasured$$inlined$sortBy$1
                        @Override // java.util.Comparator
                        public final int compare(T t10, T t11) {
                            return a.a(Integer.valueOf(lazyLayoutKeyIndexMap2.getIndex(((LazyLayoutMeasuredItem) t10).getKey())), Integer.valueOf(lazyLayoutKeyIndexMap2.getIndex(((LazyLayoutMeasuredItem) t11).getKey())));
                        }
                    });
                }
                List<T> list5 = this.movingInFromEndBound;
                int size4 = list5.size();
                for (int i40 = 0; i40 < size4; i40++) {
                    T t10 = list5.get(i40);
                    initializeAnimation$default(this, t10, (i15 + updateAndReturnOffsetFor(iArr, t10)) - t10.getMainAxisSizeWithSpacings(), null, 4, null);
                    startPlacementAnimationsIfNeeded$default(this, t10, false, i16, null);
                }
                t.s(iArr, 0, 0, 6);
            }
        }
        MutableScatterSet<Object> mutableScatterSet = this.movingAwayKeys;
        Object[] objArr4 = mutableScatterSet.elements;
        long[] jArr6 = mutableScatterSet.metadata;
        int length3 = jArr6.length - i16;
        if (length3 >= 0) {
            int i41 = 0;
            while (true) {
                long j11 = jArr6[i41];
                long[] jArr7 = jArr6;
                Object[] objArr5 = objArr4;
                if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i42 = 8 - ((~(i41 - length3)) >>> 31);
                    int i43 = 0;
                    while (i43 < i42) {
                        if ((j11 & 255) < 128) {
                            Object obj = objArr5[(i41 << 3) + i43];
                            i19 = i43;
                            LazyLayoutItemAnimator<T>.ItemInfo itemInfo3 = this.keyToItemInfoMap.get(obj);
                            s.d(itemInfo3);
                            LazyLayoutItemAnimator<T>.ItemInfo itemInfo4 = itemInfo3;
                            objArr2 = objArr5;
                            int index2 = lazyLayoutKeyIndexMap.getIndex(obj);
                            jArr2 = jArr7;
                            itemInfo4.setSpan(Math.min(i27, itemInfo4.getSpan()));
                            itemInfo4.setLane(Math.min(i27 - itemInfo4.getSpan(), itemInfo4.getLane()));
                            if (index2 == -1) {
                                LazyLayoutItemAnimation[] animations3 = itemInfo4.getAnimations();
                                int length4 = animations3.length;
                                int i44 = 0;
                                boolean z15 = false;
                                int i45 = 0;
                                ?? r22 = itemInfo4;
                                while (i44 < length4) {
                                    ?? r34 = r22;
                                    LazyLayoutItemAnimation lazyLayoutItemAnimation4 = animations3[i44];
                                    int i46 = i45 + 1;
                                    if (lazyLayoutItemAnimation4 != null) {
                                        if (lazyLayoutItemAnimation4.isDisappearanceAnimationInProgress()) {
                                            lazyLayoutItemAnimationArr = animations3;
                                        } else if (lazyLayoutItemAnimation4.isDisappearanceAnimationFinished()) {
                                            lazyLayoutItemAnimation4.release();
                                            r34.getAnimations()[i45] = null;
                                            lazyLayoutItemAnimationArr = animations3;
                                            this.disappearingItems.remove(lazyLayoutItemAnimation4);
                                            DrawModifierNode drawModifierNode2 = this.displayingNode;
                                            if (drawModifierNode2 != null) {
                                                DrawModifierNodeKt.invalidateDraw(drawModifierNode2);
                                            }
                                        } else {
                                            lazyLayoutItemAnimationArr = animations3;
                                            if (lazyLayoutItemAnimation4.getLayer() != null) {
                                                lazyLayoutItemAnimation4.animateDisappearance();
                                            }
                                            if (lazyLayoutItemAnimation4.isDisappearanceAnimationInProgress()) {
                                                this.disappearingItems.add(lazyLayoutItemAnimation4);
                                                DrawModifierNode drawModifierNode3 = this.displayingNode;
                                                if (drawModifierNode3 != null) {
                                                    DrawModifierNodeKt.invalidateDraw(drawModifierNode3);
                                                }
                                            } else {
                                                lazyLayoutItemAnimation4.release();
                                                r34.getAnimations()[i45] = null;
                                                i44++;
                                                i45 = i46;
                                                animations3 = lazyLayoutItemAnimationArr;
                                                r22 = r34;
                                            }
                                        }
                                        z15 = true;
                                        i44++;
                                        i45 = i46;
                                        animations3 = lazyLayoutItemAnimationArr;
                                        r22 = r34;
                                    } else {
                                        lazyLayoutItemAnimationArr = animations3;
                                    }
                                    i44++;
                                    i45 = i46;
                                    animations3 = lazyLayoutItemAnimationArr;
                                    r22 = r34;
                                }
                                if (!z15) {
                                    removeInfoForKey(obj);
                                }
                            } else {
                                Constraints constraintsM860getConstraintsDWUhwKw = itemInfo4.m860getConstraintsDWUhwKw();
                                s.d(constraintsM860getConstraintsDWUhwKw);
                                LazyLayoutMeasuredItem lazyLayoutMeasuredItemMo807getAndMeasurehBUhpc = lazyLayoutMeasuredItemProvider.mo807getAndMeasurehBUhpc(index2, itemInfo4.getLane(), itemInfo4.getSpan(), constraintsM860getConstraintsDWUhwKw.m6798unboximpl());
                                lazyLayoutMeasuredItemMo807getAndMeasurehBUhpc.setNonScrollableItem(true);
                                LazyLayoutItemAnimation[] animations4 = itemInfo4.getAnimations();
                                int length5 = animations4.length;
                                int i47 = 0;
                                while (true) {
                                    if (i47 < length5) {
                                        LazyLayoutItemAnimation lazyLayoutItemAnimation5 = animations4[i47];
                                        int i48 = i47;
                                        if (lazyLayoutItemAnimation5 != null) {
                                            boolean zIsPlacementAnimationInProgress = lazyLayoutItemAnimation5.isPlacementAnimationInProgress();
                                            i20 = length5;
                                            if (zIsPlacementAnimationInProgress) {
                                                break;
                                            }
                                        } else {
                                            i20 = length5;
                                        }
                                        i47 = i48 + 1;
                                        length5 = i20;
                                    } else if (lazyLayoutKeyIndexMap2 == null || index2 != lazyLayoutKeyIndexMap2.getIndex(obj)) {
                                        break;
                                    } else {
                                        removeInfoForKey(obj);
                                    }
                                }
                                itemInfo4.updateAnimation(lazyLayoutMeasuredItemMo807getAndMeasurehBUhpc, c0Var, graphicsContext, i14, i15, itemInfo4.getCrossAxisOffset());
                                if (index2 < this.firstVisibleIndex) {
                                    this.movingAwayToStartBound.add((T) lazyLayoutMeasuredItemMo807getAndMeasurehBUhpc);
                                } else {
                                    this.movingAwayToEndBound.add((T) lazyLayoutMeasuredItemMo807getAndMeasurehBUhpc);
                                }
                            }
                        } else {
                            i19 = i43;
                            objArr2 = objArr5;
                            jArr2 = jArr7;
                        }
                        j11 >>= 8;
                        i27 = i13;
                        i43 = i19 + 1;
                        objArr5 = objArr2;
                        jArr7 = jArr2;
                    }
                    objArr = objArr5;
                    jArr = jArr7;
                    if (i42 != 8) {
                        break;
                    }
                } else {
                    objArr = objArr5;
                    jArr = jArr7;
                }
                if (i41 == length3) {
                    break;
                }
                i41++;
                i27 = i13;
                objArr4 = objArr;
                jArr6 = jArr;
            }
        }
        if (this.movingAwayToStartBound.isEmpty()) {
            i17 = i11;
            i18 = i12;
        } else {
            List<T> list6 = this.movingAwayToStartBound;
            if (list6.size() > 1) {
                h0.p(list6, new Comparator() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$onMeasured$$inlined$sortByDescending$2
                    @Override // java.util.Comparator
                    public final int compare(T t11, T t12) {
                        return a.a(Integer.valueOf(lazyLayoutKeyIndexMap.getIndex(((LazyLayoutMeasuredItem) t12).getKey())), Integer.valueOf(lazyLayoutKeyIndexMap.getIndex(((LazyLayoutMeasuredItem) t11).getKey())));
                    }
                });
            }
            List<T> list7 = this.movingAwayToStartBound;
            int size5 = list7.size();
            for (int i49 = 0; i49 < size5; i49++) {
                T t11 = list7.get(i49);
                LazyLayoutItemAnimator<T>.ItemInfo itemInfo5 = this.keyToItemInfoMap.get(t11.getKey());
                s.d(itemInfo5);
                LazyLayoutItemAnimator<T>.ItemInfo itemInfo6 = itemInfo5;
                t11.position((z11 ? getMainAxisOffset((LazyLayoutMeasuredItem) m0.B(list)) : itemInfo6.getLayoutMinOffset()) - updateAndReturnOffsetFor(iArr, t11), itemInfo6.getCrossAxisOffset(), i11, i12);
                if (z13) {
                    startPlacementAnimationsIfNeeded(t11, true);
                }
            }
            i17 = i11;
            i18 = i12;
            t.s(iArr, 0, 0, 6);
        }
        if (!this.movingAwayToEndBound.isEmpty()) {
            List<T> list8 = this.movingAwayToEndBound;
            if (list8.size() > 1) {
                h0.p(list8, new Comparator() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$onMeasured$$inlined$sortBy$2
                    @Override // java.util.Comparator
                    public final int compare(T t12, T t13) {
                        return a.a(Integer.valueOf(lazyLayoutKeyIndexMap.getIndex(((LazyLayoutMeasuredItem) t12).getKey())), Integer.valueOf(lazyLayoutKeyIndexMap.getIndex(((LazyLayoutMeasuredItem) t13).getKey())));
                    }
                });
            }
            List<T> list9 = this.movingAwayToEndBound;
            int size6 = list9.size();
            for (int i50 = 0; i50 < size6; i50++) {
                T t12 = list9.get(i50);
                LazyLayoutItemAnimator<T>.ItemInfo itemInfo7 = this.keyToItemInfoMap.get(t12.getKey());
                s.d(itemInfo7);
                LazyLayoutItemAnimator<T>.ItemInfo itemInfo8 = itemInfo7;
                t12.position((z11 ? getMainAxisOffset((LazyLayoutMeasuredItem) m0.H(list)) : itemInfo8.getLayoutMaxOffset() - t12.getMainAxisSizeWithSpacings()) + updateAndReturnOffsetFor(iArr, t12), itemInfo8.getCrossAxisOffset(), i17, i18);
                if (z13) {
                    startPlacementAnimationsIfNeeded(t12, true);
                }
            }
        }
        List<T> list10 = this.movingAwayToStartBound;
        s.g(list10, "<this>");
        Collections.reverse(list10);
        list.addAll(0, list10);
        list.addAll(this.movingAwayToEndBound);
        this.movingInFromStartBound.clear();
        this.movingInFromEndBound.clear();
        this.movingAwayToStartBound.clear();
        this.movingAwayToEndBound.clear();
        this.movingAwayKeys.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void reset() {
        /*
            r14 = this;
            androidx.collection.MutableScatterMap<java.lang.Object, androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<T>$ItemInfo> r0 = r14.keyToItemInfoMap
            boolean r0 = r0.isNotEmpty()
            if (r0 == 0) goto L63
            androidx.collection.MutableScatterMap<java.lang.Object, androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<T>$ItemInfo> r0 = r14.keyToItemInfoMap
            java.lang.Object[] r1 = r0.values
            long[] r0 = r0.metadata
            int r2 = r0.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L5e
            r3 = 0
            r4 = r3
        L15:
            r5 = r0[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L59
            int r7 = r4 - r2
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L2f:
            if (r9 >= r7) goto L57
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.32E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L53
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$ItemInfo r10 = (androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator.ItemInfo) r10
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation[] r10 = r10.getAnimations()
            int r11 = r10.length
            r12 = r3
        L47:
            if (r12 >= r11) goto L53
            r13 = r10[r12]
            if (r13 == 0) goto L50
            r13.release()
        L50:
            int r12 = r12 + 1
            goto L47
        L53:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L2f
        L57:
            if (r7 != r8) goto L5e
        L59:
            if (r4 == r2) goto L5e
            int r4 = r4 + 1
            goto L15
        L5e:
            androidx.collection.MutableScatterMap<java.lang.Object, androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<T>$ItemInfo> r0 = r14.keyToItemInfoMap
            r0.clear()
        L63:
            androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap$Empty r0 = androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap.Empty
            r14.keyIndexMap = r0
            r0 = -1
            r14.firstVisibleIndex = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator.reset():void");
    }
}
