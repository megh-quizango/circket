package androidx.compose.material3;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.profileinstaller.ProfileVerifier;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class SearchBar_androidKt$DockedSearchBar$4 extends t implements e {
    final /* synthetic */ boolean $active;
    final /* synthetic */ SearchBarColors $colors;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ MutableInteractionSource $interactionSource;
    final /* synthetic */ e $leadingIcon;
    final /* synthetic */ s9.c $onActiveChange;
    final /* synthetic */ s9.c $onQueryChange;
    final /* synthetic */ s9.c $onSearch;
    final /* synthetic */ e $placeholder;
    final /* synthetic */ String $query;
    final /* synthetic */ e $trailingIcon;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchBar_androidKt$DockedSearchBar$4(SearchBarColors searchBarColors, String str, s9.c cVar, s9.c cVar2, boolean z10, s9.c cVar3, boolean z11, e eVar, e eVar2, e eVar3, MutableInteractionSource mutableInteractionSource) {
        super(2);
        this.$colors = searchBarColors;
        this.$query = str;
        this.$onQueryChange = cVar;
        this.$onSearch = cVar2;
        this.$active = z10;
        this.$onActiveChange = cVar3;
        this.$enabled = z11;
        this.$placeholder = eVar;
        this.$leadingIcon = eVar2;
        this.$trailingIcon = eVar3;
        this.$interactionSource = mutableInteractionSource;
    }

    @Override // s9.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((Composer) obj, ((Number) obj2).intValue());
        return r0.f1833a;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void invoke(Composer composer, int i10) {
        if ((i10 & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-303118761, i10, -1, "androidx.compose.material3.DockedSearchBar.<anonymous> (SearchBar.android.kt:827)");
        }
        SearchBarDefaults.INSTANCE.InputField(this.$query, this.$onQueryChange, this.$onSearch, this.$active, this.$onActiveChange, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null), this.$enabled, this.$placeholder, this.$leadingIcon, this.$trailingIcon, this.$colors.getInputFieldColors(), this.$interactionSource, composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, RendererCapabilities.DECODER_SUPPORT_MASK, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
