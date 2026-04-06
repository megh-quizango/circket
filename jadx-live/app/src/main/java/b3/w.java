package b3;

import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.google.android.material.chip.Chip;
import de.hdodenhof.circleimageview.CircleImageView;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class w extends ViewOutlineProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f883a;
    public final /* synthetic */ Object b;

    public /* synthetic */ w(Object obj, int i10) {
        this.f883a = i10;
        this.b = obj;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        switch (this.f883a) {
            case 0:
                x xVar = (x) this.b;
                if (xVar.c != null && !xVar.d.isEmpty()) {
                    RectF rectF = xVar.d;
                    outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, xVar.g);
                    break;
                }
                break;
            case 1:
                Path path = ((y) this.b).e;
                if (!path.isEmpty()) {
                    outline.setPath(path);
                }
                break;
            case 2:
                CircleImageView circleImageView = (CircleImageView) this.b;
                if (!circleImageView.C) {
                    Rect rect = new Rect();
                    circleImageView.k.roundOut(rect);
                    outline.setRoundRect(rect, rect.width() / 2.0f);
                } else {
                    ViewOutlineProvider.BACKGROUND.getOutline(view, outline);
                }
                break;
            default:
                j2.e eVar = ((Chip) this.b).f1203j;
                if (eVar == null) {
                    outline.setAlpha(0.0f);
                } else {
                    eVar.getOutline(outline);
                }
                break;
        }
    }
}
