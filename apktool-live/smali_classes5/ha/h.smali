.class public final Lha/h;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lha/k;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Lha/k;

.field public final synthetic l:Ljava/lang/Object;

.field public final synthetic m:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lha/i;Lkotlin/jvm/internal/l0;Lha/k;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lha/h;->j:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lha/h;->l:Ljava/lang/Object;

    iput-object p2, p0, Lha/h;->m:Ljava/lang/Object;

    iput-object p3, p0, Lha/h;->k:Lha/k;

    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/internal/h0;Lha/k;Ls9/e;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lha/h;->j:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lha/h;->l:Ljava/lang/Object;

    iput-object p2, p0, Lha/h;->k:Lha/k;

    iput-object p3, p0, Lha/h;->m:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Li9/e;)Ljava/lang/Object;
    .locals 8

    .line 1
    iget v0, p0, Lha/h;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    instance-of v0, p2, Lha/b0;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    move-object v0, p2

    .line 11
    check-cast v0, Lha/b0;

    .line 12
    .line 13
    iget v1, v0, Lha/b0;->n:I

    .line 14
    .line 15
    const/high16 v2, -0x80000000

    .line 16
    .line 17
    and-int v3, v1, v2

    .line 18
    .line 19
    if-eqz v3, :cond_0

    .line 20
    .line 21
    sub-int/2addr v1, v2

    .line 22
    iput v1, v0, Lha/b0;->n:I

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    new-instance v0, Lha/b0;

    .line 26
    .line 27
    invoke-direct {v0, p0, p2}, Lha/b0;-><init>(Lha/h;Li9/e;)V

    .line 28
    .line 29
    .line 30
    :goto_0
    iget-object p2, v0, Lha/b0;->l:Ljava/lang/Object;

    .line 31
    .line 32
    sget-object v1, Lj9/a;->j:Lj9/a;

    .line 33
    .line 34
    iget v2, v0, Lha/b0;->n:I

    .line 35
    .line 36
    const/4 v3, 0x3

    .line 37
    const/4 v4, 0x2

    .line 38
    sget-object v5, Ld9/r0;->a:Ld9/r0;

    .line 39
    .line 40
    const/4 v6, 0x1

    .line 41
    if-eqz v2, :cond_5

    .line 42
    .line 43
    if-eq v2, v6, :cond_1

    .line 44
    .line 45
    if-eq v2, v4, :cond_4

    .line 46
    .line 47
    if-ne v2, v3, :cond_3

    .line 48
    .line 49
    :cond_1
    invoke-static {p2}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    :cond_2
    move-object v1, v5

    .line 53
    goto :goto_2

    .line 54
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 55
    .line 56
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 57
    .line 58
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    throw p1

    .line 62
    :cond_4
    iget-object p1, v0, Lha/b0;->k:Ljava/lang/Object;

    .line 63
    .line 64
    iget-object v2, v0, Lha/b0;->j:Lha/h;

    .line 65
    .line 66
    invoke-static {p2}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_5
    invoke-static {p2}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    iget-object p2, p0, Lha/h;->l:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast p2, Lkotlin/jvm/internal/h0;

    .line 76
    .line 77
    iget-boolean p2, p2, Lkotlin/jvm/internal/h0;->j:Z

    .line 78
    .line 79
    if-eqz p2, :cond_6

    .line 80
    .line 81
    iput v6, v0, Lha/b0;->n:I

    .line 82
    .line 83
    iget-object p2, p0, Lha/h;->k:Lha/k;

    .line 84
    .line 85
    invoke-interface {p2, p1, v0}, Lha/k;->emit(Ljava/lang/Object;Li9/e;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    if-ne p1, v1, :cond_2

    .line 90
    .line 91
    goto :goto_2

    .line 92
    :cond_6
    iget-object p2, p0, Lha/h;->m:Ljava/lang/Object;

    .line 93
    .line 94
    check-cast p2, Ls9/e;

    .line 95
    .line 96
    iput-object p0, v0, Lha/b0;->j:Lha/h;

    .line 97
    .line 98
    iput-object p1, v0, Lha/b0;->k:Ljava/lang/Object;

    .line 99
    .line 100
    iput v4, v0, Lha/b0;->n:I

    .line 101
    .line 102
    invoke-interface {p2, p1, v0}, Ls9/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object p2

    .line 106
    if-ne p2, v1, :cond_7

    .line 107
    .line 108
    goto :goto_2

    .line 109
    :cond_7
    move-object v2, p0

    .line 110
    :goto_1
    check-cast p2, Ljava/lang/Boolean;

    .line 111
    .line 112
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 113
    .line 114
    .line 115
    move-result p2

    .line 116
    if-nez p2, :cond_2

    .line 117
    .line 118
    iget-object p2, v2, Lha/h;->l:Ljava/lang/Object;

    .line 119
    .line 120
    check-cast p2, Lkotlin/jvm/internal/h0;

    .line 121
    .line 122
    iput-boolean v6, p2, Lkotlin/jvm/internal/h0;->j:Z

    .line 123
    .line 124
    iget-object p2, v2, Lha/h;->k:Lha/k;

    .line 125
    .line 126
    const/4 v2, 0x0

    .line 127
    iput-object v2, v0, Lha/b0;->j:Lha/h;

    .line 128
    .line 129
    iput-object v2, v0, Lha/b0;->k:Ljava/lang/Object;

    .line 130
    .line 131
    iput v3, v0, Lha/b0;->n:I

    .line 132
    .line 133
    invoke-interface {p2, p1, v0}, Lha/k;->emit(Ljava/lang/Object;Li9/e;)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    if-ne p1, v1, :cond_2

    .line 138
    .line 139
    :goto_2
    return-object v1

    .line 140
    :pswitch_0
    iget-object v0, p0, Lha/h;->m:Ljava/lang/Object;

    .line 141
    .line 142
    check-cast v0, Lkotlin/jvm/internal/l0;

    .line 143
    .line 144
    iget-object v1, p0, Lha/h;->l:Ljava/lang/Object;

    .line 145
    .line 146
    check-cast v1, Lha/i;

    .line 147
    .line 148
    instance-of v2, p2, Lha/g;

    .line 149
    .line 150
    if-eqz v2, :cond_8

    .line 151
    .line 152
    move-object v2, p2

    .line 153
    check-cast v2, Lha/g;

    .line 154
    .line 155
    iget v3, v2, Lha/g;->l:I

    .line 156
    .line 157
    const/high16 v4, -0x80000000

    .line 158
    .line 159
    and-int v5, v3, v4

    .line 160
    .line 161
    if-eqz v5, :cond_8

    .line 162
    .line 163
    sub-int/2addr v3, v4

    .line 164
    iput v3, v2, Lha/g;->l:I

    .line 165
    .line 166
    goto :goto_3

    .line 167
    :cond_8
    new-instance v2, Lha/g;

    .line 168
    .line 169
    invoke-direct {v2, p0, p2}, Lha/g;-><init>(Lha/h;Li9/e;)V

    .line 170
    .line 171
    .line 172
    :goto_3
    iget-object p2, v2, Lha/g;->j:Ljava/lang/Object;

    .line 173
    .line 174
    sget-object v3, Lj9/a;->j:Lj9/a;

    .line 175
    .line 176
    iget v4, v2, Lha/g;->l:I

    .line 177
    .line 178
    sget-object v5, Ld9/r0;->a:Ld9/r0;

    .line 179
    .line 180
    const/4 v6, 0x1

    .line 181
    if-eqz v4, :cond_b

    .line 182
    .line 183
    if-ne v4, v6, :cond_a

    .line 184
    .line 185
    invoke-static {p2}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 186
    .line 187
    .line 188
    :cond_9
    move-object v3, v5

    .line 189
    goto :goto_4

    .line 190
    :cond_a
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 191
    .line 192
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 193
    .line 194
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    throw p1

    .line 198
    :cond_b
    invoke-static {p2}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 199
    .line 200
    .line 201
    iget-object p2, v1, Lha/i;->k:Ls9/c;

    .line 202
    .line 203
    invoke-interface {p2, p1}, Ls9/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object p2

    .line 207
    iget-object v4, v0, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 208
    .line 209
    sget-object v7, Lia/r;->a:Lja/x;

    .line 210
    .line 211
    if-eq v4, v7, :cond_c

    .line 212
    .line 213
    iget-object v1, v1, Lha/i;->l:Ls9/e;

    .line 214
    .line 215
    invoke-interface {v1, v4, p2}, Ls9/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object v1

    .line 219
    check-cast v1, Ljava/lang/Boolean;

    .line 220
    .line 221
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 222
    .line 223
    .line 224
    move-result v1

    .line 225
    if-nez v1, :cond_9

    .line 226
    .line 227
    :cond_c
    iput-object p2, v0, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 228
    .line 229
    iput v6, v2, Lha/g;->l:I

    .line 230
    .line 231
    iget-object p2, p0, Lha/h;->k:Lha/k;

    .line 232
    .line 233
    invoke-interface {p2, p1, v2}, Lha/k;->emit(Ljava/lang/Object;Li9/e;)Ljava/lang/Object;

    .line 234
    .line 235
    .line 236
    move-result-object p1

    .line 237
    if-ne p1, v3, :cond_9

    .line 238
    .line 239
    :goto_4
    return-object v3

    .line 240
    nop

    .line 241
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
