.class public final Lokhttp3/internal/ws/WebSocketExtensions$Companion;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lokhttp3/internal/ws/WebSocketExtensions;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lokhttp3/internal/ws/WebSocketExtensions$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final parse(Lokhttp3/Headers;)Lokhttp3/internal/ws/WebSocketExtensions;
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const-string v1, "responseHeaders"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Lokhttp3/Headers;->size()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    const/4 v4, 0x0

    .line 13
    const/4 v6, 0x0

    .line 14
    const/4 v7, 0x0

    .line 15
    const/4 v8, 0x0

    .line 16
    const/4 v9, 0x0

    .line 17
    const/4 v10, 0x0

    .line 18
    const/4 v11, 0x0

    .line 19
    :goto_0
    if-ge v4, v1, :cond_14

    .line 20
    .line 21
    invoke-virtual {v0, v4}, Lokhttp3/Headers;->name(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v5

    .line 25
    const-string v12, "Sec-WebSocket-Extensions"

    .line 26
    .line 27
    invoke-static {v5, v12}, Lba/y;->l(Ljava/lang/String;Ljava/lang/String;)Z

    .line 28
    .line 29
    .line 30
    move-result v5

    .line 31
    if-nez v5, :cond_0

    .line 32
    .line 33
    goto/16 :goto_8

    .line 34
    .line 35
    :cond_0
    invoke-virtual {v0, v4}, Lokhttp3/Headers;->value(I)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v12

    .line 39
    const/4 v14, 0x0

    .line 40
    :goto_1
    invoke-virtual {v12}, Ljava/lang/String;->length()I

    .line 41
    .line 42
    .line 43
    move-result v5

    .line 44
    if-ge v14, v5, :cond_13

    .line 45
    .line 46
    const/16 v16, 0x4

    .line 47
    .line 48
    const/16 v17, 0x0

    .line 49
    .line 50
    const/16 v13, 0x2c

    .line 51
    .line 52
    const/4 v15, 0x0

    .line 53
    invoke-static/range {v12 .. v17}, Lokhttp3/internal/_UtilCommonKt;->delimiterOffset$default(Ljava/lang/String;CIIILjava/lang/Object;)I

    .line 54
    .line 55
    .line 56
    move-result v5

    .line 57
    const/16 v13, 0x3b

    .line 58
    .line 59
    invoke-static {v12, v13, v14, v5}, Lokhttp3/internal/_UtilCommonKt;->delimiterOffset(Ljava/lang/String;CII)I

    .line 60
    .line 61
    .line 62
    move-result v15

    .line 63
    invoke-static {v12, v14, v15}, Lokhttp3/internal/_UtilCommonKt;->trimSubstring(Ljava/lang/String;II)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v14

    .line 67
    const/4 v2, 0x1

    .line 68
    add-int/2addr v15, v2

    .line 69
    const-string v3, "permessage-deflate"

    .line 70
    .line 71
    invoke-static {v14, v3}, Lba/y;->l(Ljava/lang/String;Ljava/lang/String;)Z

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    if-eqz v3, :cond_12

    .line 76
    .line 77
    if-eqz v6, :cond_1

    .line 78
    .line 79
    move v11, v2

    .line 80
    :cond_1
    move v14, v15

    .line 81
    :goto_2
    if-ge v14, v5, :cond_11

    .line 82
    .line 83
    invoke-static {v12, v13, v14, v5}, Lokhttp3/internal/_UtilCommonKt;->delimiterOffset(Ljava/lang/String;CII)I

    .line 84
    .line 85
    .line 86
    move-result v3

    .line 87
    const/16 v6, 0x3d

    .line 88
    .line 89
    invoke-static {v12, v6, v14, v3}, Lokhttp3/internal/_UtilCommonKt;->delimiterOffset(Ljava/lang/String;CII)I

    .line 90
    .line 91
    .line 92
    move-result v6

    .line 93
    invoke-static {v12, v14, v6}, Lokhttp3/internal/_UtilCommonKt;->trimSubstring(Ljava/lang/String;II)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v14

    .line 97
    if-ge v6, v3, :cond_2

    .line 98
    .line 99
    add-int/lit8 v6, v6, 0x1

    .line 100
    .line 101
    invoke-static {v12, v6, v3}, Lokhttp3/internal/_UtilCommonKt;->trimSubstring(Ljava/lang/String;II)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v6

    .line 105
    const-string v15, "<this>"

    .line 106
    .line 107
    invoke-static {v6, v15}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 111
    .line 112
    .line 113
    move-result v15

    .line 114
    const/4 v13, 0x2

    .line 115
    if-lt v15, v13, :cond_3

    .line 116
    .line 117
    const-string v13, "\""

    .line 118
    .line 119
    invoke-static {v6, v13}, Lba/a0;->P(Ljava/lang/String;Ljava/lang/CharSequence;)Z

    .line 120
    .line 121
    .line 122
    move-result v15

    .line 123
    if-eqz v15, :cond_3

    .line 124
    .line 125
    invoke-static {v13, v6}, Lba/a0;->v(Ljava/lang/String;Ljava/lang/CharSequence;)Z

    .line 126
    .line 127
    .line 128
    move-result v13

    .line 129
    if-eqz v13, :cond_3

    .line 130
    .line 131
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 132
    .line 133
    .line 134
    move-result v13

    .line 135
    sub-int/2addr v13, v2

    .line 136
    invoke-virtual {v6, v2, v13}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v6

    .line 140
    const-string v13, "substring(...)"

    .line 141
    .line 142
    invoke-static {v6, v13}, Lkotlin/jvm/internal/s;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    goto :goto_3

    .line 146
    :cond_2
    const/4 v6, 0x0

    .line 147
    :cond_3
    :goto_3
    add-int/lit8 v3, v3, 0x1

    .line 148
    .line 149
    const-string v13, "client_max_window_bits"

    .line 150
    .line 151
    invoke-static {v14, v13}, Lba/y;->l(Ljava/lang/String;Ljava/lang/String;)Z

    .line 152
    .line 153
    .line 154
    move-result v13

    .line 155
    if-eqz v13, :cond_8

    .line 156
    .line 157
    if-eqz v7, :cond_4

    .line 158
    .line 159
    move v11, v2

    .line 160
    :cond_4
    if-eqz v6, :cond_5

    .line 161
    .line 162
    invoke-static {v6}, Lba/x;->f(Ljava/lang/String;)Ljava/lang/Integer;

    .line 163
    .line 164
    .line 165
    move-result-object v6

    .line 166
    move-object v7, v6

    .line 167
    goto :goto_4

    .line 168
    :cond_5
    const/4 v7, 0x0

    .line 169
    :goto_4
    if-nez v7, :cond_7

    .line 170
    .line 171
    :cond_6
    :goto_5
    move v11, v2

    .line 172
    :cond_7
    :goto_6
    move v14, v3

    .line 173
    const/16 v13, 0x3b

    .line 174
    .line 175
    goto :goto_2

    .line 176
    :cond_8
    const-string v13, "client_no_context_takeover"

    .line 177
    .line 178
    invoke-static {v14, v13}, Lba/y;->l(Ljava/lang/String;Ljava/lang/String;)Z

    .line 179
    .line 180
    .line 181
    move-result v13

    .line 182
    if-eqz v13, :cond_b

    .line 183
    .line 184
    if-eqz v8, :cond_9

    .line 185
    .line 186
    move v11, v2

    .line 187
    :cond_9
    if-eqz v6, :cond_a

    .line 188
    .line 189
    move v11, v2

    .line 190
    :cond_a
    move v8, v2

    .line 191
    goto :goto_6

    .line 192
    :cond_b
    const-string v13, "server_max_window_bits"

    .line 193
    .line 194
    invoke-static {v14, v13}, Lba/y;->l(Ljava/lang/String;Ljava/lang/String;)Z

    .line 195
    .line 196
    .line 197
    move-result v13

    .line 198
    if-eqz v13, :cond_e

    .line 199
    .line 200
    if-eqz v9, :cond_c

    .line 201
    .line 202
    move v11, v2

    .line 203
    :cond_c
    if-eqz v6, :cond_d

    .line 204
    .line 205
    invoke-static {v6}, Lba/x;->f(Ljava/lang/String;)Ljava/lang/Integer;

    .line 206
    .line 207
    .line 208
    move-result-object v6

    .line 209
    move-object v9, v6

    .line 210
    goto :goto_7

    .line 211
    :cond_d
    const/4 v9, 0x0

    .line 212
    :goto_7
    if-nez v9, :cond_7

    .line 213
    .line 214
    goto :goto_5

    .line 215
    :cond_e
    const-string v13, "server_no_context_takeover"

    .line 216
    .line 217
    invoke-static {v14, v13}, Lba/y;->l(Ljava/lang/String;Ljava/lang/String;)Z

    .line 218
    .line 219
    .line 220
    move-result v13

    .line 221
    if-eqz v13, :cond_6

    .line 222
    .line 223
    if-eqz v10, :cond_f

    .line 224
    .line 225
    move v11, v2

    .line 226
    :cond_f
    if-eqz v6, :cond_10

    .line 227
    .line 228
    move v11, v2

    .line 229
    :cond_10
    move v10, v2

    .line 230
    goto :goto_6

    .line 231
    :cond_11
    move v6, v2

    .line 232
    goto/16 :goto_1

    .line 233
    .line 234
    :cond_12
    move v11, v2

    .line 235
    move v14, v15

    .line 236
    goto/16 :goto_1

    .line 237
    .line 238
    :cond_13
    :goto_8
    add-int/lit8 v4, v4, 0x1

    .line 239
    .line 240
    goto/16 :goto_0

    .line 241
    .line 242
    :cond_14
    new-instance v5, Lokhttp3/internal/ws/WebSocketExtensions;

    .line 243
    .line 244
    invoke-direct/range {v5 .. v11}, Lokhttp3/internal/ws/WebSocketExtensions;-><init>(ZLjava/lang/Integer;ZLjava/lang/Integer;ZZ)V

    .line 245
    .line 246
    .line 247
    return-object v5
.end method
