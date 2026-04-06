.class public Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentScoreCard;
.super Landroidx/fragment/app/Fragment;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public j:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ApiClient/ApiInterface;

.field public k:Lf4/g;

.field public l:Lq1/a;

.field public m:Lretrofit2/Call;

.field public final n:La4/g;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/Fragment;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, La4/g;

    .line 5
    .line 6
    const/16 v1, 0xe

    .line 7
    .line 8
    invoke-direct {v0, p0, v1}, La4/g;-><init>(Ljava/lang/Object;I)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentScoreCard;->n:La4/g;

    .line 12
    .line 13
    return-void
.end method

.method public static b(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Scorecard;ILjava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Scorecard;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Fixture;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Fixture;->getInnings()Ljava/util/ArrayList;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->getBattingTeamId()Ljava/lang/Integer;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Scorecard;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Fixture;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Fixture;->getHomeTeam()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/HomeTeam;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/HomeTeam;->getId()Ljava/lang/Integer;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {p1, v0}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    const-string v1, " "

    .line 36
    .line 37
    if-eqz v0, :cond_0

    .line 38
    .line 39
    invoke-static {p2, v1}, La5/a;->t(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {p0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Scorecard;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Fixture;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-virtual {p0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Fixture;->getHomeTeam()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/HomeTeam;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    invoke-virtual {p0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/HomeTeam;->getShortName()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    return-object p0

    .line 63
    :cond_0
    invoke-virtual {p0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Scorecard;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Fixture;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Fixture;->getAwayTeam()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/AwayTeam;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/AwayTeam;->getId()Ljava/lang/Integer;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-virtual {p1, v0}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    if-eqz p1, :cond_1

    .line 80
    .line 81
    invoke-static {p2, v1}, La5/a;->t(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    invoke-virtual {p0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Scorecard;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Fixture;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    invoke-virtual {p0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Fixture;->getAwayTeam()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/AwayTeam;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    invoke-virtual {p0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/AwayTeam;->getShortName()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    return-object p0

    .line 105
    :cond_1
    return-object p2
.end method


# virtual methods
.method public final c(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentScoreCard;->l:Lq1/a;

    .line 2
    .line 3
    iget-object v0, v0, Lq1/a;->l:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Landroid/widget/ImageView;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0}, Lcom/bumptech/glide/c;->f(Landroidx/fragment/app/Fragment;)Lcom/bumptech/glide/p;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/bumptech/glide/p;->j()Lcom/bumptech/glide/m;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->loading_spinner:I

    .line 20
    .line 21
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1}, Lcom/bumptech/glide/m;->A(Ljava/lang/Integer;)Lcom/bumptech/glide/m;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    sget-object v1, Ll0/p;->a:Ll0/o;

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Lb1/a;->d(Ll0/p;)Lb1/a;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Lcom/bumptech/glide/m;

    .line 36
    .line 37
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentScoreCard;->l:Lq1/a;

    .line 38
    .line 39
    iget-object v1, v1, Lq1/a;->l:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast v1, Landroid/widget/ImageView;

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Lcom/bumptech/glide/m;->x(Landroid/widget/ImageView;)V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentScoreCard;->j:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ApiClient/ApiInterface;

    .line 47
    .line 48
    sget-object v1, Lj4/a;->b:Ljava/lang/String;

    .line 49
    .line 50
    invoke-interface {v0, v1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ApiClient/ApiInterface;->getMatchScorecard(Ljava/lang/String;)Lretrofit2/Call;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentScoreCard;->m:Lretrofit2/Call;

    .line 55
    .line 56
    new-instance v1, Lg0/u0;

    .line 57
    .line 58
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 59
    .line 60
    .line 61
    iput-object p0, v1, Lg0/u0;->k:Ljava/lang/Object;

    .line 62
    .line 63
    iput-boolean p1, v1, Lg0/u0;->j:Z

    .line 64
    .line 65
    invoke-interface {v0, v1}, Lretrofit2/Call;->enqueue(Lretrofit2/Callback;)V

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 7

    .line 1
    sget p3, Lcom/livecricket/matchupdate/fastcricketscore/R$layout;->ipl_fragment_scorecard:I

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
    sget p2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->progressBar:I

    .line 19
    .line 20
    invoke-static {p1, p2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object p3

    .line 24
    move-object v3, p3

    .line 25
    check-cast v3, Landroid/widget/ImageView;

    .line 26
    .line 27
    if-eqz v3, :cond_0

    .line 28
    .line 29
    sget p2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tabs_inning:I

    .line 30
    .line 31
    invoke-static {p1, p2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object p3

    .line 35
    move-object v4, p3

    .line 36
    check-cast v4, Lcom/google/android/material/tabs/TabLayout;

    .line 37
    .line 38
    if-eqz v4, :cond_0

    .line 39
    .line 40
    sget p2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->viewPager_inning:I

    .line 41
    .line 42
    invoke-static {p1, p2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 43
    .line 44
    .line 45
    move-result-object p3

    .line 46
    move-object v5, p3

    .line 47
    check-cast v5, Landroidx/viewpager/widget/ViewPager;

    .line 48
    .line 49
    if-eqz v5, :cond_0

    .line 50
    .line 51
    new-instance v1, Lq1/a;

    .line 52
    .line 53
    move-object v2, p1

    .line 54
    check-cast v2, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 55
    .line 56
    const/4 v6, 0x1

    .line 57
    invoke-direct/range {v1 .. v6}, Lq1/a;-><init>(Landroid/view/ViewGroup;Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V

    .line 58
    .line 59
    .line 60
    iput-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentScoreCard;->l:Lq1/a;

    .line 61
    .line 62
    invoke-static {}, Li4/a;->a()Lretrofit2/Retrofit;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    const-class p2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ApiClient/ApiInterface;

    .line 67
    .line 68
    invoke-virtual {p1, p2}, Lretrofit2/Retrofit;->create(Ljava/lang/Class;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    check-cast p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ApiClient/ApiInterface;

    .line 73
    .line 74
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentScoreCard;->j:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ApiClient/ApiInterface;

    .line 75
    .line 76
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireActivity()Landroidx/fragment/app/FragmentActivity;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    check-cast p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;

    .line 81
    .line 82
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentScoreCard;->n:La4/g;

    .line 83
    .line 84
    iput-object p2, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;->n:La4/g;

    .line 85
    .line 86
    invoke-virtual {p0, v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentScoreCard;->c(Z)V

    .line 87
    .line 88
    .line 89
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentScoreCard;->l:Lq1/a;

    .line 90
    .line 91
    iget-object p1, p1, Lq1/a;->k:Ljava/lang/Object;

    .line 92
    .line 93
    check-cast p1, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 94
    .line 95
    return-object p1

    .line 96
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    new-instance p2, Ljava/lang/NullPointerException;

    .line 105
    .line 106
    const-string p3, "Missing required view with ID: "

    .line 107
    .line 108
    invoke-virtual {p3, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    invoke-direct {p2, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    throw p2
.end method

.method public final onDestroyView()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentScoreCard;->m:Lretrofit2/Call;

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
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentScoreCard;->l:Lq1/a;

    .line 10
    .line 11
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroyView()V

    .line 12
    .line 13
    .line 14
    return-void
.end method
