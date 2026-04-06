.class public final synthetic Lb4/f;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;I)V
    .locals 0

    .line 1
    iput p2, p0, Lb4/f;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Lb4/f;->k:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;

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
    iget p1, p0, Lb4/f;->j:I

    .line 2
    .line 3
    iget-object v0, p0, Lb4/f;->k:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;

    .line 4
    .line 5
    packed-switch p1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object p1, v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;->m:Lm4/c;

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p1}, Lm4/c;->a()V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget-object p1, v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;->n:La4/g;

    .line 16
    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    invoke-virtual {p1}, La4/g;->f()V

    .line 20
    .line 21
    .line 22
    :cond_1
    iget-object p1, v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;->o:Lm4/a;

    .line 23
    .line 24
    if-eqz p1, :cond_2

    .line 25
    .line 26
    invoke-virtual {p1}, Lm4/a;->a()V

    .line 27
    .line 28
    .line 29
    :cond_2
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;->r()V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :pswitch_0
    sget-boolean p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;->p:Z

    .line 34
    .line 35
    new-instance p1, Lb4/h;

    .line 36
    .line 37
    const/4 v1, 0x0

    .line 38
    invoke-direct {p1, v0, v1}, Lb4/h;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;I)V

    .line 39
    .line 40
    .line 41
    invoke-static {v0, p1}, Lcom/personal/sdk/FlowManage;->showInterstitialView(Landroid/app/Activity;Lcom/personal/sdk/MyCallback;)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :pswitch_1
    sget-boolean p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;->p:Z

    .line 46
    .line 47
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;->onBackPressed()V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
