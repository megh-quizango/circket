package androidx.core.view;

import android.view.ViewParent;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public /* synthetic */ class ViewKt$ancestors$1 extends kotlin.jvm.internal.p implements s9.c {
    public static final ViewKt$ancestors$1 INSTANCE = new ViewKt$ancestors$1();

    public ViewKt$ancestors$1() {
        super(1, ViewParent.class, "getParent", "getParent()Landroid/view/ViewParent;", 0);
    }

    @Override // s9.c
    public final ViewParent invoke(ViewParent viewParent) {
        return viewParent.getParent();
    }
}
