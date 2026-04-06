.class public final Lz3/l;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lcom/google/firebase/database/ValueEventListener;


# instance fields
.field public final synthetic a:Lcom/livecricket/matchupdate/fastcricketscore/Activity/TournamentListActivity;


# direct methods
.method public constructor <init>(Lcom/livecricket/matchupdate/fastcricketscore/Activity/TournamentListActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lz3/l;->a:Lcom/livecricket/matchupdate/fastcricketscore/Activity/TournamentListActivity;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onCancelled(Lcom/google/firebase/database/DatabaseError;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lz3/l;->a:Lcom/livecricket/matchupdate/fastcricketscore/Activity/TournamentListActivity;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/TournamentListActivity;->n:Landroid/widget/ProgressBar;

    .line 4
    .line 5
    const/16 v0, 0x8

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final onDataChange(Lcom/google/firebase/database/DataSnapshot;)V
    .locals 16

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    invoke-virtual {v0}, Lcom/google/firebase/database/DataSnapshot;->exists()Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    move-object/from16 v4, p0

    .line 13
    .line 14
    iget-object v5, v4, Lz3/l;->a:Lcom/livecricket/matchupdate/fastcricketscore/Activity/TournamentListActivity;

    .line 15
    .line 16
    if-eqz v2, :cond_7

    .line 17
    .line 18
    new-instance v2, Lcom/livecricket/matchupdate/fastcricketscore/Models/MainModel;

    .line 19
    .line 20
    invoke-direct {v2}, Lcom/livecricket/matchupdate/fastcricketscore/Models/MainModel;-><init>()V

    .line 21
    .line 22
    .line 23
    iget-object v6, v5, Lcom/livecricket/matchupdate/fastcricketscore/Activity/TournamentListActivity;->l:Landroid/widget/TextView;

    .line 24
    .line 25
    const-string v7, "league_name"

    .line 26
    .line 27
    invoke-virtual {v0, v7}, Lcom/google/firebase/database/DataSnapshot;->child(Ljava/lang/String;)Lcom/google/firebase/database/DataSnapshot;

    .line 28
    .line 29
    .line 30
    move-result-object v8

    .line 31
    const-class v9, Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {v8, v9}, Lcom/google/firebase/database/DataSnapshot;->getValue(Ljava/lang/Class;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v8

    .line 37
    check-cast v8, Ljava/lang/CharSequence;

    .line 38
    .line 39
    invoke-virtual {v6, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, v7}, Lcom/google/firebase/database/DataSnapshot;->child(Ljava/lang/String;)Lcom/google/firebase/database/DataSnapshot;

    .line 43
    .line 44
    .line 45
    move-result-object v6

    .line 46
    invoke-virtual {v6, v9}, Lcom/google/firebase/database/DataSnapshot;->getValue(Ljava/lang/Class;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v6

    .line 50
    check-cast v6, Ljava/lang/String;

    .line 51
    .line 52
    invoke-virtual {v2, v6}, Lcom/livecricket/matchupdate/fastcricketscore/Models/MainModel;->setLeague_name(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    const-string v6, "banner"

    .line 56
    .line 57
    invoke-virtual {v0, v6}, Lcom/google/firebase/database/DataSnapshot;->child(Ljava/lang/String;)Lcom/google/firebase/database/DataSnapshot;

    .line 58
    .line 59
    .line 60
    move-result-object v8

    .line 61
    invoke-virtual {v8, v9}, Lcom/google/firebase/database/DataSnapshot;->getValue(Ljava/lang/Class;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v8

    .line 65
    check-cast v8, Ljava/lang/String;

    .line 66
    .line 67
    invoke-virtual {v2, v8}, Lcom/livecricket/matchupdate/fastcricketscore/Models/MainModel;->setBanner(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    sget-object v8, Lcom/personal/sdk/AdConstValue;->Common_Streaming_Link:Ljava/lang/String;

    .line 71
    .line 72
    const-string v10, "Common_Streaming_Link"

    .line 73
    .line 74
    invoke-virtual {v0, v10}, Lcom/google/firebase/database/DataSnapshot;->child(Ljava/lang/String;)Lcom/google/firebase/database/DataSnapshot;

    .line 75
    .line 76
    .line 77
    move-result-object v10

    .line 78
    invoke-virtual {v10, v9}, Lcom/google/firebase/database/DataSnapshot;->getValue(Ljava/lang/Class;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v10

    .line 82
    check-cast v10, Ljava/lang/String;

    .line 83
    .line 84
    invoke-static {v8, v10}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    sget-object v8, Lcom/personal/sdk/AdConstValue;->Image_Hide_Logo:Ljava/lang/String;

    .line 88
    .line 89
    const-string v10, "Image_Hide_Logo"

    .line 90
    .line 91
    invoke-virtual {v0, v10}, Lcom/google/firebase/database/DataSnapshot;->child(Ljava/lang/String;)Lcom/google/firebase/database/DataSnapshot;

    .line 92
    .line 93
    .line 94
    move-result-object v10

    .line 95
    invoke-virtual {v10, v9}, Lcom/google/firebase/database/DataSnapshot;->getValue(Ljava/lang/Class;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v10

    .line 99
    check-cast v10, Ljava/lang/String;

    .line 100
    .line 101
    invoke-static {v8, v10}, Lcom/personal/sdk/Ad_SharedPref;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    sget-object v8, Lcom/personal/sdk/AdConstValue;->App_Streaming_Player_Status:Ljava/lang/String;

    .line 105
    .line 106
    const-string v10, "App_Streaming_Player_Status"

    .line 107
    .line 108
    invoke-virtual {v0, v10}, Lcom/google/firebase/database/DataSnapshot;->child(Ljava/lang/String;)Lcom/google/firebase/database/DataSnapshot;

    .line 109
    .line 110
    .line 111
    move-result-object v11

    .line 112
    const-class v12, Ljava/lang/Integer;

    .line 113
    .line 114
    invoke-virtual {v11, v12}, Lcom/google/firebase/database/DataSnapshot;->getValue(Ljava/lang/Class;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v11

    .line 118
    if-eqz v11, :cond_0

    .line 119
    .line 120
    invoke-virtual {v0, v10}, Lcom/google/firebase/database/DataSnapshot;->child(Ljava/lang/String;)Lcom/google/firebase/database/DataSnapshot;

    .line 121
    .line 122
    .line 123
    move-result-object v10

    .line 124
    invoke-virtual {v10, v12}, Lcom/google/firebase/database/DataSnapshot;->getValue(Ljava/lang/Class;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v10

    .line 128
    check-cast v10, Ljava/lang/Integer;

    .line 129
    .line 130
    goto :goto_0

    .line 131
    :cond_0
    move-object v10, v1

    .line 132
    :goto_0
    invoke-static {v8, v10}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 133
    .line 134
    .line 135
    sget-object v8, Lcom/personal/sdk/AdConstValue;->App_Direct_TV_Mode:Ljava/lang/String;

    .line 136
    .line 137
    const-string v10, "App_Direct_TV_Mode"

    .line 138
    .line 139
    invoke-virtual {v0, v10}, Lcom/google/firebase/database/DataSnapshot;->child(Ljava/lang/String;)Lcom/google/firebase/database/DataSnapshot;

    .line 140
    .line 141
    .line 142
    move-result-object v11

    .line 143
    invoke-virtual {v11, v12}, Lcom/google/firebase/database/DataSnapshot;->getValue(Ljava/lang/Class;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v11

    .line 147
    if-eqz v11, :cond_1

    .line 148
    .line 149
    invoke-virtual {v0, v10}, Lcom/google/firebase/database/DataSnapshot;->child(Ljava/lang/String;)Lcom/google/firebase/database/DataSnapshot;

    .line 150
    .line 151
    .line 152
    move-result-object v10

    .line 153
    invoke-virtual {v10, v12}, Lcom/google/firebase/database/DataSnapshot;->getValue(Ljava/lang/Class;)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v10

    .line 157
    check-cast v10, Ljava/lang/Integer;

    .line 158
    .line 159
    goto :goto_1

    .line 160
    :cond_1
    move-object v10, v1

    .line 161
    :goto_1
    invoke-static {v8, v10}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 162
    .line 163
    .line 164
    sget-object v8, Lcom/personal/sdk/AdConstValue;->Ads_CountDown:Ljava/lang/String;

    .line 165
    .line 166
    const-string v10, "Ads_CountDown"

    .line 167
    .line 168
    invoke-virtual {v0, v10}, Lcom/google/firebase/database/DataSnapshot;->child(Ljava/lang/String;)Lcom/google/firebase/database/DataSnapshot;

    .line 169
    .line 170
    .line 171
    move-result-object v11

    .line 172
    invoke-virtual {v11, v12}, Lcom/google/firebase/database/DataSnapshot;->getValue(Ljava/lang/Class;)Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v11

    .line 176
    if-eqz v11, :cond_2

    .line 177
    .line 178
    invoke-virtual {v0, v10}, Lcom/google/firebase/database/DataSnapshot;->child(Ljava/lang/String;)Lcom/google/firebase/database/DataSnapshot;

    .line 179
    .line 180
    .line 181
    move-result-object v10

    .line 182
    invoke-virtual {v10, v12}, Lcom/google/firebase/database/DataSnapshot;->getValue(Ljava/lang/Class;)Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object v10

    .line 186
    check-cast v10, Ljava/lang/Integer;

    .line 187
    .line 188
    goto :goto_2

    .line 189
    :cond_2
    move-object v10, v1

    .line 190
    :goto_2
    invoke-static {v8, v10}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 191
    .line 192
    .line 193
    sget-object v8, Lcom/personal/sdk/AdConstValue;->Channel_Logo_Hide:Ljava/lang/String;

    .line 194
    .line 195
    const-string v10, "Channel_Logo_Hide"

    .line 196
    .line 197
    invoke-virtual {v0, v10}, Lcom/google/firebase/database/DataSnapshot;->child(Ljava/lang/String;)Lcom/google/firebase/database/DataSnapshot;

    .line 198
    .line 199
    .line 200
    move-result-object v11

    .line 201
    invoke-virtual {v11, v12}, Lcom/google/firebase/database/DataSnapshot;->getValue(Ljava/lang/Class;)Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object v11

    .line 205
    if-eqz v11, :cond_3

    .line 206
    .line 207
    invoke-virtual {v0, v10}, Lcom/google/firebase/database/DataSnapshot;->child(Ljava/lang/String;)Lcom/google/firebase/database/DataSnapshot;

    .line 208
    .line 209
    .line 210
    move-result-object v10

    .line 211
    invoke-virtual {v10, v12}, Lcom/google/firebase/database/DataSnapshot;->getValue(Ljava/lang/Class;)Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object v10

    .line 215
    check-cast v10, Ljava/lang/Integer;

    .line 216
    .line 217
    goto :goto_3

    .line 218
    :cond_3
    move-object v10, v1

    .line 219
    :goto_3
    invoke-static {v8, v10}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 220
    .line 221
    .line 222
    sget-object v8, Lcom/personal/sdk/AdConstValue;->Channel_Logo_Hide_Bottom:Ljava/lang/String;

    .line 223
    .line 224
    const-string v10, "Channel_Logo_Hide_Bottom"

    .line 225
    .line 226
    invoke-virtual {v0, v10}, Lcom/google/firebase/database/DataSnapshot;->child(Ljava/lang/String;)Lcom/google/firebase/database/DataSnapshot;

    .line 227
    .line 228
    .line 229
    move-result-object v11

    .line 230
    invoke-virtual {v11, v12}, Lcom/google/firebase/database/DataSnapshot;->getValue(Ljava/lang/Class;)Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object v11

    .line 234
    if-eqz v11, :cond_4

    .line 235
    .line 236
    invoke-virtual {v0, v10}, Lcom/google/firebase/database/DataSnapshot;->child(Ljava/lang/String;)Lcom/google/firebase/database/DataSnapshot;

    .line 237
    .line 238
    .line 239
    move-result-object v1

    .line 240
    invoke-virtual {v1, v12}, Lcom/google/firebase/database/DataSnapshot;->getValue(Ljava/lang/Class;)Ljava/lang/Object;

    .line 241
    .line 242
    .line 243
    move-result-object v1

    .line 244
    check-cast v1, Ljava/lang/Integer;

    .line 245
    .line 246
    :cond_4
    invoke-static {v8, v1}, Lcom/personal/sdk/Ad_SharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 247
    .line 248
    .line 249
    new-instance v1, Ljava/util/ArrayList;

    .line 250
    .line 251
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 252
    .line 253
    .line 254
    const-string v8, "match"

    .line 255
    .line 256
    invoke-virtual {v0, v8}, Lcom/google/firebase/database/DataSnapshot;->child(Ljava/lang/String;)Lcom/google/firebase/database/DataSnapshot;

    .line 257
    .line 258
    .line 259
    move-result-object v8

    .line 260
    invoke-virtual {v8}, Lcom/google/firebase/database/DataSnapshot;->getChildren()Ljava/lang/Iterable;

    .line 261
    .line 262
    .line 263
    move-result-object v8

    .line 264
    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 265
    .line 266
    .line 267
    move-result-object v8

    .line 268
    :goto_4
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 269
    .line 270
    .line 271
    move-result v10

    .line 272
    if-eqz v10, :cond_6

    .line 273
    .line 274
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 275
    .line 276
    .line 277
    move-result-object v10

    .line 278
    check-cast v10, Lcom/google/firebase/database/DataSnapshot;

    .line 279
    .line 280
    new-instance v11, Lcom/livecricket/matchupdate/fastcricketscore/Models/MatchModel;

    .line 281
    .line 282
    invoke-direct {v11}, Lcom/livecricket/matchupdate/fastcricketscore/Models/MatchModel;-><init>()V

    .line 283
    .line 284
    .line 285
    const-string v12, "match_name"

    .line 286
    .line 287
    invoke-virtual {v10, v12}, Lcom/google/firebase/database/DataSnapshot;->child(Ljava/lang/String;)Lcom/google/firebase/database/DataSnapshot;

    .line 288
    .line 289
    .line 290
    move-result-object v12

    .line 291
    invoke-virtual {v12, v9}, Lcom/google/firebase/database/DataSnapshot;->getValue(Ljava/lang/Class;)Ljava/lang/Object;

    .line 292
    .line 293
    .line 294
    move-result-object v12

    .line 295
    check-cast v12, Ljava/lang/String;

    .line 296
    .line 297
    invoke-virtual {v11, v12}, Lcom/livecricket/matchupdate/fastcricketscore/Models/MatchModel;->setMatch_name(Ljava/lang/String;)V

    .line 298
    .line 299
    .line 300
    const-string v12, "tv_name"

    .line 301
    .line 302
    invoke-virtual {v10, v12}, Lcom/google/firebase/database/DataSnapshot;->child(Ljava/lang/String;)Lcom/google/firebase/database/DataSnapshot;

    .line 303
    .line 304
    .line 305
    move-result-object v12

    .line 306
    invoke-virtual {v12, v9}, Lcom/google/firebase/database/DataSnapshot;->getValue(Ljava/lang/Class;)Ljava/lang/Object;

    .line 307
    .line 308
    .line 309
    move-result-object v12

    .line 310
    check-cast v12, Ljava/lang/String;

    .line 311
    .line 312
    invoke-virtual {v11, v12}, Lcom/livecricket/matchupdate/fastcricketscore/Models/MatchModel;->setTv_name(Ljava/lang/String;)V

    .line 313
    .line 314
    .line 315
    invoke-virtual {v10, v6}, Lcom/google/firebase/database/DataSnapshot;->child(Ljava/lang/String;)Lcom/google/firebase/database/DataSnapshot;

    .line 316
    .line 317
    .line 318
    move-result-object v12

    .line 319
    invoke-virtual {v12, v9}, Lcom/google/firebase/database/DataSnapshot;->getValue(Ljava/lang/Class;)Ljava/lang/Object;

    .line 320
    .line 321
    .line 322
    move-result-object v12

    .line 323
    check-cast v12, Ljava/lang/String;

    .line 324
    .line 325
    invoke-virtual {v11, v12}, Lcom/livecricket/matchupdate/fastcricketscore/Models/MatchModel;->setBanner(Ljava/lang/String;)V

    .line 326
    .line 327
    .line 328
    new-instance v12, Ljava/util/ArrayList;

    .line 329
    .line 330
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 331
    .line 332
    .line 333
    const-string v13, "urls"

    .line 334
    .line 335
    invoke-virtual {v10, v13}, Lcom/google/firebase/database/DataSnapshot;->child(Ljava/lang/String;)Lcom/google/firebase/database/DataSnapshot;

    .line 336
    .line 337
    .line 338
    move-result-object v10

    .line 339
    invoke-virtual {v10}, Lcom/google/firebase/database/DataSnapshot;->getChildren()Ljava/lang/Iterable;

    .line 340
    .line 341
    .line 342
    move-result-object v10

    .line 343
    invoke-interface {v10}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 344
    .line 345
    .line 346
    move-result-object v10

    .line 347
    :goto_5
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    .line 348
    .line 349
    .line 350
    move-result v13

    .line 351
    if-eqz v13, :cond_5

    .line 352
    .line 353
    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 354
    .line 355
    .line 356
    move-result-object v13

    .line 357
    check-cast v13, Lcom/google/firebase/database/DataSnapshot;

    .line 358
    .line 359
    new-instance v14, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;

    .line 360
    .line 361
    invoke-direct {v14}, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;-><init>()V

    .line 362
    .line 363
    .line 364
    const-string v15, "name"

    .line 365
    .line 366
    invoke-virtual {v13, v15}, Lcom/google/firebase/database/DataSnapshot;->child(Ljava/lang/String;)Lcom/google/firebase/database/DataSnapshot;

    .line 367
    .line 368
    .line 369
    move-result-object v15

    .line 370
    invoke-virtual {v15, v9}, Lcom/google/firebase/database/DataSnapshot;->getValue(Ljava/lang/Class;)Ljava/lang/Object;

    .line 371
    .line 372
    .line 373
    move-result-object v15

    .line 374
    check-cast v15, Ljava/lang/String;

    .line 375
    .line 376
    invoke-virtual {v14, v15}, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->setName(Ljava/lang/String;)V

    .line 377
    .line 378
    .line 379
    const-string v15, "link"

    .line 380
    .line 381
    invoke-virtual {v13, v15}, Lcom/google/firebase/database/DataSnapshot;->child(Ljava/lang/String;)Lcom/google/firebase/database/DataSnapshot;

    .line 382
    .line 383
    .line 384
    move-result-object v15

    .line 385
    invoke-virtual {v15, v9}, Lcom/google/firebase/database/DataSnapshot;->getValue(Ljava/lang/Class;)Ljava/lang/Object;

    .line 386
    .line 387
    .line 388
    move-result-object v15

    .line 389
    check-cast v15, Ljava/lang/String;

    .line 390
    .line 391
    invoke-virtual {v14, v15}, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->setLink(Ljava/lang/String;)V

    .line 392
    .line 393
    .line 394
    const-string v15, "hide_logo"

    .line 395
    .line 396
    invoke-virtual {v13, v15}, Lcom/google/firebase/database/DataSnapshot;->child(Ljava/lang/String;)Lcom/google/firebase/database/DataSnapshot;

    .line 397
    .line 398
    .line 399
    move-result-object v15

    .line 400
    invoke-virtual {v15, v9}, Lcom/google/firebase/database/DataSnapshot;->getValue(Ljava/lang/Class;)Ljava/lang/Object;

    .line 401
    .line 402
    .line 403
    move-result-object v15

    .line 404
    check-cast v15, Ljava/lang/String;

    .line 405
    .line 406
    invoke-virtual {v14, v15}, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->setHideLogo(Ljava/lang/String;)V

    .line 407
    .line 408
    .line 409
    const-string v15, "hide_logo_bottom"

    .line 410
    .line 411
    invoke-virtual {v13, v15}, Lcom/google/firebase/database/DataSnapshot;->child(Ljava/lang/String;)Lcom/google/firebase/database/DataSnapshot;

    .line 412
    .line 413
    .line 414
    move-result-object v15

    .line 415
    invoke-virtual {v15, v9}, Lcom/google/firebase/database/DataSnapshot;->getValue(Ljava/lang/Class;)Ljava/lang/Object;

    .line 416
    .line 417
    .line 418
    move-result-object v15

    .line 419
    check-cast v15, Ljava/lang/String;

    .line 420
    .line 421
    invoke-virtual {v14, v15}, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->setHideBottomLogo(Ljava/lang/String;)V

    .line 422
    .line 423
    .line 424
    const-string v15, "web"

    .line 425
    .line 426
    invoke-virtual {v13, v15}, Lcom/google/firebase/database/DataSnapshot;->child(Ljava/lang/String;)Lcom/google/firebase/database/DataSnapshot;

    .line 427
    .line 428
    .line 429
    move-result-object v15

    .line 430
    invoke-virtual {v15, v9}, Lcom/google/firebase/database/DataSnapshot;->getValue(Ljava/lang/Class;)Ljava/lang/Object;

    .line 431
    .line 432
    .line 433
    move-result-object v15

    .line 434
    check-cast v15, Ljava/lang/String;

    .line 435
    .line 436
    invoke-virtual {v14, v15}, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->setWeb(Ljava/lang/String;)V

    .line 437
    .line 438
    .line 439
    invoke-virtual {v13, v6}, Lcom/google/firebase/database/DataSnapshot;->child(Ljava/lang/String;)Lcom/google/firebase/database/DataSnapshot;

    .line 440
    .line 441
    .line 442
    move-result-object v15

    .line 443
    invoke-virtual {v15, v9}, Lcom/google/firebase/database/DataSnapshot;->getValue(Ljava/lang/Class;)Ljava/lang/Object;

    .line 444
    .line 445
    .line 446
    move-result-object v15

    .line 447
    check-cast v15, Ljava/lang/String;

    .line 448
    .line 449
    invoke-virtual {v14, v15}, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->setBanner(Ljava/lang/String;)V

    .line 450
    .line 451
    .line 452
    sget-object v15, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 453
    .line 454
    const-string v3, "isRedirect"

    .line 455
    .line 456
    invoke-virtual {v13, v3}, Lcom/google/firebase/database/DataSnapshot;->child(Ljava/lang/String;)Lcom/google/firebase/database/DataSnapshot;

    .line 457
    .line 458
    .line 459
    move-result-object v3

    .line 460
    const-class v13, Ljava/lang/Boolean;

    .line 461
    .line 462
    invoke-virtual {v3, v13}, Lcom/google/firebase/database/DataSnapshot;->getValue(Ljava/lang/Class;)Ljava/lang/Object;

    .line 463
    .line 464
    .line 465
    move-result-object v3

    .line 466
    invoke-virtual {v15, v3}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    .line 467
    .line 468
    .line 469
    move-result v3

    .line 470
    invoke-virtual {v14, v3}, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->setRedirect(Z)V

    .line 471
    .line 472
    .line 473
    invoke-virtual {v12, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 474
    .line 475
    .line 476
    goto/16 :goto_5

    .line 477
    .line 478
    :cond_5
    invoke-virtual {v11, v12}, Lcom/livecricket/matchupdate/fastcricketscore/Models/MatchModel;->setUrls(Ljava/util/List;)V

    .line 479
    .line 480
    .line 481
    invoke-virtual {v1, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 482
    .line 483
    .line 484
    goto/16 :goto_4

    .line 485
    .line 486
    :cond_6
    invoke-virtual {v2, v1}, Lcom/livecricket/matchupdate/fastcricketscore/Models/MainModel;->setMatch(Ljava/util/List;)V

    .line 487
    .line 488
    .line 489
    new-instance v2, Ljava/lang/StringBuilder;

    .line 490
    .line 491
    const-string v3, "onDataChange: "

    .line 492
    .line 493
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 494
    .line 495
    .line 496
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 497
    .line 498
    .line 499
    move-result v3

    .line 500
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 501
    .line 502
    .line 503
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 504
    .line 505
    .line 506
    move-result-object v2

    .line 507
    const-string v3, "Tiger"

    .line 508
    .line 509
    invoke-static {v3, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 510
    .line 511
    .line 512
    iget-object v2, v5, Lcom/livecricket/matchupdate/fastcricketscore/Activity/TournamentListActivity;->n:Landroid/widget/ProgressBar;

    .line 513
    .line 514
    const/16 v3, 0x8

    .line 515
    .line 516
    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    .line 517
    .line 518
    .line 519
    new-instance v2, La4/o;

    .line 520
    .line 521
    invoke-virtual {v0, v7}, Lcom/google/firebase/database/DataSnapshot;->child(Ljava/lang/String;)Lcom/google/firebase/database/DataSnapshot;

    .line 522
    .line 523
    .line 524
    move-result-object v0

    .line 525
    invoke-virtual {v0, v9}, Lcom/google/firebase/database/DataSnapshot;->getValue(Ljava/lang/Class;)Ljava/lang/Object;

    .line 526
    .line 527
    .line 528
    move-result-object v0

    .line 529
    check-cast v0, Ljava/lang/String;

    .line 530
    .line 531
    invoke-direct {v2, v5, v1, v0}, La4/o;-><init>(Landroid/app/Activity;Ljava/util/ArrayList;Ljava/lang/String;)V

    .line 532
    .line 533
    .line 534
    iput-object v2, v5, Lcom/livecricket/matchupdate/fastcricketscore/Activity/TournamentListActivity;->k:La4/o;

    .line 535
    .line 536
    iget-object v0, v5, Lcom/livecricket/matchupdate/fastcricketscore/Activity/TournamentListActivity;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 537
    .line 538
    iget-object v1, v5, Lcom/livecricket/matchupdate/fastcricketscore/Activity/TournamentListActivity;->k:La4/o;

    .line 539
    .line 540
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V

    .line 541
    .line 542
    .line 543
    return-void

    .line 544
    :cond_7
    iget-object v0, v5, Lcom/livecricket/matchupdate/fastcricketscore/Activity/TournamentListActivity;->n:Landroid/widget/ProgressBar;

    .line 545
    .line 546
    const/16 v3, 0x8

    .line 547
    .line 548
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 549
    .line 550
    .line 551
    return-void
.end method
