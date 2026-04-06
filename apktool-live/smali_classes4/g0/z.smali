.class public final synthetic Lg0/z;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic j:Lg0/e;

.field public final synthetic k:Lg0/l;

.field public final synthetic l:Lg0/p;


# direct methods
.method public synthetic constructor <init>(Lg0/e;Lg0/l;Lg0/p;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lg0/z;->j:Lg0/e;

    .line 5
    .line 6
    iput-object p2, p0, Lg0/z;->k:Lg0/l;

    .line 7
    .line 8
    iput-object p3, p0, Lg0/z;->l:Lg0/p;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 25

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v2, v1, Lg0/z;->j:Lg0/e;

    .line 4
    .line 5
    iget-object v3, v1, Lg0/z;->k:Lg0/l;

    .line 6
    .line 7
    iget-object v0, v1, Lg0/z;->l:Lg0/p;

    .line 8
    .line 9
    invoke-virtual {v2}, Lg0/e;->u()Z

    .line 10
    .line 11
    .line 12
    move-result v4

    .line 13
    const/4 v5, 0x0

    .line 14
    const/4 v6, 0x7

    .line 15
    if-nez v4, :cond_0

    .line 16
    .line 17
    sget-object v0, Lcom/google/android/gms/internal/play_billing/zzjd;->zzb:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 18
    .line 19
    sget-object v4, Lg0/s0;->i:Lg0/h;

    .line 20
    .line 21
    invoke-virtual {v2, v6, v0, v4}, Lg0/e;->x(ILcom/google/android/gms/internal/play_billing/zzjd;Lg0/h;)V

    .line 22
    .line 23
    .line 24
    new-instance v0, Ld0/c;

    .line 25
    .line 26
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzbw;->zzk()Lcom/google/android/gms/internal/play_billing/zzbw;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzbw;->zzk()Lcom/google/android/gms/internal/play_billing/zzbw;

    .line 31
    .line 32
    .line 33
    move-result-object v6

    .line 34
    const/4 v7, 0x4

    .line 35
    invoke-direct {v0, v7, v2, v6}, Ld0/c;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    check-cast v3, Ln4/c;

    .line 39
    .line 40
    invoke-virtual {v3, v4, v0}, Ln4/c;->b(Lg0/h;Ld0/c;)V

    .line 41
    .line 42
    .line 43
    return-object v5

    .line 44
    :cond_0
    iget-boolean v4, v2, Lg0/e;->r:Z

    .line 45
    .line 46
    if-nez v4, :cond_1

    .line 47
    .line 48
    const-string v0, "BillingClient"

    .line 49
    .line 50
    const-string v4, "Querying product details is not supported."

    .line 51
    .line 52
    invoke-static {v0, v4}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    sget-object v0, Lcom/google/android/gms/internal/play_billing/zzjd;->zzt:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 56
    .line 57
    sget-object v4, Lg0/s0;->n:Lg0/h;

    .line 58
    .line 59
    invoke-virtual {v2, v6, v0, v4}, Lg0/e;->x(ILcom/google/android/gms/internal/play_billing/zzjd;Lg0/h;)V

    .line 60
    .line 61
    .line 62
    new-instance v0, Ld0/c;

    .line 63
    .line 64
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzbw;->zzk()Lcom/google/android/gms/internal/play_billing/zzbw;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzbw;->zzk()Lcom/google/android/gms/internal/play_billing/zzbw;

    .line 69
    .line 70
    .line 71
    move-result-object v6

    .line 72
    const/4 v7, 0x4

    .line 73
    invoke-direct {v0, v7, v2, v6}, Ld0/c;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    check-cast v3, Ln4/c;

    .line 77
    .line 78
    invoke-virtual {v3, v4, v0}, Ln4/c;->b(Lg0/h;Ld0/c;)V

    .line 79
    .line 80
    .line 81
    return-object v5

    .line 82
    :cond_1
    new-instance v4, Ljava/util/ArrayList;

    .line 83
    .line 84
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 85
    .line 86
    .line 87
    new-instance v6, Ljava/util/ArrayList;

    .line 88
    .line 89
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 90
    .line 91
    .line 92
    iget-object v7, v0, Lg0/p;->a:Lcom/google/android/gms/internal/play_billing/zzbw;

    .line 93
    .line 94
    const/4 v8, 0x0

    .line 95
    invoke-interface {v7, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v7

    .line 99
    check-cast v7, Lg0/o;

    .line 100
    .line 101
    iget-object v11, v7, Lg0/o;->b:Ljava/lang/String;

    .line 102
    .line 103
    iget-object v0, v0, Lg0/p;->a:Lcom/google/android/gms/internal/play_billing/zzbw;

    .line 104
    .line 105
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 106
    .line 107
    .line 108
    move-result v7

    .line 109
    const/4 v8, 0x0

    .line 110
    :goto_0
    if-ge v8, v7, :cond_10

    .line 111
    .line 112
    add-int/lit8 v15, v8, 0x14

    .line 113
    .line 114
    if-le v15, v7, :cond_2

    .line 115
    .line 116
    move v9, v7

    .line 117
    goto :goto_1

    .line 118
    :cond_2
    move v9, v15

    .line 119
    :goto_1
    new-instance v10, Ljava/util/ArrayList;

    .line 120
    .line 121
    invoke-interface {v0, v8, v9}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 122
    .line 123
    .line 124
    move-result-object v8

    .line 125
    invoke-direct {v10, v8}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 126
    .line 127
    .line 128
    new-instance v8, Ljava/util/ArrayList;

    .line 129
    .line 130
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 134
    .line 135
    .line 136
    move-result v9

    .line 137
    const/4 v12, 0x0

    .line 138
    :goto_2
    if-ge v12, v9, :cond_3

    .line 139
    .line 140
    invoke-virtual {v10, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v13

    .line 144
    check-cast v13, Lg0/o;

    .line 145
    .line 146
    iget-object v13, v13, Lg0/o;->a:Ljava/lang/String;

    .line 147
    .line 148
    invoke-virtual {v8, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    add-int/lit8 v12, v12, 0x1

    .line 152
    .line 153
    goto :goto_2

    .line 154
    :cond_3
    new-instance v12, Landroid/os/Bundle;

    .line 155
    .line 156
    invoke-direct {v12}, Landroid/os/Bundle;-><init>()V

    .line 157
    .line 158
    .line 159
    const-string v9, "ITEM_ID_LIST"

    .line 160
    .line 161
    invoke-virtual {v12, v9, v8}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 162
    .line 163
    .line 164
    iget-object v8, v2, Lg0/e;->c:Ljava/lang/String;

    .line 165
    .line 166
    const-string v9, "playBillingLibraryVersion"

    .line 167
    .line 168
    invoke-virtual {v12, v9, v8}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    :try_start_0
    iget-object v9, v2, Lg0/e;->a:Ljava/lang/Object;

    .line 172
    .line 173
    monitor-enter v9
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 174
    move-object/from16 v16, v8

    .line 175
    .line 176
    :try_start_1
    iget-object v8, v2, Lg0/e;->i:Lcom/google/android/gms/internal/play_billing/zzap;

    .line 177
    .line 178
    monitor-exit v9
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 179
    if-nez v8, :cond_4

    .line 180
    .line 181
    :try_start_2
    sget-object v0, Lg0/s0;->i:Lg0/h;

    .line 182
    .line 183
    sget-object v4, Lcom/google/android/gms/internal/play_billing/zzjd;->zzbc:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 184
    .line 185
    const-string v6, "Service has been reset to null."

    .line 186
    .line 187
    invoke-virtual {v2, v0, v4, v6, v5}, Lg0/e;->k(Lg0/h;Lcom/google/android/gms/internal/play_billing/zzjd;Ljava/lang/String;Ljava/lang/Exception;)Lg0/f0;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    :goto_3
    move-object/from16 v19, v3

    .line 192
    .line 193
    goto/16 :goto_10

    .line 194
    .line 195
    :catch_0
    move-exception v0

    .line 196
    move-object/from16 v19, v3

    .line 197
    .line 198
    goto/16 :goto_e

    .line 199
    .line 200
    :catch_1
    move-exception v0

    .line 201
    move-object/from16 v19, v3

    .line 202
    .line 203
    goto/16 :goto_f

    .line 204
    .line 205
    :cond_4
    iget-boolean v9, v2, Lg0/e;->s:Z

    .line 206
    .line 207
    const/4 v13, 0x1

    .line 208
    if-eqz v9, :cond_5

    .line 209
    .line 210
    iget-object v9, v2, Lg0/e;->v:Lb4/c;

    .line 211
    .line 212
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 213
    .line 214
    .line 215
    move/from16 v17, v13

    .line 216
    .line 217
    goto :goto_4

    .line 218
    :cond_5
    const/16 v17, 0x0

    .line 219
    .line 220
    :goto_4
    invoke-virtual {v2}, Lg0/e;->g()V

    .line 221
    .line 222
    .line 223
    invoke-virtual {v2}, Lg0/e;->g()V

    .line 224
    .line 225
    .line 226
    invoke-virtual {v2}, Lg0/e;->g()V

    .line 227
    .line 228
    .line 229
    invoke-virtual {v2}, Lg0/e;->g()V

    .line 230
    .line 231
    .line 232
    const/16 v21, 0x0

    .line 233
    .line 234
    const/16 v22, 0x1

    .line 235
    .line 236
    const/16 v18, 0x1

    .line 237
    .line 238
    const/16 v19, 0x1

    .line 239
    .line 240
    const/16 v20, 0x1

    .line 241
    .line 242
    invoke-static/range {v17 .. v22}, Lcom/google/android/gms/internal/play_billing/zza;->zza(ZZZZZZ)Lcom/google/android/gms/internal/play_billing/zza;

    .line 243
    .line 244
    .line 245
    move-result-object v21

    .line 246
    iget-boolean v9, v2, Lg0/e;->t:Z

    .line 247
    .line 248
    if-eq v13, v9, :cond_6

    .line 249
    .line 250
    const/16 v9, 0x11

    .line 251
    .line 252
    goto :goto_5

    .line 253
    :cond_6
    const/16 v9, 0x14

    .line 254
    .line 255
    :goto_5
    iget-object v13, v2, Lg0/e;->g:Landroid/content/Context;

    .line 256
    .line 257
    invoke-virtual {v13}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object v13

    .line 261
    iget-object v14, v2, Lg0/e;->d:Ljava/lang/String;

    .line 262
    .line 263
    iget-object v5, v2, Lg0/e;->y:Ljava/lang/Long;

    .line 264
    .line 265
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 266
    .line 267
    .line 268
    move-result-wide v22

    .line 269
    const/16 v19, 0x0

    .line 270
    .line 271
    const/16 v20, 0x0

    .line 272
    .line 273
    move-object/from16 v18, v10

    .line 274
    .line 275
    move-object/from16 v17, v14

    .line 276
    .line 277
    invoke-static/range {v16 .. v23}, Lcom/google/android/gms/internal/play_billing/zzc;->zzg(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/zza;J)Landroid/os/Bundle;

    .line 278
    .line 279
    .line 280
    move-result-object v5

    .line 281
    move-object/from16 v14, v18

    .line 282
    .line 283
    move-object v10, v13

    .line 284
    move-object v13, v5

    .line 285
    invoke-interface/range {v8 .. v13}, Lcom/google/android/gms/internal/play_billing/zzap;->zzj(ILjava/lang/String;Ljava/lang/String;Landroid/os/Bundle;Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 286
    .line 287
    .line 288
    move-result-object v5
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 289
    if-nez v5, :cond_7

    .line 290
    .line 291
    sget-object v0, Lg0/s0;->o:Lg0/h;

    .line 292
    .line 293
    sget-object v4, Lcom/google/android/gms/internal/play_billing/zzjd;->zzR:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 294
    .line 295
    const-string v5, "queryProductDetailsAsync got empty product details response."

    .line 296
    .line 297
    const/4 v6, 0x0

    .line 298
    invoke-virtual {v2, v0, v4, v5, v6}, Lg0/e;->k(Lg0/h;Lcom/google/android/gms/internal/play_billing/zzjd;Ljava/lang/String;Ljava/lang/Exception;)Lg0/f0;

    .line 299
    .line 300
    .line 301
    move-result-object v0

    .line 302
    goto :goto_3

    .line 303
    :cond_7
    const-string v8, "DETAILS_LIST"

    .line 304
    .line 305
    invoke-virtual {v5, v8}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 306
    .line 307
    .line 308
    move-result v8

    .line 309
    const/4 v9, 0x6

    .line 310
    if-nez v8, :cond_9

    .line 311
    .line 312
    const-string v0, "BillingClient"

    .line 313
    .line 314
    invoke-static {v5, v0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzb(Landroid/os/Bundle;Ljava/lang/String;)I

    .line 315
    .line 316
    .line 317
    move-result v0

    .line 318
    const-string v4, "BillingClient"

    .line 319
    .line 320
    invoke-static {v5, v4}, Lcom/google/android/gms/internal/play_billing/zzc;->zzk(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/String;

    .line 321
    .line 322
    .line 323
    move-result-object v4

    .line 324
    if-eqz v0, :cond_8

    .line 325
    .line 326
    invoke-static {v0, v4}, Lg0/s0;->a(ILjava/lang/String;)Lg0/h;

    .line 327
    .line 328
    .line 329
    move-result-object v4

    .line 330
    sget-object v5, Lcom/google/android/gms/internal/play_billing/zzjd;->zzw:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 331
    .line 332
    const-string v6, "getSkuDetails() failed for queryProductDetailsAsync. Response code: "

    .line 333
    .line 334
    invoke-static {v0, v6}, La5/a;->h(ILjava/lang/String;)Ljava/lang/String;

    .line 335
    .line 336
    .line 337
    move-result-object v0

    .line 338
    const/4 v8, 0x0

    .line 339
    invoke-virtual {v2, v4, v5, v0, v8}, Lg0/e;->k(Lg0/h;Lcom/google/android/gms/internal/play_billing/zzjd;Ljava/lang/String;Ljava/lang/Exception;)Lg0/f0;

    .line 340
    .line 341
    .line 342
    move-result-object v0

    .line 343
    goto/16 :goto_3

    .line 344
    .line 345
    :cond_8
    const/4 v8, 0x0

    .line 346
    invoke-static {v9, v4}, Lg0/s0;->a(ILjava/lang/String;)Lg0/h;

    .line 347
    .line 348
    .line 349
    move-result-object v0

    .line 350
    sget-object v4, Lcom/google/android/gms/internal/play_billing/zzjd;->zzS:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 351
    .line 352
    const-string v5, "getSkuDetails() returned a bundle with neither an error nor a product detail list for queryProductDetailsAsync."

    .line 353
    .line 354
    invoke-virtual {v2, v0, v4, v5, v8}, Lg0/e;->k(Lg0/h;Lcom/google/android/gms/internal/play_billing/zzjd;Ljava/lang/String;Ljava/lang/Exception;)Lg0/f0;

    .line 355
    .line 356
    .line 357
    move-result-object v0

    .line 358
    goto/16 :goto_3

    .line 359
    .line 360
    :cond_9
    const/4 v8, 0x0

    .line 361
    const-string v10, "DETAILS_LIST"

    .line 362
    .line 363
    invoke-virtual {v5, v10}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 364
    .line 365
    .line 366
    move-result-object v10

    .line 367
    if-nez v10, :cond_a

    .line 368
    .line 369
    sget-object v0, Lg0/s0;->o:Lg0/h;

    .line 370
    .line 371
    sget-object v4, Lcom/google/android/gms/internal/play_billing/zzjd;->zzT:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 372
    .line 373
    const-string v5, "queryProductDetailsAsync got null response list"

    .line 374
    .line 375
    invoke-virtual {v2, v0, v4, v5, v8}, Lg0/e;->k(Lg0/h;Lcom/google/android/gms/internal/play_billing/zzjd;Ljava/lang/String;Ljava/lang/Exception;)Lg0/f0;

    .line 376
    .line 377
    .line 378
    move-result-object v0

    .line 379
    goto/16 :goto_3

    .line 380
    .line 381
    :cond_a
    new-instance v8, Ljava/util/ArrayList;

    .line 382
    .line 383
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 384
    .line 385
    .line 386
    invoke-interface {v10}, Ljava/util/List;->size()I

    .line 387
    .line 388
    .line 389
    move-result v12

    .line 390
    const/4 v13, 0x0

    .line 391
    :goto_6
    if-ge v13, v12, :cond_b

    .line 392
    .line 393
    invoke-interface {v10, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 394
    .line 395
    .line 396
    move-result-object v16

    .line 397
    move-object/from16 v9, v16

    .line 398
    .line 399
    check-cast v9, Ljava/lang/String;

    .line 400
    .line 401
    move-object/from16 v16, v0

    .line 402
    .line 403
    :try_start_3
    new-instance v0, Lg0/k;

    .line 404
    .line 405
    invoke-direct {v0, v9}, Lg0/k;-><init>(Ljava/lang/String;)V
    :try_end_3
    .catch Lorg/json/JSONException; {:try_start_3 .. :try_end_3} :catch_2

    .line 406
    .line 407
    .line 408
    invoke-virtual {v0}, Lg0/k;->toString()Ljava/lang/String;

    .line 409
    .line 410
    .line 411
    move-result-object v9

    .line 412
    const-string v1, "Got product details: "

    .line 413
    .line 414
    invoke-virtual {v1, v9}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 415
    .line 416
    .line 417
    move-result-object v1

    .line 418
    const-string v9, "BillingClient"

    .line 419
    .line 420
    invoke-static {v9, v1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 421
    .line 422
    .line 423
    invoke-virtual {v8, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 424
    .line 425
    .line 426
    add-int/lit8 v13, v13, 0x1

    .line 427
    .line 428
    move-object/from16 v1, p0

    .line 429
    .line 430
    move-object/from16 v0, v16

    .line 431
    .line 432
    const/4 v9, 0x6

    .line 433
    goto :goto_6

    .line 434
    :catch_2
    move-exception v0

    .line 435
    const-string v1, "Error trying to decode SkuDetails."

    .line 436
    .line 437
    const/4 v4, 0x6

    .line 438
    invoke-static {v4, v1}, Lg0/s0;->a(ILjava/lang/String;)Lg0/h;

    .line 439
    .line 440
    .line 441
    move-result-object v1

    .line 442
    sget-object v4, Lcom/google/android/gms/internal/play_billing/zzjd;->zzU:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 443
    .line 444
    const-string v5, "Got a JSON exception trying to decode ProductDetails. \n Exception: "

    .line 445
    .line 446
    invoke-virtual {v2, v1, v4, v5, v0}, Lg0/e;->k(Lg0/h;Lcom/google/android/gms/internal/play_billing/zzjd;Ljava/lang/String;Ljava/lang/Exception;)Lg0/f0;

    .line 447
    .line 448
    .line 449
    move-result-object v0

    .line 450
    goto/16 :goto_3

    .line 451
    .line 452
    :cond_b
    move-object/from16 v16, v0

    .line 453
    .line 454
    const-string v0, "UNFETCHED_PRODUCT_LIST"

    .line 455
    .line 456
    invoke-virtual {v5, v0}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 457
    .line 458
    .line 459
    move-result-object v0

    .line 460
    new-instance v1, Ljava/util/ArrayList;

    .line 461
    .line 462
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 463
    .line 464
    .line 465
    :try_start_4
    new-instance v1, Ljava/util/ArrayList;

    .line 466
    .line 467
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 468
    .line 469
    .line 470
    if-eqz v0, :cond_d

    .line 471
    .line 472
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 473
    .line 474
    .line 475
    move-result v5

    .line 476
    const/4 v9, 0x0

    .line 477
    :goto_7
    if-ge v9, v5, :cond_c

    .line 478
    .line 479
    invoke-virtual {v0, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 480
    .line 481
    .line 482
    move-result-object v10

    .line 483
    add-int/lit8 v9, v9, 0x1

    .line 484
    .line 485
    check-cast v10, Ljava/lang/String;

    .line 486
    .line 487
    new-instance v12, Lg0/q;

    .line 488
    .line 489
    invoke-direct {v12, v10}, Lg0/q;-><init>(Ljava/lang/String;)V

    .line 490
    .line 491
    .line 492
    const-string v10, "BillingClient"

    .line 493
    .line 494
    invoke-virtual {v12}, Lg0/q;->toString()Ljava/lang/String;

    .line 495
    .line 496
    .line 497
    move-result-object v13

    .line 498
    const-string v14, "Got unfetchedProduct: "

    .line 499
    .line 500
    invoke-virtual {v14, v13}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 501
    .line 502
    .line 503
    move-result-object v13

    .line 504
    invoke-static {v10, v13}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 505
    .line 506
    .line 507
    invoke-virtual {v1, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 508
    .line 509
    .line 510
    goto :goto_7

    .line 511
    :catch_3
    move-exception v0

    .line 512
    move-object/from16 v19, v3

    .line 513
    .line 514
    goto/16 :goto_c

    .line 515
    .line 516
    :cond_c
    move-object/from16 v19, v3

    .line 517
    .line 518
    goto/16 :goto_b

    .line 519
    .line 520
    :cond_d
    invoke-virtual {v14}, Ljava/util/ArrayList;->size()I

    .line 521
    .line 522
    .line 523
    move-result v0

    .line 524
    const/4 v5, 0x0

    .line 525
    :goto_8
    if-ge v5, v0, :cond_c

    .line 526
    .line 527
    invoke-virtual {v14, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 528
    .line 529
    .line 530
    move-result-object v9

    .line 531
    add-int/lit8 v5, v5, 0x1

    .line 532
    .line 533
    check-cast v9, Lg0/o;

    .line 534
    .line 535
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 536
    .line 537
    .line 538
    move-result v10

    .line 539
    const/4 v12, 0x0

    .line 540
    :goto_9
    if-ge v12, v10, :cond_f

    .line 541
    .line 542
    invoke-virtual {v8, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 543
    .line 544
    .line 545
    move-result-object v13

    .line 546
    add-int/lit8 v12, v12, 0x1

    .line 547
    .line 548
    check-cast v13, Lg0/k;

    .line 549
    .line 550
    move/from16 v18, v0

    .line 551
    .line 552
    iget-object v0, v9, Lg0/o;->a:Ljava/lang/String;
    :try_end_4
    .catch Lorg/json/JSONException; {:try_start_4 .. :try_end_4} :catch_3

    .line 553
    .line 554
    move-object/from16 v19, v3

    .line 555
    .line 556
    :try_start_5
    iget-object v3, v13, Lg0/k;->c:Ljava/lang/String;

    .line 557
    .line 558
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 559
    .line 560
    .line 561
    move-result v0

    .line 562
    if-eqz v0, :cond_e

    .line 563
    .line 564
    iget-object v0, v9, Lg0/o;->b:Ljava/lang/String;

    .line 565
    .line 566
    iget-object v3, v13, Lg0/k;->d:Ljava/lang/String;

    .line 567
    .line 568
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 569
    .line 570
    .line 571
    move-result v0

    .line 572
    if-eqz v0, :cond_e

    .line 573
    .line 574
    :goto_a
    move/from16 v0, v18

    .line 575
    .line 576
    move-object/from16 v3, v19

    .line 577
    .line 578
    goto :goto_8

    .line 579
    :cond_e
    move/from16 v0, v18

    .line 580
    .line 581
    move-object/from16 v3, v19

    .line 582
    .line 583
    goto :goto_9

    .line 584
    :catch_4
    move-exception v0

    .line 585
    goto :goto_c

    .line 586
    :cond_f
    move/from16 v18, v0

    .line 587
    .line 588
    move-object/from16 v19, v3

    .line 589
    .line 590
    new-instance v0, Lorg/json/JSONObject;

    .line 591
    .line 592
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 593
    .line 594
    .line 595
    const-string v3, "productId"

    .line 596
    .line 597
    iget-object v10, v9, Lg0/o;->a:Ljava/lang/String;

    .line 598
    .line 599
    invoke-virtual {v0, v3, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 600
    .line 601
    .line 602
    move-result-object v0

    .line 603
    const-string v3, "type"

    .line 604
    .line 605
    iget-object v9, v9, Lg0/o;->b:Ljava/lang/String;

    .line 606
    .line 607
    invoke-virtual {v0, v3, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 608
    .line 609
    .line 610
    move-result-object v0

    .line 611
    const-string v3, "statusCode"

    .line 612
    .line 613
    const/4 v9, 0x0

    .line 614
    invoke-virtual {v0, v3, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 615
    .line 616
    .line 617
    move-result-object v0

    .line 618
    new-instance v3, Lg0/q;

    .line 619
    .line 620
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 621
    .line 622
    .line 623
    move-result-object v0

    .line 624
    invoke-direct {v3, v0}, Lg0/q;-><init>(Ljava/lang/String;)V

    .line 625
    .line 626
    .line 627
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_5
    .catch Lorg/json/JSONException; {:try_start_5 .. :try_end_5} :catch_4

    .line 628
    .line 629
    .line 630
    goto :goto_a

    .line 631
    :goto_b
    invoke-virtual {v4, v8}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 632
    .line 633
    .line 634
    invoke-virtual {v6, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 635
    .line 636
    .line 637
    move-object/from16 v1, p0

    .line 638
    .line 639
    move v8, v15

    .line 640
    move-object/from16 v0, v16

    .line 641
    .line 642
    move-object/from16 v3, v19

    .line 643
    .line 644
    const/4 v5, 0x0

    .line 645
    goto/16 :goto_0

    .line 646
    .line 647
    :goto_c
    const-string v1, "Error trying to decode SkuDetails."

    .line 648
    .line 649
    const/4 v4, 0x6

    .line 650
    invoke-static {v4, v1}, Lg0/s0;->a(ILjava/lang/String;)Lg0/h;

    .line 651
    .line 652
    .line 653
    move-result-object v1

    .line 654
    sget-object v3, Lcom/google/android/gms/internal/play_billing/zzjd;->zzU:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 655
    .line 656
    const-string v4, "Got a JSON exception trying to decode UnfetchedProduct. \n Exception: "

    .line 657
    .line 658
    invoke-virtual {v2, v1, v3, v4, v0}, Lg0/e;->k(Lg0/h;Lcom/google/android/gms/internal/play_billing/zzjd;Ljava/lang/String;Ljava/lang/Exception;)Lg0/f0;

    .line 659
    .line 660
    .line 661
    move-result-object v0

    .line 662
    goto :goto_10

    .line 663
    :catchall_0
    move-exception v0

    .line 664
    move-object/from16 v19, v3

    .line 665
    .line 666
    :goto_d
    :try_start_6
    monitor-exit v9
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 667
    :try_start_7
    throw v0
    :try_end_7
    .catch Landroid/os/DeadObjectException; {:try_start_7 .. :try_end_7} :catch_6
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_5

    .line 668
    :catch_5
    move-exception v0

    .line 669
    goto :goto_e

    .line 670
    :catch_6
    move-exception v0

    .line 671
    goto :goto_f

    .line 672
    :catchall_1
    move-exception v0

    .line 673
    goto :goto_d

    .line 674
    :goto_e
    sget-object v1, Lg0/s0;->g:Lg0/h;

    .line 675
    .line 676
    sget-object v3, Lcom/google/android/gms/internal/play_billing/zzjd;->zzQ:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 677
    .line 678
    const-string v4, "queryProductDetailsAsync got a remote exception (try to reconnect)."

    .line 679
    .line 680
    invoke-virtual {v2, v1, v3, v4, v0}, Lg0/e;->k(Lg0/h;Lcom/google/android/gms/internal/play_billing/zzjd;Ljava/lang/String;Ljava/lang/Exception;)Lg0/f0;

    .line 681
    .line 682
    .line 683
    move-result-object v0

    .line 684
    goto :goto_10

    .line 685
    :goto_f
    sget-object v1, Lg0/s0;->i:Lg0/h;

    .line 686
    .line 687
    sget-object v3, Lcom/google/android/gms/internal/play_billing/zzjd;->zzQ:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 688
    .line 689
    const-string v4, "queryProductDetailsAsync got a remote exception (try to reconnect)."

    .line 690
    .line 691
    invoke-virtual {v2, v1, v3, v4, v0}, Lg0/e;->k(Lg0/h;Lcom/google/android/gms/internal/play_billing/zzjd;Ljava/lang/String;Ljava/lang/Exception;)Lg0/f0;

    .line 692
    .line 693
    .line 694
    move-result-object v0

    .line 695
    goto :goto_10

    .line 696
    :cond_10
    move-object/from16 v19, v3

    .line 697
    .line 698
    const-string v0, ""

    .line 699
    .line 700
    new-instance v1, Lg0/f0;

    .line 701
    .line 702
    const/4 v9, 0x0

    .line 703
    invoke-direct {v1, v9, v0, v4, v6}, Lg0/f0;-><init>(ILjava/lang/String;Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    .line 704
    .line 705
    .line 706
    move-object v0, v1

    .line 707
    :goto_10
    iget v1, v0, Lg0/f0;->a:I

    .line 708
    .line 709
    iget-object v2, v0, Lg0/f0;->d:Ljava/lang/Object;

    .line 710
    .line 711
    check-cast v2, Ljava/lang/String;

    .line 712
    .line 713
    invoke-static {v1, v2}, Lg0/s0;->a(ILjava/lang/String;)Lg0/h;

    .line 714
    .line 715
    .line 716
    move-result-object v1

    .line 717
    new-instance v2, Ld0/c;

    .line 718
    .line 719
    iget-object v3, v0, Lg0/f0;->b:Ljava/lang/Object;

    .line 720
    .line 721
    check-cast v3, Ljava/util/ArrayList;

    .line 722
    .line 723
    iget-object v0, v0, Lg0/f0;->c:Ljava/lang/Object;

    .line 724
    .line 725
    check-cast v0, Ljava/util/ArrayList;

    .line 726
    .line 727
    const/4 v4, 0x4

    .line 728
    invoke-direct {v2, v4, v3, v0}, Ld0/c;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 729
    .line 730
    .line 731
    move-object/from16 v3, v19

    .line 732
    .line 733
    check-cast v3, Ln4/c;

    .line 734
    .line 735
    invoke-virtual {v3, v1, v2}, Ln4/c;->b(Lg0/h;Ld0/c;)V

    .line 736
    .line 737
    .line 738
    const/16 v24, 0x0

    .line 739
    .line 740
    return-object v24
.end method
