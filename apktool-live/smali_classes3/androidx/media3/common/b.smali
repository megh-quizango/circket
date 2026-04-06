.class public final synthetic Landroidx/media3/common/b;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lo3/l;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Landroidx/media3/common/b;->a:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    iget v0, p0, Landroidx/media3/common/b;->a:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast p1, Ljava/util/Collection;

    .line 9
    .line 10
    sget v0, Lp3/g1;->m:I

    .line 11
    .line 12
    instance-of v0, p1, Lp3/g1;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    check-cast p1, Lp3/g1;

    .line 17
    .line 18
    goto/16 :goto_5

    .line 19
    .line 20
    :cond_0
    new-instance v0, Lp3/e1;

    .line 21
    .line 22
    instance-of v3, p1, Lp3/d2;

    .line 23
    .line 24
    if-eqz v3, :cond_1

    .line 25
    .line 26
    move-object v4, p1

    .line 27
    check-cast v4, Lp3/d2;

    .line 28
    .line 29
    check-cast v4, Lp3/q2;

    .line 30
    .line 31
    invoke-virtual {v4}, Lp3/q2;->h()Lp3/i1;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    check-cast v4, Lp3/f1;

    .line 36
    .line 37
    invoke-virtual {v4}, Lp3/f1;->size()I

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    const/16 v4, 0xb

    .line 43
    .line 44
    :goto_0
    invoke-direct {v0, v4}, Lp3/e1;-><init>(I)V

    .line 45
    .line 46
    .line 47
    iget-object v4, v0, Lp3/e1;->a:Lp3/g2;

    .line 48
    .line 49
    invoke-static {v4}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    if-eqz v3, :cond_6

    .line 53
    .line 54
    check-cast p1, Lp3/d2;

    .line 55
    .line 56
    instance-of v3, p1, Lp3/q2;

    .line 57
    .line 58
    if-eqz v3, :cond_2

    .line 59
    .line 60
    move-object v3, p1

    .line 61
    check-cast v3, Lp3/q2;

    .line 62
    .line 63
    iget-object v3, v3, Lp3/q2;->n:Lp3/g2;

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_2
    const/4 v3, 0x0

    .line 67
    :goto_1
    if-eqz v3, :cond_5

    .line 68
    .line 69
    iget-object p1, v0, Lp3/e1;->a:Lp3/g2;

    .line 70
    .line 71
    iget v4, p1, Lp3/g2;->c:I

    .line 72
    .line 73
    iget v5, v3, Lp3/g2;->c:I

    .line 74
    .line 75
    invoke-static {v4, v5}, Ljava/lang/Math;->max(II)I

    .line 76
    .line 77
    .line 78
    move-result v4

    .line 79
    invoke-virtual {p1, v4}, Lp3/g2;->a(I)V

    .line 80
    .line 81
    .line 82
    iget p1, v3, Lp3/g2;->c:I

    .line 83
    .line 84
    const/4 v4, -0x1

    .line 85
    if-nez p1, :cond_4

    .line 86
    .line 87
    :cond_3
    move v1, v4

    .line 88
    :cond_4
    :goto_2
    if-ltz v1, :cond_7

    .line 89
    .line 90
    iget p1, v3, Lp3/g2;->c:I

    .line 91
    .line 92
    invoke-static {v1, p1}, Lcom/bumptech/glide/d;->t(II)V

    .line 93
    .line 94
    .line 95
    iget-object p1, v3, Lp3/g2;->a:[Ljava/lang/Object;

    .line 96
    .line 97
    aget-object p1, p1, v1

    .line 98
    .line 99
    iget v5, v3, Lp3/g2;->c:I

    .line 100
    .line 101
    invoke-static {v1, v5}, Lcom/bumptech/glide/d;->t(II)V

    .line 102
    .line 103
    .line 104
    iget-object v5, v3, Lp3/g2;->b:[I

    .line 105
    .line 106
    aget v5, v5, v1

    .line 107
    .line 108
    invoke-virtual {v0, v5, p1}, Lp3/e1;->c(ILjava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    add-int/lit8 v1, v1, 0x1

    .line 112
    .line 113
    iget p1, v3, Lp3/g2;->c:I

    .line 114
    .line 115
    if-ge v1, p1, :cond_3

    .line 116
    .line 117
    goto :goto_2

    .line 118
    :cond_5
    check-cast p1, Lp3/g1;

    .line 119
    .line 120
    invoke-virtual {p1}, Lp3/g1;->i()Lp3/i1;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    iget-object v3, v0, Lp3/e1;->a:Lp3/g2;

    .line 125
    .line 126
    iget v4, v3, Lp3/g2;->c:I

    .line 127
    .line 128
    invoke-interface {v1}, Ljava/util/Set;->size()I

    .line 129
    .line 130
    .line 131
    move-result v1

    .line 132
    invoke-static {v4, v1}, Ljava/lang/Math;->max(II)I

    .line 133
    .line 134
    .line 135
    move-result v1

    .line 136
    invoke-virtual {v3, v1}, Lp3/g2;->a(I)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {p1}, Lp3/g1;->i()Lp3/i1;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 148
    .line 149
    .line 150
    move-result v1

    .line 151
    if-eqz v1, :cond_7

    .line 152
    .line 153
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    check-cast v1, Lp3/f2;

    .line 158
    .line 159
    iget-object v3, v1, Lp3/f2;->a:Ljava/lang/Object;

    .line 160
    .line 161
    invoke-virtual {v1}, Lp3/f2;->a()I

    .line 162
    .line 163
    .line 164
    move-result v1

    .line 165
    invoke-virtual {v0, v1, v3}, Lp3/e1;->c(ILjava/lang/Object;)V

    .line 166
    .line 167
    .line 168
    goto :goto_3

    .line 169
    :cond_6
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    :goto_4
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 174
    .line 175
    .line 176
    move-result v1

    .line 177
    if-eqz v1, :cond_7

    .line 178
    .line 179
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v1

    .line 183
    invoke-virtual {v0, v1}, Lp3/e1;->a(Ljava/lang/Object;)Lp3/m0;

    .line 184
    .line 185
    .line 186
    goto :goto_4

    .line 187
    :cond_7
    iget-object p1, v0, Lp3/e1;->a:Lp3/g2;

    .line 188
    .line 189
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    iget-object p1, v0, Lp3/e1;->a:Lp3/g2;

    .line 193
    .line 194
    iget p1, p1, Lp3/g2;->c:I

    .line 195
    .line 196
    if-nez p1, :cond_8

    .line 197
    .line 198
    sget-object p1, Lp3/q2;->q:Lp3/q2;

    .line 199
    .line 200
    goto :goto_5

    .line 201
    :cond_8
    iput-boolean v2, v0, Lp3/e1;->b:Z

    .line 202
    .line 203
    new-instance p1, Lp3/q2;

    .line 204
    .line 205
    iget-object v0, v0, Lp3/e1;->a:Lp3/g2;

    .line 206
    .line 207
    invoke-direct {p1, v0}, Lp3/q2;-><init>(Lp3/g2;)V

    .line 208
    .line 209
    .line 210
    :goto_5
    return-object p1

    .line 211
    :pswitch_0
    check-cast p1, Ljava/lang/String;

    .line 212
    .line 213
    sget-object v0, Ls3/a;->g:Lo3/b;

    .line 214
    .line 215
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 216
    .line 217
    .line 218
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 219
    .line 220
    .line 221
    move-result v3

    .line 222
    sub-int/2addr v3, v2

    .line 223
    :goto_6
    if-ltz v3, :cond_a

    .line 224
    .line 225
    invoke-virtual {p1, v3}, Ljava/lang/String;->charAt(I)C

    .line 226
    .line 227
    .line 228
    move-result v4

    .line 229
    invoke-virtual {v0, v4}, Lo3/b;->c(C)Z

    .line 230
    .line 231
    .line 232
    move-result v4

    .line 233
    if-nez v4, :cond_9

    .line 234
    .line 235
    move v2, v1

    .line 236
    goto :goto_7

    .line 237
    :cond_9
    add-int/lit8 v3, v3, -0x1

    .line 238
    .line 239
    goto :goto_6

    .line 240
    :cond_a
    :goto_7
    if-eqz v2, :cond_b

    .line 241
    .line 242
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 243
    .line 244
    .line 245
    move-result v0

    .line 246
    if-nez v0, :cond_b

    .line 247
    .line 248
    goto :goto_9

    .line 249
    :cond_b
    new-instance v0, Ljava/lang/StringBuilder;

    .line 250
    .line 251
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 252
    .line 253
    .line 254
    move-result v2

    .line 255
    add-int/lit8 v2, v2, 0x10

    .line 256
    .line 257
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 258
    .line 259
    .line 260
    const/16 v2, 0x22

    .line 261
    .line 262
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 263
    .line 264
    .line 265
    :goto_8
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 266
    .line 267
    .line 268
    move-result v3

    .line 269
    if-ge v1, v3, :cond_e

    .line 270
    .line 271
    invoke-virtual {p1, v1}, Ljava/lang/String;->charAt(I)C

    .line 272
    .line 273
    .line 274
    move-result v3

    .line 275
    const/16 v4, 0xd

    .line 276
    .line 277
    const/16 v5, 0x5c

    .line 278
    .line 279
    if-eq v3, v4, :cond_c

    .line 280
    .line 281
    if-eq v3, v5, :cond_c

    .line 282
    .line 283
    if-ne v3, v2, :cond_d

    .line 284
    .line 285
    :cond_c
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 286
    .line 287
    .line 288
    :cond_d
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 289
    .line 290
    .line 291
    add-int/lit8 v1, v1, 0x1

    .line 292
    .line 293
    goto :goto_8

    .line 294
    :cond_e
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 295
    .line 296
    .line 297
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 298
    .line 299
    .line 300
    move-result-object p1

    .line 301
    :goto_9
    return-object p1

    .line 302
    :pswitch_1
    check-cast p1, Landroidx/media3/extractor/mp4/Track;

    .line 303
    .line 304
    invoke-static {p1}, Landroidx/media3/extractor/mp4/Mp4Extractor;->a(Landroidx/media3/extractor/mp4/Track;)Landroidx/media3/extractor/mp4/Track;

    .line 305
    .line 306
    .line 307
    move-result-object p1

    .line 308
    return-object p1

    .line 309
    :pswitch_2
    check-cast p1, Landroidx/media3/common/text/Cue;

    .line 310
    .line 311
    invoke-virtual {p1}, Landroidx/media3/common/text/Cue;->toBinderBasedBundle()Landroid/os/Bundle;

    .line 312
    .line 313
    .line 314
    move-result-object p1

    .line 315
    return-object p1

    .line 316
    :pswitch_3
    check-cast p1, Landroid/os/Bundle;

    .line 317
    .line 318
    invoke-static {p1}, Landroidx/media3/common/text/Cue;->fromBundle(Landroid/os/Bundle;)Landroidx/media3/common/text/Cue;

    .line 319
    .line 320
    .line 321
    move-result-object p1

    .line 322
    return-object p1

    .line 323
    :pswitch_4
    check-cast p1, Landroidx/media3/common/text/Cue;

    .line 324
    .line 325
    invoke-static {p1}, Landroidx/media3/common/text/CueGroup;->a(Landroidx/media3/common/text/Cue;)Ljava/lang/Integer;

    .line 326
    .line 327
    .line 328
    move-result-object p1

    .line 329
    return-object p1

    .line 330
    :pswitch_5
    check-cast p1, Landroid/util/Pair;

    .line 331
    .line 332
    invoke-static {p1}, Landroidx/media3/common/audio/DefaultGainProvider$Builder;->b(Landroid/util/Pair;)Ljava/lang/Float;

    .line 333
    .line 334
    .line 335
    move-result-object p1

    .line 336
    return-object p1

    .line 337
    :pswitch_6
    check-cast p1, Landroid/os/Bundle;

    .line 338
    .line 339
    invoke-static {p1}, Landroidx/media3/common/Tracks$Group;->fromBundle(Landroid/os/Bundle;)Landroidx/media3/common/Tracks$Group;

    .line 340
    .line 341
    .line 342
    move-result-object p1

    .line 343
    return-object p1

    .line 344
    :pswitch_7
    check-cast p1, Landroidx/media3/common/Tracks$Group;

    .line 345
    .line 346
    invoke-virtual {p1}, Landroidx/media3/common/Tracks$Group;->toBundle()Landroid/os/Bundle;

    .line 347
    .line 348
    .line 349
    move-result-object p1

    .line 350
    return-object p1

    .line 351
    :pswitch_8
    check-cast p1, Landroid/os/Bundle;

    .line 352
    .line 353
    invoke-static {p1}, Landroidx/media3/common/TrackSelectionOverride;->fromBundle(Landroid/os/Bundle;)Landroidx/media3/common/TrackSelectionOverride;

    .line 354
    .line 355
    .line 356
    move-result-object p1

    .line 357
    return-object p1

    .line 358
    :pswitch_9
    check-cast p1, Landroidx/media3/common/TrackSelectionOverride;

    .line 359
    .line 360
    invoke-virtual {p1}, Landroidx/media3/common/TrackSelectionOverride;->toBundle()Landroid/os/Bundle;

    .line 361
    .line 362
    .line 363
    move-result-object p1

    .line 364
    return-object p1

    .line 365
    :pswitch_a
    check-cast p1, Landroid/os/Bundle;

    .line 366
    .line 367
    invoke-static {p1}, Landroidx/media3/common/Format;->fromBundle(Landroid/os/Bundle;)Landroidx/media3/common/Format;

    .line 368
    .line 369
    .line 370
    move-result-object p1

    .line 371
    return-object p1

    .line 372
    :pswitch_b
    check-cast p1, Landroid/os/Bundle;

    .line 373
    .line 374
    invoke-static {p1}, Landroidx/media3/common/Timeline$Period;->fromBundle(Landroid/os/Bundle;)Landroidx/media3/common/Timeline$Period;

    .line 375
    .line 376
    .line 377
    move-result-object p1

    .line 378
    return-object p1

    .line 379
    :pswitch_c
    check-cast p1, Landroid/os/Bundle;

    .line 380
    .line 381
    invoke-static {p1}, Landroidx/media3/common/Timeline$Window;->fromBundle(Landroid/os/Bundle;)Landroidx/media3/common/Timeline$Window;

    .line 382
    .line 383
    .line 384
    move-result-object p1

    .line 385
    return-object p1

    .line 386
    :pswitch_d
    check-cast p1, Landroid/os/Bundle;

    .line 387
    .line 388
    invoke-static {p1}, Landroidx/media3/common/MediaItem$SubtitleConfiguration;->fromBundle(Landroid/os/Bundle;)Landroidx/media3/common/MediaItem$SubtitleConfiguration;

    .line 389
    .line 390
    .line 391
    move-result-object p1

    .line 392
    return-object p1

    .line 393
    :pswitch_e
    check-cast p1, Landroid/os/Bundle;

    .line 394
    .line 395
    invoke-static {p1}, Landroidx/media3/common/StreamKey;->fromBundle(Landroid/os/Bundle;)Landroidx/media3/common/StreamKey;

    .line 396
    .line 397
    .line 398
    move-result-object p1

    .line 399
    return-object p1

    .line 400
    :pswitch_f
    check-cast p1, Landroidx/media3/common/MediaItem$SubtitleConfiguration;

    .line 401
    .line 402
    invoke-virtual {p1}, Landroidx/media3/common/MediaItem$SubtitleConfiguration;->toBundle()Landroid/os/Bundle;

    .line 403
    .line 404
    .line 405
    move-result-object p1

    .line 406
    return-object p1

    .line 407
    :pswitch_10
    check-cast p1, Landroidx/media3/common/StreamKey;

    .line 408
    .line 409
    invoke-virtual {p1}, Landroidx/media3/common/StreamKey;->toBundle()Landroid/os/Bundle;

    .line 410
    .line 411
    .line 412
    move-result-object p1

    .line 413
    return-object p1

    .line 414
    :pswitch_11
    check-cast p1, Landroidx/media3/common/Label;

    .line 415
    .line 416
    invoke-static {p1}, Landroidx/media3/common/Format;->a(Landroidx/media3/common/Label;)Ljava/lang/String;

    .line 417
    .line 418
    .line 419
    move-result-object p1

    .line 420
    return-object p1

    .line 421
    :pswitch_12
    check-cast p1, Landroid/os/Bundle;

    .line 422
    .line 423
    invoke-static {p1}, Landroidx/media3/common/Label;->fromBundle(Landroid/os/Bundle;)Landroidx/media3/common/Label;

    .line 424
    .line 425
    .line 426
    move-result-object p1

    .line 427
    return-object p1

    .line 428
    :pswitch_13
    check-cast p1, Landroidx/media3/common/Label;

    .line 429
    .line 430
    invoke-virtual {p1}, Landroidx/media3/common/Label;->toBundle()Landroid/os/Bundle;

    .line 431
    .line 432
    .line 433
    move-result-object p1

    .line 434
    return-object p1

    .line 435
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
