.class public final Lq4/e;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroidx/viewbinding/ViewBinding;


# instance fields
.field public final synthetic j:I

.field public final k:Landroid/widget/TextView;

.field public final l:Landroid/widget/TextView;

.field public final m:Landroid/view/ViewGroup;

.field public final n:Landroid/view/View;

.field public final o:Landroid/view/View;

.field public final p:Landroid/view/View;


# direct methods
.method public constructor <init>(Landroid/widget/LinearLayout;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/view/View;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lq4/e;->j:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lq4/e;->m:Landroid/view/ViewGroup;

    .line 3
    iput-object p2, p0, Lq4/e;->k:Landroid/widget/TextView;

    .line 4
    iput-object p3, p0, Lq4/e;->l:Landroid/widget/TextView;

    .line 5
    iput-object p4, p0, Lq4/e;->n:Landroid/view/View;

    .line 6
    iput-object p5, p0, Lq4/e;->o:Landroid/view/View;

    .line 7
    iput-object p6, p0, Lq4/e;->p:Landroid/view/View;

    return-void
.end method

.method public constructor <init>(Landroidx/core/widget/NestedScrollView;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView;Landroid/widget/TextView;Landroid/widget/TextView;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lq4/e;->j:I

    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object p1, p0, Lq4/e;->m:Landroid/view/ViewGroup;

    .line 10
    iput-object p2, p0, Lq4/e;->n:Landroid/view/View;

    .line 11
    iput-object p3, p0, Lq4/e;->o:Landroid/view/View;

    .line 12
    iput-object p4, p0, Lq4/e;->p:Landroid/view/View;

    .line 13
    iput-object p5, p0, Lq4/e;->k:Landroid/widget/TextView;

    .line 14
    iput-object p6, p0, Lq4/e;->l:Landroid/widget/TextView;

    return-void
.end method

.method public static a(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lq4/e;
    .locals 8

    .line 1
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$layout;->ipl_fragmnet_inning:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->recyclerView_fall_wickets:I

    .line 9
    .line 10
    invoke-static {p0, p1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    move-object v3, v0

    .line 15
    check-cast v3, Landroidx/recyclerview/widget/RecyclerView;

    .line 16
    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->recyclerView_player_bats:I

    .line 20
    .line 21
    invoke-static {p0, p1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    move-object v4, v0

    .line 26
    check-cast v4, Landroidx/recyclerview/widget/RecyclerView;

    .line 27
    .line 28
    if-eqz v4, :cond_0

    .line 29
    .line 30
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->recyclerView_player_bowls:I

    .line 31
    .line 32
    invoke-static {p0, p1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    move-object v5, v0

    .line 37
    check-cast v5, Landroidx/recyclerview/widget/RecyclerView;

    .line 38
    .line 39
    if-eqz v5, :cond_0

    .line 40
    .line 41
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_inning_extra:I

    .line 42
    .line 43
    invoke-static {p0, p1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Landroid/widget/TextView;

    .line 48
    .line 49
    if-eqz v0, :cond_0

    .line 50
    .line 51
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_inning_extra_total:I

    .line 52
    .line 53
    invoke-static {p0, p1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    move-object v6, v0

    .line 58
    check-cast v6, Landroid/widget/TextView;

    .line 59
    .line 60
    if-eqz v6, :cond_0

    .line 61
    .line 62
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_inning_overs:I

    .line 63
    .line 64
    invoke-static {p0, p1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    check-cast v0, Landroid/widget/TextView;

    .line 69
    .line 70
    if-eqz v0, :cond_0

    .line 71
    .line 72
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_inning_runs:I

    .line 73
    .line 74
    invoke-static {p0, p1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    move-object v7, v0

    .line 79
    check-cast v7, Landroid/widget/TextView;

    .line 80
    .line 81
    if-eqz v7, :cond_0

    .line 82
    .line 83
    new-instance v1, Lq4/e;

    .line 84
    .line 85
    move-object v2, p0

    .line 86
    check-cast v2, Landroidx/core/widget/NestedScrollView;

    .line 87
    .line 88
    invoke-direct/range {v1 .. v7}, Lq4/e;-><init>(Landroidx/core/widget/NestedScrollView;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView;Landroid/widget/TextView;Landroid/widget/TextView;)V

    .line 89
    .line 90
    .line 91
    return-object v1

    .line 92
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    invoke-virtual {p0, p1}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    new-instance p1, Ljava/lang/NullPointerException;

    .line 101
    .line 102
    const-string v0, "Missing required view with ID: "

    .line 103
    .line 104
    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    invoke-direct {p1, p0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    throw p1
.end method


# virtual methods
.method public final getRoot()Landroid/view/View;
    .locals 1

    .line 1
    iget v0, p0, Lq4/e;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lq4/e;->m:Landroid/view/ViewGroup;

    .line 7
    .line 8
    check-cast v0, Landroid/widget/LinearLayout;

    .line 9
    .line 10
    return-object v0

    .line 11
    :pswitch_0
    iget-object v0, p0, Lq4/e;->m:Landroid/view/ViewGroup;

    .line 12
    .line 13
    check-cast v0, Landroidx/core/widget/NestedScrollView;

    .line 14
    .line 15
    return-object v0

    .line 16
    nop

    .line 17
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
