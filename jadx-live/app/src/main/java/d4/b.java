package d4;

import android.app.Activity;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBindings;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.commantary.Ball;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.commantary.Comment;
import com.livecricket.matchupdate.fastcricketscore.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class b extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Activity f1797a;
    public final ArrayList b = new ArrayList();
    public int c = 0;

    public b(Activity activity) {
        this.f1797a = activity;
    }

    public final void a(ArrayList arrayList, Integer num) {
        ArrayList arrayList2 = this.b;
        arrayList2.clear();
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        this.c = num != null ? num.intValue() : 0;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10) {
        a aVar = (a) viewHolder;
        Ball ball = (Ball) this.b.get(i10);
        aVar.f1796a.k.setText(String.format("%d.%d", Integer.valueOf(this.c - 1), ball.getBallNumber()));
        q4.e eVar = aVar.f1796a;
        TextView textView = eVar.l;
        TextView textView2 = (TextView) eVar.n;
        View view = eVar.p;
        TextView textView3 = (TextView) eVar.o;
        boolean zEquals = Boolean.TRUE.equals(ball.getIsWicket());
        Activity activity = this.f1797a;
        if (zEquals) {
            textView.setBackground(ContextCompat.getDrawable(activity, R.drawable.ball_bg_wicket));
            textView.setText(ExifInterface.LONGITUDE_WEST);
            textView.setTextColor(-1);
        } else {
            int iIntValue = ball.getRuns() != null ? ball.getRuns().intValue() : 0;
            if (iIntValue == 4) {
                textView.setBackground(ContextCompat.getDrawable(activity, R.drawable.ball_bg_rauns_4));
                textView.setTextColor(-1);
            } else if (iIntValue == 6) {
                textView.setBackground(ContextCompat.getDrawable(activity, R.drawable.ball_bg_runs_6));
                textView.setTextColor(-1);
            } else {
                textView.setBackground(ContextCompat.getDrawable(activity, R.drawable.ball_bg_runs));
                textView.setTextColor(Color.parseColor("#16181C"));
            }
            textView.setText(String.valueOf(iIntValue));
        }
        textView3.setVisibility(8);
        view.setVisibility(8);
        textView2.setText("");
        if (ball.getComments() == null || ball.getComments().isEmpty()) {
            return;
        }
        ArrayList<Comment> comments = ball.getComments();
        int size = comments.size();
        int i11 = 0;
        while (i11 < size) {
            Comment comment = comments.get(i11);
            i11++;
            Comment comment2 = comment;
            if ("EndOfOver".equals(comment2.getCommentTypeId())) {
                textView3.setVisibility(0);
                view.setVisibility(0);
                textView3.setText(comment2.getMessage());
            } else {
                textView2.setText(comment2.getMessage());
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        View viewFindChildViewById;
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.view_commentary_bolls, viewGroup, false);
        int i11 = R.id.tv_balls_num;
        TextView textView = (TextView) ViewBindings.findChildViewById(viewInflate, i11);
        if (textView != null) {
            i11 = R.id.tv_balls_run;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(viewInflate, i11);
            if (textView2 != null) {
                i11 = R.id.tv_comm_text;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(viewInflate, i11);
                if (textView3 != null) {
                    i11 = R.id.tv_over_header;
                    TextView textView4 = (TextView) ViewBindings.findChildViewById(viewInflate, i11);
                    if (textView4 != null && (viewFindChildViewById = ViewBindings.findChildViewById(viewInflate, (i11 = R.id.view_partition_endover))) != null) {
                        LinearLayout linearLayout = (LinearLayout) viewInflate;
                        q4.e eVar = new q4.e(linearLayout, textView, textView2, textView3, textView4, viewFindChildViewById);
                        a aVar = new a(linearLayout);
                        aVar.f1796a = eVar;
                        return aVar;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i11)));
    }
}
