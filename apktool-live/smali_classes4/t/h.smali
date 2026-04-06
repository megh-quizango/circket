.class public Lt/h;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lt/f;
.implements Lu/a;
.implements Lt/l;


# instance fields
.field public final a:Landroid/graphics/Path;

.field public final b:Ls/a;

.field public final c:La0/a;

.field public final d:Ljava/lang/String;

.field public final e:Z

.field public final f:Ljava/util/ArrayList;

.field public final g:Lu/f;

.field public final h:Lu/k;

.field public i:Lu/x;

.field public final j:Lr/w;

.field public k:Lu/e;

.field public l:F


# direct methods
.method public constructor <init>(Lr/w;La0/a;Lz/s;)V
    .locals 4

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
    iput-object v0, p0, Lt/h;->a:Landroid/graphics/Path;

    .line 10
    .line 11
    new-instance v1, Ls/a;

    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    invoke-direct {v1, v2}, Ls/a;-><init>(I)V

    .line 15
    .line 16
    .line 17
    iput-object v1, p0, Lt/h;->b:Ls/a;

    .line 18
    .line 19
    new-instance v1, Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object v1, p0, Lt/h;->f:Ljava/util/ArrayList;

    .line 25
    .line 26
    iput-object p2, p0, Lt/h;->c:La0/a;

    .line 27
    .line 28
    iget-object v1, p3, Lz/s;->c:Ljava/lang/String;

    .line 29
    .line 30
    iget-object v2, p3, Lz/s;->e:Ly/d;

    .line 31
    .line 32
    iget-object v3, p3, Lz/s;->d:Ly/a;

    .line 33
    .line 34
    iput-object v1, p0, Lt/h;->d:Ljava/lang/String;

    .line 35
    .line 36
    iget-boolean v1, p3, Lz/s;->f:Z

    .line 37
    .line 38
    iput-boolean v1, p0, Lt/h;->e:Z

    .line 39
    .line 40
    iput-object p1, p0, Lt/h;->j:Lr/w;

    .line 41
    .line 42
    invoke-virtual {p2}, La0/a;->k()Lz/a;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    if-eqz p1, :cond_0

    .line 47
    .line 48
    invoke-virtual {p2}, La0/a;->k()Lz/a;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    iget-object p1, p1, Lz/a;->a:Ly/b;

    .line 53
    .line 54
    invoke-virtual {p1}, Ly/b;->e()Lu/i;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    iput-object p1, p0, Lt/h;->k:Lu/e;

    .line 59
    .line 60
    invoke-virtual {p1, p0}, Lu/e;->a(Lu/a;)V

    .line 61
    .line 62
    .line 63
    iget-object p1, p0, Lt/h;->k:Lu/e;

    .line 64
    .line 65
    invoke-virtual {p2, p1}, La0/a;->g(Lu/e;)V

    .line 66
    .line 67
    .line 68
    :cond_0
    if-eqz v3, :cond_2

    .line 69
    .line 70
    if-nez v2, :cond_1

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_1
    iget-object p1, p3, Lz/s;->b:Landroid/graphics/Path$FillType;

    .line 74
    .line 75
    invoke-virtual {v0, p1}, Landroid/graphics/Path;->setFillType(Landroid/graphics/Path$FillType;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v3}, Ly/a;->a()Lu/e;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    move-object p3, p1

    .line 83
    check-cast p3, Lu/f;

    .line 84
    .line 85
    iput-object p3, p0, Lt/h;->g:Lu/f;

    .line 86
    .line 87
    invoke-virtual {p1, p0}, Lu/e;->a(Lu/a;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {p2, p1}, La0/a;->g(Lu/e;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v2}, Ly/d;->a()Lu/e;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    move-object p3, p1

    .line 98
    check-cast p3, Lu/k;

    .line 99
    .line 100
    iput-object p3, p0, Lt/h;->h:Lu/k;

    .line 101
    .line 102
    invoke-virtual {p1, p0}, Lu/e;->a(Lu/a;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {p2, p1}, La0/a;->g(Lu/e;)V

    .line 106
    .line 107
    .line 108
    return-void

    .line 109
    :cond_2
    :goto_0
    const/4 p1, 0x0

    .line 110
    iput-object p1, p0, Lt/h;->g:Lu/f;

    .line 111
    .line 112
    iput-object p1, p0, Lt/h;->h:Lu/k;

    .line 113
    .line 114
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    iget-object v0, p0, Lt/h;->j:Lr/w;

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
    iget-object v1, p0, Lt/h;->f:Ljava/util/ArrayList;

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
    .locals 8

    .line 1
    iget-object v0, p0, Lt/h;->f:Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object v1, p0, Lt/h;->a:Landroid/graphics/Path;

    .line 4
    .line 5
    iget-object v2, p0, Lt/h;->b:Ls/a;

    .line 6
    .line 7
    iget-boolean v3, p0, Lt/h;->e:Z

    .line 8
    .line 9
    if-eqz v3, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    sget-object v3, Lr/d;->a:Lb0/g;

    .line 13
    .line 14
    iget-object v3, p0, Lt/h;->g:Lu/f;

    .line 15
    .line 16
    invoke-virtual {v3}, Lu/e;->b()Lf0/a;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    invoke-virtual {v3}, Lu/e;->d()F

    .line 21
    .line 22
    .line 23
    move-result v5

    .line 24
    invoke-virtual {v3, v4, v5}, Lu/f;->m(Lf0/a;F)I

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    iget-object v4, p0, Lt/h;->h:Lu/k;

    .line 29
    .line 30
    invoke-virtual {v4}, Lu/e;->f()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    check-cast v4, Ljava/lang/Integer;

    .line 35
    .line 36
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    int-to-float v4, v4

    .line 41
    const/high16 v5, 0x42c80000    # 100.0f

    .line 42
    .line 43
    div-float/2addr v4, v5

    .line 44
    int-to-float p3, p3

    .line 45
    mul-float/2addr p3, v4

    .line 46
    float-to-int p3, p3

    .line 47
    invoke-static {p3}, Le0/i;->c(I)I

    .line 48
    .line 49
    .line 50
    move-result p3

    .line 51
    shl-int/lit8 p3, p3, 0x18

    .line 52
    .line 53
    const v5, 0xffffff

    .line 54
    .line 55
    .line 56
    and-int/2addr v3, v5

    .line 57
    or-int/2addr p3, v3

    .line 58
    invoke-virtual {v2, p3}, Landroid/graphics/Paint;->setColor(I)V

    .line 59
    .line 60
    .line 61
    iget-object p3, p0, Lt/h;->i:Lu/x;

    .line 62
    .line 63
    if-eqz p3, :cond_1

    .line 64
    .line 65
    invoke-virtual {p3}, Lu/x;->f()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p3

    .line 69
    check-cast p3, Landroid/graphics/ColorFilter;

    .line 70
    .line 71
    invoke-virtual {v2, p3}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 72
    .line 73
    .line 74
    :cond_1
    iget-object p3, p0, Lt/h;->k:Lu/e;

    .line 75
    .line 76
    if-eqz p3, :cond_5

    .line 77
    .line 78
    invoke-virtual {p3}, Lu/e;->f()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p3

    .line 82
    check-cast p3, Ljava/lang/Float;

    .line 83
    .line 84
    invoke-virtual {p3}, Ljava/lang/Float;->floatValue()F

    .line 85
    .line 86
    .line 87
    move-result p3

    .line 88
    const/4 v3, 0x0

    .line 89
    cmpl-float v3, p3, v3

    .line 90
    .line 91
    if-nez v3, :cond_2

    .line 92
    .line 93
    const/4 v3, 0x0

    .line 94
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setMaskFilter(Landroid/graphics/MaskFilter;)Landroid/graphics/MaskFilter;

    .line 95
    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_2
    iget v3, p0, Lt/h;->l:F

    .line 99
    .line 100
    cmpl-float v3, p3, v3

    .line 101
    .line 102
    if-eqz v3, :cond_4

    .line 103
    .line 104
    iget-object v3, p0, Lt/h;->c:La0/a;

    .line 105
    .line 106
    iget v5, v3, La0/a;->A:F

    .line 107
    .line 108
    cmpl-float v5, v5, p3

    .line 109
    .line 110
    if-nez v5, :cond_3

    .line 111
    .line 112
    iget-object v3, v3, La0/a;->B:Landroid/graphics/BlurMaskFilter;

    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_3
    new-instance v5, Landroid/graphics/BlurMaskFilter;

    .line 116
    .line 117
    const/high16 v6, 0x40000000    # 2.0f

    .line 118
    .line 119
    div-float v6, p3, v6

    .line 120
    .line 121
    sget-object v7, Landroid/graphics/BlurMaskFilter$Blur;->NORMAL:Landroid/graphics/BlurMaskFilter$Blur;

    .line 122
    .line 123
    invoke-direct {v5, v6, v7}, Landroid/graphics/BlurMaskFilter;-><init>(FLandroid/graphics/BlurMaskFilter$Blur;)V

    .line 124
    .line 125
    .line 126
    iput-object v5, v3, La0/a;->B:Landroid/graphics/BlurMaskFilter;

    .line 127
    .line 128
    iput p3, v3, La0/a;->A:F

    .line 129
    .line 130
    move-object v3, v5

    .line 131
    :goto_0
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setMaskFilter(Landroid/graphics/MaskFilter;)Landroid/graphics/MaskFilter;

    .line 132
    .line 133
    .line 134
    :cond_4
    :goto_1
    iput p3, p0, Lt/h;->l:F

    .line 135
    .line 136
    :cond_5
    if-eqz p4, :cond_6

    .line 137
    .line 138
    const/high16 p3, 0x437f0000    # 255.0f

    .line 139
    .line 140
    mul-float/2addr v4, p3

    .line 141
    float-to-int p3, v4

    .line 142
    invoke-virtual {p4, p3, v2}, Le0/b;->a(ILs/a;)V

    .line 143
    .line 144
    .line 145
    goto :goto_2

    .line 146
    :cond_6
    invoke-virtual {v2}, Landroid/graphics/Paint;->clearShadowLayer()V

    .line 147
    .line 148
    .line 149
    :goto_2
    invoke-virtual {v1}, Landroid/graphics/Path;->reset()V

    .line 150
    .line 151
    .line 152
    const/4 p3, 0x0

    .line 153
    :goto_3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 154
    .line 155
    .line 156
    move-result p4

    .line 157
    if-ge p3, p4, :cond_7

    .line 158
    .line 159
    invoke-virtual {v0, p3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object p4

    .line 163
    check-cast p4, Lt/n;

    .line 164
    .line 165
    invoke-interface {p4}, Lt/n;->getPath()Landroid/graphics/Path;

    .line 166
    .line 167
    .line 168
    move-result-object p4

    .line 169
    invoke-virtual {v1, p4, p2}, Landroid/graphics/Path;->addPath(Landroid/graphics/Path;Landroid/graphics/Matrix;)V

    .line 170
    .line 171
    .line 172
    add-int/lit8 p3, p3, 0x1

    .line 173
    .line 174
    goto :goto_3

    .line 175
    :cond_7
    invoke-virtual {p1, v1, v2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 176
    .line 177
    .line 178
    sget-object p1, Lr/d;->a:Lb0/g;

    .line 179
    .line 180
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
    const/4 v0, 0x1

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
    iget-object p2, p0, Lt/h;->g:Lu/f;

    .line 11
    .line 12
    invoke-virtual {p2, p1}, Lu/e;->k(Lf0/c;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    const/4 v0, 0x4

    .line 17
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-ne p2, v0, :cond_1

    .line 22
    .line 23
    iget-object p2, p0, Lt/h;->h:Lu/k;

    .line 24
    .line 25
    invoke-virtual {p2, p1}, Lu/e;->k(Lf0/c;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_1
    sget-object v0, Lr/a0;->I:Landroid/graphics/ColorFilter;

    .line 30
    .line 31
    iget-object v1, p0, Lt/h;->c:La0/a;

    .line 32
    .line 33
    if-ne p2, v0, :cond_3

    .line 34
    .line 35
    iget-object p2, p0, Lt/h;->i:Lu/x;

    .line 36
    .line 37
    if-eqz p2, :cond_2

    .line 38
    .line 39
    invoke-virtual {v1, p2}, La0/a;->n(Lu/e;)V

    .line 40
    .line 41
    .line 42
    :cond_2
    new-instance p2, Lu/x;

    .line 43
    .line 44
    invoke-direct {p2, p1}, Lu/x;-><init>(Lf0/c;)V

    .line 45
    .line 46
    .line 47
    iput-object p2, p0, Lt/h;->i:Lu/x;

    .line 48
    .line 49
    invoke-virtual {p2, p0}, Lu/e;->a(Lu/a;)V

    .line 50
    .line 51
    .line 52
    iget-object p1, p0, Lt/h;->i:Lu/x;

    .line 53
    .line 54
    invoke-virtual {v1, p1}, La0/a;->g(Lu/e;)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_3
    sget-object v0, Lr/a0;->e:Ljava/lang/Float;

    .line 59
    .line 60
    if-ne p2, v0, :cond_5

    .line 61
    .line 62
    iget-object p2, p0, Lt/h;->k:Lu/e;

    .line 63
    .line 64
    if-eqz p2, :cond_4

    .line 65
    .line 66
    invoke-virtual {p2, p1}, Lu/e;->k(Lf0/c;)V

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :cond_4
    new-instance p2, Lu/x;

    .line 71
    .line 72
    invoke-direct {p2, p1}, Lu/x;-><init>(Lf0/c;)V

    .line 73
    .line 74
    .line 75
    iput-object p2, p0, Lt/h;->k:Lu/e;

    .line 76
    .line 77
    invoke-virtual {p2, p0}, Lu/e;->a(Lu/a;)V

    .line 78
    .line 79
    .line 80
    iget-object p1, p0, Lt/h;->k:Lu/e;

    .line 81
    .line 82
    invoke-virtual {v1, p1}, La0/a;->g(Lu/e;)V

    .line 83
    .line 84
    .line 85
    :cond_5
    return-void
.end method

.method public final f(Landroid/graphics/RectF;Landroid/graphics/Matrix;Z)V
    .locals 4

    .line 1
    iget-object p3, p0, Lt/h;->a:Landroid/graphics/Path;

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
    iget-object v2, p0, Lt/h;->f:Ljava/util/ArrayList;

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

.method public final getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lt/h;->d:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
