.class public Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing2ndCommFragment;
.super Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/CommonUtils/ViewPagerFragment;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public j:Ld4/f;

.field public k:Lretrofit2/Call;

.field public l:Lretrofit2/Call;

.field public m:Ll0/h;

.field public n:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Inning;

.field public final o:Lk4/c;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/CommonUtils/ViewPagerFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lk4/c;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, p0, v1}, Lk4/c;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing2ndCommFragment;I)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing2ndCommFragment;->o:Lk4/c;

    .line 11
    .line 12
    return-void
.end method

.method public static d(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing2ndCommFragment;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing2ndCommFragment;->m:Ll0/h;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Ll0/h;->l:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Landroid/widget/ImageView;

    .line 8
    .line 9
    const/16 v0, 0x8

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method


# virtual methods
.method public final b()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing2ndCommFragment;->e()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final e()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing2ndCommFragment;->m:Ll0/h;

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    iget-object v0, v0, Ll0/h;->l:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v0, Landroid/widget/ImageView;

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 28
    .line 29
    .line 30
    :cond_1
    invoke-static {}, Li4/a;->a()Lretrofit2/Retrofit;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const-class v1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ApiClient/ApiInterface;

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Lretrofit2/Retrofit;->create(Ljava/lang/Class;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ApiClient/ApiInterface;

    .line 41
    .line 42
    sget-object v1, Lj4/a;->b:Ljava/lang/String;

    .line 43
    .line 44
    const-string v2, "2"

    .line 45
    .line 46
    invoke-interface {v0, v1, v2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ApiClient/ApiInterface;->getMatchComments(Ljava/lang/String;Ljava/lang/String;)Lretrofit2/Call;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing2ndCommFragment;->k:Lretrofit2/Call;

    .line 51
    .line 52
    new-instance v1, Lk4/c;

    .line 53
    .line 54
    const/4 v2, 0x1

    .line 55
    invoke-direct {v1, p0, v2}, Lk4/c;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing2ndCommFragment;I)V

    .line 56
    .line 57
    .line 58
    invoke-interface {v0, v1}, Lretrofit2/Call;->enqueue(Lretrofit2/Callback;)V

    .line 59
    .line 60
    .line 61
    :cond_2
    :goto_0
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1

    .line 1
    invoke-static {p1, p2}, Ll0/h;->f(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Ll0/h;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing2ndCommFragment;->m:Ll0/h;

    .line 6
    .line 7
    invoke-static {p0}, Lcom/bumptech/glide/c;->f(Landroidx/fragment/app/Fragment;)Lcom/bumptech/glide/p;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Lcom/bumptech/glide/p;->j()Lcom/bumptech/glide/m;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    sget p2, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->loading_spinner:I

    .line 16
    .line 17
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    invoke-virtual {p1, p2}, Lcom/bumptech/glide/m;->A(Ljava/lang/Integer;)Lcom/bumptech/glide/m;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing2ndCommFragment;->m:Ll0/h;

    .line 26
    .line 27
    iget-object p2, p2, Ll0/h;->l:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p2, Landroid/widget/ImageView;

    .line 30
    .line 31
    invoke-virtual {p1, p2}, Lcom/bumptech/glide/m;->x(Landroid/widget/ImageView;)V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing2ndCommFragment;->m:Ll0/h;

    .line 35
    .line 36
    iget-object p1, p1, Ll0/h;->m:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast p1, Landroidx/recyclerview/widget/RecyclerView;

    .line 39
    .line 40
    new-instance p2, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 41
    .line 42
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 43
    .line 44
    .line 45
    move-result-object p3

    .line 46
    invoke-direct {p2, p3}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V

    .line 50
    .line 51
    .line 52
    new-instance p2, Landroidx/recyclerview/widget/RecyclerView$RecycledViewPool;

    .line 53
    .line 54
    invoke-direct {p2}, Landroidx/recyclerview/widget/RecyclerView$RecycledViewPool;-><init>()V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->setRecycledViewPool(Landroidx/recyclerview/widget/RecyclerView$RecycledViewPool;)V

    .line 58
    .line 59
    .line 60
    new-instance p2, Lk4/d;

    .line 61
    .line 62
    invoke-direct {p2}, Landroidx/recyclerview/widget/SimpleItemAnimator;-><init>()V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->setItemAnimator(Landroidx/recyclerview/widget/RecyclerView$ItemAnimator;)V

    .line 66
    .line 67
    .line 68
    new-instance p2, Ld4/f;

    .line 69
    .line 70
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 71
    .line 72
    .line 73
    move-result-object p3

    .line 74
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing2ndCommFragment;->o:Lk4/c;

    .line 75
    .line 76
    invoke-direct {p2, p3, v0}, Ld4/f;-><init>(Landroid/app/Activity;Lj4/d;)V

    .line 77
    .line 78
    .line 79
    iput-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing2ndCommFragment;->j:Ld4/f;

    .line 80
    .line 81
    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing2ndCommFragment;->e()V

    .line 85
    .line 86
    .line 87
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing2ndCommFragment;->m:Ll0/h;

    .line 88
    .line 89
    iget-object p1, p1, Ll0/h;->k:Ljava/lang/Object;

    .line 90
    .line 91
    check-cast p1, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 92
    .line 93
    return-object p1
.end method

.method public final onDestroy()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing2ndCommFragment;->k:Lretrofit2/Call;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lretrofit2/Call;->cancel()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing2ndCommFragment;->l:Lretrofit2/Call;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-interface {v0}, Lretrofit2/Call;->cancel()V

    .line 13
    .line 14
    .line 15
    :cond_1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroy()V

    .line 16
    .line 17
    .line 18
    return-void
.end method
