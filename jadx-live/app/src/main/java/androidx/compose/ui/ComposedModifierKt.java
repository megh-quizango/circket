package androidx.compose.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectableValueKt;
import kotlin.jvm.internal.t;
import s9.c;
import s9.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ComposedModifierKt {

    /* JADX INFO: renamed from: androidx.compose.ui.ComposedModifierKt$materializeImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements c {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1);
        }

        @Override // s9.c
        public final Boolean invoke(Modifier.Element element) {
            return Boolean.valueOf(!(element instanceof ComposedModifier));
        }
    }

    public static final Modifier composed(Modifier modifier, c cVar, f fVar) {
        return modifier.then(new ComposedModifier(cVar, fVar));
    }

    public static /* synthetic */ Modifier composed$default(Modifier modifier, c cVar, f fVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cVar = InspectableValueKt.getNoInspectorInfo();
        }
        return composed(modifier, cVar, fVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Modifier materializeImpl(Composer composer, Modifier modifier) {
        if (modifier.all(AnonymousClass1.INSTANCE)) {
            return modifier;
        }
        composer.startReplaceableGroup(1219399079);
        Modifier modifier2 = (Modifier) modifier.foldIn(Modifier.Companion, new ComposedModifierKt$materializeImpl$result$1(composer));
        composer.endReplaceableGroup();
        return modifier2;
    }

    public static final Modifier materializeModifier(Composer composer, Modifier modifier) {
        composer.startReplaceGroup(439770924);
        Modifier modifierMaterializeImpl = materializeImpl(composer, modifier);
        composer.endReplaceGroup();
        return modifierMaterializeImpl;
    }

    public static final Modifier materializeWithCompositionLocalInjectionInternal(Composer composer, Modifier modifier) {
        return modifier == Modifier.Companion ? modifier : materializeModifier(composer, new CompositionLocalMapInjectionElement(composer.getCurrentCompositionLocalMap()).then(modifier));
    }

    public static final Modifier composed(Modifier modifier, String str, Object obj, c cVar, f fVar) {
        return modifier.then(new KeyedComposedModifier1(str, obj, cVar, fVar));
    }

    public static final Modifier composed(Modifier modifier, String str, Object obj, Object obj2, c cVar, f fVar) {
        return modifier.then(new KeyedComposedModifier2(str, obj, obj2, cVar, fVar));
    }

    public static /* synthetic */ Modifier composed$default(Modifier modifier, String str, Object obj, c cVar, f fVar, int i10, Object obj2) {
        if ((i10 & 4) != 0) {
            cVar = InspectableValueKt.getNoInspectorInfo();
        }
        return composed(modifier, str, obj, cVar, fVar);
    }

    public static final Modifier composed(Modifier modifier, String str, Object obj, Object obj2, Object obj3, c cVar, f fVar) {
        return modifier.then(new KeyedComposedModifier3(str, obj, obj2, obj3, cVar, fVar));
    }

    public static final Modifier composed(Modifier modifier, String str, Object[] objArr, c cVar, f fVar) {
        return modifier.then(new KeyedComposedModifierN(str, objArr, cVar, fVar));
    }

    public static /* synthetic */ Modifier composed$default(Modifier modifier, String str, Object obj, Object obj2, c cVar, f fVar, int i10, Object obj3) {
        if ((i10 & 8) != 0) {
            cVar = InspectableValueKt.getNoInspectorInfo();
        }
        return composed(modifier, str, obj, obj2, cVar, fVar);
    }

    public static /* synthetic */ Modifier composed$default(Modifier modifier, String str, Object obj, Object obj2, Object obj3, c cVar, f fVar, int i10, Object obj4) {
        if ((i10 & 16) != 0) {
            cVar = InspectableValueKt.getNoInspectorInfo();
        }
        return composed(modifier, str, obj, obj2, obj3, cVar, fVar);
    }

    public static /* synthetic */ Modifier composed$default(Modifier modifier, String str, Object[] objArr, c cVar, f fVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            cVar = InspectableValueKt.getNoInspectorInfo();
        }
        return composed(modifier, str, objArr, cVar, fVar);
    }
}
