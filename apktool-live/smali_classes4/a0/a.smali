.class public abstract La0/a;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lt/f;
.implements Lu/a;
.implements Lx/g;


# instance fields
.field public A:F

.field public B:Landroid/graphics/BlurMaskFilter;

.field public C:Ls/a;

.field public final a:Landroid/graphics/Path;

.field public final b:Landroid/graphics/Matrix;

.field public final c:Landroid/graphics/Matrix;

.field public final d:Ls/a;

.field public final e:Ls/a;

.field public final f:Ls/a;

.field public final g:Ls/a;

.field public final h:Ls/a;

.field public final i:Landroid/graphics/RectF;

.field public final j:Landroid/graphics/RectF;

.field public final k:Landroid/graphics/RectF;

.field public final l:Landroid/graphics/RectF;

.field public final m:Landroid/graphics/RectF;

.field public final n:Landroid/graphics/Matrix;

.field public final o:Lr/w;

.field public final p:La0/f;

.field public final q:Lu/m;

.field public final r:Lu/i;

.field public s:La0/a;

.field public t:La0/a;

.field public u:Ljava/util/List;

.field public final v:Ljava/util/ArrayList;

.field public final w:Lu/w;

.field public x:Z

.field public y:Z

.field public z:Ls/a;


# direct methods
.method public constructor <init>(Lr/w;La0/f;)V
    .locals 6

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/graphics/Path;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, La0/a;->a:Landroid/graphics/Path;

    .line 10
    .line 11
    new-instance v0, Landroid/graphics/Matrix;

    .line 12
    .line 13
    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, La0/a;->b:Landroid/graphics/Matrix;

    .line 17
    .line 18
    new-instance v0, Landroid/graphics/Matrix;

    .line 19
    .line 20
    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, La0/a;->c:Landroid/graphics/Matrix;

    .line 24
    .line 25
    new-instance v0, Ls/a;

    .line 26
    .line 27
    const/4 v1, 0x1

    .line 28
    invoke-direct {v0, v1}, Ls/a;-><init>(I)V

    .line 29
    .line 30
    .line 31
    iput-object v0, p0, La0/a;->d:Ls/a;

    .line 32
    .line 33
    new-instance v0, Ls/a;

    .line 34
    .line 35
    sget-object v2, Landroid/graphics/PorterDuff$Mode;->DST_IN:Landroid/graphics/PorterDuff$Mode;

    .line 36
    .line 37
    invoke-direct {v0, v1, v2}, Ls/a;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    .line 38
    .line 39
    .line 40
    iput-object v0, p0, La0/a;->e:Ls/a;

    .line 41
    .line 42
    new-instance v0, Ls/a;

    .line 43
    .line 44
    sget-object v3, Landroid/graphics/PorterDuff$Mode;->DST_OUT:Landroid/graphics/PorterDuff$Mode;

    .line 45
    .line 46
    invoke-direct {v0, v1, v3}, Ls/a;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    .line 47
    .line 48
    .line 49
    iput-object v0, p0, La0/a;->f:Ls/a;

    .line 50
    .line 51
    new-instance v0, Ls/a;

    .line 52
    .line 53
    invoke-direct {v0, v1}, Ls/a;-><init>(I)V

    .line 54
    .line 55
    .line 56
    iput-object v0, p0, La0/a;->g:Ls/a;

    .line 57
    .line 58
    new-instance v4, Ls/a;

    .line 59
    .line 60
    sget-object v5, Landroid/graphics/PorterDuff$Mode;->CLEAR:Landroid/graphics/PorterDuff$Mode;

    .line 61
    .line 62
    invoke-direct {v4, v5}, Ls/a;-><init>(Landroid/graphics/PorterDuff$Mode;)V

    .line 63
    .line 64
    .line 65
    iput-object v4, p0, La0/a;->h:Ls/a;

    .line 66
    .line 67
    new-instance v4, Landroid/graphics/RectF;

    .line 68
    .line 69
    invoke-direct {v4}, Landroid/graphics/RectF;-><init>()V

    .line 70
    .line 71
    .line 72
    iput-object v4, p0, La0/a;->i:Landroid/graphics/RectF;

    .line 73
    .line 74
    new-instance v4, Landroid/graphics/RectF;

    .line 75
    .line 76
    invoke-direct {v4}, Landroid/graphics/RectF;-><init>()V

    .line 77
    .line 78
    .line 79
    iput-object v4, p0, La0/a;->j:Landroid/graphics/RectF;

    .line 80
    .line 81
    new-instance v4, Landroid/graphics/RectF;

    .line 82
    .line 83
    invoke-direct {v4}, Landroid/graphics/RectF;-><init>()V

    .line 84
    .line 85
    .line 86
    iput-object v4, p0, La0/a;->k:Landroid/graphics/RectF;

    .line 87
    .line 88
    new-instance v4, Landroid/graphics/RectF;

    .line 89
    .line 90
    invoke-direct {v4}, Landroid/graphics/RectF;-><init>()V

    .line 91
    .line 92
    .line 93
    iput-object v4, p0, La0/a;->l:Landroid/graphics/RectF;

    .line 94
    .line 95
    new-instance v4, Landroid/graphics/RectF;

    .line 96
    .line 97
    invoke-direct {v4}, Landroid/graphics/RectF;-><init>()V

    .line 98
    .line 99
    .line 100
    iput-object v4, p0, La0/a;->m:Landroid/graphics/RectF;

    .line 101
    .line 102
    new-instance v4, Landroid/graphics/Matrix;

    .line 103
    .line 104
    invoke-direct {v4}, Landroid/graphics/Matrix;-><init>()V

    .line 105
    .line 106
    .line 107
    iput-object v4, p0, La0/a;->n:Landroid/graphics/Matrix;

    .line 108
    .line 109
    new-instance v4, Ljava/util/ArrayList;

    .line 110
    .line 111
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 112
    .line 113
    .line 114
    iput-object v4, p0, La0/a;->v:Ljava/util/ArrayList;

    .line 115
    .line 116
    iput-boolean v1, p0, La0/a;->x:Z

    .line 117
    .line 118
    const/4 v4, 0x0

    .line 119
    iput v4, p0, La0/a;->A:F

    .line 120
    .line 121
    iput-object p1, p0, La0/a;->o:Lr/w;

    .line 122
    .line 123
    iput-object p2, p0, La0/a;->p:La0/f;

    .line 124
    .line 125
    iget-object p1, p2, La0/f;->c:Ljava/lang/String;

    .line 126
    .line 127
    iget-object p1, p2, La0/f;->h:Ljava/util/List;

    .line 128
    .line 129
    iget-object v4, p2, La0/f;->u:La0/e;

    .line 130
    .line 131
    sget-object v5, La0/e;->k:La0/e;

    .line 132
    .line 133
    if-ne v4, v5, :cond_0

    .line 134
    .line 135
    new-instance v2, Landroid/graphics/PorterDuffXfermode;

    .line 136
    .line 137
    invoke-direct {v2, v3}, Landroid/graphics/PorterDuffXfermode;-><init>(Landroid/graphics/PorterDuff$Mode;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setXfermode(Landroid/graphics/Xfermode;)Landroid/graphics/Xfermode;

    .line 141
    .line 142
    .line 143
    goto :goto_0

    .line 144
    :cond_0
    new-instance v3, Landroid/graphics/PorterDuffXfermode;

    .line 145
    .line 146
    invoke-direct {v3, v2}, Landroid/graphics/PorterDuffXfermode;-><init>(Landroid/graphics/PorterDuff$Mode;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setXfermode(Landroid/graphics/Xfermode;)Landroid/graphics/Xfermode;

    .line 150
    .line 151
    .line 152
    :goto_0
    iget-object p2, p2, La0/f;->i:Ly/n;

    .line 153
    .line 154
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 155
    .line 156
    .line 157
    new-instance v0, Lu/w;

    .line 158
    .line 159
    invoke-direct {v0, p2}, Lu/w;-><init>(Ly/n;)V

    .line 160
    .line 161
    .line 162
    iput-object v0, p0, La0/a;->w:Lu/w;

    .line 163
    .line 164
    invoke-virtual {v0, p0}, Lu/w;->b(Lu/a;)V

    .line 165
    .line 166
    .line 167
    const/4 p2, 0x0

    .line 168
    if-eqz p1, :cond_2

    .line 169
    .line 170
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 171
    .line 172
    .line 173
    move-result v0

    .line 174
    if-nez v0, :cond_2

    .line 175
    .line 176
    new-instance v0, Lu/m;

    .line 177
    .line 178
    invoke-direct {v0, p1}, Lu/m;-><init>(Ljava/util/List;)V

    .line 179
    .line 180
    .line 181
    iput-object v0, p0, La0/a;->q:Lu/m;

    .line 182
    .line 183
    iget-object p1, v0, Lu/m;->a:Ljava/util/ArrayList;

    .line 184
    .line 185
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 186
    .line 187
    .line 188
    move-result v0

    .line 189
    move v2, p2

    .line 190
    :goto_1
    if-ge v2, v0, :cond_1

    .line 191
    .line 192
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object v3

    .line 196
    add-int/lit8 v2, v2, 0x1

    .line 197
    .line 198
    check-cast v3, Lu/e;

    .line 199
    .line 200
    invoke-virtual {v3, p0}, Lu/e;->a(Lu/a;)V

    .line 201
    .line 202
    .line 203
    goto :goto_1

    .line 204
    :cond_1
    iget-object p1, p0, La0/a;->q:Lu/m;

    .line 205
    .line 206
    iget-object p1, p1, Lu/m;->b:Ljava/util/ArrayList;

    .line 207
    .line 208
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 209
    .line 210
    .line 211
    move-result v0

    .line 212
    move v2, p2

    .line 213
    :goto_2
    if-ge v2, v0, :cond_2

    .line 214
    .line 215
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object v3

    .line 219
    add-int/lit8 v2, v2, 0x1

    .line 220
    .line 221
    check-cast v3, Lu/e;

    .line 222
    .line 223
    invoke-virtual {p0, v3}, La0/a;->g(Lu/e;)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {v3, p0}, Lu/e;->a(Lu/a;)V

    .line 227
    .line 228
    .line 229
    goto :goto_2

    .line 230
    :cond_2
    iget-object p1, p0, La0/a;->p:La0/f;

    .line 231
    .line 232
    iget-object v0, p1, La0/f;->t:Ljava/util/List;

    .line 233
    .line 234
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 235
    .line 236
    .line 237
    move-result v0

    .line 238
    if-nez v0, :cond_5

    .line 239
    .line 240
    new-instance v0, Lu/i;

    .line 241
    .line 242
    iget-object p1, p1, La0/f;->t:Ljava/util/List;

    .line 243
    .line 244
    invoke-direct {v0, p1}, Lu/i;-><init>(Ljava/util/List;)V

    .line 245
    .line 246
    .line 247
    iput-object v0, p0, La0/a;->r:Lu/i;

    .line 248
    .line 249
    iput-boolean v1, v0, Lu/e;->b:Z

    .line 250
    .line 251
    new-instance p1, Lu/v;

    .line 252
    .line 253
    const/4 v2, 0x3

    .line 254
    invoke-direct {p1, p0, v2}, Lu/v;-><init>(Ljava/lang/Object;I)V

    .line 255
    .line 256
    .line 257
    invoke-virtual {v0, p1}, Lu/e;->a(Lu/a;)V

    .line 258
    .line 259
    .line 260
    iget-object p1, p0, La0/a;->r:Lu/i;

    .line 261
    .line 262
    invoke-virtual {p1}, Lu/e;->f()Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object p1

    .line 266
    check-cast p1, Ljava/lang/Float;

    .line 267
    .line 268
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 269
    .line 270
    .line 271
    move-result p1

    .line 272
    const/high16 v0, 0x3f800000    # 1.0f

    .line 273
    .line 274
    cmpl-float p1, p1, v0

    .line 275
    .line 276
    if-nez p1, :cond_3

    .line 277
    .line 278
    goto :goto_3

    .line 279
    :cond_3
    move v1, p2

    .line 280
    :goto_3
    iget-boolean p1, p0, La0/a;->x:Z

    .line 281
    .line 282
    if-eq v1, p1, :cond_4

    .line 283
    .line 284
    iput-boolean v1, p0, La0/a;->x:Z

    .line 285
    .line 286
    iget-object p1, p0, La0/a;->o:Lr/w;

    .line 287
    .line 288
    invoke-virtual {p1}, Lr/w;->invalidateSelf()V

    .line 289
    .line 290
    .line 291
    :cond_4
    iget-object p1, p0, La0/a;->r:Lu/i;

    .line 292
    .line 293
    invoke-virtual {p0, p1}, La0/a;->g(Lu/e;)V

    .line 294
    .line 295
    .line 296
    return-void

    .line 297
    :cond_5
    iget-boolean p1, p0, La0/a;->x:Z

    .line 298
    .line 299
    if-eq v1, p1, :cond_6

    .line 300
    .line 301
    iput-boolean v1, p0, La0/a;->x:Z

    .line 302
    .line 303
    iget-object p1, p0, La0/a;->o:Lr/w;

    .line 304
    .line 305
    invoke-virtual {p1}, Lr/w;->invalidateSelf()V

    .line 306
    .line 307
    .line 308
    :cond_6
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    iget-object v0, p0, La0/a;->o:Lr/w;

    .line 2
    .line 3
    invoke-virtual {v0}, Lr/w;->invalidateSelf()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final b(Ljava/util/List;Ljava/util/List;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final c(Landroid/graphics/Canvas;Landroid/graphics/Matrix;ILe0/b;)V
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v7, p2

    .line 6
    .line 7
    move/from16 v8, p3

    .line 8
    .line 9
    move-object/from16 v9, p4

    .line 10
    .line 11
    iget-object v10, v0, La0/a;->q:Lu/m;

    .line 12
    .line 13
    iget-object v11, v0, La0/a;->a:Landroid/graphics/Path;

    .line 14
    .line 15
    iget-object v2, v0, La0/a;->j:Landroid/graphics/RectF;

    .line 16
    .line 17
    iget-object v3, v0, La0/a;->w:Lu/w;

    .line 18
    .line 19
    iget-object v12, v0, La0/a;->d:Ls/a;

    .line 20
    .line 21
    iget-object v4, v0, La0/a;->c:Landroid/graphics/Matrix;

    .line 22
    .line 23
    iget-object v5, v0, La0/a;->p:La0/f;

    .line 24
    .line 25
    iget-object v13, v0, La0/a;->b:Landroid/graphics/Matrix;

    .line 26
    .line 27
    iget-object v14, v0, La0/a;->i:Landroid/graphics/RectF;

    .line 28
    .line 29
    sget-object v6, Lr/d;->a:Lb0/g;

    .line 30
    .line 31
    iget-boolean v6, v0, La0/a;->x:Z

    .line 32
    .line 33
    if-eqz v6, :cond_2c

    .line 34
    .line 35
    iget-boolean v6, v5, La0/f;->v:Z

    .line 36
    .line 37
    iget-object v15, v5, La0/f;->y:Lz/h;

    .line 38
    .line 39
    if-eqz v6, :cond_0

    .line 40
    .line 41
    goto/16 :goto_13

    .line 42
    .line 43
    :cond_0
    invoke-virtual {v0}, La0/a;->h()V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v13}, Landroid/graphics/Matrix;->reset()V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v13, v7}, Landroid/graphics/Matrix;->set(Landroid/graphics/Matrix;)V

    .line 50
    .line 51
    .line 52
    iget-object v6, v0, La0/a;->u:Ljava/util/List;

    .line 53
    .line 54
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 55
    .line 56
    .line 57
    move-result v6

    .line 58
    move/from16 v16, v6

    .line 59
    .line 60
    const/4 v6, 0x1

    .line 61
    add-int/lit8 v16, v16, -0x1

    .line 62
    .line 63
    move/from16 v6, v16

    .line 64
    .line 65
    :goto_0
    if-ltz v6, :cond_1

    .line 66
    .line 67
    move-object/from16 v16, v12

    .line 68
    .line 69
    iget-object v12, v0, La0/a;->u:Ljava/util/List;

    .line 70
    .line 71
    invoke-interface {v12, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v12

    .line 75
    check-cast v12, La0/a;

    .line 76
    .line 77
    iget-object v12, v12, La0/a;->w:Lu/w;

    .line 78
    .line 79
    invoke-virtual {v12}, Lu/w;->e()Landroid/graphics/Matrix;

    .line 80
    .line 81
    .line 82
    move-result-object v12

    .line 83
    invoke-virtual {v13, v12}, Landroid/graphics/Matrix;->preConcat(Landroid/graphics/Matrix;)Z

    .line 84
    .line 85
    .line 86
    add-int/lit8 v6, v6, -0x1

    .line 87
    .line 88
    move-object/from16 v12, v16

    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_1
    move-object/from16 v16, v12

    .line 92
    .line 93
    sget-object v6, Lr/d;->a:Lb0/g;

    .line 94
    .line 95
    iget-object v6, v3, Lu/w;->p:Lu/e;

    .line 96
    .line 97
    if-eqz v6, :cond_2

    .line 98
    .line 99
    invoke-virtual {v6}, Lu/e;->f()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v6

    .line 103
    check-cast v6, Ljava/lang/Integer;

    .line 104
    .line 105
    if-eqz v6, :cond_2

    .line 106
    .line 107
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 108
    .line 109
    .line 110
    move-result v6

    .line 111
    goto :goto_1

    .line 112
    :cond_2
    const/16 v6, 0x64

    .line 113
    .line 114
    :goto_1
    int-to-float v12, v8

    .line 115
    const/high16 v17, 0x437f0000    # 255.0f

    .line 116
    .line 117
    div-float v12, v12, v17

    .line 118
    .line 119
    int-to-float v6, v6

    .line 120
    mul-float/2addr v12, v6

    .line 121
    const/high16 v6, 0x42c80000    # 100.0f

    .line 122
    .line 123
    div-float/2addr v12, v6

    .line 124
    mul-float v12, v12, v17

    .line 125
    .line 126
    float-to-int v12, v12

    .line 127
    iget-object v6, v0, La0/a;->s:La0/a;

    .line 128
    .line 129
    if-eqz v6, :cond_3

    .line 130
    .line 131
    goto :goto_2

    .line 132
    :cond_3
    invoke-virtual {v0}, La0/a;->l()Z

    .line 133
    .line 134
    .line 135
    move-result v6

    .line 136
    if-nez v6, :cond_4

    .line 137
    .line 138
    sget-object v6, Lz/h;->j:Lz/h;

    .line 139
    .line 140
    if-ne v15, v6, :cond_4

    .line 141
    .line 142
    invoke-virtual {v3}, Lu/w;->e()Landroid/graphics/Matrix;

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    invoke-virtual {v13, v2}, Landroid/graphics/Matrix;->preConcat(Landroid/graphics/Matrix;)Z

    .line 147
    .line 148
    .line 149
    invoke-virtual {v0, v1, v13, v12, v9}, La0/a;->j(Landroid/graphics/Canvas;Landroid/graphics/Matrix;ILe0/b;)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {v0}, La0/a;->m()V

    .line 153
    .line 154
    .line 155
    return-void

    .line 156
    :cond_4
    :goto_2
    const/4 v6, 0x0

    .line 157
    invoke-virtual {v0, v14, v13, v6}, La0/a;->f(Landroid/graphics/RectF;Landroid/graphics/Matrix;Z)V

    .line 158
    .line 159
    .line 160
    iget-object v6, v0, La0/a;->l:Landroid/graphics/RectF;

    .line 161
    .line 162
    move-object/from16 v18, v3

    .line 163
    .line 164
    iget-object v3, v0, La0/a;->s:La0/a;

    .line 165
    .line 166
    move-object/from16 v19, v3

    .line 167
    .line 168
    if-eqz v19, :cond_5

    .line 169
    .line 170
    iget-object v5, v5, La0/f;->u:La0/e;

    .line 171
    .line 172
    sget-object v3, La0/e;->k:La0/e;

    .line 173
    .line 174
    if-ne v5, v3, :cond_6

    .line 175
    .line 176
    :cond_5
    const/4 v3, 0x0

    .line 177
    goto :goto_3

    .line 178
    :cond_6
    const/4 v3, 0x0

    .line 179
    invoke-virtual {v6, v3, v3, v3, v3}, Landroid/graphics/RectF;->set(FFFF)V

    .line 180
    .line 181
    .line 182
    iget-object v5, v0, La0/a;->s:La0/a;

    .line 183
    .line 184
    const/4 v3, 0x1

    .line 185
    invoke-virtual {v5, v6, v7, v3}, La0/a;->f(Landroid/graphics/RectF;Landroid/graphics/Matrix;Z)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {v14, v6}, Landroid/graphics/RectF;->intersect(Landroid/graphics/RectF;)Z

    .line 189
    .line 190
    .line 191
    move-result v3

    .line 192
    if-nez v3, :cond_5

    .line 193
    .line 194
    const/4 v3, 0x0

    .line 195
    invoke-virtual {v14, v3, v3, v3, v3}, Landroid/graphics/RectF;->set(FFFF)V

    .line 196
    .line 197
    .line 198
    :goto_3
    invoke-virtual/range {v18 .. v18}, Lu/w;->e()Landroid/graphics/Matrix;

    .line 199
    .line 200
    .line 201
    move-result-object v5

    .line 202
    invoke-virtual {v13, v5}, Landroid/graphics/Matrix;->preConcat(Landroid/graphics/Matrix;)Z

    .line 203
    .line 204
    .line 205
    iget-object v5, v0, La0/a;->m:Landroid/graphics/RectF;

    .line 206
    .line 207
    iget-object v6, v0, La0/a;->k:Landroid/graphics/RectF;

    .line 208
    .line 209
    invoke-virtual {v6, v3, v3, v3, v3}, Landroid/graphics/RectF;->set(FFFF)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {v0}, La0/a;->l()Z

    .line 213
    .line 214
    .line 215
    move-result v3

    .line 216
    if-nez v3, :cond_9

    .line 217
    .line 218
    :cond_7
    :goto_4
    move-object/from16 v23, v10

    .line 219
    .line 220
    move-object/from16 v22, v11

    .line 221
    .line 222
    :cond_8
    const/4 v3, 0x0

    .line 223
    goto/16 :goto_9

    .line 224
    .line 225
    :cond_9
    iget-object v3, v10, Lu/m;->c:Ljava/util/List;

    .line 226
    .line 227
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 228
    .line 229
    .line 230
    move-result v3

    .line 231
    const/4 v7, 0x0

    .line 232
    :goto_5
    if-ge v7, v3, :cond_e

    .line 233
    .line 234
    move/from16 v20, v3

    .line 235
    .line 236
    iget-object v3, v10, Lu/m;->c:Ljava/util/List;

    .line 237
    .line 238
    invoke-interface {v3, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 239
    .line 240
    .line 241
    move-result-object v3

    .line 242
    check-cast v3, Lz/j;

    .line 243
    .line 244
    iget-object v8, v10, Lu/m;->a:Ljava/util/ArrayList;

    .line 245
    .line 246
    invoke-virtual {v8, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 247
    .line 248
    .line 249
    move-result-object v8

    .line 250
    check-cast v8, Lu/e;

    .line 251
    .line 252
    invoke-virtual {v8}, Lu/e;->f()Ljava/lang/Object;

    .line 253
    .line 254
    .line 255
    move-result-object v8

    .line 256
    check-cast v8, Landroid/graphics/Path;

    .line 257
    .line 258
    if-nez v8, :cond_a

    .line 259
    .line 260
    move/from16 v21, v7

    .line 261
    .line 262
    :goto_6
    move-object/from16 v23, v10

    .line 263
    .line 264
    move-object/from16 v22, v11

    .line 265
    .line 266
    goto :goto_8

    .line 267
    :cond_a
    invoke-virtual {v11, v8}, Landroid/graphics/Path;->set(Landroid/graphics/Path;)V

    .line 268
    .line 269
    .line 270
    invoke-virtual {v11, v13}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;)V

    .line 271
    .line 272
    .line 273
    iget-object v8, v3, Lz/j;->a:Lz/i;

    .line 274
    .line 275
    invoke-virtual {v8}, Ljava/lang/Enum;->ordinal()I

    .line 276
    .line 277
    .line 278
    move-result v8

    .line 279
    move/from16 v21, v7

    .line 280
    .line 281
    if-eqz v8, :cond_c

    .line 282
    .line 283
    const/4 v7, 0x1

    .line 284
    if-eq v8, v7, :cond_7

    .line 285
    .line 286
    const/4 v7, 0x2

    .line 287
    if-eq v8, v7, :cond_c

    .line 288
    .line 289
    const/4 v7, 0x3

    .line 290
    if-eq v8, v7, :cond_7

    .line 291
    .line 292
    :cond_b
    const/4 v3, 0x0

    .line 293
    goto :goto_7

    .line 294
    :cond_c
    iget-boolean v3, v3, Lz/j;->d:Z

    .line 295
    .line 296
    if-eqz v3, :cond_b

    .line 297
    .line 298
    goto :goto_4

    .line 299
    :goto_7
    invoke-virtual {v11, v5, v3}, Landroid/graphics/Path;->computeBounds(Landroid/graphics/RectF;Z)V

    .line 300
    .line 301
    .line 302
    if-nez v21, :cond_d

    .line 303
    .line 304
    invoke-virtual {v6, v5}, Landroid/graphics/RectF;->set(Landroid/graphics/RectF;)V

    .line 305
    .line 306
    .line 307
    goto :goto_6

    .line 308
    :cond_d
    iget v7, v6, Landroid/graphics/RectF;->left:F

    .line 309
    .line 310
    iget v8, v5, Landroid/graphics/RectF;->left:F

    .line 311
    .line 312
    invoke-static {v7, v8}, Ljava/lang/Math;->min(FF)F

    .line 313
    .line 314
    .line 315
    move-result v7

    .line 316
    iget v8, v6, Landroid/graphics/RectF;->top:F

    .line 317
    .line 318
    iget v3, v5, Landroid/graphics/RectF;->top:F

    .line 319
    .line 320
    invoke-static {v8, v3}, Ljava/lang/Math;->min(FF)F

    .line 321
    .line 322
    .line 323
    move-result v3

    .line 324
    iget v8, v6, Landroid/graphics/RectF;->right:F

    .line 325
    .line 326
    move-object/from16 v22, v11

    .line 327
    .line 328
    iget v11, v5, Landroid/graphics/RectF;->right:F

    .line 329
    .line 330
    invoke-static {v8, v11}, Ljava/lang/Math;->max(FF)F

    .line 331
    .line 332
    .line 333
    move-result v8

    .line 334
    iget v11, v6, Landroid/graphics/RectF;->bottom:F

    .line 335
    .line 336
    move-object/from16 v23, v10

    .line 337
    .line 338
    iget v10, v5, Landroid/graphics/RectF;->bottom:F

    .line 339
    .line 340
    invoke-static {v11, v10}, Ljava/lang/Math;->max(FF)F

    .line 341
    .line 342
    .line 343
    move-result v10

    .line 344
    invoke-virtual {v6, v7, v3, v8, v10}, Landroid/graphics/RectF;->set(FFFF)V

    .line 345
    .line 346
    .line 347
    :goto_8
    add-int/lit8 v7, v21, 0x1

    .line 348
    .line 349
    move/from16 v8, p3

    .line 350
    .line 351
    move/from16 v3, v20

    .line 352
    .line 353
    move-object/from16 v11, v22

    .line 354
    .line 355
    move-object/from16 v10, v23

    .line 356
    .line 357
    goto :goto_5

    .line 358
    :cond_e
    move-object/from16 v23, v10

    .line 359
    .line 360
    move-object/from16 v22, v11

    .line 361
    .line 362
    invoke-virtual {v14, v6}, Landroid/graphics/RectF;->intersect(Landroid/graphics/RectF;)Z

    .line 363
    .line 364
    .line 365
    move-result v3

    .line 366
    if-nez v3, :cond_8

    .line 367
    .line 368
    const/4 v3, 0x0

    .line 369
    invoke-virtual {v14, v3, v3, v3, v3}, Landroid/graphics/RectF;->set(FFFF)V

    .line 370
    .line 371
    .line 372
    :goto_9
    invoke-virtual {v1}, Landroid/graphics/Canvas;->getWidth()I

    .line 373
    .line 374
    .line 375
    move-result v5

    .line 376
    int-to-float v5, v5

    .line 377
    invoke-virtual {v1}, Landroid/graphics/Canvas;->getHeight()I

    .line 378
    .line 379
    .line 380
    move-result v6

    .line 381
    int-to-float v6, v6

    .line 382
    invoke-virtual {v2, v3, v3, v5, v6}, Landroid/graphics/RectF;->set(FFFF)V

    .line 383
    .line 384
    .line 385
    invoke-virtual {v1, v4}, Landroid/graphics/Canvas;->getMatrix(Landroid/graphics/Matrix;)V

    .line 386
    .line 387
    .line 388
    invoke-virtual {v4}, Landroid/graphics/Matrix;->isIdentity()Z

    .line 389
    .line 390
    .line 391
    move-result v5

    .line 392
    if-nez v5, :cond_f

    .line 393
    .line 394
    invoke-virtual {v4, v4}, Landroid/graphics/Matrix;->invert(Landroid/graphics/Matrix;)Z

    .line 395
    .line 396
    .line 397
    invoke-virtual {v4, v2}, Landroid/graphics/Matrix;->mapRect(Landroid/graphics/RectF;)Z

    .line 398
    .line 399
    .line 400
    :cond_f
    invoke-virtual {v14, v2}, Landroid/graphics/RectF;->intersect(Landroid/graphics/RectF;)Z

    .line 401
    .line 402
    .line 403
    move-result v2

    .line 404
    if-nez v2, :cond_10

    .line 405
    .line 406
    invoke-virtual {v14, v3, v3, v3, v3}, Landroid/graphics/RectF;->set(FFFF)V

    .line 407
    .line 408
    .line 409
    :cond_10
    sget-object v2, Lr/d;->a:Lb0/g;

    .line 410
    .line 411
    invoke-virtual {v14}, Landroid/graphics/RectF;->width()F

    .line 412
    .line 413
    .line 414
    move-result v2

    .line 415
    const/high16 v3, 0x3f800000    # 1.0f

    .line 416
    .line 417
    cmpl-float v2, v2, v3

    .line 418
    .line 419
    if-ltz v2, :cond_2a

    .line 420
    .line 421
    invoke-virtual {v14}, Landroid/graphics/RectF;->height()F

    .line 422
    .line 423
    .line 424
    move-result v2

    .line 425
    cmpl-float v2, v2, v3

    .line 426
    .line 427
    if-ltz v2, :cond_2a

    .line 428
    .line 429
    const/16 v7, 0xff

    .line 430
    .line 431
    move-object/from16 v8, v16

    .line 432
    .line 433
    invoke-virtual {v8, v7}, Ls/a;->setAlpha(I)V

    .line 434
    .line 435
    .line 436
    invoke-virtual {v15}, Ljava/lang/Enum;->ordinal()I

    .line 437
    .line 438
    .line 439
    move-result v2

    .line 440
    const/16 v4, 0x1d

    .line 441
    .line 442
    const/4 v5, 0x1

    .line 443
    if-eq v2, v5, :cond_16

    .line 444
    .line 445
    const/4 v6, 0x2

    .line 446
    if-eq v2, v6, :cond_15

    .line 447
    .line 448
    const/4 v6, 0x3

    .line 449
    if-eq v2, v6, :cond_14

    .line 450
    .line 451
    const/4 v6, 0x4

    .line 452
    if-eq v2, v6, :cond_13

    .line 453
    .line 454
    const/4 v6, 0x5

    .line 455
    if-eq v2, v6, :cond_12

    .line 456
    .line 457
    const/16 v6, 0x10

    .line 458
    .line 459
    if-eq v2, v6, :cond_11

    .line 460
    .line 461
    const/4 v2, 0x0

    .line 462
    goto :goto_a

    .line 463
    :cond_11
    sget-object v2, Landroidx/core/graphics/BlendModeCompat;->PLUS:Landroidx/core/graphics/BlendModeCompat;

    .line 464
    .line 465
    goto :goto_a

    .line 466
    :cond_12
    sget-object v2, Landroidx/core/graphics/BlendModeCompat;->LIGHTEN:Landroidx/core/graphics/BlendModeCompat;

    .line 467
    .line 468
    goto :goto_a

    .line 469
    :cond_13
    sget-object v2, Landroidx/core/graphics/BlendModeCompat;->DARKEN:Landroidx/core/graphics/BlendModeCompat;

    .line 470
    .line 471
    goto :goto_a

    .line 472
    :cond_14
    sget-object v2, Landroidx/core/graphics/BlendModeCompat;->OVERLAY:Landroidx/core/graphics/BlendModeCompat;

    .line 473
    .line 474
    goto :goto_a

    .line 475
    :cond_15
    sget-object v2, Landroidx/core/graphics/BlendModeCompat;->SCREEN:Landroidx/core/graphics/BlendModeCompat;

    .line 476
    .line 477
    goto :goto_a

    .line 478
    :cond_16
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 479
    .line 480
    if-lt v2, v4, :cond_17

    .line 481
    .line 482
    sget-object v2, Landroidx/core/graphics/BlendModeCompat;->MULTIPLY:Landroidx/core/graphics/BlendModeCompat;

    .line 483
    .line 484
    goto :goto_a

    .line 485
    :cond_17
    sget-object v2, Landroidx/core/graphics/BlendModeCompat;->MODULATE:Landroidx/core/graphics/BlendModeCompat;

    .line 486
    .line 487
    :goto_a
    invoke-static {v8, v2}, Landroidx/core/graphics/PaintCompat;->setBlendMode(Landroid/graphics/Paint;Landroidx/core/graphics/BlendModeCompat;)Z

    .line 488
    .line 489
    .line 490
    invoke-static {v1, v14, v8}, Le0/l;->e(Landroid/graphics/Canvas;Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 491
    .line 492
    .line 493
    sget-object v2, Lz/h;->k:Lz/h;

    .line 494
    .line 495
    if-eq v15, v2, :cond_19

    .line 496
    .line 497
    invoke-virtual/range {p0 .. p1}, La0/a;->i(Landroid/graphics/Canvas;)V

    .line 498
    .line 499
    .line 500
    :cond_18
    move v11, v5

    .line 501
    const/16 v17, 0x0

    .line 502
    .line 503
    goto :goto_b

    .line 504
    :cond_19
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 505
    .line 506
    if-ge v2, v4, :cond_18

    .line 507
    .line 508
    iget-object v2, v0, La0/a;->C:Ls/a;

    .line 509
    .line 510
    if-nez v2, :cond_1a

    .line 511
    .line 512
    new-instance v2, Ls/a;

    .line 513
    .line 514
    invoke-direct {v2}, Ls/a;-><init>()V

    .line 515
    .line 516
    .line 517
    iput-object v2, v0, La0/a;->C:Ls/a;

    .line 518
    .line 519
    const/4 v4, -0x1

    .line 520
    invoke-virtual {v2, v4}, Landroid/graphics/Paint;->setColor(I)V

    .line 521
    .line 522
    .line 523
    :cond_1a
    iget v2, v14, Landroid/graphics/RectF;->left:F

    .line 524
    .line 525
    sub-float/2addr v2, v3

    .line 526
    iget v4, v14, Landroid/graphics/RectF;->top:F

    .line 527
    .line 528
    sub-float/2addr v4, v3

    .line 529
    iget v6, v14, Landroid/graphics/RectF;->right:F

    .line 530
    .line 531
    add-float/2addr v6, v3

    .line 532
    iget v11, v14, Landroid/graphics/RectF;->bottom:F

    .line 533
    .line 534
    add-float/2addr v11, v3

    .line 535
    move v3, v4

    .line 536
    move v4, v6

    .line 537
    iget-object v6, v0, La0/a;->C:Ls/a;

    .line 538
    .line 539
    move/from16 v17, v11

    .line 540
    .line 541
    move v11, v5

    .line 542
    move/from16 v5, v17

    .line 543
    .line 544
    const/16 v17, 0x0

    .line 545
    .line 546
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 547
    .line 548
    .line 549
    :goto_b
    invoke-virtual {v0, v1, v13, v12, v9}, La0/a;->j(Landroid/graphics/Canvas;Landroid/graphics/Matrix;ILe0/b;)V

    .line 550
    .line 551
    .line 552
    invoke-virtual {v0}, La0/a;->l()Z

    .line 553
    .line 554
    .line 555
    move-result v2

    .line 556
    if-eqz v2, :cond_28

    .line 557
    .line 558
    iget-object v2, v0, La0/a;->f:Ls/a;

    .line 559
    .line 560
    iget-object v3, v0, La0/a;->e:Ls/a;

    .line 561
    .line 562
    invoke-virtual {v1, v14, v3}, Landroid/graphics/Canvas;->saveLayer(Landroid/graphics/RectF;Landroid/graphics/Paint;)I

    .line 563
    .line 564
    .line 565
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 566
    .line 567
    const/16 v5, 0x1c

    .line 568
    .line 569
    if-ge v4, v5, :cond_1b

    .line 570
    .line 571
    invoke-virtual/range {p0 .. p1}, La0/a;->i(Landroid/graphics/Canvas;)V

    .line 572
    .line 573
    .line 574
    :cond_1b
    move/from16 v6, v17

    .line 575
    .line 576
    move-object/from16 v4, v23

    .line 577
    .line 578
    :goto_c
    iget-object v5, v4, Lu/m;->c:Ljava/util/List;

    .line 579
    .line 580
    iget-object v9, v4, Lu/m;->a:Ljava/util/ArrayList;

    .line 581
    .line 582
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 583
    .line 584
    .line 585
    move-result v12

    .line 586
    if-ge v6, v12, :cond_27

    .line 587
    .line 588
    invoke-interface {v5, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 589
    .line 590
    .line 591
    move-result-object v12

    .line 592
    check-cast v12, Lz/j;

    .line 593
    .line 594
    invoke-virtual {v9, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 595
    .line 596
    .line 597
    move-result-object v15

    .line 598
    check-cast v15, Lu/e;

    .line 599
    .line 600
    iget-object v10, v4, Lu/m;->b:Ljava/util/ArrayList;

    .line 601
    .line 602
    invoke-virtual {v10, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 603
    .line 604
    .line 605
    move-result-object v10

    .line 606
    check-cast v10, Lu/e;

    .line 607
    .line 608
    iget-object v7, v12, Lz/j;->a:Lz/i;

    .line 609
    .line 610
    iget-boolean v12, v12, Lz/j;->d:Z

    .line 611
    .line 612
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 613
    .line 614
    .line 615
    move-result v7

    .line 616
    const v19, 0x40233333    # 2.55f

    .line 617
    .line 618
    .line 619
    if-eqz v7, :cond_25

    .line 620
    .line 621
    if-eq v7, v11, :cond_22

    .line 622
    .line 623
    const/4 v11, 0x2

    .line 624
    if-eq v7, v11, :cond_20

    .line 625
    .line 626
    const/4 v11, 0x3

    .line 627
    if-eq v7, v11, :cond_1c

    .line 628
    .line 629
    :goto_d
    move-object/from16 v7, v22

    .line 630
    .line 631
    :goto_e
    const/16 v5, 0xff

    .line 632
    .line 633
    goto/16 :goto_12

    .line 634
    .line 635
    :cond_1c
    invoke-virtual {v9}, Ljava/util/ArrayList;->isEmpty()Z

    .line 636
    .line 637
    .line 638
    move-result v7

    .line 639
    if-eqz v7, :cond_1d

    .line 640
    .line 641
    goto :goto_10

    .line 642
    :cond_1d
    move/from16 v7, v17

    .line 643
    .line 644
    :goto_f
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 645
    .line 646
    .line 647
    move-result v9

    .line 648
    if-ge v7, v9, :cond_1f

    .line 649
    .line 650
    invoke-interface {v5, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 651
    .line 652
    .line 653
    move-result-object v9

    .line 654
    check-cast v9, Lz/j;

    .line 655
    .line 656
    iget-object v9, v9, Lz/j;->a:Lz/i;

    .line 657
    .line 658
    sget-object v10, Lz/i;->m:Lz/i;

    .line 659
    .line 660
    if-eq v9, v10, :cond_1e

    .line 661
    .line 662
    :goto_10
    goto :goto_d

    .line 663
    :cond_1e
    add-int/lit8 v7, v7, 0x1

    .line 664
    .line 665
    goto :goto_f

    .line 666
    :cond_1f
    const/16 v7, 0xff

    .line 667
    .line 668
    invoke-virtual {v8, v7}, Ls/a;->setAlpha(I)V

    .line 669
    .line 670
    .line 671
    invoke-virtual {v1, v14, v8}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 672
    .line 673
    .line 674
    goto :goto_d

    .line 675
    :cond_20
    const/4 v11, 0x3

    .line 676
    if-eqz v12, :cond_21

    .line 677
    .line 678
    invoke-static {v1, v14, v3}, Le0/l;->e(Landroid/graphics/Canvas;Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 679
    .line 680
    .line 681
    invoke-virtual {v1, v14, v8}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 682
    .line 683
    .line 684
    invoke-virtual {v10}, Lu/e;->f()Ljava/lang/Object;

    .line 685
    .line 686
    .line 687
    move-result-object v5

    .line 688
    check-cast v5, Ljava/lang/Integer;

    .line 689
    .line 690
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 691
    .line 692
    .line 693
    move-result v5

    .line 694
    int-to-float v5, v5

    .line 695
    mul-float v5, v5, v19

    .line 696
    .line 697
    float-to-int v5, v5

    .line 698
    invoke-virtual {v2, v5}, Ls/a;->setAlpha(I)V

    .line 699
    .line 700
    .line 701
    invoke-virtual {v15}, Lu/e;->f()Ljava/lang/Object;

    .line 702
    .line 703
    .line 704
    move-result-object v5

    .line 705
    check-cast v5, Landroid/graphics/Path;

    .line 706
    .line 707
    move-object/from16 v7, v22

    .line 708
    .line 709
    invoke-virtual {v7, v5}, Landroid/graphics/Path;->set(Landroid/graphics/Path;)V

    .line 710
    .line 711
    .line 712
    invoke-virtual {v7, v13}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;)V

    .line 713
    .line 714
    .line 715
    invoke-virtual {v1, v7, v2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 716
    .line 717
    .line 718
    invoke-virtual {v1}, Landroid/graphics/Canvas;->restore()V

    .line 719
    .line 720
    .line 721
    goto :goto_e

    .line 722
    :cond_21
    move-object/from16 v7, v22

    .line 723
    .line 724
    invoke-static {v1, v14, v3}, Le0/l;->e(Landroid/graphics/Canvas;Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 725
    .line 726
    .line 727
    invoke-virtual {v15}, Lu/e;->f()Ljava/lang/Object;

    .line 728
    .line 729
    .line 730
    move-result-object v5

    .line 731
    check-cast v5, Landroid/graphics/Path;

    .line 732
    .line 733
    invoke-virtual {v7, v5}, Landroid/graphics/Path;->set(Landroid/graphics/Path;)V

    .line 734
    .line 735
    .line 736
    invoke-virtual {v7, v13}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;)V

    .line 737
    .line 738
    .line 739
    invoke-virtual {v10}, Lu/e;->f()Ljava/lang/Object;

    .line 740
    .line 741
    .line 742
    move-result-object v5

    .line 743
    check-cast v5, Ljava/lang/Integer;

    .line 744
    .line 745
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 746
    .line 747
    .line 748
    move-result v5

    .line 749
    int-to-float v5, v5

    .line 750
    mul-float v5, v5, v19

    .line 751
    .line 752
    float-to-int v5, v5

    .line 753
    invoke-virtual {v8, v5}, Ls/a;->setAlpha(I)V

    .line 754
    .line 755
    .line 756
    invoke-virtual {v1, v7, v8}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 757
    .line 758
    .line 759
    invoke-virtual {v1}, Landroid/graphics/Canvas;->restore()V

    .line 760
    .line 761
    .line 762
    goto/16 :goto_e

    .line 763
    .line 764
    :cond_22
    move-object/from16 v7, v22

    .line 765
    .line 766
    const/4 v11, 0x3

    .line 767
    if-nez v6, :cond_23

    .line 768
    .line 769
    const/high16 v5, -0x1000000

    .line 770
    .line 771
    invoke-virtual {v8, v5}, Landroid/graphics/Paint;->setColor(I)V

    .line 772
    .line 773
    .line 774
    const/16 v5, 0xff

    .line 775
    .line 776
    invoke-virtual {v8, v5}, Ls/a;->setAlpha(I)V

    .line 777
    .line 778
    .line 779
    invoke-virtual {v1, v14, v8}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 780
    .line 781
    .line 782
    goto :goto_11

    .line 783
    :cond_23
    const/16 v5, 0xff

    .line 784
    .line 785
    :goto_11
    if-eqz v12, :cond_24

    .line 786
    .line 787
    invoke-static {v1, v14, v2}, Le0/l;->e(Landroid/graphics/Canvas;Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 788
    .line 789
    .line 790
    invoke-virtual {v1, v14, v8}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 791
    .line 792
    .line 793
    invoke-virtual {v10}, Lu/e;->f()Ljava/lang/Object;

    .line 794
    .line 795
    .line 796
    move-result-object v9

    .line 797
    check-cast v9, Ljava/lang/Integer;

    .line 798
    .line 799
    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    .line 800
    .line 801
    .line 802
    move-result v9

    .line 803
    int-to-float v9, v9

    .line 804
    mul-float v9, v9, v19

    .line 805
    .line 806
    float-to-int v9, v9

    .line 807
    invoke-virtual {v2, v9}, Ls/a;->setAlpha(I)V

    .line 808
    .line 809
    .line 810
    invoke-virtual {v15}, Lu/e;->f()Ljava/lang/Object;

    .line 811
    .line 812
    .line 813
    move-result-object v9

    .line 814
    check-cast v9, Landroid/graphics/Path;

    .line 815
    .line 816
    invoke-virtual {v7, v9}, Landroid/graphics/Path;->set(Landroid/graphics/Path;)V

    .line 817
    .line 818
    .line 819
    invoke-virtual {v7, v13}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;)V

    .line 820
    .line 821
    .line 822
    invoke-virtual {v1, v7, v2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 823
    .line 824
    .line 825
    invoke-virtual {v1}, Landroid/graphics/Canvas;->restore()V

    .line 826
    .line 827
    .line 828
    goto :goto_12

    .line 829
    :cond_24
    invoke-virtual {v15}, Lu/e;->f()Ljava/lang/Object;

    .line 830
    .line 831
    .line 832
    move-result-object v9

    .line 833
    check-cast v9, Landroid/graphics/Path;

    .line 834
    .line 835
    invoke-virtual {v7, v9}, Landroid/graphics/Path;->set(Landroid/graphics/Path;)V

    .line 836
    .line 837
    .line 838
    invoke-virtual {v7, v13}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;)V

    .line 839
    .line 840
    .line 841
    invoke-virtual {v1, v7, v2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 842
    .line 843
    .line 844
    goto :goto_12

    .line 845
    :cond_25
    move-object/from16 v7, v22

    .line 846
    .line 847
    const/16 v5, 0xff

    .line 848
    .line 849
    const/4 v11, 0x3

    .line 850
    if-eqz v12, :cond_26

    .line 851
    .line 852
    invoke-static {v1, v14, v8}, Le0/l;->e(Landroid/graphics/Canvas;Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 853
    .line 854
    .line 855
    invoke-virtual {v1, v14, v8}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 856
    .line 857
    .line 858
    invoke-virtual {v15}, Lu/e;->f()Ljava/lang/Object;

    .line 859
    .line 860
    .line 861
    move-result-object v9

    .line 862
    check-cast v9, Landroid/graphics/Path;

    .line 863
    .line 864
    invoke-virtual {v7, v9}, Landroid/graphics/Path;->set(Landroid/graphics/Path;)V

    .line 865
    .line 866
    .line 867
    invoke-virtual {v7, v13}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;)V

    .line 868
    .line 869
    .line 870
    invoke-virtual {v10}, Lu/e;->f()Ljava/lang/Object;

    .line 871
    .line 872
    .line 873
    move-result-object v9

    .line 874
    check-cast v9, Ljava/lang/Integer;

    .line 875
    .line 876
    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    .line 877
    .line 878
    .line 879
    move-result v9

    .line 880
    int-to-float v9, v9

    .line 881
    mul-float v9, v9, v19

    .line 882
    .line 883
    float-to-int v9, v9

    .line 884
    invoke-virtual {v8, v9}, Ls/a;->setAlpha(I)V

    .line 885
    .line 886
    .line 887
    invoke-virtual {v1, v7, v2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 888
    .line 889
    .line 890
    invoke-virtual {v1}, Landroid/graphics/Canvas;->restore()V

    .line 891
    .line 892
    .line 893
    goto :goto_12

    .line 894
    :cond_26
    invoke-virtual {v15}, Lu/e;->f()Ljava/lang/Object;

    .line 895
    .line 896
    .line 897
    move-result-object v9

    .line 898
    check-cast v9, Landroid/graphics/Path;

    .line 899
    .line 900
    invoke-virtual {v7, v9}, Landroid/graphics/Path;->set(Landroid/graphics/Path;)V

    .line 901
    .line 902
    .line 903
    invoke-virtual {v7, v13}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;)V

    .line 904
    .line 905
    .line 906
    invoke-virtual {v10}, Lu/e;->f()Ljava/lang/Object;

    .line 907
    .line 908
    .line 909
    move-result-object v9

    .line 910
    check-cast v9, Ljava/lang/Integer;

    .line 911
    .line 912
    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    .line 913
    .line 914
    .line 915
    move-result v9

    .line 916
    int-to-float v9, v9

    .line 917
    mul-float v9, v9, v19

    .line 918
    .line 919
    float-to-int v9, v9

    .line 920
    invoke-virtual {v8, v9}, Ls/a;->setAlpha(I)V

    .line 921
    .line 922
    .line 923
    invoke-virtual {v1, v7, v8}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 924
    .line 925
    .line 926
    :goto_12
    add-int/lit8 v6, v6, 0x1

    .line 927
    .line 928
    move-object/from16 v22, v7

    .line 929
    .line 930
    const/4 v11, 0x1

    .line 931
    move v7, v5

    .line 932
    goto/16 :goto_c

    .line 933
    .line 934
    :cond_27
    sget-object v2, Lr/d;->a:Lb0/g;

    .line 935
    .line 936
    invoke-virtual {v1}, Landroid/graphics/Canvas;->restore()V

    .line 937
    .line 938
    .line 939
    :cond_28
    iget-object v2, v0, La0/a;->s:La0/a;

    .line 940
    .line 941
    if-eqz v2, :cond_29

    .line 942
    .line 943
    iget-object v2, v0, La0/a;->g:Ls/a;

    .line 944
    .line 945
    invoke-virtual {v1, v14, v2}, Landroid/graphics/Canvas;->saveLayer(Landroid/graphics/RectF;Landroid/graphics/Paint;)I

    .line 946
    .line 947
    .line 948
    invoke-virtual/range {p0 .. p1}, La0/a;->i(Landroid/graphics/Canvas;)V

    .line 949
    .line 950
    .line 951
    iget-object v2, v0, La0/a;->s:La0/a;

    .line 952
    .line 953
    move-object/from16 v7, p2

    .line 954
    .line 955
    move/from16 v8, p3

    .line 956
    .line 957
    const/4 v3, 0x0

    .line 958
    invoke-virtual {v2, v1, v7, v8, v3}, La0/a;->c(Landroid/graphics/Canvas;Landroid/graphics/Matrix;ILe0/b;)V

    .line 959
    .line 960
    .line 961
    invoke-virtual {v1}, Landroid/graphics/Canvas;->restore()V

    .line 962
    .line 963
    .line 964
    :cond_29
    invoke-virtual {v1}, Landroid/graphics/Canvas;->restore()V

    .line 965
    .line 966
    .line 967
    :cond_2a
    iget-boolean v2, v0, La0/a;->y:Z

    .line 968
    .line 969
    if-eqz v2, :cond_2b

    .line 970
    .line 971
    iget-object v2, v0, La0/a;->z:Ls/a;

    .line 972
    .line 973
    if-eqz v2, :cond_2b

    .line 974
    .line 975
    sget-object v3, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 976
    .line 977
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 978
    .line 979
    .line 980
    iget-object v2, v0, La0/a;->z:Ls/a;

    .line 981
    .line 982
    const v3, -0x3d7fd

    .line 983
    .line 984
    .line 985
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 986
    .line 987
    .line 988
    iget-object v2, v0, La0/a;->z:Ls/a;

    .line 989
    .line 990
    const/high16 v3, 0x40800000    # 4.0f

    .line 991
    .line 992
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 993
    .line 994
    .line 995
    iget-object v2, v0, La0/a;->z:Ls/a;

    .line 996
    .line 997
    invoke-virtual {v1, v14, v2}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 998
    .line 999
    .line 1000
    iget-object v2, v0, La0/a;->z:Ls/a;

    .line 1001
    .line 1002
    sget-object v3, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 1003
    .line 1004
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 1005
    .line 1006
    .line 1007
    iget-object v2, v0, La0/a;->z:Ls/a;

    .line 1008
    .line 1009
    const v3, 0x50ebebeb

    .line 1010
    .line 1011
    .line 1012
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 1013
    .line 1014
    .line 1015
    iget-object v2, v0, La0/a;->z:Ls/a;

    .line 1016
    .line 1017
    invoke-virtual {v1, v14, v2}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 1018
    .line 1019
    .line 1020
    :cond_2b
    invoke-virtual {v0}, La0/a;->m()V

    .line 1021
    .line 1022
    .line 1023
    :cond_2c
    :goto_13
    return-void
.end method

.method public final d(Lx/f;ILjava/util/ArrayList;Lx/f;)V
    .locals 4

    .line 1
    iget-object v0, p0, La0/a;->s:La0/a;

    .line 2
    .line 3
    iget-object v1, p0, La0/a;->p:La0/f;

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-object v0, v0, La0/a;->p:La0/f;

    .line 8
    .line 9
    iget-object v0, v0, La0/f;->c:Ljava/lang/String;

    .line 10
    .line 11
    new-instance v2, Lx/f;

    .line 12
    .line 13
    invoke-direct {v2, p4}, Lx/f;-><init>(Lx/f;)V

    .line 14
    .line 15
    .line 16
    iget-object v3, v2, Lx/f;->a:Ljava/util/List;

    .line 17
    .line 18
    invoke-interface {v3, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, La0/a;->s:La0/a;

    .line 22
    .line 23
    iget-object v0, v0, La0/a;->p:La0/f;

    .line 24
    .line 25
    iget-object v0, v0, La0/f;->c:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {p1, p2, v0}, Lx/f;->a(ILjava/lang/String;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    iget-object v0, p0, La0/a;->s:La0/a;

    .line 34
    .line 35
    new-instance v3, Lx/f;

    .line 36
    .line 37
    invoke-direct {v3, v2}, Lx/f;-><init>(Lx/f;)V

    .line 38
    .line 39
    .line 40
    iput-object v0, v3, Lx/f;->b:Lx/g;

    .line 41
    .line 42
    invoke-virtual {p3, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    :cond_0
    iget-object v0, p0, La0/a;->s:La0/a;

    .line 46
    .line 47
    iget-object v0, v0, La0/a;->p:La0/f;

    .line 48
    .line 49
    iget-object v0, v0, La0/f;->c:Ljava/lang/String;

    .line 50
    .line 51
    invoke-virtual {p1, p2, v0}, Lx/f;->c(ILjava/lang/String;)Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-eqz v0, :cond_1

    .line 56
    .line 57
    iget-object v0, v1, La0/f;->c:Ljava/lang/String;

    .line 58
    .line 59
    invoke-virtual {p1, p2, v0}, Lx/f;->d(ILjava/lang/String;)Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-eqz v0, :cond_1

    .line 64
    .line 65
    iget-object v0, p0, La0/a;->s:La0/a;

    .line 66
    .line 67
    iget-object v0, v0, La0/a;->p:La0/f;

    .line 68
    .line 69
    iget-object v0, v0, La0/f;->c:Ljava/lang/String;

    .line 70
    .line 71
    invoke-virtual {p1, p2, v0}, Lx/f;->b(ILjava/lang/String;)I

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    add-int/2addr v0, p2

    .line 76
    iget-object v3, p0, La0/a;->s:La0/a;

    .line 77
    .line 78
    invoke-virtual {v3, p1, v0, p3, v2}, La0/a;->o(Lx/f;ILjava/util/ArrayList;Lx/f;)V

    .line 79
    .line 80
    .line 81
    :cond_1
    iget-object v0, v1, La0/f;->c:Ljava/lang/String;

    .line 82
    .line 83
    iget-object v1, v1, La0/f;->c:Ljava/lang/String;

    .line 84
    .line 85
    invoke-virtual {p1, p2, v0}, Lx/f;->c(ILjava/lang/String;)Z

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    if-nez v0, :cond_2

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_2
    const-string v0, "__container"

    .line 93
    .line 94
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-nez v0, :cond_4

    .line 99
    .line 100
    new-instance v0, Lx/f;

    .line 101
    .line 102
    invoke-direct {v0, p4}, Lx/f;-><init>(Lx/f;)V

    .line 103
    .line 104
    .line 105
    iget-object p4, v0, Lx/f;->a:Ljava/util/List;

    .line 106
    .line 107
    invoke-interface {p4, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    invoke-virtual {p1, p2, v1}, Lx/f;->a(ILjava/lang/String;)Z

    .line 111
    .line 112
    .line 113
    move-result p4

    .line 114
    if-eqz p4, :cond_3

    .line 115
    .line 116
    new-instance p4, Lx/f;

    .line 117
    .line 118
    invoke-direct {p4, v0}, Lx/f;-><init>(Lx/f;)V

    .line 119
    .line 120
    .line 121
    iput-object p0, p4, Lx/f;->b:Lx/g;

    .line 122
    .line 123
    invoke-virtual {p3, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    :cond_3
    move-object p4, v0

    .line 127
    :cond_4
    invoke-virtual {p1, p2, v1}, Lx/f;->d(ILjava/lang/String;)Z

    .line 128
    .line 129
    .line 130
    move-result v0

    .line 131
    if-eqz v0, :cond_5

    .line 132
    .line 133
    invoke-virtual {p1, p2, v1}, Lx/f;->b(ILjava/lang/String;)I

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    add-int/2addr v0, p2

    .line 138
    invoke-virtual {p0, p1, v0, p3, p4}, La0/a;->o(Lx/f;ILjava/util/ArrayList;Lx/f;)V

    .line 139
    .line 140
    .line 141
    :cond_5
    :goto_0
    return-void
.end method

.method public e(Lf0/c;Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, La0/a;->w:Lu/w;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lu/w;->c(Lf0/c;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public f(Landroid/graphics/RectF;Landroid/graphics/Matrix;Z)V
    .locals 1

    .line 1
    iget-object p1, p0, La0/a;->i:Landroid/graphics/RectF;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p1, v0, v0, v0, v0}, Landroid/graphics/RectF;->set(FFFF)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, La0/a;->h()V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, La0/a;->n:Landroid/graphics/Matrix;

    .line 11
    .line 12
    invoke-virtual {p1, p2}, Landroid/graphics/Matrix;->set(Landroid/graphics/Matrix;)V

    .line 13
    .line 14
    .line 15
    if-eqz p3, :cond_1

    .line 16
    .line 17
    iget-object p2, p0, La0/a;->u:Ljava/util/List;

    .line 18
    .line 19
    if-eqz p2, :cond_0

    .line 20
    .line 21
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 22
    .line 23
    .line 24
    move-result p2

    .line 25
    add-int/lit8 p2, p2, -0x1

    .line 26
    .line 27
    :goto_0
    if-ltz p2, :cond_1

    .line 28
    .line 29
    iget-object p3, p0, La0/a;->u:Ljava/util/List;

    .line 30
    .line 31
    invoke-interface {p3, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p3

    .line 35
    check-cast p3, La0/a;

    .line 36
    .line 37
    iget-object p3, p3, La0/a;->w:Lu/w;

    .line 38
    .line 39
    invoke-virtual {p3}, Lu/w;->e()Landroid/graphics/Matrix;

    .line 40
    .line 41
    .line 42
    move-result-object p3

    .line 43
    invoke-virtual {p1, p3}, Landroid/graphics/Matrix;->preConcat(Landroid/graphics/Matrix;)Z

    .line 44
    .line 45
    .line 46
    add-int/lit8 p2, p2, -0x1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    iget-object p2, p0, La0/a;->t:La0/a;

    .line 50
    .line 51
    if-eqz p2, :cond_1

    .line 52
    .line 53
    iget-object p2, p2, La0/a;->w:Lu/w;

    .line 54
    .line 55
    invoke-virtual {p2}, Lu/w;->e()Landroid/graphics/Matrix;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    invoke-virtual {p1, p2}, Landroid/graphics/Matrix;->preConcat(Landroid/graphics/Matrix;)Z

    .line 60
    .line 61
    .line 62
    :cond_1
    iget-object p2, p0, La0/a;->w:Lu/w;

    .line 63
    .line 64
    invoke-virtual {p2}, Lu/w;->e()Landroid/graphics/Matrix;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    invoke-virtual {p1, p2}, Landroid/graphics/Matrix;->preConcat(Landroid/graphics/Matrix;)Z

    .line 69
    .line 70
    .line 71
    return-void
.end method

.method public final g(Lu/e;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, La0/a;->v:Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final h()V
    .locals 2

    .line 1
    iget-object v0, p0, La0/a;->u:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    iget-object v0, p0, La0/a;->t:La0/a;

    .line 7
    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 11
    .line 12
    iput-object v0, p0, La0/a;->u:Ljava/util/List;

    .line 13
    .line 14
    return-void

    .line 15
    :cond_1
    new-instance v0, Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, La0/a;->u:Ljava/util/List;

    .line 21
    .line 22
    iget-object v0, p0, La0/a;->t:La0/a;

    .line 23
    .line 24
    :goto_0
    if-eqz v0, :cond_2

    .line 25
    .line 26
    iget-object v1, p0, La0/a;->u:Ljava/util/List;

    .line 27
    .line 28
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    iget-object v0, v0, La0/a;->t:La0/a;

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    :goto_1
    return-void
.end method

.method public final i(Landroid/graphics/Canvas;)V
    .locals 9

    .line 1
    sget-object v0, Lr/d;->a:Lb0/g;

    .line 2
    .line 3
    iget-object v0, p0, La0/a;->i:Landroid/graphics/RectF;

    .line 4
    .line 5
    iget v1, v0, Landroid/graphics/RectF;->left:F

    .line 6
    .line 7
    const/high16 v2, 0x3f800000    # 1.0f

    .line 8
    .line 9
    sub-float v4, v1, v2

    .line 10
    .line 11
    iget v1, v0, Landroid/graphics/RectF;->top:F

    .line 12
    .line 13
    sub-float v5, v1, v2

    .line 14
    .line 15
    iget v1, v0, Landroid/graphics/RectF;->right:F

    .line 16
    .line 17
    add-float v6, v1, v2

    .line 18
    .line 19
    iget v0, v0, Landroid/graphics/RectF;->bottom:F

    .line 20
    .line 21
    add-float v7, v0, v2

    .line 22
    .line 23
    iget-object v8, p0, La0/a;->h:Ls/a;

    .line 24
    .line 25
    move-object v3, p1

    .line 26
    invoke-virtual/range {v3 .. v8}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public abstract j(Landroid/graphics/Canvas;Landroid/graphics/Matrix;ILe0/b;)V
.end method

.method public k()Lz/a;
    .locals 1

    .line 1
    iget-object v0, p0, La0/a;->p:La0/f;

    .line 2
    .line 3
    iget-object v0, v0, La0/f;->w:Lz/a;

    .line 4
    .line 5
    return-object v0
.end method

.method public final l()Z
    .locals 1

    .line 1
    iget-object v0, p0, La0/a;->q:Lu/m;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Lu/m;->a:Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    return v0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    return v0
.end method

.method public final m()V
    .locals 5

    .line 1
    iget-object v0, p0, La0/a;->o:Lr/w;

    .line 2
    .line 3
    iget-object v0, v0, Lr/w;->j:Lr/i;

    .line 4
    .line 5
    iget-object v0, v0, Lr/i;->a:Lr/e0;

    .line 6
    .line 7
    iget-object v1, p0, La0/a;->p:La0/f;

    .line 8
    .line 9
    iget-object v1, v1, La0/f;->c:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v2, v0, Lr/e0;->c:Ljava/util/HashMap;

    .line 12
    .line 13
    iget-boolean v3, v0, Lr/e0;->a:Z

    .line 14
    .line 15
    if-nez v3, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    check-cast v3, Le0/h;

    .line 23
    .line 24
    if-nez v3, :cond_1

    .line 25
    .line 26
    new-instance v3, Le0/h;

    .line 27
    .line 28
    invoke-direct {v3}, Le0/h;-><init>()V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v2, v1, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    :cond_1
    iget v2, v3, Le0/h;->a:I

    .line 35
    .line 36
    add-int/lit8 v2, v2, 0x1

    .line 37
    .line 38
    iput v2, v3, Le0/h;->a:I

    .line 39
    .line 40
    const v4, 0x7fffffff

    .line 41
    .line 42
    .line 43
    if-ne v2, v4, :cond_2

    .line 44
    .line 45
    div-int/lit8 v2, v2, 0x2

    .line 46
    .line 47
    iput v2, v3, Le0/h;->a:I

    .line 48
    .line 49
    :cond_2
    const-string v2, "__container"

    .line 50
    .line 51
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-eqz v1, :cond_4

    .line 56
    .line 57
    iget-object v0, v0, Lr/e0;->b:Landroidx/collection/ArraySet;

    .line 58
    .line 59
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    if-nez v1, :cond_3

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_3
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    .line 76
    .line 77
    new-instance v0, Ljava/lang/ClassCastException;

    .line 78
    .line 79
    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    .line 80
    .line 81
    .line 82
    throw v0

    .line 83
    :cond_4
    :goto_0
    return-void
.end method

.method public final n(Lu/e;)V
    .locals 1

    .line 1
    iget-object v0, p0, La0/a;->v:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public o(Lx/f;ILjava/util/ArrayList;Lx/f;)V
    .locals 0

    .line 1
    return-void
.end method

.method public p(Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, La0/a;->z:Ls/a;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Ls/a;

    .line 8
    .line 9
    invoke-direct {v0}, Ls/a;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, La0/a;->z:Ls/a;

    .line 13
    .line 14
    :cond_0
    iput-boolean p1, p0, La0/a;->y:Z

    .line 15
    .line 16
    return-void
.end method

.method public q(F)V
    .locals 5

    .line 1
    iget-object v0, p0, La0/a;->v:Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object v1, p0, La0/a;->q:Lu/m;

    .line 4
    .line 5
    sget-object v2, Lr/d;->a:Lb0/g;

    .line 6
    .line 7
    iget-object v2, p0, La0/a;->w:Lu/w;

    .line 8
    .line 9
    iget-object v3, v2, Lu/w;->p:Lu/e;

    .line 10
    .line 11
    if-eqz v3, :cond_0

    .line 12
    .line 13
    invoke-virtual {v3, p1}, Lu/e;->j(F)V

    .line 14
    .line 15
    .line 16
    :cond_0
    iget-object v3, v2, Lu/w;->v:Lu/e;

    .line 17
    .line 18
    if-eqz v3, :cond_1

    .line 19
    .line 20
    invoke-virtual {v3, p1}, Lu/e;->j(F)V

    .line 21
    .line 22
    .line 23
    :cond_1
    iget-object v3, v2, Lu/w;->w:Lu/e;

    .line 24
    .line 25
    if-eqz v3, :cond_2

    .line 26
    .line 27
    invoke-virtual {v3, p1}, Lu/e;->j(F)V

    .line 28
    .line 29
    .line 30
    :cond_2
    iget-object v3, v2, Lu/w;->l:Lu/e;

    .line 31
    .line 32
    if-eqz v3, :cond_3

    .line 33
    .line 34
    invoke-virtual {v3, p1}, Lu/e;->j(F)V

    .line 35
    .line 36
    .line 37
    :cond_3
    iget-object v3, v2, Lu/w;->m:Lu/e;

    .line 38
    .line 39
    if-eqz v3, :cond_4

    .line 40
    .line 41
    invoke-virtual {v3, p1}, Lu/e;->j(F)V

    .line 42
    .line 43
    .line 44
    :cond_4
    iget-object v3, v2, Lu/w;->n:Lu/e;

    .line 45
    .line 46
    if-eqz v3, :cond_5

    .line 47
    .line 48
    invoke-virtual {v3, p1}, Lu/e;->j(F)V

    .line 49
    .line 50
    .line 51
    :cond_5
    iget-object v3, v2, Lu/w;->o:Lu/e;

    .line 52
    .line 53
    if-eqz v3, :cond_6

    .line 54
    .line 55
    invoke-virtual {v3, p1}, Lu/e;->j(F)V

    .line 56
    .line 57
    .line 58
    :cond_6
    iget-object v3, v2, Lu/w;->q:Lu/i;

    .line 59
    .line 60
    if-eqz v3, :cond_7

    .line 61
    .line 62
    invoke-virtual {v3, p1}, Lu/e;->j(F)V

    .line 63
    .line 64
    .line 65
    :cond_7
    iget-object v3, v2, Lu/w;->r:Lu/i;

    .line 66
    .line 67
    if-eqz v3, :cond_8

    .line 68
    .line 69
    invoke-virtual {v3, p1}, Lu/e;->j(F)V

    .line 70
    .line 71
    .line 72
    :cond_8
    iget-object v3, v2, Lu/w;->s:Lu/i;

    .line 73
    .line 74
    if-eqz v3, :cond_9

    .line 75
    .line 76
    invoke-virtual {v3, p1}, Lu/e;->j(F)V

    .line 77
    .line 78
    .line 79
    :cond_9
    iget-object v3, v2, Lu/w;->t:Lu/i;

    .line 80
    .line 81
    if-eqz v3, :cond_a

    .line 82
    .line 83
    invoke-virtual {v3, p1}, Lu/e;->j(F)V

    .line 84
    .line 85
    .line 86
    :cond_a
    iget-object v2, v2, Lu/w;->u:Lu/i;

    .line 87
    .line 88
    if-eqz v2, :cond_b

    .line 89
    .line 90
    invoke-virtual {v2, p1}, Lu/e;->j(F)V

    .line 91
    .line 92
    .line 93
    :cond_b
    const/4 v2, 0x0

    .line 94
    if-eqz v1, :cond_d

    .line 95
    .line 96
    iget-object v1, v1, Lu/m;->a:Ljava/util/ArrayList;

    .line 97
    .line 98
    move v3, v2

    .line 99
    :goto_0
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 100
    .line 101
    .line 102
    move-result v4

    .line 103
    if-ge v3, v4, :cond_c

    .line 104
    .line 105
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v4

    .line 109
    check-cast v4, Lu/e;

    .line 110
    .line 111
    invoke-virtual {v4, p1}, Lu/e;->j(F)V

    .line 112
    .line 113
    .line 114
    add-int/lit8 v3, v3, 0x1

    .line 115
    .line 116
    goto :goto_0

    .line 117
    :cond_c
    sget-object v1, Lr/d;->a:Lb0/g;

    .line 118
    .line 119
    :cond_d
    iget-object v1, p0, La0/a;->r:Lu/i;

    .line 120
    .line 121
    if-eqz v1, :cond_e

    .line 122
    .line 123
    invoke-virtual {v1, p1}, Lu/e;->j(F)V

    .line 124
    .line 125
    .line 126
    :cond_e
    iget-object v1, p0, La0/a;->s:La0/a;

    .line 127
    .line 128
    if-eqz v1, :cond_f

    .line 129
    .line 130
    invoke-virtual {v1, p1}, La0/a;->q(F)V

    .line 131
    .line 132
    .line 133
    :cond_f
    :goto_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 134
    .line 135
    .line 136
    move-result v1

    .line 137
    if-ge v2, v1, :cond_10

    .line 138
    .line 139
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    check-cast v1, Lu/e;

    .line 144
    .line 145
    invoke-virtual {v1, p1}, Lu/e;->j(F)V

    .line 146
    .line 147
    .line 148
    add-int/lit8 v2, v2, 0x1

    .line 149
    .line 150
    goto :goto_1

    .line 151
    :cond_10
    sget-object p1, Lr/d;->a:Lb0/g;

    .line 152
    .line 153
    return-void
.end method
