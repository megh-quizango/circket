.class public Lw0/e;
.super Lu0/b;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# direct methods
.method public constructor <init>(Lw0/c;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lu0/b;-><init>(Landroid/graphics/drawable/Drawable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Class;
    .locals 1

    .line 1
    const-class v0, Lw0/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getSize()I
    .locals 4

    .line 1
    iget-object v0, p0, Lu0/b;->j:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    check-cast v0, Lw0/c;

    .line 4
    .line 5
    iget-object v0, v0, Lw0/c;->j:Lr2/d;

    .line 6
    .line 7
    iget-object v0, v0, Lr2/d;->b:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v0, Lw0/i;

    .line 10
    .line 11
    iget-object v1, v0, Lw0/i;->a:Li0/b;

    .line 12
    .line 13
    check-cast v1, Li0/f;

    .line 14
    .line 15
    iget-object v2, v1, Li0/f;->d:Ljava/nio/ByteBuffer;

    .line 16
    .line 17
    invoke-virtual {v2}, Ljava/nio/Buffer;->limit()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    iget-object v3, v1, Li0/f;->i:[B

    .line 22
    .line 23
    array-length v3, v3

    .line 24
    add-int/2addr v2, v3

    .line 25
    iget-object v1, v1, Li0/f;->j:[I

    .line 26
    .line 27
    array-length v1, v1

    .line 28
    mul-int/lit8 v1, v1, 0x4

    .line 29
    .line 30
    add-int/2addr v1, v2

    .line 31
    iget v0, v0, Lw0/i;->n:I

    .line 32
    .line 33
    add-int/2addr v1, v0

    .line 34
    return v1
.end method

.method public final initialize()V
    .locals 1

    .line 1
    iget-object v0, p0, Lu0/b;->j:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    check-cast v0, Lw0/c;

    .line 4
    .line 5
    iget-object v0, v0, Lw0/c;->j:Lr2/d;

    .line 6
    .line 7
    iget-object v0, v0, Lr2/d;->b:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v0, Lw0/i;

    .line 10
    .line 11
    iget-object v0, v0, Lw0/i;->l:Landroid/graphics/Bitmap;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->prepareToDraw()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final recycle()V
    .locals 7

    .line 1
    iget-object v0, p0, Lu0/b;->j:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    check-cast v0, Lw0/c;

    .line 4
    .line 5
    invoke-virtual {v0}, Lw0/c;->stop()V

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    iput-boolean v1, v0, Lw0/c;->m:Z

    .line 10
    .line 11
    iget-object v0, v0, Lw0/c;->j:Lr2/d;

    .line 12
    .line 13
    iget-object v0, v0, Lr2/d;->b:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v0, Lw0/i;

    .line 16
    .line 17
    iget-object v2, v0, Lw0/i;->d:Lcom/bumptech/glide/p;

    .line 18
    .line 19
    iget-object v3, v0, Lw0/i;->c:Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    .line 22
    .line 23
    .line 24
    iget-object v3, v0, Lw0/i;->l:Landroid/graphics/Bitmap;

    .line 25
    .line 26
    const/4 v4, 0x0

    .line 27
    if-eqz v3, :cond_0

    .line 28
    .line 29
    iget-object v5, v0, Lw0/i;->e:Lm0/d;

    .line 30
    .line 31
    invoke-interface {v5, v3}, Lm0/d;->b(Landroid/graphics/Bitmap;)V

    .line 32
    .line 33
    .line 34
    iput-object v4, v0, Lw0/i;->l:Landroid/graphics/Bitmap;

    .line 35
    .line 36
    :cond_0
    const/4 v3, 0x0

    .line 37
    iput-boolean v3, v0, Lw0/i;->f:Z

    .line 38
    .line 39
    iget-object v3, v0, Lw0/i;->i:Lw0/g;

    .line 40
    .line 41
    if-eqz v3, :cond_1

    .line 42
    .line 43
    invoke-virtual {v2, v3}, Lcom/bumptech/glide/p;->k(Lc1/h;)V

    .line 44
    .line 45
    .line 46
    iput-object v4, v0, Lw0/i;->i:Lw0/g;

    .line 47
    .line 48
    :cond_1
    iget-object v3, v0, Lw0/i;->k:Lw0/g;

    .line 49
    .line 50
    if-eqz v3, :cond_2

    .line 51
    .line 52
    invoke-virtual {v2, v3}, Lcom/bumptech/glide/p;->k(Lc1/h;)V

    .line 53
    .line 54
    .line 55
    iput-object v4, v0, Lw0/i;->k:Lw0/g;

    .line 56
    .line 57
    :cond_2
    iget-object v3, v0, Lw0/i;->m:Lw0/g;

    .line 58
    .line 59
    if-eqz v3, :cond_3

    .line 60
    .line 61
    invoke-virtual {v2, v3}, Lcom/bumptech/glide/p;->k(Lc1/h;)V

    .line 62
    .line 63
    .line 64
    iput-object v4, v0, Lw0/i;->m:Lw0/g;

    .line 65
    .line 66
    :cond_3
    iget-object v2, v0, Lw0/i;->a:Li0/b;

    .line 67
    .line 68
    check-cast v2, Li0/f;

    .line 69
    .line 70
    iget-object v3, v2, Li0/f;->c:Li0/a;

    .line 71
    .line 72
    iput-object v4, v2, Li0/f;->l:Li0/d;

    .line 73
    .line 74
    iget-object v5, v2, Li0/f;->i:[B

    .line 75
    .line 76
    if-eqz v5, :cond_5

    .line 77
    .line 78
    move-object v6, v3

    .line 79
    check-cast v6, Lw0/b;

    .line 80
    .line 81
    iget-object v6, v6, Lw0/b;->b:Lm0/b;

    .line 82
    .line 83
    if-nez v6, :cond_4

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_4
    check-cast v6, Lm0/k;

    .line 87
    .line 88
    invoke-virtual {v6, v5}, Lm0/k;->g(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    :cond_5
    :goto_0
    iget-object v5, v2, Li0/f;->j:[I

    .line 92
    .line 93
    if-eqz v5, :cond_7

    .line 94
    .line 95
    move-object v6, v3

    .line 96
    check-cast v6, Lw0/b;

    .line 97
    .line 98
    iget-object v6, v6, Lw0/b;->b:Lm0/b;

    .line 99
    .line 100
    if-nez v6, :cond_6

    .line 101
    .line 102
    goto :goto_1

    .line 103
    :cond_6
    check-cast v6, Lm0/k;

    .line 104
    .line 105
    invoke-virtual {v6, v5}, Lm0/k;->g(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    :cond_7
    :goto_1
    iget-object v5, v2, Li0/f;->m:Landroid/graphics/Bitmap;

    .line 109
    .line 110
    if-eqz v5, :cond_8

    .line 111
    .line 112
    move-object v6, v3

    .line 113
    check-cast v6, Lw0/b;

    .line 114
    .line 115
    iget-object v6, v6, Lw0/b;->a:Lm0/d;

    .line 116
    .line 117
    invoke-interface {v6, v5}, Lm0/d;->b(Landroid/graphics/Bitmap;)V

    .line 118
    .line 119
    .line 120
    :cond_8
    iput-object v4, v2, Li0/f;->m:Landroid/graphics/Bitmap;

    .line 121
    .line 122
    iput-object v4, v2, Li0/f;->d:Ljava/nio/ByteBuffer;

    .line 123
    .line 124
    iput-object v4, v2, Li0/f;->s:Ljava/lang/Boolean;

    .line 125
    .line 126
    iget-object v2, v2, Li0/f;->e:[B

    .line 127
    .line 128
    if-eqz v2, :cond_a

    .line 129
    .line 130
    check-cast v3, Lw0/b;

    .line 131
    .line 132
    iget-object v3, v3, Lw0/b;->b:Lm0/b;

    .line 133
    .line 134
    if-nez v3, :cond_9

    .line 135
    .line 136
    goto :goto_2

    .line 137
    :cond_9
    check-cast v3, Lm0/k;

    .line 138
    .line 139
    invoke-virtual {v3, v2}, Lm0/k;->g(Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    :cond_a
    :goto_2
    iput-boolean v1, v0, Lw0/i;->j:Z

    .line 143
    .line 144
    return-void
.end method
