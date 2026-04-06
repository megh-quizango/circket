.class public abstract Lcom/facebook/shimmer/b;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final a:Lcom/facebook/shimmer/d;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/facebook/shimmer/d;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/facebook/shimmer/d;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/facebook/shimmer/b;->a:Lcom/facebook/shimmer/d;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a()Lcom/facebook/shimmer/d;
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/facebook/shimmer/b;->a:Lcom/facebook/shimmer/d;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/facebook/shimmer/d;->b:[I

    .line 4
    .line 5
    iget v2, v0, Lcom/facebook/shimmer/d;->f:I

    .line 6
    .line 7
    const/4 v3, 0x3

    .line 8
    const/4 v4, 0x2

    .line 9
    const/4 v5, 0x0

    .line 10
    const/4 v6, 0x1

    .line 11
    if-eq v2, v6, :cond_0

    .line 12
    .line 13
    iget v7, v0, Lcom/facebook/shimmer/d;->e:I

    .line 14
    .line 15
    aput v7, v1, v5

    .line 16
    .line 17
    iget v8, v0, Lcom/facebook/shimmer/d;->d:I

    .line 18
    .line 19
    aput v8, v1, v6

    .line 20
    .line 21
    aput v8, v1, v4

    .line 22
    .line 23
    aput v7, v1, v3

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget v7, v0, Lcom/facebook/shimmer/d;->d:I

    .line 27
    .line 28
    aput v7, v1, v5

    .line 29
    .line 30
    aput v7, v1, v6

    .line 31
    .line 32
    iget v7, v0, Lcom/facebook/shimmer/d;->e:I

    .line 33
    .line 34
    aput v7, v1, v4

    .line 35
    .line 36
    aput v7, v1, v3

    .line 37
    .line 38
    :goto_0
    iget-object v1, v0, Lcom/facebook/shimmer/d;->a:[F

    .line 39
    .line 40
    const/4 v7, 0x0

    .line 41
    const/high16 v8, 0x3f800000    # 1.0f

    .line 42
    .line 43
    if-eq v2, v6, :cond_1

    .line 44
    .line 45
    iget v2, v0, Lcom/facebook/shimmer/d;->k:F

    .line 46
    .line 47
    sub-float v2, v8, v2

    .line 48
    .line 49
    iget v9, v0, Lcom/facebook/shimmer/d;->l:F

    .line 50
    .line 51
    sub-float/2addr v2, v9

    .line 52
    const/high16 v9, 0x40000000    # 2.0f

    .line 53
    .line 54
    div-float/2addr v2, v9

    .line 55
    invoke-static {v2, v7}, Ljava/lang/Math;->max(FF)F

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    aput v2, v1, v5

    .line 60
    .line 61
    iget v2, v0, Lcom/facebook/shimmer/d;->k:F

    .line 62
    .line 63
    sub-float v2, v8, v2

    .line 64
    .line 65
    const v5, 0x3a83126f    # 0.001f

    .line 66
    .line 67
    .line 68
    sub-float/2addr v2, v5

    .line 69
    div-float/2addr v2, v9

    .line 70
    invoke-static {v2, v7}, Ljava/lang/Math;->max(FF)F

    .line 71
    .line 72
    .line 73
    move-result v2

    .line 74
    aput v2, v1, v6

    .line 75
    .line 76
    iget v2, v0, Lcom/facebook/shimmer/d;->k:F

    .line 77
    .line 78
    add-float/2addr v2, v8

    .line 79
    add-float/2addr v2, v5

    .line 80
    div-float/2addr v2, v9

    .line 81
    invoke-static {v2, v8}, Ljava/lang/Math;->min(FF)F

    .line 82
    .line 83
    .line 84
    move-result v2

    .line 85
    aput v2, v1, v4

    .line 86
    .line 87
    iget v2, v0, Lcom/facebook/shimmer/d;->k:F

    .line 88
    .line 89
    add-float/2addr v2, v8

    .line 90
    iget v4, v0, Lcom/facebook/shimmer/d;->l:F

    .line 91
    .line 92
    add-float/2addr v2, v4

    .line 93
    div-float/2addr v2, v9

    .line 94
    invoke-static {v2, v8}, Ljava/lang/Math;->min(FF)F

    .line 95
    .line 96
    .line 97
    move-result v2

    .line 98
    aput v2, v1, v3

    .line 99
    .line 100
    return-object v0

    .line 101
    :cond_1
    aput v7, v1, v5

    .line 102
    .line 103
    iget v2, v0, Lcom/facebook/shimmer/d;->k:F

    .line 104
    .line 105
    invoke-static {v2, v8}, Ljava/lang/Math;->min(FF)F

    .line 106
    .line 107
    .line 108
    move-result v2

    .line 109
    aput v2, v1, v6

    .line 110
    .line 111
    iget v2, v0, Lcom/facebook/shimmer/d;->k:F

    .line 112
    .line 113
    iget v5, v0, Lcom/facebook/shimmer/d;->l:F

    .line 114
    .line 115
    add-float/2addr v2, v5

    .line 116
    invoke-static {v2, v8}, Ljava/lang/Math;->min(FF)F

    .line 117
    .line 118
    .line 119
    move-result v2

    .line 120
    aput v2, v1, v4

    .line 121
    .line 122
    aput v8, v1, v3

    .line 123
    .line 124
    return-object v0
.end method

.method public b(Landroid/content/res/TypedArray;)Lcom/facebook/shimmer/b;
    .locals 8

    .line 1
    sget v0, Lcom/facebook/shimmer/R$styleable;->ShimmerFrameLayout_shimmer_clip_to_children:I

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lcom/facebook/shimmer/b;->a:Lcom/facebook/shimmer/d;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    sget v0, Lcom/facebook/shimmer/R$styleable;->ShimmerFrameLayout_shimmer_clip_to_children:I

    .line 12
    .line 13
    iget-boolean v2, v1, Lcom/facebook/shimmer/d;->n:Z

    .line 14
    .line 15
    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    iput-boolean v0, v1, Lcom/facebook/shimmer/d;->n:Z

    .line 20
    .line 21
    :cond_0
    sget v0, Lcom/facebook/shimmer/R$styleable;->ShimmerFrameLayout_shimmer_auto_start:I

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    sget v0, Lcom/facebook/shimmer/R$styleable;->ShimmerFrameLayout_shimmer_auto_start:I

    .line 30
    .line 31
    iget-boolean v2, v1, Lcom/facebook/shimmer/d;->o:Z

    .line 32
    .line 33
    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    iput-boolean v0, v1, Lcom/facebook/shimmer/d;->o:Z

    .line 38
    .line 39
    :cond_1
    sget v0, Lcom/facebook/shimmer/R$styleable;->ShimmerFrameLayout_shimmer_base_alpha:I

    .line 40
    .line 41
    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    const v2, 0xffffff

    .line 46
    .line 47
    .line 48
    const/high16 v3, 0x437f0000    # 255.0f

    .line 49
    .line 50
    const/high16 v4, 0x3f800000    # 1.0f

    .line 51
    .line 52
    const/4 v5, 0x0

    .line 53
    if-eqz v0, :cond_2

    .line 54
    .line 55
    sget v0, Lcom/facebook/shimmer/R$styleable;->ShimmerFrameLayout_shimmer_base_alpha:I

    .line 56
    .line 57
    const v6, 0x3e99999a    # 0.3f

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1, v0, v6}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    invoke-static {v5, v0}, Ljava/lang/Math;->max(FF)F

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    invoke-static {v4, v0}, Ljava/lang/Math;->min(FF)F

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    mul-float/2addr v0, v3

    .line 73
    float-to-int v0, v0

    .line 74
    shl-int/lit8 v0, v0, 0x18

    .line 75
    .line 76
    iget v6, v1, Lcom/facebook/shimmer/d;->e:I

    .line 77
    .line 78
    and-int/2addr v6, v2

    .line 79
    or-int/2addr v0, v6

    .line 80
    iput v0, v1, Lcom/facebook/shimmer/d;->e:I

    .line 81
    .line 82
    :cond_2
    sget v0, Lcom/facebook/shimmer/R$styleable;->ShimmerFrameLayout_shimmer_highlight_alpha:I

    .line 83
    .line 84
    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    if-eqz v0, :cond_3

    .line 89
    .line 90
    sget v0, Lcom/facebook/shimmer/R$styleable;->ShimmerFrameLayout_shimmer_highlight_alpha:I

    .line 91
    .line 92
    invoke-virtual {p1, v0, v4}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    invoke-static {v5, v0}, Ljava/lang/Math;->max(FF)F

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    invoke-static {v4, v0}, Ljava/lang/Math;->min(FF)F

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    mul-float/2addr v0, v3

    .line 105
    float-to-int v0, v0

    .line 106
    shl-int/lit8 v0, v0, 0x18

    .line 107
    .line 108
    iget v3, v1, Lcom/facebook/shimmer/d;->d:I

    .line 109
    .line 110
    and-int/2addr v2, v3

    .line 111
    or-int/2addr v0, v2

    .line 112
    iput v0, v1, Lcom/facebook/shimmer/d;->d:I

    .line 113
    .line 114
    :cond_3
    sget v0, Lcom/facebook/shimmer/R$styleable;->ShimmerFrameLayout_shimmer_duration:I

    .line 115
    .line 116
    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    const-wide/16 v2, 0x0

    .line 121
    .line 122
    if-eqz v0, :cond_5

    .line 123
    .line 124
    sget v0, Lcom/facebook/shimmer/R$styleable;->ShimmerFrameLayout_shimmer_duration:I

    .line 125
    .line 126
    iget-wide v6, v1, Lcom/facebook/shimmer/d;->s:J

    .line 127
    .line 128
    long-to-int v4, v6

    .line 129
    invoke-virtual {p1, v0, v4}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 130
    .line 131
    .line 132
    move-result v0

    .line 133
    int-to-long v6, v0

    .line 134
    cmp-long v0, v6, v2

    .line 135
    .line 136
    if-ltz v0, :cond_4

    .line 137
    .line 138
    iput-wide v6, v1, Lcom/facebook/shimmer/d;->s:J

    .line 139
    .line 140
    goto :goto_0

    .line 141
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 142
    .line 143
    const-string v0, "Given a negative duration: "

    .line 144
    .line 145
    invoke-static {v6, v7, v0}, Landroidx/compose/foundation/b;->q(JLjava/lang/String;)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    throw p1

    .line 153
    :cond_5
    :goto_0
    sget v0, Lcom/facebook/shimmer/R$styleable;->ShimmerFrameLayout_shimmer_repeat_count:I

    .line 154
    .line 155
    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 156
    .line 157
    .line 158
    move-result v0

    .line 159
    if-eqz v0, :cond_6

    .line 160
    .line 161
    sget v0, Lcom/facebook/shimmer/R$styleable;->ShimmerFrameLayout_shimmer_repeat_count:I

    .line 162
    .line 163
    iget v4, v1, Lcom/facebook/shimmer/d;->q:I

    .line 164
    .line 165
    invoke-virtual {p1, v0, v4}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 166
    .line 167
    .line 168
    move-result v0

    .line 169
    iput v0, v1, Lcom/facebook/shimmer/d;->q:I

    .line 170
    .line 171
    :cond_6
    sget v0, Lcom/facebook/shimmer/R$styleable;->ShimmerFrameLayout_shimmer_repeat_delay:I

    .line 172
    .line 173
    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 174
    .line 175
    .line 176
    move-result v0

    .line 177
    if-eqz v0, :cond_8

    .line 178
    .line 179
    sget v0, Lcom/facebook/shimmer/R$styleable;->ShimmerFrameLayout_shimmer_repeat_delay:I

    .line 180
    .line 181
    iget-wide v6, v1, Lcom/facebook/shimmer/d;->t:J

    .line 182
    .line 183
    long-to-int v4, v6

    .line 184
    invoke-virtual {p1, v0, v4}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 185
    .line 186
    .line 187
    move-result v0

    .line 188
    int-to-long v6, v0

    .line 189
    cmp-long v0, v6, v2

    .line 190
    .line 191
    if-ltz v0, :cond_7

    .line 192
    .line 193
    iput-wide v6, v1, Lcom/facebook/shimmer/d;->t:J

    .line 194
    .line 195
    goto :goto_1

    .line 196
    :cond_7
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 197
    .line 198
    const-string v0, "Given a negative repeat delay: "

    .line 199
    .line 200
    invoke-static {v6, v7, v0}, Landroidx/compose/foundation/b;->q(JLjava/lang/String;)Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    throw p1

    .line 208
    :cond_8
    :goto_1
    sget v0, Lcom/facebook/shimmer/R$styleable;->ShimmerFrameLayout_shimmer_repeat_mode:I

    .line 209
    .line 210
    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 211
    .line 212
    .line 213
    move-result v0

    .line 214
    if-eqz v0, :cond_9

    .line 215
    .line 216
    sget v0, Lcom/facebook/shimmer/R$styleable;->ShimmerFrameLayout_shimmer_repeat_mode:I

    .line 217
    .line 218
    iget v2, v1, Lcom/facebook/shimmer/d;->r:I

    .line 219
    .line 220
    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 221
    .line 222
    .line 223
    move-result v0

    .line 224
    iput v0, v1, Lcom/facebook/shimmer/d;->r:I

    .line 225
    .line 226
    :cond_9
    sget v0, Lcom/facebook/shimmer/R$styleable;->ShimmerFrameLayout_shimmer_direction:I

    .line 227
    .line 228
    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 229
    .line 230
    .line 231
    move-result v0

    .line 232
    const/4 v2, 0x0

    .line 233
    const/4 v3, 0x1

    .line 234
    if-eqz v0, :cond_d

    .line 235
    .line 236
    sget v0, Lcom/facebook/shimmer/R$styleable;->ShimmerFrameLayout_shimmer_direction:I

    .line 237
    .line 238
    iget v4, v1, Lcom/facebook/shimmer/d;->c:I

    .line 239
    .line 240
    invoke-virtual {p1, v0, v4}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 241
    .line 242
    .line 243
    move-result v0

    .line 244
    if-eq v0, v3, :cond_c

    .line 245
    .line 246
    const/4 v4, 0x2

    .line 247
    if-eq v0, v4, :cond_b

    .line 248
    .line 249
    const/4 v4, 0x3

    .line 250
    if-eq v0, v4, :cond_a

    .line 251
    .line 252
    iput v2, v1, Lcom/facebook/shimmer/d;->c:I

    .line 253
    .line 254
    goto :goto_2

    .line 255
    :cond_a
    iput v4, v1, Lcom/facebook/shimmer/d;->c:I

    .line 256
    .line 257
    goto :goto_2

    .line 258
    :cond_b
    iput v4, v1, Lcom/facebook/shimmer/d;->c:I

    .line 259
    .line 260
    goto :goto_2

    .line 261
    :cond_c
    iput v3, v1, Lcom/facebook/shimmer/d;->c:I

    .line 262
    .line 263
    :cond_d
    :goto_2
    sget v0, Lcom/facebook/shimmer/R$styleable;->ShimmerFrameLayout_shimmer_shape:I

    .line 264
    .line 265
    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 266
    .line 267
    .line 268
    move-result v0

    .line 269
    if-eqz v0, :cond_f

    .line 270
    .line 271
    sget v0, Lcom/facebook/shimmer/R$styleable;->ShimmerFrameLayout_shimmer_shape:I

    .line 272
    .line 273
    iget v4, v1, Lcom/facebook/shimmer/d;->f:I

    .line 274
    .line 275
    invoke-virtual {p1, v0, v4}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 276
    .line 277
    .line 278
    move-result v0

    .line 279
    if-eq v0, v3, :cond_e

    .line 280
    .line 281
    iput v2, v1, Lcom/facebook/shimmer/d;->f:I

    .line 282
    .line 283
    goto :goto_3

    .line 284
    :cond_e
    iput v3, v1, Lcom/facebook/shimmer/d;->f:I

    .line 285
    .line 286
    :cond_f
    :goto_3
    sget v0, Lcom/facebook/shimmer/R$styleable;->ShimmerFrameLayout_shimmer_dropoff:I

    .line 287
    .line 288
    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 289
    .line 290
    .line 291
    move-result v0

    .line 292
    if-eqz v0, :cond_11

    .line 293
    .line 294
    sget v0, Lcom/facebook/shimmer/R$styleable;->ShimmerFrameLayout_shimmer_dropoff:I

    .line 295
    .line 296
    iget v2, v1, Lcom/facebook/shimmer/d;->l:F

    .line 297
    .line 298
    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 299
    .line 300
    .line 301
    move-result v0

    .line 302
    cmpg-float v2, v0, v5

    .line 303
    .line 304
    if-ltz v2, :cond_10

    .line 305
    .line 306
    iput v0, v1, Lcom/facebook/shimmer/d;->l:F

    .line 307
    .line 308
    goto :goto_4

    .line 309
    :cond_10
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 310
    .line 311
    new-instance v1, Ljava/lang/StringBuilder;

    .line 312
    .line 313
    const-string v2, "Given invalid dropoff value: "

    .line 314
    .line 315
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 316
    .line 317
    .line 318
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 319
    .line 320
    .line 321
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    move-result-object v0

    .line 325
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 326
    .line 327
    .line 328
    throw p1

    .line 329
    :cond_11
    :goto_4
    sget v0, Lcom/facebook/shimmer/R$styleable;->ShimmerFrameLayout_shimmer_fixed_width:I

    .line 330
    .line 331
    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 332
    .line 333
    .line 334
    move-result v0

    .line 335
    if-eqz v0, :cond_13

    .line 336
    .line 337
    sget v0, Lcom/facebook/shimmer/R$styleable;->ShimmerFrameLayout_shimmer_fixed_width:I

    .line 338
    .line 339
    iget v2, v1, Lcom/facebook/shimmer/d;->g:I

    .line 340
    .line 341
    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 342
    .line 343
    .line 344
    move-result v0

    .line 345
    if-ltz v0, :cond_12

    .line 346
    .line 347
    iput v0, v1, Lcom/facebook/shimmer/d;->g:I

    .line 348
    .line 349
    goto :goto_5

    .line 350
    :cond_12
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 351
    .line 352
    const-string v1, "Given invalid width: "

    .line 353
    .line 354
    invoke-static {v0, v1}, La5/a;->h(ILjava/lang/String;)Ljava/lang/String;

    .line 355
    .line 356
    .line 357
    move-result-object v0

    .line 358
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 359
    .line 360
    .line 361
    throw p1

    .line 362
    :cond_13
    :goto_5
    sget v0, Lcom/facebook/shimmer/R$styleable;->ShimmerFrameLayout_shimmer_fixed_height:I

    .line 363
    .line 364
    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 365
    .line 366
    .line 367
    move-result v0

    .line 368
    if-eqz v0, :cond_15

    .line 369
    .line 370
    sget v0, Lcom/facebook/shimmer/R$styleable;->ShimmerFrameLayout_shimmer_fixed_height:I

    .line 371
    .line 372
    iget v2, v1, Lcom/facebook/shimmer/d;->h:I

    .line 373
    .line 374
    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 375
    .line 376
    .line 377
    move-result v0

    .line 378
    if-ltz v0, :cond_14

    .line 379
    .line 380
    iput v0, v1, Lcom/facebook/shimmer/d;->h:I

    .line 381
    .line 382
    goto :goto_6

    .line 383
    :cond_14
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 384
    .line 385
    const-string v1, "Given invalid height: "

    .line 386
    .line 387
    invoke-static {v0, v1}, La5/a;->h(ILjava/lang/String;)Ljava/lang/String;

    .line 388
    .line 389
    .line 390
    move-result-object v0

    .line 391
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 392
    .line 393
    .line 394
    throw p1

    .line 395
    :cond_15
    :goto_6
    sget v0, Lcom/facebook/shimmer/R$styleable;->ShimmerFrameLayout_shimmer_intensity:I

    .line 396
    .line 397
    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 398
    .line 399
    .line 400
    move-result v0

    .line 401
    if-eqz v0, :cond_17

    .line 402
    .line 403
    sget v0, Lcom/facebook/shimmer/R$styleable;->ShimmerFrameLayout_shimmer_intensity:I

    .line 404
    .line 405
    iget v2, v1, Lcom/facebook/shimmer/d;->k:F

    .line 406
    .line 407
    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 408
    .line 409
    .line 410
    move-result v0

    .line 411
    cmpg-float v2, v0, v5

    .line 412
    .line 413
    if-ltz v2, :cond_16

    .line 414
    .line 415
    iput v0, v1, Lcom/facebook/shimmer/d;->k:F

    .line 416
    .line 417
    goto :goto_7

    .line 418
    :cond_16
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 419
    .line 420
    new-instance v1, Ljava/lang/StringBuilder;

    .line 421
    .line 422
    const-string v2, "Given invalid intensity value: "

    .line 423
    .line 424
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 425
    .line 426
    .line 427
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 428
    .line 429
    .line 430
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 431
    .line 432
    .line 433
    move-result-object v0

    .line 434
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 435
    .line 436
    .line 437
    throw p1

    .line 438
    :cond_17
    :goto_7
    sget v0, Lcom/facebook/shimmer/R$styleable;->ShimmerFrameLayout_shimmer_width_ratio:I

    .line 439
    .line 440
    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 441
    .line 442
    .line 443
    move-result v0

    .line 444
    if-eqz v0, :cond_19

    .line 445
    .line 446
    sget v0, Lcom/facebook/shimmer/R$styleable;->ShimmerFrameLayout_shimmer_width_ratio:I

    .line 447
    .line 448
    iget v2, v1, Lcom/facebook/shimmer/d;->i:F

    .line 449
    .line 450
    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 451
    .line 452
    .line 453
    move-result v0

    .line 454
    cmpg-float v2, v0, v5

    .line 455
    .line 456
    if-ltz v2, :cond_18

    .line 457
    .line 458
    iput v0, v1, Lcom/facebook/shimmer/d;->i:F

    .line 459
    .line 460
    goto :goto_8

    .line 461
    :cond_18
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 462
    .line 463
    new-instance v1, Ljava/lang/StringBuilder;

    .line 464
    .line 465
    const-string v2, "Given invalid width ratio: "

    .line 466
    .line 467
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 468
    .line 469
    .line 470
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 471
    .line 472
    .line 473
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 474
    .line 475
    .line 476
    move-result-object v0

    .line 477
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 478
    .line 479
    .line 480
    throw p1

    .line 481
    :cond_19
    :goto_8
    sget v0, Lcom/facebook/shimmer/R$styleable;->ShimmerFrameLayout_shimmer_height_ratio:I

    .line 482
    .line 483
    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 484
    .line 485
    .line 486
    move-result v0

    .line 487
    if-eqz v0, :cond_1b

    .line 488
    .line 489
    sget v0, Lcom/facebook/shimmer/R$styleable;->ShimmerFrameLayout_shimmer_height_ratio:I

    .line 490
    .line 491
    iget v2, v1, Lcom/facebook/shimmer/d;->j:F

    .line 492
    .line 493
    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 494
    .line 495
    .line 496
    move-result v0

    .line 497
    cmpg-float v2, v0, v5

    .line 498
    .line 499
    if-ltz v2, :cond_1a

    .line 500
    .line 501
    iput v0, v1, Lcom/facebook/shimmer/d;->j:F

    .line 502
    .line 503
    goto :goto_9

    .line 504
    :cond_1a
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 505
    .line 506
    new-instance v1, Ljava/lang/StringBuilder;

    .line 507
    .line 508
    const-string v2, "Given invalid height ratio: "

    .line 509
    .line 510
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 511
    .line 512
    .line 513
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 514
    .line 515
    .line 516
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 517
    .line 518
    .line 519
    move-result-object v0

    .line 520
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 521
    .line 522
    .line 523
    throw p1

    .line 524
    :cond_1b
    :goto_9
    sget v0, Lcom/facebook/shimmer/R$styleable;->ShimmerFrameLayout_shimmer_tilt:I

    .line 525
    .line 526
    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 527
    .line 528
    .line 529
    move-result v0

    .line 530
    if-eqz v0, :cond_1c

    .line 531
    .line 532
    sget v0, Lcom/facebook/shimmer/R$styleable;->ShimmerFrameLayout_shimmer_tilt:I

    .line 533
    .line 534
    iget v2, v1, Lcom/facebook/shimmer/d;->m:F

    .line 535
    .line 536
    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 537
    .line 538
    .line 539
    move-result p1

    .line 540
    iput p1, v1, Lcom/facebook/shimmer/d;->m:F

    .line 541
    .line 542
    :cond_1c
    invoke-virtual {p0}, Lcom/facebook/shimmer/b;->c()Lcom/facebook/shimmer/b;

    .line 543
    .line 544
    .line 545
    move-result-object p1

    .line 546
    return-object p1
.end method

.method public abstract c()Lcom/facebook/shimmer/b;
.end method
