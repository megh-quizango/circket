.class public final Lk4/g;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lj4/d;
.implements Lretrofit2/Callback;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing4thCommFragment;


# direct methods
.method public synthetic constructor <init>(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing4thCommFragment;I)V
    .locals 0

    .line 1
    iput p2, p0, Lk4/g;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Lk4/g;->k:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing4thCommFragment;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lk4/g;->k:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing4thCommFragment;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Landroid/app/Activity;->isDestroyed()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object v1, v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing4thCommFragment;->m:Ll0/h;

    .line 21
    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    iget-object v1, v1, Ll0/h;->l:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v1, Landroid/widget/ImageView;

    .line 27
    .line 28
    const/4 v2, 0x0

    .line 29
    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 30
    .line 31
    .line 32
    :cond_1
    invoke-static {}, Li4/a;->a()Lretrofit2/Retrofit;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    const-class v2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ApiClient/ApiInterface;

    .line 37
    .line 38
    invoke-virtual {v1, v2}, Lretrofit2/Retrofit;->create(Ljava/lang/Class;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    check-cast v1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ApiClient/ApiInterface;

    .line 43
    .line 44
    sget-object v2, Lj4/a;->b:Ljava/lang/String;

    .line 45
    .line 46
    const-string v3, "4"

    .line 47
    .line 48
    invoke-interface {v1, v2, v3, p1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ApiClient/ApiInterface;->getMatchCommentsByOver(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lretrofit2/Call;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    iput-object p1, v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing4thCommFragment;->l:Lretrofit2/Call;

    .line 53
    .line 54
    new-instance v1, Lk4/g;

    .line 55
    .line 56
    const/4 v2, 0x2

    .line 57
    invoke-direct {v1, v0, v2}, Lk4/g;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing4thCommFragment;I)V

    .line 58
    .line 59
    .line 60
    invoke-interface {p1, v1}, Lretrofit2/Call;->enqueue(Lretrofit2/Callback;)V

    .line 61
    .line 62
    .line 63
    :cond_2
    :goto_0
    return-void
.end method

.method public onFailure(Lretrofit2/Call;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iget p1, p0, Lk4/g;->j:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lk4/g;->k:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing4thCommFragment;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing4thCommFragment;->d(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing4thCommFragment;)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :pswitch_0
    iget-object p1, p0, Lk4/g;->k:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing4thCommFragment;

    .line 13
    .line 14
    invoke-static {p1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing4thCommFragment;->d(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing4thCommFragment;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    nop

    .line 19
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public onResponse(Lretrofit2/Call;Lretrofit2/Response;)V
    .locals 2

    .line 1
    iget p1, p0, Lk4/g;->j:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lk4/g;->k:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing4thCommFragment;

    .line 7
    .line 8
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_3

    .line 13
    .line 14
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-virtual {p2}, Lretrofit2/Response;->isSuccessful()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    invoke-virtual {p2}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    invoke-virtual {p2}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    check-cast p2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/CommentsMain;

    .line 42
    .line 43
    invoke-virtual {p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/CommentsMain;->getInnings()Ljava/util/ArrayList;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    if-eqz v0, :cond_2

    .line 48
    .line 49
    invoke-virtual {p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/CommentsMain;->getInnings()Ljava/util/ArrayList;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    const/4 v1, 0x3

    .line 58
    if-le v0, v1, :cond_2

    .line 59
    .line 60
    invoke-virtual {p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/CommentsMain;->getInnings()Ljava/util/ArrayList;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    invoke-virtual {p2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    check-cast p2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Inning;

    .line 69
    .line 70
    iput-object p2, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing4thCommFragment;->n:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Inning;

    .line 71
    .line 72
    invoke-virtual {p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Inning;->getOvers()Ljava/util/ArrayList;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    if-eqz p2, :cond_2

    .line 77
    .line 78
    iget-object p2, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing4thCommFragment;->j:Ld4/j;

    .line 79
    .line 80
    iget-object v0, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing4thCommFragment;->n:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Inning;

    .line 81
    .line 82
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Inning;->getOvers()Ljava/util/ArrayList;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    if-eqz v0, :cond_1

    .line 87
    .line 88
    iget-object v1, p2, Ld4/j;->d:Ljava/util/ArrayList;

    .line 89
    .line 90
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 91
    .line 92
    .line 93
    :cond_1
    iget-object v0, p2, Ld4/j;->e:Ljava/util/ArrayList;

    .line 94
    .line 95
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 96
    .line 97
    .line 98
    iget-object v1, p2, Ld4/j;->c:Ljava/util/ArrayList;

    .line 99
    .line 100
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 101
    .line 102
    .line 103
    iget-object v1, p2, Ld4/j;->d:Ljava/util/ArrayList;

    .line 104
    .line 105
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 106
    .line 107
    .line 108
    const/4 v0, 0x0

    .line 109
    sput-boolean v0, Ld4/j;->f:Z

    .line 110
    .line 111
    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView$Adapter;->notifyDataSetChanged()V

    .line 112
    .line 113
    .line 114
    :cond_2
    invoke-static {p1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing4thCommFragment;->d(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing4thCommFragment;)V

    .line 115
    .line 116
    .line 117
    goto :goto_1

    .line 118
    :cond_3
    :goto_0
    invoke-static {p1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing4thCommFragment;->d(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing4thCommFragment;)V

    .line 119
    .line 120
    .line 121
    :goto_1
    return-void

    .line 122
    :pswitch_0
    iget-object p1, p0, Lk4/g;->k:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing4thCommFragment;

    .line 123
    .line 124
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    if-eqz v0, :cond_7

    .line 129
    .line 130
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 135
    .line 136
    .line 137
    move-result v0

    .line 138
    if-eqz v0, :cond_4

    .line 139
    .line 140
    goto :goto_2

    .line 141
    :cond_4
    invoke-virtual {p2}, Lretrofit2/Response;->isSuccessful()Z

    .line 142
    .line 143
    .line 144
    move-result v0

    .line 145
    if-eqz v0, :cond_6

    .line 146
    .line 147
    invoke-virtual {p2}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    if-eqz v0, :cond_6

    .line 152
    .line 153
    invoke-virtual {p2}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object p2

    .line 157
    check-cast p2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/CommentsMain;

    .line 158
    .line 159
    invoke-virtual {p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/CommentsMain;->getInnings()Ljava/util/ArrayList;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    if-eqz v0, :cond_6

    .line 164
    .line 165
    invoke-virtual {p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/CommentsMain;->getInnings()Ljava/util/ArrayList;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 170
    .line 171
    .line 172
    move-result v0

    .line 173
    const/4 v1, 0x3

    .line 174
    if-le v0, v1, :cond_6

    .line 175
    .line 176
    invoke-virtual {p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/CommentsMain;->getInnings()Ljava/util/ArrayList;

    .line 177
    .line 178
    .line 179
    move-result-object p2

    .line 180
    invoke-virtual {p2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object p2

    .line 184
    check-cast p2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Inning;

    .line 185
    .line 186
    iput-object p2, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing4thCommFragment;->n:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Inning;

    .line 187
    .line 188
    invoke-virtual {p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Inning;->getOvers()Ljava/util/ArrayList;

    .line 189
    .line 190
    .line 191
    move-result-object p2

    .line 192
    if-eqz p2, :cond_6

    .line 193
    .line 194
    iget-object p2, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing4thCommFragment;->j:Ld4/j;

    .line 195
    .line 196
    iget-object v0, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing4thCommFragment;->n:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Inning;

    .line 197
    .line 198
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Inning;->getOvers()Ljava/util/ArrayList;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    iget-object v1, p2, Ld4/j;->c:Ljava/util/ArrayList;

    .line 203
    .line 204
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 205
    .line 206
    .line 207
    if-eqz v0, :cond_5

    .line 208
    .line 209
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 210
    .line 211
    .line 212
    :cond_5
    iget-object v0, p2, Ld4/j;->e:Ljava/util/ArrayList;

    .line 213
    .line 214
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 215
    .line 216
    .line 217
    iget-object v1, p2, Ld4/j;->c:Ljava/util/ArrayList;

    .line 218
    .line 219
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 220
    .line 221
    .line 222
    iget-object v1, p2, Ld4/j;->d:Ljava/util/ArrayList;

    .line 223
    .line 224
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 225
    .line 226
    .line 227
    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView$Adapter;->notifyDataSetChanged()V

    .line 228
    .line 229
    .line 230
    :cond_6
    invoke-static {p1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing4thCommFragment;->d(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing4thCommFragment;)V

    .line 231
    .line 232
    .line 233
    goto :goto_3

    .line 234
    :cond_7
    :goto_2
    invoke-static {p1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing4thCommFragment;->d(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing4thCommFragment;)V

    .line 235
    .line 236
    .line 237
    :goto_3
    return-void

    .line 238
    nop

    .line 239
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method
