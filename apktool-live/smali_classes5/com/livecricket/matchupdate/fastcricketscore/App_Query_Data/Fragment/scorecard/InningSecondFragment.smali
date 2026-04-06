.class public Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/scorecard/InningSecondFragment;
.super Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/CommonUtils/ViewPagerFragment;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public j:Lf4/f;

.field public k:Lf4/b;

.field public l:Lf4/d;

.field public m:Lq4/e;

.field public n:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;

.field public o:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/CommonUtils/ViewPagerFragment;-><init>()V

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
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/scorecard/InningSecondFragment;->o:Ljava/util/ArrayList;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final c(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;Ljava/util/ArrayList;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/scorecard/InningSecondFragment;->d(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;Ljava/util/ArrayList;)V

    .line 4
    .line 5
    .line 6
    :cond_0
    return-void
.end method

.method public final d(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;Ljava/util/ArrayList;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/scorecard/InningSecondFragment;->m:Lq4/e;

    .line 2
    .line 3
    iget-object v0, v0, Lq4/e;->k:Landroid/widget/TextView;

    .line 4
    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->getTotalExtras()Ljava/lang/Integer;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-virtual {v2}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string v2, " ("

    .line 22
    .line 23
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->getWideBalls()Ljava/lang/Integer;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v3, "w, "

    .line 34
    .line 35
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->getNoBalls()Ljava/lang/Integer;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string v3, "nb, "

    .line 46
    .line 47
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->getByesRuns()Ljava/lang/Integer;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    const-string v3, "b, "

    .line 58
    .line 59
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->getLegByesRuns()Ljava/lang/Integer;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    const-string v3, " lb) "

    .line 70
    .line 71
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 79
    .line 80
    .line 81
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/scorecard/InningSecondFragment;->m:Lq4/e;

    .line 82
    .line 83
    iget-object v0, v0, Lq4/e;->l:Landroid/widget/TextView;

    .line 84
    .line 85
    new-instance v1, Ljava/lang/StringBuilder;

    .line 86
    .line 87
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 88
    .line 89
    .line 90
    invoke-virtual {p1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->getRunsScored()Ljava/lang/Integer;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    invoke-virtual {v3}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    const-string v3, "/"

    .line 102
    .line 103
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {p1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->getNumberOfWicketsFallen()Ljava/lang/Integer;

    .line 107
    .line 108
    .line 109
    move-result-object v3

    .line 110
    invoke-virtual {v3}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {p1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->getOversBowled()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v2

    .line 124
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    const-string v2, " overs)"

    .line 128
    .line 129
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 137
    .line 138
    .line 139
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/scorecard/InningSecondFragment;->j:Lf4/f;

    .line 140
    .line 141
    invoke-virtual {p1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->getBatsmen()Ljava/util/ArrayList;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    iput-object v1, v0, Lf4/f;->a:Ljava/util/ArrayList;

    .line 146
    .line 147
    iput-object p2, v0, Lf4/f;->b:Ljava/util/ArrayList;

    .line 148
    .line 149
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$Adapter;->notifyDataSetChanged()V

    .line 150
    .line 151
    .line 152
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/scorecard/InningSecondFragment;->k:Lf4/b;

    .line 153
    .line 154
    invoke-virtual {p1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->getBowlers()Ljava/util/ArrayList;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    iput-object v1, v0, Lf4/b;->a:Ljava/util/ArrayList;

    .line 159
    .line 160
    iput-object p2, v0, Lf4/b;->b:Ljava/util/ArrayList;

    .line 161
    .line 162
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$Adapter;->notifyDataSetChanged()V

    .line 163
    .line 164
    .line 165
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/scorecard/InningSecondFragment;->l:Lf4/d;

    .line 166
    .line 167
    invoke-virtual {p1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->getWickets()Ljava/util/ArrayList;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    iput-object p1, v0, Lf4/d;->a:Ljava/util/ArrayList;

    .line 172
    .line 173
    iput-object p2, v0, Lf4/d;->b:Ljava/util/ArrayList;

    .line 174
    .line 175
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$Adapter;->notifyDataSetChanged()V

    .line 176
    .line 177
    .line 178
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    const-string v0, "2ndInning"

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;

    .line 15
    .line 16
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/scorecard/InningSecondFragment;->n:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;

    .line 17
    .line 18
    const-string v0, "playerList"

    .line 19
    .line 20
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Ljava/util/ArrayList;

    .line 25
    .line 26
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/scorecard/InningSecondFragment;->o:Ljava/util/ArrayList;

    .line 27
    .line 28
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 0

    .line 1
    invoke-static {p1, p2}, Lq4/e;->a(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lq4/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/scorecard/InningSecondFragment;->m:Lq4/e;

    .line 6
    .line 7
    iget-object p1, p1, Lq4/e;->o:Landroid/view/View;

    .line 8
    .line 9
    check-cast p1, Landroidx/recyclerview/widget/RecyclerView;

    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 12
    .line 13
    .line 14
    new-instance p2, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 15
    .line 16
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 17
    .line 18
    .line 19
    move-result-object p3

    .line 20
    invoke-direct {p2, p3}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/scorecard/InningSecondFragment;->m:Lq4/e;

    .line 27
    .line 28
    iget-object p1, p1, Lq4/e;->o:Landroid/view/View;

    .line 29
    .line 30
    check-cast p1, Landroidx/recyclerview/widget/RecyclerView;

    .line 31
    .line 32
    new-instance p2, Landroidx/recyclerview/widget/DefaultItemAnimator;

    .line 33
    .line 34
    invoke-direct {p2}, Landroidx/recyclerview/widget/DefaultItemAnimator;-><init>()V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->setItemAnimator(Landroidx/recyclerview/widget/RecyclerView$ItemAnimator;)V

    .line 38
    .line 39
    .line 40
    new-instance p1, Lf4/f;

    .line 41
    .line 42
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    invoke-direct {p1, p2}, Lf4/f;-><init>(Landroid/app/Activity;)V

    .line 47
    .line 48
    .line 49
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/scorecard/InningSecondFragment;->j:Lf4/f;

    .line 50
    .line 51
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/scorecard/InningSecondFragment;->m:Lq4/e;

    .line 52
    .line 53
    iget-object p2, p2, Lq4/e;->o:Landroid/view/View;

    .line 54
    .line 55
    check-cast p2, Landroidx/recyclerview/widget/RecyclerView;

    .line 56
    .line 57
    invoke-virtual {p2, p1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V

    .line 58
    .line 59
    .line 60
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/scorecard/InningSecondFragment;->m:Lq4/e;

    .line 61
    .line 62
    iget-object p1, p1, Lq4/e;->p:Landroid/view/View;

    .line 63
    .line 64
    check-cast p1, Landroidx/recyclerview/widget/RecyclerView;

    .line 65
    .line 66
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 67
    .line 68
    .line 69
    new-instance p2, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 70
    .line 71
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 72
    .line 73
    .line 74
    move-result-object p3

    .line 75
    invoke-direct {p2, p3}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V

    .line 79
    .line 80
    .line 81
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/scorecard/InningSecondFragment;->m:Lq4/e;

    .line 82
    .line 83
    iget-object p1, p1, Lq4/e;->p:Landroid/view/View;

    .line 84
    .line 85
    check-cast p1, Landroidx/recyclerview/widget/RecyclerView;

    .line 86
    .line 87
    new-instance p2, Landroidx/recyclerview/widget/DefaultItemAnimator;

    .line 88
    .line 89
    invoke-direct {p2}, Landroidx/recyclerview/widget/DefaultItemAnimator;-><init>()V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->setItemAnimator(Landroidx/recyclerview/widget/RecyclerView$ItemAnimator;)V

    .line 93
    .line 94
    .line 95
    new-instance p1, Lf4/b;

    .line 96
    .line 97
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 98
    .line 99
    .line 100
    move-result-object p2

    .line 101
    invoke-direct {p1, p2}, Lf4/b;-><init>(Landroid/app/Activity;)V

    .line 102
    .line 103
    .line 104
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/scorecard/InningSecondFragment;->k:Lf4/b;

    .line 105
    .line 106
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/scorecard/InningSecondFragment;->m:Lq4/e;

    .line 107
    .line 108
    iget-object p2, p2, Lq4/e;->p:Landroid/view/View;

    .line 109
    .line 110
    check-cast p2, Landroidx/recyclerview/widget/RecyclerView;

    .line 111
    .line 112
    invoke-virtual {p2, p1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V

    .line 113
    .line 114
    .line 115
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/scorecard/InningSecondFragment;->m:Lq4/e;

    .line 116
    .line 117
    iget-object p1, p1, Lq4/e;->n:Landroid/view/View;

    .line 118
    .line 119
    check-cast p1, Landroidx/recyclerview/widget/RecyclerView;

    .line 120
    .line 121
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 122
    .line 123
    .line 124
    new-instance p2, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 125
    .line 126
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 127
    .line 128
    .line 129
    move-result-object p3

    .line 130
    invoke-direct {p2, p3}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V

    .line 134
    .line 135
    .line 136
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/scorecard/InningSecondFragment;->m:Lq4/e;

    .line 137
    .line 138
    iget-object p1, p1, Lq4/e;->n:Landroid/view/View;

    .line 139
    .line 140
    check-cast p1, Landroidx/recyclerview/widget/RecyclerView;

    .line 141
    .line 142
    new-instance p2, Landroidx/recyclerview/widget/DefaultItemAnimator;

    .line 143
    .line 144
    invoke-direct {p2}, Landroidx/recyclerview/widget/DefaultItemAnimator;-><init>()V

    .line 145
    .line 146
    .line 147
    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->setItemAnimator(Landroidx/recyclerview/widget/RecyclerView$ItemAnimator;)V

    .line 148
    .line 149
    .line 150
    new-instance p1, Lf4/d;

    .line 151
    .line 152
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 153
    .line 154
    .line 155
    move-result-object p2

    .line 156
    invoke-direct {p1, p2}, Lf4/d;-><init>(Landroid/app/Activity;)V

    .line 157
    .line 158
    .line 159
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/scorecard/InningSecondFragment;->l:Lf4/d;

    .line 160
    .line 161
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/scorecard/InningSecondFragment;->m:Lq4/e;

    .line 162
    .line 163
    iget-object p2, p2, Lq4/e;->n:Landroid/view/View;

    .line 164
    .line 165
    check-cast p2, Landroidx/recyclerview/widget/RecyclerView;

    .line 166
    .line 167
    invoke-virtual {p2, p1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V

    .line 168
    .line 169
    .line 170
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/scorecard/InningSecondFragment;->n:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;

    .line 171
    .line 172
    if-eqz p1, :cond_0

    .line 173
    .line 174
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/scorecard/InningSecondFragment;->o:Ljava/util/ArrayList;

    .line 175
    .line 176
    invoke-virtual {p0, p1, p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/scorecard/InningSecondFragment;->d(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;Ljava/util/ArrayList;)V

    .line 177
    .line 178
    .line 179
    :cond_0
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/scorecard/InningSecondFragment;->m:Lq4/e;

    .line 180
    .line 181
    iget-object p1, p1, Lq4/e;->m:Landroid/view/ViewGroup;

    .line 182
    .line 183
    check-cast p1, Landroidx/core/widget/NestedScrollView;

    .line 184
    .line 185
    return-object p1
.end method
