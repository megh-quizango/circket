package androidx.compose.foundation;

import androidx.compose.foundation.DefaultDebugIndication;
import androidx.compose.foundation.interaction.FocusInteraction;
import androidx.compose.foundation.interaction.HoverInteraction;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.ui.node.DrawModifierNodeKt;
import androidx.media3.extractor.ts.PsExtractor;
import com.bumptech.glide.d;
import d9.r0;
import ea.c0;
import ha.k;
import k9.e;
import k9.j;
import kotlin.jvm.internal.j0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.DefaultDebugIndication$DefaultDebugIndicationInstance$onAttach$1", f = "Indication.kt", l = {PsExtractor.VIDEO_STREAM_MASK}, m = "invokeSuspend")
public final class DefaultDebugIndication$DefaultDebugIndicationInstance$onAttach$1 extends j implements s9.e {
    int label;
    final /* synthetic */ DefaultDebugIndication.DefaultDebugIndicationInstance this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultDebugIndication$DefaultDebugIndicationInstance$onAttach$1(DefaultDebugIndication.DefaultDebugIndicationInstance defaultDebugIndicationInstance, i9.e<? super DefaultDebugIndication$DefaultDebugIndicationInstance$onAttach$1> eVar) {
        super(2, eVar);
        this.this$0 = defaultDebugIndicationInstance;
    }

    @Override // k9.a
    public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
        return new DefaultDebugIndication$DefaultDebugIndicationInstance$onAttach$1(this.this$0, eVar);
    }

    @Override // s9.e
    public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
        return ((DefaultDebugIndication$DefaultDebugIndicationInstance$onAttach$1) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
    }

    @Override // k9.a
    public final Object invokeSuspend(Object obj) {
        j9.a aVar = j9.a.f2417j;
        int i10 = this.label;
        if (i10 == 0) {
            d.p0(obj);
            final j0 j0Var = new j0();
            final j0 j0Var2 = new j0();
            final j0 j0Var3 = new j0();
            ha.j interactions = this.this$0.interactionSource.getInteractions();
            final DefaultDebugIndication.DefaultDebugIndicationInstance defaultDebugIndicationInstance = this.this$0;
            k kVar = new k() { // from class: androidx.compose.foundation.DefaultDebugIndication$DefaultDebugIndicationInstance$onAttach$1.1
                @Override // ha.k
                public /* bridge */ /* synthetic */ Object emit(Object obj2, i9.e eVar) {
                    return emit((Interaction) obj2, (i9.e<? super r0>) eVar);
                }

                public final Object emit(Interaction interaction, i9.e<? super r0> eVar) {
                    boolean z10 = true;
                    if (interaction instanceof PressInteraction.Press) {
                        j0Var.f2477j++;
                    } else if (interaction instanceof PressInteraction.Release) {
                        j0 j0Var4 = j0Var;
                        j0Var4.f2477j--;
                    } else if (interaction instanceof PressInteraction.Cancel) {
                        j0 j0Var5 = j0Var;
                        j0Var5.f2477j--;
                    } else if (interaction instanceof HoverInteraction.Enter) {
                        j0Var2.f2477j++;
                    } else if (interaction instanceof HoverInteraction.Exit) {
                        j0 j0Var6 = j0Var2;
                        j0Var6.f2477j--;
                    } else if (interaction instanceof FocusInteraction.Focus) {
                        j0Var3.f2477j++;
                    } else if (interaction instanceof FocusInteraction.Unfocus) {
                        j0 j0Var7 = j0Var3;
                        j0Var7.f2477j--;
                    }
                    boolean z11 = false;
                    boolean z12 = j0Var.f2477j > 0;
                    boolean z13 = j0Var2.f2477j > 0;
                    boolean z14 = j0Var3.f2477j > 0;
                    if (defaultDebugIndicationInstance.isPressed != z12) {
                        defaultDebugIndicationInstance.isPressed = z12;
                        z11 = true;
                    }
                    if (defaultDebugIndicationInstance.isHovered != z13) {
                        defaultDebugIndicationInstance.isHovered = z13;
                        z11 = true;
                    }
                    if (defaultDebugIndicationInstance.isFocused != z14) {
                        defaultDebugIndicationInstance.isFocused = z14;
                    } else {
                        z10 = z11;
                    }
                    if (z10) {
                        DrawModifierNodeKt.invalidateDraw(defaultDebugIndicationInstance);
                    }
                    return r0.f1833a;
                }
            };
            this.label = 1;
            if (interactions.collect(kVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d.p0(obj);
        }
        return r0.f1833a;
    }
}
