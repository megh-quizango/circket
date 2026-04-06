.class public Lh4/c;
.super Landroidx/recyclerview/widget/RecyclerView$Adapter;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public a:Ljava/util/ArrayList;

.field public b:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;


# direct methods
.method public constructor <init>(Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$Adapter;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance p1, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lh4/c;->a:Ljava/util/ArrayList;

    .line 10
    .line 11
    return-void
.end method

.method public static a(Landroid/view/View;Ljava/lang/Boolean;Ljava/lang/Number;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_2

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 11
    .line 12
    .line 13
    instance-of p1, p0, Landroid/widget/TextView;

    .line 14
    .line 15
    if-eqz p1, :cond_1

    .line 16
    .line 17
    check-cast p0, Landroid/widget/TextView;

    .line 18
    .line 19
    if-eqz p2, :cond_0

    .line 20
    .line 21
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const-string p1, "0"

    .line 27
    .line 28
    :goto_0
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    return-void

    .line 32
    :cond_2
    const/16 p1, 0x8

    .line 33
    .line 34
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 35
    .line 36
    .line 37
    return-void
.end method


# virtual methods
.method public final getItemCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lh4/c;->a:Ljava/util/ArrayList;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return v0

    .line 7
    :cond_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public final getItemViewType(I)I
    .locals 1

    .line 1
    iget-object v0, p0, Lh4/c;->a:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->isGroup()Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    return p1

    .line 17
    :cond_0
    const/4 p1, 0x2

    .line 18
    return p1
.end method

.method public final onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lh4/c;->a:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    check-cast p2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;

    .line 8
    .line 9
    instance-of v0, p1, Lh4/b;

    .line 10
    .line 11
    const/16 v1, 0x8

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    if-eqz v0, :cond_2

    .line 15
    .line 16
    check-cast p1, Lh4/b;

    .line 17
    .line 18
    iget-object p1, p1, Lh4/b;->a:Ld0/c;

    .line 19
    .line 20
    invoke-virtual {p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->getGroupName()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    invoke-virtual {p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->getGroupName()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_0

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    iget-object v0, p1, Ld0/c;->l:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast v0, Landroidx/appcompat/widget/AppCompatTextView;

    .line 44
    .line 45
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 46
    .line 47
    .line 48
    iget-object p1, p1, Ld0/c;->l:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast p1, Landroidx/appcompat/widget/AppCompatTextView;

    .line 51
    .line 52
    invoke-virtual {p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->getGroupName()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :cond_1
    :goto_0
    iget-object p1, p1, Ld0/c;->l:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast p1, Landroidx/appcompat/widget/AppCompatTextView;

    .line 63
    .line 64
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    :cond_2
    check-cast p1, Lh4/a;

    .line 69
    .line 70
    iget-object p1, p1, Lh4/a;->a:Lq4/i;

    .line 71
    .line 72
    iget-object v0, p1, Lq4/i;->n:Landroid/widget/TextView;

    .line 73
    .line 74
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 75
    .line 76
    .line 77
    iget-object v0, p1, Lq4/i;->k:Landroid/widget/GridLayout;

    .line 78
    .line 79
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 80
    .line 81
    .line 82
    :try_start_0
    iget-object v0, p1, Lq4/i;->s:Landroidx/appcompat/widget/AppCompatTextView;

    .line 83
    .line 84
    invoke-virtual {p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->getTeam()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Team;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    invoke-virtual {v1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Team;->getName()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 93
    .line 94
    .line 95
    goto :goto_1

    .line 96
    :catch_0
    move-exception v0

    .line 97
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 98
    .line 99
    .line 100
    :goto_1
    iget-object v0, p1, Lq4/i;->p:Landroidx/appcompat/widget/AppCompatTextView;

    .line 101
    .line 102
    iget-object v1, p0, Lh4/c;->b:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;

    .line 103
    .line 104
    invoke-virtual {v1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;->getHasPlayed()Ljava/lang/Boolean;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    invoke-virtual {p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->getPlayed()Ljava/lang/Integer;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    invoke-static {v0, v1, v2}, Lh4/c;->a(Landroid/view/View;Ljava/lang/Boolean;Ljava/lang/Number;)V

    .line 113
    .line 114
    .line 115
    iget-object v0, p1, Lq4/i;->v:Landroidx/appcompat/widget/AppCompatTextView;

    .line 116
    .line 117
    iget-object v1, p0, Lh4/c;->b:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;

    .line 118
    .line 119
    invoke-virtual {v1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;->getHasWon()Ljava/lang/Boolean;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    invoke-virtual {p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->getWon()Ljava/lang/Integer;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    invoke-static {v0, v1, v2}, Lh4/c;->a(Landroid/view/View;Ljava/lang/Boolean;Ljava/lang/Number;)V

    .line 128
    .line 129
    .line 130
    iget-object v0, p1, Lq4/i;->o:Landroidx/appcompat/widget/AppCompatTextView;

    .line 131
    .line 132
    iget-object v1, p0, Lh4/c;->b:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;

    .line 133
    .line 134
    invoke-virtual {v1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;->getHasLost()Ljava/lang/Boolean;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    invoke-virtual {p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->getLost()Ljava/lang/Integer;

    .line 139
    .line 140
    .line 141
    move-result-object v2

    .line 142
    invoke-static {v0, v1, v2}, Lh4/c;->a(Landroid/view/View;Ljava/lang/Boolean;Ljava/lang/Number;)V

    .line 143
    .line 144
    .line 145
    iget-object v0, p1, Lq4/i;->u:Landroidx/appcompat/widget/AppCompatTextView;

    .line 146
    .line 147
    iget-object v1, p0, Lh4/c;->b:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;

    .line 148
    .line 149
    invoke-virtual {v1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;->getHasTied()Ljava/lang/Boolean;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    invoke-virtual {p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->getMatchTied()Ljava/lang/Integer;

    .line 154
    .line 155
    .line 156
    move-result-object v2

    .line 157
    invoke-static {v0, v1, v2}, Lh4/c;->a(Landroid/view/View;Ljava/lang/Boolean;Ljava/lang/Number;)V

    .line 158
    .line 159
    .line 160
    iget-object v0, p1, Lq4/i;->m:Landroidx/appcompat/widget/AppCompatTextView;

    .line 161
    .line 162
    iget-object v1, p0, Lh4/c;->b:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;

    .line 163
    .line 164
    invoke-virtual {v1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;->getHasDrawn()Ljava/lang/Boolean;

    .line 165
    .line 166
    .line 167
    move-result-object v1

    .line 168
    invoke-virtual {p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->getDrawn()Ljava/lang/Integer;

    .line 169
    .line 170
    .line 171
    move-result-object v2

    .line 172
    invoke-static {v0, v1, v2}, Lh4/c;->a(Landroid/view/View;Ljava/lang/Boolean;Ljava/lang/Number;)V

    .line 173
    .line 174
    .line 175
    iget-object v0, p1, Lq4/i;->r:Landroidx/appcompat/widget/AppCompatTextView;

    .line 176
    .line 177
    iget-object v1, p0, Lh4/c;->b:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;

    .line 178
    .line 179
    invoke-virtual {v1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;->getHasNoResult()Ljava/lang/Boolean;

    .line 180
    .line 181
    .line 182
    move-result-object v1

    .line 183
    invoke-virtual {p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->getNoResult()Ljava/lang/Integer;

    .line 184
    .line 185
    .line 186
    move-result-object v2

    .line 187
    invoke-static {v0, v1, v2}, Lh4/c;->a(Landroid/view/View;Ljava/lang/Boolean;Ljava/lang/Number;)V

    .line 188
    .line 189
    .line 190
    iget-object v0, p1, Lq4/i;->l:Landroidx/appcompat/widget/AppCompatTextView;

    .line 191
    .line 192
    iget-object v1, p0, Lh4/c;->b:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;

    .line 193
    .line 194
    invoke-virtual {v1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;->getHasBonus()Ljava/lang/Boolean;

    .line 195
    .line 196
    .line 197
    move-result-object v1

    .line 198
    invoke-virtual {p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->getBonus()Ljava/lang/Double;

    .line 199
    .line 200
    .line 201
    move-result-object v2

    .line 202
    invoke-static {v0, v1, v2}, Lh4/c;->a(Landroid/view/View;Ljava/lang/Boolean;Ljava/lang/Number;)V

    .line 203
    .line 204
    .line 205
    iget-object v0, p1, Lq4/i;->t:Landroidx/appcompat/widget/AppCompatTextView;

    .line 206
    .line 207
    iget-object v1, p0, Lh4/c;->b:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;

    .line 208
    .line 209
    invoke-virtual {v1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;->getHasPoints()Ljava/lang/Boolean;

    .line 210
    .line 211
    .line 212
    move-result-object v1

    .line 213
    invoke-virtual {p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->getPoints()Ljava/lang/Double;

    .line 214
    .line 215
    .line 216
    move-result-object v2

    .line 217
    invoke-static {v0, v1, v2}, Lh4/c;->a(Landroid/view/View;Ljava/lang/Boolean;Ljava/lang/Number;)V

    .line 218
    .line 219
    .line 220
    iget-object p1, p1, Lq4/i;->q:Landroidx/appcompat/widget/AppCompatTextView;

    .line 221
    .line 222
    iget-object v0, p0, Lh4/c;->b:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;

    .line 223
    .line 224
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;->getHasNetRunRate()Ljava/lang/Boolean;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    invoke-virtual {p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->getNetRunRate()Ljava/lang/Double;

    .line 229
    .line 230
    .line 231
    move-result-object p2

    .line 232
    invoke-static {p1, v0, p2}, Lh4/c;->a(Landroid/view/View;Ljava/lang/Boolean;Ljava/lang/Number;)V

    .line 233
    .line 234
    .line 235
    return-void
.end method

.method public final onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;
    .locals 19

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {v1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const/4 v2, 0x1

    .line 12
    const-string v3, "Missing required view with ID: "

    .line 13
    .line 14
    const/4 v4, 0x0

    .line 15
    move/from16 v5, p2

    .line 16
    .line 17
    if-ne v5, v2, :cond_1

    .line 18
    .line 19
    new-instance v2, Lh4/b;

    .line 20
    .line 21
    sget v5, Lcom/livecricket/matchupdate/fastcricketscore/R$layout;->view_teams_group:I

    .line 22
    .line 23
    invoke-virtual {v1, v5, v0, v4}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_group_nm:I

    .line 28
    .line 29
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    check-cast v4, Landroidx/appcompat/widget/AppCompatTextView;

    .line 34
    .line 35
    if-eqz v4, :cond_0

    .line 36
    .line 37
    new-instance v1, Ld0/c;

    .line 38
    .line 39
    check-cast v0, Landroid/widget/LinearLayout;

    .line 40
    .line 41
    const/16 v3, 0x15

    .line 42
    .line 43
    invoke-direct {v1, v3, v0, v4}, Ld0/c;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    invoke-direct {v2, v0}, Landroidx/recyclerview/widget/RecyclerView$ViewHolder;-><init>(Landroid/view/View;)V

    .line 47
    .line 48
    .line 49
    iput-object v1, v2, Lh4/b;->a:Ld0/c;

    .line 50
    .line 51
    return-object v2

    .line 52
    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    new-instance v1, Ljava/lang/NullPointerException;

    .line 61
    .line 62
    invoke-virtual {v3, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-direct {v1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    throw v1

    .line 70
    :cond_1
    new-instance v2, Lh4/a;

    .line 71
    .line 72
    sget v5, Lcom/livecricket/matchupdate/fastcricketscore/R$layout;->view_teams_points:I

    .line 73
    .line 74
    invoke-virtual {v1, v5, v0, v4}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->grid_point_data:I

    .line 79
    .line 80
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 81
    .line 82
    .line 83
    move-result-object v4

    .line 84
    move-object v7, v4

    .line 85
    check-cast v7, Landroid/widget/GridLayout;

    .line 86
    .line 87
    if-eqz v7, :cond_2

    .line 88
    .line 89
    move-object v6, v0

    .line 90
    check-cast v6, Landroid/widget/LinearLayout;

    .line 91
    .line 92
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_bounce_point:I

    .line 93
    .line 94
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    move-object v8, v4

    .line 99
    check-cast v8, Landroidx/appcompat/widget/AppCompatTextView;

    .line 100
    .line 101
    if-eqz v8, :cond_2

    .line 102
    .line 103
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_draw:I

    .line 104
    .line 105
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 106
    .line 107
    .line 108
    move-result-object v4

    .line 109
    move-object v9, v4

    .line 110
    check-cast v9, Landroidx/appcompat/widget/AppCompatTextView;

    .line 111
    .line 112
    if-eqz v9, :cond_2

    .line 113
    .line 114
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_group_name:I

    .line 115
    .line 116
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 117
    .line 118
    .line 119
    move-result-object v4

    .line 120
    move-object v10, v4

    .line 121
    check-cast v10, Landroid/widget/TextView;

    .line 122
    .line 123
    if-eqz v10, :cond_2

    .line 124
    .line 125
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_lost:I

    .line 126
    .line 127
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 128
    .line 129
    .line 130
    move-result-object v4

    .line 131
    move-object v11, v4

    .line 132
    check-cast v11, Landroidx/appcompat/widget/AppCompatTextView;

    .line 133
    .line 134
    if-eqz v11, :cond_2

    .line 135
    .line 136
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_matches:I

    .line 137
    .line 138
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 139
    .line 140
    .line 141
    move-result-object v4

    .line 142
    move-object v12, v4

    .line 143
    check-cast v12, Landroidx/appcompat/widget/AppCompatTextView;

    .line 144
    .line 145
    if-eqz v12, :cond_2

    .line 146
    .line 147
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_net_runrate:I

    .line 148
    .line 149
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 150
    .line 151
    .line 152
    move-result-object v4

    .line 153
    move-object v13, v4

    .line 154
    check-cast v13, Landroidx/appcompat/widget/AppCompatTextView;

    .line 155
    .line 156
    if-eqz v13, :cond_2

    .line 157
    .line 158
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_no_result:I

    .line 159
    .line 160
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 161
    .line 162
    .line 163
    move-result-object v4

    .line 164
    move-object v14, v4

    .line 165
    check-cast v14, Landroidx/appcompat/widget/AppCompatTextView;

    .line 166
    .line 167
    if-eqz v14, :cond_2

    .line 168
    .line 169
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_team_nm:I

    .line 170
    .line 171
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 172
    .line 173
    .line 174
    move-result-object v4

    .line 175
    move-object v15, v4

    .line 176
    check-cast v15, Landroidx/appcompat/widget/AppCompatTextView;

    .line 177
    .line 178
    if-eqz v15, :cond_2

    .line 179
    .line 180
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_team_point:I

    .line 181
    .line 182
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 183
    .line 184
    .line 185
    move-result-object v4

    .line 186
    move-object/from16 v16, v4

    .line 187
    .line 188
    check-cast v16, Landroidx/appcompat/widget/AppCompatTextView;

    .line 189
    .line 190
    if-eqz v16, :cond_2

    .line 191
    .line 192
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_tied:I

    .line 193
    .line 194
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 195
    .line 196
    .line 197
    move-result-object v4

    .line 198
    move-object/from16 v17, v4

    .line 199
    .line 200
    check-cast v17, Landroidx/appcompat/widget/AppCompatTextView;

    .line 201
    .line 202
    if-eqz v17, :cond_2

    .line 203
    .line 204
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_won:I

    .line 205
    .line 206
    invoke-static {v0, v1}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 207
    .line 208
    .line 209
    move-result-object v4

    .line 210
    move-object/from16 v18, v4

    .line 211
    .line 212
    check-cast v18, Landroidx/appcompat/widget/AppCompatTextView;

    .line 213
    .line 214
    if-eqz v18, :cond_2

    .line 215
    .line 216
    new-instance v5, Lq4/i;

    .line 217
    .line 218
    invoke-direct/range {v5 .. v18}, Lq4/i;-><init>(Landroid/widget/LinearLayout;Landroid/widget/GridLayout;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroid/widget/TextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;)V

    .line 219
    .line 220
    .line 221
    invoke-direct {v2, v6}, Landroidx/recyclerview/widget/RecyclerView$ViewHolder;-><init>(Landroid/view/View;)V

    .line 222
    .line 223
    .line 224
    iput-object v5, v2, Lh4/a;->a:Lq4/i;

    .line 225
    .line 226
    return-object v2

    .line 227
    :cond_2
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 228
    .line 229
    .line 230
    move-result-object v0

    .line 231
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v0

    .line 235
    new-instance v1, Ljava/lang/NullPointerException;

    .line 236
    .line 237
    invoke-virtual {v3, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    invoke-direct {v1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 242
    .line 243
    .line 244
    throw v1
.end method
