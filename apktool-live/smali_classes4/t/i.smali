.class public Lt/i;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lt/f;
.implements Lu/a;
.implements Lt/l;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Z

.field public final c:La0/a;

.field public final d:Landroidx/collection/LongSparseArray;

.field public final e:Landroidx/collection/LongSparseArray;

.field public final f:Landroid/graphics/Path;

.field public final g:Ls/a;

.field public final h:Landroid/graphics/RectF;

.field public final i:Ljava/util/ArrayList;

.field public final j:Lz/g;

.field public final k:Lu/j;

.field public final l:Lu/k;

.field public final m:Lu/p;

.field public final n:Lu/p;

.field public o:Lu/x;

.field public p:Lu/x;

.field public final q:Lr/w;

.field public final r:I

.field public s:Lu/e;

.field public t:F


# direct methods
.method public constructor <init>(Lr/w;Lr/i;La0/a;Lz/e;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroidx/collection/LongSparseArray;

    .line 5
    .line 6
    invoke-direct {v0}, Landroidx/collection/LongSparseArray;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lt/i;->d:Landroidx/collection/LongSparseArray;

    .line 10
    .line 11
    new-instance v0, Landroidx/collection/LongSparseArray;

    .line 12
    .line 13
    invoke-direct {v0}, Landroidx/collection/LongSparseArray;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lt/i;->e:Landroidx/collection/LongSparseArray;

    .line 17
    .line 18
    new-instance v0, Landroid/graphics/Path;

    .line 19
    .line 20
    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lt/i;->f:Landroid/graphics/Path;

    .line 24
    .line 25
    new-instance v1, Ls/a;

    .line 26
    .line 27
    const/4 v2, 0x1

    .line 28
    invoke-direct {v1, v2}, Ls/a;-><init>(I)V

    .line 29
    .line 30
    .line 31
    iput-object v1, p0, Lt/i;->g:Ls/a;

    .line 32
    .line 33
    new-instance v1, Landroid/graphics/RectF;

    .line 34
    .line 35
    invoke-direct {v1}, Landroid/graphics/RectF;-><init>()V

    .line 36
    .line 37
    .line 38
    iput-object v1, p0, Lt/i;->h:Landroid/graphics/RectF;

    .line 39
    .line 40
    new-instance v1, Ljava/util/ArrayList;

    .line 41
    .line 42
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 43
    .line 44
    .line 45
    iput-object v1, p0, Lt/i;->i:Ljava/util/ArrayList;

    .line 46
    .line 47
    const/4 v1, 0x0

    .line 48
    iput v1, p0, Lt/i;->t:F

    .line 49
    .line 50
    iput-object p3, p0, Lt/i;->c:La0/a;

    .line 51
    .line 52
    iget-object v1, p4, Lz/e;->g:Ljava/lang/String;

    .line 53
    .line 54
    iput-object v1, p0, Lt/i;->a:Ljava/lang/String;

    .line 55
    .line 56
    iget-boolean v1, p4, Lz/e;->h:Z

    .line 57
    .line 58
    iput-boolean v1, p0, Lt/i;->b:Z

    .line 59
    .line 60
    iput-object p1, p0, Lt/i;->q:Lr/w;

    .line 61
    .line 62
    iget-object p1, p4, Lz/e;->a:Lz/g;

    .line 63
    .line 64
    iput-object p1, p0, Lt/i;->j:Lz/g;

    .line 65
    .line 66
    iget-object p1, p4, Lz/e;->b:Landroid/graphics/Path$FillType;

    .line 67
    .line 68
    invoke-virtual {v0, p1}, Landroid/graphics/Path;->setFillType(Landroid/graphics/Path$FillType;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p2}, Lr/i;->b()F

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    const/high16 p2, 0x42000000    # 32.0f

    .line 76
    .line 77
    div-float/2addr p1, p2

    .line 78
    float-to-int p1, p1

    .line 79
    iput p1, p0, Lt/i;->r:I

    .line 80
    .line 81
    iget-object p1, p4, Lz/e;->c:Ly/c;

    .line 82
    .line 83
    invoke-virtual {p1}, Ly/c;->a()Lu/e;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    move-object p2, p1

    .line 88
    check-cast p2, Lu/j;

    .line 89
    .line 90
    iput-object p2, p0, Lt/i;->k:Lu/j;

    .line 91
    .line 92
    invoke-virtual {p1, p0}, Lu/e;->a(Lu/a;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p3, p1}, La0/a;->g(Lu/e;)V

    .line 96
    .line 97
    .line 98
    iget-object p1, p4, Lz/e;->d:Ly/d;

    .line 99
    .line 100
    invoke-virtual {p1}, Ly/d;->a()Lu/e;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    move-object p2, p1

    .line 105
    check-cast p2, Lu/k;

    .line 106
    .line 107
    iput-object p2, p0, Lt/i;->l:Lu/k;

    .line 108
    .line 109
    invoke-virtual {p1, p0}, Lu/e;->a(Lu/a;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {p3, p1}, La0/a;->g(Lu/e;)V

    .line 113
    .line 114
    .line 115
    iget-object p1, p4, Lz/e;->e:Ly/f;

    .line 116
    .line 117
    invoke-virtual {p1}, Ly/f;->a()Lu/e;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    move-object p2, p1

    .line 122
    check-cast p2, Lu/p;

    .line 123
    .line 124
    iput-object p2, p0, Lt/i;->m:Lu/p;

    .line 125
    .line 126
    invoke-virtual {p1, p0}, Lu/e;->a(Lu/a;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {p3, p1}, La0/a;->g(Lu/e;)V

    .line 130
    .line 131
    .line 132
    iget-object p1, p4, Lz/e;->f:Ly/f;

    .line 133
    .line 134
    invoke-virtual {p1}, Ly/f;->a()Lu/e;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    move-object p2, p1

    .line 139
    check-cast p2, Lu/p;

    .line 140
    .line 141
    iput-object p2, p0, Lt/i;->n:Lu/p;

    .line 142
    .line 143
    invoke-virtual {p1, p0}, Lu/e;->a(Lu/a;)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {p3, p1}, La0/a;->g(Lu/e;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {p3}, La0/a;->k()Lz/a;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    if-eqz p1, :cond_0

    .line 154
    .line 155
    invoke-virtual {p3}, La0/a;->k()Lz/a;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    iget-object p1, p1, Lz/a;->a:Ly/b;

    .line 160
    .line 161
    invoke-virtual {p1}, Ly/b;->e()Lu/i;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    iput-object p1, p0, Lt/i;->s:Lu/e;

    .line 166
    .line 167
    invoke-virtual {p1, p0}, Lu/e;->a(Lu/a;)V

    .line 168
    .line 169
    .line 170
    iget-object p1, p0, Lt/i;->s:Lu/e;

    .line 171
    .line 172
    invoke-virtual {p3, p1}, La0/a;->g(Lu/e;)V

    .line 173
    .line 174
    .line 175
    :cond_0
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    iget-object v0, p0, Lt/i;->q:Lr/w;

    .line 2
    .line 3
    invoke-virtual {v0}, Lr/w;->invalidateSelf()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final b(Ljava/util/List;Ljava/util/List;)V
    .locals 2

    .line 1
    const/4 p1, 0x0

    .line 2
    :goto_0
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    if-ge p1, v0, :cond_1

    .line 7
    .line 8
    invoke-interface {p2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Lt/d;

    .line 13
    .line 14
    instance-of v1, v0, Lt/n;

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    iget-object v1, p0, Lt/i;->i:Ljava/util/ArrayList;

    .line 19
    .line 20
    check-cast v0, Lt/n;

    .line 21
    .line 22
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    :cond_0
    add-int/lit8 p1, p1, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    return-void
.end method

.method public final c(Landroid/graphics/Canvas;Landroid/graphics/Matrix;ILe0/b;)V
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p4

    .line 6
    .line 7
    iget-object v3, v0, Lt/i;->k:Lu/j;

    .line 8
    .line 9
    iget-object v4, v0, Lt/i;->n:Lu/p;

    .line 10
    .line 11
    iget-object v5, v0, Lt/i;->m:Lu/p;

    .line 12
    .line 13
    iget-object v6, v0, Lt/i;->i:Ljava/util/ArrayList;

    .line 14
    .line 15
    iget-object v7, v0, Lt/i;->f:Landroid/graphics/Path;

    .line 16
    .line 17
    iget-object v8, v0, Lt/i;->g:Ls/a;

    .line 18
    .line 19
    iget-boolean v9, v0, Lt/i;->b:Z

    .line 20
    .line 21
    if-eqz v9, :cond_0

    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    sget-object v9, Lr/d;->a:Lb0/g;

    .line 25
    .line 26
    invoke-virtual {v7}, Landroid/graphics/Path;->reset()V

    .line 27
    .line 28
    .line 29
    const/4 v9, 0x0

    .line 30
    move v10, v9

    .line 31
    :goto_0
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 32
    .line 33
    .line 34
    move-result v11

    .line 35
    if-ge v10, v11, :cond_1

    .line 36
    .line 37
    invoke-virtual {v6, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v11

    .line 41
    check-cast v11, Lt/n;

    .line 42
    .line 43
    invoke-interface {v11}, Lt/n;->getPath()Landroid/graphics/Path;

    .line 44
    .line 45
    .line 46
    move-result-object v11

    .line 47
    invoke-virtual {v7, v11, v1}, Landroid/graphics/Path;->addPath(Landroid/graphics/Path;Landroid/graphics/Matrix;)V

    .line 48
    .line 49
    .line 50
    add-int/lit8 v10, v10, 0x1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    iget-object v6, v0, Lt/i;->h:Landroid/graphics/RectF;

    .line 54
    .line 55
    invoke-virtual {v7, v6, v9}, Landroid/graphics/Path;->computeBounds(Landroid/graphics/RectF;Z)V

    .line 56
    .line 57
    .line 58
    iget-object v6, v0, Lt/i;->j:Lz/g;

    .line 59
    .line 60
    sget-object v10, Lz/g;->j:Lz/g;

    .line 61
    .line 62
    const/high16 v11, 0x3f800000    # 1.0f

    .line 63
    .line 64
    const/4 v12, 0x2

    .line 65
    if-ne v6, v10, :cond_4

    .line 66
    .line 67
    invoke-virtual {v0}, Lt/i;->h()I

    .line 68
    .line 69
    .line 70
    move-result v6

    .line 71
    iget-object v10, v0, Lt/i;->d:Landroidx/collection/LongSparseArray;

    .line 72
    .line 73
    const/4 v15, 0x0

    .line 74
    const/16 v16, 0x1

    .line 75
    .line 76
    int-to-long v13, v6

    .line 77
    invoke-virtual {v10, v13, v14}, Landroidx/collection/LongSparseArray;->get(J)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v6

    .line 81
    check-cast v6, Landroid/graphics/LinearGradient;

    .line 82
    .line 83
    if-eqz v6, :cond_2

    .line 84
    .line 85
    goto/16 :goto_3

    .line 86
    .line 87
    :cond_2
    invoke-virtual {v5}, Lu/e;->f()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v5

    .line 91
    check-cast v5, Landroid/graphics/PointF;

    .line 92
    .line 93
    invoke-virtual {v4}, Lu/e;->f()Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v4

    .line 97
    check-cast v4, Landroid/graphics/PointF;

    .line 98
    .line 99
    invoke-virtual {v3}, Lu/e;->f()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    check-cast v3, Lz/d;

    .line 104
    .line 105
    iget-object v6, v3, Lz/d;->b:[I

    .line 106
    .line 107
    invoke-virtual {v0, v6}, Lt/i;->g([I)[I

    .line 108
    .line 109
    .line 110
    move-result-object v6

    .line 111
    iget-object v3, v3, Lz/d;->a:[F

    .line 112
    .line 113
    move/from16 v17, v9

    .line 114
    .line 115
    array-length v9, v6

    .line 116
    if-ge v9, v12, :cond_3

    .line 117
    .line 118
    new-array v3, v12, [I

    .line 119
    .line 120
    aget v9, v6, v17

    .line 121
    .line 122
    aput v9, v3, v17

    .line 123
    .line 124
    aget v6, v6, v17

    .line 125
    .line 126
    aput v6, v3, v16

    .line 127
    .line 128
    new-array v6, v12, [F

    .line 129
    .line 130
    aput v15, v6, v17

    .line 131
    .line 132
    aput v11, v6, v16

    .line 133
    .line 134
    move-object/from16 v23, v3

    .line 135
    .line 136
    move-object/from16 v24, v6

    .line 137
    .line 138
    goto :goto_1

    .line 139
    :cond_3
    move-object/from16 v24, v3

    .line 140
    .line 141
    move-object/from16 v23, v6

    .line 142
    .line 143
    :goto_1
    new-instance v18, Landroid/graphics/LinearGradient;

    .line 144
    .line 145
    iget v3, v5, Landroid/graphics/PointF;->x:F

    .line 146
    .line 147
    iget v5, v5, Landroid/graphics/PointF;->y:F

    .line 148
    .line 149
    iget v6, v4, Landroid/graphics/PointF;->x:F

    .line 150
    .line 151
    iget v4, v4, Landroid/graphics/PointF;->y:F

    .line 152
    .line 153
    sget-object v25, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 154
    .line 155
    move/from16 v19, v3

    .line 156
    .line 157
    move/from16 v22, v4

    .line 158
    .line 159
    move/from16 v20, v5

    .line 160
    .line 161
    move/from16 v21, v6

    .line 162
    .line 163
    invoke-direct/range {v18 .. v25}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 164
    .line 165
    .line 166
    move-object/from16 v6, v18

    .line 167
    .line 168
    invoke-virtual {v10, v13, v14, v6}, Landroidx/collection/LongSparseArray;->put(JLjava/lang/Object;)V

    .line 169
    .line 170
    .line 171
    goto/16 :goto_3

    .line 172
    .line 173
    :cond_4
    move/from16 v17, v9

    .line 174
    .line 175
    const/4 v15, 0x0

    .line 176
    const/16 v16, 0x1

    .line 177
    .line 178
    invoke-virtual {v0}, Lt/i;->h()I

    .line 179
    .line 180
    .line 181
    move-result v6

    .line 182
    iget-object v9, v0, Lt/i;->e:Landroidx/collection/LongSparseArray;

    .line 183
    .line 184
    int-to-long v13, v6

    .line 185
    invoke-virtual {v9, v13, v14}, Landroidx/collection/LongSparseArray;->get(J)Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object v6

    .line 189
    check-cast v6, Landroid/graphics/RadialGradient;

    .line 190
    .line 191
    if-eqz v6, :cond_5

    .line 192
    .line 193
    goto :goto_3

    .line 194
    :cond_5
    invoke-virtual {v5}, Lu/e;->f()Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v5

    .line 198
    check-cast v5, Landroid/graphics/PointF;

    .line 199
    .line 200
    invoke-virtual {v4}, Lu/e;->f()Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object v4

    .line 204
    check-cast v4, Landroid/graphics/PointF;

    .line 205
    .line 206
    invoke-virtual {v3}, Lu/e;->f()Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object v3

    .line 210
    check-cast v3, Lz/d;

    .line 211
    .line 212
    iget-object v6, v3, Lz/d;->b:[I

    .line 213
    .line 214
    invoke-virtual {v0, v6}, Lt/i;->g([I)[I

    .line 215
    .line 216
    .line 217
    move-result-object v6

    .line 218
    iget-object v3, v3, Lz/d;->a:[F

    .line 219
    .line 220
    array-length v10, v6

    .line 221
    if-ge v10, v12, :cond_6

    .line 222
    .line 223
    new-array v3, v12, [I

    .line 224
    .line 225
    aget v10, v6, v17

    .line 226
    .line 227
    aput v10, v3, v17

    .line 228
    .line 229
    aget v6, v6, v17

    .line 230
    .line 231
    aput v6, v3, v16

    .line 232
    .line 233
    new-array v6, v12, [F

    .line 234
    .line 235
    aput v15, v6, v17

    .line 236
    .line 237
    aput v11, v6, v16

    .line 238
    .line 239
    move-object/from16 v22, v3

    .line 240
    .line 241
    move-object/from16 v23, v6

    .line 242
    .line 243
    goto :goto_2

    .line 244
    :cond_6
    move-object/from16 v23, v3

    .line 245
    .line 246
    move-object/from16 v22, v6

    .line 247
    .line 248
    :goto_2
    iget v3, v5, Landroid/graphics/PointF;->x:F

    .line 249
    .line 250
    iget v5, v5, Landroid/graphics/PointF;->y:F

    .line 251
    .line 252
    iget v6, v4, Landroid/graphics/PointF;->x:F

    .line 253
    .line 254
    iget v4, v4, Landroid/graphics/PointF;->y:F

    .line 255
    .line 256
    sub-float/2addr v6, v3

    .line 257
    float-to-double v10, v6

    .line 258
    sub-float/2addr v4, v5

    .line 259
    move/from16 v19, v3

    .line 260
    .line 261
    float-to-double v3, v4

    .line 262
    invoke-static {v10, v11, v3, v4}, Ljava/lang/Math;->hypot(DD)D

    .line 263
    .line 264
    .line 265
    move-result-wide v3

    .line 266
    double-to-float v3, v3

    .line 267
    cmpg-float v4, v3, v15

    .line 268
    .line 269
    if-gtz v4, :cond_7

    .line 270
    .line 271
    const v3, 0x3a83126f    # 0.001f

    .line 272
    .line 273
    .line 274
    :cond_7
    move/from16 v21, v3

    .line 275
    .line 276
    new-instance v18, Landroid/graphics/RadialGradient;

    .line 277
    .line 278
    sget-object v24, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 279
    .line 280
    move/from16 v20, v5

    .line 281
    .line 282
    invoke-direct/range {v18 .. v24}, Landroid/graphics/RadialGradient;-><init>(FFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 283
    .line 284
    .line 285
    move-object/from16 v3, v18

    .line 286
    .line 287
    invoke-virtual {v9, v13, v14, v3}, Landroidx/collection/LongSparseArray;->put(JLjava/lang/Object;)V

    .line 288
    .line 289
    .line 290
    move-object v6, v3

    .line 291
    :goto_3
    invoke-virtual {v6, v1}, Landroid/graphics/Shader;->setLocalMatrix(Landroid/graphics/Matrix;)V

    .line 292
    .line 293
    .line 294
    invoke-virtual {v8, v6}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 295
    .line 296
    .line 297
    iget-object v1, v0, Lt/i;->o:Lu/x;

    .line 298
    .line 299
    if-eqz v1, :cond_8

    .line 300
    .line 301
    invoke-virtual {v1}, Lu/x;->f()Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    move-result-object v1

    .line 305
    check-cast v1, Landroid/graphics/ColorFilter;

    .line 306
    .line 307
    invoke-virtual {v8, v1}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 308
    .line 309
    .line 310
    :cond_8
    iget-object v1, v0, Lt/i;->s:Lu/e;

    .line 311
    .line 312
    if-eqz v1, :cond_b

    .line 313
    .line 314
    invoke-virtual {v1}, Lu/e;->f()Ljava/lang/Object;

    .line 315
    .line 316
    .line 317
    move-result-object v1

    .line 318
    check-cast v1, Ljava/lang/Float;

    .line 319
    .line 320
    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    .line 321
    .line 322
    .line 323
    move-result v1

    .line 324
    cmpl-float v3, v1, v15

    .line 325
    .line 326
    if-nez v3, :cond_9

    .line 327
    .line 328
    const/4 v3, 0x0

    .line 329
    invoke-virtual {v8, v3}, Landroid/graphics/Paint;->setMaskFilter(Landroid/graphics/MaskFilter;)Landroid/graphics/MaskFilter;

    .line 330
    .line 331
    .line 332
    goto :goto_4

    .line 333
    :cond_9
    iget v3, v0, Lt/i;->t:F

    .line 334
    .line 335
    cmpl-float v3, v1, v3

    .line 336
    .line 337
    if-eqz v3, :cond_a

    .line 338
    .line 339
    new-instance v3, Landroid/graphics/BlurMaskFilter;

    .line 340
    .line 341
    sget-object v4, Landroid/graphics/BlurMaskFilter$Blur;->NORMAL:Landroid/graphics/BlurMaskFilter$Blur;

    .line 342
    .line 343
    invoke-direct {v3, v1, v4}, Landroid/graphics/BlurMaskFilter;-><init>(FLandroid/graphics/BlurMaskFilter$Blur;)V

    .line 344
    .line 345
    .line 346
    invoke-virtual {v8, v3}, Landroid/graphics/Paint;->setMaskFilter(Landroid/graphics/MaskFilter;)Landroid/graphics/MaskFilter;

    .line 347
    .line 348
    .line 349
    :cond_a
    :goto_4
    iput v1, v0, Lt/i;->t:F

    .line 350
    .line 351
    :cond_b
    iget-object v1, v0, Lt/i;->l:Lu/k;

    .line 352
    .line 353
    invoke-virtual {v1}, Lu/e;->f()Ljava/lang/Object;

    .line 354
    .line 355
    .line 356
    move-result-object v1

    .line 357
    check-cast v1, Ljava/lang/Integer;

    .line 358
    .line 359
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 360
    .line 361
    .line 362
    move-result v1

    .line 363
    int-to-float v1, v1

    .line 364
    const/high16 v3, 0x42c80000    # 100.0f

    .line 365
    .line 366
    div-float/2addr v1, v3

    .line 367
    move/from16 v3, p3

    .line 368
    .line 369
    int-to-float v3, v3

    .line 370
    mul-float/2addr v3, v1

    .line 371
    float-to-int v3, v3

    .line 372
    invoke-static {v3}, Le0/i;->c(I)I

    .line 373
    .line 374
    .line 375
    move-result v3

    .line 376
    invoke-virtual {v8, v3}, Ls/a;->setAlpha(I)V

    .line 377
    .line 378
    .line 379
    if-eqz v2, :cond_c

    .line 380
    .line 381
    const/high16 v3, 0x437f0000    # 255.0f

    .line 382
    .line 383
    mul-float/2addr v1, v3

    .line 384
    float-to-int v1, v1

    .line 385
    invoke-virtual {v2, v1, v8}, Le0/b;->a(ILs/a;)V

    .line 386
    .line 387
    .line 388
    :cond_c
    move-object/from16 v1, p1

    .line 389
    .line 390
    invoke-virtual {v1, v7, v8}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 391
    .line 392
    .line 393
    sget-object v1, Lr/d;->a:Lb0/g;

    .line 394
    .line 395
    return-void
.end method

.method public final d(Lx/f;ILjava/util/ArrayList;Lx/f;)V
    .locals 0

    .line 1
    invoke-static {p1, p2, p3, p4, p0}, Le0/i;->g(Lx/f;ILjava/util/ArrayList;Lx/f;Lt/l;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final e(Lf0/c;Ljava/lang/Object;)V
    .locals 2

    .line 1
    sget-object v0, Lr/a0;->a:Landroid/graphics/PointF;

    .line 2
    .line 3
    const/4 v0, 0x4

    .line 4
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-ne p2, v0, :cond_0

    .line 9
    .line 10
    iget-object p2, p0, Lt/i;->l:Lu/k;

    .line 11
    .line 12
    invoke-virtual {p2, p1}, Lu/e;->k(Lf0/c;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    sget-object v0, Lr/a0;->I:Landroid/graphics/ColorFilter;

    .line 17
    .line 18
    iget-object v1, p0, Lt/i;->c:La0/a;

    .line 19
    .line 20
    if-ne p2, v0, :cond_2

    .line 21
    .line 22
    iget-object p2, p0, Lt/i;->o:Lu/x;

    .line 23
    .line 24
    if-eqz p2, :cond_1

    .line 25
    .line 26
    invoke-virtual {v1, p2}, La0/a;->n(Lu/e;)V

    .line 27
    .line 28
    .line 29
    :cond_1
    new-instance p2, Lu/x;

    .line 30
    .line 31
    invoke-direct {p2, p1}, Lu/x;-><init>(Lf0/c;)V

    .line 32
    .line 33
    .line 34
    iput-object p2, p0, Lt/i;->o:Lu/x;

    .line 35
    .line 36
    invoke-virtual {p2, p0}, Lu/e;->a(Lu/a;)V

    .line 37
    .line 38
    .line 39
    iget-object p1, p0, Lt/i;->o:Lu/x;

    .line 40
    .line 41
    invoke-virtual {v1, p1}, La0/a;->g(Lu/e;)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_2
    sget-object v0, Lr/a0;->J:[Ljava/lang/Integer;

    .line 46
    .line 47
    if-ne p2, v0, :cond_4

    .line 48
    .line 49
    iget-object p2, p0, Lt/i;->p:Lu/x;

    .line 50
    .line 51
    if-eqz p2, :cond_3

    .line 52
    .line 53
    invoke-virtual {v1, p2}, La0/a;->n(Lu/e;)V

    .line 54
    .line 55
    .line 56
    :cond_3
    iget-object p2, p0, Lt/i;->d:Landroidx/collection/LongSparseArray;

    .line 57
    .line 58
    invoke-virtual {p2}, Landroidx/collection/LongSparseArray;->clear()V

    .line 59
    .line 60
    .line 61
    iget-object p2, p0, Lt/i;->e:Landroidx/collection/LongSparseArray;

    .line 62
    .line 63
    invoke-virtual {p2}, Landroidx/collection/LongSparseArray;->clear()V

    .line 64
    .line 65
    .line 66
    new-instance p2, Lu/x;

    .line 67
    .line 68
    invoke-direct {p2, p1}, Lu/x;-><init>(Lf0/c;)V

    .line 69
    .line 70
    .line 71
    iput-object p2, p0, Lt/i;->p:Lu/x;

    .line 72
    .line 73
    invoke-virtual {p2, p0}, Lu/e;->a(Lu/a;)V

    .line 74
    .line 75
    .line 76
    iget-object p1, p0, Lt/i;->p:Lu/x;

    .line 77
    .line 78
    invoke-virtual {v1, p1}, La0/a;->g(Lu/e;)V

    .line 79
    .line 80
    .line 81
    return-void

    .line 82
    :cond_4
    sget-object v0, Lr/a0;->e:Ljava/lang/Float;

    .line 83
    .line 84
    if-ne p2, v0, :cond_6

    .line 85
    .line 86
    iget-object p2, p0, Lt/i;->s:Lu/e;

    .line 87
    .line 88
    if-eqz p2, :cond_5

    .line 89
    .line 90
    invoke-virtual {p2, p1}, Lu/e;->k(Lf0/c;)V

    .line 91
    .line 92
    .line 93
    return-void

    .line 94
    :cond_5
    new-instance p2, Lu/x;

    .line 95
    .line 96
    invoke-direct {p2, p1}, Lu/x;-><init>(Lf0/c;)V

    .line 97
    .line 98
    .line 99
    iput-object p2, p0, Lt/i;->s:Lu/e;

    .line 100
    .line 101
    invoke-virtual {p2, p0}, Lu/e;->a(Lu/a;)V

    .line 102
    .line 103
    .line 104
    iget-object p1, p0, Lt/i;->s:Lu/e;

    .line 105
    .line 106
    invoke-virtual {v1, p1}, La0/a;->g(Lu/e;)V

    .line 107
    .line 108
    .line 109
    :cond_6
    return-void
.end method

.method public final f(Landroid/graphics/RectF;Landroid/graphics/Matrix;Z)V
    .locals 4

    .line 1
    iget-object p3, p0, Lt/i;->f:Landroid/graphics/Path;

    .line 2
    .line 3
    invoke-virtual {p3}, Landroid/graphics/Path;->reset()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    move v1, v0

    .line 8
    :goto_0
    iget-object v2, p0, Lt/i;->i:Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    if-ge v1, v3, :cond_0

    .line 15
    .line 16
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    check-cast v2, Lt/n;

    .line 21
    .line 22
    invoke-interface {v2}, Lt/n;->getPath()Landroid/graphics/Path;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {p3, v2, p2}, Landroid/graphics/Path;->addPath(Landroid/graphics/Path;Landroid/graphics/Matrix;)V

    .line 27
    .line 28
    .line 29
    add-int/lit8 v1, v1, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-virtual {p3, p1, v0}, Landroid/graphics/Path;->computeBounds(Landroid/graphics/RectF;Z)V

    .line 33
    .line 34
    .line 35
    iget p2, p1, Landroid/graphics/RectF;->left:F

    .line 36
    .line 37
    const/high16 p3, 0x3f800000    # 1.0f

    .line 38
    .line 39
    sub-float/2addr p2, p3

    .line 40
    iget v0, p1, Landroid/graphics/RectF;->top:F

    .line 41
    .line 42
    sub-float/2addr v0, p3

    .line 43
    iget v1, p1, Landroid/graphics/RectF;->right:F

    .line 44
    .line 45
    add-float/2addr v1, p3

    .line 46
    iget v2, p1, Landroid/graphics/RectF;->bottom:F

    .line 47
    .line 48
    add-float/2addr v2, p3

    .line 49
    invoke-virtual {p1, p2, v0, v1, v2}, Landroid/graphics/RectF;->set(FFFF)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public final g([I)[I
    .locals 4

    .line 1
    iget-object v0, p0, Lt/i;->p:Lu/x;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Lu/x;->f()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, [Ljava/lang/Integer;

    .line 10
    .line 11
    array-length v1, p1

    .line 12
    array-length v2, v0

    .line 13
    const/4 v3, 0x0

    .line 14
    if-ne v1, v2, :cond_0

    .line 15
    .line 16
    :goto_0
    array-length v1, p1

    .line 17
    if-ge v3, v1, :cond_1

    .line 18
    .line 19
    aget-object v1, v0, v3

    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    aput v1, p1, v3

    .line 26
    .line 27
    add-int/lit8 v3, v3, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    array-length p1, v0

    .line 31
    new-array p1, p1, [I

    .line 32
    .line 33
    :goto_1
    array-length v1, v0

    .line 34
    if-ge v3, v1, :cond_1

    .line 35
    .line 36
    aget-object v1, v0, v3

    .line 37
    .line 38
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    aput v1, p1, v3

    .line 43
    .line 44
    add-int/lit8 v3, v3, 0x1

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    return-object p1
.end method

.method public final getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lt/i;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final h()I
    .locals 4

    .line 1
    iget-object v0, p0, Lt/i;->m:Lu/p;

    .line 2
    .line 3
    iget v0, v0, Lu/e;->d:F

    .line 4
    .line 5
    iget v1, p0, Lt/i;->r:I

    .line 6
    .line 7
    int-to-float v1, v1

    .line 8
    mul-float/2addr v0, v1

    .line 9
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    iget-object v2, p0, Lt/i;->n:Lu/p;

    .line 14
    .line 15
    iget v2, v2, Lu/e;->d:F

    .line 16
    .line 17
    mul-float/2addr v2, v1

    .line 18
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    iget-object v3, p0, Lt/i;->k:Lu/j;

    .line 23
    .line 24
    iget v3, v3, Lu/e;->d:F

    .line 25
    .line 26
    mul-float/2addr v3, v1

    .line 27
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    const/16 v3, 0x20f

    .line 34
    .line 35
    mul-int/2addr v3, v0

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/16 v3, 0x11

    .line 38
    .line 39
    :goto_0
    if-eqz v2, :cond_1

    .line 40
    .line 41
    mul-int/lit8 v3, v3, 0x1f

    .line 42
    .line 43
    mul-int/2addr v3, v2

    .line 44
    :cond_1
    if-eqz v1, :cond_2

    .line 45
    .line 46
    mul-int/lit8 v3, v3, 0x1f

    .line 47
    .line 48
    mul-int/2addr v3, v1

    .line 49
    :cond_2
    return v3
.end method
