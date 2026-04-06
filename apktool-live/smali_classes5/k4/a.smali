.class public final Lk4/a;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lj4/d;
.implements Lretrofit2/Callback;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing1stCommFragment;


# direct methods
.method public synthetic constructor <init>(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing1stCommFragment;I)V
    .locals 0

    .line 1
    iput p2, p0, Lk4/a;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Lk4/a;->k:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing1stCommFragment;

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
    iget-object v0, p0, Lk4/a;->k:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing1stCommFragment;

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
    iget-object v1, v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing1stCommFragment;->m:Ll0/h;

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
    const-string v3, "1"

    .line 47
    .line 48
    invoke-interface {v1, v2, v3, p1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ApiClient/ApiInterface;->getMatchCommentsByOver(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lretrofit2/Call;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    iput-object p1, v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing1stCommFragment;->l:Lretrofit2/Call;

    .line 53
    .line 54
    new-instance v1, Lk4/a;

    .line 55
    .line 56
    const/4 v2, 0x2

    .line 57
    invoke-direct {v1, v0, v2}, Lk4/a;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing1stCommFragment;I)V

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
    iget p1, p0, Lk4/a;->j:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lk4/a;->k:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing1stCommFragment;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing1stCommFragment;->d(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing1stCommFragment;)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :pswitch_0
    iget-object p1, p0, Lk4/a;->k:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing1stCommFragment;

    .line 13
    .line 14
    invoke-static {p1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing1stCommFragment;->d(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing1stCommFragment;)V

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
    .locals 6

    .line 1
    iget p1, p0, Lk4/a;->j:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lk4/a;->k:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing1stCommFragment;

    .line 7
    .line 8
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_2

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
    if-eqz v0, :cond_1

    .line 30
    .line 31
    invoke-virtual {p2}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    if-eqz v0, :cond_1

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
    if-eqz v0, :cond_1

    .line 48
    .line 49
    invoke-virtual {p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/CommentsMain;->getInnings()Ljava/util/ArrayList;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-nez v0, :cond_1

    .line 58
    .line 59
    invoke-virtual {p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/CommentsMain;->getInnings()Ljava/util/ArrayList;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    const/4 v0, 0x0

    .line 64
    invoke-virtual {p2, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    check-cast p2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Inning;

    .line 69
    .line 70
    iput-object p2, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing1stCommFragment;->n:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Inning;

    .line 71
    .line 72
    invoke-virtual {p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Inning;->getOvers()Ljava/util/ArrayList;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    if-eqz p2, :cond_1

    .line 77
    .line 78
    iget-object p2, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing1stCommFragment;->j:Ld4/d;

    .line 79
    .line 80
    iget-object v1, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing1stCommFragment;->n:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Inning;

    .line 81
    .line 82
    invoke-virtual {v1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Inning;->getOvers()Ljava/util/ArrayList;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    iget-object v2, p2, Ld4/d;->e:Ljava/util/ArrayList;

    .line 87
    .line 88
    iget-object v3, p2, Ld4/d;->d:Ljava/util/ArrayList;

    .line 89
    .line 90
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 95
    .line 96
    .line 97
    iget-object v4, p2, Ld4/d;->e:Ljava/util/ArrayList;

    .line 98
    .line 99
    invoke-virtual {v4}, Ljava/util/ArrayList;->clear()V

    .line 100
    .line 101
    .line 102
    iget-object v5, p2, Ld4/d;->c:Ljava/util/ArrayList;

    .line 103
    .line 104
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 105
    .line 106
    .line 107
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 108
    .line 109
    .line 110
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 111
    .line 112
    .line 113
    move-result v1

    .line 114
    invoke-virtual {p2, v2, v1}, Landroidx/recyclerview/widget/RecyclerView$Adapter;->notifyItemRangeInserted(II)V

    .line 115
    .line 116
    .line 117
    sput-boolean v0, Ld4/d;->f:Z

    .line 118
    .line 119
    :cond_1
    invoke-static {p1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing1stCommFragment;->d(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing1stCommFragment;)V

    .line 120
    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_2
    :goto_0
    invoke-static {p1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing1stCommFragment;->d(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing1stCommFragment;)V

    .line 124
    .line 125
    .line 126
    :goto_1
    return-void

    .line 127
    :pswitch_0
    iget-object p1, p0, Lk4/a;->k:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing1stCommFragment;

    .line 128
    .line 129
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    if-eqz v0, :cond_5

    .line 134
    .line 135
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 140
    .line 141
    .line 142
    move-result v0

    .line 143
    if-eqz v0, :cond_3

    .line 144
    .line 145
    goto :goto_2

    .line 146
    :cond_3
    invoke-virtual {p2}, Lretrofit2/Response;->isSuccessful()Z

    .line 147
    .line 148
    .line 149
    move-result v0

    .line 150
    if-eqz v0, :cond_4

    .line 151
    .line 152
    invoke-virtual {p2}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    if-eqz v0, :cond_4

    .line 157
    .line 158
    invoke-virtual {p2}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object p2

    .line 162
    check-cast p2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/CommentsMain;

    .line 163
    .line 164
    invoke-virtual {p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/CommentsMain;->getInnings()Ljava/util/ArrayList;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    if-eqz v0, :cond_4

    .line 169
    .line 170
    invoke-virtual {p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/CommentsMain;->getInnings()Ljava/util/ArrayList;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 175
    .line 176
    .line 177
    move-result v0

    .line 178
    if-nez v0, :cond_4

    .line 179
    .line 180
    invoke-virtual {p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/CommentsMain;->getInnings()Ljava/util/ArrayList;

    .line 181
    .line 182
    .line 183
    move-result-object p2

    .line 184
    const/4 v0, 0x0

    .line 185
    invoke-virtual {p2, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object p2

    .line 189
    check-cast p2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Inning;

    .line 190
    .line 191
    iput-object p2, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing1stCommFragment;->n:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Inning;

    .line 192
    .line 193
    invoke-virtual {p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Inning;->getOvers()Ljava/util/ArrayList;

    .line 194
    .line 195
    .line 196
    move-result-object p2

    .line 197
    if-eqz p2, :cond_4

    .line 198
    .line 199
    iget-object p2, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing1stCommFragment;->j:Ld4/d;

    .line 200
    .line 201
    iget-object v0, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing1stCommFragment;->n:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Inning;

    .line 202
    .line 203
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Inning;->getOvers()Ljava/util/ArrayList;

    .line 204
    .line 205
    .line 206
    move-result-object v0

    .line 207
    iget-object v1, p2, Ld4/d;->c:Ljava/util/ArrayList;

    .line 208
    .line 209
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 210
    .line 211
    .line 212
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 213
    .line 214
    .line 215
    iget-object v0, p2, Ld4/d;->e:Ljava/util/ArrayList;

    .line 216
    .line 217
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 218
    .line 219
    .line 220
    iget-object v1, p2, Ld4/d;->c:Ljava/util/ArrayList;

    .line 221
    .line 222
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 223
    .line 224
    .line 225
    iget-object v1, p2, Ld4/d;->d:Ljava/util/ArrayList;

    .line 226
    .line 227
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 228
    .line 229
    .line 230
    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView$Adapter;->notifyDataSetChanged()V

    .line 231
    .line 232
    .line 233
    :cond_4
    invoke-static {p1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing1stCommFragment;->d(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing1stCommFragment;)V

    .line 234
    .line 235
    .line 236
    goto :goto_3

    .line 237
    :cond_5
    :goto_2
    invoke-static {p1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing1stCommFragment;->d(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/commentary/Ing1stCommFragment;)V

    .line 238
    .line 239
    .line 240
    :goto_3
    return-void

    .line 241
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method
