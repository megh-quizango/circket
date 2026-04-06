.class public Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/home/FragmentUpcomingMatch;
.super Landroidx/fragment/app/Fragment;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public j:Le4/e;

.field public k:Ld0/c;

.field public l:Ljava/util/ArrayList;

.field public final m:La4/g;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/Fragment;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/home/FragmentUpcomingMatch;->l:Ljava/util/ArrayList;

    .line 10
    .line 11
    new-instance v0, La4/g;

    .line 12
    .line 13
    const/16 v1, 0xd

    .line 14
    .line 15
    invoke-direct {v0, p0, v1}, La4/g;-><init>(Ljava/lang/Object;I)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/home/FragmentUpcomingMatch;->m:La4/g;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 2

    .line 1
    invoke-static {p1, p2}, Ld0/c;->j(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Ld0/c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/home/FragmentUpcomingMatch;->k:Ld0/c;

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    instance-of p1, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;

    .line 20
    .line 21
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/home/FragmentUpcomingMatch;->m:La4/g;

    .line 22
    .line 23
    iput-object p2, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->p:La4/g;

    .line 24
    .line 25
    :cond_0
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/home/FragmentUpcomingMatch;->k:Ld0/c;

    .line 26
    .line 27
    iget-object p1, p1, Ld0/c;->l:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p1, Landroidx/recyclerview/widget/RecyclerView;

    .line 30
    .line 31
    new-instance p2, Landroidx/recyclerview/widget/DefaultItemAnimator;

    .line 32
    .line 33
    invoke-direct {p2}, Landroidx/recyclerview/widget/DefaultItemAnimator;-><init>()V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->setItemAnimator(Landroidx/recyclerview/widget/RecyclerView$ItemAnimator;)V

    .line 37
    .line 38
    .line 39
    new-instance p2, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 40
    .line 41
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    .line 42
    .line 43
    .line 44
    move-result-object p3

    .line 45
    const/4 v0, 0x1

    .line 46
    const/4 v1, 0x0

    .line 47
    invoke-direct {p2, p3, v0, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;IZ)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V

    .line 51
    .line 52
    .line 53
    new-instance p2, Landroidx/recyclerview/widget/RecyclerView$RecycledViewPool;

    .line 54
    .line 55
    invoke-direct {p2}, Landroidx/recyclerview/widget/RecyclerView$RecycledViewPool;-><init>()V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->setRecycledViewPool(Landroidx/recyclerview/widget/RecyclerView$RecycledViewPool;)V

    .line 59
    .line 60
    .line 61
    new-instance p2, Le4/e;

    .line 62
    .line 63
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireActivity()Landroidx/fragment/app/FragmentActivity;

    .line 64
    .line 65
    .line 66
    move-result-object p3

    .line 67
    invoke-direct {p2, p3}, Le4/e;-><init>(Landroid/app/Activity;)V

    .line 68
    .line 69
    .line 70
    iput-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/home/FragmentUpcomingMatch;->j:Le4/e;

    .line 71
    .line 72
    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V

    .line 73
    .line 74
    .line 75
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/home/FragmentUpcomingMatch;->k:Ld0/c;

    .line 76
    .line 77
    iget-object p1, p1, Ld0/c;->k:Ljava/lang/Object;

    .line 78
    .line 79
    check-cast p1, Landroid/widget/RelativeLayout;

    .line 80
    .line 81
    return-object p1
.end method

.method public final onDestroyView()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/home/FragmentUpcomingMatch;->k:Ld0/c;

    .line 6
    .line 7
    return-void
.end method
