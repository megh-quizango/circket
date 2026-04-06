package androidx.navigation.ui;

import android.view.Menu;
import androidx.customview.widget.Openable;
import androidx.navigation.NavGraph;
import androidx.navigation.ui.AppBarConfiguration;
import java.util.Set;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import s9.a;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class AppBarConfigurationKt {

    /* JADX INFO: renamed from: androidx.navigation.ui.AppBarConfigurationKt$AppBarConfiguration$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements a {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(0);
        }

        @Override // s9.a
        public /* bridge */ /* synthetic */ Object invoke() {
            return Boolean.valueOf(m7159invoke());
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final boolean m7159invoke() {
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.navigation.ui.AppBarConfigurationKt$AppBarConfiguration$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass2 extends t implements a {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(0);
        }

        @Override // s9.a
        public /* bridge */ /* synthetic */ Object invoke() {
            return Boolean.valueOf(m7160invoke());
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final boolean m7160invoke() {
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.navigation.ui.AppBarConfigurationKt$AppBarConfiguration$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass3 extends t implements a {
        public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

        public AnonymousClass3() {
            super(0);
        }

        @Override // s9.a
        public /* bridge */ /* synthetic */ Object invoke() {
            return Boolean.valueOf(m7161invoke());
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final boolean m7161invoke() {
            return false;
        }
    }

    public static final AppBarConfiguration AppBarConfiguration(NavGraph navGraph, Openable openable, a fallbackOnNavigateUpListener) {
        s.h(navGraph, "navGraph");
        s.h(fallbackOnNavigateUpListener, "fallbackOnNavigateUpListener");
        AppBarConfiguration appBarConfigurationBuild = new AppBarConfiguration.Builder(navGraph).setOpenableLayout(openable).setFallbackOnNavigateUpListener(new AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0(fallbackOnNavigateUpListener)).build();
        s.c(appBarConfigurationBuild, "AppBarConfiguration.Buil…eUpListener)\n    .build()");
        return appBarConfigurationBuild;
    }

    public static /* synthetic */ AppBarConfiguration AppBarConfiguration$default(NavGraph navGraph, Openable openable, a fallbackOnNavigateUpListener, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            openable = null;
        }
        if ((i10 & 4) != 0) {
            fallbackOnNavigateUpListener = AnonymousClass1.INSTANCE;
        }
        s.h(navGraph, "navGraph");
        s.h(fallbackOnNavigateUpListener, "fallbackOnNavigateUpListener");
        AppBarConfiguration appBarConfigurationBuild = new AppBarConfiguration.Builder(navGraph).setOpenableLayout(openable).setFallbackOnNavigateUpListener(new AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0(fallbackOnNavigateUpListener)).build();
        s.c(appBarConfigurationBuild, "AppBarConfiguration.Buil…eUpListener)\n    .build()");
        return appBarConfigurationBuild;
    }

    public static final AppBarConfiguration AppBarConfiguration(Menu topLevelMenu, Openable openable, a fallbackOnNavigateUpListener) {
        s.h(topLevelMenu, "topLevelMenu");
        s.h(fallbackOnNavigateUpListener, "fallbackOnNavigateUpListener");
        AppBarConfiguration appBarConfigurationBuild = new AppBarConfiguration.Builder(topLevelMenu).setOpenableLayout(openable).setFallbackOnNavigateUpListener(new AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0(fallbackOnNavigateUpListener)).build();
        s.c(appBarConfigurationBuild, "AppBarConfiguration.Buil…eUpListener)\n    .build()");
        return appBarConfigurationBuild;
    }

    public static /* synthetic */ AppBarConfiguration AppBarConfiguration$default(Menu topLevelMenu, Openable openable, a fallbackOnNavigateUpListener, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            openable = null;
        }
        if ((i10 & 4) != 0) {
            fallbackOnNavigateUpListener = AnonymousClass2.INSTANCE;
        }
        s.h(topLevelMenu, "topLevelMenu");
        s.h(fallbackOnNavigateUpListener, "fallbackOnNavigateUpListener");
        AppBarConfiguration appBarConfigurationBuild = new AppBarConfiguration.Builder(topLevelMenu).setOpenableLayout(openable).setFallbackOnNavigateUpListener(new AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0(fallbackOnNavigateUpListener)).build();
        s.c(appBarConfigurationBuild, "AppBarConfiguration.Buil…eUpListener)\n    .build()");
        return appBarConfigurationBuild;
    }

    public static final AppBarConfiguration AppBarConfiguration(Set<Integer> topLevelDestinationIds, Openable openable, a fallbackOnNavigateUpListener) {
        s.h(topLevelDestinationIds, "topLevelDestinationIds");
        s.h(fallbackOnNavigateUpListener, "fallbackOnNavigateUpListener");
        AppBarConfiguration appBarConfigurationBuild = new AppBarConfiguration.Builder(topLevelDestinationIds).setOpenableLayout(openable).setFallbackOnNavigateUpListener(new AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0(fallbackOnNavigateUpListener)).build();
        s.c(appBarConfigurationBuild, "AppBarConfiguration.Buil…eUpListener)\n    .build()");
        return appBarConfigurationBuild;
    }

    public static /* synthetic */ AppBarConfiguration AppBarConfiguration$default(Set topLevelDestinationIds, Openable openable, a fallbackOnNavigateUpListener, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            openable = null;
        }
        if ((i10 & 4) != 0) {
            fallbackOnNavigateUpListener = AnonymousClass3.INSTANCE;
        }
        s.h(topLevelDestinationIds, "topLevelDestinationIds");
        s.h(fallbackOnNavigateUpListener, "fallbackOnNavigateUpListener");
        AppBarConfiguration appBarConfigurationBuild = new AppBarConfiguration.Builder((Set<Integer>) topLevelDestinationIds).setOpenableLayout(openable).setFallbackOnNavigateUpListener(new AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0(fallbackOnNavigateUpListener)).build();
        s.c(appBarConfigurationBuild, "AppBarConfiguration.Buil…eUpListener)\n    .build()");
        return appBarConfigurationBuild;
    }
}
