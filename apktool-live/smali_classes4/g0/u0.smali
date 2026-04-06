.class public final Lg0/u0;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lretrofit2/Callback;


# instance fields
.field public j:Z

.field public k:Ljava/lang/Object;


# virtual methods
.method public declared-synchronized a(Ll0/i0;Z)V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lg0/u0;->j:Z

    .line 3
    .line 4
    const/4 v1, 0x1

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iput-boolean v1, p0, Lg0/u0;->j:Z

    .line 11
    .line 12
    invoke-interface {p1}, Ll0/i0;->recycle()V

    .line 13
    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    iput-boolean p1, p0, Lg0/u0;->j:Z

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    goto :goto_2

    .line 21
    :cond_1
    :goto_0
    iget-object p2, p0, Lg0/u0;->k:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast p2, Landroid/os/Handler;

    .line 24
    .line 25
    invoke-virtual {p2, v1, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    .line 31
    .line 32
    :goto_1
    monitor-exit p0

    .line 33
    return-void

    .line 34
    :goto_2
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 35
    throw p1
.end method

.method public b(Lcom/google/android/gms/internal/play_billing/zzkh;)V
    .locals 5

    .line 1
    iget-boolean v0, p0, Lg0/u0;->j:Z

    .line 2
    .line 3
    const-string v1, "BillingLogger"

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string p1, "Skipping logging since initialization failed."

    .line 8
    .line 9
    invoke-static {v1, p1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    :try_start_0
    iget-object v0, p0, Lg0/u0;->k:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v0, Ln1/z;

    .line 16
    .line 17
    new-instance v2, Lk1/a;

    .line 18
    .line 19
    sget-object v3, Lk1/f;->j:Lk1/f;

    .line 20
    .line 21
    const/4 v4, 0x0

    .line 22
    invoke-direct {v2, p1, v3, v4}, Lk1/a;-><init>(Ljava/lang/Object;Lk1/f;Lk1/b;)V

    .line 23
    .line 24
    .line 25
    new-instance p1, Lg3/z;

    .line 26
    .line 27
    const/4 v3, 0x1

    .line 28
    invoke-direct {p1, v3}, Lg3/z;-><init>(I)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v2, p1}, Ln1/z;->a(Lk1/a;Lk1/k;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :catchall_0
    const-string p1, "logging failed."

    .line 36
    .line 37
    invoke-static {v1, p1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public onFailure(Lretrofit2/Call;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lg0/u0;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentScoreCard;

    .line 4
    .line 5
    iget-object p2, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentScoreCard;->l:Lq1/a;

    .line 6
    .line 7
    if-eqz p2, :cond_1

    .line 8
    .line 9
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->isAdded()Z

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    if-nez p2, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object p1, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentScoreCard;->l:Lq1/a;

    .line 17
    .line 18
    iget-object p1, p1, Lq1/a;->l:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast p1, Landroid/widget/ImageView;

    .line 21
    .line 22
    const/16 p2, 0x8

    .line 23
    .line 24
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 25
    .line 26
    .line 27
    :cond_1
    :goto_0
    return-void
.end method

.method public onResponse(Lretrofit2/Call;Lretrofit2/Response;)V
    .locals 10

    .line 1
    iget-object p1, p0, Lg0/u0;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentScoreCard;

    .line 4
    .line 5
    iget-object v0, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentScoreCard;->l:Lq1/a;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->isAdded()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object v0, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentScoreCard;->l:Lq1/a;

    .line 17
    .line 18
    iget-object v0, v0, Lq1/a;->l:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, Landroid/widget/ImageView;

    .line 21
    .line 22
    const/16 v1, 0x8

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 25
    .line 26
    .line 27
    :cond_1
    :goto_0
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->isAdded()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_9

    .line 32
    .line 33
    invoke-virtual {p2}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    if-nez v0, :cond_2

    .line 38
    .line 39
    goto/16 :goto_1

    .line 40
    .line 41
    :cond_2
    invoke-virtual {p2}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    check-cast p2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Scorecard;

    .line 46
    .line 47
    invoke-virtual {p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Scorecard;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Fixture;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    if-eqz v0, :cond_9

    .line 52
    .line 53
    invoke-virtual {p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Scorecard;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Fixture;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Fixture;->getInnings()Ljava/util/ArrayList;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    if-nez v0, :cond_3

    .line 62
    .line 63
    goto/16 :goto_1

    .line 64
    .line 65
    :cond_3
    invoke-virtual {p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Scorecard;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Fixture;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Fixture;->getInnings()Ljava/util/ArrayList;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    iget-boolean v1, p0, Lg0/u0;->j:Z

    .line 74
    .line 75
    const/4 v2, 0x1

    .line 76
    if-nez v1, :cond_8

    .line 77
    .line 78
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->requireActivity()Landroidx/fragment/app/FragmentActivity;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    new-instance v1, Lf4/g;

    .line 83
    .line 84
    invoke-virtual {v0}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-direct {v1, v0}, Lf4/g;-><init>(Landroidx/fragment/app/FragmentManager;)V

    .line 89
    .line 90
    .line 91
    iput-object v1, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentScoreCard;->k:Lf4/g;

    .line 92
    .line 93
    invoke-virtual {p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Scorecard;->getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Fixture;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Fixture;->getInnings()Ljava/util/ArrayList;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-virtual {p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Scorecard;->getPlayers()Ljava/util/ArrayList;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 106
    .line 107
    .line 108
    move-result v3

    .line 109
    const-string v4, "playerList"

    .line 110
    .line 111
    if-lt v3, v2, :cond_4

    .line 112
    .line 113
    iget-object v3, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentScoreCard;->k:Lf4/g;

    .line 114
    .line 115
    const/4 v5, 0x0

    .line 116
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v6

    .line 120
    check-cast v6, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;

    .line 121
    .line 122
    new-instance v7, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/scorecard/InningFirstFragment;

    .line 123
    .line 124
    invoke-direct {v7}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/scorecard/InningFirstFragment;-><init>()V

    .line 125
    .line 126
    .line 127
    new-instance v8, Landroid/os/Bundle;

    .line 128
    .line 129
    invoke-direct {v8}, Landroid/os/Bundle;-><init>()V

    .line 130
    .line 131
    .line 132
    const-string v9, "1stInning"

    .line 133
    .line 134
    invoke-virtual {v8, v9, v6}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v8, v4, v1}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v7, v8}, Landroidx/fragment/app/Fragment;->setArguments(Landroid/os/Bundle;)V

    .line 141
    .line 142
    .line 143
    const-string v6, "1st"

    .line 144
    .line 145
    invoke-static {p2, v5, v6}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentScoreCard;->b(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Scorecard;ILjava/lang/String;)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v5

    .line 149
    invoke-virtual {v3, v7, v5}, Lf4/g;->a(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/CommonUtils/ViewPagerFragment;Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    :cond_4
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 153
    .line 154
    .line 155
    move-result v3

    .line 156
    const/4 v5, 0x2

    .line 157
    if-lt v3, v5, :cond_5

    .line 158
    .line 159
    iget-object v3, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentScoreCard;->k:Lf4/g;

    .line 160
    .line 161
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object v6

    .line 165
    check-cast v6, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;

    .line 166
    .line 167
    new-instance v7, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/scorecard/InningSecondFragment;

    .line 168
    .line 169
    invoke-direct {v7}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/scorecard/InningSecondFragment;-><init>()V

    .line 170
    .line 171
    .line 172
    new-instance v8, Landroid/os/Bundle;

    .line 173
    .line 174
    invoke-direct {v8}, Landroid/os/Bundle;-><init>()V

    .line 175
    .line 176
    .line 177
    const-string v9, "2ndInning"

    .line 178
    .line 179
    invoke-virtual {v8, v9, v6}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {v8, v4, v1}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {v7, v8}, Landroidx/fragment/app/Fragment;->setArguments(Landroid/os/Bundle;)V

    .line 186
    .line 187
    .line 188
    const-string v6, "2nd"

    .line 189
    .line 190
    invoke-static {p2, v2, v6}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentScoreCard;->b(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Scorecard;ILjava/lang/String;)Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v2

    .line 194
    invoke-virtual {v3, v7, v2}, Lf4/g;->a(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/CommonUtils/ViewPagerFragment;Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    :cond_5
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 198
    .line 199
    .line 200
    move-result v2

    .line 201
    const/4 v3, 0x3

    .line 202
    if-lt v2, v3, :cond_6

    .line 203
    .line 204
    iget-object v2, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentScoreCard;->k:Lf4/g;

    .line 205
    .line 206
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object v6

    .line 210
    check-cast v6, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;

    .line 211
    .line 212
    new-instance v7, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/scorecard/InningThirdFragment;

    .line 213
    .line 214
    invoke-direct {v7}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/scorecard/InningThirdFragment;-><init>()V

    .line 215
    .line 216
    .line 217
    new-instance v8, Landroid/os/Bundle;

    .line 218
    .line 219
    invoke-direct {v8}, Landroid/os/Bundle;-><init>()V

    .line 220
    .line 221
    .line 222
    const-string v9, "3rdInning"

    .line 223
    .line 224
    invoke-virtual {v8, v9, v6}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 225
    .line 226
    .line 227
    invoke-virtual {v8, v4, v1}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 228
    .line 229
    .line 230
    invoke-virtual {v7, v8}, Landroidx/fragment/app/Fragment;->setArguments(Landroid/os/Bundle;)V

    .line 231
    .line 232
    .line 233
    const-string v6, "3rd"

    .line 234
    .line 235
    invoke-static {p2, v5, v6}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentScoreCard;->b(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Scorecard;ILjava/lang/String;)Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object v5

    .line 239
    invoke-virtual {v2, v7, v5}, Lf4/g;->a(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/CommonUtils/ViewPagerFragment;Ljava/lang/String;)V

    .line 240
    .line 241
    .line 242
    :cond_6
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 243
    .line 244
    .line 245
    move-result v2

    .line 246
    const/4 v5, 0x4

    .line 247
    if-lt v2, v5, :cond_7

    .line 248
    .line 249
    iget-object v2, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentScoreCard;->k:Lf4/g;

    .line 250
    .line 251
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 252
    .line 253
    .line 254
    move-result-object v5

    .line 255
    check-cast v5, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;

    .line 256
    .line 257
    new-instance v6, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/scorecard/InningFourFragment;

    .line 258
    .line 259
    invoke-direct {v6}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/scorecard/InningFourFragment;-><init>()V

    .line 260
    .line 261
    .line 262
    new-instance v7, Landroid/os/Bundle;

    .line 263
    .line 264
    invoke-direct {v7}, Landroid/os/Bundle;-><init>()V

    .line 265
    .line 266
    .line 267
    const-string v8, "4thInning"

    .line 268
    .line 269
    invoke-virtual {v7, v8, v5}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 270
    .line 271
    .line 272
    invoke-virtual {v7, v4, v1}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 273
    .line 274
    .line 275
    invoke-virtual {v6, v7}, Landroidx/fragment/app/Fragment;->setArguments(Landroid/os/Bundle;)V

    .line 276
    .line 277
    .line 278
    const-string v1, "4th"

    .line 279
    .line 280
    invoke-static {p2, v3, v1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentScoreCard;->b(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Scorecard;ILjava/lang/String;)Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object p2

    .line 284
    invoke-virtual {v2, v6, p2}, Lf4/g;->a(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/CommonUtils/ViewPagerFragment;Ljava/lang/String;)V

    .line 285
    .line 286
    .line 287
    :cond_7
    iget-object p2, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentScoreCard;->l:Lq1/a;

    .line 288
    .line 289
    iget-object p2, p2, Lq1/a;->n:Ljava/lang/Object;

    .line 290
    .line 291
    check-cast p2, Landroidx/viewpager/widget/ViewPager;

    .line 292
    .line 293
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 294
    .line 295
    .line 296
    move-result v0

    .line 297
    invoke-virtual {p2, v0}, Landroidx/viewpager/widget/ViewPager;->setOffscreenPageLimit(I)V

    .line 298
    .line 299
    .line 300
    iget-object p2, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentScoreCard;->l:Lq1/a;

    .line 301
    .line 302
    iget-object p2, p2, Lq1/a;->n:Ljava/lang/Object;

    .line 303
    .line 304
    check-cast p2, Landroidx/viewpager/widget/ViewPager;

    .line 305
    .line 306
    iget-object v0, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentScoreCard;->k:Lf4/g;

    .line 307
    .line 308
    invoke-virtual {p2, v0}, Landroidx/viewpager/widget/ViewPager;->setAdapter(Landroidx/viewpager/widget/PagerAdapter;)V

    .line 309
    .line 310
    .line 311
    iget-object p1, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentScoreCard;->l:Lq1/a;

    .line 312
    .line 313
    iget-object p2, p1, Lq1/a;->m:Ljava/lang/Object;

    .line 314
    .line 315
    check-cast p2, Lcom/google/android/material/tabs/TabLayout;

    .line 316
    .line 317
    iget-object p1, p1, Lq1/a;->n:Ljava/lang/Object;

    .line 318
    .line 319
    check-cast p1, Landroidx/viewpager/widget/ViewPager;

    .line 320
    .line 321
    invoke-virtual {p2, p1}, Lcom/google/android/material/tabs/TabLayout;->setupWithViewPager(Landroidx/viewpager/widget/ViewPager;)V

    .line 322
    .line 323
    .line 324
    return-void

    .line 325
    :cond_8
    iget-object v1, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentScoreCard;->k:Lf4/g;

    .line 326
    .line 327
    if-eqz v1, :cond_9

    .line 328
    .line 329
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 330
    .line 331
    .line 332
    move-result v1

    .line 333
    if-nez v1, :cond_9

    .line 334
    .line 335
    iget-object p1, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentScoreCard;->k:Lf4/g;

    .line 336
    .line 337
    invoke-static {v0, v2}, Landroidx/compose/ui/graphics/vector/a;->g(Ljava/util/ArrayList;I)Ljava/lang/Object;

    .line 338
    .line 339
    .line 340
    move-result-object v0

    .line 341
    check-cast v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;

    .line 342
    .line 343
    invoke-virtual {p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Scorecard;->getPlayers()Ljava/util/ArrayList;

    .line 344
    .line 345
    .line 346
    move-result-object p2

    .line 347
    iget-object p1, p1, Lf4/g;->a:Ljava/util/ArrayList;

    .line 348
    .line 349
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 350
    .line 351
    .line 352
    move-result v1

    .line 353
    if-nez v1, :cond_9

    .line 354
    .line 355
    invoke-static {p1, v2}, Landroidx/compose/ui/graphics/vector/a;->g(Ljava/util/ArrayList;I)Ljava/lang/Object;

    .line 356
    .line 357
    .line 358
    move-result-object p1

    .line 359
    check-cast p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/CommonUtils/ViewPagerFragment;

    .line 360
    .line 361
    invoke-virtual {p1, v0, p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/CommonUtils/ViewPagerFragment;->c(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;Ljava/util/ArrayList;)V

    .line 362
    .line 363
    .line 364
    :cond_9
    :goto_1
    return-void
.end method
