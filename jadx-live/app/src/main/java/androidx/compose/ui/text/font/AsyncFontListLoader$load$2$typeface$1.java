package androidx.compose.ui.text.font;

import com.bumptech.glide.d;
import d9.r0;
import k9.e;
import k9.j;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "androidx.compose.ui.text.font.AsyncFontListLoader$load$2$typeface$1", f = "FontListFontFamilyTypefaceAdapter.kt", l = {282}, m = "invokeSuspend")
public final class AsyncFontListLoader$load$2$typeface$1 extends j implements c {
    final /* synthetic */ Font $font;
    int label;
    final /* synthetic */ AsyncFontListLoader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AsyncFontListLoader$load$2$typeface$1(AsyncFontListLoader asyncFontListLoader, Font font, i9.e<? super AsyncFontListLoader$load$2$typeface$1> eVar) {
        super(1, eVar);
        this.this$0 = asyncFontListLoader;
        this.$font = font;
    }

    @Override // k9.a
    public final i9.e<r0> create(i9.e<?> eVar) {
        return new AsyncFontListLoader$load$2$typeface$1(this.this$0, this.$font, eVar);
    }

    @Override // s9.c
    public final Object invoke(i9.e<Object> eVar) {
        return ((AsyncFontListLoader$load$2$typeface$1) create(eVar)).invokeSuspend(r0.f1833a);
    }

    @Override // k9.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        j9.a aVar = j9.a.f2417j;
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d.p0(obj);
            return obj;
        }
        d.p0(obj);
        AsyncFontListLoader asyncFontListLoader = this.this$0;
        Font font = this.$font;
        this.label = 1;
        Object objLoadWithTimeoutOrNull$ui_text = asyncFontListLoader.loadWithTimeoutOrNull$ui_text(font, this);
        return objLoadWithTimeoutOrNull$ui_text == aVar ? aVar : objLoadWithTimeoutOrNull$ui_text;
    }
}
