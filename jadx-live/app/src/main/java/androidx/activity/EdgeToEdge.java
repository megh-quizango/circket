package androidx.activity;

import android.content.res.Resources;
import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.Window;
import androidx.activity.SystemBarStyle;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class EdgeToEdge {
    private static EdgeToEdgeImpl Impl;
    private static final int DefaultLightScrim = Color.argb(230, 255, 255, 255);
    private static final int DefaultDarkScrim = Color.argb(128, 27, 27, 27);

    public static final void enable(ComponentActivity componentActivity) {
        kotlin.jvm.internal.s.g(componentActivity, "<this>");
        enable$default(componentActivity, null, null, 3, null);
    }

    public static /* synthetic */ void enable$default(ComponentActivity componentActivity, SystemBarStyle systemBarStyle, SystemBarStyle systemBarStyle2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            systemBarStyle = SystemBarStyle.Companion.auto$default(SystemBarStyle.Companion, 0, 0, null, 4, null);
        }
        if ((i10 & 2) != 0) {
            systemBarStyle2 = SystemBarStyle.Companion.auto$default(SystemBarStyle.Companion, DefaultLightScrim, DefaultDarkScrim, null, 4, null);
        }
        enable(componentActivity, systemBarStyle, systemBarStyle2);
    }

    public static final int getDefaultDarkScrim() {
        return DefaultDarkScrim;
    }

    @VisibleForTesting
    public static /* synthetic */ void getDefaultDarkScrim$annotations() {
    }

    public static final int getDefaultLightScrim() {
        return DefaultLightScrim;
    }

    @VisibleForTesting
    public static /* synthetic */ void getDefaultLightScrim$annotations() {
    }

    public static final void enable(ComponentActivity componentActivity, SystemBarStyle statusBarStyle) {
        kotlin.jvm.internal.s.g(componentActivity, "<this>");
        kotlin.jvm.internal.s.g(statusBarStyle, "statusBarStyle");
        enable$default(componentActivity, statusBarStyle, null, 2, null);
    }

    public static final void enable(ComponentActivity componentActivity, SystemBarStyle statusBarStyle, SystemBarStyle navigationBarStyle) {
        kotlin.jvm.internal.s.g(componentActivity, "<this>");
        kotlin.jvm.internal.s.g(statusBarStyle, "statusBarStyle");
        kotlin.jvm.internal.s.g(navigationBarStyle, "navigationBarStyle");
        View decorView = componentActivity.getWindow().getDecorView();
        kotlin.jvm.internal.s.f(decorView, "getDecorView(...)");
        s9.c detectDarkMode$activity = statusBarStyle.getDetectDarkMode$activity();
        Resources resources = decorView.getResources();
        kotlin.jvm.internal.s.f(resources, "getResources(...)");
        boolean zBooleanValue = ((Boolean) detectDarkMode$activity.invoke(resources)).booleanValue();
        s9.c detectDarkMode$activity2 = navigationBarStyle.getDetectDarkMode$activity();
        Resources resources2 = decorView.getResources();
        kotlin.jvm.internal.s.f(resources2, "getResources(...)");
        boolean zBooleanValue2 = ((Boolean) detectDarkMode$activity2.invoke(resources2)).booleanValue();
        EdgeToEdgeImpl edgeToEdgeApi23 = Impl;
        if (edgeToEdgeApi23 == null) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 35) {
                edgeToEdgeApi23 = new EdgeToEdgeApi35();
            } else if (i10 >= 30) {
                edgeToEdgeApi23 = new EdgeToEdgeApi30();
            } else if (i10 >= 29) {
                edgeToEdgeApi23 = new EdgeToEdgeApi29();
            } else if (i10 >= 28) {
                edgeToEdgeApi23 = new EdgeToEdgeApi28();
            } else if (i10 >= 26) {
                edgeToEdgeApi23 = new EdgeToEdgeApi26();
            } else {
                edgeToEdgeApi23 = new EdgeToEdgeApi23();
            }
            Impl = edgeToEdgeApi23;
        }
        EdgeToEdgeImpl edgeToEdgeImpl = edgeToEdgeApi23;
        Window window = componentActivity.getWindow();
        kotlin.jvm.internal.s.f(window, "getWindow(...)");
        edgeToEdgeImpl.setUp(statusBarStyle, navigationBarStyle, window, decorView, zBooleanValue, zBooleanValue2);
        Window window2 = componentActivity.getWindow();
        kotlin.jvm.internal.s.f(window2, "getWindow(...)");
        edgeToEdgeImpl.adjustLayoutInDisplayCutoutMode(window2);
    }
}
