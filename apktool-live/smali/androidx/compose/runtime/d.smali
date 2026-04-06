.class public final synthetic Landroidx/compose/runtime/d;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/a;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Ljava/lang/Object;

.field public final synthetic l:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Landroidx/compose/runtime/d;->j:I

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/compose/runtime/d;->k:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Landroidx/compose/runtime/d;->l:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 14

    .line 1
    iget v0, p0, Landroidx/compose/runtime/d;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Landroidx/compose/runtime/d;->k:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lra/p;

    .line 9
    .line 10
    iget-object v1, p0, Landroidx/compose/runtime/d;->l:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Lua/b;

    .line 13
    .line 14
    new-instance v2, Ljava/util/LinkedHashMap;

    .line 15
    .line 16
    invoke-direct {v2}, Ljava/util/LinkedHashMap;-><init>()V

    .line 17
    .line 18
    .line 19
    iget-object v3, v1, Lua/b;->a:Lua/g;

    .line 20
    .line 21
    iget-boolean v3, v3, Lua/g;->m:Z

    .line 22
    .line 23
    const/4 v4, 0x0

    .line 24
    const/4 v5, 0x1

    .line 25
    if-eqz v3, :cond_0

    .line 26
    .line 27
    invoke-interface {v0}, Lra/p;->getKind()Lra/u;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    sget-object v6, Lra/t;->a:Lra/t;

    .line 32
    .line 33
    invoke-static {v3, v6}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-eqz v3, :cond_0

    .line 38
    .line 39
    move v3, v5

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    move v3, v4

    .line 42
    :goto_0
    invoke-static {v0, v1}, Lva/s;->d(Lra/p;Lua/b;)V

    .line 43
    .line 44
    .line 45
    invoke-interface {v0}, Lra/p;->d()I

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    move v6, v4

    .line 50
    :goto_1
    if-ge v6, v1, :cond_8

    .line 51
    .line 52
    invoke-interface {v0, v6}, Lra/p;->f(I)Ljava/util/List;

    .line 53
    .line 54
    .line 55
    move-result-object v7

    .line 56
    new-instance v8, Ljava/util/ArrayList;

    .line 57
    .line 58
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 59
    .line 60
    .line 61
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 62
    .line 63
    .line 64
    move-result-object v7

    .line 65
    :cond_1
    :goto_2
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 66
    .line 67
    .line 68
    move-result v9

    .line 69
    if-eqz v9, :cond_2

    .line 70
    .line 71
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v9

    .line 75
    instance-of v10, v9, Lua/p;

    .line 76
    .line 77
    if-eqz v10, :cond_1

    .line 78
    .line 79
    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_2
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 84
    .line 85
    .line 86
    move-result v7

    .line 87
    const/4 v9, 0x0

    .line 88
    if-ne v7, v5, :cond_3

    .line 89
    .line 90
    invoke-virtual {v8, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v7

    .line 94
    goto :goto_3

    .line 95
    :cond_3
    move-object v7, v9

    .line 96
    :goto_3
    check-cast v7, Lua/p;

    .line 97
    .line 98
    const-string v8, "toLowerCase(...)"

    .line 99
    .line 100
    if-eqz v7, :cond_5

    .line 101
    .line 102
    invoke-interface {v7}, Lua/p;->names()[Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v7

    .line 106
    if-eqz v7, :cond_5

    .line 107
    .line 108
    array-length v10, v7

    .line 109
    move v11, v4

    .line 110
    :goto_4
    if-ge v11, v10, :cond_5

    .line 111
    .line 112
    aget-object v12, v7, v11

    .line 113
    .line 114
    if-eqz v3, :cond_4

    .line 115
    .line 116
    sget-object v13, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 117
    .line 118
    invoke-virtual {v12, v13}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v12

    .line 122
    invoke-static {v12, v8}, Lkotlin/jvm/internal/s;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    :cond_4
    invoke-static {v2, v0, v12, v6}, Lva/s;->a(Ljava/util/LinkedHashMap;Lra/p;Ljava/lang/String;I)V

    .line 126
    .line 127
    .line 128
    add-int/lit8 v11, v11, 0x1

    .line 129
    .line 130
    goto :goto_4

    .line 131
    :cond_5
    if-eqz v3, :cond_6

    .line 132
    .line 133
    invoke-interface {v0, v6}, Lra/p;->e(I)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v7

    .line 137
    sget-object v9, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 138
    .line 139
    invoke-virtual {v7, v9}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v9

    .line 143
    invoke-static {v9, v8}, Lkotlin/jvm/internal/s;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    :cond_6
    if-eqz v9, :cond_7

    .line 147
    .line 148
    invoke-static {v2, v0, v9, v6}, Lva/s;->a(Ljava/util/LinkedHashMap;Lra/p;Ljava/lang/String;I)V

    .line 149
    .line 150
    .line 151
    :cond_7
    add-int/lit8 v6, v6, 0x1

    .line 152
    .line 153
    goto :goto_1

    .line 154
    :cond_8
    invoke-interface {v2}, Ljava/util/Map;->isEmpty()Z

    .line 155
    .line 156
    .line 157
    move-result v0

    .line 158
    if-eqz v0, :cond_9

    .line 159
    .line 160
    sget-object v2, Le9/q0;->j:Le9/q0;

    .line 161
    .line 162
    :cond_9
    return-object v2

    .line 163
    :pswitch_0
    iget-object v0, p0, Landroidx/compose/runtime/d;->k:Ljava/lang/Object;

    .line 164
    .line 165
    check-cast v0, Ljava/lang/String;

    .line 166
    .line 167
    iget-object v1, p0, Landroidx/compose/runtime/d;->l:Ljava/lang/Object;

    .line 168
    .line 169
    check-cast v1, Lta/s0;

    .line 170
    .line 171
    sget-object v2, Lra/y;->a:Lra/y;

    .line 172
    .line 173
    const/4 v3, 0x0

    .line 174
    new-array v3, v3, [Lra/p;

    .line 175
    .line 176
    new-instance v4, Laa/o;

    .line 177
    .line 178
    const/16 v5, 0xd

    .line 179
    .line 180
    invoke-direct {v4, v1, v5}, Laa/o;-><init>(Ljava/lang/Object;I)V

    .line 181
    .line 182
    .line 183
    invoke-static {v0, v2, v3, v4}, Lpa/e;->e(Ljava/lang/String;Lra/u;[Lra/p;Ls9/c;)Lra/q;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    return-object v0

    .line 188
    :pswitch_1
    iget-object v0, p0, Landroidx/compose/runtime/d;->k:Ljava/lang/Object;

    .line 189
    .line 190
    check-cast v0, Ljava/lang/String;

    .line 191
    .line 192
    iget-object v1, p0, Landroidx/compose/runtime/d;->l:Ljava/lang/Object;

    .line 193
    .line 194
    check-cast v1, Lpa/g;

    .line 195
    .line 196
    sget-object v2, Lra/d;->a:Lra/d;

    .line 197
    .line 198
    const/4 v3, 0x0

    .line 199
    new-array v3, v3, [Lra/p;

    .line 200
    .line 201
    new-instance v4, Lpa/f;

    .line 202
    .line 203
    const/4 v5, 0x0

    .line 204
    invoke-direct {v4, v1, v5}, Lpa/f;-><init>(Lpa/g;I)V

    .line 205
    .line 206
    .line 207
    invoke-static {v0, v2, v3, v4}, Lpa/e;->e(Ljava/lang/String;Lra/u;[Lra/p;Ls9/c;)Lra/q;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    return-object v0

    .line 212
    :pswitch_2
    iget-object v0, p0, Landroidx/compose/runtime/d;->k:Ljava/lang/Object;

    .line 213
    .line 214
    check-cast v0, Lokhttp3/internal/http2/Http2Connection;

    .line 215
    .line 216
    iget-object v1, p0, Landroidx/compose/runtime/d;->l:Ljava/lang/Object;

    .line 217
    .line 218
    check-cast v1, Lkotlin/jvm/internal/l0;

    .line 219
    .line 220
    invoke-static {v0, v1}, Lokhttp3/internal/http2/Http2Connection$ReaderRunnable;->a(Lokhttp3/internal/http2/Http2Connection;Lkotlin/jvm/internal/l0;)Ld9/r0;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    return-object v0

    .line 225
    :pswitch_3
    iget-object v0, p0, Landroidx/compose/runtime/d;->k:Ljava/lang/Object;

    .line 226
    .line 227
    check-cast v0, Lokhttp3/internal/http2/Http2Connection;

    .line 228
    .line 229
    iget-object v1, p0, Landroidx/compose/runtime/d;->l:Ljava/lang/Object;

    .line 230
    .line 231
    check-cast v1, Lokhttp3/internal/http2/Http2Stream;

    .line 232
    .line 233
    invoke-static {v0, v1}, Lokhttp3/internal/http2/Http2Connection$ReaderRunnable;->c(Lokhttp3/internal/http2/Http2Connection;Lokhttp3/internal/http2/Http2Stream;)Ld9/r0;

    .line 234
    .line 235
    .line 236
    move-result-object v0

    .line 237
    return-object v0

    .line 238
    :pswitch_4
    iget-object v0, p0, Landroidx/compose/runtime/d;->k:Ljava/lang/Object;

    .line 239
    .line 240
    check-cast v0, Landroidx/compose/runtime/tooling/CompositionErrorContextImpl;

    .line 241
    .line 242
    iget-object v1, p0, Landroidx/compose/runtime/d;->l:Ljava/lang/Object;

    .line 243
    .line 244
    invoke-static {v0, v1}, Landroidx/compose/runtime/tooling/CompositionErrorContextImpl;->e(Landroidx/compose/runtime/tooling/CompositionErrorContextImpl;Ljava/lang/Object;)Ljava/util/List;

    .line 245
    .line 246
    .line 247
    move-result-object v0

    .line 248
    return-object v0

    .line 249
    :pswitch_5
    iget-object v0, p0, Landroidx/compose/runtime/d;->k:Ljava/lang/Object;

    .line 250
    .line 251
    check-cast v0, Landroidx/collection/MutableScatterSet;

    .line 252
    .line 253
    iget-object v1, p0, Landroidx/compose/runtime/d;->l:Ljava/lang/Object;

    .line 254
    .line 255
    check-cast v1, Landroidx/compose/runtime/ControlledComposition;

    .line 256
    .line 257
    invoke-static {v0, v1}, Landroidx/compose/runtime/Recomposer;->d(Landroidx/collection/MutableScatterSet;Landroidx/compose/runtime/ControlledComposition;)Ld9/r0;

    .line 258
    .line 259
    .line 260
    move-result-object v0

    .line 261
    return-object v0

    .line 262
    :pswitch_6
    iget-object v0, p0, Landroidx/compose/runtime/d;->k:Ljava/lang/Object;

    .line 263
    .line 264
    check-cast v0, Landroidx/compose/runtime/ComposerImpl;

    .line 265
    .line 266
    iget-object v1, p0, Landroidx/compose/runtime/d;->l:Ljava/lang/Object;

    .line 267
    .line 268
    check-cast v1, Landroidx/compose/runtime/MovableContentStateReference;

    .line 269
    .line 270
    invoke-static {v0, v1}, Landroidx/compose/runtime/ComposerImpl;->a(Landroidx/compose/runtime/ComposerImpl;Landroidx/compose/runtime/MovableContentStateReference;)Ld9/r0;

    .line 271
    .line 272
    .line 273
    move-result-object v0

    .line 274
    return-object v0

    .line 275
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
