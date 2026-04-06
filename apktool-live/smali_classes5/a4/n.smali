.class public final La4/n;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic j:Lcom/livecricket/matchupdate/fastcricketscore/Models/MatchModel;

.field public final synthetic k:La4/o;


# direct methods
.method public constructor <init>(La4/o;Lcom/livecricket/matchupdate/fastcricketscore/Models/MatchModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, La4/n;->k:La4/o;

    .line 5
    .line 6
    iput-object p2, p0, La4/n;->j:Lcom/livecricket/matchupdate/fastcricketscore/Models/MatchModel;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object p1, p0, La4/n;->k:La4/o;

    .line 2
    .line 3
    iget-object p1, p1, La4/o;->a:Landroid/app/Activity;

    .line 4
    .line 5
    new-instance v0, La4/g;

    .line 6
    .line 7
    const/4 v1, 0x2

    .line 8
    invoke-direct {v0, p0, v1}, La4/g;-><init>(Ljava/lang/Object;I)V

    .line 9
    .line 10
    .line 11
    invoke-static {p1, v0}, Lcom/personal/sdk/FlowManage;->showInterstitialView(Landroid/app/Activity;Lcom/personal/sdk/MyCallback;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
