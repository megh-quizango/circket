.class public final La0/l;
.super La0/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final D:Ljava/lang/StringBuilder;

.field public final E:Ljava/lang/StringBuilder;

.field public final F:Ljava/lang/StringBuilder;

.field public final G:Ljava/lang/StringBuilder;

.field public final H:Landroid/graphics/RectF;

.field public final I:Landroid/graphics/Matrix;

.field public final J:La0/j;

.field public final K:La0/j;

.field public final L:Ljava/util/HashMap;

.field public final M:Landroidx/collection/LongSparseArray;

.field public final N:Ljava/util/ArrayList;

.field public final O:Ljava/util/ArrayList;

.field public final P:Lu/u;

.field public final Q:Lr/w;

.field public final R:Lr/i;

.field public final S:Lz/a0;

.field public final T:Lu/f;

.field public U:Lu/x;

.field public final V:Lu/f;

.field public W:Lu/x;

.field public final X:Lu/i;

.field public Y:Lu/x;

.field public final Z:Lu/i;

.field public a0:Lu/x;

.field public final b0:Lu/k;

.field public c0:Lu/x;

.field public d0:Lu/x;

.field public final e0:Lu/k;

.field public final f0:Lu/k;

.field public final g0:Lu/k;


# direct methods
.method public constructor <init>(Lr/w;La0/f;)V
    .locals 3

    .line 1
    invoke-direct {p0, p1, p2}, La0/a;-><init>(Lr/w;La0/f;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/StringBuilder;

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, La0/l;->D:Ljava/lang/StringBuilder;

    .line 11
    .line 12
    new-instance v0, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, La0/l;->E:Ljava/lang/StringBuilder;

    .line 19
    .line 20
    new-instance v0, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, La0/l;->F:Ljava/lang/StringBuilder;

    .line 26
    .line 27
    new-instance v0, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, La0/l;->G:Ljava/lang/StringBuilder;

    .line 33
    .line 34
    new-instance v0, Landroid/graphics/RectF;

    .line 35
    .line 36
    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    .line 37
    .line 38
    .line 39
    iput-object v0, p0, La0/l;->H:Landroid/graphics/RectF;

    .line 40
    .line 41
    new-instance v0, Landroid/graphics/Matrix;

    .line 42
    .line 43
    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    .line 44
    .line 45
    .line 46
    iput-object v0, p0, La0/l;->I:Landroid/graphics/Matrix;

    .line 47
    .line 48
    new-instance v0, La0/j;

    .line 49
    .line 50
    const/4 v1, 0x1

    .line 51
    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    .line 52
    .line 53
    .line 54
    sget-object v2, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 55
    .line 56
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 57
    .line 58
    .line 59
    iput-object v0, p0, La0/l;->J:La0/j;

    .line 60
    .line 61
    new-instance v0, La0/j;

    .line 62
    .line 63
    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    .line 64
    .line 65
    .line 66
    sget-object v1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 67
    .line 68
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 69
    .line 70
    .line 71
    iput-object v0, p0, La0/l;->K:La0/j;

    .line 72
    .line 73
    new-instance v0, Ljava/util/HashMap;

    .line 74
    .line 75
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 76
    .line 77
    .line 78
    iput-object v0, p0, La0/l;->L:Ljava/util/HashMap;

    .line 79
    .line 80
    new-instance v0, Landroidx/collection/LongSparseArray;

    .line 81
    .line 82
    invoke-direct {v0}, Landroidx/collection/LongSparseArray;-><init>()V

    .line 83
    .line 84
    .line 85
    iput-object v0, p0, La0/l;->M:Landroidx/collection/LongSparseArray;

    .line 86
    .line 87
    new-instance v0, Ljava/util/ArrayList;

    .line 88
    .line 89
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 90
    .line 91
    .line 92
    iput-object v0, p0, La0/l;->N:Ljava/util/ArrayList;

    .line 93
    .line 94
    new-instance v0, Ljava/util/ArrayList;

    .line 95
    .line 96
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 97
    .line 98
    .line 99
    iput-object v0, p0, La0/l;->O:Ljava/util/ArrayList;

    .line 100
    .line 101
    sget-object v0, Lz/a0;->k:Lz/a0;

    .line 102
    .line 103
    iput-object v0, p0, La0/l;->S:Lz/a0;

    .line 104
    .line 105
    iput-object p1, p0, La0/l;->Q:Lr/w;

    .line 106
    .line 107
    iget-object p1, p2, La0/f;->b:Lr/i;

    .line 108
    .line 109
    iput-object p1, p0, La0/l;->R:Lr/i;

    .line 110
    .line 111
    iget-object p1, p2, La0/f;->q:Ly/j;

    .line 112
    .line 113
    new-instance v0, Lu/u;

    .line 114
    .line 115
    iget-object p1, p1, Lm0/c;->b:Ljava/lang/Object;

    .line 116
    .line 117
    check-cast p1, Ljava/util/List;

    .line 118
    .line 119
    invoke-direct {v0, p1}, Lu/u;-><init>(Ljava/util/List;)V

    .line 120
    .line 121
    .line 122
    iput-object v0, p0, La0/l;->P:Lu/u;

    .line 123
    .line 124
    invoke-virtual {v0, p0}, Lu/e;->a(Lu/a;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {p0, v0}, La0/a;->g(Lu/e;)V

    .line 128
    .line 129
    .line 130
    iget-object p1, p2, La0/f;->r:Ly/k;

    .line 131
    .line 132
    if-eqz p1, :cond_0

    .line 133
    .line 134
    iget-object p2, p1, Ly/k;->a:Ly/m;

    .line 135
    .line 136
    if-eqz p2, :cond_0

    .line 137
    .line 138
    iget-object p2, p2, Ly/m;->a:Ly/a;

    .line 139
    .line 140
    if-eqz p2, :cond_0

    .line 141
    .line 142
    invoke-virtual {p2}, Ly/a;->a()Lu/e;

    .line 143
    .line 144
    .line 145
    move-result-object p2

    .line 146
    move-object v0, p2

    .line 147
    check-cast v0, Lu/f;

    .line 148
    .line 149
    iput-object v0, p0, La0/l;->T:Lu/f;

    .line 150
    .line 151
    invoke-virtual {p2, p0}, Lu/e;->a(Lu/a;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {p0, p2}, La0/a;->g(Lu/e;)V

    .line 155
    .line 156
    .line 157
    :cond_0
    if-eqz p1, :cond_1

    .line 158
    .line 159
    iget-object p2, p1, Ly/k;->a:Ly/m;

    .line 160
    .line 161
    if-eqz p2, :cond_1

    .line 162
    .line 163
    iget-object p2, p2, Ly/m;->b:Ly/a;

    .line 164
    .line 165
    if-eqz p2, :cond_1

    .line 166
    .line 167
    invoke-virtual {p2}, Ly/a;->a()Lu/e;

    .line 168
    .line 169
    .line 170
    move-result-object p2

    .line 171
    move-object v0, p2

    .line 172
    check-cast v0, Lu/f;

    .line 173
    .line 174
    iput-object v0, p0, La0/l;->V:Lu/f;

    .line 175
    .line 176
    invoke-virtual {p2, p0}, Lu/e;->a(Lu/a;)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {p0, p2}, La0/a;->g(Lu/e;)V

    .line 180
    .line 181
    .line 182
    :cond_1
    if-eqz p1, :cond_2

    .line 183
    .line 184
    iget-object p2, p1, Ly/k;->a:Ly/m;

    .line 185
    .line 186
    if-eqz p2, :cond_2

    .line 187
    .line 188
    iget-object p2, p2, Ly/m;->c:Ly/b;

    .line 189
    .line 190
    if-eqz p2, :cond_2

    .line 191
    .line 192
    invoke-virtual {p2}, Ly/b;->e()Lu/i;

    .line 193
    .line 194
    .line 195
    move-result-object p2

    .line 196
    iput-object p2, p0, La0/l;->X:Lu/i;

    .line 197
    .line 198
    invoke-virtual {p2, p0}, Lu/e;->a(Lu/a;)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {p0, p2}, La0/a;->g(Lu/e;)V

    .line 202
    .line 203
    .line 204
    :cond_2
    if-eqz p1, :cond_3

    .line 205
    .line 206
    iget-object p2, p1, Ly/k;->a:Ly/m;

    .line 207
    .line 208
    if-eqz p2, :cond_3

    .line 209
    .line 210
    iget-object p2, p2, Ly/m;->d:Ly/b;

    .line 211
    .line 212
    if-eqz p2, :cond_3

    .line 213
    .line 214
    invoke-virtual {p2}, Ly/b;->e()Lu/i;

    .line 215
    .line 216
    .line 217
    move-result-object p2

    .line 218
    iput-object p2, p0, La0/l;->Z:Lu/i;

    .line 219
    .line 220
    invoke-virtual {p2, p0}, Lu/e;->a(Lu/a;)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {p0, p2}, La0/a;->g(Lu/e;)V

    .line 224
    .line 225
    .line 226
    :cond_3
    if-eqz p1, :cond_4

    .line 227
    .line 228
    iget-object p2, p1, Ly/k;->a:Ly/m;

    .line 229
    .line 230
    if-eqz p2, :cond_4

    .line 231
    .line 232
    iget-object p2, p2, Ly/m;->e:Ly/d;

    .line 233
    .line 234
    if-eqz p2, :cond_4

    .line 235
    .line 236
    invoke-virtual {p2}, Ly/d;->a()Lu/e;

    .line 237
    .line 238
    .line 239
    move-result-object p2

    .line 240
    move-object v0, p2

    .line 241
    check-cast v0, Lu/k;

    .line 242
    .line 243
    iput-object v0, p0, La0/l;->b0:Lu/k;

    .line 244
    .line 245
    invoke-virtual {p2, p0}, Lu/e;->a(Lu/a;)V

    .line 246
    .line 247
    .line 248
    invoke-virtual {p0, p2}, La0/a;->g(Lu/e;)V

    .line 249
    .line 250
    .line 251
    :cond_4
    if-eqz p1, :cond_5

    .line 252
    .line 253
    iget-object p2, p1, Ly/k;->b:Ly/l;

    .line 254
    .line 255
    if-eqz p2, :cond_5

    .line 256
    .line 257
    iget-object p2, p2, Ly/l;->a:Ly/d;

    .line 258
    .line 259
    if-eqz p2, :cond_5

    .line 260
    .line 261
    invoke-virtual {p2}, Ly/d;->a()Lu/e;

    .line 262
    .line 263
    .line 264
    move-result-object p2

    .line 265
    move-object v0, p2

    .line 266
    check-cast v0, Lu/k;

    .line 267
    .line 268
    iput-object v0, p0, La0/l;->e0:Lu/k;

    .line 269
    .line 270
    invoke-virtual {p2, p0}, Lu/e;->a(Lu/a;)V

    .line 271
    .line 272
    .line 273
    invoke-virtual {p0, p2}, La0/a;->g(Lu/e;)V

    .line 274
    .line 275
    .line 276
    :cond_5
    if-eqz p1, :cond_6

    .line 277
    .line 278
    iget-object p2, p1, Ly/k;->b:Ly/l;

    .line 279
    .line 280
    if-eqz p2, :cond_6

    .line 281
    .line 282
    iget-object p2, p2, Ly/l;->b:Ly/d;

    .line 283
    .line 284
    if-eqz p2, :cond_6

    .line 285
    .line 286
    invoke-virtual {p2}, Ly/d;->a()Lu/e;

    .line 287
    .line 288
    .line 289
    move-result-object p2

    .line 290
    move-object v0, p2

    .line 291
    check-cast v0, Lu/k;

    .line 292
    .line 293
    iput-object v0, p0, La0/l;->f0:Lu/k;

    .line 294
    .line 295
    invoke-virtual {p2, p0}, Lu/e;->a(Lu/a;)V

    .line 296
    .line 297
    .line 298
    invoke-virtual {p0, p2}, La0/a;->g(Lu/e;)V

    .line 299
    .line 300
    .line 301
    :cond_6
    if-eqz p1, :cond_7

    .line 302
    .line 303
    iget-object p2, p1, Ly/k;->b:Ly/l;

    .line 304
    .line 305
    if-eqz p2, :cond_7

    .line 306
    .line 307
    iget-object p2, p2, Ly/l;->c:Ly/d;

    .line 308
    .line 309
    if-eqz p2, :cond_7

    .line 310
    .line 311
    invoke-virtual {p2}, Ly/d;->a()Lu/e;

    .line 312
    .line 313
    .line 314
    move-result-object p2

    .line 315
    move-object v0, p2

    .line 316
    check-cast v0, Lu/k;

    .line 317
    .line 318
    iput-object v0, p0, La0/l;->g0:Lu/k;

    .line 319
    .line 320
    invoke-virtual {p2, p0}, Lu/e;->a(Lu/a;)V

    .line 321
    .line 322
    .line 323
    invoke-virtual {p0, p2}, La0/a;->g(Lu/e;)V

    .line 324
    .line 325
    .line 326
    :cond_7
    if-eqz p1, :cond_8

    .line 327
    .line 328
    iget-object p1, p1, Ly/k;->b:Ly/l;

    .line 329
    .line 330
    if-eqz p1, :cond_8

    .line 331
    .line 332
    iget-object p1, p1, Ly/l;->d:Lz/a0;

    .line 333
    .line 334
    iput-object p1, p0, La0/l;->S:Lz/a0;

    .line 335
    .line 336
    :cond_8
    return-void
.end method

.method public static t(Ljava/lang/String;Landroid/graphics/Paint;Landroid/graphics/Canvas;)V
    .locals 8

    .line 1
    invoke-virtual {p1}, Landroid/graphics/Paint;->getColor()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p1}, Landroid/graphics/Paint;->getStyle()Landroid/graphics/Paint$Style;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sget-object v1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 13
    .line 14
    if-ne v0, v1, :cond_1

    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/graphics/Paint;->getStrokeWidth()F

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const/4 v1, 0x0

    .line 21
    cmpl-float v0, v0, v1

    .line 22
    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    :goto_0
    return-void

    .line 26
    :cond_1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    const/4 v5, 0x0

    .line 31
    const/4 v6, 0x0

    .line 32
    const/4 v3, 0x0

    .line 33
    move-object v2, p0

    .line 34
    move-object v7, p1

    .line 35
    move-object v1, p2

    .line 36
    invoke-virtual/range {v1 .. v7}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;IIFFLandroid/graphics/Paint;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public static u(Landroid/graphics/Path;Landroid/graphics/Paint;Landroid/graphics/Canvas;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/graphics/Paint;->getColor()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p1}, Landroid/graphics/Paint;->getStyle()Landroid/graphics/Paint$Style;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sget-object v1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 13
    .line 14
    if-ne v0, v1, :cond_1

    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/graphics/Paint;->getStrokeWidth()F

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const/4 v1, 0x0

    .line 21
    cmpl-float v0, v0, v1

    .line 22
    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    :goto_0
    return-void

    .line 26
    :cond_1
    invoke-virtual {p2, p0, p1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method public final e(Lf0/c;Ljava/lang/Object;)V
    .locals 3

    .line 1
    invoke-super {p0, p1, p2}, La0/a;->e(Lf0/c;Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lr/a0;->a:Landroid/graphics/PointF;

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-ne p2, v0, :cond_1

    .line 12
    .line 13
    iget-object p2, p0, La0/l;->U:Lu/x;

    .line 14
    .line 15
    if-eqz p2, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0, p2}, La0/a;->n(Lu/e;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    new-instance p2, Lu/x;

    .line 21
    .line 22
    invoke-direct {p2, p1}, Lu/x;-><init>(Lf0/c;)V

    .line 23
    .line 24
    .line 25
    iput-object p2, p0, La0/l;->U:Lu/x;

    .line 26
    .line 27
    invoke-virtual {p2, p0}, Lu/e;->a(Lu/a;)V

    .line 28
    .line 29
    .line 30
    iget-object p1, p0, La0/l;->U:Lu/x;

    .line 31
    .line 32
    invoke-virtual {p0, p1}, La0/a;->g(Lu/e;)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :cond_1
    const/4 v0, 0x2

    .line 37
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    if-ne p2, v0, :cond_3

    .line 42
    .line 43
    iget-object p2, p0, La0/l;->W:Lu/x;

    .line 44
    .line 45
    if-eqz p2, :cond_2

    .line 46
    .line 47
    invoke-virtual {p0, p2}, La0/a;->n(Lu/e;)V

    .line 48
    .line 49
    .line 50
    :cond_2
    new-instance p2, Lu/x;

    .line 51
    .line 52
    invoke-direct {p2, p1}, Lu/x;-><init>(Lf0/c;)V

    .line 53
    .line 54
    .line 55
    iput-object p2, p0, La0/l;->W:Lu/x;

    .line 56
    .line 57
    invoke-virtual {p2, p0}, Lu/e;->a(Lu/a;)V

    .line 58
    .line 59
    .line 60
    iget-object p1, p0, La0/l;->W:Lu/x;

    .line 61
    .line 62
    invoke-virtual {p0, p1}, La0/a;->g(Lu/e;)V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :cond_3
    sget-object v0, Lr/a0;->q:Ljava/lang/Float;

    .line 67
    .line 68
    if-ne p2, v0, :cond_5

    .line 69
    .line 70
    iget-object p2, p0, La0/l;->Y:Lu/x;

    .line 71
    .line 72
    if-eqz p2, :cond_4

    .line 73
    .line 74
    invoke-virtual {p0, p2}, La0/a;->n(Lu/e;)V

    .line 75
    .line 76
    .line 77
    :cond_4
    new-instance p2, Lu/x;

    .line 78
    .line 79
    invoke-direct {p2, p1}, Lu/x;-><init>(Lf0/c;)V

    .line 80
    .line 81
    .line 82
    iput-object p2, p0, La0/l;->Y:Lu/x;

    .line 83
    .line 84
    invoke-virtual {p2, p0}, Lu/e;->a(Lu/a;)V

    .line 85
    .line 86
    .line 87
    iget-object p1, p0, La0/l;->Y:Lu/x;

    .line 88
    .line 89
    invoke-virtual {p0, p1}, La0/a;->g(Lu/e;)V

    .line 90
    .line 91
    .line 92
    return-void

    .line 93
    :cond_5
    sget-object v0, Lr/a0;->r:Ljava/lang/Float;

    .line 94
    .line 95
    if-ne p2, v0, :cond_7

    .line 96
    .line 97
    iget-object p2, p0, La0/l;->a0:Lu/x;

    .line 98
    .line 99
    if-eqz p2, :cond_6

    .line 100
    .line 101
    invoke-virtual {p0, p2}, La0/a;->n(Lu/e;)V

    .line 102
    .line 103
    .line 104
    :cond_6
    new-instance p2, Lu/x;

    .line 105
    .line 106
    invoke-direct {p2, p1}, Lu/x;-><init>(Lf0/c;)V

    .line 107
    .line 108
    .line 109
    iput-object p2, p0, La0/l;->a0:Lu/x;

    .line 110
    .line 111
    invoke-virtual {p2, p0}, Lu/e;->a(Lu/a;)V

    .line 112
    .line 113
    .line 114
    iget-object p1, p0, La0/l;->a0:Lu/x;

    .line 115
    .line 116
    invoke-virtual {p0, p1}, La0/a;->g(Lu/e;)V

    .line 117
    .line 118
    .line 119
    return-void

    .line 120
    :cond_7
    sget-object v0, Lr/a0;->D:Ljava/lang/Float;

    .line 121
    .line 122
    if-ne p2, v0, :cond_9

    .line 123
    .line 124
    iget-object p2, p0, La0/l;->c0:Lu/x;

    .line 125
    .line 126
    if-eqz p2, :cond_8

    .line 127
    .line 128
    invoke-virtual {p0, p2}, La0/a;->n(Lu/e;)V

    .line 129
    .line 130
    .line 131
    :cond_8
    new-instance p2, Lu/x;

    .line 132
    .line 133
    invoke-direct {p2, p1}, Lu/x;-><init>(Lf0/c;)V

    .line 134
    .line 135
    .line 136
    iput-object p2, p0, La0/l;->c0:Lu/x;

    .line 137
    .line 138
    invoke-virtual {p2, p0}, Lu/e;->a(Lu/a;)V

    .line 139
    .line 140
    .line 141
    iget-object p1, p0, La0/l;->c0:Lu/x;

    .line 142
    .line 143
    invoke-virtual {p0, p1}, La0/a;->g(Lu/e;)V

    .line 144
    .line 145
    .line 146
    return-void

    .line 147
    :cond_9
    sget-object v0, Lr/a0;->K:Landroid/graphics/Typeface;

    .line 148
    .line 149
    if-ne p2, v0, :cond_b

    .line 150
    .line 151
    iget-object p2, p0, La0/l;->d0:Lu/x;

    .line 152
    .line 153
    if-eqz p2, :cond_a

    .line 154
    .line 155
    invoke-virtual {p0, p2}, La0/a;->n(Lu/e;)V

    .line 156
    .line 157
    .line 158
    :cond_a
    new-instance p2, Lu/x;

    .line 159
    .line 160
    invoke-direct {p2, p1}, Lu/x;-><init>(Lf0/c;)V

    .line 161
    .line 162
    .line 163
    iput-object p2, p0, La0/l;->d0:Lu/x;

    .line 164
    .line 165
    invoke-virtual {p2, p0}, Lu/e;->a(Lu/a;)V

    .line 166
    .line 167
    .line 168
    iget-object p1, p0, La0/l;->d0:Lu/x;

    .line 169
    .line 170
    invoke-virtual {p0, p1}, La0/a;->g(Lu/e;)V

    .line 171
    .line 172
    .line 173
    return-void

    .line 174
    :cond_b
    sget-object v0, Lr/a0;->M:Ljava/lang/String;

    .line 175
    .line 176
    if-ne p2, v0, :cond_c

    .line 177
    .line 178
    iget-object p2, p0, La0/l;->P:Lu/u;

    .line 179
    .line 180
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 181
    .line 182
    .line 183
    new-instance v0, Lf0/b;

    .line 184
    .line 185
    invoke-direct {v0}, Lf0/b;-><init>()V

    .line 186
    .line 187
    .line 188
    new-instance v1, Lx/c;

    .line 189
    .line 190
    invoke-direct {v1}, Lx/c;-><init>()V

    .line 191
    .line 192
    .line 193
    new-instance v2, Lu/t;

    .line 194
    .line 195
    invoke-direct {v2, v0, p1, v1}, Lu/t;-><init>(Lf0/b;Lf0/c;Lx/c;)V

    .line 196
    .line 197
    .line 198
    invoke-virtual {p2, v2}, Lu/e;->k(Lf0/c;)V

    .line 199
    .line 200
    .line 201
    :cond_c
    return-void
.end method

.method public final f(Landroid/graphics/RectF;Landroid/graphics/Matrix;Z)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2, p3}, La0/a;->f(Landroid/graphics/RectF;Landroid/graphics/Matrix;Z)V

    .line 2
    .line 3
    .line 4
    iget-object p2, p0, La0/l;->R:Lr/i;

    .line 5
    .line 6
    iget-object p3, p2, Lr/i;->k:Landroid/graphics/Rect;

    .line 7
    .line 8
    invoke-virtual {p3}, Landroid/graphics/Rect;->width()I

    .line 9
    .line 10
    .line 11
    move-result p3

    .line 12
    int-to-float p3, p3

    .line 13
    iget-object p2, p2, Lr/i;->k:Landroid/graphics/Rect;

    .line 14
    .line 15
    invoke-virtual {p2}, Landroid/graphics/Rect;->height()I

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    int-to-float p2, p2

    .line 20
    const/4 v0, 0x0

    .line 21
    invoke-virtual {p1, v0, v0, p3, p2}, Landroid/graphics/RectF;->set(FFFF)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final j(Landroid/graphics/Canvas;Landroid/graphics/Matrix;ILe0/b;)V
    .locals 30

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v7, p1

    .line 4
    .line 5
    move/from16 v8, p3

    .line 6
    .line 7
    iget-object v1, v0, La0/l;->P:Lu/u;

    .line 8
    .line 9
    invoke-virtual {v1}, Lu/e;->f()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    move-object v9, v1

    .line 14
    check-cast v9, Lx/c;

    .line 15
    .line 16
    iget-object v10, v0, La0/l;->R:Lr/i;

    .line 17
    .line 18
    iget-object v1, v10, Lr/i;->f:Ljava/util/HashMap;

    .line 19
    .line 20
    iget-object v2, v9, Lx/c;->b:Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    move-object v3, v1

    .line 27
    check-cast v3, Lx/d;

    .line 28
    .line 29
    if-nez v3, :cond_0

    .line 30
    .line 31
    return-void

    .line 32
    :cond_0
    iget-object v11, v3, Lx/d;->c:Ljava/lang/String;

    .line 33
    .line 34
    iget-object v12, v3, Lx/d;->a:Ljava/lang/String;

    .line 35
    .line 36
    invoke-virtual {v7}, Landroid/graphics/Canvas;->save()I

    .line 37
    .line 38
    .line 39
    invoke-virtual/range {p1 .. p2}, Landroid/graphics/Canvas;->concat(Landroid/graphics/Matrix;)V

    .line 40
    .line 41
    .line 42
    const/4 v13, 0x0

    .line 43
    invoke-virtual {v0, v9, v8, v13}, La0/l;->s(Lx/c;II)V

    .line 44
    .line 45
    .line 46
    iget-object v14, v0, La0/l;->Q:Lr/w;

    .line 47
    .line 48
    iget-object v1, v14, Lr/w;->s:Ljava/util/Map;

    .line 49
    .line 50
    const-string v2, "\n"

    .line 51
    .line 52
    const-string v4, "\u0003"

    .line 53
    .line 54
    const-string v5, "\r"

    .line 55
    .line 56
    const-string v6, "\r\n"

    .line 57
    .line 58
    iget-object v15, v0, La0/l;->Z:Lu/i;

    .line 59
    .line 60
    const/high16 v16, 0x41200000    # 10.0f

    .line 61
    .line 62
    const/16 v17, 0x3

    .line 63
    .line 64
    const/high16 v18, 0x42c80000    # 100.0f

    .line 65
    .line 66
    move/from16 v19, v13

    .line 67
    .line 68
    iget-object v13, v0, La0/l;->J:La0/j;

    .line 69
    .line 70
    move-object/from16 v20, v15

    .line 71
    .line 72
    iget-object v15, v0, La0/l;->K:La0/j;

    .line 73
    .line 74
    move-object/from16 v21, v1

    .line 75
    .line 76
    const/16 v22, 0x1

    .line 77
    .line 78
    move-object/from16 v23, v15

    .line 79
    .line 80
    if-nez v21, :cond_e

    .line 81
    .line 82
    const/16 v21, 0x2

    .line 83
    .line 84
    iget-object v1, v14, Lr/w;->v:Lr/h0;

    .line 85
    .line 86
    if-nez v1, :cond_d

    .line 87
    .line 88
    iget-object v1, v14, Lr/w;->j:Lr/i;

    .line 89
    .line 90
    iget-object v1, v1, Lr/i;->h:Landroidx/collection/SparseArrayCompat;

    .line 91
    .line 92
    invoke-virtual {v1}, Landroidx/collection/SparseArrayCompat;->size()I

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    if-lez v1, :cond_d

    .line 97
    .line 98
    iget-object v1, v0, La0/l;->c0:Lu/x;

    .line 99
    .line 100
    if-eqz v1, :cond_1

    .line 101
    .line 102
    invoke-virtual {v1}, Lu/x;->f()Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    check-cast v1, Ljava/lang/Float;

    .line 107
    .line 108
    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    .line 109
    .line 110
    .line 111
    move-result v1

    .line 112
    goto :goto_0

    .line 113
    :cond_1
    iget v1, v9, Lx/c;->c:F

    .line 114
    .line 115
    :goto_0
    div-float v1, v1, v18

    .line 116
    .line 117
    sget-object v18, Le0/l;->e:Le0/k;

    .line 118
    .line 119
    invoke-virtual/range {v18 .. v18}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v18

    .line 123
    const/16 v24, 0x0

    .line 124
    .line 125
    move-object/from16 v15, v18

    .line 126
    .line 127
    check-cast v15, [F

    .line 128
    .line 129
    aput v24, v15, v19

    .line 130
    .line 131
    aput v24, v15, v22

    .line 132
    .line 133
    sget v18, Le0/l;->f:F

    .line 134
    .line 135
    aput v18, v15, v21

    .line 136
    .line 137
    aput v18, v15, v17

    .line 138
    .line 139
    move/from16 v18, v1

    .line 140
    .line 141
    move-object/from16 v1, p2

    .line 142
    .line 143
    invoke-virtual {v1, v15}, Landroid/graphics/Matrix;->mapPoints([F)V

    .line 144
    .line 145
    .line 146
    aget v1, v15, v21

    .line 147
    .line 148
    aget v21, v15, v19

    .line 149
    .line 150
    sub-float v1, v1, v21

    .line 151
    .line 152
    aget v17, v15, v17

    .line 153
    .line 154
    aget v15, v15, v22

    .line 155
    .line 156
    sub-float v15, v17, v15

    .line 157
    .line 158
    move-object/from16 v26, v13

    .line 159
    .line 160
    move-object/from16 v25, v14

    .line 161
    .line 162
    float-to-double v13, v1

    .line 163
    move-object/from16 v27, v10

    .line 164
    .line 165
    move-object/from16 v28, v11

    .line 166
    .line 167
    float-to-double v10, v15

    .line 168
    invoke-static {v13, v14, v10, v11}, Ljava/lang/Math;->hypot(DD)D

    .line 169
    .line 170
    .line 171
    iget-object v1, v9, Lx/c;->a:Ljava/lang/String;

    .line 172
    .line 173
    invoke-virtual {v1, v6, v5}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    invoke-virtual {v1, v4, v5}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v1

    .line 181
    invoke-virtual {v1, v2, v5}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    invoke-virtual {v1, v5}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v1

    .line 189
    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 190
    .line 191
    .line 192
    move-result-object v10

    .line 193
    invoke-interface {v10}, Ljava/util/List;->size()I

    .line 194
    .line 195
    .line 196
    move-result v11

    .line 197
    iget v1, v9, Lx/c;->e:I

    .line 198
    .line 199
    int-to-float v1, v1

    .line 200
    div-float v1, v1, v16

    .line 201
    .line 202
    iget-object v2, v0, La0/l;->a0:Lu/x;

    .line 203
    .line 204
    if-eqz v2, :cond_3

    .line 205
    .line 206
    invoke-virtual {v2}, Lu/x;->f()Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object v2

    .line 210
    check-cast v2, Ljava/lang/Float;

    .line 211
    .line 212
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 213
    .line 214
    .line 215
    move-result v2

    .line 216
    :goto_1
    add-float/2addr v1, v2

    .line 217
    :cond_2
    move v5, v1

    .line 218
    goto :goto_2

    .line 219
    :cond_3
    if-eqz v20, :cond_2

    .line 220
    .line 221
    invoke-virtual/range {v20 .. v20}, Lu/e;->f()Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    move-result-object v2

    .line 225
    check-cast v2, Ljava/lang/Float;

    .line 226
    .line 227
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 228
    .line 229
    .line 230
    move-result v2

    .line 231
    goto :goto_1

    .line 232
    :goto_2
    move/from16 v13, v19

    .line 233
    .line 234
    const/4 v15, -0x1

    .line 235
    :goto_3
    if-ge v13, v11, :cond_30

    .line 236
    .line 237
    invoke-interface {v10, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 238
    .line 239
    .line 240
    move-result-object v1

    .line 241
    check-cast v1, Ljava/lang/String;

    .line 242
    .line 243
    iget-object v2, v9, Lx/c;->m:Landroid/graphics/PointF;

    .line 244
    .line 245
    if-nez v2, :cond_4

    .line 246
    .line 247
    move/from16 v2, v24

    .line 248
    .line 249
    goto :goto_4

    .line 250
    :cond_4
    iget v2, v2, Landroid/graphics/PointF;->x:F

    .line 251
    .line 252
    :goto_4
    const/4 v6, 0x1

    .line 253
    move/from16 v4, v18

    .line 254
    .line 255
    invoke-virtual/range {v0 .. v6}, La0/l;->y(Ljava/lang/String;FLx/d;FFZ)Ljava/util/List;

    .line 256
    .line 257
    .line 258
    move-result-object v1

    .line 259
    move/from16 v2, v19

    .line 260
    .line 261
    :goto_5
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 262
    .line 263
    .line 264
    move-result v6

    .line 265
    if-ge v2, v6, :cond_c

    .line 266
    .line 267
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    move-result-object v6

    .line 271
    check-cast v6, La0/k;

    .line 272
    .line 273
    add-int/lit8 v15, v15, 0x1

    .line 274
    .line 275
    invoke-virtual {v7}, Landroid/graphics/Canvas;->save()I

    .line 276
    .line 277
    .line 278
    iget v14, v6, La0/k;->b:F

    .line 279
    .line 280
    invoke-virtual {v0, v7, v9, v15, v14}, La0/l;->x(Landroid/graphics/Canvas;Lx/c;IF)Z

    .line 281
    .line 282
    .line 283
    move-result v14

    .line 284
    if-eqz v14, :cond_b

    .line 285
    .line 286
    iget-object v6, v6, La0/k;->a:Ljava/lang/String;

    .line 287
    .line 288
    move-object/from16 p2, v1

    .line 289
    .line 290
    move/from16 v14, v19

    .line 291
    .line 292
    :goto_6
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 293
    .line 294
    .line 295
    move-result v1

    .line 296
    if-ge v14, v1, :cond_a

    .line 297
    .line 298
    invoke-virtual {v6, v14}, Ljava/lang/String;->charAt(I)C

    .line 299
    .line 300
    .line 301
    move-result v1

    .line 302
    move-object/from16 v17, v10

    .line 303
    .line 304
    move-object/from16 v10, v28

    .line 305
    .line 306
    invoke-static {v1, v12, v10}, Lx/e;->a(CLjava/lang/String;Ljava/lang/String;)I

    .line 307
    .line 308
    .line 309
    move-result v1

    .line 310
    move/from16 v16, v2

    .line 311
    .line 312
    move/from16 p4, v5

    .line 313
    .line 314
    move-object/from16 v2, v27

    .line 315
    .line 316
    iget-object v5, v2, Lr/i;->h:Landroidx/collection/SparseArrayCompat;

    .line 317
    .line 318
    invoke-virtual {v5, v1}, Landroidx/collection/SparseArrayCompat;->get(I)Ljava/lang/Object;

    .line 319
    .line 320
    .line 321
    move-result-object v1

    .line 322
    check-cast v1, Lx/e;

    .line 323
    .line 324
    if-nez v1, :cond_5

    .line 325
    .line 326
    move-object/from16 v27, v2

    .line 327
    .line 328
    move-object/from16 v18, v6

    .line 329
    .line 330
    move/from16 v21, v11

    .line 331
    .line 332
    move/from16 v20, v13

    .line 333
    .line 334
    move/from16 v22, v14

    .line 335
    .line 336
    move-object/from16 v2, v23

    .line 337
    .line 338
    move-object/from16 v14, v25

    .line 339
    .line 340
    move-object/from16 v13, v26

    .line 341
    .line 342
    goto/16 :goto_b

    .line 343
    .line 344
    :cond_5
    invoke-virtual {v0, v9, v8, v14}, La0/l;->s(Lx/c;II)V

    .line 345
    .line 346
    .line 347
    iget-object v5, v0, La0/l;->L:Ljava/util/HashMap;

    .line 348
    .line 349
    invoke-virtual {v5, v1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 350
    .line 351
    .line 352
    move-result v18

    .line 353
    if-eqz v18, :cond_6

    .line 354
    .line 355
    invoke-virtual {v5, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 356
    .line 357
    .line 358
    move-result-object v5

    .line 359
    check-cast v5, Ljava/util/List;

    .line 360
    .line 361
    move-object/from16 v18, v6

    .line 362
    .line 363
    move/from16 v21, v11

    .line 364
    .line 365
    move/from16 v20, v13

    .line 366
    .line 367
    move/from16 v22, v14

    .line 368
    .line 369
    move-object/from16 v14, v25

    .line 370
    .line 371
    goto :goto_8

    .line 372
    :cond_6
    move-object/from16 v18, v6

    .line 373
    .line 374
    iget-object v6, v1, Lx/e;->a:Ljava/util/List;

    .line 375
    .line 376
    move/from16 v21, v11

    .line 377
    .line 378
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 379
    .line 380
    .line 381
    move-result v11

    .line 382
    move/from16 v20, v13

    .line 383
    .line 384
    new-instance v13, Ljava/util/ArrayList;

    .line 385
    .line 386
    invoke-direct {v13, v11}, Ljava/util/ArrayList;-><init>(I)V

    .line 387
    .line 388
    .line 389
    move/from16 v22, v14

    .line 390
    .line 391
    move/from16 v14, v19

    .line 392
    .line 393
    :goto_7
    if-ge v14, v11, :cond_7

    .line 394
    .line 395
    invoke-interface {v6, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 396
    .line 397
    .line 398
    move-result-object v27

    .line 399
    move-object/from16 v28, v6

    .line 400
    .line 401
    move-object/from16 v6, v27

    .line 402
    .line 403
    check-cast v6, Lz/t;

    .line 404
    .line 405
    move/from16 v27, v11

    .line 406
    .line 407
    new-instance v11, Lt/e;

    .line 408
    .line 409
    move/from16 v29, v14

    .line 410
    .line 411
    move-object/from16 v14, v25

    .line 412
    .line 413
    invoke-direct {v11, v14, v0, v6, v2}, Lt/e;-><init>(Lr/w;La0/a;Lz/t;Lr/i;)V

    .line 414
    .line 415
    .line 416
    invoke-virtual {v13, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 417
    .line 418
    .line 419
    add-int/lit8 v6, v29, 0x1

    .line 420
    .line 421
    move/from16 v11, v27

    .line 422
    .line 423
    move v14, v6

    .line 424
    move-object/from16 v6, v28

    .line 425
    .line 426
    goto :goto_7

    .line 427
    :cond_7
    move-object/from16 v14, v25

    .line 428
    .line 429
    invoke-virtual {v5, v1, v13}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 430
    .line 431
    .line 432
    move-object v5, v13

    .line 433
    :goto_8
    move/from16 v6, v19

    .line 434
    .line 435
    :goto_9
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 436
    .line 437
    .line 438
    move-result v11

    .line 439
    if-ge v6, v11, :cond_9

    .line 440
    .line 441
    invoke-interface {v5, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 442
    .line 443
    .line 444
    move-result-object v11

    .line 445
    check-cast v11, Lt/e;

    .line 446
    .line 447
    invoke-virtual {v11}, Lt/e;->getPath()Landroid/graphics/Path;

    .line 448
    .line 449
    .line 450
    move-result-object v11

    .line 451
    iget-object v13, v0, La0/l;->H:Landroid/graphics/RectF;

    .line 452
    .line 453
    move-object/from16 v27, v2

    .line 454
    .line 455
    move/from16 v2, v19

    .line 456
    .line 457
    invoke-virtual {v11, v13, v2}, Landroid/graphics/Path;->computeBounds(Landroid/graphics/RectF;Z)V

    .line 458
    .line 459
    .line 460
    iget-object v2, v0, La0/l;->I:Landroid/graphics/Matrix;

    .line 461
    .line 462
    invoke-virtual {v2}, Landroid/graphics/Matrix;->reset()V

    .line 463
    .line 464
    .line 465
    iget v13, v9, Lx/c;->g:F

    .line 466
    .line 467
    neg-float v13, v13

    .line 468
    invoke-static {}, Le0/l;->c()F

    .line 469
    .line 470
    .line 471
    move-result v25

    .line 472
    mul-float v13, v13, v25

    .line 473
    .line 474
    move-object/from16 v25, v5

    .line 475
    .line 476
    move/from16 v5, v24

    .line 477
    .line 478
    invoke-virtual {v2, v5, v13}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    .line 479
    .line 480
    .line 481
    invoke-virtual {v2, v4, v4}, Landroid/graphics/Matrix;->preScale(FF)Z

    .line 482
    .line 483
    .line 484
    invoke-virtual {v11, v2}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;)V

    .line 485
    .line 486
    .line 487
    iget-boolean v2, v9, Lx/c;->k:Z

    .line 488
    .line 489
    if-eqz v2, :cond_8

    .line 490
    .line 491
    move-object/from16 v13, v26

    .line 492
    .line 493
    invoke-static {v11, v13, v7}, La0/l;->u(Landroid/graphics/Path;Landroid/graphics/Paint;Landroid/graphics/Canvas;)V

    .line 494
    .line 495
    .line 496
    move-object/from16 v2, v23

    .line 497
    .line 498
    invoke-static {v11, v2, v7}, La0/l;->u(Landroid/graphics/Path;Landroid/graphics/Paint;Landroid/graphics/Canvas;)V

    .line 499
    .line 500
    .line 501
    goto :goto_a

    .line 502
    :cond_8
    move-object/from16 v2, v23

    .line 503
    .line 504
    move-object/from16 v13, v26

    .line 505
    .line 506
    invoke-static {v11, v2, v7}, La0/l;->u(Landroid/graphics/Path;Landroid/graphics/Paint;Landroid/graphics/Canvas;)V

    .line 507
    .line 508
    .line 509
    invoke-static {v11, v13, v7}, La0/l;->u(Landroid/graphics/Path;Landroid/graphics/Paint;Landroid/graphics/Canvas;)V

    .line 510
    .line 511
    .line 512
    :goto_a
    add-int/lit8 v6, v6, 0x1

    .line 513
    .line 514
    move-object/from16 v23, v2

    .line 515
    .line 516
    move-object/from16 v26, v13

    .line 517
    .line 518
    move-object/from16 v5, v25

    .line 519
    .line 520
    move-object/from16 v2, v27

    .line 521
    .line 522
    const/16 v19, 0x0

    .line 523
    .line 524
    const/16 v24, 0x0

    .line 525
    .line 526
    goto :goto_9

    .line 527
    :cond_9
    move-object/from16 v27, v2

    .line 528
    .line 529
    move-object/from16 v2, v23

    .line 530
    .line 531
    move-object/from16 v13, v26

    .line 532
    .line 533
    iget-wide v5, v1, Lx/e;->c:D

    .line 534
    .line 535
    double-to-float v1, v5

    .line 536
    mul-float/2addr v1, v4

    .line 537
    invoke-static {}, Le0/l;->c()F

    .line 538
    .line 539
    .line 540
    move-result v5

    .line 541
    mul-float/2addr v5, v1

    .line 542
    add-float v5, v5, p4

    .line 543
    .line 544
    const/4 v1, 0x0

    .line 545
    invoke-virtual {v7, v5, v1}, Landroid/graphics/Canvas;->translate(FF)V

    .line 546
    .line 547
    .line 548
    :goto_b
    add-int/lit8 v1, v22, 0x1

    .line 549
    .line 550
    move/from16 v5, p4

    .line 551
    .line 552
    move-object/from16 v23, v2

    .line 553
    .line 554
    move-object/from16 v28, v10

    .line 555
    .line 556
    move-object/from16 v26, v13

    .line 557
    .line 558
    move-object/from16 v25, v14

    .line 559
    .line 560
    move/from16 v2, v16

    .line 561
    .line 562
    move-object/from16 v10, v17

    .line 563
    .line 564
    move-object/from16 v6, v18

    .line 565
    .line 566
    move/from16 v13, v20

    .line 567
    .line 568
    move/from16 v11, v21

    .line 569
    .line 570
    const/16 v19, 0x0

    .line 571
    .line 572
    const/16 v24, 0x0

    .line 573
    .line 574
    move v14, v1

    .line 575
    goto/16 :goto_6

    .line 576
    .line 577
    :cond_a
    :goto_c
    move/from16 v16, v2

    .line 578
    .line 579
    move/from16 p4, v5

    .line 580
    .line 581
    move-object/from16 v17, v10

    .line 582
    .line 583
    move/from16 v21, v11

    .line 584
    .line 585
    move/from16 v20, v13

    .line 586
    .line 587
    move-object/from16 v2, v23

    .line 588
    .line 589
    move-object/from16 v14, v25

    .line 590
    .line 591
    move-object/from16 v13, v26

    .line 592
    .line 593
    move-object/from16 v10, v28

    .line 594
    .line 595
    goto :goto_d

    .line 596
    :cond_b
    move-object/from16 p2, v1

    .line 597
    .line 598
    goto :goto_c

    .line 599
    :goto_d
    invoke-virtual {v7}, Landroid/graphics/Canvas;->restore()V

    .line 600
    .line 601
    .line 602
    add-int/lit8 v1, v16, 0x1

    .line 603
    .line 604
    move/from16 v5, p4

    .line 605
    .line 606
    move-object/from16 v23, v2

    .line 607
    .line 608
    move-object/from16 v28, v10

    .line 609
    .line 610
    move-object/from16 v26, v13

    .line 611
    .line 612
    move-object/from16 v25, v14

    .line 613
    .line 614
    move-object/from16 v10, v17

    .line 615
    .line 616
    move/from16 v13, v20

    .line 617
    .line 618
    move/from16 v11, v21

    .line 619
    .line 620
    const/16 v19, 0x0

    .line 621
    .line 622
    const/16 v24, 0x0

    .line 623
    .line 624
    move v2, v1

    .line 625
    move-object/from16 v1, p2

    .line 626
    .line 627
    goto/16 :goto_5

    .line 628
    .line 629
    :cond_c
    move/from16 p4, v5

    .line 630
    .line 631
    move-object/from16 v17, v10

    .line 632
    .line 633
    move/from16 v21, v11

    .line 634
    .line 635
    move/from16 v20, v13

    .line 636
    .line 637
    move-object/from16 v2, v23

    .line 638
    .line 639
    move-object/from16 v14, v25

    .line 640
    .line 641
    move-object/from16 v13, v26

    .line 642
    .line 643
    move-object/from16 v10, v28

    .line 644
    .line 645
    add-int/lit8 v1, v20, 0x1

    .line 646
    .line 647
    move/from16 v18, v4

    .line 648
    .line 649
    move-object/from16 v10, v17

    .line 650
    .line 651
    const/16 v19, 0x0

    .line 652
    .line 653
    const/16 v24, 0x0

    .line 654
    .line 655
    move v13, v1

    .line 656
    goto/16 :goto_3

    .line 657
    .line 658
    :cond_d
    move-object v10, v11

    .line 659
    move-object/from16 v11, v23

    .line 660
    .line 661
    goto :goto_e

    .line 662
    :cond_e
    move-object v10, v11

    .line 663
    move-object/from16 v11, v23

    .line 664
    .line 665
    const/16 v21, 0x2

    .line 666
    .line 667
    :goto_e
    iget-object v1, v0, La0/l;->d0:Lu/x;

    .line 668
    .line 669
    if-eqz v1, :cond_f

    .line 670
    .line 671
    invoke-virtual {v1}, Lu/x;->f()Ljava/lang/Object;

    .line 672
    .line 673
    .line 674
    move-result-object v1

    .line 675
    check-cast v1, Landroid/graphics/Typeface;

    .line 676
    .line 677
    if-eqz v1, :cond_f

    .line 678
    .line 679
    move-object/from16 v23, v2

    .line 680
    .line 681
    move-object/from16 v25, v4

    .line 682
    .line 683
    goto/16 :goto_14

    .line 684
    .line 685
    :cond_f
    iget-object v1, v14, Lr/w;->s:Ljava/util/Map;

    .line 686
    .line 687
    if-eqz v1, :cond_12

    .line 688
    .line 689
    invoke-interface {v1, v12}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 690
    .line 691
    .line 692
    move-result v15

    .line 693
    if-eqz v15, :cond_10

    .line 694
    .line 695
    invoke-interface {v1, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 696
    .line 697
    .line 698
    move-result-object v1

    .line 699
    check-cast v1, Landroid/graphics/Typeface;

    .line 700
    .line 701
    :goto_f
    move-object/from16 v23, v2

    .line 702
    .line 703
    move-object/from16 v25, v4

    .line 704
    .line 705
    goto/16 :goto_13

    .line 706
    .line 707
    :cond_10
    iget-object v15, v3, Lx/d;->b:Ljava/lang/String;

    .line 708
    .line 709
    invoke-interface {v1, v15}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 710
    .line 711
    .line 712
    move-result v23

    .line 713
    if-eqz v23, :cond_11

    .line 714
    .line 715
    invoke-interface {v1, v15}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 716
    .line 717
    .line 718
    move-result-object v1

    .line 719
    check-cast v1, Landroid/graphics/Typeface;

    .line 720
    .line 721
    goto :goto_f

    .line 722
    :cond_11
    const-string v15, "-"

    .line 723
    .line 724
    invoke-static {v12, v15, v10}, Landroidx/compose/foundation/b;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 725
    .line 726
    .line 727
    move-result-object v15

    .line 728
    invoke-interface {v1, v15}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 729
    .line 730
    .line 731
    move-result v23

    .line 732
    if-eqz v23, :cond_12

    .line 733
    .line 734
    invoke-interface {v1, v15}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 735
    .line 736
    .line 737
    move-result-object v1

    .line 738
    check-cast v1, Landroid/graphics/Typeface;

    .line 739
    .line 740
    goto :goto_f

    .line 741
    :cond_12
    invoke-virtual {v14}, Lr/w;->i()Lw/a;

    .line 742
    .line 743
    .line 744
    move-result-object v1

    .line 745
    if-eqz v1, :cond_1a

    .line 746
    .line 747
    iget-object v15, v1, Lw/a;->a:Lx/j;

    .line 748
    .line 749
    iput-object v12, v15, Lx/j;->a:Ljava/lang/String;

    .line 750
    .line 751
    iput-object v10, v15, Lx/j;->b:Ljava/lang/String;

    .line 752
    .line 753
    iget-object v8, v1, Lw/a;->b:Ljava/util/HashMap;

    .line 754
    .line 755
    invoke-virtual {v8, v15}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 756
    .line 757
    .line 758
    move-result-object v23

    .line 759
    check-cast v23, Landroid/graphics/Typeface;

    .line 760
    .line 761
    if-eqz v23, :cond_13

    .line 762
    .line 763
    move-object/from16 v25, v4

    .line 764
    .line 765
    move-object/from16 v1, v23

    .line 766
    .line 767
    move-object/from16 v23, v2

    .line 768
    .line 769
    goto/16 :goto_13

    .line 770
    .line 771
    :cond_13
    iget-object v7, v1, Lw/a;->c:Ljava/util/HashMap;

    .line 772
    .line 773
    invoke-virtual {v7, v12}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 774
    .line 775
    .line 776
    move-result-object v23

    .line 777
    check-cast v23, Landroid/graphics/Typeface;

    .line 778
    .line 779
    if-eqz v23, :cond_14

    .line 780
    .line 781
    move-object/from16 v25, v4

    .line 782
    .line 783
    move-object/from16 v1, v23

    .line 784
    .line 785
    move-object/from16 v23, v2

    .line 786
    .line 787
    goto :goto_10

    .line 788
    :cond_14
    move-object/from16 v23, v2

    .line 789
    .line 790
    iget-object v2, v3, Lx/d;->d:Landroid/graphics/Typeface;

    .line 791
    .line 792
    if-eqz v2, :cond_15

    .line 793
    .line 794
    move-object v1, v2

    .line 795
    move-object/from16 v25, v4

    .line 796
    .line 797
    goto :goto_10

    .line 798
    :cond_15
    new-instance v2, Ljava/lang/StringBuilder;

    .line 799
    .line 800
    move-object/from16 v25, v4

    .line 801
    .line 802
    const-string v4, "fonts/"

    .line 803
    .line 804
    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 805
    .line 806
    .line 807
    invoke-virtual {v2, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 808
    .line 809
    .line 810
    iget-object v4, v1, Lw/a;->e:Ljava/lang/String;

    .line 811
    .line 812
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 813
    .line 814
    .line 815
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 816
    .line 817
    .line 818
    move-result-object v2

    .line 819
    iget-object v1, v1, Lw/a;->d:Landroid/content/res/AssetManager;

    .line 820
    .line 821
    invoke-static {v1, v2}, Landroid/graphics/Typeface;->createFromAsset(Landroid/content/res/AssetManager;Ljava/lang/String;)Landroid/graphics/Typeface;

    .line 822
    .line 823
    .line 824
    move-result-object v1

    .line 825
    invoke-virtual {v7, v12, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 826
    .line 827
    .line 828
    :goto_10
    const-string v2, "Italic"

    .line 829
    .line 830
    invoke-virtual {v10, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 831
    .line 832
    .line 833
    move-result v2

    .line 834
    const-string v4, "Bold"

    .line 835
    .line 836
    invoke-virtual {v10, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 837
    .line 838
    .line 839
    move-result v4

    .line 840
    if-eqz v2, :cond_16

    .line 841
    .line 842
    if-eqz v4, :cond_16

    .line 843
    .line 844
    move/from16 v2, v17

    .line 845
    .line 846
    goto :goto_11

    .line 847
    :cond_16
    if-eqz v2, :cond_17

    .line 848
    .line 849
    move/from16 v2, v21

    .line 850
    .line 851
    goto :goto_11

    .line 852
    :cond_17
    if-eqz v4, :cond_18

    .line 853
    .line 854
    move/from16 v2, v22

    .line 855
    .line 856
    goto :goto_11

    .line 857
    :cond_18
    const/4 v2, 0x0

    .line 858
    :goto_11
    invoke-virtual {v1}, Landroid/graphics/Typeface;->getStyle()I

    .line 859
    .line 860
    .line 861
    move-result v4

    .line 862
    if-ne v4, v2, :cond_19

    .line 863
    .line 864
    goto :goto_12

    .line 865
    :cond_19
    invoke-static {v1, v2}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    .line 866
    .line 867
    .line 868
    move-result-object v1

    .line 869
    :goto_12
    invoke-virtual {v8, v15, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 870
    .line 871
    .line 872
    goto :goto_13

    .line 873
    :cond_1a
    move-object/from16 v23, v2

    .line 874
    .line 875
    move-object/from16 v25, v4

    .line 876
    .line 877
    const/4 v1, 0x0

    .line 878
    :goto_13
    if-eqz v1, :cond_1b

    .line 879
    .line 880
    goto :goto_14

    .line 881
    :cond_1b
    iget-object v1, v3, Lx/d;->d:Landroid/graphics/Typeface;

    .line 882
    .line 883
    :goto_14
    if-nez v1, :cond_1d

    .line 884
    .line 885
    :cond_1c
    move-object/from16 v7, p1

    .line 886
    .line 887
    goto/16 :goto_27

    .line 888
    .line 889
    :cond_1d
    iget-object v2, v9, Lx/c;->a:Ljava/lang/String;

    .line 890
    .line 891
    iget-object v4, v14, Lr/w;->v:Lr/h0;

    .line 892
    .line 893
    if-eqz v4, :cond_1f

    .line 894
    .line 895
    iget-object v7, v0, La0/a;->p:La0/f;

    .line 896
    .line 897
    iget-object v7, v7, La0/f;->c:Ljava/lang/String;

    .line 898
    .line 899
    iget-object v7, v4, Lr/h0;->a:Ljava/util/HashMap;

    .line 900
    .line 901
    iget-boolean v4, v4, Lr/h0;->b:Z

    .line 902
    .line 903
    if-eqz v4, :cond_1e

    .line 904
    .line 905
    invoke-virtual {v7, v2}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 906
    .line 907
    .line 908
    move-result v8

    .line 909
    if-eqz v8, :cond_1e

    .line 910
    .line 911
    invoke-virtual {v7, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 912
    .line 913
    .line 914
    move-result-object v2

    .line 915
    check-cast v2, Ljava/lang/String;

    .line 916
    .line 917
    goto :goto_15

    .line 918
    :cond_1e
    if-eqz v4, :cond_1f

    .line 919
    .line 920
    invoke-virtual {v7, v2, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 921
    .line 922
    .line 923
    :cond_1f
    :goto_15
    invoke-virtual {v13, v1}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 924
    .line 925
    .line 926
    iget-object v1, v0, La0/l;->c0:Lu/x;

    .line 927
    .line 928
    if-eqz v1, :cond_20

    .line 929
    .line 930
    invoke-virtual {v1}, Lu/x;->f()Ljava/lang/Object;

    .line 931
    .line 932
    .line 933
    move-result-object v1

    .line 934
    check-cast v1, Ljava/lang/Float;

    .line 935
    .line 936
    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    .line 937
    .line 938
    .line 939
    move-result v1

    .line 940
    goto :goto_16

    .line 941
    :cond_20
    iget v1, v9, Lx/c;->c:F

    .line 942
    .line 943
    :goto_16
    invoke-static {}, Le0/l;->c()F

    .line 944
    .line 945
    .line 946
    move-result v4

    .line 947
    mul-float/2addr v4, v1

    .line 948
    invoke-virtual {v13, v4}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 949
    .line 950
    .line 951
    invoke-virtual {v13}, Landroid/graphics/Paint;->getTypeface()Landroid/graphics/Typeface;

    .line 952
    .line 953
    .line 954
    move-result-object v4

    .line 955
    invoke-virtual {v11, v4}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 956
    .line 957
    .line 958
    invoke-virtual {v13}, Landroid/graphics/Paint;->getTextSize()F

    .line 959
    .line 960
    .line 961
    move-result v4

    .line 962
    invoke-virtual {v11, v4}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 963
    .line 964
    .line 965
    iget v4, v9, Lx/c;->e:I

    .line 966
    .line 967
    int-to-float v4, v4

    .line 968
    div-float v4, v4, v16

    .line 969
    .line 970
    iget-object v7, v0, La0/l;->a0:Lu/x;

    .line 971
    .line 972
    if-eqz v7, :cond_21

    .line 973
    .line 974
    invoke-virtual {v7}, Lu/x;->f()Ljava/lang/Object;

    .line 975
    .line 976
    .line 977
    move-result-object v7

    .line 978
    check-cast v7, Ljava/lang/Float;

    .line 979
    .line 980
    invoke-virtual {v7}, Ljava/lang/Float;->floatValue()F

    .line 981
    .line 982
    .line 983
    move-result v7

    .line 984
    :goto_17
    add-float/2addr v4, v7

    .line 985
    goto :goto_18

    .line 986
    :cond_21
    if-eqz v20, :cond_22

    .line 987
    .line 988
    invoke-virtual/range {v20 .. v20}, Lu/e;->f()Ljava/lang/Object;

    .line 989
    .line 990
    .line 991
    move-result-object v7

    .line 992
    check-cast v7, Ljava/lang/Float;

    .line 993
    .line 994
    invoke-virtual {v7}, Ljava/lang/Float;->floatValue()F

    .line 995
    .line 996
    .line 997
    move-result v7

    .line 998
    goto :goto_17

    .line 999
    :cond_22
    :goto_18
    invoke-static {}, Le0/l;->c()F

    .line 1000
    .line 1001
    .line 1002
    move-result v7

    .line 1003
    mul-float/2addr v7, v4

    .line 1004
    mul-float/2addr v7, v1

    .line 1005
    div-float v7, v7, v18

    .line 1006
    .line 1007
    invoke-virtual {v2, v6, v5}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1008
    .line 1009
    .line 1010
    move-result-object v1

    .line 1011
    move-object/from16 v2, v25

    .line 1012
    .line 1013
    invoke-virtual {v1, v2, v5}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1014
    .line 1015
    .line 1016
    move-result-object v1

    .line 1017
    move-object/from16 v2, v23

    .line 1018
    .line 1019
    invoke-virtual {v1, v2, v5}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1020
    .line 1021
    .line 1022
    move-result-object v1

    .line 1023
    invoke-virtual {v1, v5}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 1024
    .line 1025
    .line 1026
    move-result-object v1

    .line 1027
    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 1028
    .line 1029
    .line 1030
    move-result-object v8

    .line 1031
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 1032
    .line 1033
    .line 1034
    move-result v10

    .line 1035
    const/4 v12, 0x0

    .line 1036
    const/4 v14, 0x0

    .line 1037
    const/4 v15, -0x1

    .line 1038
    :goto_19
    if-ge v12, v10, :cond_1c

    .line 1039
    .line 1040
    invoke-interface {v8, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1041
    .line 1042
    .line 1043
    move-result-object v1

    .line 1044
    check-cast v1, Ljava/lang/String;

    .line 1045
    .line 1046
    iget-object v2, v9, Lx/c;->m:Landroid/graphics/PointF;

    .line 1047
    .line 1048
    if-nez v2, :cond_23

    .line 1049
    .line 1050
    const/4 v2, 0x0

    .line 1051
    goto :goto_1a

    .line 1052
    :cond_23
    iget v5, v2, Landroid/graphics/PointF;->x:F

    .line 1053
    .line 1054
    move v2, v5

    .line 1055
    :goto_1a
    const/4 v4, 0x0

    .line 1056
    const/4 v6, 0x0

    .line 1057
    move v5, v7

    .line 1058
    move/from16 v7, v21

    .line 1059
    .line 1060
    invoke-virtual/range {v0 .. v6}, La0/l;->y(Ljava/lang/String;FLx/d;FFZ)Ljava/util/List;

    .line 1061
    .line 1062
    .line 1063
    move-result-object v1

    .line 1064
    const/4 v2, 0x0

    .line 1065
    :goto_1b
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 1066
    .line 1067
    .line 1068
    move-result v4

    .line 1069
    if-ge v2, v4, :cond_2f

    .line 1070
    .line 1071
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1072
    .line 1073
    .line 1074
    move-result-object v4

    .line 1075
    check-cast v4, La0/k;

    .line 1076
    .line 1077
    add-int/lit8 v15, v15, 0x1

    .line 1078
    .line 1079
    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->save()I

    .line 1080
    .line 1081
    .line 1082
    iget-object v6, v4, La0/k;->a:Ljava/lang/String;

    .line 1083
    .line 1084
    invoke-virtual {v13, v6}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    .line 1085
    .line 1086
    .line 1087
    move-result v6

    .line 1088
    move-object/from16 v7, p1

    .line 1089
    .line 1090
    invoke-virtual {v0, v7, v9, v15, v6}, La0/l;->x(Landroid/graphics/Canvas;Lx/c;IF)Z

    .line 1091
    .line 1092
    .line 1093
    move-result v6

    .line 1094
    if-eqz v6, :cond_2e

    .line 1095
    .line 1096
    iget-object v6, v4, La0/k;->a:Ljava/lang/String;

    .line 1097
    .line 1098
    move-object/from16 p2, v1

    .line 1099
    .line 1100
    invoke-virtual {v6}, Ljava/lang/String;->toCharArray()[C

    .line 1101
    .line 1102
    .line 1103
    move-result-object v1

    .line 1104
    move/from16 v16, v2

    .line 1105
    .line 1106
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 1107
    .line 1108
    .line 1109
    move-result v2

    .line 1110
    move-object/from16 p4, v3

    .line 1111
    .line 1112
    const/4 v3, 0x0

    .line 1113
    invoke-static {v1, v3, v2}, Ljava/text/Bidi;->requiresBidi([CII)Z

    .line 1114
    .line 1115
    .line 1116
    move-result v1

    .line 1117
    if-eqz v1, :cond_28

    .line 1118
    .line 1119
    new-instance v1, Ljava/text/Bidi;

    .line 1120
    .line 1121
    const/4 v2, -0x2

    .line 1122
    invoke-direct {v1, v6, v2}, Ljava/text/Bidi;-><init>(Ljava/lang/String;I)V

    .line 1123
    .line 1124
    .line 1125
    invoke-virtual {v1}, Ljava/text/Bidi;->getRunCount()I

    .line 1126
    .line 1127
    .line 1128
    move-result v2

    .line 1129
    new-array v3, v2, [B

    .line 1130
    .line 1131
    move/from16 v17, v5

    .line 1132
    .line 1133
    new-array v5, v2, [Ljava/lang/Integer;

    .line 1134
    .line 1135
    move-object/from16 v18, v8

    .line 1136
    .line 1137
    const/4 v8, 0x0

    .line 1138
    :goto_1c
    if-ge v8, v2, :cond_24

    .line 1139
    .line 1140
    move/from16 v20, v10

    .line 1141
    .line 1142
    invoke-virtual {v1, v8}, Ljava/text/Bidi;->getRunLevel(I)I

    .line 1143
    .line 1144
    .line 1145
    move-result v10

    .line 1146
    int-to-byte v10, v10

    .line 1147
    aput-byte v10, v3, v8

    .line 1148
    .line 1149
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1150
    .line 1151
    .line 1152
    move-result-object v10

    .line 1153
    aput-object v10, v5, v8

    .line 1154
    .line 1155
    add-int/lit8 v8, v8, 0x1

    .line 1156
    .line 1157
    move/from16 v10, v20

    .line 1158
    .line 1159
    goto :goto_1c

    .line 1160
    :cond_24
    move/from16 v20, v10

    .line 1161
    .line 1162
    const/4 v8, 0x0

    .line 1163
    invoke-static {v3, v8, v5, v8, v2}, Ljava/text/Bidi;->reorderVisually([BI[Ljava/lang/Object;II)V

    .line 1164
    .line 1165
    .line 1166
    iget-object v3, v0, La0/l;->F:Ljava/lang/StringBuilder;

    .line 1167
    .line 1168
    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 1169
    .line 1170
    .line 1171
    const/4 v8, 0x0

    .line 1172
    :goto_1d
    if-ge v8, v2, :cond_27

    .line 1173
    .line 1174
    aget-object v10, v5, v8

    .line 1175
    .line 1176
    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    .line 1177
    .line 1178
    .line 1179
    move-result v10

    .line 1180
    move/from16 v23, v2

    .line 1181
    .line 1182
    invoke-virtual {v1, v10}, Ljava/text/Bidi;->getRunStart(I)I

    .line 1183
    .line 1184
    .line 1185
    move-result v2

    .line 1186
    move-object/from16 v25, v5

    .line 1187
    .line 1188
    invoke-virtual {v1, v10}, Ljava/text/Bidi;->getRunLimit(I)I

    .line 1189
    .line 1190
    .line 1191
    move-result v5

    .line 1192
    invoke-virtual {v1, v10}, Ljava/text/Bidi;->getRunLevel(I)I

    .line 1193
    .line 1194
    .line 1195
    move-result v10

    .line 1196
    invoke-virtual {v6, v2, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 1197
    .line 1198
    .line 1199
    move-result-object v2

    .line 1200
    and-int/lit8 v5, v10, 0x1

    .line 1201
    .line 1202
    if-nez v5, :cond_25

    .line 1203
    .line 1204
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1205
    .line 1206
    .line 1207
    move-object/from16 v26, v1

    .line 1208
    .line 1209
    goto :goto_1f

    .line 1210
    :cond_25
    iget-object v5, v0, La0/l;->G:Ljava/lang/StringBuilder;

    .line 1211
    .line 1212
    const/4 v10, 0x0

    .line 1213
    invoke-virtual {v5, v10}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 1214
    .line 1215
    .line 1216
    move-object/from16 v26, v1

    .line 1217
    .line 1218
    :goto_1e
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 1219
    .line 1220
    .line 1221
    move-result v1

    .line 1222
    if-ge v10, v1, :cond_26

    .line 1223
    .line 1224
    invoke-virtual {v0, v10, v2}, La0/l;->r(ILjava/lang/String;)Ljava/lang/String;

    .line 1225
    .line 1226
    .line 1227
    move-result-object v1

    .line 1228
    move-object/from16 v27, v2

    .line 1229
    .line 1230
    const/4 v2, 0x0

    .line 1231
    invoke-virtual {v5, v2, v1}, Ljava/lang/StringBuilder;->insert(ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 1232
    .line 1233
    .line 1234
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 1235
    .line 1236
    .line 1237
    move-result v1

    .line 1238
    add-int/2addr v10, v1

    .line 1239
    move-object/from16 v2, v27

    .line 1240
    .line 1241
    goto :goto_1e

    .line 1242
    :cond_26
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 1243
    .line 1244
    .line 1245
    :goto_1f
    add-int/lit8 v8, v8, 0x1

    .line 1246
    .line 1247
    move/from16 v2, v23

    .line 1248
    .line 1249
    move-object/from16 v5, v25

    .line 1250
    .line 1251
    move-object/from16 v1, v26

    .line 1252
    .line 1253
    goto :goto_1d

    .line 1254
    :cond_27
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1255
    .line 1256
    .line 1257
    move-result-object v6

    .line 1258
    goto :goto_20

    .line 1259
    :cond_28
    move/from16 v17, v5

    .line 1260
    .line 1261
    move-object/from16 v18, v8

    .line 1262
    .line 1263
    move/from16 v20, v10

    .line 1264
    .line 1265
    :goto_20
    iget-object v1, v0, La0/l;->N:Ljava/util/ArrayList;

    .line 1266
    .line 1267
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 1268
    .line 1269
    .line 1270
    const/4 v2, 0x0

    .line 1271
    :goto_21
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 1272
    .line 1273
    .line 1274
    move-result v3

    .line 1275
    if-ge v2, v3, :cond_29

    .line 1276
    .line 1277
    invoke-virtual {v0, v2, v6}, La0/l;->r(ILjava/lang/String;)Ljava/lang/String;

    .line 1278
    .line 1279
    .line 1280
    move-result-object v3

    .line 1281
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1282
    .line 1283
    .line 1284
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 1285
    .line 1286
    .line 1287
    move-result v3

    .line 1288
    add-int/2addr v2, v3

    .line 1289
    goto :goto_21

    .line 1290
    :cond_29
    const/4 v2, 0x0

    .line 1291
    :goto_22
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 1292
    .line 1293
    .line 1294
    move-result v3

    .line 1295
    if-ge v2, v3, :cond_2d

    .line 1296
    .line 1297
    iget-object v3, v0, La0/l;->E:Ljava/lang/StringBuilder;

    .line 1298
    .line 1299
    const/4 v8, 0x0

    .line 1300
    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 1301
    .line 1302
    .line 1303
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1304
    .line 1305
    .line 1306
    move-result-object v5

    .line 1307
    check-cast v5, Ljava/lang/String;

    .line 1308
    .line 1309
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1310
    .line 1311
    .line 1312
    add-int/lit8 v5, v2, 0x1

    .line 1313
    .line 1314
    :goto_23
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 1315
    .line 1316
    .line 1317
    move-result v6

    .line 1318
    if-ge v5, v6, :cond_2b

    .line 1319
    .line 1320
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1321
    .line 1322
    .line 1323
    move-result-object v6

    .line 1324
    check-cast v6, Ljava/lang/String;

    .line 1325
    .line 1326
    const/4 v8, 0x0

    .line 1327
    :goto_24
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 1328
    .line 1329
    .line 1330
    move-result v10

    .line 1331
    if-ge v8, v10, :cond_2b

    .line 1332
    .line 1333
    invoke-virtual {v6, v8}, Ljava/lang/String;->codePointAt(I)I

    .line 1334
    .line 1335
    .line 1336
    move-result v10

    .line 1337
    invoke-static {v10}, Ljava/lang/Character;->getDirectionality(I)B

    .line 1338
    .line 1339
    .line 1340
    move-result v10

    .line 1341
    move-object/from16 v23, v1

    .line 1342
    .line 1343
    const/4 v1, 0x2

    .line 1344
    if-ne v10, v1, :cond_2a

    .line 1345
    .line 1346
    const/4 v10, 0x0

    .line 1347
    invoke-virtual {v3, v10, v6}, Ljava/lang/StringBuilder;->insert(ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 1348
    .line 1349
    .line 1350
    add-int/lit8 v5, v5, 0x1

    .line 1351
    .line 1352
    move-object/from16 v1, v23

    .line 1353
    .line 1354
    goto :goto_23

    .line 1355
    :cond_2a
    const/4 v10, 0x0

    .line 1356
    add-int/lit8 v8, v8, 0x1

    .line 1357
    .line 1358
    move-object/from16 v1, v23

    .line 1359
    .line 1360
    goto :goto_24

    .line 1361
    :cond_2b
    move-object/from16 v23, v1

    .line 1362
    .line 1363
    const/4 v1, 0x2

    .line 1364
    const/4 v10, 0x0

    .line 1365
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1366
    .line 1367
    .line 1368
    move-result-object v3

    .line 1369
    add-int/2addr v2, v14

    .line 1370
    move/from16 v8, p3

    .line 1371
    .line 1372
    invoke-virtual {v0, v9, v8, v2}, La0/l;->s(Lx/c;II)V

    .line 1373
    .line 1374
    .line 1375
    iget-boolean v2, v9, Lx/c;->k:Z

    .line 1376
    .line 1377
    if-eqz v2, :cond_2c

    .line 1378
    .line 1379
    invoke-static {v3, v13, v7}, La0/l;->t(Ljava/lang/String;Landroid/graphics/Paint;Landroid/graphics/Canvas;)V

    .line 1380
    .line 1381
    .line 1382
    invoke-static {v3, v11, v7}, La0/l;->t(Ljava/lang/String;Landroid/graphics/Paint;Landroid/graphics/Canvas;)V

    .line 1383
    .line 1384
    .line 1385
    goto :goto_25

    .line 1386
    :cond_2c
    invoke-static {v3, v11, v7}, La0/l;->t(Ljava/lang/String;Landroid/graphics/Paint;Landroid/graphics/Canvas;)V

    .line 1387
    .line 1388
    .line 1389
    invoke-static {v3, v13, v7}, La0/l;->t(Ljava/lang/String;Landroid/graphics/Paint;Landroid/graphics/Canvas;)V

    .line 1390
    .line 1391
    .line 1392
    :goto_25
    invoke-virtual {v13, v3}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    .line 1393
    .line 1394
    .line 1395
    move-result v2

    .line 1396
    add-float v2, v2, v17

    .line 1397
    .line 1398
    const/4 v3, 0x0

    .line 1399
    invoke-virtual {v7, v2, v3}, Landroid/graphics/Canvas;->translate(FF)V

    .line 1400
    .line 1401
    .line 1402
    move v2, v5

    .line 1403
    move-object/from16 v1, v23

    .line 1404
    .line 1405
    goto :goto_22

    .line 1406
    :cond_2d
    move/from16 v8, p3

    .line 1407
    .line 1408
    const/4 v1, 0x2

    .line 1409
    const/4 v3, 0x0

    .line 1410
    const/4 v10, 0x0

    .line 1411
    goto :goto_26

    .line 1412
    :cond_2e
    move-object/from16 p2, v1

    .line 1413
    .line 1414
    move/from16 v16, v2

    .line 1415
    .line 1416
    move-object/from16 p4, v3

    .line 1417
    .line 1418
    move/from16 v17, v5

    .line 1419
    .line 1420
    move-object/from16 v18, v8

    .line 1421
    .line 1422
    move/from16 v20, v10

    .line 1423
    .line 1424
    const/4 v1, 0x2

    .line 1425
    const/4 v3, 0x0

    .line 1426
    const/4 v10, 0x0

    .line 1427
    move/from16 v8, p3

    .line 1428
    .line 1429
    :goto_26
    iget-object v2, v4, La0/k;->a:Ljava/lang/String;

    .line 1430
    .line 1431
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 1432
    .line 1433
    .line 1434
    move-result v2

    .line 1435
    add-int/2addr v14, v2

    .line 1436
    invoke-virtual {v7}, Landroid/graphics/Canvas;->restore()V

    .line 1437
    .line 1438
    .line 1439
    add-int/lit8 v2, v16, 0x1

    .line 1440
    .line 1441
    move-object/from16 v3, p4

    .line 1442
    .line 1443
    move v7, v1

    .line 1444
    move/from16 v5, v17

    .line 1445
    .line 1446
    move-object/from16 v8, v18

    .line 1447
    .line 1448
    move/from16 v10, v20

    .line 1449
    .line 1450
    move-object/from16 v1, p2

    .line 1451
    .line 1452
    goto/16 :goto_1b

    .line 1453
    .line 1454
    :cond_2f
    move-object/from16 p4, v3

    .line 1455
    .line 1456
    move/from16 v17, v5

    .line 1457
    .line 1458
    move v1, v7

    .line 1459
    move-object/from16 v18, v8

    .line 1460
    .line 1461
    move/from16 v20, v10

    .line 1462
    .line 1463
    const/4 v3, 0x0

    .line 1464
    const/4 v10, 0x0

    .line 1465
    move-object/from16 v7, p1

    .line 1466
    .line 1467
    move/from16 v8, p3

    .line 1468
    .line 1469
    add-int/lit8 v12, v12, 0x1

    .line 1470
    .line 1471
    move-object/from16 v3, p4

    .line 1472
    .line 1473
    move/from16 v21, v1

    .line 1474
    .line 1475
    move/from16 v7, v17

    .line 1476
    .line 1477
    move-object/from16 v8, v18

    .line 1478
    .line 1479
    move/from16 v10, v20

    .line 1480
    .line 1481
    goto/16 :goto_19

    .line 1482
    .line 1483
    :cond_30
    :goto_27
    invoke-virtual {v7}, Landroid/graphics/Canvas;->restore()V

    .line 1484
    .line 1485
    .line 1486
    return-void
.end method

.method public final r(ILjava/lang/String;)Ljava/lang/String;
    .locals 6

    .line 1
    invoke-virtual {p2, p1}, Ljava/lang/String;->codePointAt(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Ljava/lang/Character;->charCount(I)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    add-int/2addr v1, p1

    .line 10
    :goto_0
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-ge v1, v2, :cond_1

    .line 15
    .line 16
    invoke-virtual {p2, v1}, Ljava/lang/String;->codePointAt(I)I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    invoke-static {v2}, Ljava/lang/Character;->getType(I)I

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    const/16 v4, 0x10

    .line 25
    .line 26
    if-eq v3, v4, :cond_0

    .line 27
    .line 28
    invoke-static {v2}, Ljava/lang/Character;->getType(I)I

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    const/16 v4, 0x1b

    .line 33
    .line 34
    if-eq v3, v4, :cond_0

    .line 35
    .line 36
    invoke-static {v2}, Ljava/lang/Character;->getType(I)I

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    const/4 v4, 0x6

    .line 41
    if-eq v3, v4, :cond_0

    .line 42
    .line 43
    invoke-static {v2}, Ljava/lang/Character;->getType(I)I

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    const/16 v4, 0x1c

    .line 48
    .line 49
    if-eq v3, v4, :cond_0

    .line 50
    .line 51
    invoke-static {v2}, Ljava/lang/Character;->getType(I)I

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    const/16 v4, 0x8

    .line 56
    .line 57
    if-eq v3, v4, :cond_0

    .line 58
    .line 59
    invoke-static {v2}, Ljava/lang/Character;->getType(I)I

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    const/16 v4, 0x13

    .line 64
    .line 65
    if-ne v3, v4, :cond_1

    .line 66
    .line 67
    :cond_0
    invoke-static {v2}, Ljava/lang/Character;->charCount(I)I

    .line 68
    .line 69
    .line 70
    move-result v3

    .line 71
    add-int/2addr v1, v3

    .line 72
    mul-int/lit8 v0, v0, 0x1f

    .line 73
    .line 74
    add-int/2addr v0, v2

    .line 75
    goto :goto_0

    .line 76
    :cond_1
    int-to-long v2, v0

    .line 77
    iget-object v0, p0, La0/l;->M:Landroidx/collection/LongSparseArray;

    .line 78
    .line 79
    invoke-virtual {v0, v2, v3}, Landroidx/collection/LongSparseArray;->containsKey(J)Z

    .line 80
    .line 81
    .line 82
    move-result v4

    .line 83
    if-eqz v4, :cond_2

    .line 84
    .line 85
    invoke-virtual {v0, v2, v3}, Landroidx/collection/LongSparseArray;->get(J)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    check-cast p1, Ljava/lang/String;

    .line 90
    .line 91
    return-object p1

    .line 92
    :cond_2
    const/4 v4, 0x0

    .line 93
    iget-object v5, p0, La0/l;->D:Ljava/lang/StringBuilder;

    .line 94
    .line 95
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 96
    .line 97
    .line 98
    :goto_1
    if-ge p1, v1, :cond_3

    .line 99
    .line 100
    invoke-virtual {p2, p1}, Ljava/lang/String;->codePointAt(I)I

    .line 101
    .line 102
    .line 103
    move-result v4

    .line 104
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->appendCodePoint(I)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    invoke-static {v4}, Ljava/lang/Character;->charCount(I)I

    .line 108
    .line 109
    .line 110
    move-result v4

    .line 111
    add-int/2addr p1, v4

    .line 112
    goto :goto_1

    .line 113
    :cond_3
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    invoke-virtual {v0, v2, v3, p1}, Landroidx/collection/LongSparseArray;->put(JLjava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    return-object p1
.end method

.method public final s(Lx/c;II)V
    .locals 6

    .line 1
    iget-object v0, p0, La0/l;->U:Lu/x;

    .line 2
    .line 3
    iget-object v1, p0, La0/l;->J:La0/j;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lu/x;->f()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Ljava/lang/Integer;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-virtual {v1, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object v0, p0, La0/l;->T:Lu/f;

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {p0, p3}, La0/l;->w(I)Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_1

    .line 30
    .line 31
    invoke-virtual {v0}, Lu/e;->f()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Ljava/lang/Integer;

    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    invoke-virtual {v1, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    iget v0, p1, Lx/c;->h:I

    .line 46
    .line 47
    invoke-virtual {v1, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 48
    .line 49
    .line 50
    :goto_0
    iget-object v0, p0, La0/l;->W:Lu/x;

    .line 51
    .line 52
    iget-object v2, p0, La0/l;->K:La0/j;

    .line 53
    .line 54
    if-eqz v0, :cond_2

    .line 55
    .line 56
    invoke-virtual {v0}, Lu/x;->f()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    check-cast v0, Ljava/lang/Integer;

    .line 61
    .line 62
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    invoke-virtual {v2, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 67
    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_2
    iget-object v0, p0, La0/l;->V:Lu/f;

    .line 71
    .line 72
    if-eqz v0, :cond_3

    .line 73
    .line 74
    invoke-virtual {p0, p3}, La0/l;->w(I)Z

    .line 75
    .line 76
    .line 77
    move-result v3

    .line 78
    if-eqz v3, :cond_3

    .line 79
    .line 80
    invoke-virtual {v0}, Lu/e;->f()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    check-cast v0, Ljava/lang/Integer;

    .line 85
    .line 86
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    invoke-virtual {v2, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 91
    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_3
    iget v0, p1, Lx/c;->i:I

    .line 95
    .line 96
    invoke-virtual {v2, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 97
    .line 98
    .line 99
    :goto_1
    iget-object v0, p0, La0/a;->w:Lu/w;

    .line 100
    .line 101
    iget-object v0, v0, Lu/w;->p:Lu/e;

    .line 102
    .line 103
    const/16 v3, 0x64

    .line 104
    .line 105
    if-nez v0, :cond_4

    .line 106
    .line 107
    move v0, v3

    .line 108
    goto :goto_2

    .line 109
    :cond_4
    invoke-virtual {v0}, Lu/e;->f()Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    check-cast v0, Ljava/lang/Integer;

    .line 114
    .line 115
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    :goto_2
    iget-object v4, p0, La0/l;->b0:Lu/k;

    .line 120
    .line 121
    if-eqz v4, :cond_5

    .line 122
    .line 123
    invoke-virtual {p0, p3}, La0/l;->w(I)Z

    .line 124
    .line 125
    .line 126
    move-result v5

    .line 127
    if-eqz v5, :cond_5

    .line 128
    .line 129
    invoke-virtual {v4}, Lu/e;->f()Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v3

    .line 133
    check-cast v3, Ljava/lang/Integer;

    .line 134
    .line 135
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 136
    .line 137
    .line 138
    move-result v3

    .line 139
    :cond_5
    int-to-float v0, v0

    .line 140
    const/high16 v4, 0x437f0000    # 255.0f

    .line 141
    .line 142
    mul-float/2addr v0, v4

    .line 143
    const/high16 v5, 0x42c80000    # 100.0f

    .line 144
    .line 145
    div-float/2addr v0, v5

    .line 146
    int-to-float v3, v3

    .line 147
    div-float/2addr v3, v5

    .line 148
    mul-float/2addr v3, v0

    .line 149
    int-to-float p2, p2

    .line 150
    mul-float/2addr v3, p2

    .line 151
    div-float/2addr v3, v4

    .line 152
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 153
    .line 154
    .line 155
    move-result p2

    .line 156
    invoke-virtual {v1, p2}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v2, p2}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 160
    .line 161
    .line 162
    iget-object p2, p0, La0/l;->Y:Lu/x;

    .line 163
    .line 164
    if-eqz p2, :cond_6

    .line 165
    .line 166
    invoke-virtual {p2}, Lu/x;->f()Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object p1

    .line 170
    check-cast p1, Ljava/lang/Float;

    .line 171
    .line 172
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 173
    .line 174
    .line 175
    move-result p1

    .line 176
    invoke-virtual {v2, p1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 177
    .line 178
    .line 179
    return-void

    .line 180
    :cond_6
    iget-object p2, p0, La0/l;->X:Lu/i;

    .line 181
    .line 182
    if-eqz p2, :cond_7

    .line 183
    .line 184
    invoke-virtual {p0, p3}, La0/l;->w(I)Z

    .line 185
    .line 186
    .line 187
    move-result p3

    .line 188
    if-eqz p3, :cond_7

    .line 189
    .line 190
    invoke-virtual {p2}, Lu/e;->f()Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    check-cast p1, Ljava/lang/Float;

    .line 195
    .line 196
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 197
    .line 198
    .line 199
    move-result p1

    .line 200
    invoke-virtual {v2, p1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 201
    .line 202
    .line 203
    return-void

    .line 204
    :cond_7
    iget p1, p1, Lx/c;->j:F

    .line 205
    .line 206
    invoke-static {}, Le0/l;->c()F

    .line 207
    .line 208
    .line 209
    move-result p2

    .line 210
    mul-float/2addr p2, p1

    .line 211
    invoke-virtual {v2, p2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 212
    .line 213
    .line 214
    return-void
.end method

.method public final v(I)La0/k;
    .locals 4

    .line 1
    iget-object v0, p0, La0/l;->O:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    :goto_0
    if-ge v1, p1, :cond_0

    .line 8
    .line 9
    new-instance v2, La0/k;

    .line 10
    .line 11
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v3, ""

    .line 15
    .line 16
    iput-object v3, v2, La0/k;->a:Ljava/lang/String;

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    iput v3, v2, La0/k;->b:F

    .line 20
    .line 21
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    add-int/lit8 v1, v1, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    add-int/lit8 p1, p1, -0x1

    .line 28
    .line 29
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    check-cast p1, La0/k;

    .line 34
    .line 35
    return-object p1
.end method

.method public final w(I)Z
    .locals 5

    .line 1
    iget-object v0, p0, La0/l;->P:Lu/u;

    .line 2
    .line 3
    invoke-virtual {v0}, Lu/e;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lx/c;

    .line 8
    .line 9
    iget-object v0, v0, Lx/c;->a:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    iget-object v1, p0, La0/l;->e0:Lu/k;

    .line 16
    .line 17
    if-eqz v1, :cond_3

    .line 18
    .line 19
    iget-object v2, p0, La0/l;->f0:Lu/k;

    .line 20
    .line 21
    if-eqz v2, :cond_3

    .line 22
    .line 23
    invoke-virtual {v1}, Lu/e;->f()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    check-cast v3, Ljava/lang/Integer;

    .line 28
    .line 29
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    invoke-virtual {v2}, Lu/e;->f()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    check-cast v4, Ljava/lang/Integer;

    .line 38
    .line 39
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 40
    .line 41
    .line 42
    move-result v4

    .line 43
    invoke-static {v3, v4}, Ljava/lang/Math;->min(II)I

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    invoke-virtual {v1}, Lu/e;->f()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    check-cast v1, Ljava/lang/Integer;

    .line 52
    .line 53
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    invoke-virtual {v2}, Lu/e;->f()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    check-cast v2, Ljava/lang/Integer;

    .line 62
    .line 63
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    iget-object v2, p0, La0/l;->g0:Lu/k;

    .line 72
    .line 73
    if-eqz v2, :cond_0

    .line 74
    .line 75
    invoke-virtual {v2}, Lu/e;->f()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    check-cast v2, Ljava/lang/Integer;

    .line 80
    .line 81
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 82
    .line 83
    .line 84
    move-result v2

    .line 85
    add-int/2addr v3, v2

    .line 86
    add-int/2addr v1, v2

    .line 87
    :cond_0
    iget-object v2, p0, La0/l;->S:Lz/a0;

    .line 88
    .line 89
    sget-object v4, Lz/a0;->k:Lz/a0;

    .line 90
    .line 91
    if-ne v2, v4, :cond_1

    .line 92
    .line 93
    if-lt p1, v3, :cond_2

    .line 94
    .line 95
    if-ge p1, v1, :cond_2

    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_1
    int-to-float p1, p1

    .line 99
    int-to-float v0, v0

    .line 100
    div-float/2addr p1, v0

    .line 101
    const/high16 v0, 0x42c80000    # 100.0f

    .line 102
    .line 103
    mul-float/2addr p1, v0

    .line 104
    int-to-float v0, v3

    .line 105
    cmpl-float v0, p1, v0

    .line 106
    .line 107
    if-ltz v0, :cond_2

    .line 108
    .line 109
    int-to-float v0, v1

    .line 110
    cmpg-float p1, p1, v0

    .line 111
    .line 112
    if-gez p1, :cond_2

    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_2
    const/4 p1, 0x0

    .line 116
    return p1

    .line 117
    :cond_3
    :goto_0
    const/4 p1, 0x1

    .line 118
    return p1
.end method

.method public final x(Landroid/graphics/Canvas;Lx/c;IF)Z
    .locals 6

    .line 1
    iget-object v0, p2, Lx/c;->l:Landroid/graphics/PointF;

    .line 2
    .line 3
    iget-object v1, p2, Lx/c;->m:Landroid/graphics/PointF;

    .line 4
    .line 5
    invoke-static {}, Le0/l;->c()F

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    const/4 v3, 0x0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    move v4, v3

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget v4, p2, Lx/c;->f:F

    .line 15
    .line 16
    mul-float/2addr v4, v2

    .line 17
    iget v5, v0, Landroid/graphics/PointF;->y:F

    .line 18
    .line 19
    add-float/2addr v4, v5

    .line 20
    :goto_0
    int-to-float p3, p3

    .line 21
    iget v5, p2, Lx/c;->f:F

    .line 22
    .line 23
    mul-float/2addr p3, v5

    .line 24
    mul-float/2addr p3, v2

    .line 25
    add-float/2addr p3, v4

    .line 26
    iget-object v2, p0, La0/l;->Q:Lr/w;

    .line 27
    .line 28
    iget-boolean v2, v2, Lr/w;->F:Z

    .line 29
    .line 30
    if-eqz v2, :cond_1

    .line 31
    .line 32
    if-eqz v1, :cond_1

    .line 33
    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    iget v2, v0, Landroid/graphics/PointF;->y:F

    .line 37
    .line 38
    iget v4, v1, Landroid/graphics/PointF;->y:F

    .line 39
    .line 40
    add-float/2addr v2, v4

    .line 41
    iget v4, p2, Lx/c;->c:F

    .line 42
    .line 43
    add-float/2addr v2, v4

    .line 44
    cmpl-float v2, p3, v2

    .line 45
    .line 46
    if-ltz v2, :cond_1

    .line 47
    .line 48
    const/4 p1, 0x0

    .line 49
    return p1

    .line 50
    :cond_1
    if-nez v0, :cond_2

    .line 51
    .line 52
    move v0, v3

    .line 53
    goto :goto_1

    .line 54
    :cond_2
    iget v0, v0, Landroid/graphics/PointF;->x:F

    .line 55
    .line 56
    :goto_1
    if-nez v1, :cond_3

    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_3
    iget v3, v1, Landroid/graphics/PointF;->x:F

    .line 60
    .line 61
    :goto_2
    iget-object p2, p2, Lx/c;->d:Lx/b;

    .line 62
    .line 63
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 64
    .line 65
    .line 66
    move-result p2

    .line 67
    const/4 v1, 0x1

    .line 68
    if-eqz p2, :cond_6

    .line 69
    .line 70
    if-eq p2, v1, :cond_5

    .line 71
    .line 72
    const/4 v2, 0x2

    .line 73
    if-eq p2, v2, :cond_4

    .line 74
    .line 75
    return v1

    .line 76
    :cond_4
    const/high16 p2, 0x40000000    # 2.0f

    .line 77
    .line 78
    div-float/2addr v3, p2

    .line 79
    add-float/2addr v3, v0

    .line 80
    div-float/2addr p4, p2

    .line 81
    sub-float/2addr v3, p4

    .line 82
    invoke-virtual {p1, v3, p3}, Landroid/graphics/Canvas;->translate(FF)V

    .line 83
    .line 84
    .line 85
    return v1

    .line 86
    :cond_5
    add-float/2addr v0, v3

    .line 87
    sub-float/2addr v0, p4

    .line 88
    invoke-virtual {p1, v0, p3}, Landroid/graphics/Canvas;->translate(FF)V

    .line 89
    .line 90
    .line 91
    return v1

    .line 92
    :cond_6
    invoke-virtual {p1, v0, p3}, Landroid/graphics/Canvas;->translate(FF)V

    .line 93
    .line 94
    .line 95
    return v1
.end method

.method public final y(Ljava/lang/String;FLx/d;FFZ)Ljava/util/List;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x0

    .line 9
    move v5, v3

    .line 10
    move v7, v5

    .line 11
    move v8, v7

    .line 12
    move v9, v8

    .line 13
    move v11, v9

    .line 14
    move v6, v4

    .line 15
    move v10, v6

    .line 16
    move v12, v10

    .line 17
    :goto_0
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 18
    .line 19
    .line 20
    move-result v13

    .line 21
    if-ge v5, v13, :cond_7

    .line 22
    .line 23
    invoke-virtual {v1, v5}, Ljava/lang/String;->charAt(I)C

    .line 24
    .line 25
    .line 26
    move-result v13

    .line 27
    if-eqz p6, :cond_1

    .line 28
    .line 29
    iget-object v14, v2, Lx/d;->a:Ljava/lang/String;

    .line 30
    .line 31
    iget-object v15, v2, Lx/d;->c:Ljava/lang/String;

    .line 32
    .line 33
    invoke-static {v13, v14, v15}, Lx/e;->a(CLjava/lang/String;Ljava/lang/String;)I

    .line 34
    .line 35
    .line 36
    move-result v14

    .line 37
    iget-object v15, v0, La0/l;->R:Lr/i;

    .line 38
    .line 39
    iget-object v15, v15, Lr/i;->h:Landroidx/collection/SparseArrayCompat;

    .line 40
    .line 41
    invoke-virtual {v15, v14}, Landroidx/collection/SparseArrayCompat;->get(I)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v14

    .line 45
    check-cast v14, Lx/e;

    .line 46
    .line 47
    if-nez v14, :cond_0

    .line 48
    .line 49
    goto/16 :goto_3

    .line 50
    .line 51
    :cond_0
    iget-wide v14, v14, Lx/e;->c:D

    .line 52
    .line 53
    double-to-float v14, v14

    .line 54
    mul-float v14, v14, p4

    .line 55
    .line 56
    invoke-static {}, Le0/l;->c()F

    .line 57
    .line 58
    .line 59
    move-result v15

    .line 60
    mul-float/2addr v15, v14

    .line 61
    add-float v15, v15, p5

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_1
    add-int/lit8 v14, v5, 0x1

    .line 65
    .line 66
    invoke-virtual {v1, v5, v14}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v14

    .line 70
    iget-object v15, v0, La0/l;->J:La0/j;

    .line 71
    .line 72
    invoke-virtual {v15, v14}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    .line 73
    .line 74
    .line 75
    move-result v14

    .line 76
    add-float v15, v14, p5

    .line 77
    .line 78
    :goto_1
    const/16 v14, 0x20

    .line 79
    .line 80
    if-ne v13, v14, :cond_2

    .line 81
    .line 82
    const/4 v9, 0x1

    .line 83
    move v12, v15

    .line 84
    goto :goto_2

    .line 85
    :cond_2
    if-eqz v9, :cond_3

    .line 86
    .line 87
    move v9, v3

    .line 88
    move v11, v5

    .line 89
    move v10, v15

    .line 90
    goto :goto_2

    .line 91
    :cond_3
    add-float/2addr v10, v15

    .line 92
    :goto_2
    add-float/2addr v6, v15

    .line 93
    cmpl-float v16, p2, v4

    .line 94
    .line 95
    if-lez v16, :cond_6

    .line 96
    .line 97
    cmpl-float v16, v6, p2

    .line 98
    .line 99
    if-ltz v16, :cond_6

    .line 100
    .line 101
    if-ne v13, v14, :cond_4

    .line 102
    .line 103
    goto :goto_3

    .line 104
    :cond_4
    add-int/lit8 v7, v7, 0x1

    .line 105
    .line 106
    invoke-virtual {v0, v7}, La0/l;->v(I)La0/k;

    .line 107
    .line 108
    .line 109
    move-result-object v13

    .line 110
    if-ne v11, v8, :cond_5

    .line 111
    .line 112
    invoke-virtual {v1, v8, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v8

    .line 116
    invoke-virtual {v8}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v10

    .line 120
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    .line 121
    .line 122
    .line 123
    move-result v11

    .line 124
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 125
    .line 126
    .line 127
    move-result v8

    .line 128
    sub-int/2addr v11, v8

    .line 129
    int-to-float v8, v11

    .line 130
    mul-float/2addr v8, v12

    .line 131
    sub-float/2addr v6, v15

    .line 132
    sub-float/2addr v6, v8

    .line 133
    iput-object v10, v13, La0/k;->a:Ljava/lang/String;

    .line 134
    .line 135
    iput v6, v13, La0/k;->b:F

    .line 136
    .line 137
    move v8, v5

    .line 138
    move v11, v8

    .line 139
    move v6, v15

    .line 140
    move v10, v6

    .line 141
    goto :goto_3

    .line 142
    :cond_5
    add-int/lit8 v14, v11, -0x1

    .line 143
    .line 144
    invoke-virtual {v1, v8, v14}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v8

    .line 148
    invoke-virtual {v8}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v14

    .line 152
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 153
    .line 154
    .line 155
    move-result v8

    .line 156
    invoke-virtual {v14}, Ljava/lang/String;->length()I

    .line 157
    .line 158
    .line 159
    move-result v15

    .line 160
    sub-int/2addr v8, v15

    .line 161
    int-to-float v8, v8

    .line 162
    mul-float/2addr v8, v12

    .line 163
    sub-float/2addr v6, v10

    .line 164
    sub-float/2addr v6, v8

    .line 165
    sub-float/2addr v6, v12

    .line 166
    iput-object v14, v13, La0/k;->a:Ljava/lang/String;

    .line 167
    .line 168
    iput v6, v13, La0/k;->b:F

    .line 169
    .line 170
    move v6, v10

    .line 171
    move v8, v11

    .line 172
    :cond_6
    :goto_3
    add-int/lit8 v5, v5, 0x1

    .line 173
    .line 174
    goto/16 :goto_0

    .line 175
    .line 176
    :cond_7
    cmpl-float v2, v6, v4

    .line 177
    .line 178
    if-lez v2, :cond_8

    .line 179
    .line 180
    add-int/lit8 v7, v7, 0x1

    .line 181
    .line 182
    invoke-virtual {v0, v7}, La0/l;->v(I)La0/k;

    .line 183
    .line 184
    .line 185
    move-result-object v2

    .line 186
    invoke-virtual {v1, v8}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v1

    .line 190
    iput-object v1, v2, La0/k;->a:Ljava/lang/String;

    .line 191
    .line 192
    iput v6, v2, La0/k;->b:F

    .line 193
    .line 194
    :cond_8
    iget-object v1, v0, La0/l;->O:Ljava/util/ArrayList;

    .line 195
    .line 196
    invoke-virtual {v1, v3, v7}, Ljava/util/ArrayList;->subList(II)Ljava/util/List;

    .line 197
    .line 198
    .line 199
    move-result-object v1

    .line 200
    return-object v1
.end method
