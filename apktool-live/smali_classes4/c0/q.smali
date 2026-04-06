.class public abstract Lc0/q;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field public static final a:Landroid/view/animation/LinearInterpolator;

.field public static b:Landroidx/collection/SparseArrayCompat;

.field public static final c:Ld0/c;

.field public static final d:Ld0/c;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .line 1
    new-instance v0, Landroid/view/animation/LinearInterpolator;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/view/animation/LinearInterpolator;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lc0/q;->a:Landroid/view/animation/LinearInterpolator;

    .line 7
    .line 8
    const-string v7, "to"

    .line 9
    .line 10
    const-string v8, "ti"

    .line 11
    .line 12
    const-string v1, "t"

    .line 13
    .line 14
    const-string v2, "s"

    .line 15
    .line 16
    const-string v3, "e"

    .line 17
    .line 18
    const-string v4, "o"

    .line 19
    .line 20
    const-string v5, "i"

    .line 21
    .line 22
    const-string v6, "h"

    .line 23
    .line 24
    filled-new-array/range {v1 .. v8}, [Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-static {v0}, Ld0/c;->m([Ljava/lang/String;)Ld0/c;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    sput-object v0, Lc0/q;->c:Ld0/c;

    .line 33
    .line 34
    const-string v0, "x"

    .line 35
    .line 36
    const-string v1, "y"

    .line 37
    .line 38
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-static {v0}, Ld0/c;->m([Ljava/lang/String;)Ld0/c;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    sput-object v0, Lc0/q;->d:Ld0/c;

    .line 47
    .line 48
    return-void
.end method

.method public static a(Landroid/graphics/PointF;Landroid/graphics/PointF;)Landroid/view/animation/Interpolator;
    .locals 7

    .line 1
    iget v0, p0, Landroid/graphics/PointF;->x:F

    .line 2
    .line 3
    const/high16 v1, -0x40800000    # -1.0f

    .line 4
    .line 5
    const/high16 v2, 0x3f800000    # 1.0f

    .line 6
    .line 7
    invoke-static {v0, v1, v2}, Le0/i;->b(FFF)F

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iput v0, p0, Landroid/graphics/PointF;->x:F

    .line 12
    .line 13
    iget v0, p0, Landroid/graphics/PointF;->y:F

    .line 14
    .line 15
    const/high16 v3, -0x3d380000    # -100.0f

    .line 16
    .line 17
    const/high16 v4, 0x42c80000    # 100.0f

    .line 18
    .line 19
    invoke-static {v0, v3, v4}, Le0/i;->b(FFF)F

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    iput v0, p0, Landroid/graphics/PointF;->y:F

    .line 24
    .line 25
    iget v0, p1, Landroid/graphics/PointF;->x:F

    .line 26
    .line 27
    invoke-static {v0, v1, v2}, Le0/i;->b(FFF)F

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    iput v0, p1, Landroid/graphics/PointF;->x:F

    .line 32
    .line 33
    iget v0, p1, Landroid/graphics/PointF;->y:F

    .line 34
    .line 35
    invoke-static {v0, v3, v4}, Le0/i;->b(FFF)F

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    iput v0, p1, Landroid/graphics/PointF;->y:F

    .line 40
    .line 41
    iget v1, p0, Landroid/graphics/PointF;->x:F

    .line 42
    .line 43
    iget v3, p0, Landroid/graphics/PointF;->y:F

    .line 44
    .line 45
    iget v4, p1, Landroid/graphics/PointF;->x:F

    .line 46
    .line 47
    sget-object v5, Le0/l;->a:Landroid/graphics/Matrix;

    .line 48
    .line 49
    const/4 v5, 0x0

    .line 50
    cmpl-float v6, v1, v5

    .line 51
    .line 52
    if-eqz v6, :cond_0

    .line 53
    .line 54
    const/16 v6, 0x20f

    .line 55
    .line 56
    int-to-float v6, v6

    .line 57
    mul-float/2addr v6, v1

    .line 58
    float-to-int v1, v6

    .line 59
    goto :goto_0

    .line 60
    :cond_0
    const/16 v1, 0x11

    .line 61
    .line 62
    :goto_0
    cmpl-float v6, v3, v5

    .line 63
    .line 64
    if-eqz v6, :cond_1

    .line 65
    .line 66
    mul-int/lit8 v1, v1, 0x1f

    .line 67
    .line 68
    int-to-float v1, v1

    .line 69
    mul-float/2addr v1, v3

    .line 70
    float-to-int v1, v1

    .line 71
    :cond_1
    cmpl-float v3, v4, v5

    .line 72
    .line 73
    if-eqz v3, :cond_2

    .line 74
    .line 75
    mul-int/lit8 v1, v1, 0x1f

    .line 76
    .line 77
    int-to-float v1, v1

    .line 78
    mul-float/2addr v1, v4

    .line 79
    float-to-int v1, v1

    .line 80
    :cond_2
    cmpl-float v3, v0, v5

    .line 81
    .line 82
    if-eqz v3, :cond_3

    .line 83
    .line 84
    mul-int/lit8 v1, v1, 0x1f

    .line 85
    .line 86
    int-to-float v1, v1

    .line 87
    mul-float/2addr v1, v0

    .line 88
    float-to-int v1, v1

    .line 89
    :cond_3
    sget-object v0, Lr/d;->a:Lb0/g;

    .line 90
    .line 91
    const-class v0, Lc0/q;

    .line 92
    .line 93
    monitor-enter v0

    .line 94
    :try_start_0
    sget-object v3, Lc0/q;->b:Landroidx/collection/SparseArrayCompat;

    .line 95
    .line 96
    if-nez v3, :cond_4

    .line 97
    .line 98
    new-instance v3, Landroidx/collection/SparseArrayCompat;

    .line 99
    .line 100
    invoke-direct {v3}, Landroidx/collection/SparseArrayCompat;-><init>()V

    .line 101
    .line 102
    .line 103
    sput-object v3, Lc0/q;->b:Landroidx/collection/SparseArrayCompat;

    .line 104
    .line 105
    :cond_4
    sget-object v3, Lc0/q;->b:Landroidx/collection/SparseArrayCompat;

    .line 106
    .line 107
    invoke-virtual {v3, v1}, Landroidx/collection/SparseArrayCompat;->get(I)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v3

    .line 111
    check-cast v3, Ljava/lang/ref/WeakReference;

    .line 112
    .line 113
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 114
    if-eqz v3, :cond_5

    .line 115
    .line 116
    invoke-virtual {v3}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    check-cast v0, Landroid/view/animation/Interpolator;

    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_5
    const/4 v0, 0x0

    .line 124
    :goto_1
    if-eqz v3, :cond_7

    .line 125
    .line 126
    if-nez v0, :cond_6

    .line 127
    .line 128
    goto :goto_2

    .line 129
    :cond_6
    return-object v0

    .line 130
    :cond_7
    :goto_2
    :try_start_1
    iget v0, p0, Landroid/graphics/PointF;->x:F

    .line 131
    .line 132
    iget v3, p0, Landroid/graphics/PointF;->y:F

    .line 133
    .line 134
    iget v4, p1, Landroid/graphics/PointF;->x:F

    .line 135
    .line 136
    iget v6, p1, Landroid/graphics/PointF;->y:F

    .line 137
    .line 138
    invoke-static {v0, v3, v4, v6}, Landroidx/core/view/animation/PathInterpolatorCompat;->create(FFFF)Landroid/view/animation/Interpolator;

    .line 139
    .line 140
    .line 141
    move-result-object p0
    :try_end_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_0

    .line 142
    goto :goto_3

    .line 143
    :catch_0
    move-exception v0

    .line 144
    const-string v3, "The Path cannot loop back on itself."

    .line 145
    .line 146
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result v0

    .line 154
    if-eqz v0, :cond_8

    .line 155
    .line 156
    iget v0, p0, Landroid/graphics/PointF;->x:F

    .line 157
    .line 158
    invoke-static {v0, v2}, Ljava/lang/Math;->min(FF)F

    .line 159
    .line 160
    .line 161
    move-result v0

    .line 162
    iget p0, p0, Landroid/graphics/PointF;->y:F

    .line 163
    .line 164
    iget v2, p1, Landroid/graphics/PointF;->x:F

    .line 165
    .line 166
    invoke-static {v2, v5}, Ljava/lang/Math;->max(FF)F

    .line 167
    .line 168
    .line 169
    move-result v2

    .line 170
    iget p1, p1, Landroid/graphics/PointF;->y:F

    .line 171
    .line 172
    invoke-static {v0, p0, v2, p1}, Landroidx/core/view/animation/PathInterpolatorCompat;->create(FFFF)Landroid/view/animation/Interpolator;

    .line 173
    .line 174
    .line 175
    move-result-object p0

    .line 176
    goto :goto_3

    .line 177
    :cond_8
    new-instance p0, Landroid/view/animation/LinearInterpolator;

    .line 178
    .line 179
    invoke-direct {p0}, Landroid/view/animation/LinearInterpolator;-><init>()V

    .line 180
    .line 181
    .line 182
    :goto_3
    sget-object p1, Lr/d;->a:Lb0/g;

    .line 183
    .line 184
    :try_start_2
    new-instance p1, Ljava/lang/ref/WeakReference;

    .line 185
    .line 186
    invoke-direct {p1, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 187
    .line 188
    .line 189
    const-class v0, Lc0/q;

    .line 190
    .line 191
    monitor-enter v0
    :try_end_2
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_2 .. :try_end_2} :catch_1

    .line 192
    :try_start_3
    sget-object v2, Lc0/q;->b:Landroidx/collection/SparseArrayCompat;

    .line 193
    .line 194
    invoke-virtual {v2, v1, p1}, Landroidx/collection/SparseArrayCompat;->put(ILjava/lang/Object;)V

    .line 195
    .line 196
    .line 197
    monitor-exit v0

    .line 198
    goto :goto_4

    .line 199
    :catchall_0
    move-exception p1

    .line 200
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 201
    :try_start_4
    throw p1
    :try_end_4
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_4 .. :try_end_4} :catch_1

    .line 202
    :catch_1
    :goto_4
    return-object p0

    .line 203
    :catchall_1
    move-exception p0

    .line 204
    :try_start_5
    monitor-exit v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 205
    throw p0
.end method

.method public static b(Ld0/d;Lr/i;FLc0/f0;ZZ)Lf0/a;
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    sget-object v3, Lc0/q;->c:Ld0/c;

    .line 8
    .line 9
    sget-object v8, Lc0/q;->a:Landroid/view/animation/LinearInterpolator;

    .line 10
    .line 11
    if-eqz p4, :cond_16

    .line 12
    .line 13
    if-eqz p5, :cond_16

    .line 14
    .line 15
    invoke-virtual {v0}, Ld0/d;->b()V

    .line 16
    .line 17
    .line 18
    const/4 v4, 0x0

    .line 19
    const/4 v5, 0x0

    .line 20
    const/4 v6, 0x0

    .line 21
    const/4 v9, 0x0

    .line 22
    const/4 v10, 0x0

    .line 23
    const/4 v11, 0x0

    .line 24
    const/4 v12, 0x0

    .line 25
    const/4 v13, 0x0

    .line 26
    const/4 v14, 0x0

    .line 27
    const/4 v15, 0x0

    .line 28
    const/16 v19, 0x0

    .line 29
    .line 30
    const/16 v20, 0x0

    .line 31
    .line 32
    :goto_0
    invoke-virtual {v0}, Ld0/d;->e()Z

    .line 33
    .line 34
    .line 35
    move-result v21

    .line 36
    if-eqz v21, :cond_11

    .line 37
    .line 38
    invoke-virtual {v0, v3}, Ld0/d;->l(Ld0/c;)I

    .line 39
    .line 40
    .line 41
    move-result v21

    .line 42
    sget-object v7, Lc0/q;->d:Ld0/c;

    .line 43
    .line 44
    move-object/from16 v22, v8

    .line 45
    .line 46
    packed-switch v21, :pswitch_data_0

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0}, Ld0/d;->n()V

    .line 50
    .line 51
    .line 52
    :goto_1
    move-object/from16 v8, v22

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :pswitch_0
    invoke-static {v0, v1}, Lc0/p;->b(Ld0/d;F)Landroid/graphics/PointF;

    .line 56
    .line 57
    .line 58
    move-result-object v6

    .line 59
    goto :goto_1

    .line 60
    :pswitch_1
    invoke-static {v0, v1}, Lc0/p;->b(Ld0/d;F)Landroid/graphics/PointF;

    .line 61
    .line 62
    .line 63
    move-result-object v5

    .line 64
    goto :goto_1

    .line 65
    :pswitch_2
    invoke-virtual {v0}, Ld0/d;->h()I

    .line 66
    .line 67
    .line 68
    move-result v7

    .line 69
    const/4 v8, 0x1

    .line 70
    if-ne v7, v8, :cond_0

    .line 71
    .line 72
    const/4 v9, 0x1

    .line 73
    goto :goto_1

    .line 74
    :cond_0
    const/4 v9, 0x0

    .line 75
    goto :goto_1

    .line 76
    :pswitch_3
    invoke-virtual {v0}, Ld0/d;->j()I

    .line 77
    .line 78
    .line 79
    move-result v8

    .line 80
    move/from16 v21, v9

    .line 81
    .line 82
    const/4 v9, 0x3

    .line 83
    if-ne v8, v9, :cond_8

    .line 84
    .line 85
    invoke-virtual {v0}, Ld0/d;->b()V

    .line 86
    .line 87
    .line 88
    const/4 v4, 0x0

    .line 89
    const/4 v8, 0x0

    .line 90
    const/4 v9, 0x0

    .line 91
    const/4 v15, 0x0

    .line 92
    :goto_2
    invoke-virtual {v0}, Ld0/d;->e()Z

    .line 93
    .line 94
    .line 95
    move-result v23

    .line 96
    if-eqz v23, :cond_7

    .line 97
    .line 98
    move-object/from16 v23, v13

    .line 99
    .line 100
    invoke-virtual {v0, v7}, Ld0/d;->l(Ld0/c;)I

    .line 101
    .line 102
    .line 103
    move-result v13

    .line 104
    if-eqz v13, :cond_4

    .line 105
    .line 106
    move-object/from16 v24, v3

    .line 107
    .line 108
    const/4 v3, 0x1

    .line 109
    if-eq v13, v3, :cond_1

    .line 110
    .line 111
    invoke-virtual {v0}, Ld0/d;->n()V

    .line 112
    .line 113
    .line 114
    :goto_3
    move-object/from16 v13, v23

    .line 115
    .line 116
    move-object/from16 v3, v24

    .line 117
    .line 118
    goto :goto_2

    .line 119
    :cond_1
    invoke-virtual {v0}, Ld0/d;->j()I

    .line 120
    .line 121
    .line 122
    move-result v3

    .line 123
    const/4 v13, 0x7

    .line 124
    if-ne v3, v13, :cond_2

    .line 125
    .line 126
    move-object v3, v14

    .line 127
    invoke-virtual {v0}, Ld0/d;->g()D

    .line 128
    .line 129
    .line 130
    move-result-wide v13

    .line 131
    double-to-float v15, v13

    .line 132
    move-object v14, v3

    .line 133
    move v8, v15

    .line 134
    goto :goto_3

    .line 135
    :cond_2
    move-object v3, v14

    .line 136
    invoke-virtual {v0}, Ld0/d;->a()V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v0}, Ld0/d;->g()D

    .line 140
    .line 141
    .line 142
    move-result-wide v13

    .line 143
    double-to-float v8, v13

    .line 144
    invoke-virtual {v0}, Ld0/d;->j()I

    .line 145
    .line 146
    .line 147
    move-result v13

    .line 148
    const/4 v14, 0x7

    .line 149
    if-ne v13, v14, :cond_3

    .line 150
    .line 151
    invoke-virtual {v0}, Ld0/d;->g()D

    .line 152
    .line 153
    .line 154
    move-result-wide v14

    .line 155
    double-to-float v13, v14

    .line 156
    move v15, v13

    .line 157
    goto :goto_4

    .line 158
    :cond_3
    move v15, v8

    .line 159
    :goto_4
    invoke-virtual {v0}, Ld0/d;->c()V

    .line 160
    .line 161
    .line 162
    :goto_5
    move-object v14, v3

    .line 163
    goto :goto_3

    .line 164
    :cond_4
    move-object/from16 v24, v3

    .line 165
    .line 166
    move-object v3, v14

    .line 167
    invoke-virtual {v0}, Ld0/d;->j()I

    .line 168
    .line 169
    .line 170
    move-result v4

    .line 171
    const/4 v13, 0x7

    .line 172
    if-ne v4, v13, :cond_5

    .line 173
    .line 174
    invoke-virtual {v0}, Ld0/d;->g()D

    .line 175
    .line 176
    .line 177
    move-result-wide v13

    .line 178
    double-to-float v9, v13

    .line 179
    move-object v14, v3

    .line 180
    move v4, v9

    .line 181
    goto :goto_3

    .line 182
    :cond_5
    invoke-virtual {v0}, Ld0/d;->a()V

    .line 183
    .line 184
    .line 185
    invoke-virtual {v0}, Ld0/d;->g()D

    .line 186
    .line 187
    .line 188
    move-result-wide v13

    .line 189
    double-to-float v4, v13

    .line 190
    invoke-virtual {v0}, Ld0/d;->j()I

    .line 191
    .line 192
    .line 193
    move-result v9

    .line 194
    const/4 v13, 0x7

    .line 195
    if-ne v9, v13, :cond_6

    .line 196
    .line 197
    invoke-virtual {v0}, Ld0/d;->g()D

    .line 198
    .line 199
    .line 200
    move-result-wide v13

    .line 201
    double-to-float v9, v13

    .line 202
    goto :goto_6

    .line 203
    :cond_6
    move v9, v4

    .line 204
    :goto_6
    invoke-virtual {v0}, Ld0/d;->c()V

    .line 205
    .line 206
    .line 207
    goto :goto_5

    .line 208
    :cond_7
    move-object/from16 v24, v3

    .line 209
    .line 210
    move-object/from16 v23, v13

    .line 211
    .line 212
    move-object v3, v14

    .line 213
    new-instance v7, Landroid/graphics/PointF;

    .line 214
    .line 215
    invoke-direct {v7, v4, v8}, Landroid/graphics/PointF;-><init>(FF)V

    .line 216
    .line 217
    .line 218
    new-instance v4, Landroid/graphics/PointF;

    .line 219
    .line 220
    invoke-direct {v4, v9, v15}, Landroid/graphics/PointF;-><init>(FF)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {v0}, Ld0/d;->d()V

    .line 224
    .line 225
    .line 226
    move-object v15, v7

    .line 227
    :goto_7
    move/from16 v9, v21

    .line 228
    .line 229
    :goto_8
    move-object/from16 v8, v22

    .line 230
    .line 231
    :goto_9
    move-object/from16 v3, v24

    .line 232
    .line 233
    goto/16 :goto_0

    .line 234
    .line 235
    :cond_8
    move-object/from16 v24, v3

    .line 236
    .line 237
    move-object/from16 v23, v13

    .line 238
    .line 239
    move-object v3, v14

    .line 240
    invoke-static {v0, v1}, Lc0/p;->b(Ld0/d;F)Landroid/graphics/PointF;

    .line 241
    .line 242
    .line 243
    move-result-object v11

    .line 244
    goto :goto_7

    .line 245
    :pswitch_4
    move-object/from16 v24, v3

    .line 246
    .line 247
    move/from16 v21, v9

    .line 248
    .line 249
    move-object/from16 v23, v13

    .line 250
    .line 251
    move-object v3, v14

    .line 252
    invoke-virtual {v0}, Ld0/d;->j()I

    .line 253
    .line 254
    .line 255
    move-result v8

    .line 256
    const/4 v9, 0x3

    .line 257
    if-ne v8, v9, :cond_10

    .line 258
    .line 259
    invoke-virtual {v0}, Ld0/d;->b()V

    .line 260
    .line 261
    .line 262
    const/4 v3, 0x0

    .line 263
    const/4 v8, 0x0

    .line 264
    const/4 v9, 0x0

    .line 265
    const/4 v12, 0x0

    .line 266
    :goto_a
    invoke-virtual {v0}, Ld0/d;->e()Z

    .line 267
    .line 268
    .line 269
    move-result v13

    .line 270
    if-eqz v13, :cond_f

    .line 271
    .line 272
    invoke-virtual {v0, v7}, Ld0/d;->l(Ld0/c;)I

    .line 273
    .line 274
    .line 275
    move-result v13

    .line 276
    if-eqz v13, :cond_c

    .line 277
    .line 278
    const/4 v14, 0x1

    .line 279
    if-eq v13, v14, :cond_9

    .line 280
    .line 281
    invoke-virtual {v0}, Ld0/d;->n()V

    .line 282
    .line 283
    .line 284
    goto :goto_a

    .line 285
    :cond_9
    invoke-virtual {v0}, Ld0/d;->j()I

    .line 286
    .line 287
    .line 288
    move-result v8

    .line 289
    const/4 v13, 0x7

    .line 290
    if-ne v8, v13, :cond_a

    .line 291
    .line 292
    invoke-virtual {v0}, Ld0/d;->g()D

    .line 293
    .line 294
    .line 295
    move-result-wide v13

    .line 296
    double-to-float v12, v13

    .line 297
    move v8, v12

    .line 298
    goto :goto_a

    .line 299
    :cond_a
    invoke-virtual {v0}, Ld0/d;->a()V

    .line 300
    .line 301
    .line 302
    invoke-virtual {v0}, Ld0/d;->g()D

    .line 303
    .line 304
    .line 305
    move-result-wide v12

    .line 306
    double-to-float v8, v12

    .line 307
    invoke-virtual {v0}, Ld0/d;->j()I

    .line 308
    .line 309
    .line 310
    move-result v12

    .line 311
    const/4 v13, 0x7

    .line 312
    if-ne v12, v13, :cond_b

    .line 313
    .line 314
    invoke-virtual {v0}, Ld0/d;->g()D

    .line 315
    .line 316
    .line 317
    move-result-wide v13

    .line 318
    double-to-float v12, v13

    .line 319
    goto :goto_b

    .line 320
    :cond_b
    move v12, v8

    .line 321
    :goto_b
    invoke-virtual {v0}, Ld0/d;->c()V

    .line 322
    .line 323
    .line 324
    goto :goto_a

    .line 325
    :cond_c
    invoke-virtual {v0}, Ld0/d;->j()I

    .line 326
    .line 327
    .line 328
    move-result v3

    .line 329
    const/4 v13, 0x7

    .line 330
    if-ne v3, v13, :cond_d

    .line 331
    .line 332
    invoke-virtual {v0}, Ld0/d;->g()D

    .line 333
    .line 334
    .line 335
    move-result-wide v13

    .line 336
    double-to-float v9, v13

    .line 337
    move v3, v9

    .line 338
    goto :goto_a

    .line 339
    :cond_d
    invoke-virtual {v0}, Ld0/d;->a()V

    .line 340
    .line 341
    .line 342
    invoke-virtual {v0}, Ld0/d;->g()D

    .line 343
    .line 344
    .line 345
    move-result-wide v13

    .line 346
    double-to-float v3, v13

    .line 347
    invoke-virtual {v0}, Ld0/d;->j()I

    .line 348
    .line 349
    .line 350
    move-result v9

    .line 351
    const/4 v13, 0x7

    .line 352
    if-ne v9, v13, :cond_e

    .line 353
    .line 354
    invoke-virtual {v0}, Ld0/d;->g()D

    .line 355
    .line 356
    .line 357
    move-result-wide v13

    .line 358
    double-to-float v9, v13

    .line 359
    goto :goto_c

    .line 360
    :cond_e
    move v9, v3

    .line 361
    :goto_c
    invoke-virtual {v0}, Ld0/d;->c()V

    .line 362
    .line 363
    .line 364
    goto :goto_a

    .line 365
    :cond_f
    new-instance v7, Landroid/graphics/PointF;

    .line 366
    .line 367
    invoke-direct {v7, v3, v8}, Landroid/graphics/PointF;-><init>(FF)V

    .line 368
    .line 369
    .line 370
    new-instance v14, Landroid/graphics/PointF;

    .line 371
    .line 372
    invoke-direct {v14, v9, v12}, Landroid/graphics/PointF;-><init>(FF)V

    .line 373
    .line 374
    .line 375
    invoke-virtual {v0}, Ld0/d;->d()V

    .line 376
    .line 377
    .line 378
    move-object v12, v7

    .line 379
    :goto_d
    move/from16 v9, v21

    .line 380
    .line 381
    move-object/from16 v8, v22

    .line 382
    .line 383
    move-object/from16 v13, v23

    .line 384
    .line 385
    goto/16 :goto_9

    .line 386
    .line 387
    :cond_10
    invoke-static {v0, v1}, Lc0/p;->b(Ld0/d;F)Landroid/graphics/PointF;

    .line 388
    .line 389
    .line 390
    move-result-object v10

    .line 391
    move-object v14, v3

    .line 392
    goto :goto_d

    .line 393
    :pswitch_5
    move-object/from16 v24, v3

    .line 394
    .line 395
    move/from16 v21, v9

    .line 396
    .line 397
    move-object/from16 v23, v13

    .line 398
    .line 399
    move-object v3, v14

    .line 400
    invoke-interface {v2, v0, v1}, Lc0/f0;->a(Ld0/d;F)Ljava/lang/Object;

    .line 401
    .line 402
    .line 403
    move-result-object v20

    .line 404
    goto/16 :goto_8

    .line 405
    .line 406
    :pswitch_6
    move-object/from16 v24, v3

    .line 407
    .line 408
    move/from16 v21, v9

    .line 409
    .line 410
    move-object v3, v14

    .line 411
    invoke-interface {v2, v0, v1}, Lc0/f0;->a(Ld0/d;F)Ljava/lang/Object;

    .line 412
    .line 413
    .line 414
    move-result-object v13

    .line 415
    goto/16 :goto_8

    .line 416
    .line 417
    :pswitch_7
    move-object/from16 v24, v3

    .line 418
    .line 419
    move/from16 v21, v9

    .line 420
    .line 421
    move-object/from16 v23, v13

    .line 422
    .line 423
    move-object v3, v14

    .line 424
    invoke-virtual {v0}, Ld0/d;->g()D

    .line 425
    .line 426
    .line 427
    move-result-wide v7

    .line 428
    double-to-float v7, v7

    .line 429
    move/from16 v19, v7

    .line 430
    .line 431
    goto/16 :goto_8

    .line 432
    .line 433
    :cond_11
    move-object/from16 v22, v8

    .line 434
    .line 435
    move/from16 v21, v9

    .line 436
    .line 437
    move-object/from16 v23, v13

    .line 438
    .line 439
    move-object v3, v14

    .line 440
    invoke-virtual {v0}, Ld0/d;->d()V

    .line 441
    .line 442
    .line 443
    if-eqz v21, :cond_12

    .line 444
    .line 445
    move-object/from16 v14, v23

    .line 446
    .line 447
    :goto_e
    const/4 v15, 0x0

    .line 448
    const/16 v16, 0x0

    .line 449
    .line 450
    goto :goto_f

    .line 451
    :cond_12
    if-eqz v10, :cond_14

    .line 452
    .line 453
    if-eqz v11, :cond_14

    .line 454
    .line 455
    invoke-static {v10, v11}, Lc0/q;->a(Landroid/graphics/PointF;Landroid/graphics/PointF;)Landroid/view/animation/Interpolator;

    .line 456
    .line 457
    .line 458
    move-result-object v0

    .line 459
    move-object/from16 v22, v0

    .line 460
    .line 461
    :cond_13
    move-object/from16 v14, v20

    .line 462
    .line 463
    goto :goto_e

    .line 464
    :cond_14
    if-eqz v12, :cond_13

    .line 465
    .line 466
    if-eqz v3, :cond_13

    .line 467
    .line 468
    if-eqz v15, :cond_13

    .line 469
    .line 470
    if-eqz v4, :cond_13

    .line 471
    .line 472
    invoke-static {v12, v15}, Lc0/q;->a(Landroid/graphics/PointF;Landroid/graphics/PointF;)Landroid/view/animation/Interpolator;

    .line 473
    .line 474
    .line 475
    move-result-object v0

    .line 476
    invoke-static {v3, v4}, Lc0/q;->a(Landroid/graphics/PointF;Landroid/graphics/PointF;)Landroid/view/animation/Interpolator;

    .line 477
    .line 478
    .line 479
    move-result-object v1

    .line 480
    move-object v15, v0

    .line 481
    move-object/from16 v16, v1

    .line 482
    .line 483
    move-object/from16 v14, v20

    .line 484
    .line 485
    const/16 v22, 0x0

    .line 486
    .line 487
    :goto_f
    if-eqz v15, :cond_15

    .line 488
    .line 489
    if-eqz v16, :cond_15

    .line 490
    .line 491
    new-instance v11, Lf0/a;

    .line 492
    .line 493
    const/16 v18, 0x0

    .line 494
    .line 495
    move-object/from16 v12, p1

    .line 496
    .line 497
    move/from16 v17, v19

    .line 498
    .line 499
    move-object/from16 v13, v23

    .line 500
    .line 501
    invoke-direct/range {v11 .. v18}, Lf0/a;-><init>(Lr/i;Ljava/lang/Object;Ljava/lang/Object;Landroid/view/animation/Interpolator;Landroid/view/animation/Interpolator;FLjava/lang/Float;)V

    .line 502
    .line 503
    .line 504
    goto :goto_10

    .line 505
    :cond_15
    move/from16 v16, v19

    .line 506
    .line 507
    move-object/from16 v13, v23

    .line 508
    .line 509
    new-instance v11, Lf0/a;

    .line 510
    .line 511
    const/16 v17, 0x0

    .line 512
    .line 513
    move-object/from16 v12, p1

    .line 514
    .line 515
    move-object/from16 v15, v22

    .line 516
    .line 517
    invoke-direct/range {v11 .. v17}, Lf0/a;-><init>(Lr/i;Ljava/lang/Object;Ljava/lang/Object;Landroid/view/animation/Interpolator;FLjava/lang/Float;)V

    .line 518
    .line 519
    .line 520
    :goto_10
    iput-object v5, v11, Lf0/a;->o:Landroid/graphics/PointF;

    .line 521
    .line 522
    iput-object v6, v11, Lf0/a;->p:Landroid/graphics/PointF;

    .line 523
    .line 524
    return-object v11

    .line 525
    :cond_16
    move-object/from16 v24, v3

    .line 526
    .line 527
    move-object/from16 v22, v8

    .line 528
    .line 529
    if-eqz p4, :cond_1b

    .line 530
    .line 531
    invoke-virtual {v0}, Ld0/d;->b()V

    .line 532
    .line 533
    .line 534
    const/4 v3, 0x0

    .line 535
    const/4 v4, 0x0

    .line 536
    const/4 v5, 0x0

    .line 537
    const/4 v6, 0x0

    .line 538
    const/4 v7, 0x0

    .line 539
    const/4 v14, 0x0

    .line 540
    const/16 v17, 0x0

    .line 541
    .line 542
    const/16 v18, 0x0

    .line 543
    .line 544
    :goto_11
    invoke-virtual {v0}, Ld0/d;->e()Z

    .line 545
    .line 546
    .line 547
    move-result v8

    .line 548
    if-eqz v8, :cond_18

    .line 549
    .line 550
    move-object/from16 v8, v24

    .line 551
    .line 552
    invoke-virtual {v0, v8}, Ld0/d;->l(Ld0/c;)I

    .line 553
    .line 554
    .line 555
    move-result v9

    .line 556
    const/high16 v10, 0x3f800000    # 1.0f

    .line 557
    .line 558
    packed-switch v9, :pswitch_data_1

    .line 559
    .line 560
    .line 561
    invoke-virtual {v0}, Ld0/d;->n()V

    .line 562
    .line 563
    .line 564
    :goto_12
    move-object/from16 v24, v8

    .line 565
    .line 566
    goto :goto_11

    .line 567
    :pswitch_8
    invoke-static {v0, v1}, Lc0/p;->b(Ld0/d;F)Landroid/graphics/PointF;

    .line 568
    .line 569
    .line 570
    move-result-object v5

    .line 571
    goto :goto_12

    .line 572
    :pswitch_9
    invoke-static {v0, v1}, Lc0/p;->b(Ld0/d;F)Landroid/graphics/PointF;

    .line 573
    .line 574
    .line 575
    move-result-object v4

    .line 576
    goto :goto_12

    .line 577
    :pswitch_a
    invoke-virtual {v0}, Ld0/d;->h()I

    .line 578
    .line 579
    .line 580
    move-result v7

    .line 581
    const/4 v9, 0x1

    .line 582
    if-ne v7, v9, :cond_17

    .line 583
    .line 584
    move v7, v9

    .line 585
    goto :goto_12

    .line 586
    :cond_17
    const/4 v7, 0x0

    .line 587
    goto :goto_12

    .line 588
    :pswitch_b
    const/4 v9, 0x1

    .line 589
    invoke-static {v0, v10}, Lc0/p;->b(Ld0/d;F)Landroid/graphics/PointF;

    .line 590
    .line 591
    .line 592
    move-result-object v3

    .line 593
    goto :goto_12

    .line 594
    :pswitch_c
    const/4 v9, 0x1

    .line 595
    invoke-static {v0, v10}, Lc0/p;->b(Ld0/d;F)Landroid/graphics/PointF;

    .line 596
    .line 597
    .line 598
    move-result-object v6

    .line 599
    goto :goto_12

    .line 600
    :pswitch_d
    const/4 v9, 0x1

    .line 601
    invoke-interface {v2, v0, v1}, Lc0/f0;->a(Ld0/d;F)Ljava/lang/Object;

    .line 602
    .line 603
    .line 604
    move-result-object v18

    .line 605
    goto :goto_12

    .line 606
    :pswitch_e
    const/4 v9, 0x1

    .line 607
    invoke-interface {v2, v0, v1}, Lc0/f0;->a(Ld0/d;F)Ljava/lang/Object;

    .line 608
    .line 609
    .line 610
    move-result-object v14

    .line 611
    goto :goto_12

    .line 612
    :pswitch_f
    const/4 v9, 0x1

    .line 613
    invoke-virtual {v0}, Ld0/d;->g()D

    .line 614
    .line 615
    .line 616
    move-result-wide v10

    .line 617
    double-to-float v10, v10

    .line 618
    move-object/from16 v24, v8

    .line 619
    .line 620
    move/from16 v17, v10

    .line 621
    .line 622
    goto :goto_11

    .line 623
    :cond_18
    invoke-virtual {v0}, Ld0/d;->d()V

    .line 624
    .line 625
    .line 626
    if-eqz v7, :cond_19

    .line 627
    .line 628
    move-object v15, v14

    .line 629
    :goto_13
    move-object/from16 v16, v22

    .line 630
    .line 631
    goto :goto_14

    .line 632
    :cond_19
    if-eqz v6, :cond_1a

    .line 633
    .line 634
    if-eqz v3, :cond_1a

    .line 635
    .line 636
    invoke-static {v6, v3}, Lc0/q;->a(Landroid/graphics/PointF;Landroid/graphics/PointF;)Landroid/view/animation/Interpolator;

    .line 637
    .line 638
    .line 639
    move-result-object v8

    .line 640
    move-object/from16 v16, v8

    .line 641
    .line 642
    move-object/from16 v15, v18

    .line 643
    .line 644
    goto :goto_14

    .line 645
    :cond_1a
    move-object/from16 v15, v18

    .line 646
    .line 647
    goto :goto_13

    .line 648
    :goto_14
    new-instance v12, Lf0/a;

    .line 649
    .line 650
    const/16 v18, 0x0

    .line 651
    .line 652
    move-object/from16 v13, p1

    .line 653
    .line 654
    invoke-direct/range {v12 .. v18}, Lf0/a;-><init>(Lr/i;Ljava/lang/Object;Ljava/lang/Object;Landroid/view/animation/Interpolator;FLjava/lang/Float;)V

    .line 655
    .line 656
    .line 657
    iput-object v4, v12, Lf0/a;->o:Landroid/graphics/PointF;

    .line 658
    .line 659
    iput-object v5, v12, Lf0/a;->p:Landroid/graphics/PointF;

    .line 660
    .line 661
    return-object v12

    .line 662
    :cond_1b
    invoke-interface {v2, v0, v1}, Lc0/f0;->a(Ld0/d;F)Ljava/lang/Object;

    .line 663
    .line 664
    .line 665
    move-result-object v0

    .line 666
    new-instance v1, Lf0/a;

    .line 667
    .line 668
    invoke-direct {v1, v0}, Lf0/a;-><init>(Ljava/lang/Object;)V

    .line 669
    .line 670
    .line 671
    return-object v1

    .line 672
    nop

    .line 673
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 674
    .line 675
    .line 676
    .line 677
    .line 678
    .line 679
    .line 680
    .line 681
    .line 682
    .line 683
    .line 684
    .line 685
    .line 686
    .line 687
    .line 688
    .line 689
    .line 690
    .line 691
    .line 692
    .line 693
    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
    .end packed-switch
.end method
