.class public final Lw0/i;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final a:Li0/b;

.field public final b:Landroid/os/Handler;

.field public final c:Ljava/util/ArrayList;

.field public final d:Lcom/bumptech/glide/p;

.field public final e:Lm0/d;

.field public f:Z

.field public g:Z

.field public h:Lcom/bumptech/glide/m;

.field public i:Lw0/g;

.field public j:Z

.field public k:Lw0/g;

.field public l:Landroid/graphics/Bitmap;

.field public m:Lw0/g;

.field public n:I

.field public o:I

.field public p:I


# direct methods
.method public constructor <init>(Lcom/bumptech/glide/c;Li0/b;IILj0/n;Landroid/graphics/Bitmap;)V
    .locals 4

    .line 1
    iget-object v0, p1, Lcom/bumptech/glide/c;->j:Lm0/d;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/bumptech/glide/c;->l:Lcom/bumptech/glide/f;

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-static {v1}, Lcom/bumptech/glide/c;->e(Landroid/content/Context;)Lcom/bumptech/glide/p;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {p1}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-static {p1}, Lcom/bumptech/glide/c;->e(Landroid/content/Context;)Lcom/bumptech/glide/p;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    const-class v2, Landroid/graphics/Bitmap;

    .line 22
    .line 23
    invoke-virtual {p1, v2}, Lcom/bumptech/glide/p;->i(Ljava/lang/Class;)Lcom/bumptech/glide/m;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    sget-object v2, Lcom/bumptech/glide/p;->t:Lb1/g;

    .line 28
    .line 29
    invoke-virtual {p1, v2}, Lcom/bumptech/glide/m;->u(Lb1/a;)Lcom/bumptech/glide/m;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    sget-object v2, Ll0/p;->b:Ll0/o;

    .line 34
    .line 35
    new-instance v3, Lb1/g;

    .line 36
    .line 37
    invoke-direct {v3}, Lb1/g;-><init>()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v3, v2}, Lb1/a;->d(Ll0/p;)Lb1/a;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    check-cast v2, Lb1/g;

    .line 45
    .line 46
    invoke-virtual {v2}, Lb1/a;->s()Lb1/a;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    check-cast v2, Lb1/g;

    .line 51
    .line 52
    invoke-virtual {v2}, Lb1/a;->o()Lb1/a;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    check-cast v2, Lb1/g;

    .line 57
    .line 58
    invoke-virtual {v2, p3, p4}, Lb1/a;->i(II)Lb1/a;

    .line 59
    .line 60
    .line 61
    move-result-object p3

    .line 62
    invoke-virtual {p1, p3}, Lcom/bumptech/glide/m;->u(Lb1/a;)Lcom/bumptech/glide/m;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 67
    .line 68
    .line 69
    new-instance p3, Ljava/util/ArrayList;

    .line 70
    .line 71
    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    .line 72
    .line 73
    .line 74
    iput-object p3, p0, Lw0/i;->c:Ljava/util/ArrayList;

    .line 75
    .line 76
    iput-object v1, p0, Lw0/i;->d:Lcom/bumptech/glide/p;

    .line 77
    .line 78
    new-instance p3, Landroid/os/Handler;

    .line 79
    .line 80
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 81
    .line 82
    .line 83
    move-result-object p4

    .line 84
    new-instance v1, Ld3/f;

    .line 85
    .line 86
    const/4 v2, 0x1

    .line 87
    invoke-direct {v1, p0, v2}, Ld3/f;-><init>(Ljava/lang/Object;I)V

    .line 88
    .line 89
    .line 90
    invoke-direct {p3, p4, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    .line 91
    .line 92
    .line 93
    iput-object v0, p0, Lw0/i;->e:Lm0/d;

    .line 94
    .line 95
    iput-object p3, p0, Lw0/i;->b:Landroid/os/Handler;

    .line 96
    .line 97
    iput-object p1, p0, Lw0/i;->h:Lcom/bumptech/glide/m;

    .line 98
    .line 99
    iput-object p2, p0, Lw0/i;->a:Li0/b;

    .line 100
    .line 101
    invoke-virtual {p0, p5, p6}, Lw0/i;->c(Lj0/n;Landroid/graphics/Bitmap;)V

    .line 102
    .line 103
    .line 104
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 8

    .line 1
    iget-boolean v0, p0, Lw0/i;->f:Z

    .line 2
    .line 3
    if-eqz v0, :cond_5

    .line 4
    .line 5
    iget-boolean v0, p0, Lw0/i;->g:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_2

    .line 10
    :cond_0
    iget-object v0, p0, Lw0/i;->m:Lw0/g;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    iput-object v1, p0, Lw0/i;->m:Lw0/g;

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Lw0/i;->b(Lw0/g;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_1
    const/4 v0, 0x1

    .line 22
    iput-boolean v0, p0, Lw0/i;->g:Z

    .line 23
    .line 24
    iget-object v1, p0, Lw0/i;->a:Li0/b;

    .line 25
    .line 26
    move-object v2, v1

    .line 27
    check-cast v2, Li0/f;

    .line 28
    .line 29
    iget-object v3, v2, Li0/f;->l:Li0/d;

    .line 30
    .line 31
    iget v4, v3, Li0/d;->c:I

    .line 32
    .line 33
    if-lez v4, :cond_4

    .line 34
    .line 35
    iget v5, v2, Li0/f;->k:I

    .line 36
    .line 37
    if-gez v5, :cond_2

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    if-ltz v5, :cond_3

    .line 41
    .line 42
    if-ge v5, v4, :cond_3

    .line 43
    .line 44
    iget-object v3, v3, Li0/d;->e:Ljava/util/ArrayList;

    .line 45
    .line 46
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    check-cast v3, Li0/c;

    .line 51
    .line 52
    iget v3, v3, Li0/c;->i:I

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_3
    const/4 v3, -0x1

    .line 56
    goto :goto_1

    .line 57
    :cond_4
    :goto_0
    const/4 v3, 0x0

    .line 58
    :goto_1
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 59
    .line 60
    .line 61
    move-result-wide v4

    .line 62
    int-to-long v6, v3

    .line 63
    add-long/2addr v4, v6

    .line 64
    iget v3, v2, Li0/f;->k:I

    .line 65
    .line 66
    add-int/2addr v3, v0

    .line 67
    iget-object v0, v2, Li0/f;->l:Li0/d;

    .line 68
    .line 69
    iget v0, v0, Li0/d;->c:I

    .line 70
    .line 71
    rem-int/2addr v3, v0

    .line 72
    iput v3, v2, Li0/f;->k:I

    .line 73
    .line 74
    new-instance v0, Lw0/g;

    .line 75
    .line 76
    iget-object v2, p0, Lw0/i;->b:Landroid/os/Handler;

    .line 77
    .line 78
    invoke-direct {v0, v2, v3, v4, v5}, Lw0/g;-><init>(Landroid/os/Handler;IJ)V

    .line 79
    .line 80
    .line 81
    iput-object v0, p0, Lw0/i;->k:Lw0/g;

    .line 82
    .line 83
    iget-object v0, p0, Lw0/i;->h:Lcom/bumptech/glide/m;

    .line 84
    .line 85
    new-instance v2, Le1/d;

    .line 86
    .line 87
    invoke-static {}, Ljava/lang/Math;->random()D

    .line 88
    .line 89
    .line 90
    move-result-wide v3

    .line 91
    invoke-static {v3, v4}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 92
    .line 93
    .line 94
    move-result-object v3

    .line 95
    invoke-direct {v2, v3}, Le1/d;-><init>(Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    new-instance v3, Lb1/g;

    .line 99
    .line 100
    invoke-direct {v3}, Lb1/g;-><init>()V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v3, v2}, Lb1/a;->n(Lj0/g;)Lb1/a;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    check-cast v2, Lb1/g;

    .line 108
    .line 109
    invoke-virtual {v0, v2}, Lcom/bumptech/glide/m;->u(Lb1/a;)Lcom/bumptech/glide/m;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-virtual {v0, v1}, Lcom/bumptech/glide/m;->B(Ljava/lang/Object;)Lcom/bumptech/glide/m;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    iget-object v1, p0, Lw0/i;->k:Lw0/g;

    .line 118
    .line 119
    invoke-virtual {v0, v1, v0}, Lcom/bumptech/glide/m;->y(Lc1/h;Lb1/a;)V

    .line 120
    .line 121
    .line 122
    :cond_5
    :goto_2
    return-void
.end method

.method public final b(Lw0/g;)V
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lw0/i;->g:Z

    .line 3
    .line 4
    iget-boolean v1, p0, Lw0/i;->j:Z

    .line 5
    .line 6
    const/4 v2, 0x2

    .line 7
    iget-object v3, p0, Lw0/i;->b:Landroid/os/Handler;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v3, v2, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    iget-boolean v1, p0, Lw0/i;->f:Z

    .line 20
    .line 21
    if-nez v1, :cond_1

    .line 22
    .line 23
    iput-object p1, p0, Lw0/i;->m:Lw0/g;

    .line 24
    .line 25
    return-void

    .line 26
    :cond_1
    iget-object v1, p1, Lw0/g;->p:Landroid/graphics/Bitmap;

    .line 27
    .line 28
    if-eqz v1, :cond_9

    .line 29
    .line 30
    iget-object v1, p0, Lw0/i;->l:Landroid/graphics/Bitmap;

    .line 31
    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    iget-object v4, p0, Lw0/i;->e:Lm0/d;

    .line 35
    .line 36
    invoke-interface {v4, v1}, Lm0/d;->b(Landroid/graphics/Bitmap;)V

    .line 37
    .line 38
    .line 39
    const/4 v1, 0x0

    .line 40
    iput-object v1, p0, Lw0/i;->l:Landroid/graphics/Bitmap;

    .line 41
    .line 42
    :cond_2
    iget-object v1, p0, Lw0/i;->i:Lw0/g;

    .line 43
    .line 44
    iput-object p1, p0, Lw0/i;->i:Lw0/g;

    .line 45
    .line 46
    iget-object p1, p0, Lw0/i;->c:Ljava/util/ArrayList;

    .line 47
    .line 48
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 49
    .line 50
    .line 51
    move-result v4

    .line 52
    add-int/lit8 v4, v4, -0x1

    .line 53
    .line 54
    :goto_0
    if-ltz v4, :cond_8

    .line 55
    .line 56
    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v5

    .line 60
    check-cast v5, Lw0/h;

    .line 61
    .line 62
    check-cast v5, Lw0/c;

    .line 63
    .line 64
    invoke-virtual {v5}, Landroid/graphics/drawable/Drawable;->getCallback()Landroid/graphics/drawable/Drawable$Callback;

    .line 65
    .line 66
    .line 67
    move-result-object v6

    .line 68
    :goto_1
    instance-of v7, v6, Landroid/graphics/drawable/Drawable;

    .line 69
    .line 70
    if-eqz v7, :cond_3

    .line 71
    .line 72
    check-cast v6, Landroid/graphics/drawable/Drawable;

    .line 73
    .line 74
    invoke-virtual {v6}, Landroid/graphics/drawable/Drawable;->getCallback()Landroid/graphics/drawable/Drawable$Callback;

    .line 75
    .line 76
    .line 77
    move-result-object v6

    .line 78
    goto :goto_1

    .line 79
    :cond_3
    if-nez v6, :cond_4

    .line 80
    .line 81
    invoke-virtual {v5}, Lw0/c;->stop()V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v5}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 85
    .line 86
    .line 87
    goto :goto_4

    .line 88
    :cond_4
    invoke-virtual {v5}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 89
    .line 90
    .line 91
    iget-object v6, v5, Lw0/c;->j:Lr2/d;

    .line 92
    .line 93
    iget-object v6, v6, Lr2/d;->b:Ljava/lang/Object;

    .line 94
    .line 95
    check-cast v6, Lw0/i;

    .line 96
    .line 97
    iget-object v7, v6, Lw0/i;->i:Lw0/g;

    .line 98
    .line 99
    const/4 v8, -0x1

    .line 100
    if-eqz v7, :cond_5

    .line 101
    .line 102
    iget v7, v7, Lw0/g;->n:I

    .line 103
    .line 104
    goto :goto_2

    .line 105
    :cond_5
    move v7, v8

    .line 106
    :goto_2
    iget-object v6, v6, Lw0/i;->a:Li0/b;

    .line 107
    .line 108
    check-cast v6, Li0/f;

    .line 109
    .line 110
    iget-object v6, v6, Li0/f;->l:Li0/d;

    .line 111
    .line 112
    iget v6, v6, Li0/d;->c:I

    .line 113
    .line 114
    add-int/lit8 v6, v6, -0x1

    .line 115
    .line 116
    if-ne v7, v6, :cond_6

    .line 117
    .line 118
    iget v6, v5, Lw0/c;->o:I

    .line 119
    .line 120
    add-int/lit8 v6, v6, 0x1

    .line 121
    .line 122
    iput v6, v5, Lw0/c;->o:I

    .line 123
    .line 124
    :cond_6
    iget v6, v5, Lw0/c;->p:I

    .line 125
    .line 126
    if-eq v6, v8, :cond_7

    .line 127
    .line 128
    iget v7, v5, Lw0/c;->o:I

    .line 129
    .line 130
    if-lt v7, v6, :cond_7

    .line 131
    .line 132
    invoke-virtual {v5}, Lw0/c;->stop()V

    .line 133
    .line 134
    .line 135
    iget-object v6, v5, Lw0/c;->t:Ljava/util/ArrayList;

    .line 136
    .line 137
    if-eqz v6, :cond_7

    .line 138
    .line 139
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 140
    .line 141
    .line 142
    move-result v6

    .line 143
    move v7, v0

    .line 144
    :goto_3
    if-ge v7, v6, :cond_7

    .line 145
    .line 146
    iget-object v8, v5, Lw0/c;->t:Ljava/util/ArrayList;

    .line 147
    .line 148
    invoke-virtual {v8, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object v8

    .line 152
    check-cast v8, Landroidx/vectordrawable/graphics/drawable/Animatable2Compat$AnimationCallback;

    .line 153
    .line 154
    invoke-virtual {v8, v5}, Landroidx/vectordrawable/graphics/drawable/Animatable2Compat$AnimationCallback;->onAnimationEnd(Landroid/graphics/drawable/Drawable;)V

    .line 155
    .line 156
    .line 157
    add-int/lit8 v7, v7, 0x1

    .line 158
    .line 159
    goto :goto_3

    .line 160
    :cond_7
    :goto_4
    add-int/lit8 v4, v4, -0x1

    .line 161
    .line 162
    goto :goto_0

    .line 163
    :cond_8
    if-eqz v1, :cond_9

    .line 164
    .line 165
    invoke-virtual {v3, v2, v1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 170
    .line 171
    .line 172
    :cond_9
    invoke-virtual {p0}, Lw0/i;->a()V

    .line 173
    .line 174
    .line 175
    return-void
.end method

.method public final c(Lj0/n;Landroid/graphics/Bitmap;)V
    .locals 3

    .line 1
    const-string v0, "Argument must not be null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lf1/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p2, v0}, Lf1/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    iput-object p2, p0, Lw0/i;->l:Landroid/graphics/Bitmap;

    .line 10
    .line 11
    iget-object v0, p0, Lw0/i;->h:Lcom/bumptech/glide/m;

    .line 12
    .line 13
    new-instance v1, Lb1/g;

    .line 14
    .line 15
    invoke-direct {v1}, Lb1/g;-><init>()V

    .line 16
    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    invoke-virtual {v1, p1, v2}, Lb1/a;->q(Lj0/n;Z)Lb1/a;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {v0, p1}, Lcom/bumptech/glide/m;->u(Lb1/a;)Lcom/bumptech/glide/m;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iput-object p1, p0, Lw0/i;->h:Lcom/bumptech/glide/m;

    .line 28
    .line 29
    invoke-static {p2}, Lf1/q;->c(Landroid/graphics/Bitmap;)I

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    iput p1, p0, Lw0/i;->n:I

    .line 34
    .line 35
    invoke-virtual {p2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    iput p1, p0, Lw0/i;->o:I

    .line 40
    .line 41
    invoke-virtual {p2}, Landroid/graphics/Bitmap;->getHeight()I

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    iput p1, p0, Lw0/i;->p:I

    .line 46
    .line 47
    return-void
.end method
