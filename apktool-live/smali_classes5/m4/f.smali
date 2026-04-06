.class public final synthetic Lm4/f;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/MatchSummaryTabActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/MatchSummaryTabActivity;I)V
    .locals 0

    .line 1
    iput p2, p0, Lm4/f;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Lm4/f;->k:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/MatchSummaryTabActivity;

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
    .locals 1

    .line 1
    iget p1, p0, Lm4/f;->j:I

    .line 2
    .line 3
    iget-object v0, p0, Lm4/f;->k:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/MatchSummaryTabActivity;

    .line 4
    .line 5
    packed-switch p1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object p1, v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/MatchSummaryTabActivity;->k:Landroid/app/ProgressDialog;

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/MatchSummaryTabActivity;->m:I

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    nop

    .line 21
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
