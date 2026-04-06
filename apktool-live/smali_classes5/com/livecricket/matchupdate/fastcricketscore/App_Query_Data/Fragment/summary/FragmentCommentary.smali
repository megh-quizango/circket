.class public Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentCommentary;
.super Landroidx/fragment/app/Fragment;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public j:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ApiClient/ApiInterface;

.field public k:Ld4/k;

.field public l:Ll0/h;

.field public final m:Lm4/a;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/Fragment;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lm4/a;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lm4/a;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentCommentary;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentCommentary;->m:Lm4/a;

    .line 10
    .line 11
    return-void
.end method

.method public static b(ILjava/lang/String;Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/CommentsMain;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/CommentsMain;->getInnings()Ljava/util/ArrayList;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Inning;

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Inning;->getBattingTeamId()Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/CommentsMain;->getHomeTeam()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/HomeTeam;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/HomeTeam;->getId()Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p0, v0}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    const-string v1, " "

    .line 28
    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    invoke-static {p1, v1}, La5/a;->t(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-virtual {p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/CommentsMain;->getHomeTeam()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/HomeTeam;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {p1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/HomeTeam;->getShortName()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0

    .line 51
    :cond_0
    invoke-virtual {p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/CommentsMain;->getAwayTeam()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/AwayTeam;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/AwayTeam;->getId()Ljava/lang/Integer;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {p0, v0}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    if-eqz p0, :cond_1

    .line 64
    .line 65
    invoke-static {p1, v1}, La5/a;->t(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    invoke-virtual {p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/CommentsMain;->getAwayTeam()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/AwayTeam;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    invoke-virtual {p1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/AwayTeam;->getShortName()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    return-object p0

    .line 85
    :cond_1
    return-object p1
.end method


# virtual methods
.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 2

    .line 1
    sget p3, Lcom/livecricket/matchupdate/fastcricketscore/R$layout;->ipl_fragment_commentary:I

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    sget p2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->banner_container:I

    .line 9
    .line 10
    invoke-static {p1, p2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object p3

    .line 14
    check-cast p3, Landroid/widget/LinearLayout;

    .line 15
    .line 16
    if-eqz p3, :cond_0

    .line 17
    .line 18
    sget p2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->card_match_item:I

    .line 19
    .line 20
    invoke-static {p1, p2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object p3

    .line 24
    check-cast p3, Landroid/widget/LinearLayout;

    .line 25
    .line 26
    if-eqz p3, :cond_0

    .line 27
    .line 28
    sget p2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tabs_comm:I

    .line 29
    .line 30
    invoke-static {p1, p2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object p3

    .line 34
    check-cast p3, Lcom/google/android/material/tabs/TabLayout;

    .line 35
    .line 36
    if-eqz p3, :cond_0

    .line 37
    .line 38
    sget p2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->viewPager_comm:I

    .line 39
    .line 40
    invoke-static {p1, p2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Landroidx/viewpager/widget/ViewPager;

    .line 45
    .line 46
    if-eqz v0, :cond_0

    .line 47
    .line 48
    new-instance p2, Ll0/h;

    .line 49
    .line 50
    check-cast p1, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 51
    .line 52
    const/16 v1, 0xa

    .line 53
    .line 54
    invoke-direct {p2, p1, p3, v0, v1}, Ll0/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 55
    .line 56
    .line 57
    iput-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentCommentary;->l:Ll0/h;

    .line 58
    .line 59
    invoke-static {}, Li4/a;->a()Lretrofit2/Retrofit;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    const-class p2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ApiClient/ApiInterface;

    .line 64
    .line 65
    invoke-virtual {p1, p2}, Lretrofit2/Retrofit;->create(Ljava/lang/Class;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    check-cast p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ApiClient/ApiInterface;

    .line 70
    .line 71
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentCommentary;->j:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ApiClient/ApiInterface;

    .line 72
    .line 73
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireActivity()Landroidx/fragment/app/FragmentActivity;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    check-cast p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;

    .line 78
    .line 79
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentCommentary;->m:Lm4/a;

    .line 80
    .line 81
    iput-object p2, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;->o:Lm4/a;

    .line 82
    .line 83
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentCommentary;->l:Ll0/h;

    .line 84
    .line 85
    iget-object p1, p1, Ll0/h;->m:Ljava/lang/Object;

    .line 86
    .line 87
    check-cast p1, Landroidx/viewpager/widget/ViewPager;

    .line 88
    .line 89
    new-instance p2, Lm4/b;

    .line 90
    .line 91
    invoke-direct {p2}, Landroidx/viewpager/widget/ViewPager$SimpleOnPageChangeListener;-><init>()V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p1, p2}, Landroidx/viewpager/widget/ViewPager;->addOnPageChangeListener(Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireActivity()Landroidx/fragment/app/FragmentActivity;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    new-instance p2, Ld4/k;

    .line 102
    .line 103
    invoke-virtual {p1}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    invoke-direct {p2, p1}, Ld4/k;-><init>(Landroidx/fragment/app/FragmentManager;)V

    .line 108
    .line 109
    .line 110
    iput-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentCommentary;->k:Ld4/k;

    .line 111
    .line 112
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentCommentary;->j:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ApiClient/ApiInterface;

    .line 113
    .line 114
    sget-object p2, Lj4/a;->b:Ljava/lang/String;

    .line 115
    .line 116
    const-string p3, "1"

    .line 117
    .line 118
    invoke-interface {p1, p2, p3}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ApiClient/ApiInterface;->getMatchComments(Ljava/lang/String;Ljava/lang/String;)Lretrofit2/Call;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    new-instance p2, Lm4/a;

    .line 123
    .line 124
    invoke-direct {p2, p0}, Lm4/a;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentCommentary;)V

    .line 125
    .line 126
    .line 127
    invoke-interface {p1, p2}, Lretrofit2/Call;->enqueue(Lretrofit2/Callback;)V

    .line 128
    .line 129
    .line 130
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentCommentary;->l:Ll0/h;

    .line 131
    .line 132
    iget-object p1, p1, Ll0/h;->k:Ljava/lang/Object;

    .line 133
    .line 134
    check-cast p1, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 135
    .line 136
    return-object p1

    .line 137
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    new-instance p2, Ljava/lang/NullPointerException;

    .line 146
    .line 147
    const-string p3, "Missing required view with ID: "

    .line 148
    .line 149
    invoke-virtual {p3, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    invoke-direct {p2, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    throw p2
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
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentCommentary;->l:Ll0/h;

    .line 6
    .line 7
    return-void
.end method
