.class public final Lz3/a;
.super Lz8/c;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final synthetic k:Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;


# direct methods
.method public constructor <init>(Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lz3/a;->k:Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Lz8/c;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onComplete()V
    .locals 0

    .line 1
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lz3/a;->k:Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;

    .line 5
    .line 6
    iget-object v0, p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;->l:Landroid/widget/ProgressBar;

    .line 7
    .line 8
    const/16 v1, 0x8

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;->k:Landroid/widget/TextView;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 20
    .line 21
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 4

    .line 1
    check-cast p1, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_DataModel;

    .line 2
    .line 3
    iget-object v0, p0, Lz3/a;->k:Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;

    .line 4
    .line 5
    iget-object v1, v0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;->l:Landroid/widget/ProgressBar;

    .line 6
    .line 7
    const/16 v2, 0x8

    .line 8
    .line 9
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_DataModel;->getResultData()Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    const/4 v3, 0x0

    .line 21
    if-nez v1, :cond_0

    .line 22
    .line 23
    iget-object v1, v0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;->k:Landroid/widget/TextView;

    .line 24
    .line 25
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 26
    .line 27
    .line 28
    iget-object v1, v0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 29
    .line 30
    invoke-virtual {v1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1}, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_DataModel;->getResultData()Ljava/util/List;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    new-instance v1, La4/i;

    .line 38
    .line 39
    invoke-direct {v1, v0, p1}, La4/i;-><init>(Landroid/app/Activity;Ljava/util/List;)V

    .line 40
    .line 41
    .line 42
    new-instance p1, La4/b;

    .line 43
    .line 44
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 45
    .line 46
    .line 47
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$layout;->don_item_facebook_native_ad_outline:I

    .line 48
    .line 49
    iput v2, p1, La4/b;->b:I

    .line 50
    .line 51
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ad_container:I

    .line 52
    .line 53
    iput v2, p1, La4/b;->c:I

    .line 54
    .line 55
    const/4 v2, 0x2

    .line 56
    iput v2, p1, La4/b;->a:I

    .line 57
    .line 58
    new-instance v2, La4/c;

    .line 59
    .line 60
    invoke-direct {v2, v1}, La4/m;-><init>(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V

    .line 61
    .line 62
    .line 63
    sput-object p1, La4/c;->b:La4/b;

    .line 64
    .line 65
    iget-object p1, v0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 66
    .line 67
    invoke-virtual {p1, v2}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :cond_0
    iget-object p1, v0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;->k:Landroid/widget/TextView;

    .line 72
    .line 73
    invoke-virtual {p1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 74
    .line 75
    .line 76
    iget-object p1, v0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 77
    .line 78
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 79
    .line 80
    .line 81
    return-void
.end method
