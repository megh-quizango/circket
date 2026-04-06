package androidx.compose.ui.focus;

import androidx.compose.ui.Modifier;
import d9.e;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class FocusOrderModifierKt {

    /* JADX INFO: renamed from: androidx.compose.ui.focus.FocusOrderModifierKt$focusOrder$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements c {
        final /* synthetic */ FocusOrderToProperties $scope;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FocusOrderToProperties focusOrderToProperties) {
            super(1);
            this.$scope = focusOrderToProperties;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((FocusProperties) obj);
            return r0.f1833a;
        }

        public final void invoke(FocusProperties focusProperties) {
            this.$scope.apply(focusProperties);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.focus.FocusOrderModifierKt$focusOrder$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass2 extends t implements c {
        final /* synthetic */ FocusOrderToProperties $scope;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(FocusOrderToProperties focusOrderToProperties) {
            super(1);
            this.$scope = focusOrderToProperties;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((FocusProperties) obj);
            return r0.f1833a;
        }

        public final void invoke(FocusProperties focusProperties) {
            this.$scope.apply(focusProperties);
        }
    }

    @e
    public static final Modifier focusOrder(Modifier modifier, c cVar) {
        return FocusPropertiesKt.focusProperties(modifier, new AnonymousClass1(new FocusOrderToProperties(cVar)));
    }

    @e
    public static final Modifier focusOrder(Modifier modifier, FocusRequester focusRequester) {
        return FocusRequesterModifierKt.focusRequester(modifier, focusRequester);
    }

    @e
    public static final Modifier focusOrder(Modifier modifier, FocusRequester focusRequester, c cVar) {
        return FocusPropertiesKt.focusProperties(FocusRequesterModifierKt.focusRequester(modifier, focusRequester), new AnonymousClass2(new FocusOrderToProperties(cVar)));
    }
}
