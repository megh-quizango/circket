.class public final synthetic Landroidx/media3/exoplayer/hls/a;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroidx/media3/common/util/Consumer;
.implements Landroidx/media3/exoplayer/trackselection/DefaultTrackSelector$TrackInfo$Factory;
.implements Landroidx/core/os/CancellationSignal$OnCancelListener;
.implements Lcom/google/android/gms/tasks/Continuation;
.implements Lcom/google/android/gms/tasks/OnSuccessListener;
.implements Lv1/b;
.implements Lu1/m;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Ljava/lang/Object;

.field public final synthetic l:Ljava/lang/Object;

.field public final synthetic m:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, Landroidx/media3/exoplayer/hls/a;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Landroidx/media3/exoplayer/hls/a;->l:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, Landroidx/media3/exoplayer/hls/a;->k:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, Landroidx/media3/exoplayer/hls/a;->m:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/hls/a;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/hls/a;->l:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Landroidx/media3/exoplayer/source/MediaSourceEventListener$EventDispatcher;

    .line 9
    .line 10
    iget-object v1, p0, Landroidx/media3/exoplayer/hls/a;->k:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Landroidx/media3/exoplayer/source/MediaSource$MediaPeriodId;

    .line 13
    .line 14
    iget-object v2, p0, Landroidx/media3/exoplayer/hls/a;->m:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v2, Landroidx/media3/exoplayer/source/MediaLoadData;

    .line 17
    .line 18
    check-cast p1, Landroidx/media3/exoplayer/source/MediaSourceEventListener;

    .line 19
    .line 20
    invoke-static {v0, v1, v2, p1}, Landroidx/media3/exoplayer/source/MediaSourceEventListener$EventDispatcher;->d(Landroidx/media3/exoplayer/source/MediaSourceEventListener$EventDispatcher;Landroidx/media3/exoplayer/source/MediaSource$MediaPeriodId;Landroidx/media3/exoplayer/source/MediaLoadData;Landroidx/media3/exoplayer/source/MediaSourceEventListener;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :pswitch_0
    iget-object v0, p0, Landroidx/media3/exoplayer/hls/a;->l:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v0, Landroidx/media3/common/MediaItem;

    .line 27
    .line 28
    iget-object v1, p0, Landroidx/media3/exoplayer/hls/a;->m:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v1, Landroidx/media3/common/AdViewProvider;

    .line 31
    .line 32
    check-cast p1, Landroidx/media3/exoplayer/hls/HlsInterstitialsAdsLoader$Listener;

    .line 33
    .line 34
    iget-object v2, p0, Landroidx/media3/exoplayer/hls/a;->k:Ljava/lang/Object;

    .line 35
    .line 36
    invoke-static {v0, v2, v1, p1}, Landroidx/media3/exoplayer/hls/HlsInterstitialsAdsLoader;->a(Landroidx/media3/common/MediaItem;Ljava/lang/Object;Landroidx/media3/common/AdViewProvider;Landroidx/media3/exoplayer/hls/HlsInterstitialsAdsLoader$Listener;)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :pswitch_1
    iget-object v0, p0, Landroidx/media3/exoplayer/hls/a;->l:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v0, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;

    .line 43
    .line 44
    iget-object v1, p0, Landroidx/media3/exoplayer/hls/a;->m:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v1, Landroidx/media3/common/Timeline;

    .line 47
    .line 48
    check-cast p1, Landroidx/media3/exoplayer/hls/HlsInterstitialsAdsLoader$Listener;

    .line 49
    .line 50
    iget-object v2, p0, Landroidx/media3/exoplayer/hls/a;->k:Ljava/lang/Object;

    .line 51
    .line 52
    invoke-static {v0, v2, v1, p1}, Landroidx/media3/exoplayer/hls/HlsInterstitialsAdsLoader;->h(Landroidx/media3/exoplayer/source/ads/AdsMediaSource;Ljava/lang/Object;Landroidx/media3/common/Timeline;Landroidx/media3/exoplayer/hls/HlsInterstitialsAdsLoader$Listener;)V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    nop

    .line 57
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 26

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget v0, v1, Landroidx/media3/exoplayer/hls/a;->j:I

    .line 4
    .line 5
    const-string v2, "bytes"

    .line 6
    .line 7
    const-string v4, "PRAGMA page_size"

    .line 8
    .line 9
    const-string v5, "PRAGMA page_count"

    .line 10
    .line 11
    const/4 v7, 0x5

    .line 12
    const/4 v8, 0x4

    .line 13
    const/4 v9, 0x3

    .line 14
    sget-object v10, Lq1/d;->m:Lq1/d;

    .line 15
    .line 16
    const/4 v11, 0x2

    .line 17
    const/4 v12, 0x1

    .line 18
    iget-object v13, v1, Landroidx/media3/exoplayer/hls/a;->m:Ljava/lang/Object;

    .line 19
    .line 20
    iget-object v14, v1, Landroidx/media3/exoplayer/hls/a;->k:Ljava/lang/Object;

    .line 21
    .line 22
    iget-object v15, v1, Landroidx/media3/exoplayer/hls/a;->l:Ljava/lang/Object;

    .line 23
    .line 24
    const/4 v3, 0x0

    .line 25
    check-cast v15, Lu1/o;

    .line 26
    .line 27
    packed-switch v0, :pswitch_data_0

    .line 28
    .line 29
    .line 30
    check-cast v14, Ljava/util/HashMap;

    .line 31
    .line 32
    check-cast v13, Lq1/a;

    .line 33
    .line 34
    iget-object v0, v13, Lq1/a;->l:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v0, Ljava/util/ArrayList;

    .line 37
    .line 38
    move-object/from16 v2, p1

    .line 39
    .line 40
    check-cast v2, Landroid/database/Cursor;

    .line 41
    .line 42
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    :goto_0
    invoke-interface {v2}, Landroid/database/Cursor;->moveToNext()Z

    .line 46
    .line 47
    .line 48
    move-result v16

    .line 49
    if-eqz v16, :cond_8

    .line 50
    .line 51
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v6

    .line 55
    invoke-interface {v2, v12}, Landroid/database/Cursor;->getInt(I)I

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    sget-object v16, Lq1/d;->k:Lq1/d;

    .line 60
    .line 61
    if-nez v3, :cond_0

    .line 62
    .line 63
    :goto_1
    move-object/from16 v3, v16

    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_0
    if-ne v3, v12, :cond_1

    .line 67
    .line 68
    sget-object v16, Lq1/d;->l:Lq1/d;

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_1
    if-ne v3, v11, :cond_2

    .line 72
    .line 73
    move-object v3, v10

    .line 74
    goto :goto_2

    .line 75
    :cond_2
    if-ne v3, v9, :cond_3

    .line 76
    .line 77
    sget-object v16, Lq1/d;->n:Lq1/d;

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_3
    if-ne v3, v8, :cond_4

    .line 81
    .line 82
    sget-object v16, Lq1/d;->o:Lq1/d;

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_4
    if-ne v3, v7, :cond_5

    .line 86
    .line 87
    sget-object v16, Lq1/d;->p:Lq1/d;

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_5
    const/4 v7, 0x6

    .line 91
    if-ne v3, v7, :cond_6

    .line 92
    .line 93
    sget-object v16, Lq1/d;->q:Lq1/d;

    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_6
    const-string v7, "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN"

    .line 97
    .line 98
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 99
    .line 100
    .line 101
    move-result-object v3

    .line 102
    const-string v8, "SQLiteEventStore"

    .line 103
    .line 104
    invoke-static {v8, v7, v3}, Lpa/e;->q(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    goto :goto_1

    .line 108
    :goto_2
    invoke-interface {v2, v11}, Landroid/database/Cursor;->getLong(I)J

    .line 109
    .line 110
    .line 111
    move-result-wide v7

    .line 112
    invoke-virtual {v14, v6}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result v16

    .line 116
    if-nez v16, :cond_7

    .line 117
    .line 118
    new-instance v9, Ljava/util/ArrayList;

    .line 119
    .line 120
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v14, v6, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    :cond_7
    invoke-virtual {v14, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v6

    .line 130
    check-cast v6, Ljava/util/List;

    .line 131
    .line 132
    new-instance v9, Lq1/e;

    .line 133
    .line 134
    invoke-direct {v9, v7, v8, v3}, Lq1/e;-><init>(JLq1/d;)V

    .line 135
    .line 136
    .line 137
    invoke-interface {v6, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    const/4 v3, 0x0

    .line 141
    const/4 v7, 0x5

    .line 142
    const/4 v8, 0x4

    .line 143
    const/4 v9, 0x3

    .line 144
    goto :goto_0

    .line 145
    :cond_8
    invoke-virtual {v14}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 146
    .line 147
    .line 148
    move-result-object v2

    .line 149
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 150
    .line 151
    .line 152
    move-result-object v2

    .line 153
    :goto_3
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 154
    .line 155
    .line 156
    move-result v3

    .line 157
    if-eqz v3, :cond_9

    .line 158
    .line 159
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v3

    .line 163
    check-cast v3, Ljava/util/Map$Entry;

    .line 164
    .line 165
    sget v6, Lq1/f;->c:I

    .line 166
    .line 167
    new-instance v6, Ljava/util/ArrayList;

    .line 168
    .line 169
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 170
    .line 171
    .line 172
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v6

    .line 176
    check-cast v6, Ljava/lang/String;

    .line 177
    .line 178
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v3

    .line 182
    check-cast v3, Ljava/util/List;

    .line 183
    .line 184
    new-instance v7, Lq1/f;

    .line 185
    .line 186
    invoke-static {v3}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 187
    .line 188
    .line 189
    move-result-object v3

    .line 190
    invoke-direct {v7, v6, v3}, Lq1/f;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 194
    .line 195
    .line 196
    goto :goto_3

    .line 197
    :cond_9
    iget-object v2, v15, Lu1/o;->k:Lw1/a;

    .line 198
    .line 199
    invoke-interface {v2}, Lw1/a;->a()J

    .line 200
    .line 201
    .line 202
    move-result-wide v2

    .line 203
    invoke-virtual {v15}, Lu1/o;->a()Landroid/database/sqlite/SQLiteDatabase;

    .line 204
    .line 205
    .line 206
    move-result-object v6

    .line 207
    invoke-virtual {v6}, Landroid/database/sqlite/SQLiteDatabase;->beginTransaction()V

    .line 208
    .line 209
    .line 210
    :try_start_0
    const-string v7, "SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1"

    .line 211
    .line 212
    const/4 v8, 0x0

    .line 213
    new-array v9, v8, [Ljava/lang/String;

    .line 214
    .line 215
    invoke-virtual {v6, v7, v9}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 216
    .line 217
    .line 218
    move-result-object v7
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 219
    :try_start_1
    invoke-interface {v7}, Landroid/database/Cursor;->moveToNext()Z

    .line 220
    .line 221
    .line 222
    invoke-interface {v7, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 223
    .line 224
    .line 225
    move-result-wide v8

    .line 226
    new-instance v10, Lq1/h;

    .line 227
    .line 228
    invoke-direct {v10, v8, v9, v2, v3}, Lq1/h;-><init>(JJ)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 229
    .line 230
    .line 231
    :try_start_2
    invoke-interface {v7}, Landroid/database/Cursor;->close()V

    .line 232
    .line 233
    .line 234
    invoke-virtual {v6}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 235
    .line 236
    .line 237
    invoke-virtual {v6}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 238
    .line 239
    .line 240
    iput-object v10, v13, Lq1/a;->k:Ljava/lang/Object;

    .line 241
    .line 242
    invoke-virtual {v15}, Lu1/o;->a()Landroid/database/sqlite/SQLiteDatabase;

    .line 243
    .line 244
    .line 245
    move-result-object v2

    .line 246
    invoke-virtual {v2, v5}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 247
    .line 248
    .line 249
    move-result-object v2

    .line 250
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 251
    .line 252
    .line 253
    move-result-wide v2

    .line 254
    invoke-virtual {v15}, Lu1/o;->a()Landroid/database/sqlite/SQLiteDatabase;

    .line 255
    .line 256
    .line 257
    move-result-object v5

    .line 258
    invoke-virtual {v5, v4}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 259
    .line 260
    .line 261
    move-result-object v4

    .line 262
    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 263
    .line 264
    .line 265
    move-result-wide v4

    .line 266
    mul-long/2addr v4, v2

    .line 267
    sget-object v2, Lu1/a;->f:Lu1/a;

    .line 268
    .line 269
    iget-wide v2, v2, Lu1/a;->a:J

    .line 270
    .line 271
    new-instance v6, Lq1/g;

    .line 272
    .line 273
    invoke-direct {v6, v4, v5, v2, v3}, Lq1/g;-><init>(JJ)V

    .line 274
    .line 275
    .line 276
    new-instance v2, Lq1/c;

    .line 277
    .line 278
    invoke-direct {v2, v6}, Lq1/c;-><init>(Lq1/g;)V

    .line 279
    .line 280
    .line 281
    iput-object v2, v13, Lq1/a;->m:Ljava/lang/Object;

    .line 282
    .line 283
    iget-object v2, v15, Lu1/o;->n:Ljavax/inject/Provider;

    .line 284
    .line 285
    invoke-interface {v2}, Ljavax/inject/Provider;->get()Ljava/lang/Object;

    .line 286
    .line 287
    .line 288
    move-result-object v2

    .line 289
    check-cast v2, Ljava/lang/String;

    .line 290
    .line 291
    iput-object v2, v13, Lq1/a;->n:Ljava/lang/Object;

    .line 292
    .line 293
    new-instance v2, Lq1/b;

    .line 294
    .line 295
    iget-object v3, v13, Lq1/a;->k:Ljava/lang/Object;

    .line 296
    .line 297
    check-cast v3, Lq1/h;

    .line 298
    .line 299
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 300
    .line 301
    .line 302
    move-result-object v0

    .line 303
    iget-object v4, v13, Lq1/a;->m:Ljava/lang/Object;

    .line 304
    .line 305
    check-cast v4, Lq1/c;

    .line 306
    .line 307
    iget-object v5, v13, Lq1/a;->n:Ljava/lang/Object;

    .line 308
    .line 309
    check-cast v5, Ljava/lang/String;

    .line 310
    .line 311
    invoke-direct {v2, v3, v0, v4, v5}, Lq1/b;-><init>(Lq1/h;Ljava/util/List;Lq1/c;Ljava/lang/String;)V

    .line 312
    .line 313
    .line 314
    return-object v2

    .line 315
    :catchall_0
    move-exception v0

    .line 316
    goto :goto_4

    .line 317
    :catchall_1
    move-exception v0

    .line 318
    :try_start_3
    invoke-interface {v7}, Landroid/database/Cursor;->close()V

    .line 319
    .line 320
    .line 321
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 322
    :goto_4
    invoke-virtual {v6}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 323
    .line 324
    .line 325
    throw v0

    .line 326
    :pswitch_0
    check-cast v14, Ln1/r;

    .line 327
    .line 328
    check-cast v13, Ln1/x;

    .line 329
    .line 330
    move-object/from16 v0, p1

    .line 331
    .line 332
    check-cast v0, Landroid/database/sqlite/SQLiteDatabase;

    .line 333
    .line 334
    const/16 v17, 0x0

    .line 335
    .line 336
    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 337
    .line 338
    .line 339
    move-result-object v3

    .line 340
    invoke-virtual {v15}, Lu1/o;->a()Landroid/database/sqlite/SQLiteDatabase;

    .line 341
    .line 342
    .line 343
    move-result-object v6

    .line 344
    invoke-virtual {v6, v5}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 345
    .line 346
    .line 347
    move-result-object v5

    .line 348
    invoke-virtual {v5}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 349
    .line 350
    .line 351
    move-result-wide v5

    .line 352
    invoke-virtual {v15}, Lu1/o;->a()Landroid/database/sqlite/SQLiteDatabase;

    .line 353
    .line 354
    .line 355
    move-result-object v7

    .line 356
    invoke-virtual {v7, v4}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 357
    .line 358
    .line 359
    move-result-object v4

    .line 360
    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 361
    .line 362
    .line 363
    move-result-wide v7

    .line 364
    mul-long/2addr v7, v5

    .line 365
    iget-object v4, v15, Lu1/o;->m:Lu1/a;

    .line 366
    .line 367
    iget-wide v5, v4, Lu1/a;->a:J

    .line 368
    .line 369
    cmp-long v5, v7, v5

    .line 370
    .line 371
    if-ltz v5, :cond_a

    .line 372
    .line 373
    const-wide/16 v2, 0x1

    .line 374
    .line 375
    invoke-virtual {v14}, Ln1/r;->k()Ljava/lang/String;

    .line 376
    .line 377
    .line 378
    move-result-object v0

    .line 379
    invoke-virtual {v15, v2, v3, v10, v0}, Lu1/o;->e(JLq1/d;Ljava/lang/String;)V

    .line 380
    .line 381
    .line 382
    const-wide/16 v2, -0x1

    .line 383
    .line 384
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 385
    .line 386
    .line 387
    move-result-object v0

    .line 388
    goto/16 :goto_a

    .line 389
    .line 390
    :cond_a
    invoke-static {v0, v13}, Lu1/o;->b(Landroid/database/sqlite/SQLiteDatabase;Ln1/x;)Ljava/lang/Long;

    .line 391
    .line 392
    .line 393
    move-result-object v5

    .line 394
    if-eqz v5, :cond_b

    .line 395
    .line 396
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 397
    .line 398
    .line 399
    move-result-wide v5

    .line 400
    goto :goto_5

    .line 401
    :cond_b
    new-instance v5, Landroid/content/ContentValues;

    .line 402
    .line 403
    invoke-direct {v5}, Landroid/content/ContentValues;-><init>()V

    .line 404
    .line 405
    .line 406
    const-string v6, "backend_name"

    .line 407
    .line 408
    invoke-virtual {v13}, Ln1/x;->a()Ljava/lang/String;

    .line 409
    .line 410
    .line 411
    move-result-object v7

    .line 412
    invoke-virtual {v5, v6, v7}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 413
    .line 414
    .line 415
    invoke-virtual {v13}, Ln1/x;->c()Lk1/f;

    .line 416
    .line 417
    .line 418
    move-result-object v6

    .line 419
    invoke-static {v6}, Lx1/a;->a(Lk1/f;)I

    .line 420
    .line 421
    .line 422
    move-result v6

    .line 423
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 424
    .line 425
    .line 426
    move-result-object v6

    .line 427
    const-string v7, "priority"

    .line 428
    .line 429
    invoke-virtual {v5, v7, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 430
    .line 431
    .line 432
    const-string v6, "next_request_ms"

    .line 433
    .line 434
    invoke-virtual {v5, v6, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 435
    .line 436
    .line 437
    invoke-virtual {v13}, Ln1/x;->b()[B

    .line 438
    .line 439
    .line 440
    move-result-object v6

    .line 441
    if-eqz v6, :cond_c

    .line 442
    .line 443
    invoke-virtual {v13}, Ln1/x;->b()[B

    .line 444
    .line 445
    .line 446
    move-result-object v6

    .line 447
    const/4 v8, 0x0

    .line 448
    invoke-static {v6, v8}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    .line 449
    .line 450
    .line 451
    move-result-object v6

    .line 452
    const-string v7, "extras"

    .line 453
    .line 454
    invoke-virtual {v5, v7, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 455
    .line 456
    .line 457
    :cond_c
    const-string v6, "transport_contexts"

    .line 458
    .line 459
    const/4 v7, 0x0

    .line 460
    invoke-virtual {v0, v6, v7, v5}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 461
    .line 462
    .line 463
    move-result-wide v5

    .line 464
    :goto_5
    iget v4, v4, Lu1/a;->e:I

    .line 465
    .line 466
    invoke-virtual {v14}, Ln1/r;->d()Ln1/q;

    .line 467
    .line 468
    .line 469
    move-result-object v7

    .line 470
    iget-object v7, v7, Ln1/q;->b:[B

    .line 471
    .line 472
    array-length v8, v7

    .line 473
    if-gt v8, v4, :cond_d

    .line 474
    .line 475
    move v8, v12

    .line 476
    goto :goto_6

    .line 477
    :cond_d
    const/4 v8, 0x0

    .line 478
    :goto_6
    new-instance v9, Landroid/content/ContentValues;

    .line 479
    .line 480
    invoke-direct {v9}, Landroid/content/ContentValues;-><init>()V

    .line 481
    .line 482
    .line 483
    const-string v10, "context_id"

    .line 484
    .line 485
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 486
    .line 487
    .line 488
    move-result-object v5

    .line 489
    invoke-virtual {v9, v10, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 490
    .line 491
    .line 492
    const-string v5, "transport_name"

    .line 493
    .line 494
    invoke-virtual {v14}, Ln1/r;->k()Ljava/lang/String;

    .line 495
    .line 496
    .line 497
    move-result-object v6

    .line 498
    invoke-virtual {v9, v5, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 499
    .line 500
    .line 501
    invoke-virtual {v14}, Ln1/r;->e()J

    .line 502
    .line 503
    .line 504
    move-result-wide v5

    .line 505
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 506
    .line 507
    .line 508
    move-result-object v5

    .line 509
    const-string v6, "timestamp_ms"

    .line 510
    .line 511
    invoke-virtual {v9, v6, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 512
    .line 513
    .line 514
    invoke-virtual {v14}, Ln1/r;->l()J

    .line 515
    .line 516
    .line 517
    move-result-wide v5

    .line 518
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 519
    .line 520
    .line 521
    move-result-object v5

    .line 522
    const-string v6, "uptime_ms"

    .line 523
    .line 524
    invoke-virtual {v9, v6, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 525
    .line 526
    .line 527
    invoke-virtual {v14}, Ln1/r;->d()Ln1/q;

    .line 528
    .line 529
    .line 530
    move-result-object v5

    .line 531
    iget-object v5, v5, Ln1/q;->a:Lk1/c;

    .line 532
    .line 533
    iget-object v5, v5, Lk1/c;->a:Ljava/lang/String;

    .line 534
    .line 535
    const-string v6, "payload_encoding"

    .line 536
    .line 537
    invoke-virtual {v9, v6, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 538
    .line 539
    .line 540
    const-string v5, "code"

    .line 541
    .line 542
    invoke-virtual {v14}, Ln1/r;->c()Ljava/lang/Integer;

    .line 543
    .line 544
    .line 545
    move-result-object v6

    .line 546
    invoke-virtual {v9, v5, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 547
    .line 548
    .line 549
    const-string v5, "num_attempts"

    .line 550
    .line 551
    invoke-virtual {v9, v5, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 552
    .line 553
    .line 554
    const-string v3, "inline"

    .line 555
    .line 556
    invoke-static {v8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 557
    .line 558
    .line 559
    move-result-object v5

    .line 560
    invoke-virtual {v9, v3, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 561
    .line 562
    .line 563
    if-eqz v8, :cond_e

    .line 564
    .line 565
    move-object v3, v7

    .line 566
    goto :goto_7

    .line 567
    :cond_e
    const/4 v3, 0x0

    .line 568
    new-array v3, v3, [B

    .line 569
    .line 570
    :goto_7
    const-string v5, "payload"

    .line 571
    .line 572
    invoke-virtual {v9, v5, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    .line 573
    .line 574
    .line 575
    const-string v3, "product_id"

    .line 576
    .line 577
    invoke-virtual {v14}, Ln1/r;->i()Ljava/lang/Integer;

    .line 578
    .line 579
    .line 580
    move-result-object v5

    .line 581
    invoke-virtual {v9, v3, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 582
    .line 583
    .line 584
    const-string v3, "pseudonymous_id"

    .line 585
    .line 586
    invoke-virtual {v14}, Ln1/r;->j()Ljava/lang/String;

    .line 587
    .line 588
    .line 589
    move-result-object v5

    .line 590
    invoke-virtual {v9, v3, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 591
    .line 592
    .line 593
    const-string v3, "experiment_ids_clear_blob"

    .line 594
    .line 595
    invoke-virtual {v14}, Ln1/r;->f()[B

    .line 596
    .line 597
    .line 598
    move-result-object v5

    .line 599
    invoke-virtual {v9, v3, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    .line 600
    .line 601
    .line 602
    const-string v3, "experiment_ids_encrypted_blob"

    .line 603
    .line 604
    invoke-virtual {v14}, Ln1/r;->g()[B

    .line 605
    .line 606
    .line 607
    move-result-object v5

    .line 608
    invoke-virtual {v9, v3, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    .line 609
    .line 610
    .line 611
    const-string v3, "events"

    .line 612
    .line 613
    const/4 v5, 0x0

    .line 614
    invoke-virtual {v0, v3, v5, v9}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 615
    .line 616
    .line 617
    move-result-wide v9

    .line 618
    const-string v3, "event_id"

    .line 619
    .line 620
    if-nez v8, :cond_f

    .line 621
    .line 622
    array-length v5, v7

    .line 623
    int-to-double v5, v5

    .line 624
    int-to-double v12, v4

    .line 625
    div-double/2addr v5, v12

    .line 626
    invoke-static {v5, v6}, Ljava/lang/Math;->ceil(D)D

    .line 627
    .line 628
    .line 629
    move-result-wide v5

    .line 630
    double-to-int v5, v5

    .line 631
    const/4 v12, 0x1

    .line 632
    :goto_8
    if-gt v12, v5, :cond_f

    .line 633
    .line 634
    add-int/lit8 v6, v12, -0x1

    .line 635
    .line 636
    mul-int/2addr v6, v4

    .line 637
    mul-int v8, v12, v4

    .line 638
    .line 639
    array-length v11, v7

    .line 640
    invoke-static {v8, v11}, Ljava/lang/Math;->min(II)I

    .line 641
    .line 642
    .line 643
    move-result v8

    .line 644
    invoke-static {v7, v6, v8}, Ljava/util/Arrays;->copyOfRange([BII)[B

    .line 645
    .line 646
    .line 647
    move-result-object v6

    .line 648
    new-instance v8, Landroid/content/ContentValues;

    .line 649
    .line 650
    invoke-direct {v8}, Landroid/content/ContentValues;-><init>()V

    .line 651
    .line 652
    .line 653
    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 654
    .line 655
    .line 656
    move-result-object v11

    .line 657
    invoke-virtual {v8, v3, v11}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 658
    .line 659
    .line 660
    const-string v11, "sequence_num"

    .line 661
    .line 662
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 663
    .line 664
    .line 665
    move-result-object v13

    .line 666
    invoke-virtual {v8, v11, v13}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 667
    .line 668
    .line 669
    invoke-virtual {v8, v2, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    .line 670
    .line 671
    .line 672
    const-string v6, "event_payloads"

    .line 673
    .line 674
    const/4 v11, 0x0

    .line 675
    invoke-virtual {v0, v6, v11, v8}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 676
    .line 677
    .line 678
    add-int/lit8 v12, v12, 0x1

    .line 679
    .line 680
    goto :goto_8

    .line 681
    :cond_f
    invoke-virtual {v14}, Ln1/r;->b()Ljava/util/Map;

    .line 682
    .line 683
    .line 684
    move-result-object v2

    .line 685
    invoke-static {v2}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 686
    .line 687
    .line 688
    move-result-object v2

    .line 689
    invoke-interface {v2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 690
    .line 691
    .line 692
    move-result-object v2

    .line 693
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 694
    .line 695
    .line 696
    move-result-object v2

    .line 697
    :goto_9
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 698
    .line 699
    .line 700
    move-result v4

    .line 701
    if-eqz v4, :cond_10

    .line 702
    .line 703
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 704
    .line 705
    .line 706
    move-result-object v4

    .line 707
    check-cast v4, Ljava/util/Map$Entry;

    .line 708
    .line 709
    new-instance v5, Landroid/content/ContentValues;

    .line 710
    .line 711
    invoke-direct {v5}, Landroid/content/ContentValues;-><init>()V

    .line 712
    .line 713
    .line 714
    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 715
    .line 716
    .line 717
    move-result-object v6

    .line 718
    invoke-virtual {v5, v3, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 719
    .line 720
    .line 721
    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 722
    .line 723
    .line 724
    move-result-object v6

    .line 725
    check-cast v6, Ljava/lang/String;

    .line 726
    .line 727
    const-string v7, "name"

    .line 728
    .line 729
    invoke-virtual {v5, v7, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 730
    .line 731
    .line 732
    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 733
    .line 734
    .line 735
    move-result-object v4

    .line 736
    check-cast v4, Ljava/lang/String;

    .line 737
    .line 738
    const-string v6, "value"

    .line 739
    .line 740
    invoke-virtual {v5, v6, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 741
    .line 742
    .line 743
    const-string v4, "event_metadata"

    .line 744
    .line 745
    const/4 v7, 0x0

    .line 746
    invoke-virtual {v0, v4, v7, v5}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 747
    .line 748
    .line 749
    goto :goto_9

    .line 750
    :cond_10
    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 751
    .line 752
    .line 753
    move-result-object v0

    .line 754
    :goto_a
    return-object v0

    .line 755
    :pswitch_1
    check-cast v14, Ljava/util/ArrayList;

    .line 756
    .line 757
    check-cast v13, Ln1/x;

    .line 758
    .line 759
    move-object/from16 v0, p1

    .line 760
    .line 761
    check-cast v0, Landroid/database/Cursor;

    .line 762
    .line 763
    :goto_b
    invoke-interface {v0}, Landroid/database/Cursor;->moveToNext()Z

    .line 764
    .line 765
    .line 766
    move-result v3

    .line 767
    if-eqz v3, :cond_1d

    .line 768
    .line 769
    const/4 v3, 0x0

    .line 770
    invoke-interface {v0, v3}, Landroid/database/Cursor;->getLong(I)J

    .line 771
    .line 772
    .line 773
    move-result-wide v4

    .line 774
    const/4 v3, 0x7

    .line 775
    invoke-interface {v0, v3}, Landroid/database/Cursor;->getInt(I)I

    .line 776
    .line 777
    .line 778
    move-result v3

    .line 779
    if-eqz v3, :cond_11

    .line 780
    .line 781
    const/4 v3, 0x1

    .line 782
    goto :goto_c

    .line 783
    :cond_11
    const/4 v3, 0x0

    .line 784
    :goto_c
    new-instance v6, Ln1/i;

    .line 785
    .line 786
    invoke-direct {v6}, Ln1/r$a;-><init>()V

    .line 787
    .line 788
    .line 789
    new-instance v7, Ljava/util/HashMap;

    .line 790
    .line 791
    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 792
    .line 793
    .line 794
    iput-object v7, v6, Ln1/i;->f:Ljava/util/HashMap;

    .line 795
    .line 796
    const/4 v8, 0x1

    .line 797
    invoke-interface {v0, v8}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 798
    .line 799
    .line 800
    move-result-object v7

    .line 801
    if-eqz v7, :cond_1c

    .line 802
    .line 803
    iput-object v7, v6, Ln1/i;->a:Ljava/lang/String;

    .line 804
    .line 805
    invoke-interface {v0, v11}, Landroid/database/Cursor;->getLong(I)J

    .line 806
    .line 807
    .line 808
    move-result-wide v9

    .line 809
    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 810
    .line 811
    .line 812
    move-result-object v7

    .line 813
    iput-object v7, v6, Ln1/i;->d:Ljava/lang/Long;

    .line 814
    .line 815
    const/4 v7, 0x3

    .line 816
    invoke-interface {v0, v7}, Landroid/database/Cursor;->getLong(I)J

    .line 817
    .line 818
    .line 819
    move-result-wide v9

    .line 820
    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 821
    .line 822
    .line 823
    move-result-object v9

    .line 824
    iput-object v9, v6, Ln1/i;->e:Ljava/lang/Long;

    .line 825
    .line 826
    if-eqz v3, :cond_13

    .line 827
    .line 828
    new-instance v3, Ln1/q;

    .line 829
    .line 830
    const/4 v9, 0x4

    .line 831
    invoke-interface {v0, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 832
    .line 833
    .line 834
    move-result-object v10

    .line 835
    if-nez v10, :cond_12

    .line 836
    .line 837
    sget-object v9, Lu1/o;->o:Lk1/c;

    .line 838
    .line 839
    :goto_d
    const/4 v10, 0x5

    .line 840
    goto :goto_e

    .line 841
    :cond_12
    new-instance v9, Lk1/c;

    .line 842
    .line 843
    invoke-direct {v9, v10}, Lk1/c;-><init>(Ljava/lang/String;)V

    .line 844
    .line 845
    .line 846
    goto :goto_d

    .line 847
    :goto_e
    invoke-interface {v0, v10}, Landroid/database/Cursor;->getBlob(I)[B

    .line 848
    .line 849
    .line 850
    move-result-object v12

    .line 851
    invoke-direct {v3, v9, v12}, Ln1/q;-><init>(Lk1/c;[B)V

    .line 852
    .line 853
    .line 854
    iput-object v3, v6, Ln1/i;->c:Ln1/q;

    .line 855
    .line 856
    move-object/from16 v20, v2

    .line 857
    .line 858
    const/4 v7, 0x0

    .line 859
    :goto_f
    const/4 v1, 0x6

    .line 860
    goto/16 :goto_13

    .line 861
    .line 862
    :cond_13
    const/4 v10, 0x5

    .line 863
    new-instance v3, Ln1/q;

    .line 864
    .line 865
    const/4 v9, 0x4

    .line 866
    invoke-interface {v0, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 867
    .line 868
    .line 869
    move-result-object v12

    .line 870
    if-nez v12, :cond_14

    .line 871
    .line 872
    sget-object v12, Lu1/o;->o:Lk1/c;

    .line 873
    .line 874
    goto :goto_10

    .line 875
    :cond_14
    new-instance v7, Lk1/c;

    .line 876
    .line 877
    invoke-direct {v7, v12}, Lk1/c;-><init>(Ljava/lang/String;)V

    .line 878
    .line 879
    .line 880
    move-object v12, v7

    .line 881
    :goto_10
    invoke-virtual {v15}, Lu1/o;->a()Landroid/database/sqlite/SQLiteDatabase;

    .line 882
    .line 883
    .line 884
    move-result-object v18

    .line 885
    filled-new-array {v2}, [Ljava/lang/String;

    .line 886
    .line 887
    .line 888
    move-result-object v20

    .line 889
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 890
    .line 891
    .line 892
    move-result-object v7

    .line 893
    filled-new-array {v7}, [Ljava/lang/String;

    .line 894
    .line 895
    .line 896
    move-result-object v22

    .line 897
    const/16 v24, 0x0

    .line 898
    .line 899
    const-string v25, "sequence_num"

    .line 900
    .line 901
    const-string v19, "event_payloads"

    .line 902
    .line 903
    const-string v21, "event_id = ?"

    .line 904
    .line 905
    const/16 v23, 0x0

    .line 906
    .line 907
    invoke-virtual/range {v18 .. v25}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 908
    .line 909
    .line 910
    move-result-object v7

    .line 911
    :try_start_4
    new-instance v8, Ljava/util/ArrayList;

    .line 912
    .line 913
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 914
    .line 915
    .line 916
    const/4 v9, 0x0

    .line 917
    :goto_11
    invoke-interface {v7}, Landroid/database/Cursor;->moveToNext()Z

    .line 918
    .line 919
    .line 920
    move-result v18

    .line 921
    if-eqz v18, :cond_15

    .line 922
    .line 923
    const/4 v10, 0x0

    .line 924
    invoke-interface {v7, v10}, Landroid/database/Cursor;->getBlob(I)[B

    .line 925
    .line 926
    .line 927
    move-result-object v11

    .line 928
    invoke-virtual {v8, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 929
    .line 930
    .line 931
    array-length v10, v11

    .line 932
    add-int/2addr v9, v10

    .line 933
    const/4 v10, 0x5

    .line 934
    const/4 v11, 0x2

    .line 935
    goto :goto_11

    .line 936
    :cond_15
    new-array v9, v9, [B

    .line 937
    .line 938
    const/4 v10, 0x0

    .line 939
    const/4 v11, 0x0

    .line 940
    :goto_12
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 941
    .line 942
    .line 943
    move-result v1

    .line 944
    if-ge v10, v1, :cond_16

    .line 945
    .line 946
    invoke-virtual {v8, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 947
    .line 948
    .line 949
    move-result-object v1

    .line 950
    check-cast v1, [B

    .line 951
    .line 952
    move-object/from16 v20, v2

    .line 953
    .line 954
    array-length v2, v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 955
    move-object/from16 p1, v7

    .line 956
    .line 957
    const/4 v7, 0x0

    .line 958
    :try_start_5
    invoke-static {v1, v7, v9, v11, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 959
    .line 960
    .line 961
    array-length v1, v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 962
    add-int/2addr v11, v1

    .line 963
    add-int/lit8 v10, v10, 0x1

    .line 964
    .line 965
    move-object/from16 v7, p1

    .line 966
    .line 967
    move-object/from16 v2, v20

    .line 968
    .line 969
    goto :goto_12

    .line 970
    :catchall_2
    move-exception v0

    .line 971
    goto/16 :goto_14

    .line 972
    .line 973
    :cond_16
    move-object/from16 v20, v2

    .line 974
    .line 975
    move-object/from16 p1, v7

    .line 976
    .line 977
    const/4 v7, 0x0

    .line 978
    invoke-interface/range {p1 .. p1}, Landroid/database/Cursor;->close()V

    .line 979
    .line 980
    .line 981
    invoke-direct {v3, v12, v9}, Ln1/q;-><init>(Lk1/c;[B)V

    .line 982
    .line 983
    .line 984
    iput-object v3, v6, Ln1/i;->c:Ln1/q;

    .line 985
    .line 986
    goto :goto_f

    .line 987
    :goto_13
    invoke-interface {v0, v1}, Landroid/database/Cursor;->isNull(I)Z

    .line 988
    .line 989
    .line 990
    move-result v2

    .line 991
    if-nez v2, :cond_17

    .line 992
    .line 993
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 994
    .line 995
    .line 996
    move-result v2

    .line 997
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 998
    .line 999
    .line 1000
    move-result-object v2

    .line 1001
    iput-object v2, v6, Ln1/i;->b:Ljava/lang/Integer;

    .line 1002
    .line 1003
    :cond_17
    const/16 v2, 0x8

    .line 1004
    .line 1005
    invoke-interface {v0, v2}, Landroid/database/Cursor;->isNull(I)Z

    .line 1006
    .line 1007
    .line 1008
    move-result v3

    .line 1009
    if-nez v3, :cond_18

    .line 1010
    .line 1011
    invoke-interface {v0, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 1012
    .line 1013
    .line 1014
    move-result v2

    .line 1015
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1016
    .line 1017
    .line 1018
    move-result-object v2

    .line 1019
    iput-object v2, v6, Ln1/i;->g:Ljava/lang/Integer;

    .line 1020
    .line 1021
    :cond_18
    const/16 v2, 0x9

    .line 1022
    .line 1023
    invoke-interface {v0, v2}, Landroid/database/Cursor;->isNull(I)Z

    .line 1024
    .line 1025
    .line 1026
    move-result v3

    .line 1027
    if-nez v3, :cond_19

    .line 1028
    .line 1029
    invoke-interface {v0, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 1030
    .line 1031
    .line 1032
    move-result-object v2

    .line 1033
    iput-object v2, v6, Ln1/i;->h:Ljava/lang/String;

    .line 1034
    .line 1035
    :cond_19
    const/16 v2, 0xa

    .line 1036
    .line 1037
    invoke-interface {v0, v2}, Landroid/database/Cursor;->isNull(I)Z

    .line 1038
    .line 1039
    .line 1040
    move-result v3

    .line 1041
    if-nez v3, :cond_1a

    .line 1042
    .line 1043
    invoke-interface {v0, v2}, Landroid/database/Cursor;->getBlob(I)[B

    .line 1044
    .line 1045
    .line 1046
    move-result-object v2

    .line 1047
    iput-object v2, v6, Ln1/i;->i:[B

    .line 1048
    .line 1049
    :cond_1a
    const/16 v2, 0xb

    .line 1050
    .line 1051
    invoke-interface {v0, v2}, Landroid/database/Cursor;->isNull(I)Z

    .line 1052
    .line 1053
    .line 1054
    move-result v3

    .line 1055
    if-nez v3, :cond_1b

    .line 1056
    .line 1057
    invoke-interface {v0, v2}, Landroid/database/Cursor;->getBlob(I)[B

    .line 1058
    .line 1059
    .line 1060
    move-result-object v2

    .line 1061
    iput-object v2, v6, Ln1/i;->j:[B

    .line 1062
    .line 1063
    :cond_1b
    invoke-virtual {v6}, Ln1/i;->c()Ln1/j;

    .line 1064
    .line 1065
    .line 1066
    move-result-object v2

    .line 1067
    new-instance v3, Lu1/b;

    .line 1068
    .line 1069
    invoke-direct {v3, v4, v5, v13, v2}, Lu1/b;-><init>(JLn1/x;Ln1/r;)V

    .line 1070
    .line 1071
    .line 1072
    invoke-virtual {v14, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1073
    .line 1074
    .line 1075
    move-object/from16 v1, p0

    .line 1076
    .line 1077
    move-object/from16 v2, v20

    .line 1078
    .line 1079
    const/4 v11, 0x2

    .line 1080
    goto/16 :goto_b

    .line 1081
    .line 1082
    :catchall_3
    move-exception v0

    .line 1083
    move-object/from16 p1, v7

    .line 1084
    .line 1085
    :goto_14
    invoke-interface/range {p1 .. p1}, Landroid/database/Cursor;->close()V

    .line 1086
    .line 1087
    .line 1088
    throw v0

    .line 1089
    :cond_1c
    new-instance v0, Ljava/lang/NullPointerException;

    .line 1090
    .line 1091
    const-string v1, "Null transportName"

    .line 1092
    .line 1093
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 1094
    .line 1095
    .line 1096
    throw v0

    .line 1097
    :cond_1d
    const/16 v16, 0x0

    .line 1098
    .line 1099
    return-object v16

    .line 1100
    nop

    :pswitch_data_0
    .packed-switch 0xa
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public create(ILandroidx/media3/common/TrackGroup;[I)Ljava/util/List;
    .locals 7

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/hls/a;->l:Ljava/lang/Object;

    .line 2
    .line 3
    move-object v1, v0

    .line 4
    check-cast v1, Landroidx/media3/exoplayer/trackselection/DefaultTrackSelector$Parameters;

    .line 5
    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/hls/a;->k:Ljava/lang/Object;

    .line 7
    .line 8
    move-object v2, v0

    .line 9
    check-cast v2, Ljava/lang/String;

    .line 10
    .line 11
    iget-object v0, p0, Landroidx/media3/exoplayer/hls/a;->m:Ljava/lang/Object;

    .line 12
    .line 13
    move-object v3, v0

    .line 14
    check-cast v3, Ljava/lang/String;

    .line 15
    .line 16
    move v4, p1

    .line 17
    move-object v5, p2

    .line 18
    move-object v6, p3

    .line 19
    invoke-static/range {v1 .. v6}, Landroidx/media3/exoplayer/trackselection/DefaultTrackSelector;->f(Landroidx/media3/exoplayer/trackselection/DefaultTrackSelector$Parameters;Ljava/lang/String;Ljava/lang/String;ILandroidx/media3/common/TrackGroup;[I)Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    return-object p1
.end method

.method public execute()Ljava/lang/Object;
    .locals 7

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/hls/a;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ls1/a;

    .line 4
    .line 5
    iget-object v1, p0, Landroidx/media3/exoplayer/hls/a;->k:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Ln1/x;

    .line 8
    .line 9
    iget-object v2, p0, Landroidx/media3/exoplayer/hls/a;->m:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v2, Ln1/r;

    .line 12
    .line 13
    iget-object v3, v0, Ls1/a;->d:Lu1/d;

    .line 14
    .line 15
    check-cast v3, Lu1/o;

    .line 16
    .line 17
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Ln1/x;->c()Lk1/f;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    invoke-virtual {v2}, Ln1/r;->k()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v5

    .line 28
    invoke-virtual {v1}, Ln1/x;->a()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v6

    .line 32
    filled-new-array {v4, v5, v6}, [Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    const-string v5, "SQLiteEventStore"

    .line 37
    .line 38
    const-string v6, "Storing event with priority=%s, name=%s for destination %s"

    .line 39
    .line 40
    invoke-static {v5, v6, v4}, Lpa/e;->r(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    new-instance v4, Landroidx/media3/exoplayer/hls/a;

    .line 44
    .line 45
    const/16 v5, 0xb

    .line 46
    .line 47
    invoke-direct {v4, v3, v2, v1, v5}, Landroidx/media3/exoplayer/hls/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v3, v4}, Lu1/o;->c(Lu1/m;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    check-cast v3, Ljava/lang/Long;

    .line 55
    .line 56
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 57
    .line 58
    .line 59
    move-result-wide v3

    .line 60
    const-wide/16 v5, 0x1

    .line 61
    .line 62
    cmp-long v5, v3, v5

    .line 63
    .line 64
    if-gez v5, :cond_0

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_0
    new-instance v5, Lu1/b;

    .line 68
    .line 69
    invoke-direct {v5, v3, v4, v1, v2}, Lu1/b;-><init>(JLn1/x;Ln1/r;)V

    .line 70
    .line 71
    .line 72
    :goto_0
    iget-object v0, v0, Ls1/a;->a:Lt1/n;

    .line 73
    .line 74
    const/4 v2, 0x1

    .line 75
    invoke-interface {v0, v1, v2}, Lt1/n;->b(Ln1/x;I)V

    .line 76
    .line 77
    .line 78
    const/4 v0, 0x0

    .line 79
    return-object v0
.end method

.method public onCancel()V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/hls/a;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/lang/Runnable;

    .line 4
    .line 5
    iget-object v1, p0, Landroidx/media3/exoplayer/hls/a;->k:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Landroidx/transition/Transition;

    .line 8
    .line 9
    iget-object v2, p0, Landroidx/media3/exoplayer/hls/a;->m:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v2, Ljava/lang/Runnable;

    .line 12
    .line 13
    invoke-static {v0, v1, v2}, Landroidx/transition/FragmentTransitionSupport;->a(Ljava/lang/Runnable;Landroidx/transition/Transition;Ljava/lang/Runnable;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onSuccess(Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/hls/a;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lcom/google/firebase/remoteconfig/internal/rollouts/RolloutsStateSubscriptionsHandler;

    .line 4
    .line 5
    iget-object v1, p0, Landroidx/media3/exoplayer/hls/a;->k:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Lcom/google/android/gms/tasks/Task;

    .line 8
    .line 9
    iget-object v2, p0, Landroidx/media3/exoplayer/hls/a;->m:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v2, Lcom/google/firebase/remoteconfig/interop/rollouts/RolloutsStateSubscriber;

    .line 12
    .line 13
    check-cast p1, Lcom/google/firebase/remoteconfig/internal/ConfigContainer;

    .line 14
    .line 15
    invoke-static {v0, v1, v2, p1}, Lcom/google/firebase/remoteconfig/internal/rollouts/RolloutsStateSubscriptionsHandler;->a(Lcom/google/firebase/remoteconfig/internal/rollouts/RolloutsStateSubscriptionsHandler;Lcom/google/android/gms/tasks/Task;Lcom/google/firebase/remoteconfig/interop/rollouts/RolloutsStateSubscriber;Lcom/google/firebase/remoteconfig/internal/ConfigContainer;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public then(Lcom/google/android/gms/tasks/Task;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/hls/a;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/hls/a;->l:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lcom/google/firebase/remoteconfig/internal/ConfigRealtimeHttpClient;

    .line 9
    .line 10
    iget-object v1, p0, Landroidx/media3/exoplayer/hls/a;->k:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Lcom/google/android/gms/tasks/Task;

    .line 13
    .line 14
    iget-object v2, p0, Landroidx/media3/exoplayer/hls/a;->m:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v2, Lcom/google/android/gms/tasks/Task;

    .line 17
    .line 18
    invoke-static {v0, v1, v2, p1}, Lcom/google/firebase/remoteconfig/internal/ConfigRealtimeHttpClient;->b(Lcom/google/firebase/remoteconfig/internal/ConfigRealtimeHttpClient;Lcom/google/android/gms/tasks/Task;Lcom/google/android/gms/tasks/Task;Lcom/google/android/gms/tasks/Task;)Lcom/google/android/gms/tasks/Task;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1

    .line 23
    :pswitch_0
    iget-object v0, p0, Landroidx/media3/exoplayer/hls/a;->l:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v0, Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;

    .line 26
    .line 27
    iget-object v1, p0, Landroidx/media3/exoplayer/hls/a;->k:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v1, Lcom/google/android/gms/tasks/Task;

    .line 30
    .line 31
    iget-object v2, p0, Landroidx/media3/exoplayer/hls/a;->m:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v2, Lcom/google/android/gms/tasks/Task;

    .line 34
    .line 35
    invoke-static {v0, v1, v2, p1}, Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;->i(Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;Lcom/google/android/gms/tasks/Task;Lcom/google/android/gms/tasks/Task;Lcom/google/android/gms/tasks/Task;)Lcom/google/android/gms/tasks/Task;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    return-object p1

    .line 40
    :pswitch_1
    iget-object v0, p0, Landroidx/media3/exoplayer/hls/a;->l:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v0, Lcom/google/android/gms/tasks/TaskCompletionSource;

    .line 43
    .line 44
    iget-object v1, p0, Landroidx/media3/exoplayer/hls/a;->k:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 47
    .line 48
    iget-object v2, p0, Landroidx/media3/exoplayer/hls/a;->m:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v2, Lcom/google/android/gms/tasks/CancellationTokenSource;

    .line 51
    .line 52
    invoke-static {v0, v1, v2, p1}, Lcom/google/firebase/crashlytics/internal/concurrency/CrashlyticsTasks;->a(Lcom/google/android/gms/tasks/TaskCompletionSource;Ljava/util/concurrent/atomic/AtomicBoolean;Lcom/google/android/gms/tasks/CancellationTokenSource;Lcom/google/android/gms/tasks/Task;)Lcom/google/android/gms/tasks/Task;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    return-object p1

    .line 57
    :pswitch_data_0
    .packed-switch 0x5
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
