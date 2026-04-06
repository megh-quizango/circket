package androidx.compose.ui.graphics.vector;

import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.vector.ImageVector;
import java.util.ArrayList;
import java.util.List;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ImageVectorKt {
    public static final ImageVector.Builder group(ImageVector.Builder builder, String str, float f, float f8, float f10, float f11, float f12, float f13, float f14, List<? extends PathNode> list, c cVar) {
        builder.addGroup(str, f, f8, f10, f11, f12, f13, f14, list);
        cVar.invoke(builder);
        builder.clearGroup();
        return builder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ImageVector.Builder group$default(ImageVector.Builder builder, String str, float f, float f8, float f10, float f11, float f12, float f13, float f14, List list, c cVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "";
        }
        String str2 = str;
        if ((i10 & 2) != 0) {
            f = 0.0f;
        }
        builder.addGroup(str2, f, (i10 & 4) != 0 ? 0.0f : f8, (i10 & 8) != 0 ? 0.0f : f10, (i10 & 16) != 0 ? 1.0f : f11, (i10 & 32) != 0 ? 1.0f : f12, (i10 & 64) != 0 ? 0.0f : f13, (i10 & 128) != 0 ? 0.0f : f14, (i10 & 256) != 0 ? VectorKt.getEmptyPath() : list);
        cVar.invoke(builder);
        builder.clearGroup();
        return builder;
    }

    /* JADX INFO: renamed from: path-R_LF-3I, reason: not valid java name */
    public static final ImageVector.Builder m4859pathR_LF3I(ImageVector.Builder builder, String str, Brush brush, float f, Brush brush2, float f8, float f10, int i10, int i11, float f11, int i12, c cVar) {
        PathBuilder pathBuilder = new PathBuilder();
        cVar.invoke(pathBuilder);
        return ImageVector.Builder.m4857addPathoIyEayM$default(builder, pathBuilder.getNodes(), i12, str, brush, f, brush2, f8, f10, i10, i11, f11, 0.0f, 0.0f, 0.0f, 14336, null);
    }

    /* JADX INFO: renamed from: path-R_LF-3I$default, reason: not valid java name */
    public static /* synthetic */ ImageVector.Builder m4860pathR_LF3I$default(ImageVector.Builder builder, String str, Brush brush, float f, Brush brush2, float f8, float f10, int i10, int i11, float f11, int i12, c cVar, int i13, Object obj) {
        String str2 = (i13 & 1) != 0 ? "" : str;
        Brush brush3 = (i13 & 2) != 0 ? null : brush;
        float f12 = (i13 & 4) != 0 ? 1.0f : f;
        Brush brush4 = (i13 & 8) != 0 ? null : brush2;
        float f13 = (i13 & 16) != 0 ? 1.0f : f8;
        float f14 = (i13 & 32) != 0 ? 0.0f : f10;
        int defaultStrokeLineCap = (i13 & 64) != 0 ? VectorKt.getDefaultStrokeLineCap() : i10;
        int defaultStrokeLineJoin = (i13 & 128) != 0 ? VectorKt.getDefaultStrokeLineJoin() : i11;
        float f15 = (i13 & 256) != 0 ? 4.0f : f11;
        int defaultFillType = (i13 & 512) != 0 ? VectorKt.getDefaultFillType() : i12;
        PathBuilder pathBuilder = new PathBuilder();
        cVar.invoke(pathBuilder);
        return ImageVector.Builder.m4857addPathoIyEayM$default(builder, pathBuilder.getNodes(), defaultFillType, str2, brush3, f12, brush4, f13, f14, defaultStrokeLineCap, defaultStrokeLineJoin, f15, 0.0f, 0.0f, 0.0f, 14336, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> T peek(ArrayList<T> arrayList) {
        return (T) a.g(arrayList, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> T pop(ArrayList<T> arrayList) {
        return arrayList.remove(arrayList.size() - 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> boolean push(ArrayList<T> arrayList, T t2) {
        return arrayList.add(t2);
    }
}
