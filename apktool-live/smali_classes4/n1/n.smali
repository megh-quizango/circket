.class public final Ln1/n;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lp0/e0;
.implements Lf1/j;


# instance fields
.field public final synthetic j:I

.field public k:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Ln1/n;->j:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;I)V
    .locals 0

    .line 2
    iput p2, p0, Ln1/n;->j:I

    iput-object p1, p0, Ln1/n;->k:Landroid/content/Context;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Ln1/o;
    .locals 13

    .line 1
    iget-object v0, p0, Ln1/n;->k:Landroid/content/Context;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v1, Ln1/o;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    sget-object v2, Ln1/s;->a:Ln1/t;

    .line 11
    .line 12
    invoke-static {v2}, Lp1/a;->a(Ljavax/inject/Provider;)Ljavax/inject/Provider;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    iput-object v2, v1, Ln1/o;->j:Ljavax/inject/Provider;

    .line 17
    .line 18
    new-instance v2, Lcom/bumptech/glide/load/data/i;

    .line 19
    .line 20
    invoke-direct {v2, v0}, Lcom/bumptech/glide/load/data/i;-><init>(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    iput-object v2, v1, Ln1/o;->k:Lcom/bumptech/glide/load/data/i;

    .line 24
    .line 25
    sget-object v4, Lw1/b;->a:Lw1/c;

    .line 26
    .line 27
    sget-object v5, Lw1/d;->a:Lw1/e;

    .line 28
    .line 29
    new-instance v0, Lo1/j;

    .line 30
    .line 31
    invoke-direct {v0, v2, v4, v5}, Lo1/j;-><init>(Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;)V

    .line 32
    .line 33
    .line 34
    iget-object v2, v1, Ln1/o;->k:Lcom/bumptech/glide/load/data/i;

    .line 35
    .line 36
    new-instance v3, Lo1/l;

    .line 37
    .line 38
    invoke-direct {v3, v2, v0}, Lo1/l;-><init>(Ljavax/inject/Provider;Ljavax/inject/Provider;)V

    .line 39
    .line 40
    .line 41
    invoke-static {v3}, Lp1/a;->a(Ljavax/inject/Provider;)Ljavax/inject/Provider;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    iput-object v0, v1, Ln1/o;->l:Ljavax/inject/Provider;

    .line 46
    .line 47
    iget-object v0, v1, Ln1/o;->k:Lcom/bumptech/glide/load/data/i;

    .line 48
    .line 49
    sget-object v2, Lu1/e;->a:Lu1/f;

    .line 50
    .line 51
    sget-object v3, Lu1/h;->a:Lu1/i;

    .line 52
    .line 53
    new-instance v6, Lu1/s;

    .line 54
    .line 55
    invoke-direct {v6, v0, v2, v3}, Lu1/s;-><init>(Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;)V

    .line 56
    .line 57
    .line 58
    iput-object v6, v1, Ln1/o;->m:Lu1/s;

    .line 59
    .line 60
    iget-object v0, v1, Ln1/o;->k:Lcom/bumptech/glide/load/data/i;

    .line 61
    .line 62
    new-instance v2, Lu1/g;

    .line 63
    .line 64
    invoke-direct {v2, v0}, Lu1/g;-><init>(Ljavax/inject/Provider;)V

    .line 65
    .line 66
    .line 67
    invoke-static {v2}, Lp1/a;->a(Ljavax/inject/Provider;)Ljavax/inject/Provider;

    .line 68
    .line 69
    .line 70
    move-result-object v8

    .line 71
    iput-object v8, v1, Ln1/o;->n:Ljavax/inject/Provider;

    .line 72
    .line 73
    sget-object v6, Lu1/j;->a:Lu1/k;

    .line 74
    .line 75
    iget-object v7, v1, Ln1/o;->m:Lu1/s;

    .line 76
    .line 77
    new-instance v3, Lu1/p;

    .line 78
    .line 79
    invoke-direct/range {v3 .. v8}, Lu1/p;-><init>(Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;)V

    .line 80
    .line 81
    .line 82
    invoke-static {v3}, Lp1/a;->a(Ljavax/inject/Provider;)Ljavax/inject/Provider;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    iput-object v0, v1, Ln1/o;->o:Ljavax/inject/Provider;

    .line 87
    .line 88
    new-instance v0, Ls1/d;

    .line 89
    .line 90
    invoke-direct {v0, v4}, Ls1/d;-><init>(Ljavax/inject/Provider;)V

    .line 91
    .line 92
    .line 93
    iget-object v2, v1, Ln1/o;->k:Lcom/bumptech/glide/load/data/i;

    .line 94
    .line 95
    iget-object v3, v1, Ln1/o;->o:Ljavax/inject/Provider;

    .line 96
    .line 97
    new-instance v9, Ls1/e;

    .line 98
    .line 99
    invoke-direct {v9, v2, v3, v0, v5}, Ls1/e;-><init>(Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;)V

    .line 100
    .line 101
    .line 102
    iput-object v9, v1, Ln1/o;->p:Ls1/e;

    .line 103
    .line 104
    iget-object v7, v1, Ln1/o;->j:Ljavax/inject/Provider;

    .line 105
    .line 106
    iget-object v8, v1, Ln1/o;->l:Ljavax/inject/Provider;

    .line 107
    .line 108
    iget-object v10, v1, Ln1/o;->o:Ljavax/inject/Provider;

    .line 109
    .line 110
    new-instance v6, Ls1/b;

    .line 111
    .line 112
    move-object v11, v10

    .line 113
    invoke-direct/range {v6 .. v11}, Ls1/b;-><init>(Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;)V

    .line 114
    .line 115
    .line 116
    iput-object v6, v1, Ln1/o;->q:Ls1/b;

    .line 117
    .line 118
    move-object v10, v4

    .line 119
    iget-object v4, v1, Ln1/o;->k:Lcom/bumptech/glide/load/data/i;

    .line 120
    .line 121
    move-object v11, v5

    .line 122
    iget-object v5, v1, Ln1/o;->l:Ljavax/inject/Provider;

    .line 123
    .line 124
    iget-object v6, v1, Ln1/o;->o:Ljavax/inject/Provider;

    .line 125
    .line 126
    iget-object v7, v1, Ln1/o;->p:Ls1/e;

    .line 127
    .line 128
    iget-object v8, v1, Ln1/o;->j:Ljavax/inject/Provider;

    .line 129
    .line 130
    new-instance v3, Lt1/k;

    .line 131
    .line 132
    move-object v9, v6

    .line 133
    move-object v12, v6

    .line 134
    invoke-direct/range {v3 .. v12}, Lt1/k;-><init>(Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;)V

    .line 135
    .line 136
    .line 137
    move-object v4, v10

    .line 138
    move-object v5, v11

    .line 139
    iput-object v3, v1, Ln1/o;->r:Lt1/k;

    .line 140
    .line 141
    iget-object v0, v1, Ln1/o;->j:Ljavax/inject/Provider;

    .line 142
    .line 143
    iget-object v2, v1, Ln1/o;->o:Ljavax/inject/Provider;

    .line 144
    .line 145
    iget-object v3, v1, Ln1/o;->p:Ls1/e;

    .line 146
    .line 147
    new-instance v8, Lt1/m;

    .line 148
    .line 149
    invoke-direct {v8, v0, v2, v3, v2}, Lt1/m;-><init>(Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;)V

    .line 150
    .line 151
    .line 152
    iget-object v6, v1, Ln1/o;->q:Ls1/b;

    .line 153
    .line 154
    iget-object v7, v1, Ln1/o;->r:Lt1/k;

    .line 155
    .line 156
    new-instance v3, Ln1/b0;

    .line 157
    .line 158
    invoke-direct/range {v3 .. v8}, Ln1/b0;-><init>(Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;)V

    .line 159
    .line 160
    .line 161
    invoke-static {v3}, Lp1/a;->a(Ljavax/inject/Provider;)Ljavax/inject/Provider;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    iput-object v0, v1, Ln1/o;->s:Ljavax/inject/Provider;

    .line 166
    .line 167
    return-object v1

    .line 168
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 169
    .line 170
    new-instance v1, Ljava/lang/StringBuilder;

    .line 171
    .line 172
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 173
    .line 174
    .line 175
    const-class v2, Landroid/content/Context;

    .line 176
    .line 177
    invoke-virtual {v2}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v2

    .line 181
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    const-string v2, " must be set"

    .line 185
    .line 186
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v1

    .line 193
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    throw v0
.end method

.method public b(Lp0/k0;)Lp0/d0;
    .locals 4

    .line 1
    iget v0, p0, Ln1/n;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance v0, Lp0/n;

    .line 7
    .line 8
    iget-object v1, p0, Ln1/n;->k:Landroid/content/Context;

    .line 9
    .line 10
    const-class v2, Ljava/lang/Integer;

    .line 11
    .line 12
    const-class v3, Ljava/io/InputStream;

    .line 13
    .line 14
    invoke-virtual {p1, v2, v3}, Lp0/k0;->b(Ljava/lang/Class;Ljava/lang/Class;)Lp0/d0;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-direct {v0, v1, p1}, Lp0/n;-><init>(Landroid/content/Context;Lp0/d0;)V

    .line 19
    .line 20
    .line 21
    return-object v0

    .line 22
    :pswitch_0
    new-instance v0, Lp0/n;

    .line 23
    .line 24
    iget-object v1, p0, Ln1/n;->k:Landroid/content/Context;

    .line 25
    .line 26
    const-class v2, Ljava/lang/Integer;

    .line 27
    .line 28
    const-class v3, Landroid/content/res/AssetFileDescriptor;

    .line 29
    .line 30
    invoke-virtual {p1, v2, v3}, Lp0/k0;->b(Ljava/lang/Class;Ljava/lang/Class;)Lp0/d0;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-direct {v0, v1, p1}, Lp0/n;-><init>(Landroid/content/Context;Lp0/d0;)V

    .line 35
    .line 36
    .line 37
    return-object v0

    .line 38
    :pswitch_1
    new-instance p1, Lp0/n;

    .line 39
    .line 40
    iget-object v0, p0, Ln1/n;->k:Landroid/content/Context;

    .line 41
    .line 42
    invoke-direct {p1, v0, p0}, Lp0/n;-><init>(Landroid/content/Context;Ln1/n;)V

    .line 43
    .line 44
    .line 45
    return-object p1

    .line 46
    :pswitch_2
    new-instance p1, Lp0/n;

    .line 47
    .line 48
    iget-object v0, p0, Ln1/n;->k:Landroid/content/Context;

    .line 49
    .line 50
    invoke-direct {p1, v0, p0}, Lp0/n;-><init>(Landroid/content/Context;Ln1/n;)V

    .line 51
    .line 52
    .line 53
    return-object p1

    .line 54
    :pswitch_3
    new-instance p1, Lp0/n;

    .line 55
    .line 56
    iget-object v0, p0, Ln1/n;->k:Landroid/content/Context;

    .line 57
    .line 58
    invoke-direct {p1, v0, p0}, Lp0/n;-><init>(Landroid/content/Context;Ln1/n;)V

    .line 59
    .line 60
    .line 61
    return-object p1

    .line 62
    nop

    .line 63
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public get()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Ln1/n;->k:Landroid/content/Context;

    .line 2
    .line 3
    const-string v1, "connectivity"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Landroid/net/ConnectivityManager;

    .line 10
    .line 11
    return-object v0
.end method
