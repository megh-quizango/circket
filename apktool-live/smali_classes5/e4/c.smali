.class public Le4/c;
.super Landroidx/recyclerview/widget/RecyclerView$Adapter;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final a:Landroid/app/Activity;

.field public b:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Landroid/app/Activity;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$Adapter;-><init>()V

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
    iput-object v0, p0, Le4/c;->b:Ljava/util/ArrayList;

    .line 10
    .line 11
    iput-object p1, p0, Le4/c;->a:Landroid/app/Activity;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final getItemCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Le4/c;->b:Ljava/util/ArrayList;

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

.method public final onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, Le4/b;

    .line 6
    .line 7
    iget-object v2, v0, Le4/c;->b:Ljava/util/ArrayList;

    .line 8
    .line 9
    move/from16 v3, p2

    .line 10
    .line 11
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    check-cast v2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/CompletedFixture;

    .line 16
    .line 17
    invoke-virtual {v2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/CompletedFixture;->getCompetition()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Competition;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    if-eqz v3, :cond_0

    .line 22
    .line 23
    invoke-virtual {v2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/CompletedFixture;->getCompetition()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Competition;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-virtual {v3}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Competition;->getName()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-virtual {v2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/CompletedFixture;->getName()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    :goto_0
    iget-object v1, v1, Le4/b;->a:Lq4/g;

    .line 37
    .line 38
    iget-object v4, v1, Lq4/g;->n:Landroidx/appcompat/widget/AppCompatTextView;

    .line 39
    .line 40
    invoke-virtual {v4, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 41
    .line 42
    .line 43
    iget-object v3, v1, Lq4/g;->m:Landroidx/appcompat/widget/AppCompatTextView;

    .line 44
    .line 45
    iget-object v4, v1, Lq4/g;->s:Landroidx/appcompat/widget/AppCompatTextView;

    .line 46
    .line 47
    iget-object v5, v1, Lq4/g;->t:Landroidx/appcompat/widget/AppCompatTextView;

    .line 48
    .line 49
    iget-object v6, v1, Lq4/g;->p:Landroidx/appcompat/widget/AppCompatTextView;

    .line 50
    .line 51
    iget-object v7, v1, Lq4/g;->q:Landroidx/appcompat/widget/AppCompatTextView;

    .line 52
    .line 53
    invoke-virtual {v2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/CompletedFixture;->getResultType()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v8

    .line 57
    invoke-virtual {v3, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 58
    .line 59
    .line 60
    iget-object v3, v1, Lq4/g;->v:Landroidx/appcompat/widget/AppCompatTextView;

    .line 61
    .line 62
    invoke-virtual {v2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/CompletedFixture;->getResultText()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v8

    .line 66
    invoke-virtual {v3, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 67
    .line 68
    .line 69
    const/4 v3, 0x0

    .line 70
    :try_start_0
    invoke-virtual {v2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/CompletedFixture;->getCompetition()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Competition;

    .line 71
    .line 72
    .line 73
    move-result-object v8

    .line 74
    if-eqz v8, :cond_1

    .line 75
    .line 76
    invoke-virtual {v2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/CompletedFixture;->getCompetition()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Competition;

    .line 77
    .line 78
    .line 79
    move-result-object v8

    .line 80
    invoke-virtual {v8}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Competition;->getFormats()Ljava/util/ArrayList;

    .line 81
    .line 82
    .line 83
    move-result-object v8

    .line 84
    if-eqz v8, :cond_1

    .line 85
    .line 86
    invoke-virtual {v2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/CompletedFixture;->getCompetition()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Competition;

    .line 87
    .line 88
    .line 89
    move-result-object v8

    .line 90
    invoke-virtual {v8}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Competition;->getFormats()Ljava/util/ArrayList;

    .line 91
    .line 92
    .line 93
    move-result-object v8

    .line 94
    invoke-virtual {v8, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v8

    .line 98
    check-cast v8, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Format;

    .line 99
    .line 100
    invoke-virtual {v8}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Format;->getAssociatedMatchType()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v8

    .line 104
    goto :goto_1

    .line 105
    :cond_1
    invoke-virtual {v2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/CompletedFixture;->getGameType()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v8

    .line 109
    :goto_1
    iget-object v9, v1, Lq4/g;->u:Landroidx/appcompat/widget/AppCompatTextView;

    .line 110
    .line 111
    invoke-virtual {v9, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 112
    .line 113
    .line 114
    :catch_0
    iget-object v8, v1, Lq4/g;->o:Landroidx/appcompat/widget/AppCompatTextView;

    .line 115
    .line 116
    invoke-virtual {v2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/CompletedFixture;->getHomeTeam()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/HomeTeam;

    .line 117
    .line 118
    .line 119
    move-result-object v9

    .line 120
    if-eqz v9, :cond_2

    .line 121
    .line 122
    invoke-virtual {v2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/CompletedFixture;->getHomeTeam()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/HomeTeam;

    .line 123
    .line 124
    .line 125
    move-result-object v9

    .line 126
    invoke-virtual {v9}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/HomeTeam;->getShortName()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v9

    .line 130
    goto :goto_2

    .line 131
    :cond_2
    const-string v9, "Home"

    .line 132
    .line 133
    :goto_2
    invoke-virtual {v8, v9}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 134
    .line 135
    .line 136
    iget-object v8, v1, Lq4/g;->r:Landroidx/appcompat/widget/AppCompatTextView;

    .line 137
    .line 138
    invoke-virtual {v2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/CompletedFixture;->getAwayTeam()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/AwayTeam;

    .line 139
    .line 140
    .line 141
    move-result-object v9

    .line 142
    if-eqz v9, :cond_3

    .line 143
    .line 144
    invoke-virtual {v2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/CompletedFixture;->getAwayTeam()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/AwayTeam;

    .line 145
    .line 146
    .line 147
    move-result-object v9

    .line 148
    invoke-virtual {v9}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/AwayTeam;->getShortName()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v9

    .line 152
    goto :goto_3

    .line 153
    :cond_3
    const-string v9, "Away"

    .line 154
    .line 155
    :goto_3
    invoke-virtual {v8, v9}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 156
    .line 157
    .line 158
    iget-object v8, v0, Le4/c;->a:Landroid/app/Activity;

    .line 159
    .line 160
    invoke-static {v8}, Lcom/bumptech/glide/c;->d(Landroid/app/Activity;)Lcom/bumptech/glide/p;

    .line 161
    .line 162
    .line 163
    move-result-object v9

    .line 164
    invoke-virtual {v2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/CompletedFixture;->getHomeTeam()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/HomeTeam;

    .line 165
    .line 166
    .line 167
    move-result-object v10

    .line 168
    const/4 v11, 0x0

    .line 169
    if-eqz v10, :cond_4

    .line 170
    .line 171
    invoke-virtual {v2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/CompletedFixture;->getHomeTeam()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/HomeTeam;

    .line 172
    .line 173
    .line 174
    move-result-object v10

    .line 175
    invoke-virtual {v10}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/HomeTeam;->getLogoUrl()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v10

    .line 179
    goto :goto_4

    .line 180
    :cond_4
    move-object v10, v11

    .line 181
    :goto_4
    invoke-virtual {v9, v10}, Lcom/bumptech/glide/p;->m(Ljava/lang/String;)Lcom/bumptech/glide/m;

    .line 182
    .line 183
    .line 184
    move-result-object v9

    .line 185
    iget-object v10, v1, Lq4/g;->k:Lde/hdodenhof/circleimageview/CircleImageView;

    .line 186
    .line 187
    invoke-virtual {v9, v10}, Lcom/bumptech/glide/m;->x(Landroid/widget/ImageView;)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {v8}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 191
    .line 192
    .line 193
    move-result-object v8

    .line 194
    invoke-static {v8}, Lcom/bumptech/glide/c;->e(Landroid/content/Context;)Lcom/bumptech/glide/p;

    .line 195
    .line 196
    .line 197
    move-result-object v8

    .line 198
    invoke-virtual {v2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/CompletedFixture;->getAwayTeam()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/AwayTeam;

    .line 199
    .line 200
    .line 201
    move-result-object v9

    .line 202
    if-eqz v9, :cond_5

    .line 203
    .line 204
    invoke-virtual {v2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/CompletedFixture;->getAwayTeam()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/AwayTeam;

    .line 205
    .line 206
    .line 207
    move-result-object v9

    .line 208
    invoke-virtual {v9}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/AwayTeam;->getLogoUrl()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v11

    .line 212
    :cond_5
    invoke-virtual {v8, v11}, Lcom/bumptech/glide/p;->m(Ljava/lang/String;)Lcom/bumptech/glide/m;

    .line 213
    .line 214
    .line 215
    move-result-object v8

    .line 216
    iget-object v9, v1, Lq4/g;->l:Lde/hdodenhof/circleimageview/CircleImageView;

    .line 217
    .line 218
    invoke-virtual {v8, v9}, Lcom/bumptech/glide/m;->x(Landroid/widget/ImageView;)V

    .line 219
    .line 220
    .line 221
    invoke-virtual {v2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/CompletedFixture;->getInnings()Ljava/util/ArrayList;

    .line 222
    .line 223
    .line 224
    move-result-object v8

    .line 225
    if-eqz v8, :cond_c

    .line 226
    .line 227
    invoke-virtual {v2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/CompletedFixture;->getInnings()Ljava/util/ArrayList;

    .line 228
    .line 229
    .line 230
    move-result-object v8

    .line 231
    invoke-virtual {v8}, Ljava/util/ArrayList;->isEmpty()Z

    .line 232
    .line 233
    .line 234
    move-result v8

    .line 235
    if-eqz v8, :cond_6

    .line 236
    .line 237
    goto/16 :goto_8

    .line 238
    .line 239
    :cond_6
    new-instance v8, Ljava/lang/StringBuilder;

    .line 240
    .line 241
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 242
    .line 243
    .line 244
    new-instance v9, Ljava/lang/StringBuilder;

    .line 245
    .line 246
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 247
    .line 248
    .line 249
    new-instance v10, Ljava/lang/StringBuilder;

    .line 250
    .line 251
    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    .line 252
    .line 253
    .line 254
    new-instance v11, Ljava/lang/StringBuilder;

    .line 255
    .line 256
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 257
    .line 258
    .line 259
    invoke-virtual {v2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/CompletedFixture;->getInnings()Ljava/util/ArrayList;

    .line 260
    .line 261
    .line 262
    move-result-object v12

    .line 263
    invoke-virtual {v12}, Ljava/util/ArrayList;->size()I

    .line 264
    .line 265
    .line 266
    move-result v13

    .line 267
    :goto_5
    if-ge v3, v13, :cond_b

    .line 268
    .line 269
    invoke-virtual {v12, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    move-result-object v14

    .line 273
    add-int/lit8 v3, v3, 0x1

    .line 274
    .line 275
    check-cast v14, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;

    .line 276
    .line 277
    invoke-virtual {v2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/CompletedFixture;->getHomeTeamId()Ljava/lang/Integer;

    .line 278
    .line 279
    .line 280
    move-result-object v15

    .line 281
    move/from16 p1, v3

    .line 282
    .line 283
    invoke-virtual {v14}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->getBattingTeamId()Ljava/lang/Integer;

    .line 284
    .line 285
    .line 286
    move-result-object v3

    .line 287
    invoke-virtual {v15, v3}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    .line 288
    .line 289
    .line 290
    move-result v3

    .line 291
    new-instance v15, Ljava/lang/StringBuilder;

    .line 292
    .line 293
    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    .line 294
    .line 295
    .line 296
    move/from16 p2, v3

    .line 297
    .line 298
    invoke-virtual {v14}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->getNumberOfWicketsFallen()Ljava/lang/Integer;

    .line 299
    .line 300
    .line 301
    move-result-object v3

    .line 302
    invoke-virtual {v15, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 303
    .line 304
    .line 305
    invoke-virtual {v14}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->getIsDeclared()Ljava/lang/Boolean;

    .line 306
    .line 307
    .line 308
    move-result-object v3

    .line 309
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 310
    .line 311
    .line 312
    move-result v3

    .line 313
    if-eqz v3, :cond_7

    .line 314
    .line 315
    const-string v3, "d-"

    .line 316
    .line 317
    goto :goto_6

    .line 318
    :cond_7
    const-string v3, "-"

    .line 319
    .line 320
    :goto_6
    invoke-virtual {v15, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 321
    .line 322
    .line 323
    invoke-virtual {v14}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->getRunsScored()Ljava/lang/Integer;

    .line 324
    .line 325
    .line 326
    move-result-object v3

    .line 327
    invoke-virtual {v15, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 328
    .line 329
    .line 330
    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 331
    .line 332
    .line 333
    move-result-object v3

    .line 334
    const-string v15, " "

    .line 335
    .line 336
    move-object/from16 v16, v12

    .line 337
    .line 338
    const-string v12, " & "

    .line 339
    .line 340
    if-eqz p2, :cond_9

    .line 341
    .line 342
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->length()I

    .line 343
    .line 344
    .line 345
    move-result v17

    .line 346
    if-lez v17, :cond_8

    .line 347
    .line 348
    invoke-virtual {v8, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 349
    .line 350
    .line 351
    :cond_8
    invoke-virtual {v8, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 352
    .line 353
    .line 354
    invoke-virtual {v14}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->getOversBowled()Ljava/lang/String;

    .line 355
    .line 356
    .line 357
    move-result-object v3

    .line 358
    invoke-virtual {v10, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 359
    .line 360
    .line 361
    invoke-virtual {v10, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 362
    .line 363
    .line 364
    goto :goto_7

    .line 365
    :cond_9
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->length()I

    .line 366
    .line 367
    .line 368
    move-result v17

    .line 369
    if-lez v17, :cond_a

    .line 370
    .line 371
    invoke-virtual {v9, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 372
    .line 373
    .line 374
    :cond_a
    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 375
    .line 376
    .line 377
    invoke-virtual {v14}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->getOversBowled()Ljava/lang/String;

    .line 378
    .line 379
    .line 380
    move-result-object v3

    .line 381
    invoke-virtual {v11, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 382
    .line 383
    .line 384
    invoke-virtual {v11, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 385
    .line 386
    .line 387
    :goto_7
    move/from16 v3, p1

    .line 388
    .line 389
    move-object/from16 v12, v16

    .line 390
    .line 391
    goto :goto_5

    .line 392
    :cond_b
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 393
    .line 394
    .line 395
    move-result-object v3

    .line 396
    invoke-virtual {v7, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 397
    .line 398
    .line 399
    new-instance v3, Ljava/lang/StringBuilder;

    .line 400
    .line 401
    const-string v7, "("

    .line 402
    .line 403
    invoke-direct {v3, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 404
    .line 405
    .line 406
    invoke-virtual {v3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 407
    .line 408
    .line 409
    const-string v8, ")"

    .line 410
    .line 411
    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 412
    .line 413
    .line 414
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 415
    .line 416
    .line 417
    move-result-object v3

    .line 418
    invoke-virtual {v6, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 419
    .line 420
    .line 421
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 422
    .line 423
    .line 424
    move-result-object v3

    .line 425
    invoke-virtual {v5, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 426
    .line 427
    .line 428
    new-instance v3, Ljava/lang/StringBuilder;

    .line 429
    .line 430
    invoke-direct {v3, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 431
    .line 432
    .line 433
    invoke-virtual {v3, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 434
    .line 435
    .line 436
    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 437
    .line 438
    .line 439
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 440
    .line 441
    .line 442
    move-result-object v3

    .line 443
    invoke-virtual {v4, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 444
    .line 445
    .line 446
    goto :goto_9

    .line 447
    :cond_c
    :goto_8
    const-string v3, "0-0"

    .line 448
    .line 449
    invoke-virtual {v7, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 450
    .line 451
    .line 452
    const-string v7, "(0.0)"

    .line 453
    .line 454
    invoke-virtual {v6, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 455
    .line 456
    .line 457
    invoke-virtual {v5, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 458
    .line 459
    .line 460
    invoke-virtual {v4, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 461
    .line 462
    .line 463
    :goto_9
    iget-object v1, v1, Lq4/g;->w:Landroidx/cardview/widget/CardView;

    .line 464
    .line 465
    new-instance v3, Le4/a;

    .line 466
    .line 467
    const/4 v4, 0x0

    .line 468
    invoke-direct {v3, v4, v0, v2}, Le4/a;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 469
    .line 470
    .line 471
    invoke-virtual {v1, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 472
    .line 473
    .line 474
    return-void
.end method

.method public final onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;
    .locals 19

    .line 1
    new-instance v0, Le4/b;

    .line 2
    .line 3
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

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
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$layout;->view_current_match:I

    .line 12
    .line 13
    const/4 v3, 0x0

    .line 14
    move-object/from16 v4, p1

    .line 15
    .line 16
    invoke-virtual {v1, v2, v4, v3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->MT_iv_flag1:I

    .line 21
    .line 22
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    move-object v6, v3

    .line 27
    check-cast v6, Lde/hdodenhof/circleimageview/CircleImageView;

    .line 28
    .line 29
    if-eqz v6, :cond_0

    .line 30
    .line 31
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->MT_iv_flag2:I

    .line 32
    .line 33
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    move-object v7, v3

    .line 38
    check-cast v7, Lde/hdodenhof/circleimageview/CircleImageView;

    .line 39
    .line 40
    if-eqz v7, :cond_0

    .line 41
    .line 42
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->MT_result_tv:I

    .line 43
    .line 44
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    move-object v8, v3

    .line 49
    check-cast v8, Landroidx/appcompat/widget/AppCompatTextView;

    .line 50
    .line 51
    if-eqz v8, :cond_0

    .line 52
    .line 53
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->MT_Series_name_tv:I

    .line 54
    .line 55
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    move-object v9, v3

    .line 60
    check-cast v9, Landroidx/appcompat/widget/AppCompatTextView;

    .line 61
    .line 62
    if-eqz v9, :cond_0

    .line 63
    .line 64
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->MT_T1_name:I

    .line 65
    .line 66
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    move-object v10, v3

    .line 71
    check-cast v10, Landroidx/appcompat/widget/AppCompatTextView;

    .line 72
    .line 73
    if-eqz v10, :cond_0

    .line 74
    .line 75
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->MT_T1_ovs:I

    .line 76
    .line 77
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    move-object v11, v3

    .line 82
    check-cast v11, Landroidx/appcompat/widget/AppCompatTextView;

    .line 83
    .line 84
    if-eqz v11, :cond_0

    .line 85
    .line 86
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->MT_T1_score:I

    .line 87
    .line 88
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    move-object v12, v3

    .line 93
    check-cast v12, Landroidx/appcompat/widget/AppCompatTextView;

    .line 94
    .line 95
    if-eqz v12, :cond_0

    .line 96
    .line 97
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->MT_T1_score_00:I

    .line 98
    .line 99
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    check-cast v3, Landroidx/appcompat/widget/AppCompatTextView;

    .line 104
    .line 105
    if-eqz v3, :cond_0

    .line 106
    .line 107
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->MT_T2_name:I

    .line 108
    .line 109
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 110
    .line 111
    .line 112
    move-result-object v3

    .line 113
    move-object v13, v3

    .line 114
    check-cast v13, Landroidx/appcompat/widget/AppCompatTextView;

    .line 115
    .line 116
    if-eqz v13, :cond_0

    .line 117
    .line 118
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->MT_T2_ovs:I

    .line 119
    .line 120
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 121
    .line 122
    .line 123
    move-result-object v3

    .line 124
    move-object v14, v3

    .line 125
    check-cast v14, Landroidx/appcompat/widget/AppCompatTextView;

    .line 126
    .line 127
    if-eqz v14, :cond_0

    .line 128
    .line 129
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->MT_T2_score:I

    .line 130
    .line 131
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 132
    .line 133
    .line 134
    move-result-object v3

    .line 135
    move-object v15, v3

    .line 136
    check-cast v15, Landroidx/appcompat/widget/AppCompatTextView;

    .line 137
    .line 138
    if-eqz v15, :cond_0

    .line 139
    .line 140
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->MT_T2_score_00:I

    .line 141
    .line 142
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 143
    .line 144
    .line 145
    move-result-object v3

    .line 146
    check-cast v3, Landroidx/appcompat/widget/AppCompatTextView;

    .line 147
    .line 148
    if-eqz v3, :cond_0

    .line 149
    .line 150
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->MT_type:I

    .line 151
    .line 152
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 153
    .line 154
    .line 155
    move-result-object v3

    .line 156
    move-object/from16 v16, v3

    .line 157
    .line 158
    check-cast v16, Landroidx/appcompat/widget/AppCompatTextView;

    .line 159
    .line 160
    if-eqz v16, :cond_0

    .line 161
    .line 162
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->MT_won_tv:I

    .line 163
    .line 164
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 165
    .line 166
    .line 167
    move-result-object v3

    .line 168
    move-object/from16 v17, v3

    .line 169
    .line 170
    check-cast v17, Landroidx/appcompat/widget/AppCompatTextView;

    .line 171
    .line 172
    if-eqz v17, :cond_0

    .line 173
    .line 174
    move-object v5, v1

    .line 175
    check-cast v5, Landroidx/cardview/widget/CardView;

    .line 176
    .line 177
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ly_current_mt:I

    .line 178
    .line 179
    invoke-static {v1, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 180
    .line 181
    .line 182
    move-result-object v3

    .line 183
    check-cast v3, Landroid/widget/LinearLayout;

    .line 184
    .line 185
    if-eqz v3, :cond_0

    .line 186
    .line 187
    new-instance v4, Lq4/g;

    .line 188
    .line 189
    move-object/from16 v18, v5

    .line 190
    .line 191
    invoke-direct/range {v4 .. v18}, Lq4/g;-><init>(Landroidx/cardview/widget/CardView;Lde/hdodenhof/circleimageview/CircleImageView;Lde/hdodenhof/circleimageview/CircleImageView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/cardview/widget/CardView;)V

    .line 192
    .line 193
    .line 194
    invoke-direct {v0, v5}, Landroidx/recyclerview/widget/RecyclerView$ViewHolder;-><init>(Landroid/view/View;)V

    .line 195
    .line 196
    .line 197
    iput-object v4, v0, Le4/b;->a:Lq4/g;

    .line 198
    .line 199
    return-object v0

    .line 200
    :cond_0
    invoke-virtual {v1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v0

    .line 208
    new-instance v1, Ljava/lang/NullPointerException;

    .line 209
    .line 210
    const-string v2, "Missing required view with ID: "

    .line 211
    .line 212
    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v0

    .line 216
    invoke-direct {v1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    throw v1
.end method
