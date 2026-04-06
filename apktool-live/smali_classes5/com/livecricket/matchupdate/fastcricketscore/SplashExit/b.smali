.class public final Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/b;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic j:Lp4/d;

.field public final synthetic k:I

.field public final synthetic l:Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity$a;


# direct methods
.method public constructor <init>(Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity$a;Lp4/d;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/b;->l:Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity$a;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/b;->j:Lp4/d;

    .line 7
    .line 8
    iput p3, p0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/b;->k:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/b;->l:Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity$a;

    .line 2
    .line 3
    iget v0, p1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity$a;->b:I

    .line 4
    .line 5
    const/4 v1, -0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    iget-object v1, p1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity$a;->a:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Lp4/d;

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    iput-boolean v1, v0, Lp4/d;->c:Z

    .line 18
    .line 19
    iget v0, p1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity$a;->b:I

    .line 20
    .line 21
    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView$Adapter;->notifyItemChanged(I)V

    .line 22
    .line 23
    .line 24
    :cond_0
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/b;->j:Lp4/d;

    .line 25
    .line 26
    const/4 v1, 0x1

    .line 27
    iput-boolean v1, v0, Lp4/d;->c:Z

    .line 28
    .line 29
    iget v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/b;->k:I

    .line 30
    .line 31
    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView$Adapter;->notifyItemChanged(I)V

    .line 32
    .line 33
    .line 34
    iput v0, p1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity$a;->b:I

    .line 35
    .line 36
    iget-object p1, p1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity$a;->c:Ln4/k;

    .line 37
    .line 38
    check-cast p1, Ln4/j;

    .line 39
    .line 40
    iget-object p1, p1, Ln4/j;->j:Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity;

    .line 41
    .line 42
    iget-object v1, p1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity;->k:Ljava/util/ArrayList;

    .line 43
    .line 44
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    check-cast v0, Lp4/d;

    .line 49
    .line 50
    iget-object v0, v0, Lp4/d;->b:Ljava/lang/String;

    .line 51
    .line 52
    iput-object v0, p1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity;->l:Ljava/lang/String;

    .line 53
    .line 54
    return-void
.end method
