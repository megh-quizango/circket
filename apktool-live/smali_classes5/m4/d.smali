.class public final Lm4/d;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;


# direct methods
.method public synthetic constructor <init>(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;I)V
    .locals 0

    .line 1
    iput p2, p0, Lm4/d;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Lm4/d;->k:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;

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
    .locals 0

    .line 1
    iget p1, p0, Lm4/d;->j:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lm4/d;->k:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->b()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :pswitch_0
    iget-object p1, p0, Lm4/d;->k:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;

    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->b()V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    nop

    .line 19
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
