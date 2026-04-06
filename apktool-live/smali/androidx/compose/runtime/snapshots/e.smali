.class public final synthetic Landroidx/compose/runtime/snapshots/e;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/e;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Landroidx/compose/runtime/snapshots/e;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Landroidx/compose/runtime/snapshots/e;->k:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Landroidx/compose/runtime/snapshots/e;->j:I

    .line 4
    .line 5
    packed-switch v1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object v1, v0, Landroidx/compose/runtime/snapshots/e;->k:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v1, Lia/s;

    .line 11
    .line 12
    move-object/from16 v2, p1

    .line 13
    .line 14
    check-cast v2, Ljava/lang/Integer;

    .line 15
    .line 16
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    move-object/from16 v3, p2

    .line 21
    .line 22
    check-cast v3, Li9/h;

    .line 23
    .line 24
    invoke-interface {v3}, Li9/h;->getKey()Li9/i;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    iget-object v1, v1, Lia/s;->k:Li9/j;

    .line 29
    .line 30
    invoke-interface {v1, v4}, Li9/j;->get(Li9/i;)Li9/h;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    sget-object v5, Lea/h1;->j:Lea/h1;

    .line 35
    .line 36
    if-eq v4, v5, :cond_1

    .line 37
    .line 38
    if-eq v3, v1, :cond_0

    .line 39
    .line 40
    const/high16 v2, -0x80000000

    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_1
    check-cast v1, Lea/i1;

    .line 47
    .line 48
    check-cast v3, Lea/i1;

    .line 49
    .line 50
    :goto_0
    const/4 v4, 0x0

    .line 51
    if-nez v3, :cond_2

    .line 52
    .line 53
    move-object v3, v4

    .line 54
    goto :goto_1

    .line 55
    :cond_2
    if-ne v3, v1, :cond_3

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_3
    instance-of v5, v3, Lja/u;

    .line 59
    .line 60
    if-nez v5, :cond_5

    .line 61
    .line 62
    :goto_1
    if-ne v3, v1, :cond_4

    .line 63
    .line 64
    if-nez v1, :cond_0

    .line 65
    .line 66
    :goto_2
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    return-object v1

    .line 71
    :cond_4
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 72
    .line 73
    new-instance v4, Ljava/lang/StringBuilder;

    .line 74
    .line 75
    const-string v5, "Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of "

    .line 76
    .line 77
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    const-string v3, ", expected child of "

    .line 84
    .line 85
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    const-string v1, ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use \'channelFlow\' builder instead of \'flow\'"

    .line 92
    .line 93
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    invoke-direct {v2, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    throw v2

    .line 108
    :cond_5
    check-cast v3, Lja/u;

    .line 109
    .line 110
    sget-object v5, Lea/n1;->k:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 111
    .line 112
    invoke-virtual {v5, v3}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v3

    .line 116
    check-cast v3, Lea/o;

    .line 117
    .line 118
    if-eqz v3, :cond_6

    .line 119
    .line 120
    invoke-interface {v3}, Lea/o;->getParent()Lea/i1;

    .line 121
    .line 122
    .line 123
    move-result-object v3

    .line 124
    goto :goto_0

    .line 125
    :cond_6
    move-object v3, v4

    .line 126
    goto :goto_0

    .line 127
    :pswitch_0
    iget-object v1, v0, Landroidx/compose/runtime/snapshots/e;->k:Ljava/lang/Object;

    .line 128
    .line 129
    check-cast v1, Ljava/util/List;

    .line 130
    .line 131
    move-object/from16 v4, p1

    .line 132
    .line 133
    check-cast v4, Ljava/lang/CharSequence;

    .line 134
    .line 135
    move-object/from16 v2, p2

    .line 136
    .line 137
    check-cast v2, Ljava/lang/Integer;

    .line 138
    .line 139
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 140
    .line 141
    .line 142
    move-result v2

    .line 143
    const-string v3, "$this$DelimitedRangesSequence"

    .line 144
    .line 145
    invoke-static {v4, v3}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 149
    .line 150
    .line 151
    move-result v3

    .line 152
    const/4 v5, 0x1

    .line 153
    const/4 v6, 0x0

    .line 154
    const/4 v8, 0x0

    .line 155
    if-ne v3, v5, :cond_9

    .line 156
    .line 157
    invoke-static {v1}, Le9/m0;->N(Ljava/util/List;)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    check-cast v1, Ljava/lang/String;

    .line 162
    .line 163
    const/4 v3, 0x4

    .line 164
    invoke-static {v4, v1, v2, v6, v3}, Lba/a0;->A(Ljava/lang/CharSequence;Ljava/lang/String;IZI)I

    .line 165
    .line 166
    .line 167
    move-result v2

    .line 168
    if-gez v2, :cond_8

    .line 169
    .line 170
    :cond_7
    move-object v3, v8

    .line 171
    goto/16 :goto_8

    .line 172
    .line 173
    :cond_8
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 174
    .line 175
    .line 176
    move-result-object v2

    .line 177
    new-instance v3, Ld9/q;

    .line 178
    .line 179
    invoke-direct {v3, v2, v1}, Ld9/q;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 180
    .line 181
    .line 182
    goto/16 :goto_8

    .line 183
    .line 184
    :cond_9
    new-instance v3, Ly9/f;

    .line 185
    .line 186
    if-gez v2, :cond_a

    .line 187
    .line 188
    move v2, v6

    .line 189
    :cond_a
    invoke-interface {v4}, Ljava/lang/CharSequence;->length()I

    .line 190
    .line 191
    .line 192
    move-result v5

    .line 193
    invoke-direct {v3, v2, v5}, Ly9/f;-><init>(II)V

    .line 194
    .line 195
    .line 196
    instance-of v2, v4, Ljava/lang/String;

    .line 197
    .line 198
    const/4 v7, 0x0

    .line 199
    iget v15, v3, Ly9/d;->l:I

    .line 200
    .line 201
    iget v5, v3, Ly9/d;->k:I

    .line 202
    .line 203
    iget v3, v3, Ly9/d;->j:I

    .line 204
    .line 205
    if-eqz v2, :cond_10

    .line 206
    .line 207
    if-lez v15, :cond_b

    .line 208
    .line 209
    if-le v3, v5, :cond_c

    .line 210
    .line 211
    :cond_b
    if-gez v15, :cond_7

    .line 212
    .line 213
    if-gt v5, v3, :cond_7

    .line 214
    .line 215
    :cond_c
    move v13, v3

    .line 216
    :goto_3
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 217
    .line 218
    .line 219
    move-result-object v2

    .line 220
    :cond_d
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 221
    .line 222
    .line 223
    move-result v3

    .line 224
    if-eqz v3, :cond_e

    .line 225
    .line 226
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object v3

    .line 230
    move-object v9, v3

    .line 231
    check-cast v9, Ljava/lang/String;

    .line 232
    .line 233
    move-object v12, v4

    .line 234
    check-cast v12, Ljava/lang/String;

    .line 235
    .line 236
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    .line 237
    .line 238
    .line 239
    move-result v14

    .line 240
    const/4 v10, 0x0

    .line 241
    move v11, v7

    .line 242
    invoke-static/range {v9 .. v14}, Lba/y;->n(Ljava/lang/String;IZLjava/lang/String;II)Z

    .line 243
    .line 244
    .line 245
    move-result v6

    .line 246
    if-eqz v6, :cond_d

    .line 247
    .line 248
    goto :goto_4

    .line 249
    :cond_e
    move-object v3, v8

    .line 250
    :goto_4
    check-cast v3, Ljava/lang/String;

    .line 251
    .line 252
    if-eqz v3, :cond_f

    .line 253
    .line 254
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 255
    .line 256
    .line 257
    move-result-object v1

    .line 258
    new-instance v2, Ld9/q;

    .line 259
    .line 260
    invoke-direct {v2, v1, v3}, Ld9/q;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 261
    .line 262
    .line 263
    move-object v3, v2

    .line 264
    goto :goto_8

    .line 265
    :cond_f
    if-eq v13, v5, :cond_7

    .line 266
    .line 267
    add-int/2addr v13, v15

    .line 268
    goto :goto_3

    .line 269
    :cond_10
    if-lez v15, :cond_11

    .line 270
    .line 271
    if-le v3, v5, :cond_12

    .line 272
    .line 273
    :cond_11
    if-gez v15, :cond_7

    .line 274
    .line 275
    if-gt v5, v3, :cond_7

    .line 276
    .line 277
    :cond_12
    :goto_5
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 278
    .line 279
    .line 280
    move-result-object v9

    .line 281
    :goto_6
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 282
    .line 283
    .line 284
    move-result v2

    .line 285
    if-eqz v2, :cond_14

    .line 286
    .line 287
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 288
    .line 289
    .line 290
    move-result-object v10

    .line 291
    move-object v2, v10

    .line 292
    check-cast v2, Ljava/lang/String;

    .line 293
    .line 294
    move v6, v5

    .line 295
    move v5, v3

    .line 296
    const/4 v3, 0x0

    .line 297
    move v11, v6

    .line 298
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 299
    .line 300
    .line 301
    move-result v6

    .line 302
    invoke-static/range {v2 .. v7}, Lba/a0;->G(Ljava/lang/CharSequence;ILjava/lang/CharSequence;IIZ)Z

    .line 303
    .line 304
    .line 305
    move-result v2

    .line 306
    if-eqz v2, :cond_13

    .line 307
    .line 308
    goto :goto_7

    .line 309
    :cond_13
    move v3, v5

    .line 310
    move v5, v11

    .line 311
    goto :goto_6

    .line 312
    :cond_14
    move v11, v5

    .line 313
    move v5, v3

    .line 314
    move-object v10, v8

    .line 315
    :goto_7
    check-cast v10, Ljava/lang/String;

    .line 316
    .line 317
    if-eqz v10, :cond_15

    .line 318
    .line 319
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 320
    .line 321
    .line 322
    move-result-object v1

    .line 323
    new-instance v3, Ld9/q;

    .line 324
    .line 325
    invoke-direct {v3, v1, v10}, Ld9/q;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 326
    .line 327
    .line 328
    goto :goto_8

    .line 329
    :cond_15
    if-eq v5, v11, :cond_7

    .line 330
    .line 331
    add-int v3, v5, v15

    .line 332
    .line 333
    move v5, v11

    .line 334
    goto :goto_5

    .line 335
    :goto_8
    if-eqz v3, :cond_16

    .line 336
    .line 337
    iget-object v1, v3, Ld9/q;->j:Ljava/lang/Object;

    .line 338
    .line 339
    iget-object v2, v3, Ld9/q;->k:Ljava/lang/Object;

    .line 340
    .line 341
    check-cast v2, Ljava/lang/String;

    .line 342
    .line 343
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 344
    .line 345
    .line 346
    move-result v2

    .line 347
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 348
    .line 349
    .line 350
    move-result-object v2

    .line 351
    new-instance v8, Ld9/q;

    .line 352
    .line 353
    invoke-direct {v8, v1, v2}, Ld9/q;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 354
    .line 355
    .line 356
    :cond_16
    return-object v8

    .line 357
    :pswitch_1
    iget-object v1, v0, Landroidx/compose/runtime/snapshots/e;->k:Ljava/lang/Object;

    .line 358
    .line 359
    check-cast v1, [C

    .line 360
    .line 361
    move-object/from16 v2, p1

    .line 362
    .line 363
    check-cast v2, Ljava/lang/CharSequence;

    .line 364
    .line 365
    move-object/from16 v3, p2

    .line 366
    .line 367
    check-cast v3, Ljava/lang/Integer;

    .line 368
    .line 369
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 370
    .line 371
    .line 372
    move-result v3

    .line 373
    const-string v4, "$this$DelimitedRangesSequence"

    .line 374
    .line 375
    invoke-static {v2, v4}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 376
    .line 377
    .line 378
    const/4 v4, 0x0

    .line 379
    invoke-static {v2, v1, v3, v4}, Lba/a0;->B(Ljava/lang/CharSequence;[CIZ)I

    .line 380
    .line 381
    .line 382
    move-result v1

    .line 383
    if-gez v1, :cond_17

    .line 384
    .line 385
    const/4 v1, 0x0

    .line 386
    goto :goto_9

    .line 387
    :cond_17
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 388
    .line 389
    .line 390
    move-result-object v1

    .line 391
    const/4 v2, 0x1

    .line 392
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 393
    .line 394
    .line 395
    move-result-object v2

    .line 396
    new-instance v3, Ld9/q;

    .line 397
    .line 398
    invoke-direct {v3, v1, v2}, Ld9/q;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 399
    .line 400
    .line 401
    move-object v1, v3

    .line 402
    :goto_9
    return-object v1

    .line 403
    :pswitch_2
    iget-object v1, v0, Landroidx/compose/runtime/snapshots/e;->k:Ljava/lang/Object;

    .line 404
    .line 405
    check-cast v1, Landroidx/compose/ui/text/TextInclusionStrategy;

    .line 406
    .line 407
    move-object/from16 v2, p1

    .line 408
    .line 409
    check-cast v2, Landroid/graphics/RectF;

    .line 410
    .line 411
    move-object/from16 v3, p2

    .line 412
    .line 413
    check-cast v3, Landroid/graphics/RectF;

    .line 414
    .line 415
    invoke-static {v1, v2, v3}, Landroidx/compose/ui/text/AndroidParagraph;->a(Landroidx/compose/ui/text/TextInclusionStrategy;Landroid/graphics/RectF;Landroid/graphics/RectF;)Z

    .line 416
    .line 417
    .line 418
    move-result v1

    .line 419
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 420
    .line 421
    .line 422
    move-result-object v1

    .line 423
    return-object v1

    .line 424
    :pswitch_3
    iget-object v1, v0, Landroidx/compose/runtime/snapshots/e;->k:Ljava/lang/Object;

    .line 425
    .line 426
    check-cast v1, Landroidx/compose/runtime/snapshots/SnapshotStateObserver;

    .line 427
    .line 428
    move-object/from16 v2, p1

    .line 429
    .line 430
    check-cast v2, Ljava/util/Set;

    .line 431
    .line 432
    move-object/from16 v3, p2

    .line 433
    .line 434
    check-cast v3, Landroidx/compose/runtime/snapshots/Snapshot;

    .line 435
    .line 436
    invoke-static {v1, v2, v3}, Landroidx/compose/runtime/snapshots/SnapshotStateObserver;->a(Landroidx/compose/runtime/snapshots/SnapshotStateObserver;Ljava/util/Set;Landroidx/compose/runtime/snapshots/Snapshot;)Ld9/r0;

    .line 437
    .line 438
    .line 439
    move-result-object v1

    .line 440
    return-object v1

    .line 441
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
