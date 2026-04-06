.class public abstract Lt/b;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lu/a;
.implements Lt/l;
.implements Lt/f;


# instance fields
.field public final a:Landroid/graphics/PathMeasure;

.field public final b:Landroid/graphics/Path;

.field public final c:Landroid/graphics/Path;

.field public final d:Landroid/graphics/RectF;

.field public final e:Lr/w;

.field public final f:La0/a;

.field public final g:Ljava/util/ArrayList;

.field public final h:[F

.field public final i:Ls/a;

.field public final j:Lu/i;

.field public final k:Lu/k;

.field public final l:Ljava/util/ArrayList;

.field public final m:Lu/i;

.field public n:Lu/x;

.field public o:Lu/e;

.field public p:F


# direct methods
.method public constructor <init>(Lr/w;La0/a;Landroid/graphics/Paint$Cap;Landroid/graphics/Paint$Join;FLy/d;Ly/b;Ljava/util/List;Ly/b;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/graphics/PathMeasure;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/graphics/PathMeasure;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lt/b;->a:Landroid/graphics/PathMeasure;

    .line 10
    .line 11
    new-instance v0, Landroid/graphics/Path;

    .line 12
    .line 13
    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lt/b;->b:Landroid/graphics/Path;

    .line 17
    .line 18
    new-instance v0, Landroid/graphics/Path;

    .line 19
    .line 20
    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lt/b;->c:Landroid/graphics/Path;

    .line 24
    .line 25
    new-instance v0, Landroid/graphics/RectF;

    .line 26
    .line 27
    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lt/b;->d:Landroid/graphics/RectF;

    .line 31
    .line 32
    new-instance v0, Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object v0, p0, Lt/b;->g:Ljava/util/ArrayList;

    .line 38
    .line 39
    new-instance v0, Ls/a;

    .line 40
    .line 41
    const/4 v1, 0x1

    .line 42
    invoke-direct {v0, v1}, Ls/a;-><init>(I)V

    .line 43
    .line 44
    .line 45
    iput-object v0, p0, Lt/b;->i:Ls/a;

    .line 46
    .line 47
    const/4 v1, 0x0

    .line 48
    iput v1, p0, Lt/b;->p:F

    .line 49
    .line 50
    iput-object p1, p0, Lt/b;->e:Lr/w;

    .line 51
    .line 52
    iput-object p2, p0, Lt/b;->f:La0/a;

    .line 53
    .line 54
    sget-object p1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 55
    .line 56
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0, p3}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, p4}, Landroid/graphics/Paint;->setStrokeJoin(Landroid/graphics/Paint$Join;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0, p5}, Landroid/graphics/Paint;->setStrokeMiter(F)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p6}, Ly/d;->a()Lu/e;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    check-cast p1, Lu/k;

    .line 73
    .line 74
    iput-object p1, p0, Lt/b;->k:Lu/k;

    .line 75
    .line 76
    invoke-virtual {p7}, Ly/b;->e()Lu/i;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    iput-object p1, p0, Lt/b;->j:Lu/i;

    .line 81
    .line 82
    if-nez p9, :cond_0

    .line 83
    .line 84
    const/4 p1, 0x0

    .line 85
    iput-object p1, p0, Lt/b;->m:Lu/i;

    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_0
    invoke-virtual {p9}, Ly/b;->e()Lu/i;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    iput-object p1, p0, Lt/b;->m:Lu/i;

    .line 93
    .line 94
    :goto_0
    new-instance p1, Ljava/util/ArrayList;

    .line 95
    .line 96
    invoke-interface {p8}, Ljava/util/List;->size()I

    .line 97
    .line 98
    .line 99
    move-result p3

    .line 100
    invoke-direct {p1, p3}, Ljava/util/ArrayList;-><init>(I)V

    .line 101
    .line 102
    .line 103
    iput-object p1, p0, Lt/b;->l:Ljava/util/ArrayList;

    .line 104
    .line 105
    invoke-interface {p8}, Ljava/util/List;->size()I

    .line 106
    .line 107
    .line 108
    move-result p1

    .line 109
    new-array p1, p1, [F

    .line 110
    .line 111
    iput-object p1, p0, Lt/b;->h:[F

    .line 112
    .line 113
    const/4 p1, 0x0

    .line 114
    move p3, p1

    .line 115
    :goto_1
    invoke-interface {p8}, Ljava/util/List;->size()I

    .line 116
    .line 117
    .line 118
    move-result p4

    .line 119
    if-ge p3, p4, :cond_1

    .line 120
    .line 121
    iget-object p4, p0, Lt/b;->l:Ljava/util/ArrayList;

    .line 122
    .line 123
    invoke-interface {p8, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object p5

    .line 127
    check-cast p5, Ly/b;

    .line 128
    .line 129
    invoke-virtual {p5}, Ly/b;->e()Lu/i;

    .line 130
    .line 131
    .line 132
    move-result-object p5

    .line 133
    invoke-virtual {p4, p5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    add-int/lit8 p3, p3, 0x1

    .line 137
    .line 138
    goto :goto_1

    .line 139
    :cond_1
    iget-object p3, p0, Lt/b;->k:Lu/k;

    .line 140
    .line 141
    invoke-virtual {p2, p3}, La0/a;->g(Lu/e;)V

    .line 142
    .line 143
    .line 144
    iget-object p3, p0, Lt/b;->j:Lu/i;

    .line 145
    .line 146
    invoke-virtual {p2, p3}, La0/a;->g(Lu/e;)V

    .line 147
    .line 148
    .line 149
    move p3, p1

    .line 150
    :goto_2
    iget-object p4, p0, Lt/b;->l:Ljava/util/ArrayList;

    .line 151
    .line 152
    invoke-virtual {p4}, Ljava/util/ArrayList;->size()I

    .line 153
    .line 154
    .line 155
    move-result p4

    .line 156
    if-ge p3, p4, :cond_2

    .line 157
    .line 158
    iget-object p4, p0, Lt/b;->l:Ljava/util/ArrayList;

    .line 159
    .line 160
    invoke-virtual {p4, p3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object p4

    .line 164
    check-cast p4, Lu/e;

    .line 165
    .line 166
    invoke-virtual {p2, p4}, La0/a;->g(Lu/e;)V

    .line 167
    .line 168
    .line 169
    add-int/lit8 p3, p3, 0x1

    .line 170
    .line 171
    goto :goto_2

    .line 172
    :cond_2
    iget-object p3, p0, Lt/b;->m:Lu/i;

    .line 173
    .line 174
    if-eqz p3, :cond_3

    .line 175
    .line 176
    invoke-virtual {p2, p3}, La0/a;->g(Lu/e;)V

    .line 177
    .line 178
    .line 179
    :cond_3
    iget-object p3, p0, Lt/b;->k:Lu/k;

    .line 180
    .line 181
    invoke-virtual {p3, p0}, Lu/e;->a(Lu/a;)V

    .line 182
    .line 183
    .line 184
    iget-object p3, p0, Lt/b;->j:Lu/i;

    .line 185
    .line 186
    invoke-virtual {p3, p0}, Lu/e;->a(Lu/a;)V

    .line 187
    .line 188
    .line 189
    :goto_3
    invoke-interface {p8}, Ljava/util/List;->size()I

    .line 190
    .line 191
    .line 192
    move-result p3

    .line 193
    if-ge p1, p3, :cond_4

    .line 194
    .line 195
    iget-object p3, p0, Lt/b;->l:Ljava/util/ArrayList;

    .line 196
    .line 197
    invoke-virtual {p3, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object p3

    .line 201
    check-cast p3, Lu/e;

    .line 202
    .line 203
    invoke-virtual {p3, p0}, Lu/e;->a(Lu/a;)V

    .line 204
    .line 205
    .line 206
    add-int/lit8 p1, p1, 0x1

    .line 207
    .line 208
    goto :goto_3

    .line 209
    :cond_4
    iget-object p1, p0, Lt/b;->m:Lu/i;

    .line 210
    .line 211
    if-eqz p1, :cond_5

    .line 212
    .line 213
    invoke-virtual {p1, p0}, Lu/e;->a(Lu/a;)V

    .line 214
    .line 215
    .line 216
    :cond_5
    invoke-virtual {p2}, La0/a;->k()Lz/a;

    .line 217
    .line 218
    .line 219
    move-result-object p1

    .line 220
    if-eqz p1, :cond_6

    .line 221
    .line 222
    invoke-virtual {p2}, La0/a;->k()Lz/a;

    .line 223
    .line 224
    .line 225
    move-result-object p1

    .line 226
    iget-object p1, p1, Lz/a;->a:Ly/b;

    .line 227
    .line 228
    invoke-virtual {p1}, Ly/b;->e()Lu/i;

    .line 229
    .line 230
    .line 231
    move-result-object p1

    .line 232
    iput-object p1, p0, Lt/b;->o:Lu/e;

    .line 233
    .line 234
    invoke-virtual {p1, p0}, Lu/e;->a(Lu/a;)V

    .line 235
    .line 236
    .line 237
    iget-object p1, p0, Lt/b;->o:Lu/e;

    .line 238
    .line 239
    invoke-virtual {p2, p1}, La0/a;->g(Lu/e;)V

    .line 240
    .line 241
    .line 242
    :cond_6
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    iget-object v0, p0, Lt/b;->e:Lr/w;

    .line 2
    .line 3
    invoke-virtual {v0}, Lr/w;->invalidateSelf()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final b(Ljava/util/List;Ljava/util/List;)V
    .locals 7

    .line 1
    check-cast p1, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    add-int/lit8 v0, v0, -0x1

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    move-object v2, v1

    .line 11
    :goto_0
    sget-object v3, Lz/y;->k:Lz/y;

    .line 12
    .line 13
    if-ltz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    check-cast v4, Lt/d;

    .line 20
    .line 21
    instance-of v5, v4, Lt/u;

    .line 22
    .line 23
    if-eqz v5, :cond_0

    .line 24
    .line 25
    check-cast v4, Lt/u;

    .line 26
    .line 27
    iget-object v5, v4, Lt/u;->c:Lz/y;

    .line 28
    .line 29
    if-ne v5, v3, :cond_0

    .line 30
    .line 31
    move-object v2, v4

    .line 32
    :cond_0
    add-int/lit8 v0, v0, -0x1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    if-eqz v2, :cond_2

    .line 36
    .line 37
    invoke-virtual {v2, p0}, Lt/u;->d(Lu/a;)V

    .line 38
    .line 39
    .line 40
    :cond_2
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    add-int/lit8 p1, p1, -0x1

    .line 45
    .line 46
    :goto_1
    iget-object v0, p0, Lt/b;->g:Ljava/util/ArrayList;

    .line 47
    .line 48
    if-ltz p1, :cond_7

    .line 49
    .line 50
    invoke-interface {p2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    check-cast v4, Lt/d;

    .line 55
    .line 56
    instance-of v5, v4, Lt/u;

    .line 57
    .line 58
    if-eqz v5, :cond_4

    .line 59
    .line 60
    move-object v5, v4

    .line 61
    check-cast v5, Lt/u;

    .line 62
    .line 63
    iget-object v6, v5, Lt/u;->c:Lz/y;

    .line 64
    .line 65
    if-ne v6, v3, :cond_4

    .line 66
    .line 67
    if-eqz v1, :cond_3

    .line 68
    .line 69
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    :cond_3
    new-instance v0, Lt/a;

    .line 73
    .line 74
    invoke-direct {v0, v5}, Lt/a;-><init>(Lt/u;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v5, p0}, Lt/u;->d(Lu/a;)V

    .line 78
    .line 79
    .line 80
    move-object v1, v0

    .line 81
    goto :goto_2

    .line 82
    :cond_4
    instance-of v0, v4, Lt/n;

    .line 83
    .line 84
    if-eqz v0, :cond_6

    .line 85
    .line 86
    if-nez v1, :cond_5

    .line 87
    .line 88
    new-instance v1, Lt/a;

    .line 89
    .line 90
    invoke-direct {v1, v2}, Lt/a;-><init>(Lt/u;)V

    .line 91
    .line 92
    .line 93
    :cond_5
    iget-object v0, v1, Lt/a;->a:Ljava/util/ArrayList;

    .line 94
    .line 95
    check-cast v4, Lt/n;

    .line 96
    .line 97
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    :cond_6
    :goto_2
    add-int/lit8 p1, p1, -0x1

    .line 101
    .line 102
    goto :goto_1

    .line 103
    :cond_7
    if-eqz v1, :cond_8

    .line 104
    .line 105
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    :cond_8
    return-void
.end method

.method public c(Landroid/graphics/Canvas;Landroid/graphics/Matrix;ILe0/b;)V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p4

    .line 6
    .line 7
    iget-object v3, v0, Lt/b;->g:Ljava/util/ArrayList;

    .line 8
    .line 9
    iget-object v4, v0, Lt/b;->b:Landroid/graphics/Path;

    .line 10
    .line 11
    iget-object v5, v0, Lt/b;->i:Ls/a;

    .line 12
    .line 13
    sget-object v6, Lr/d;->a:Lb0/g;

    .line 14
    .line 15
    sget-object v6, Le0/l;->e:Le0/k;

    .line 16
    .line 17
    invoke-virtual {v6}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v6

    .line 21
    check-cast v6, [F

    .line 22
    .line 23
    const/4 v7, 0x0

    .line 24
    const/4 v8, 0x0

    .line 25
    aput v8, v6, v7

    .line 26
    .line 27
    const/4 v9, 0x1

    .line 28
    aput v8, v6, v9

    .line 29
    .line 30
    const v10, 0x471212bb

    .line 31
    .line 32
    .line 33
    const/4 v11, 0x2

    .line 34
    aput v10, v6, v11

    .line 35
    .line 36
    const v10, 0x471a973c

    .line 37
    .line 38
    .line 39
    const/4 v12, 0x3

    .line 40
    aput v10, v6, v12

    .line 41
    .line 42
    move-object/from16 v10, p2

    .line 43
    .line 44
    invoke-virtual {v10, v6}, Landroid/graphics/Matrix;->mapPoints([F)V

    .line 45
    .line 46
    .line 47
    aget v13, v6, v7

    .line 48
    .line 49
    aget v11, v6, v11

    .line 50
    .line 51
    cmpl-float v11, v13, v11

    .line 52
    .line 53
    if-eqz v11, :cond_1b

    .line 54
    .line 55
    aget v11, v6, v9

    .line 56
    .line 57
    aget v6, v6, v12

    .line 58
    .line 59
    cmpl-float v6, v11, v6

    .line 60
    .line 61
    if-nez v6, :cond_0

    .line 62
    .line 63
    goto/16 :goto_13

    .line 64
    .line 65
    :cond_0
    iget-object v6, v0, Lt/b;->k:Lu/k;

    .line 66
    .line 67
    invoke-virtual {v6}, Lu/e;->f()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v6

    .line 71
    check-cast v6, Ljava/lang/Integer;

    .line 72
    .line 73
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 74
    .line 75
    .line 76
    move-result v6

    .line 77
    int-to-float v6, v6

    .line 78
    const/high16 v11, 0x42c80000    # 100.0f

    .line 79
    .line 80
    div-float/2addr v6, v11

    .line 81
    move/from16 v12, p3

    .line 82
    .line 83
    int-to-float v12, v12

    .line 84
    mul-float/2addr v12, v6

    .line 85
    float-to-int v12, v12

    .line 86
    invoke-static {v12}, Le0/i;->c(I)I

    .line 87
    .line 88
    .line 89
    move-result v12

    .line 90
    invoke-virtual {v5, v12}, Ls/a;->setAlpha(I)V

    .line 91
    .line 92
    .line 93
    iget-object v12, v0, Lt/b;->j:Lu/i;

    .line 94
    .line 95
    invoke-virtual {v12}, Lu/i;->m()F

    .line 96
    .line 97
    .line 98
    move-result v12

    .line 99
    invoke-virtual {v5, v12}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v5}, Landroid/graphics/Paint;->getStrokeWidth()F

    .line 103
    .line 104
    .line 105
    move-result v12

    .line 106
    cmpg-float v12, v12, v8

    .line 107
    .line 108
    if-gtz v12, :cond_1

    .line 109
    .line 110
    goto/16 :goto_13

    .line 111
    .line 112
    :cond_1
    iget-object v12, v0, Lt/b;->h:[F

    .line 113
    .line 114
    iget-object v13, v0, Lt/b;->l:Ljava/util/ArrayList;

    .line 115
    .line 116
    invoke-virtual {v13}, Ljava/util/ArrayList;->isEmpty()Z

    .line 117
    .line 118
    .line 119
    move-result v14

    .line 120
    const/high16 v15, 0x3f800000    # 1.0f

    .line 121
    .line 122
    if-eqz v14, :cond_2

    .line 123
    .line 124
    move/from16 v16, v9

    .line 125
    .line 126
    goto :goto_3

    .line 127
    :cond_2
    move v14, v7

    .line 128
    move/from16 v16, v9

    .line 129
    .line 130
    :goto_0
    invoke-virtual {v13}, Ljava/util/ArrayList;->size()I

    .line 131
    .line 132
    .line 133
    move-result v9

    .line 134
    if-ge v14, v9, :cond_5

    .line 135
    .line 136
    invoke-virtual {v13, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v9

    .line 140
    check-cast v9, Lu/e;

    .line 141
    .line 142
    invoke-virtual {v9}, Lu/e;->f()Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object v9

    .line 146
    check-cast v9, Ljava/lang/Float;

    .line 147
    .line 148
    invoke-virtual {v9}, Ljava/lang/Float;->floatValue()F

    .line 149
    .line 150
    .line 151
    move-result v9

    .line 152
    aput v9, v12, v14

    .line 153
    .line 154
    rem-int/lit8 v17, v14, 0x2

    .line 155
    .line 156
    if-nez v17, :cond_3

    .line 157
    .line 158
    cmpg-float v9, v9, v15

    .line 159
    .line 160
    if-gez v9, :cond_4

    .line 161
    .line 162
    aput v15, v12, v14

    .line 163
    .line 164
    goto :goto_1

    .line 165
    :cond_3
    const v17, 0x3dcccccd    # 0.1f

    .line 166
    .line 167
    .line 168
    cmpg-float v9, v9, v17

    .line 169
    .line 170
    if-gez v9, :cond_4

    .line 171
    .line 172
    aput v17, v12, v14

    .line 173
    .line 174
    :cond_4
    :goto_1
    add-int/lit8 v14, v14, 0x1

    .line 175
    .line 176
    goto :goto_0

    .line 177
    :cond_5
    iget-object v9, v0, Lt/b;->m:Lu/i;

    .line 178
    .line 179
    if-nez v9, :cond_6

    .line 180
    .line 181
    move v9, v8

    .line 182
    goto :goto_2

    .line 183
    :cond_6
    invoke-virtual {v9}, Lu/e;->f()Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object v9

    .line 187
    check-cast v9, Ljava/lang/Float;

    .line 188
    .line 189
    invoke-virtual {v9}, Ljava/lang/Float;->floatValue()F

    .line 190
    .line 191
    .line 192
    move-result v9

    .line 193
    :goto_2
    new-instance v13, Landroid/graphics/DashPathEffect;

    .line 194
    .line 195
    invoke-direct {v13, v12, v9}, Landroid/graphics/DashPathEffect;-><init>([FF)V

    .line 196
    .line 197
    .line 198
    invoke-virtual {v5, v13}, Landroid/graphics/Paint;->setPathEffect(Landroid/graphics/PathEffect;)Landroid/graphics/PathEffect;

    .line 199
    .line 200
    .line 201
    sget-object v9, Lr/d;->a:Lb0/g;

    .line 202
    .line 203
    :goto_3
    iget-object v9, v0, Lt/b;->n:Lu/x;

    .line 204
    .line 205
    if-eqz v9, :cond_7

    .line 206
    .line 207
    invoke-virtual {v9}, Lu/x;->f()Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object v9

    .line 211
    check-cast v9, Landroid/graphics/ColorFilter;

    .line 212
    .line 213
    invoke-virtual {v5, v9}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 214
    .line 215
    .line 216
    :cond_7
    iget-object v9, v0, Lt/b;->o:Lu/e;

    .line 217
    .line 218
    if-eqz v9, :cond_b

    .line 219
    .line 220
    invoke-virtual {v9}, Lu/e;->f()Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    move-result-object v9

    .line 224
    check-cast v9, Ljava/lang/Float;

    .line 225
    .line 226
    invoke-virtual {v9}, Ljava/lang/Float;->floatValue()F

    .line 227
    .line 228
    .line 229
    move-result v9

    .line 230
    cmpl-float v12, v9, v8

    .line 231
    .line 232
    if-nez v12, :cond_9

    .line 233
    .line 234
    const/4 v12, 0x0

    .line 235
    invoke-virtual {v5, v12}, Landroid/graphics/Paint;->setMaskFilter(Landroid/graphics/MaskFilter;)Landroid/graphics/MaskFilter;

    .line 236
    .line 237
    .line 238
    :cond_8
    move/from16 v17, v11

    .line 239
    .line 240
    goto :goto_5

    .line 241
    :cond_9
    iget v12, v0, Lt/b;->p:F

    .line 242
    .line 243
    cmpl-float v12, v9, v12

    .line 244
    .line 245
    if-eqz v12, :cond_8

    .line 246
    .line 247
    iget-object v12, v0, Lt/b;->f:La0/a;

    .line 248
    .line 249
    iget v13, v12, La0/a;->A:F

    .line 250
    .line 251
    cmpl-float v13, v13, v9

    .line 252
    .line 253
    if-nez v13, :cond_a

    .line 254
    .line 255
    iget-object v12, v12, La0/a;->B:Landroid/graphics/BlurMaskFilter;

    .line 256
    .line 257
    move/from16 v17, v11

    .line 258
    .line 259
    goto :goto_4

    .line 260
    :cond_a
    new-instance v13, Landroid/graphics/BlurMaskFilter;

    .line 261
    .line 262
    const/high16 v14, 0x40000000    # 2.0f

    .line 263
    .line 264
    div-float v14, v9, v14

    .line 265
    .line 266
    move/from16 v17, v11

    .line 267
    .line 268
    sget-object v11, Landroid/graphics/BlurMaskFilter$Blur;->NORMAL:Landroid/graphics/BlurMaskFilter$Blur;

    .line 269
    .line 270
    invoke-direct {v13, v14, v11}, Landroid/graphics/BlurMaskFilter;-><init>(FLandroid/graphics/BlurMaskFilter$Blur;)V

    .line 271
    .line 272
    .line 273
    iput-object v13, v12, La0/a;->B:Landroid/graphics/BlurMaskFilter;

    .line 274
    .line 275
    iput v9, v12, La0/a;->A:F

    .line 276
    .line 277
    move-object v12, v13

    .line 278
    :goto_4
    invoke-virtual {v5, v12}, Landroid/graphics/Paint;->setMaskFilter(Landroid/graphics/MaskFilter;)Landroid/graphics/MaskFilter;

    .line 279
    .line 280
    .line 281
    :goto_5
    iput v9, v0, Lt/b;->p:F

    .line 282
    .line 283
    goto :goto_6

    .line 284
    :cond_b
    move/from16 v17, v11

    .line 285
    .line 286
    :goto_6
    if-eqz v2, :cond_c

    .line 287
    .line 288
    const/high16 v9, 0x437f0000    # 255.0f

    .line 289
    .line 290
    mul-float/2addr v6, v9

    .line 291
    float-to-int v6, v6

    .line 292
    invoke-virtual {v2, v6, v5}, Le0/b;->a(ILs/a;)V

    .line 293
    .line 294
    .line 295
    :cond_c
    invoke-virtual {v1}, Landroid/graphics/Canvas;->save()I

    .line 296
    .line 297
    .line 298
    invoke-virtual/range {p1 .. p2}, Landroid/graphics/Canvas;->concat(Landroid/graphics/Matrix;)V

    .line 299
    .line 300
    .line 301
    move v2, v7

    .line 302
    :goto_7
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 303
    .line 304
    .line 305
    move-result v6

    .line 306
    if-ge v2, v6, :cond_1a

    .line 307
    .line 308
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 309
    .line 310
    .line 311
    move-result-object v6

    .line 312
    check-cast v6, Lt/a;

    .line 313
    .line 314
    iget-object v9, v6, Lt/a;->b:Lt/u;

    .line 315
    .line 316
    iget-object v6, v6, Lt/a;->a:Ljava/util/ArrayList;

    .line 317
    .line 318
    if-eqz v9, :cond_18

    .line 319
    .line 320
    iget-object v10, v0, Lt/b;->a:Landroid/graphics/PathMeasure;

    .line 321
    .line 322
    iget-object v11, v0, Lt/b;->c:Landroid/graphics/Path;

    .line 323
    .line 324
    sget-object v12, Lr/d;->a:Lb0/g;

    .line 325
    .line 326
    invoke-virtual {v4}, Landroid/graphics/Path;->reset()V

    .line 327
    .line 328
    .line 329
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 330
    .line 331
    .line 332
    move-result v12

    .line 333
    add-int/lit8 v12, v12, -0x1

    .line 334
    .line 335
    :goto_8
    if-ltz v12, :cond_d

    .line 336
    .line 337
    invoke-virtual {v6, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 338
    .line 339
    .line 340
    move-result-object v13

    .line 341
    check-cast v13, Lt/n;

    .line 342
    .line 343
    invoke-interface {v13}, Lt/n;->getPath()Landroid/graphics/Path;

    .line 344
    .line 345
    .line 346
    move-result-object v13

    .line 347
    invoke-virtual {v4, v13}, Landroid/graphics/Path;->addPath(Landroid/graphics/Path;)V

    .line 348
    .line 349
    .line 350
    add-int/lit8 v12, v12, -0x1

    .line 351
    .line 352
    goto :goto_8

    .line 353
    :cond_d
    iget-object v12, v9, Lt/u;->d:Lu/i;

    .line 354
    .line 355
    invoke-virtual {v12}, Lu/e;->f()Ljava/lang/Object;

    .line 356
    .line 357
    .line 358
    move-result-object v12

    .line 359
    check-cast v12, Ljava/lang/Float;

    .line 360
    .line 361
    invoke-virtual {v12}, Ljava/lang/Float;->floatValue()F

    .line 362
    .line 363
    .line 364
    move-result v12

    .line 365
    div-float v12, v12, v17

    .line 366
    .line 367
    iget-object v13, v9, Lt/u;->e:Lu/i;

    .line 368
    .line 369
    invoke-virtual {v13}, Lu/e;->f()Ljava/lang/Object;

    .line 370
    .line 371
    .line 372
    move-result-object v13

    .line 373
    check-cast v13, Ljava/lang/Float;

    .line 374
    .line 375
    invoke-virtual {v13}, Ljava/lang/Float;->floatValue()F

    .line 376
    .line 377
    .line 378
    move-result v13

    .line 379
    div-float v13, v13, v17

    .line 380
    .line 381
    iget-object v9, v9, Lt/u;->f:Lu/i;

    .line 382
    .line 383
    invoke-virtual {v9}, Lu/e;->f()Ljava/lang/Object;

    .line 384
    .line 385
    .line 386
    move-result-object v9

    .line 387
    check-cast v9, Ljava/lang/Float;

    .line 388
    .line 389
    invoke-virtual {v9}, Ljava/lang/Float;->floatValue()F

    .line 390
    .line 391
    .line 392
    move-result v9

    .line 393
    const/high16 v14, 0x43b40000    # 360.0f

    .line 394
    .line 395
    div-float/2addr v9, v14

    .line 396
    const v14, 0x3c23d70a    # 0.01f

    .line 397
    .line 398
    .line 399
    cmpg-float v14, v12, v14

    .line 400
    .line 401
    if-gez v14, :cond_e

    .line 402
    .line 403
    const v14, 0x3f7d70a4    # 0.99f

    .line 404
    .line 405
    .line 406
    cmpl-float v14, v13, v14

    .line 407
    .line 408
    if-lez v14, :cond_e

    .line 409
    .line 410
    invoke-virtual {v1, v4, v5}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 411
    .line 412
    .line 413
    sget-object v6, Lr/d;->a:Lb0/g;

    .line 414
    .line 415
    move v7, v8

    .line 416
    goto/16 :goto_12

    .line 417
    .line 418
    :cond_e
    invoke-virtual {v10, v4, v7}, Landroid/graphics/PathMeasure;->setPath(Landroid/graphics/Path;Z)V

    .line 419
    .line 420
    .line 421
    invoke-virtual {v10}, Landroid/graphics/PathMeasure;->getLength()F

    .line 422
    .line 423
    .line 424
    move-result v14

    .line 425
    :goto_9
    invoke-virtual {v10}, Landroid/graphics/PathMeasure;->nextContour()Z

    .line 426
    .line 427
    .line 428
    move-result v18

    .line 429
    if-eqz v18, :cond_f

    .line 430
    .line 431
    invoke-virtual {v10}, Landroid/graphics/PathMeasure;->getLength()F

    .line 432
    .line 433
    .line 434
    move-result v18

    .line 435
    add-float v14, v18, v14

    .line 436
    .line 437
    goto :goto_9

    .line 438
    :cond_f
    mul-float/2addr v9, v14

    .line 439
    mul-float/2addr v12, v14

    .line 440
    add-float/2addr v12, v9

    .line 441
    mul-float/2addr v13, v14

    .line 442
    add-float/2addr v13, v9

    .line 443
    add-float v9, v12, v14

    .line 444
    .line 445
    sub-float/2addr v9, v15

    .line 446
    invoke-static {v13, v9}, Ljava/lang/Math;->min(FF)F

    .line 447
    .line 448
    .line 449
    move-result v9

    .line 450
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 451
    .line 452
    .line 453
    move-result v13

    .line 454
    add-int/lit8 v13, v13, -0x1

    .line 455
    .line 456
    move/from16 v18, v8

    .line 457
    .line 458
    :goto_a
    if-ltz v13, :cond_17

    .line 459
    .line 460
    invoke-virtual {v6, v13}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 461
    .line 462
    .line 463
    move-result-object v19

    .line 464
    check-cast v19, Lt/n;

    .line 465
    .line 466
    invoke-interface/range {v19 .. v19}, Lt/n;->getPath()Landroid/graphics/Path;

    .line 467
    .line 468
    .line 469
    move-result-object v8

    .line 470
    invoke-virtual {v11, v8}, Landroid/graphics/Path;->set(Landroid/graphics/Path;)V

    .line 471
    .line 472
    .line 473
    invoke-virtual {v10, v11, v7}, Landroid/graphics/PathMeasure;->setPath(Landroid/graphics/Path;Z)V

    .line 474
    .line 475
    .line 476
    invoke-virtual {v10}, Landroid/graphics/PathMeasure;->getLength()F

    .line 477
    .line 478
    .line 479
    move-result v8

    .line 480
    cmpl-float v19, v9, v14

    .line 481
    .line 482
    if-lez v19, :cond_12

    .line 483
    .line 484
    sub-float v19, v9, v14

    .line 485
    .line 486
    add-float v20, v18, v8

    .line 487
    .line 488
    cmpg-float v20, v19, v20

    .line 489
    .line 490
    if-gez v20, :cond_12

    .line 491
    .line 492
    cmpg-float v20, v18, v19

    .line 493
    .line 494
    if-gez v20, :cond_12

    .line 495
    .line 496
    cmpl-float v20, v12, v14

    .line 497
    .line 498
    if-lez v20, :cond_10

    .line 499
    .line 500
    sub-float v20, v12, v14

    .line 501
    .line 502
    div-float v20, v20, v8

    .line 503
    .line 504
    move/from16 v7, v20

    .line 505
    .line 506
    goto :goto_b

    .line 507
    :cond_10
    const/4 v7, 0x0

    .line 508
    :goto_b
    div-float v0, v19, v8

    .line 509
    .line 510
    invoke-static {v0, v15}, Ljava/lang/Math;->min(FF)F

    .line 511
    .line 512
    .line 513
    move-result v0

    .line 514
    const/4 v15, 0x0

    .line 515
    invoke-static {v11, v7, v0, v15}, Le0/l;->a(Landroid/graphics/Path;FFF)V

    .line 516
    .line 517
    .line 518
    invoke-virtual {v1, v11, v5}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 519
    .line 520
    .line 521
    :cond_11
    :goto_c
    const/4 v7, 0x0

    .line 522
    goto :goto_10

    .line 523
    :cond_12
    add-float v0, v18, v8

    .line 524
    .line 525
    cmpg-float v7, v0, v12

    .line 526
    .line 527
    if-ltz v7, :cond_11

    .line 528
    .line 529
    cmpl-float v7, v18, v9

    .line 530
    .line 531
    if-lez v7, :cond_13

    .line 532
    .line 533
    goto :goto_c

    .line 534
    :cond_13
    cmpg-float v7, v0, v9

    .line 535
    .line 536
    if-gtz v7, :cond_14

    .line 537
    .line 538
    cmpg-float v7, v12, v18

    .line 539
    .line 540
    if-gez v7, :cond_14

    .line 541
    .line 542
    invoke-virtual {v1, v11, v5}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 543
    .line 544
    .line 545
    goto :goto_c

    .line 546
    :cond_14
    cmpg-float v7, v12, v18

    .line 547
    .line 548
    if-gez v7, :cond_15

    .line 549
    .line 550
    const/4 v15, 0x0

    .line 551
    goto :goto_d

    .line 552
    :cond_15
    sub-float v7, v12, v18

    .line 553
    .line 554
    div-float v15, v7, v8

    .line 555
    .line 556
    :goto_d
    cmpl-float v0, v9, v0

    .line 557
    .line 558
    if-lez v0, :cond_16

    .line 559
    .line 560
    const/high16 v0, 0x3f800000    # 1.0f

    .line 561
    .line 562
    :goto_e
    const/4 v7, 0x0

    .line 563
    goto :goto_f

    .line 564
    :cond_16
    sub-float v0, v9, v18

    .line 565
    .line 566
    div-float/2addr v0, v8

    .line 567
    goto :goto_e

    .line 568
    :goto_f
    invoke-static {v11, v15, v0, v7}, Le0/l;->a(Landroid/graphics/Path;FFF)V

    .line 569
    .line 570
    .line 571
    invoke-virtual {v1, v11, v5}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 572
    .line 573
    .line 574
    :goto_10
    add-float v18, v18, v8

    .line 575
    .line 576
    add-int/lit8 v13, v13, -0x1

    .line 577
    .line 578
    move-object/from16 v0, p0

    .line 579
    .line 580
    move v8, v7

    .line 581
    const/4 v7, 0x0

    .line 582
    const/high16 v15, 0x3f800000    # 1.0f

    .line 583
    .line 584
    goto :goto_a

    .line 585
    :cond_17
    move v7, v8

    .line 586
    sget-object v0, Lr/d;->a:Lb0/g;

    .line 587
    .line 588
    goto :goto_12

    .line 589
    :cond_18
    move v7, v8

    .line 590
    sget-object v0, Lr/d;->a:Lb0/g;

    .line 591
    .line 592
    invoke-virtual {v4}, Landroid/graphics/Path;->reset()V

    .line 593
    .line 594
    .line 595
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 596
    .line 597
    .line 598
    move-result v0

    .line 599
    add-int/lit8 v0, v0, -0x1

    .line 600
    .line 601
    :goto_11
    if-ltz v0, :cond_19

    .line 602
    .line 603
    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 604
    .line 605
    .line 606
    move-result-object v8

    .line 607
    check-cast v8, Lt/n;

    .line 608
    .line 609
    invoke-interface {v8}, Lt/n;->getPath()Landroid/graphics/Path;

    .line 610
    .line 611
    .line 612
    move-result-object v8

    .line 613
    invoke-virtual {v4, v8}, Landroid/graphics/Path;->addPath(Landroid/graphics/Path;)V

    .line 614
    .line 615
    .line 616
    add-int/lit8 v0, v0, -0x1

    .line 617
    .line 618
    goto :goto_11

    .line 619
    :cond_19
    sget-object v0, Lr/d;->a:Lb0/g;

    .line 620
    .line 621
    invoke-virtual {v1, v4, v5}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 622
    .line 623
    .line 624
    :goto_12
    add-int/lit8 v2, v2, 0x1

    .line 625
    .line 626
    move-object/from16 v0, p0

    .line 627
    .line 628
    move v8, v7

    .line 629
    const/4 v7, 0x0

    .line 630
    const/high16 v15, 0x3f800000    # 1.0f

    .line 631
    .line 632
    goto/16 :goto_7

    .line 633
    .line 634
    :cond_1a
    invoke-virtual {v1}, Landroid/graphics/Canvas;->restore()V

    .line 635
    .line 636
    .line 637
    sget-object v0, Lr/d;->a:Lb0/g;

    .line 638
    .line 639
    :cond_1b
    :goto_13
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

.method public e(Lf0/c;Ljava/lang/Object;)V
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
    iget-object p2, p0, Lt/b;->k:Lu/k;

    .line 11
    .line 12
    invoke-virtual {p2, p1}, Lu/e;->k(Lf0/c;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    sget-object v0, Lr/a0;->q:Ljava/lang/Float;

    .line 17
    .line 18
    if-ne p2, v0, :cond_1

    .line 19
    .line 20
    iget-object p2, p0, Lt/b;->j:Lu/i;

    .line 21
    .line 22
    invoke-virtual {p2, p1}, Lu/e;->k(Lf0/c;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_1
    sget-object v0, Lr/a0;->I:Landroid/graphics/ColorFilter;

    .line 27
    .line 28
    iget-object v1, p0, Lt/b;->f:La0/a;

    .line 29
    .line 30
    if-ne p2, v0, :cond_3

    .line 31
    .line 32
    iget-object p2, p0, Lt/b;->n:Lu/x;

    .line 33
    .line 34
    if-eqz p2, :cond_2

    .line 35
    .line 36
    invoke-virtual {v1, p2}, La0/a;->n(Lu/e;)V

    .line 37
    .line 38
    .line 39
    :cond_2
    new-instance p2, Lu/x;

    .line 40
    .line 41
    invoke-direct {p2, p1}, Lu/x;-><init>(Lf0/c;)V

    .line 42
    .line 43
    .line 44
    iput-object p2, p0, Lt/b;->n:Lu/x;

    .line 45
    .line 46
    invoke-virtual {p2, p0}, Lu/e;->a(Lu/a;)V

    .line 47
    .line 48
    .line 49
    iget-object p1, p0, Lt/b;->n:Lu/x;

    .line 50
    .line 51
    invoke-virtual {v1, p1}, La0/a;->g(Lu/e;)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_3
    sget-object v0, Lr/a0;->e:Ljava/lang/Float;

    .line 56
    .line 57
    if-ne p2, v0, :cond_5

    .line 58
    .line 59
    iget-object p2, p0, Lt/b;->o:Lu/e;

    .line 60
    .line 61
    if-eqz p2, :cond_4

    .line 62
    .line 63
    invoke-virtual {p2, p1}, Lu/e;->k(Lf0/c;)V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :cond_4
    new-instance p2, Lu/x;

    .line 68
    .line 69
    invoke-direct {p2, p1}, Lu/x;-><init>(Lf0/c;)V

    .line 70
    .line 71
    .line 72
    iput-object p2, p0, Lt/b;->o:Lu/e;

    .line 73
    .line 74
    invoke-virtual {p2, p0}, Lu/e;->a(Lu/a;)V

    .line 75
    .line 76
    .line 77
    iget-object p1, p0, Lt/b;->o:Lu/e;

    .line 78
    .line 79
    invoke-virtual {v1, p1}, La0/a;->g(Lu/e;)V

    .line 80
    .line 81
    .line 82
    :cond_5
    return-void
.end method

.method public final f(Landroid/graphics/RectF;Landroid/graphics/Matrix;Z)V
    .locals 7

    .line 1
    iget-object p3, p0, Lt/b;->g:Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object v0, p0, Lt/b;->d:Landroid/graphics/RectF;

    .line 4
    .line 5
    sget-object v1, Lr/d;->a:Lb0/g;

    .line 6
    .line 7
    iget-object v1, p0, Lt/b;->b:Landroid/graphics/Path;

    .line 8
    .line 9
    invoke-virtual {v1}, Landroid/graphics/Path;->reset()V

    .line 10
    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    move v3, v2

    .line 14
    :goto_0
    invoke-virtual {p3}, Ljava/util/ArrayList;->size()I

    .line 15
    .line 16
    .line 17
    move-result v4

    .line 18
    if-ge v3, v4, :cond_1

    .line 19
    .line 20
    invoke-virtual {p3, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    check-cast v4, Lt/a;

    .line 25
    .line 26
    move v5, v2

    .line 27
    :goto_1
    iget-object v6, v4, Lt/a;->a:Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 30
    .line 31
    .line 32
    move-result v6

    .line 33
    if-ge v5, v6, :cond_0

    .line 34
    .line 35
    iget-object v6, v4, Lt/a;->a:Ljava/util/ArrayList;

    .line 36
    .line 37
    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v6

    .line 41
    check-cast v6, Lt/n;

    .line 42
    .line 43
    invoke-interface {v6}, Lt/n;->getPath()Landroid/graphics/Path;

    .line 44
    .line 45
    .line 46
    move-result-object v6

    .line 47
    invoke-virtual {v1, v6, p2}, Landroid/graphics/Path;->addPath(Landroid/graphics/Path;Landroid/graphics/Matrix;)V

    .line 48
    .line 49
    .line 50
    add-int/lit8 v5, v5, 0x1

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    invoke-virtual {v1, v0, v2}, Landroid/graphics/Path;->computeBounds(Landroid/graphics/RectF;Z)V

    .line 57
    .line 58
    .line 59
    iget-object p2, p0, Lt/b;->j:Lu/i;

    .line 60
    .line 61
    invoke-virtual {p2}, Lu/i;->m()F

    .line 62
    .line 63
    .line 64
    move-result p2

    .line 65
    iget p3, v0, Landroid/graphics/RectF;->left:F

    .line 66
    .line 67
    const/high16 v1, 0x40000000    # 2.0f

    .line 68
    .line 69
    div-float/2addr p2, v1

    .line 70
    sub-float/2addr p3, p2

    .line 71
    iget v1, v0, Landroid/graphics/RectF;->top:F

    .line 72
    .line 73
    sub-float/2addr v1, p2

    .line 74
    iget v2, v0, Landroid/graphics/RectF;->right:F

    .line 75
    .line 76
    add-float/2addr v2, p2

    .line 77
    iget v3, v0, Landroid/graphics/RectF;->bottom:F

    .line 78
    .line 79
    add-float/2addr v3, p2

    .line 80
    invoke-virtual {v0, p3, v1, v2, v3}, Landroid/graphics/RectF;->set(FFFF)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p1, v0}, Landroid/graphics/RectF;->set(Landroid/graphics/RectF;)V

    .line 84
    .line 85
    .line 86
    iget p2, p1, Landroid/graphics/RectF;->left:F

    .line 87
    .line 88
    const/high16 p3, 0x3f800000    # 1.0f

    .line 89
    .line 90
    sub-float/2addr p2, p3

    .line 91
    iget v0, p1, Landroid/graphics/RectF;->top:F

    .line 92
    .line 93
    sub-float/2addr v0, p3

    .line 94
    iget v1, p1, Landroid/graphics/RectF;->right:F

    .line 95
    .line 96
    add-float/2addr v1, p3

    .line 97
    iget v2, p1, Landroid/graphics/RectF;->bottom:F

    .line 98
    .line 99
    add-float/2addr v2, p3

    .line 100
    invoke-virtual {p1, p2, v0, v1, v2}, Landroid/graphics/RectF;->set(FFFF)V

    .line 101
    .line 102
    .line 103
    sget-object p1, Lr/d;->a:Lb0/g;

    .line 104
    .line 105
    return-void
.end method
