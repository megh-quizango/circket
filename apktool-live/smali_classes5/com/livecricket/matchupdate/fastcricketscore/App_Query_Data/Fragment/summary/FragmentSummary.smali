.class public Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;
.super Landroidx/fragment/app/Fragment;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "SetTextI18n"
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary$a;
    }
.end annotation


# static fields
.field public static o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;


# instance fields
.field public j:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ApiClient/ApiInterface;

.field public final k:Lm4/c;

.field public l:Lq4/h;

.field public m:Lq4/d;

.field public n:Lretrofit2/Call;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/Fragment;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lm4/c;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lm4/c;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->k:Lm4/c;

    .line 10
    .line 11
    return-void
.end method

.method public static c(Ljava/lang/Integer;Ljava/lang/Boolean;)Ljava/lang/String;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    sget-object v1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    .line 3
    .line 4
    invoke-virtual {v1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getPlayers()Ljava/util/ArrayList;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-ge v0, v1, :cond_2

    .line 13
    .line 14
    sget-object v1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    .line 15
    .line 16
    invoke-virtual {v1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getPlayers()Ljava/util/ArrayList;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Player;

    .line 25
    .line 26
    invoke-virtual {v1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Player;->getId()Ljava/lang/Integer;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {p0, v1}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_1

    .line 35
    .line 36
    sget-object p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getPlayers()Ljava/util/ArrayList;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    check-cast p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Player;

    .line 47
    .line 48
    invoke-virtual {p0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Player;->getDisplayName()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    if-nez p1, :cond_0

    .line 57
    .line 58
    return-object p0

    .line 59
    :cond_0
    const-string p1, "*"

    .line 60
    .line 61
    invoke-static {p0, p1}, Landroidx/compose/foundation/b;->s(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    return-object p0

    .line 66
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_2
    const-string p0, ""

    .line 70
    .line 71
    return-object p0
.end method


# virtual methods
.method public final b()V
    .locals 7

    .line 1
    sget-object v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getHomeTeam()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/HomeTeam;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    sget-object v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getHomeTeam()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/HomeTeam;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/HomeTeam;->getShortName()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    :goto_0
    move-object v3, v0

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    const-string v0, "Home"

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :goto_1
    sget-object v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getAwayTeam()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/AwayTeam;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    if-eqz v0, :cond_1

    .line 43
    .line 44
    sget-object v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->o:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;

    .line 45
    .line 46
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Summary;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Fixture;->getAwayTeam()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/AwayTeam;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/AwayTeam;->getShortName()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    :goto_2
    move-object v4, v0

    .line 59
    goto :goto_3

    .line 60
    :cond_1
    const-string v0, "Away"

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :goto_3
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    new-instance v1, Ll0/h;

    .line 68
    .line 69
    const/4 v5, 0x4

    .line 70
    const/4 v6, 0x0

    .line 71
    move-object v2, p0

    .line 72
    invoke-direct/range {v1 .. v6}, Ll0/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IZ)V

    .line 73
    .line 74
    .line 75
    invoke-static {v0, v1}, Lcom/personal/sdk/FlowManage;->showInterstitialView(Landroid/app/Activity;Lcom/personal/sdk/MyCallback;)V

    .line 76
    .line 77
    .line 78
    return-void
.end method

.method public final d()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->m:Lq4/d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Lq4/d;->k:Landroid/widget/ImageView;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    invoke-static {v0}, Lcom/bumptech/glide/c;->b(Landroid/content/Context;)Ly0/o;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v1, v0}, Ly0/o;->c(Landroidx/fragment/app/FragmentActivity;)Lcom/bumptech/glide/p;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, Lcom/bumptech/glide/p;->j()Lcom/bumptech/glide/m;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->loading_spinner:I

    .line 31
    .line 32
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v0, v1}, Lcom/bumptech/glide/m;->A(Ljava/lang/Integer;)Lcom/bumptech/glide/m;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    sget-object v1, Ll0/p;->a:Ll0/o;

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Lb1/a;->d(Ll0/p;)Lb1/a;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    check-cast v0, Lcom/bumptech/glide/m;

    .line 47
    .line 48
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->m:Lq4/d;

    .line 49
    .line 50
    iget-object v1, v1, Lq4/d;->k:Landroid/widget/ImageView;

    .line 51
    .line 52
    invoke-virtual {v0, v1}, Lcom/bumptech/glide/m;->x(Landroid/widget/ImageView;)V

    .line 53
    .line 54
    .line 55
    :cond_0
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->j:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ApiClient/ApiInterface;

    .line 56
    .line 57
    sget-object v1, Lj4/a;->b:Ljava/lang/String;

    .line 58
    .line 59
    invoke-interface {v0, v1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ApiClient/ApiInterface;->getMatchSummary(Ljava/lang/String;)Lretrofit2/Call;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->n:Lretrofit2/Call;

    .line 64
    .line 65
    new-instance v1, Lm4/c;

    .line 66
    .line 67
    invoke-direct {v1, p0}, Lm4/c;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;)V

    .line 68
    .line 69
    .line 70
    invoke-interface {v0, v1}, Lretrofit2/Call;->enqueue(Lretrofit2/Callback;)V

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 44

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$layout;->ipl_fragment_summary:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    move-object/from16 v3, p1

    .line 7
    .line 8
    move-object/from16 v4, p2

    .line 9
    .line 10
    invoke-virtual {v3, v1, v4, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->banner_container:I

    .line 15
    .line 16
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    check-cast v3, Landroid/widget/LinearLayout;

    .line 21
    .line 22
    const-string v4, "Missing required view with ID: "

    .line 23
    .line 24
    if-eqz v3, :cond_1

    .line 25
    .line 26
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->img_loading_spinner:I

    .line 27
    .line 28
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    move-object v7, v3

    .line 33
    check-cast v7, Landroid/widget/ImageView;

    .line 34
    .line 35
    if-eqz v7, :cond_1

    .line 36
    .line 37
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->layout_away_team_squad:I

    .line 38
    .line 39
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    move-object v8, v3

    .line 44
    check-cast v8, Landroid/widget/LinearLayout;

    .line 45
    .line 46
    if-eqz v8, :cond_1

    .line 47
    .line 48
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->layout_home_team_squad:I

    .line 49
    .line 50
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    move-object v9, v3

    .line 55
    check-cast v9, Landroid/widget/LinearLayout;

    .line 56
    .line 57
    if-eqz v9, :cond_1

    .line 58
    .line 59
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->layout_match_score:I

    .line 60
    .line 61
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    if-eqz v3, :cond_1

    .line 66
    .line 67
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->MT_iv_flag1:I

    .line 68
    .line 69
    invoke-static {v3, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 70
    .line 71
    .line 72
    move-result-object v5

    .line 73
    move-object v12, v5

    .line 74
    check-cast v12, Lde/hdodenhof/circleimageview/CircleImageView;

    .line 75
    .line 76
    if-eqz v12, :cond_0

    .line 77
    .line 78
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->MT_iv_flag2:I

    .line 79
    .line 80
    invoke-static {v3, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 81
    .line 82
    .line 83
    move-result-object v5

    .line 84
    move-object v13, v5

    .line 85
    check-cast v13, Lde/hdodenhof/circleimageview/CircleImageView;

    .line 86
    .line 87
    if-eqz v13, :cond_0

    .line 88
    .line 89
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->MT_result_tv:I

    .line 90
    .line 91
    invoke-static {v3, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 92
    .line 93
    .line 94
    move-result-object v5

    .line 95
    move-object v14, v5

    .line 96
    check-cast v14, Landroidx/appcompat/widget/AppCompatTextView;

    .line 97
    .line 98
    if-eqz v14, :cond_0

    .line 99
    .line 100
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->MT_Series_name_tv:I

    .line 101
    .line 102
    invoke-static {v3, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 103
    .line 104
    .line 105
    move-result-object v5

    .line 106
    move-object v15, v5

    .line 107
    check-cast v15, Landroidx/appcompat/widget/AppCompatTextView;

    .line 108
    .line 109
    if-eqz v15, :cond_0

    .line 110
    .line 111
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->MT_T1_name:I

    .line 112
    .line 113
    invoke-static {v3, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 114
    .line 115
    .line 116
    move-result-object v5

    .line 117
    move-object/from16 v16, v5

    .line 118
    .line 119
    check-cast v16, Landroidx/appcompat/widget/AppCompatTextView;

    .line 120
    .line 121
    if-eqz v16, :cond_0

    .line 122
    .line 123
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->MT_T1_ovs:I

    .line 124
    .line 125
    invoke-static {v3, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 126
    .line 127
    .line 128
    move-result-object v5

    .line 129
    move-object/from16 v17, v5

    .line 130
    .line 131
    check-cast v17, Landroidx/appcompat/widget/AppCompatTextView;

    .line 132
    .line 133
    if-eqz v17, :cond_0

    .line 134
    .line 135
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->MT_T1_score:I

    .line 136
    .line 137
    invoke-static {v3, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 138
    .line 139
    .line 140
    move-result-object v5

    .line 141
    move-object/from16 v18, v5

    .line 142
    .line 143
    check-cast v18, Landroidx/appcompat/widget/AppCompatTextView;

    .line 144
    .line 145
    if-eqz v18, :cond_0

    .line 146
    .line 147
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->MT_T1_score_00:I

    .line 148
    .line 149
    invoke-static {v3, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 150
    .line 151
    .line 152
    move-result-object v5

    .line 153
    check-cast v5, Landroidx/appcompat/widget/AppCompatTextView;

    .line 154
    .line 155
    if-eqz v5, :cond_0

    .line 156
    .line 157
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->MT_T2_name:I

    .line 158
    .line 159
    invoke-static {v3, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 160
    .line 161
    .line 162
    move-result-object v5

    .line 163
    move-object/from16 v19, v5

    .line 164
    .line 165
    check-cast v19, Landroidx/appcompat/widget/AppCompatTextView;

    .line 166
    .line 167
    if-eqz v19, :cond_0

    .line 168
    .line 169
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->MT_T2_ovs:I

    .line 170
    .line 171
    invoke-static {v3, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 172
    .line 173
    .line 174
    move-result-object v5

    .line 175
    move-object/from16 v20, v5

    .line 176
    .line 177
    check-cast v20, Landroidx/appcompat/widget/AppCompatTextView;

    .line 178
    .line 179
    if-eqz v20, :cond_0

    .line 180
    .line 181
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->MT_T2_score:I

    .line 182
    .line 183
    invoke-static {v3, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 184
    .line 185
    .line 186
    move-result-object v5

    .line 187
    move-object/from16 v21, v5

    .line 188
    .line 189
    check-cast v21, Landroidx/appcompat/widget/AppCompatTextView;

    .line 190
    .line 191
    if-eqz v21, :cond_0

    .line 192
    .line 193
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->MT_T2_score_00:I

    .line 194
    .line 195
    invoke-static {v3, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 196
    .line 197
    .line 198
    move-result-object v5

    .line 199
    check-cast v5, Landroidx/appcompat/widget/AppCompatTextView;

    .line 200
    .line 201
    if-eqz v5, :cond_0

    .line 202
    .line 203
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->MT_type:I

    .line 204
    .line 205
    invoke-static {v3, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 206
    .line 207
    .line 208
    move-result-object v5

    .line 209
    move-object/from16 v22, v5

    .line 210
    .line 211
    check-cast v22, Landroidx/appcompat/widget/AppCompatTextView;

    .line 212
    .line 213
    if-eqz v22, :cond_0

    .line 214
    .line 215
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->MT_won_tv:I

    .line 216
    .line 217
    invoke-static {v3, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 218
    .line 219
    .line 220
    move-result-object v5

    .line 221
    move-object/from16 v23, v5

    .line 222
    .line 223
    check-cast v23, Landroidx/appcompat/widget/AppCompatTextView;

    .line 224
    .line 225
    if-eqz v23, :cond_0

    .line 226
    .line 227
    move-object v11, v3

    .line 228
    check-cast v11, Landroidx/cardview/widget/CardView;

    .line 229
    .line 230
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->img_away_team_play:I

    .line 231
    .line 232
    invoke-static {v3, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 233
    .line 234
    .line 235
    move-result-object v5

    .line 236
    move-object/from16 v24, v5

    .line 237
    .line 238
    check-cast v24, Landroid/widget/ImageView;

    .line 239
    .line 240
    if-eqz v24, :cond_0

    .line 241
    .line 242
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->img_home_team_play:I

    .line 243
    .line 244
    invoke-static {v3, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 245
    .line 246
    .line 247
    move-result-object v5

    .line 248
    move-object/from16 v25, v5

    .line 249
    .line 250
    check-cast v25, Landroid/widget/ImageView;

    .line 251
    .line 252
    if-eqz v25, :cond_0

    .line 253
    .line 254
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ly_current_mt:I

    .line 255
    .line 256
    invoke-static {v3, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 257
    .line 258
    .line 259
    move-result-object v5

    .line 260
    check-cast v5, Landroid/widget/LinearLayout;

    .line 261
    .line 262
    if-eqz v5, :cond_0

    .line 263
    .line 264
    new-instance v10, Lq4/h;

    .line 265
    .line 266
    invoke-direct/range {v10 .. v25}, Lq4/h;-><init>(Landroidx/cardview/widget/CardView;Lde/hdodenhof/circleimageview/CircleImageView;Lde/hdodenhof/circleimageview/CircleImageView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroid/widget/ImageView;Landroid/widget/ImageView;)V

    .line 267
    .line 268
    .line 269
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->layout_player_info:I

    .line 270
    .line 271
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 272
    .line 273
    .line 274
    move-result-object v3

    .line 275
    move-object v11, v3

    .line 276
    check-cast v11, Landroid/widget/LinearLayout;

    .line 277
    .line 278
    if-eqz v11, :cond_1

    .line 279
    .line 280
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_away_squad:I

    .line 281
    .line 282
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 283
    .line 284
    .line 285
    move-result-object v3

    .line 286
    move-object v12, v3

    .line 287
    check-cast v12, Landroid/widget/TextView;

    .line 288
    .line 289
    if-eqz v12, :cond_1

    .line 290
    .line 291
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_away_team_full_nm:I

    .line 292
    .line 293
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 294
    .line 295
    .line 296
    move-result-object v3

    .line 297
    move-object v13, v3

    .line 298
    check-cast v13, Landroid/widget/TextView;

    .line 299
    .line 300
    if-eqz v13, :cond_1

    .line 301
    .line 302
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_away_team_short_nm:I

    .line 303
    .line 304
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 305
    .line 306
    .line 307
    move-result-object v3

    .line 308
    move-object v14, v3

    .line 309
    check-cast v14, Landroidx/appcompat/widget/AppCompatTextView;

    .line 310
    .line 311
    if-eqz v14, :cond_1

    .line 312
    .line 313
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_bats_4s_1:I

    .line 314
    .line 315
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 316
    .line 317
    .line 318
    move-result-object v3

    .line 319
    move-object v15, v3

    .line 320
    check-cast v15, Landroidx/appcompat/widget/AppCompatTextView;

    .line 321
    .line 322
    if-eqz v15, :cond_1

    .line 323
    .line 324
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_bats_4s_2:I

    .line 325
    .line 326
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 327
    .line 328
    .line 329
    move-result-object v3

    .line 330
    move-object/from16 v16, v3

    .line 331
    .line 332
    check-cast v16, Landroidx/appcompat/widget/AppCompatTextView;

    .line 333
    .line 334
    if-eqz v16, :cond_1

    .line 335
    .line 336
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_bats_6s_1:I

    .line 337
    .line 338
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 339
    .line 340
    .line 341
    move-result-object v3

    .line 342
    move-object/from16 v17, v3

    .line 343
    .line 344
    check-cast v17, Landroidx/appcompat/widget/AppCompatTextView;

    .line 345
    .line 346
    if-eqz v17, :cond_1

    .line 347
    .line 348
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_bats_6s_2:I

    .line 349
    .line 350
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 351
    .line 352
    .line 353
    move-result-object v3

    .line 354
    move-object/from16 v18, v3

    .line 355
    .line 356
    check-cast v18, Landroidx/appcompat/widget/AppCompatTextView;

    .line 357
    .line 358
    if-eqz v18, :cond_1

    .line 359
    .line 360
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_bats_b_1:I

    .line 361
    .line 362
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 363
    .line 364
    .line 365
    move-result-object v3

    .line 366
    move-object/from16 v19, v3

    .line 367
    .line 368
    check-cast v19, Landroidx/appcompat/widget/AppCompatTextView;

    .line 369
    .line 370
    if-eqz v19, :cond_1

    .line 371
    .line 372
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_bats_b_2:I

    .line 373
    .line 374
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 375
    .line 376
    .line 377
    move-result-object v3

    .line 378
    move-object/from16 v20, v3

    .line 379
    .line 380
    check-cast v20, Landroidx/appcompat/widget/AppCompatTextView;

    .line 381
    .line 382
    if-eqz v20, :cond_1

    .line 383
    .line 384
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_bats_men_1:I

    .line 385
    .line 386
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 387
    .line 388
    .line 389
    move-result-object v3

    .line 390
    move-object/from16 v21, v3

    .line 391
    .line 392
    check-cast v21, Landroidx/appcompat/widget/AppCompatTextView;

    .line 393
    .line 394
    if-eqz v21, :cond_1

    .line 395
    .line 396
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_bats_men_2:I

    .line 397
    .line 398
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 399
    .line 400
    .line 401
    move-result-object v3

    .line 402
    move-object/from16 v22, v3

    .line 403
    .line 404
    check-cast v22, Landroidx/appcompat/widget/AppCompatTextView;

    .line 405
    .line 406
    if-eqz v22, :cond_1

    .line 407
    .line 408
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_bats_r_1:I

    .line 409
    .line 410
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 411
    .line 412
    .line 413
    move-result-object v3

    .line 414
    move-object/from16 v23, v3

    .line 415
    .line 416
    check-cast v23, Landroidx/appcompat/widget/AppCompatTextView;

    .line 417
    .line 418
    if-eqz v23, :cond_1

    .line 419
    .line 420
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_bats_r_2:I

    .line 421
    .line 422
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 423
    .line 424
    .line 425
    move-result-object v3

    .line 426
    move-object/from16 v24, v3

    .line 427
    .line 428
    check-cast v24, Landroidx/appcompat/widget/AppCompatTextView;

    .line 429
    .line 430
    if-eqz v24, :cond_1

    .line 431
    .line 432
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_bats_sr_1:I

    .line 433
    .line 434
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 435
    .line 436
    .line 437
    move-result-object v3

    .line 438
    move-object/from16 v25, v3

    .line 439
    .line 440
    check-cast v25, Landroidx/appcompat/widget/AppCompatTextView;

    .line 441
    .line 442
    if-eqz v25, :cond_1

    .line 443
    .line 444
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_bats_sr_2:I

    .line 445
    .line 446
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 447
    .line 448
    .line 449
    move-result-object v3

    .line 450
    move-object/from16 v26, v3

    .line 451
    .line 452
    check-cast v26, Landroidx/appcompat/widget/AppCompatTextView;

    .line 453
    .line 454
    if-eqz v26, :cond_1

    .line 455
    .line 456
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_bowls_ecom_1:I

    .line 457
    .line 458
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 459
    .line 460
    .line 461
    move-result-object v3

    .line 462
    move-object/from16 v27, v3

    .line 463
    .line 464
    check-cast v27, Landroidx/appcompat/widget/AppCompatTextView;

    .line 465
    .line 466
    if-eqz v27, :cond_1

    .line 467
    .line 468
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_bowls_ecom_2:I

    .line 469
    .line 470
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 471
    .line 472
    .line 473
    move-result-object v3

    .line 474
    check-cast v3, Landroidx/appcompat/widget/AppCompatTextView;

    .line 475
    .line 476
    if-eqz v3, :cond_1

    .line 477
    .line 478
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_bowls_m_1:I

    .line 479
    .line 480
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 481
    .line 482
    .line 483
    move-result-object v3

    .line 484
    move-object/from16 v28, v3

    .line 485
    .line 486
    check-cast v28, Landroidx/appcompat/widget/AppCompatTextView;

    .line 487
    .line 488
    if-eqz v28, :cond_1

    .line 489
    .line 490
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_bowls_m_2:I

    .line 491
    .line 492
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 493
    .line 494
    .line 495
    move-result-object v3

    .line 496
    check-cast v3, Landroidx/appcompat/widget/AppCompatTextView;

    .line 497
    .line 498
    if-eqz v3, :cond_1

    .line 499
    .line 500
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_bowls_nm_1:I

    .line 501
    .line 502
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 503
    .line 504
    .line 505
    move-result-object v3

    .line 506
    move-object/from16 v29, v3

    .line 507
    .line 508
    check-cast v29, Landroidx/appcompat/widget/AppCompatTextView;

    .line 509
    .line 510
    if-eqz v29, :cond_1

    .line 511
    .line 512
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_bowls_nm_2:I

    .line 513
    .line 514
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 515
    .line 516
    .line 517
    move-result-object v3

    .line 518
    check-cast v3, Landroidx/appcompat/widget/AppCompatTextView;

    .line 519
    .line 520
    if-eqz v3, :cond_1

    .line 521
    .line 522
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_bowls_o_1:I

    .line 523
    .line 524
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 525
    .line 526
    .line 527
    move-result-object v3

    .line 528
    move-object/from16 v30, v3

    .line 529
    .line 530
    check-cast v30, Landroidx/appcompat/widget/AppCompatTextView;

    .line 531
    .line 532
    if-eqz v30, :cond_1

    .line 533
    .line 534
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_bowls_o_2:I

    .line 535
    .line 536
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 537
    .line 538
    .line 539
    move-result-object v3

    .line 540
    check-cast v3, Landroidx/appcompat/widget/AppCompatTextView;

    .line 541
    .line 542
    if-eqz v3, :cond_1

    .line 543
    .line 544
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_bowls_r_1:I

    .line 545
    .line 546
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 547
    .line 548
    .line 549
    move-result-object v3

    .line 550
    move-object/from16 v31, v3

    .line 551
    .line 552
    check-cast v31, Landroidx/appcompat/widget/AppCompatTextView;

    .line 553
    .line 554
    if-eqz v31, :cond_1

    .line 555
    .line 556
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_bowls_r_2:I

    .line 557
    .line 558
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 559
    .line 560
    .line 561
    move-result-object v3

    .line 562
    check-cast v3, Landroidx/appcompat/widget/AppCompatTextView;

    .line 563
    .line 564
    if-eqz v3, :cond_1

    .line 565
    .line 566
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_bowls_w_1:I

    .line 567
    .line 568
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 569
    .line 570
    .line 571
    move-result-object v3

    .line 572
    move-object/from16 v32, v3

    .line 573
    .line 574
    check-cast v32, Landroidx/appcompat/widget/AppCompatTextView;

    .line 575
    .line 576
    if-eqz v32, :cond_1

    .line 577
    .line 578
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_bowls_w_2:I

    .line 579
    .line 580
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 581
    .line 582
    .line 583
    move-result-object v3

    .line 584
    check-cast v3, Landroidx/appcompat/widget/AppCompatTextView;

    .line 585
    .line 586
    if-eqz v3, :cond_1

    .line 587
    .line 588
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_home_squad:I

    .line 589
    .line 590
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 591
    .line 592
    .line 593
    move-result-object v3

    .line 594
    move-object/from16 v33, v3

    .line 595
    .line 596
    check-cast v33, Landroid/widget/TextView;

    .line 597
    .line 598
    if-eqz v33, :cond_1

    .line 599
    .line 600
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_home_team_full_nm:I

    .line 601
    .line 602
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 603
    .line 604
    .line 605
    move-result-object v3

    .line 606
    move-object/from16 v34, v3

    .line 607
    .line 608
    check-cast v34, Landroid/widget/TextView;

    .line 609
    .line 610
    if-eqz v34, :cond_1

    .line 611
    .line 612
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_home_team_short_nm:I

    .line 613
    .line 614
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 615
    .line 616
    .line 617
    move-result-object v3

    .line 618
    move-object/from16 v35, v3

    .line 619
    .line 620
    check-cast v35, Landroidx/appcompat/widget/AppCompatTextView;

    .line 621
    .line 622
    if-eqz v35, :cond_1

    .line 623
    .line 624
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_match_date:I

    .line 625
    .line 626
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 627
    .line 628
    .line 629
    move-result-object v3

    .line 630
    move-object/from16 v36, v3

    .line 631
    .line 632
    check-cast v36, Landroid/widget/TextView;

    .line 633
    .line 634
    if-eqz v36, :cond_1

    .line 635
    .line 636
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_match_referee:I

    .line 637
    .line 638
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 639
    .line 640
    .line 641
    move-result-object v3

    .line 642
    move-object/from16 v37, v3

    .line 643
    .line 644
    check-cast v37, Landroid/widget/TextView;

    .line 645
    .line 646
    if-eqz v37, :cond_1

    .line 647
    .line 648
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_match_toss:I

    .line 649
    .line 650
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 651
    .line 652
    .line 653
    move-result-object v3

    .line 654
    move-object/from16 v38, v3

    .line 655
    .line 656
    check-cast v38, Landroid/widget/TextView;

    .line 657
    .line 658
    if-eqz v38, :cond_1

    .line 659
    .line 660
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_match_tv_umpire:I

    .line 661
    .line 662
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 663
    .line 664
    .line 665
    move-result-object v3

    .line 666
    move-object/from16 v39, v3

    .line 667
    .line 668
    check-cast v39, Landroid/widget/TextView;

    .line 669
    .line 670
    if-eqz v39, :cond_1

    .line 671
    .line 672
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_match_umpire:I

    .line 673
    .line 674
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 675
    .line 676
    .line 677
    move-result-object v3

    .line 678
    move-object/from16 v40, v3

    .line 679
    .line 680
    check-cast v40, Landroid/widget/TextView;

    .line 681
    .line 682
    if-eqz v40, :cond_1

    .line 683
    .line 684
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_match_vanue:I

    .line 685
    .line 686
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 687
    .line 688
    .line 689
    move-result-object v3

    .line 690
    move-object/from16 v41, v3

    .line 691
    .line 692
    check-cast v41, Landroid/widget/TextView;

    .line 693
    .line 694
    if-eqz v41, :cond_1

    .line 695
    .line 696
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_partnship_1:I

    .line 697
    .line 698
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 699
    .line 700
    .line 701
    move-result-object v3

    .line 702
    move-object/from16 v42, v3

    .line 703
    .line 704
    check-cast v42, Landroid/widget/TextView;

    .line 705
    .line 706
    if-eqz v42, :cond_1

    .line 707
    .line 708
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_partnship_2:I

    .line 709
    .line 710
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 711
    .line 712
    .line 713
    move-result-object v3

    .line 714
    move-object/from16 v43, v3

    .line 715
    .line 716
    check-cast v43, Landroid/widget/TextView;

    .line 717
    .line 718
    if-eqz v43, :cond_1

    .line 719
    .line 720
    new-instance v5, Lq4/d;

    .line 721
    .line 722
    move-object v6, v1

    .line 723
    check-cast v6, Landroid/widget/RelativeLayout;

    .line 724
    .line 725
    invoke-direct/range {v5 .. v43}, Lq4/d;-><init>(Landroid/widget/RelativeLayout;Landroid/widget/ImageView;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;Lq4/h;Landroid/widget/LinearLayout;Landroid/widget/TextView;Landroid/widget/TextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroidx/appcompat/widget/AppCompatTextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;)V

    .line 726
    .line 727
    .line 728
    iput-object v5, v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->m:Lq4/d;

    .line 729
    .line 730
    invoke-static {}, Li4/a;->a()Lretrofit2/Retrofit;

    .line 731
    .line 732
    .line 733
    move-result-object v1

    .line 734
    const-class v2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ApiClient/ApiInterface;

    .line 735
    .line 736
    invoke-virtual {v1, v2}, Lretrofit2/Retrofit;->create(Ljava/lang/Class;)Ljava/lang/Object;

    .line 737
    .line 738
    .line 739
    move-result-object v1

    .line 740
    check-cast v1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ApiClient/ApiInterface;

    .line 741
    .line 742
    iput-object v1, v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->j:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ApiClient/ApiInterface;

    .line 743
    .line 744
    iget-object v1, v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->m:Lq4/d;

    .line 745
    .line 746
    iget-object v1, v1, Lq4/d;->n:Lq4/h;

    .line 747
    .line 748
    iput-object v1, v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->l:Lq4/h;

    .line 749
    .line 750
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 751
    .line 752
    .line 753
    move-result-object v1

    .line 754
    check-cast v1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;

    .line 755
    .line 756
    iget-object v2, v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->k:Lm4/c;

    .line 757
    .line 758
    iput-object v2, v1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;->m:Lm4/c;

    .line 759
    .line 760
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->d()V

    .line 761
    .line 762
    .line 763
    iget-object v1, v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->m:Lq4/d;

    .line 764
    .line 765
    iget-object v1, v1, Lq4/d;->j:Landroid/widget/RelativeLayout;

    .line 766
    .line 767
    return-object v1

    .line 768
    :cond_0
    invoke-virtual {v3}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 769
    .line 770
    .line 771
    move-result-object v1

    .line 772
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 773
    .line 774
    .line 775
    move-result-object v1

    .line 776
    new-instance v2, Ljava/lang/NullPointerException;

    .line 777
    .line 778
    invoke-virtual {v4, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 779
    .line 780
    .line 781
    move-result-object v1

    .line 782
    invoke-direct {v2, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 783
    .line 784
    .line 785
    throw v2

    .line 786
    :cond_1
    invoke-virtual {v1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 787
    .line 788
    .line 789
    move-result-object v1

    .line 790
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 791
    .line 792
    .line 793
    move-result-object v1

    .line 794
    new-instance v2, Ljava/lang/NullPointerException;

    .line 795
    .line 796
    invoke-virtual {v4, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 797
    .line 798
    .line 799
    move-result-object v1

    .line 800
    invoke-direct {v2, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 801
    .line 802
    .line 803
    throw v2
.end method
