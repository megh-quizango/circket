.class final Landroidx/compose/material3/carousel/KeylineListScopeImpl;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroidx/compose/material3/carousel/KeylineListScope;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/material3/carousel/KeylineListScopeImpl$TmpKeyline;
    }
.end annotation


# instance fields
.field private firstFocalIndex:I

.field private focalItemSize:F

.field private pivotIndex:I

.field private pivotOffset:F

.field private final tmpKeylines:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/compose/material3/carousel/KeylineListScopeImpl$TmpKeyline;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Landroidx/compose/material3/carousel/KeylineListScopeImpl;->firstFocalIndex:I

    .line 6
    .line 7
    iput v0, p0, Landroidx/compose/material3/carousel/KeylineListScopeImpl;->pivotIndex:I

    .line 8
    .line 9
    new-instance v0, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Landroidx/compose/material3/carousel/KeylineListScopeImpl;->tmpKeylines:Ljava/util/List;

    .line 15
    .line 16
    return-void
.end method

.method private final createKeylinesWithPivot(IFIIFFFLjava/util/List;)Ljava/util/List;
    .locals 27
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IFIIFFF",
            "Ljava/util/List<",
            "Landroidx/compose/material3/carousel/KeylineListScopeImpl$TmpKeyline;",
            ">;)",
            "Ljava/util/List<",
            "Landroidx/compose/material3/carousel/Keyline;",
            ">;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move/from16 v4, p2

    .line 6
    .line 7
    move/from16 v10, p3

    .line 8
    .line 9
    move/from16 v11, p4

    .line 10
    .line 11
    move/from16 v12, p6

    .line 12
    .line 13
    move-object/from16 v13, p8

    .line 14
    .line 15
    invoke-interface {v13, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Landroidx/compose/material3/carousel/KeylineListScopeImpl$TmpKeyline;

    .line 20
    .line 21
    new-instance v14, Ljava/util/ArrayList;

    .line 22
    .line 23
    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v2}, Landroidx/compose/material3/carousel/KeylineListScopeImpl$TmpKeyline;->getSize()F

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    invoke-direct {v0, v3, v4}, Landroidx/compose/material3/carousel/KeylineListScopeImpl;->isCutoffLeft(FF)Z

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    const/4 v5, 0x2

    .line 35
    if-eqz v3, :cond_0

    .line 36
    .line 37
    invoke-virtual {v2}, Landroidx/compose/material3/carousel/KeylineListScopeImpl$TmpKeyline;->getSize()F

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    int-to-float v6, v5

    .line 42
    div-float/2addr v3, v6

    .line 43
    sub-float v3, v4, v3

    .line 44
    .line 45
    :goto_0
    move v9, v3

    .line 46
    move-object v3, v2

    .line 47
    goto :goto_1

    .line 48
    :cond_0
    invoke-virtual {v2}, Landroidx/compose/material3/carousel/KeylineListScopeImpl$TmpKeyline;->getSize()F

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    invoke-direct {v0, v3, v4, v12}, Landroidx/compose/material3/carousel/KeylineListScopeImpl;->isCutoffRight(FFF)Z

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    if-eqz v3, :cond_1

    .line 57
    .line 58
    invoke-virtual {v2}, Landroidx/compose/material3/carousel/KeylineListScopeImpl$TmpKeyline;->getSize()F

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    int-to-float v6, v5

    .line 63
    div-float/2addr v3, v6

    .line 64
    add-float/2addr v3, v4

    .line 65
    sub-float/2addr v3, v12

    .line 66
    goto :goto_0

    .line 67
    :cond_1
    move-object v3, v2

    .line 68
    const/4 v9, 0x0

    .line 69
    :goto_1
    new-instance v2, Landroidx/compose/material3/carousel/Keyline;

    .line 70
    .line 71
    move-object v6, v3

    .line 72
    invoke-virtual {v6}, Landroidx/compose/material3/carousel/KeylineListScopeImpl$TmpKeyline;->getSize()F

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    const/16 v16, 0x1

    .line 77
    .line 78
    const/4 v7, 0x0

    .line 79
    if-gt v10, v1, :cond_2

    .line 80
    .line 81
    if-gt v1, v11, :cond_2

    .line 82
    .line 83
    move-object v8, v6

    .line 84
    move/from16 v6, v16

    .line 85
    .line 86
    goto :goto_2

    .line 87
    :cond_2
    move-object v8, v6

    .line 88
    move v6, v7

    .line 89
    :goto_2
    invoke-virtual {v8}, Landroidx/compose/material3/carousel/KeylineListScopeImpl$TmpKeyline;->isAnchor()Z

    .line 90
    .line 91
    .line 92
    move-result v8

    .line 93
    move/from16 v17, v7

    .line 94
    .line 95
    move v7, v8

    .line 96
    const/4 v8, 0x1

    .line 97
    move/from16 v18, v5

    .line 98
    .line 99
    move/from16 v5, p2

    .line 100
    .line 101
    move/from16 v15, v18

    .line 102
    .line 103
    invoke-direct/range {v2 .. v9}, Landroidx/compose/material3/carousel/Keyline;-><init>(FFFZZZF)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v14, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    int-to-float v2, v15

    .line 110
    div-float v3, p5, v2

    .line 111
    .line 112
    sub-float v4, p2, v3

    .line 113
    .line 114
    sub-float v4, v4, p7

    .line 115
    .line 116
    add-int/lit8 v5, v1, -0x1

    .line 117
    .line 118
    sget-object v6, Ly9/d;->m:Ly9/d$a;

    .line 119
    .line 120
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 121
    .line 122
    .line 123
    new-instance v6, Ly9/d;

    .line 124
    .line 125
    const/4 v7, -0x1

    .line 126
    const/4 v8, 0x0

    .line 127
    invoke-direct {v6, v5, v8, v7}, Ly9/d;-><init>(III)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v6}, Ly9/d;->a()Ly9/e;

    .line 131
    .line 132
    .line 133
    move-result-object v5

    .line 134
    move v6, v4

    .line 135
    :goto_3
    iget-boolean v7, v5, Ly9/e;->l:Z

    .line 136
    .line 137
    if-eqz v7, :cond_5

    .line 138
    .line 139
    invoke-virtual {v5}, Le9/w0;->nextInt()I

    .line 140
    .line 141
    .line 142
    move-result v7

    .line 143
    invoke-interface {v13, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v8

    .line 147
    check-cast v8, Landroidx/compose/material3/carousel/KeylineListScopeImpl$TmpKeyline;

    .line 148
    .line 149
    invoke-virtual {v8}, Landroidx/compose/material3/carousel/KeylineListScopeImpl$TmpKeyline;->getSize()F

    .line 150
    .line 151
    .line 152
    move-result v9

    .line 153
    div-float/2addr v9, v2

    .line 154
    sub-float v9, v4, v9

    .line 155
    .line 156
    sub-float v22, v6, v3

    .line 157
    .line 158
    invoke-virtual {v8}, Landroidx/compose/material3/carousel/KeylineListScopeImpl$TmpKeyline;->getSize()F

    .line 159
    .line 160
    .line 161
    move-result v15

    .line 162
    invoke-direct {v0, v15, v9}, Landroidx/compose/material3/carousel/KeylineListScopeImpl;->isCutoffLeft(FF)Z

    .line 163
    .line 164
    .line 165
    move-result v15

    .line 166
    if-eqz v15, :cond_3

    .line 167
    .line 168
    invoke-virtual {v8}, Landroidx/compose/material3/carousel/KeylineListScopeImpl$TmpKeyline;->getSize()F

    .line 169
    .line 170
    .line 171
    move-result v15

    .line 172
    div-float/2addr v15, v2

    .line 173
    sub-float v15, v9, v15

    .line 174
    .line 175
    invoke-static {v15}, Ljava/lang/Math;->abs(F)F

    .line 176
    .line 177
    .line 178
    move-result v15

    .line 179
    move/from16 v26, v15

    .line 180
    .line 181
    goto :goto_4

    .line 182
    :cond_3
    const/16 v26, 0x0

    .line 183
    .line 184
    :goto_4
    new-instance v19, Landroidx/compose/material3/carousel/Keyline;

    .line 185
    .line 186
    invoke-virtual {v8}, Landroidx/compose/material3/carousel/KeylineListScopeImpl$TmpKeyline;->getSize()F

    .line 187
    .line 188
    .line 189
    move-result v20

    .line 190
    if-gt v10, v7, :cond_4

    .line 191
    .line 192
    if-gt v7, v11, :cond_4

    .line 193
    .line 194
    move/from16 v23, v16

    .line 195
    .line 196
    goto :goto_5

    .line 197
    :cond_4
    const/16 v23, 0x0

    .line 198
    .line 199
    :goto_5
    invoke-virtual {v8}, Landroidx/compose/material3/carousel/KeylineListScopeImpl$TmpKeyline;->isAnchor()Z

    .line 200
    .line 201
    .line 202
    move-result v24

    .line 203
    const/16 v25, 0x0

    .line 204
    .line 205
    move/from16 v21, v9

    .line 206
    .line 207
    invoke-direct/range {v19 .. v26}, Landroidx/compose/material3/carousel/Keyline;-><init>(FFFZZZF)V

    .line 208
    .line 209
    .line 210
    move-object/from16 v7, v19

    .line 211
    .line 212
    const/4 v9, 0x0

    .line 213
    invoke-virtual {v14, v9, v7}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 214
    .line 215
    .line 216
    invoke-virtual {v8}, Landroidx/compose/material3/carousel/KeylineListScopeImpl$TmpKeyline;->getSize()F

    .line 217
    .line 218
    .line 219
    move-result v7

    .line 220
    add-float v7, v7, p7

    .line 221
    .line 222
    sub-float/2addr v4, v7

    .line 223
    add-float v7, p5, p7

    .line 224
    .line 225
    sub-float/2addr v6, v7

    .line 226
    goto :goto_3

    .line 227
    :cond_5
    const/4 v9, 0x0

    .line 228
    add-float v4, p2, v3

    .line 229
    .line 230
    add-float v4, v4, p7

    .line 231
    .line 232
    add-int/lit8 v1, v1, 0x1

    .line 233
    .line 234
    invoke-interface {v13}, Ljava/util/List;->size()I

    .line 235
    .line 236
    .line 237
    move-result v5

    .line 238
    invoke-static {v1, v5}, Ly9/h;->h(II)Ly9/f;

    .line 239
    .line 240
    .line 241
    move-result-object v1

    .line 242
    invoke-virtual {v1}, Ly9/d;->a()Ly9/e;

    .line 243
    .line 244
    .line 245
    move-result-object v1

    .line 246
    move v5, v4

    .line 247
    :goto_6
    iget-boolean v6, v1, Ly9/e;->l:Z

    .line 248
    .line 249
    if-eqz v6, :cond_8

    .line 250
    .line 251
    invoke-virtual {v1}, Le9/w0;->nextInt()I

    .line 252
    .line 253
    .line 254
    move-result v6

    .line 255
    invoke-interface {v13, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 256
    .line 257
    .line 258
    move-result-object v7

    .line 259
    check-cast v7, Landroidx/compose/material3/carousel/KeylineListScopeImpl$TmpKeyline;

    .line 260
    .line 261
    invoke-virtual {v7}, Landroidx/compose/material3/carousel/KeylineListScopeImpl$TmpKeyline;->getSize()F

    .line 262
    .line 263
    .line 264
    move-result v8

    .line 265
    div-float/2addr v8, v2

    .line 266
    add-float/2addr v8, v4

    .line 267
    add-float v22, v5, v3

    .line 268
    .line 269
    invoke-virtual {v7}, Landroidx/compose/material3/carousel/KeylineListScopeImpl$TmpKeyline;->getSize()F

    .line 270
    .line 271
    .line 272
    move-result v15

    .line 273
    invoke-direct {v0, v15, v8, v12}, Landroidx/compose/material3/carousel/KeylineListScopeImpl;->isCutoffRight(FFF)Z

    .line 274
    .line 275
    .line 276
    move-result v15

    .line 277
    if-eqz v15, :cond_6

    .line 278
    .line 279
    invoke-virtual {v7}, Landroidx/compose/material3/carousel/KeylineListScopeImpl$TmpKeyline;->getSize()F

    .line 280
    .line 281
    .line 282
    move-result v15

    .line 283
    div-float/2addr v15, v2

    .line 284
    add-float/2addr v15, v8

    .line 285
    sub-float/2addr v15, v12

    .line 286
    move/from16 v26, v15

    .line 287
    .line 288
    goto :goto_7

    .line 289
    :cond_6
    const/16 v26, 0x0

    .line 290
    .line 291
    :goto_7
    new-instance v19, Landroidx/compose/material3/carousel/Keyline;

    .line 292
    .line 293
    invoke-virtual {v7}, Landroidx/compose/material3/carousel/KeylineListScopeImpl$TmpKeyline;->getSize()F

    .line 294
    .line 295
    .line 296
    move-result v20

    .line 297
    if-gt v10, v6, :cond_7

    .line 298
    .line 299
    if-gt v6, v11, :cond_7

    .line 300
    .line 301
    move/from16 v23, v16

    .line 302
    .line 303
    goto :goto_8

    .line 304
    :cond_7
    move/from16 v23, v9

    .line 305
    .line 306
    :goto_8
    invoke-virtual {v7}, Landroidx/compose/material3/carousel/KeylineListScopeImpl$TmpKeyline;->isAnchor()Z

    .line 307
    .line 308
    .line 309
    move-result v24

    .line 310
    const/16 v25, 0x0

    .line 311
    .line 312
    move/from16 v21, v8

    .line 313
    .line 314
    invoke-direct/range {v19 .. v26}, Landroidx/compose/material3/carousel/Keyline;-><init>(FFFZZZF)V

    .line 315
    .line 316
    .line 317
    move-object/from16 v6, v19

    .line 318
    .line 319
    invoke-virtual {v14, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 320
    .line 321
    .line 322
    invoke-virtual {v7}, Landroidx/compose/material3/carousel/KeylineListScopeImpl$TmpKeyline;->getSize()F

    .line 323
    .line 324
    .line 325
    move-result v6

    .line 326
    add-float v6, v6, p7

    .line 327
    .line 328
    add-float/2addr v4, v6

    .line 329
    add-float v6, p5, p7

    .line 330
    .line 331
    add-float/2addr v5, v6

    .line 332
    goto :goto_6

    .line 333
    :cond_8
    return-object v14
.end method

.method private final findLastFocalIndex()I
    .locals 4

    .line 1
    iget v0, p0, Landroidx/compose/material3/carousel/KeylineListScopeImpl;->firstFocalIndex:I

    .line 2
    .line 3
    :goto_0
    iget-object v1, p0, Landroidx/compose/material3/carousel/KeylineListScopeImpl;->tmpKeylines:Ljava/util/List;

    .line 4
    .line 5
    invoke-static {v1}, Le9/d0;->h(Ljava/util/List;)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-ge v0, v1, :cond_0

    .line 10
    .line 11
    iget-object v1, p0, Landroidx/compose/material3/carousel/KeylineListScopeImpl;->tmpKeylines:Ljava/util/List;

    .line 12
    .line 13
    add-int/lit8 v2, v0, 0x1

    .line 14
    .line 15
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Landroidx/compose/material3/carousel/KeylineListScopeImpl$TmpKeyline;

    .line 20
    .line 21
    invoke-virtual {v1}, Landroidx/compose/material3/carousel/KeylineListScopeImpl$TmpKeyline;->getSize()F

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    iget v3, p0, Landroidx/compose/material3/carousel/KeylineListScopeImpl;->focalItemSize:F

    .line 26
    .line 27
    cmpg-float v1, v1, v3

    .line 28
    .line 29
    if-nez v1, :cond_0

    .line 30
    .line 31
    move v0, v2

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    return v0
.end method

.method private final isCutoffLeft(FF)Z
    .locals 2

    .line 1
    const/4 v0, 0x2

    .line 2
    int-to-float v0, v0

    .line 3
    div-float/2addr p1, v0

    .line 4
    sub-float v0, p2, p1

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    cmpg-float v0, v0, v1

    .line 8
    .line 9
    if-gez v0, :cond_0

    .line 10
    .line 11
    add-float/2addr p2, p1

    .line 12
    cmpl-float p1, p2, v1

    .line 13
    .line 14
    if-lez p1, :cond_0

    .line 15
    .line 16
    const/4 p1, 0x1

    .line 17
    return p1

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    return p1
.end method

.method private final isCutoffRight(FFF)Z
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    int-to-float v0, v0

    .line 3
    div-float/2addr p1, v0

    .line 4
    sub-float v0, p2, p1

    .line 5
    .line 6
    cmpg-float v0, v0, p3

    .line 7
    .line 8
    if-gez v0, :cond_0

    .line 9
    .line 10
    add-float/2addr p2, p1

    .line 11
    cmpl-float p1, p2, p3

    .line 12
    .line 13
    if-lez p1, :cond_0

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    return p1

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    return p1
.end method


# virtual methods
.method public add(FZ)V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/compose/material3/carousel/KeylineListScopeImpl;->tmpKeylines:Ljava/util/List;

    .line 2
    .line 3
    new-instance v1, Landroidx/compose/material3/carousel/KeylineListScopeImpl$TmpKeyline;

    .line 4
    .line 5
    invoke-direct {v1, p1, p2}, Landroidx/compose/material3/carousel/KeylineListScopeImpl$TmpKeyline;-><init>(FZ)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    iget p2, p0, Landroidx/compose/material3/carousel/KeylineListScopeImpl;->focalItemSize:F

    .line 12
    .line 13
    cmpl-float p2, p1, p2

    .line 14
    .line 15
    if-lez p2, :cond_0

    .line 16
    .line 17
    iget-object p2, p0, Landroidx/compose/material3/carousel/KeylineListScopeImpl;->tmpKeylines:Ljava/util/List;

    .line 18
    .line 19
    invoke-static {p2}, Le9/d0;->h(Ljava/util/List;)I

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    iput p2, p0, Landroidx/compose/material3/carousel/KeylineListScopeImpl;->firstFocalIndex:I

    .line 24
    .line 25
    iput p1, p0, Landroidx/compose/material3/carousel/KeylineListScopeImpl;->focalItemSize:F

    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method public final createWithAlignment-waks0t8(FFI)Landroidx/compose/material3/carousel/KeylineList;
    .locals 9

    .line 1
    invoke-direct {p0}, Landroidx/compose/material3/carousel/KeylineListScopeImpl;->findLastFocalIndex()I

    .line 2
    .line 3
    .line 4
    move-result v4

    .line 5
    iget v0, p0, Landroidx/compose/material3/carousel/KeylineListScopeImpl;->firstFocalIndex:I

    .line 6
    .line 7
    sub-int v1, v4, v0

    .line 8
    .line 9
    iput v0, p0, Landroidx/compose/material3/carousel/KeylineListScopeImpl;->pivotIndex:I

    .line 10
    .line 11
    sget-object v0, Landroidx/compose/material3/carousel/CarouselAlignment;->Companion:Landroidx/compose/material3/carousel/CarouselAlignment$Companion;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroidx/compose/material3/carousel/CarouselAlignment$Companion;->getCenter-NUL3oTo()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    invoke-static {p3, v2}, Landroidx/compose/material3/carousel/CarouselAlignment;->equals-impl0(II)Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    const/4 v3, 0x2

    .line 22
    if-eqz v2, :cond_2

    .line 23
    .line 24
    const/4 p3, 0x0

    .line 25
    cmpg-float v0, p2, p3

    .line 26
    .line 27
    if-nez v0, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    rem-int/lit8 v0, v1, 0x2

    .line 31
    .line 32
    xor-int/lit8 v2, v0, 0x2

    .line 33
    .line 34
    neg-int v5, v0

    .line 35
    or-int/2addr v5, v0

    .line 36
    and-int/2addr v2, v5

    .line 37
    shr-int/lit8 v2, v2, 0x1f

    .line 38
    .line 39
    and-int/2addr v2, v3

    .line 40
    add-int/2addr v0, v2

    .line 41
    if-nez v0, :cond_1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    const/high16 p3, 0x40000000    # 2.0f

    .line 45
    .line 46
    div-float p3, p2, p3

    .line 47
    .line 48
    :goto_0
    int-to-float v0, v3

    .line 49
    div-float v2, p1, v0

    .line 50
    .line 51
    iget v3, p0, Landroidx/compose/material3/carousel/KeylineListScopeImpl;->focalItemSize:F

    .line 52
    .line 53
    div-float/2addr v3, v0

    .line 54
    int-to-float v0, v1

    .line 55
    mul-float/2addr v3, v0

    .line 56
    sub-float/2addr v2, v3

    .line 57
    sub-float/2addr v2, p3

    .line 58
    goto :goto_1

    .line 59
    :cond_2
    invoke-virtual {v0}, Landroidx/compose/material3/carousel/CarouselAlignment$Companion;->getEnd-NUL3oTo()I

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    invoke-static {p3, v0}, Landroidx/compose/material3/carousel/CarouselAlignment;->equals-impl0(II)Z

    .line 64
    .line 65
    .line 66
    move-result p3

    .line 67
    if-eqz p3, :cond_3

    .line 68
    .line 69
    iget p3, p0, Landroidx/compose/material3/carousel/KeylineListScopeImpl;->focalItemSize:F

    .line 70
    .line 71
    int-to-float v0, v3

    .line 72
    div-float/2addr p3, v0

    .line 73
    sub-float v2, p1, p3

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_3
    iget p3, p0, Landroidx/compose/material3/carousel/KeylineListScopeImpl;->focalItemSize:F

    .line 77
    .line 78
    int-to-float v0, v3

    .line 79
    div-float v2, p3, v0

    .line 80
    .line 81
    :goto_1
    iput v2, p0, Landroidx/compose/material3/carousel/KeylineListScopeImpl;->pivotOffset:F

    .line 82
    .line 83
    iget v1, p0, Landroidx/compose/material3/carousel/KeylineListScopeImpl;->pivotIndex:I

    .line 84
    .line 85
    iget v3, p0, Landroidx/compose/material3/carousel/KeylineListScopeImpl;->firstFocalIndex:I

    .line 86
    .line 87
    iget v5, p0, Landroidx/compose/material3/carousel/KeylineListScopeImpl;->focalItemSize:F

    .line 88
    .line 89
    iget-object v8, p0, Landroidx/compose/material3/carousel/KeylineListScopeImpl;->tmpKeylines:Ljava/util/List;

    .line 90
    .line 91
    move-object v0, p0

    .line 92
    move v6, p1

    .line 93
    move v7, p2

    .line 94
    invoke-direct/range {v0 .. v8}, Landroidx/compose/material3/carousel/KeylineListScopeImpl;->createKeylinesWithPivot(IFIIFFFLjava/util/List;)Ljava/util/List;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    new-instance p2, Landroidx/compose/material3/carousel/KeylineList;

    .line 99
    .line 100
    invoke-direct {p2, p1}, Landroidx/compose/material3/carousel/KeylineList;-><init>(Ljava/util/List;)V

    .line 101
    .line 102
    .line 103
    return-object p2
.end method

.method public final createWithPivot(FFIF)Landroidx/compose/material3/carousel/KeylineList;
    .locals 9

    .line 1
    iget v3, p0, Landroidx/compose/material3/carousel/KeylineListScopeImpl;->firstFocalIndex:I

    .line 2
    .line 3
    invoke-direct {p0}, Landroidx/compose/material3/carousel/KeylineListScopeImpl;->findLastFocalIndex()I

    .line 4
    .line 5
    .line 6
    move-result v4

    .line 7
    iget v5, p0, Landroidx/compose/material3/carousel/KeylineListScopeImpl;->focalItemSize:F

    .line 8
    .line 9
    iget-object v8, p0, Landroidx/compose/material3/carousel/KeylineListScopeImpl;->tmpKeylines:Ljava/util/List;

    .line 10
    .line 11
    move-object v0, p0

    .line 12
    move v6, p1

    .line 13
    move v7, p2

    .line 14
    move v1, p3

    .line 15
    move v2, p4

    .line 16
    invoke-direct/range {v0 .. v8}, Landroidx/compose/material3/carousel/KeylineListScopeImpl;->createKeylinesWithPivot(IFIIFFFLjava/util/List;)Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    new-instance p2, Landroidx/compose/material3/carousel/KeylineList;

    .line 21
    .line 22
    invoke-direct {p2, p1}, Landroidx/compose/material3/carousel/KeylineList;-><init>(Ljava/util/List;)V

    .line 23
    .line 24
    .line 25
    return-object p2
.end method
