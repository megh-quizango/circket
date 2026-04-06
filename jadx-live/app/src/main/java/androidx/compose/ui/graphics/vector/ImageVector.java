package androidx.compose.ui.graphics.vector;

import androidx.compose.foundation.b;
import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.unit.Dp;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import d9.e;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@Immutable
public final class ImageVector {
    public static final int $stable = 0;
    public static final Companion Companion;
    private static int imageVectorCount;
    private static final Object lock;
    private final boolean autoMirror;
    private final float defaultHeight;
    private final float defaultWidth;
    private final int genId;
    private final String name;
    private final VectorGroup root;
    private final int tintBlendMode;
    private final long tintColor;
    private final float viewportHeight;
    private final float viewportWidth;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @StabilityInferred(parameters = 0)
    public static final class Builder {
        public static final int $stable = 8;
        private final boolean autoMirror;
        private final float defaultHeight;
        private final float defaultWidth;
        private boolean isConsumed;
        private final String name;
        private final ArrayList<GroupParams> nodes;
        private GroupParams root;
        private final int tintBlendMode;
        private final long tintColor;
        private final float viewportHeight;
        private final float viewportWidth;

        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        public static final class GroupParams {
            private List<VectorNode> children;
            private List<? extends PathNode> clipPathData;
            private String name;
            private float pivotX;
            private float pivotY;
            private float rotate;
            private float scaleX;
            private float scaleY;
            private float translationX;
            private float translationY;

            public GroupParams() {
                this(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, AnalyticsListener.EVENT_DRM_KEYS_LOADED, null);
            }

            public final List<VectorNode> getChildren() {
                return this.children;
            }

            public final List<PathNode> getClipPathData() {
                return this.clipPathData;
            }

            public final String getName() {
                return this.name;
            }

            public final float getPivotX() {
                return this.pivotX;
            }

            public final float getPivotY() {
                return this.pivotY;
            }

            public final float getRotate() {
                return this.rotate;
            }

            public final float getScaleX() {
                return this.scaleX;
            }

            public final float getScaleY() {
                return this.scaleY;
            }

            public final float getTranslationX() {
                return this.translationX;
            }

            public final float getTranslationY() {
                return this.translationY;
            }

            public final void setChildren(List<VectorNode> list) {
                this.children = list;
            }

            public final void setClipPathData(List<? extends PathNode> list) {
                this.clipPathData = list;
            }

            public final void setName(String str) {
                this.name = str;
            }

            public final void setPivotX(float f) {
                this.pivotX = f;
            }

            public final void setPivotY(float f) {
                this.pivotY = f;
            }

            public final void setRotate(float f) {
                this.rotate = f;
            }

            public final void setScaleX(float f) {
                this.scaleX = f;
            }

            public final void setScaleY(float f) {
                this.scaleY = f;
            }

            public final void setTranslationX(float f) {
                this.translationX = f;
            }

            public final void setTranslationY(float f) {
                this.translationY = f;
            }

            public GroupParams(String str, float f, float f8, float f10, float f11, float f12, float f13, float f14, List<? extends PathNode> list, List<VectorNode> list2) {
                this.name = str;
                this.rotate = f;
                this.pivotX = f8;
                this.pivotY = f10;
                this.scaleX = f11;
                this.scaleY = f12;
                this.translationX = f13;
                this.translationY = f14;
                this.clipPathData = list;
                this.children = list2;
            }

            public /* synthetic */ GroupParams(String str, float f, float f8, float f10, float f11, float f12, float f13, float f14, List list, List list2, int i10, k kVar) {
                this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? 0.0f : f, (i10 & 4) != 0 ? 0.0f : f8, (i10 & 8) != 0 ? 0.0f : f10, (i10 & 16) != 0 ? 1.0f : f11, (i10 & 32) != 0 ? 1.0f : f12, (i10 & 64) != 0 ? 0.0f : f13, (i10 & 128) != 0 ? 0.0f : f14, (i10 & 256) != 0 ? VectorKt.getEmptyPath() : list, (i10 & 512) != 0 ? new ArrayList() : list2);
            }
        }

        @e
        public /* synthetic */ Builder(String str, float f, float f8, float f10, float f11, long j10, int i10, k kVar) {
            this(str, f, f8, f10, f11, j10, i10);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Builder addGroup$default(Builder builder, String str, float f, float f8, float f10, float f11, float f12, float f13, float f14, List list, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = "";
            }
            if ((i10 & 2) != 0) {
                f = 0.0f;
            }
            if ((i10 & 4) != 0) {
                f8 = 0.0f;
            }
            if ((i10 & 8) != 0) {
                f10 = 0.0f;
            }
            if ((i10 & 16) != 0) {
                f11 = 1.0f;
            }
            if ((i10 & 32) != 0) {
                f12 = 1.0f;
            }
            if ((i10 & 64) != 0) {
                f13 = 0.0f;
            }
            if ((i10 & 128) != 0) {
                f14 = 0.0f;
            }
            if ((i10 & 256) != 0) {
                list = VectorKt.getEmptyPath();
            }
            float f15 = f14;
            List list2 = list;
            float f16 = f13;
            float f17 = f11;
            return builder.addGroup(str, f, f8, f10, f17, f12, f16, f15, list2);
        }

        /* JADX INFO: renamed from: addPath-oIyEayM$default, reason: not valid java name */
        public static /* synthetic */ Builder m4857addPathoIyEayM$default(Builder builder, List list, int i10, String str, Brush brush, float f, Brush brush2, float f8, float f10, int i11, int i12, float f11, float f12, float f13, float f14, int i13, Object obj) {
            return builder.m4858addPathoIyEayM(list, (i13 & 2) != 0 ? VectorKt.getDefaultFillType() : i10, (i13 & 4) != 0 ? "" : str, (i13 & 8) != 0 ? null : brush, (i13 & 16) != 0 ? 1.0f : f, (i13 & 32) == 0 ? brush2 : null, (i13 & 64) != 0 ? 1.0f : f8, (i13 & 128) != 0 ? 0.0f : f10, (i13 & 256) != 0 ? VectorKt.getDefaultStrokeLineCap() : i11, (i13 & 512) != 0 ? VectorKt.getDefaultStrokeLineJoin() : i12, (i13 & 1024) != 0 ? 4.0f : f11, (i13 & 2048) != 0 ? 0.0f : f12, (i13 & 4096) == 0 ? f13 : 1.0f, (i13 & 8192) != 0 ? 0.0f : f14);
        }

        private final VectorGroup asVectorGroup(GroupParams groupParams) {
            return new VectorGroup(groupParams.getName(), groupParams.getRotate(), groupParams.getPivotX(), groupParams.getPivotY(), groupParams.getScaleX(), groupParams.getScaleY(), groupParams.getTranslationX(), groupParams.getTranslationY(), groupParams.getClipPathData(), groupParams.getChildren());
        }

        private final void ensureNotConsumed() {
            if (this.isConsumed) {
                InlineClassHelperKt.throwIllegalStateException("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
            }
        }

        private final GroupParams getCurrentGroup() {
            return (GroupParams) ImageVectorKt.peek(this.nodes);
        }

        public final Builder addGroup(String str, float f, float f8, float f10, float f11, float f12, float f13, float f14, List<? extends PathNode> list) {
            ensureNotConsumed();
            ImageVectorKt.push(this.nodes, new GroupParams(str, f, f8, f10, f11, f12, f13, f14, list, null, 512, null));
            return this;
        }

        /* JADX INFO: renamed from: addPath-oIyEayM, reason: not valid java name */
        public final Builder m4858addPathoIyEayM(List<? extends PathNode> list, int i10, String str, Brush brush, float f, Brush brush2, float f8, float f10, int i11, int i12, float f11, float f12, float f13, float f14) {
            ensureNotConsumed();
            getCurrentGroup().getChildren().add(new VectorPath(str, list, i10, brush, f, brush2, f8, f10, i11, i12, f11, f12, f13, f14, null));
            return this;
        }

        public final ImageVector build() {
            ensureNotConsumed();
            while (this.nodes.size() > 1) {
                clearGroup();
            }
            ImageVector imageVector = new ImageVector(this.name, this.defaultWidth, this.defaultHeight, this.viewportWidth, this.viewportHeight, asVectorGroup(this.root), this.tintColor, this.tintBlendMode, this.autoMirror, 0, 512, null);
            this.isConsumed = true;
            return imageVector;
        }

        public final Builder clearGroup() {
            ensureNotConsumed();
            getCurrentGroup().getChildren().add(asVectorGroup((GroupParams) ImageVectorKt.pop(this.nodes)));
            return this;
        }

        public /* synthetic */ Builder(String str, float f, float f8, float f10, float f11, long j10, int i10, boolean z10, k kVar) {
            this(str, f, f8, f10, f11, j10, i10, z10);
        }

        private Builder(String str, float f, float f8, float f10, float f11, long j10, int i10, boolean z10) {
            this.name = str;
            this.defaultWidth = f;
            this.defaultHeight = f8;
            this.viewportWidth = f10;
            this.viewportHeight = f11;
            this.tintColor = j10;
            this.tintBlendMode = i10;
            this.autoMirror = z10;
            ArrayList<GroupParams> arrayList = new ArrayList<>();
            this.nodes = arrayList;
            GroupParams groupParams = new GroupParams(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, AnalyticsListener.EVENT_DRM_KEYS_LOADED, null);
            this.root = groupParams;
            ImageVectorKt.push(arrayList, groupParams);
        }

        public /* synthetic */ Builder(String str, float f, float f8, float f10, float f11, long j10, int i10, boolean z10, int i11, k kVar) {
            this((i11 & 1) != 0 ? "" : str, f, f8, f10, f11, (i11 & 32) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j10, (i11 & 64) != 0 ? BlendMode.Companion.m4071getSrcIn0nO6VwU() : i10, (i11 & 128) != 0 ? false : z10, (k) null);
        }

        public /* synthetic */ Builder(String str, float f, float f8, float f10, float f11, long j10, int i10, int i11, k kVar) {
            this((i11 & 1) != 0 ? "" : str, f, f8, f10, f11, (i11 & 32) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j10, (i11 & 64) != 0 ? BlendMode.Companion.m4071getSrcIn0nO6VwU() : i10, (k) null);
        }

        private Builder(String str, float f, float f8, float f10, float f11, long j10, int i10) {
            this(str, f, f8, f10, f11, j10, i10, false, (k) null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        public final int generateImageVectorId$ui_release() {
            int i10;
            synchronized (ImageVector.lock) {
                i10 = ImageVector.imageVectorCount;
                ImageVector.imageVectorCount = i10 + 1;
            }
            return i10;
        }

        private Companion() {
        }
    }

    static {
        Companion companion = new Companion(null);
        Companion = companion;
        lock = companion;
    }

    public /* synthetic */ ImageVector(String str, float f, float f8, float f10, float f11, VectorGroup vectorGroup, long j10, int i10, boolean z10, int i11, k kVar) {
        this(str, f, f8, f10, f11, vectorGroup, j10, i10, z10, i11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageVector)) {
            return false;
        }
        ImageVector imageVector = (ImageVector) obj;
        return s.b(this.name, imageVector.name) && Dp.m6844equalsimpl0(this.defaultWidth, imageVector.defaultWidth) && Dp.m6844equalsimpl0(this.defaultHeight, imageVector.defaultHeight) && this.viewportWidth == imageVector.viewportWidth && this.viewportHeight == imageVector.viewportHeight && s.b(this.root, imageVector.root) && Color.m4133equalsimpl0(this.tintColor, imageVector.tintColor) && BlendMode.m4042equalsimpl0(this.tintBlendMode, imageVector.tintBlendMode) && this.autoMirror == imageVector.autoMirror;
    }

    public final boolean getAutoMirror() {
        return this.autoMirror;
    }

    /* JADX INFO: renamed from: getDefaultHeight-D9Ej5fM, reason: not valid java name */
    public final float m4853getDefaultHeightD9Ej5fM() {
        return this.defaultHeight;
    }

    /* JADX INFO: renamed from: getDefaultWidth-D9Ej5fM, reason: not valid java name */
    public final float m4854getDefaultWidthD9Ej5fM() {
        return this.defaultWidth;
    }

    public final int getGenId$ui_release() {
        return this.genId;
    }

    public final String getName() {
        return this.name;
    }

    public final VectorGroup getRoot() {
        return this.root;
    }

    /* JADX INFO: renamed from: getTintBlendMode-0nO6VwU, reason: not valid java name */
    public final int m4855getTintBlendMode0nO6VwU() {
        return this.tintBlendMode;
    }

    /* JADX INFO: renamed from: getTintColor-0d7_KjU, reason: not valid java name */
    public final long m4856getTintColor0d7_KjU() {
        return this.tintColor;
    }

    public final float getViewportHeight() {
        return this.viewportHeight;
    }

    public final float getViewportWidth() {
        return this.viewportWidth;
    }

    public int hashCode() {
        return Boolean.hashCode(this.autoMirror) + ((BlendMode.m4043hashCodeimpl(this.tintBlendMode) + b.e(this.tintColor, (this.root.hashCode() + a5.a.b(this.viewportHeight, a5.a.b(this.viewportWidth, b.b(this.defaultHeight, b.b(this.defaultWidth, this.name.hashCode() * 31, 31), 31), 31), 31)) * 31, 31)) * 31);
    }

    private ImageVector(String str, float f, float f8, float f10, float f11, VectorGroup vectorGroup, long j10, int i10, boolean z10, int i11) {
        this.name = str;
        this.defaultWidth = f;
        this.defaultHeight = f8;
        this.viewportWidth = f10;
        this.viewportHeight = f11;
        this.root = vectorGroup;
        this.tintColor = j10;
        this.tintBlendMode = i10;
        this.autoMirror = z10;
        this.genId = i11;
    }

    public /* synthetic */ ImageVector(String str, float f, float f8, float f10, float f11, VectorGroup vectorGroup, long j10, int i10, boolean z10, int i11, int i12, k kVar) {
        this(str, f, f8, f10, f11, vectorGroup, j10, i10, z10, (i12 & 512) != 0 ? Companion.generateImageVectorId$ui_release() : i11, null);
    }
}
