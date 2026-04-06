.class public final synthetic Lg0/c0;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic j:Lg0/e0;


# direct methods
.method public synthetic constructor <init>(Lg0/e0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lg0/c0;->j:Lg0/e0;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v2, v1, Lg0/c0;->j:Lg0/e0;

    .line 4
    .line 5
    iget-object v0, v2, Lg0/e0;->n:Lg0/e;

    .line 6
    .line 7
    iget-object v3, v0, Lg0/e;->a:Ljava/lang/Object;

    .line 8
    .line 9
    monitor-enter v3

    .line 10
    :try_start_0
    iget v4, v0, Lg0/e;->b:I

    .line 11
    .line 12
    const/4 v5, 0x0

    .line 13
    const/4 v6, 0x3

    .line 14
    if-ne v4, v6, :cond_0

    .line 15
    .line 16
    monitor-exit v3

    .line 17
    return-object v5

    .line 18
    :catchall_0
    move-exception v0

    .line 19
    goto/16 :goto_1e

    .line 20
    .line 21
    :cond_0
    iget v4, v0, Lg0/e;->b:I

    .line 22
    .line 23
    const/4 v7, 0x1

    .line 24
    const/4 v8, 0x0

    .line 25
    if-ne v4, v7, :cond_1

    .line 26
    .line 27
    move v4, v7

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    move v4, v8

    .line 30
    :goto_0
    monitor-exit v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    if-nez v3, :cond_2

    .line 36
    .line 37
    new-instance v3, Landroid/os/Bundle;

    .line 38
    .line 39
    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 40
    .line 41
    .line 42
    const-string v9, "accountName"

    .line 43
    .line 44
    invoke-virtual {v3, v9, v5}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    iget-object v9, v0, Lg0/e;->c:Ljava/lang/String;

    .line 48
    .line 49
    iget-object v10, v0, Lg0/e;->d:Ljava/lang/String;

    .line 50
    .line 51
    iget-object v11, v0, Lg0/e;->y:Ljava/lang/Long;

    .line 52
    .line 53
    invoke-virtual {v11}, Ljava/lang/Long;->longValue()J

    .line 54
    .line 55
    .line 56
    move-result-wide v11

    .line 57
    invoke-static {v3, v9, v10, v11, v12}, Lcom/google/android/gms/internal/play_billing/zzc;->zzc(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;J)Landroid/os/Bundle;

    .line 58
    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_2
    move-object v3, v5

    .line 62
    :goto_1
    sget-object v9, Lcom/google/android/gms/internal/play_billing/zzjd;->zza:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 63
    .line 64
    iget-object v10, v0, Lg0/e;->a:Ljava/lang/Object;

    .line 65
    .line 66
    monitor-enter v10

    .line 67
    :try_start_1
    iget-object v0, v0, Lg0/e;->i:Lcom/google/android/gms/internal/play_billing/zzap;

    .line 68
    .line 69
    monitor-exit v10
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 70
    if-nez v0, :cond_3

    .line 71
    .line 72
    iget-object v0, v2, Lg0/e0;->n:Lg0/e;

    .line 73
    .line 74
    invoke-virtual {v0, v8}, Lg0/e;->r(I)V

    .line 75
    .line 76
    .line 77
    iget v3, v2, Lg0/e0;->m:I

    .line 78
    .line 79
    sget-object v4, Lcom/google/android/gms/internal/play_billing/zzjd;->zzbc:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 80
    .line 81
    sget-object v6, Lg0/s0;->i:Lg0/h;

    .line 82
    .line 83
    invoke-virtual {v0, v3, v4, v6}, Lg0/e;->q(ILcom/google/android/gms/internal/play_billing/zzjd;Lg0/h;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v2, v6}, Lg0/e0;->c(Lg0/h;)V

    .line 87
    .line 88
    .line 89
    return-object v5

    .line 90
    :cond_3
    iget-object v10, v2, Lg0/e0;->n:Lg0/e;

    .line 91
    .line 92
    iget-object v11, v10, Lg0/e;->g:Landroid/content/Context;

    .line 93
    .line 94
    invoke-virtual {v11}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v11

    .line 98
    move v14, v6

    .line 99
    const/16 v13, 0x1b

    .line 100
    .line 101
    :goto_2
    if-lt v13, v6, :cond_6

    .line 102
    .line 103
    :try_start_2
    const-string v14, "BillingClient"

    .line 104
    .line 105
    new-instance v15, Ljava/lang/StringBuilder;

    .line 106
    .line 107
    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    .line 108
    .line 109
    .line 110
    const-string v7, "trying subs apiVersion: "

    .line 111
    .line 112
    invoke-virtual {v15, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    invoke-virtual {v15, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v7

    .line 122
    invoke-static {v14, v7}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    if-nez v3, :cond_4

    .line 126
    .line 127
    const-string v7, "subs"

    .line 128
    .line 129
    invoke-interface {v0, v13, v11, v7}, Lcom/google/android/gms/internal/play_billing/zzap;->zzb(ILjava/lang/String;Ljava/lang/String;)I

    .line 130
    .line 131
    .line 132
    move-result v7

    .line 133
    :goto_3
    move v14, v7

    .line 134
    goto :goto_4

    .line 135
    :catch_0
    move-exception v0

    .line 136
    goto/16 :goto_18

    .line 137
    .line 138
    :cond_4
    const-string v7, "subs"

    .line 139
    .line 140
    invoke-interface {v0, v13, v11, v7, v3}, Lcom/google/android/gms/internal/play_billing/zzap;->zzc(ILjava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)I

    .line 141
    .line 142
    .line 143
    move-result v7

    .line 144
    goto :goto_3

    .line 145
    :goto_4
    if-nez v14, :cond_5

    .line 146
    .line 147
    const-string v7, "BillingClient"

    .line 148
    .line 149
    new-instance v15, Ljava/lang/StringBuilder;

    .line 150
    .line 151
    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    .line 152
    .line 153
    .line 154
    const-string v12, "highestLevelSupportedForSubs: "

    .line 155
    .line 156
    invoke-virtual {v15, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 157
    .line 158
    .line 159
    invoke-virtual {v15, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 160
    .line 161
    .line 162
    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v12

    .line 166
    invoke-static {v7, v12}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    goto :goto_5

    .line 170
    :cond_5
    add-int/lit8 v13, v13, -0x1

    .line 171
    .line 172
    const/4 v7, 0x1

    .line 173
    goto :goto_2

    .line 174
    :cond_6
    move v13, v8

    .line 175
    :goto_5
    if-lt v13, v6, :cond_7

    .line 176
    .line 177
    const/4 v7, 0x1

    .line 178
    goto :goto_6

    .line 179
    :cond_7
    move v7, v8

    .line 180
    :goto_6
    iput-boolean v7, v10, Lg0/e;->k:Z

    .line 181
    .line 182
    if-ge v13, v6, :cond_8

    .line 183
    .line 184
    sget-object v9, Lcom/google/android/gms/internal/play_billing/zzjd;->zzi:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 185
    .line 186
    const-string v7, "BillingClient"

    .line 187
    .line 188
    const-string v12, "In-app billing API does not support subscription on this device."

    .line 189
    .line 190
    invoke-static {v7, v12}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    :cond_8
    const/16 v12, 0x1b

    .line 194
    .line 195
    :goto_7
    if-lt v12, v6, :cond_b

    .line 196
    .line 197
    const-string v7, "BillingClient"

    .line 198
    .line 199
    new-instance v13, Ljava/lang/StringBuilder;

    .line 200
    .line 201
    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    .line 202
    .line 203
    .line 204
    const-string v14, "trying inapp apiVersion: "

    .line 205
    .line 206
    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 207
    .line 208
    .line 209
    invoke-virtual {v13, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 210
    .line 211
    .line 212
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v13

    .line 216
    invoke-static {v7, v13}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    if-nez v3, :cond_9

    .line 220
    .line 221
    const-string v7, "inapp"

    .line 222
    .line 223
    invoke-interface {v0, v12, v11, v7}, Lcom/google/android/gms/internal/play_billing/zzap;->zzb(ILjava/lang/String;Ljava/lang/String;)I

    .line 224
    .line 225
    .line 226
    move-result v7

    .line 227
    :goto_8
    move v14, v7

    .line 228
    goto :goto_9

    .line 229
    :cond_9
    const-string v7, "inapp"

    .line 230
    .line 231
    invoke-interface {v0, v12, v11, v7, v3}, Lcom/google/android/gms/internal/play_billing/zzap;->zzc(ILjava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)I

    .line 232
    .line 233
    .line 234
    move-result v7

    .line 235
    goto :goto_8

    .line 236
    :goto_9
    if-nez v14, :cond_a

    .line 237
    .line 238
    iput v12, v10, Lg0/e;->l:I

    .line 239
    .line 240
    const-string v0, "BillingClient"

    .line 241
    .line 242
    new-instance v3, Ljava/lang/StringBuilder;

    .line 243
    .line 244
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 245
    .line 246
    .line 247
    const-string v7, "mHighestLevelSupportedForInApp: "

    .line 248
    .line 249
    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 250
    .line 251
    .line 252
    invoke-virtual {v3, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 253
    .line 254
    .line 255
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object v3

    .line 259
    invoke-static {v0, v3}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 260
    .line 261
    .line 262
    goto :goto_a

    .line 263
    :cond_a
    add-int/lit8 v12, v12, -0x1

    .line 264
    .line 265
    goto :goto_7

    .line 266
    :cond_b
    :goto_a
    iget v0, v10, Lg0/e;->l:I

    .line 267
    .line 268
    iput v0, v10, Lg0/e;->l:I

    .line 269
    .line 270
    const/16 v3, 0x15

    .line 271
    .line 272
    if-lt v0, v3, :cond_c

    .line 273
    .line 274
    const/4 v3, 0x1

    .line 275
    goto :goto_b

    .line 276
    :cond_c
    move v3, v8

    .line 277
    :goto_b
    iput-boolean v3, v10, Lg0/e;->u:Z

    .line 278
    .line 279
    const/16 v3, 0x14

    .line 280
    .line 281
    if-lt v0, v3, :cond_d

    .line 282
    .line 283
    const/4 v3, 0x1

    .line 284
    goto :goto_c

    .line 285
    :cond_d
    move v3, v8

    .line 286
    :goto_c
    iput-boolean v3, v10, Lg0/e;->t:Z

    .line 287
    .line 288
    const/16 v3, 0x13

    .line 289
    .line 290
    if-lt v0, v3, :cond_e

    .line 291
    .line 292
    const/4 v3, 0x1

    .line 293
    goto :goto_d

    .line 294
    :cond_e
    move v3, v8

    .line 295
    :goto_d
    iput-boolean v3, v10, Lg0/e;->s:Z

    .line 296
    .line 297
    const/16 v3, 0x11

    .line 298
    .line 299
    if-lt v0, v3, :cond_f

    .line 300
    .line 301
    const/4 v3, 0x1

    .line 302
    goto :goto_e

    .line 303
    :cond_f
    move v3, v8

    .line 304
    :goto_e
    iput-boolean v3, v10, Lg0/e;->r:Z

    .line 305
    .line 306
    const/16 v3, 0x10

    .line 307
    .line 308
    if-lt v0, v3, :cond_10

    .line 309
    .line 310
    const/4 v3, 0x1

    .line 311
    goto :goto_f

    .line 312
    :cond_10
    move v3, v8

    .line 313
    :goto_f
    iput-boolean v3, v10, Lg0/e;->q:Z

    .line 314
    .line 315
    const/16 v3, 0xf

    .line 316
    .line 317
    if-lt v0, v3, :cond_11

    .line 318
    .line 319
    const/4 v3, 0x1

    .line 320
    goto :goto_10

    .line 321
    :cond_11
    move v3, v8

    .line 322
    :goto_10
    iput-boolean v3, v10, Lg0/e;->p:Z

    .line 323
    .line 324
    const/16 v3, 0xe

    .line 325
    .line 326
    if-lt v0, v3, :cond_12

    .line 327
    .line 328
    const/4 v3, 0x1

    .line 329
    goto :goto_11

    .line 330
    :cond_12
    move v3, v8

    .line 331
    :goto_11
    iput-boolean v3, v10, Lg0/e;->o:Z

    .line 332
    .line 333
    const/16 v3, 0x9

    .line 334
    .line 335
    if-lt v0, v3, :cond_13

    .line 336
    .line 337
    const/4 v3, 0x1

    .line 338
    goto :goto_12

    .line 339
    :cond_13
    move v3, v8

    .line 340
    :goto_12
    iput-boolean v3, v10, Lg0/e;->n:Z

    .line 341
    .line 342
    const/4 v3, 0x6

    .line 343
    if-lt v0, v3, :cond_14

    .line 344
    .line 345
    const/4 v7, 0x1

    .line 346
    goto :goto_13

    .line 347
    :cond_14
    move v7, v8

    .line 348
    :goto_13
    iput-boolean v7, v10, Lg0/e;->m:Z

    .line 349
    .line 350
    if-ge v0, v6, :cond_15

    .line 351
    .line 352
    sget-object v9, Lcom/google/android/gms/internal/play_billing/zzjd;->zzJ:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 353
    .line 354
    const-string v0, "BillingClient"

    .line 355
    .line 356
    const-string v6, "In-app billing API version 3 is not supported on this device."

    .line 357
    .line 358
    invoke-static {v0, v6}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;)V

    .line 359
    .line 360
    .line 361
    :cond_15
    invoke-static {v10, v14}, Lg0/e;->j(Lg0/e;I)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 362
    .line 363
    .line 364
    if-eqz v14, :cond_16

    .line 365
    .line 366
    sget-object v0, Lg0/s0;->b:Lg0/h;

    .line 367
    .line 368
    invoke-virtual {v2, v0, v9, v5, v4}, Lg0/e0;->b(Lg0/h;Lcom/google/android/gms/internal/play_billing/zzjd;Ljava/lang/String;Z)V

    .line 369
    .line 370
    .line 371
    invoke-virtual {v2, v0}, Lg0/e0;->c(Lg0/h;)V

    .line 372
    .line 373
    .line 374
    return-object v5

    .line 375
    :cond_16
    :try_start_3
    invoke-virtual {v2, v4}, Lg0/e0;->a(Z)Ljava/lang/Long;

    .line 376
    .line 377
    .line 378
    move-result-object v0

    .line 379
    if-eqz v4, :cond_19

    .line 380
    .line 381
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzja;->zza()Lcom/google/android/gms/internal/play_billing/zziy;

    .line 382
    .line 383
    .line 384
    move-result-object v4

    .line 385
    invoke-virtual {v4, v3}, Lcom/google/android/gms/internal/play_billing/zziy;->zze(I)Lcom/google/android/gms/internal/play_billing/zziy;

    .line 386
    .line 387
    .line 388
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzku;->zza()Lcom/google/android/gms/internal/play_billing/zzks;

    .line 389
    .line 390
    .line 391
    move-result-object v3

    .line 392
    iget v6, v2, Lg0/e0;->m:I

    .line 393
    .line 394
    if-lez v6, :cond_17

    .line 395
    .line 396
    const/4 v7, 0x1

    .line 397
    goto :goto_14

    .line 398
    :cond_17
    move v7, v8

    .line 399
    :goto_14
    invoke-virtual {v3, v7}, Lcom/google/android/gms/internal/play_billing/zzks;->zza(Z)Lcom/google/android/gms/internal/play_billing/zzks;

    .line 400
    .line 401
    .line 402
    invoke-virtual {v3, v6}, Lcom/google/android/gms/internal/play_billing/zzks;->zzb(I)Lcom/google/android/gms/internal/play_billing/zzks;

    .line 403
    .line 404
    .line 405
    invoke-virtual {v3, v8}, Lcom/google/android/gms/internal/play_billing/zzks;->zzd(I)Lcom/google/android/gms/internal/play_billing/zzks;

    .line 406
    .line 407
    .line 408
    if-eqz v0, :cond_18

    .line 409
    .line 410
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 411
    .line 412
    .line 413
    move-result-wide v6

    .line 414
    invoke-virtual {v3, v6, v7}, Lcom/google/android/gms/internal/play_billing/zzks;->zzc(J)Lcom/google/android/gms/internal/play_billing/zzks;

    .line 415
    .line 416
    .line 417
    goto :goto_15

    .line 418
    :catchall_1
    move-exception v0

    .line 419
    goto :goto_16

    .line 420
    :cond_18
    :goto_15
    iget-object v0, v2, Lg0/e0;->n:Lg0/e;

    .line 421
    .line 422
    invoke-virtual {v4, v3}, Lcom/google/android/gms/internal/play_billing/zziy;->zzd(Lcom/google/android/gms/internal/play_billing/zzks;)Lcom/google/android/gms/internal/play_billing/zziy;

    .line 423
    .line 424
    .line 425
    invoke-virtual {v4}, Lcom/google/android/gms/internal/play_billing/zzfq;->zzi()Lcom/google/android/gms/internal/play_billing/zzfu;

    .line 426
    .line 427
    .line 428
    move-result-object v3

    .line 429
    check-cast v3, Lcom/google/android/gms/internal/play_billing/zzja;

    .line 430
    .line 431
    invoke-virtual {v0, v3}, Lg0/e;->p(Lcom/google/android/gms/internal/play_billing/zzja;)V

    .line 432
    .line 433
    .line 434
    goto :goto_17

    .line 435
    :cond_19
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzkn;->zza()Lcom/google/android/gms/internal/play_billing/zzkl;

    .line 436
    .line 437
    .line 438
    move-result-object v3

    .line 439
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzjf;->zza()Lcom/google/android/gms/internal/play_billing/zzjb;

    .line 440
    .line 441
    .line 442
    move-result-object v4

    .line 443
    invoke-virtual {v4, v8}, Lcom/google/android/gms/internal/play_billing/zzjb;->zzp(I)Lcom/google/android/gms/internal/play_billing/zzjb;

    .line 444
    .line 445
    .line 446
    invoke-virtual {v4, v8}, Lcom/google/android/gms/internal/play_billing/zzjb;->zzc(I)Lcom/google/android/gms/internal/play_billing/zzjb;

    .line 447
    .line 448
    .line 449
    invoke-virtual {v3, v4}, Lcom/google/android/gms/internal/play_billing/zzkl;->zza(Lcom/google/android/gms/internal/play_billing/zzjb;)Lcom/google/android/gms/internal/play_billing/zzkl;

    .line 450
    .line 451
    .line 452
    if-eqz v0, :cond_1a

    .line 453
    .line 454
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 455
    .line 456
    .line 457
    move-result-wide v6

    .line 458
    invoke-virtual {v3, v6, v7}, Lcom/google/android/gms/internal/play_billing/zzkl;->zzb(J)Lcom/google/android/gms/internal/play_billing/zzkl;

    .line 459
    .line 460
    .line 461
    :cond_1a
    iget-object v0, v2, Lg0/e0;->n:Lg0/e;

    .line 462
    .line 463
    iget-object v0, v0, Lg0/e;->h:Ld0/c;

    .line 464
    .line 465
    invoke-virtual {v3}, Lcom/google/android/gms/internal/play_billing/zzfq;->zzi()Lcom/google/android/gms/internal/play_billing/zzfu;

    .line 466
    .line 467
    .line 468
    move-result-object v3

    .line 469
    check-cast v3, Lcom/google/android/gms/internal/play_billing/zzkn;

    .line 470
    .line 471
    invoke-virtual {v0, v3}, Ld0/c;->v(Lcom/google/android/gms/internal/play_billing/zzkn;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 472
    .line 473
    .line 474
    goto :goto_17

    .line 475
    :goto_16
    const-string v3, "BillingClient"

    .line 476
    .line 477
    const-string v4, "Unable to log."

    .line 478
    .line 479
    invoke-static {v3, v4, v0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzp(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 480
    .line 481
    .line 482
    :goto_17
    sget-object v0, Lg0/s0;->h:Lg0/h;

    .line 483
    .line 484
    invoke-virtual {v2, v0}, Lg0/e0;->c(Lg0/h;)V

    .line 485
    .line 486
    .line 487
    goto :goto_1d

    .line 488
    :goto_18
    const-string v3, "BillingClient"

    .line 489
    .line 490
    const-string v6, "Exception while checking if billing is supported; try to reconnect"

    .line 491
    .line 492
    invoke-static {v3, v6, v0}, Lcom/google/android/gms/internal/play_billing/zzc;->zzp(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 493
    .line 494
    .line 495
    instance-of v3, v0, Landroid/os/DeadObjectException;

    .line 496
    .line 497
    if-eqz v3, :cond_1b

    .line 498
    .line 499
    sget-object v6, Lcom/google/android/gms/internal/play_billing/zzjd;->zzaM:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 500
    .line 501
    goto :goto_19

    .line 502
    :cond_1b
    instance-of v6, v0, Landroid/os/RemoteException;

    .line 503
    .line 504
    if-eqz v6, :cond_1c

    .line 505
    .line 506
    sget-object v6, Lcom/google/android/gms/internal/play_billing/zzjd;->zzaL:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 507
    .line 508
    goto :goto_19

    .line 509
    :cond_1c
    instance-of v6, v0, Ljava/lang/SecurityException;

    .line 510
    .line 511
    if-eqz v6, :cond_1d

    .line 512
    .line 513
    sget-object v6, Lcom/google/android/gms/internal/play_billing/zzjd;->zzaN:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 514
    .line 515
    goto :goto_19

    .line 516
    :cond_1d
    sget-object v6, Lcom/google/android/gms/internal/play_billing/zzjd;->zzP:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 517
    .line 518
    :goto_19
    sget-object v7, Lcom/google/android/gms/internal/play_billing/zzjd;->zzP:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 519
    .line 520
    invoke-virtual {v6, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 521
    .line 522
    .line 523
    move-result v7

    .line 524
    if-eqz v7, :cond_1e

    .line 525
    .line 526
    invoke-static {v0}, Lg0/q0;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 527
    .line 528
    .line 529
    move-result-object v0

    .line 530
    goto :goto_1a

    .line 531
    :cond_1e
    move-object v0, v5

    .line 532
    :goto_1a
    iget-object v7, v2, Lg0/e0;->n:Lg0/e;

    .line 533
    .line 534
    invoke-virtual {v7, v8}, Lg0/e;->r(I)V

    .line 535
    .line 536
    .line 537
    if-eqz v3, :cond_1f

    .line 538
    .line 539
    sget-object v7, Lg0/s0;->i:Lg0/h;

    .line 540
    .line 541
    goto :goto_1b

    .line 542
    :cond_1f
    sget-object v7, Lg0/s0;->g:Lg0/h;

    .line 543
    .line 544
    :goto_1b
    invoke-virtual {v2, v7, v6, v0, v4}, Lg0/e0;->b(Lg0/h;Lcom/google/android/gms/internal/play_billing/zzjd;Ljava/lang/String;Z)V

    .line 545
    .line 546
    .line 547
    if-eqz v3, :cond_20

    .line 548
    .line 549
    sget-object v0, Lg0/s0;->i:Lg0/h;

    .line 550
    .line 551
    goto :goto_1c

    .line 552
    :cond_20
    sget-object v0, Lg0/s0;->g:Lg0/h;

    .line 553
    .line 554
    :goto_1c
    invoke-virtual {v2, v0}, Lg0/e0;->c(Lg0/h;)V

    .line 555
    .line 556
    .line 557
    :goto_1d
    return-object v5

    .line 558
    :catchall_2
    move-exception v0

    .line 559
    :try_start_4
    monitor-exit v10
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 560
    throw v0

    .line 561
    :goto_1e
    :try_start_5
    monitor-exit v3
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 562
    throw v0
.end method
