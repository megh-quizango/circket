.class public final Lb4/e;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lretrofit2/Callback;
.implements Lcom/personal/sdk/MyCallback;


# instance fields
.field public final synthetic j:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb4/e;->j:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public callbackCall()V
    .locals 1

    .line 1
    iget-object v0, p0, Lb4/e;->j:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onFailure(Lretrofit2/Call;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lb4/e;->j:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->l:Ld0/c;

    .line 4
    .line 5
    iget-object p1, p1, Ld0/c;->l:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p1, Ld0/c;

    .line 8
    .line 9
    iget-object p1, p1, Ld0/c;->l:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p1, Lq4/a;

    .line 12
    .line 13
    iget-object p1, p1, Lq4/a;->l:Landroid/widget/ImageView;

    .line 14
    .line 15
    const/16 p2, 0x8

    .line 16
    .line 17
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public onResponse(Lretrofit2/Call;Lretrofit2/Response;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lb4/e;->j:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;

    .line 2
    .line 3
    iget-object v0, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->l:Ld0/c;

    .line 4
    .line 5
    iget-object v0, v0, Ld0/c;->l:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Ld0/c;

    .line 8
    .line 9
    iget-object v0, v0, Ld0/c;->l:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v0, Lq4/a;

    .line 12
    .line 13
    iget-object v0, v0, Lq4/a;->l:Landroid/widget/ImageView;

    .line 14
    .line 15
    const/16 v1, 0x8

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p2}, Lretrofit2/Response;->isSuccessful()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_4

    .line 25
    .line 26
    invoke-virtual {p2}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    if-nez v0, :cond_0

    .line 31
    .line 32
    goto/16 :goto_1

    .line 33
    .line 34
    :cond_0
    invoke-virtual {p2}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    check-cast p2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/MatchFix;

    .line 39
    .line 40
    invoke-virtual {p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/MatchFix;->getUpcomingFixtures()Ljava/util/ArrayList;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iput-object v0, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->t:Ljava/util/ArrayList;

    .line 45
    .line 46
    invoke-virtual {p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/MatchFix;->getCompletedFixtures()Ljava/util/ArrayList;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    iput-object v0, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->r:Ljava/util/ArrayList;

    .line 51
    .line 52
    invoke-virtual {p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/MatchFix;->getInProgressFixtures()Ljava/util/ArrayList;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    iput-object p2, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->s:Ljava/util/ArrayList;

    .line 57
    .line 58
    iget-object p2, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->n:La4/g;

    .line 59
    .line 60
    if-eqz p2, :cond_1

    .line 61
    .line 62
    iget-object v0, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->r:Ljava/util/ArrayList;

    .line 63
    .line 64
    iget-object p2, p2, La4/g;->k:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast p2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/home/FragmentRecentMatch;

    .line 67
    .line 68
    iput-object v0, p2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/home/FragmentRecentMatch;->l:Ljava/util/ArrayList;

    .line 69
    .line 70
    invoke-virtual {p2}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    if-eqz v0, :cond_1

    .line 75
    .line 76
    invoke-virtual {p2}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    if-nez v0, :cond_1

    .line 85
    .line 86
    iget-object v0, p2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/home/FragmentRecentMatch;->j:Le4/c;

    .line 87
    .line 88
    if-eqz v0, :cond_1

    .line 89
    .line 90
    iget-object p2, p2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/home/FragmentRecentMatch;->l:Ljava/util/ArrayList;

    .line 91
    .line 92
    iput-object p2, v0, Le4/c;->b:Ljava/util/ArrayList;

    .line 93
    .line 94
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$Adapter;->notifyDataSetChanged()V

    .line 95
    .line 96
    .line 97
    :cond_1
    iget-object p2, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->o:La4/g;

    .line 98
    .line 99
    if-eqz p2, :cond_3

    .line 100
    .line 101
    iget-object v0, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->s:Ljava/util/ArrayList;

    .line 102
    .line 103
    iget-object p2, p2, La4/g;->k:Ljava/lang/Object;

    .line 104
    .line 105
    check-cast p2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/home/FragmentLiveMatch;

    .line 106
    .line 107
    invoke-virtual {p2}, Landroidx/fragment/app/Fragment;->isAdded()Z

    .line 108
    .line 109
    .line 110
    move-result v1

    .line 111
    if-nez v1, :cond_2

    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_2
    iget-object p2, p2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/home/FragmentLiveMatch;->j:Le4/c;

    .line 115
    .line 116
    if-eqz p2, :cond_3

    .line 117
    .line 118
    iput-object v0, p2, Le4/c;->b:Ljava/util/ArrayList;

    .line 119
    .line 120
    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView$Adapter;->notifyDataSetChanged()V

    .line 121
    .line 122
    .line 123
    :cond_3
    :goto_0
    iget-object p2, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->p:La4/g;

    .line 124
    .line 125
    if-eqz p2, :cond_4

    .line 126
    .line 127
    iget-object p1, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->t:Ljava/util/ArrayList;

    .line 128
    .line 129
    iget-object p2, p2, La4/g;->k:Ljava/lang/Object;

    .line 130
    .line 131
    check-cast p2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/home/FragmentUpcomingMatch;

    .line 132
    .line 133
    iput-object p1, p2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/home/FragmentUpcomingMatch;->l:Ljava/util/ArrayList;

    .line 134
    .line 135
    invoke-virtual {p2}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    if-eqz p1, :cond_4

    .line 140
    .line 141
    invoke-virtual {p2}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    invoke-virtual {p1}, Landroid/app/Activity;->isDestroyed()Z

    .line 146
    .line 147
    .line 148
    move-result p1

    .line 149
    if-nez p1, :cond_4

    .line 150
    .line 151
    iget-object p1, p2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/home/FragmentUpcomingMatch;->j:Le4/e;

    .line 152
    .line 153
    if-eqz p1, :cond_4

    .line 154
    .line 155
    iget-object p2, p2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/home/FragmentUpcomingMatch;->l:Ljava/util/ArrayList;

    .line 156
    .line 157
    iput-object p2, p1, Le4/e;->b:Ljava/util/ArrayList;

    .line 158
    .line 159
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$Adapter;->notifyDataSetChanged()V

    .line 160
    .line 161
    .line 162
    :cond_4
    :goto_1
    return-void
.end method
