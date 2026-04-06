.class public final synthetic Lb4/l;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;I)V
    .locals 0

    .line 1
    iput p2, p0, Lb4/l;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Lb4/l;->k:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget p1, p0, Lb4/l;->j:I

    .line 2
    .line 3
    iget-object v0, p0, Lb4/l;->k:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;

    .line 4
    .line 5
    packed-switch p1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object p1, v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->r:Lq4/b;

    .line 9
    .line 10
    iget-object p1, p1, Lq4/b;->n:Landroid/widget/LinearLayout;

    .line 11
    .line 12
    const/16 v1, 0x8

    .line 13
    .line 14
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->r()V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :pswitch_0
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->s:I

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->onBackPressed()V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
