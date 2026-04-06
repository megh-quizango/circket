.class public final Lcom/onesignal/session/internal/outcomes/impl/l$g;
.super Lk9/j;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/onesignal/session/internal/outcomes/impl/l;->saveOutcomeEvent(Lcom/onesignal/session/internal/outcomes/impl/f;Li9/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic $eventParams:Lcom/onesignal/session/internal/outcomes/impl/f;

.field label:I

.field final synthetic this$0:Lcom/onesignal/session/internal/outcomes/impl/l;


# direct methods
.method public constructor <init>(Lcom/onesignal/session/internal/outcomes/impl/f;Lcom/onesignal/session/internal/outcomes/impl/l;Li9/e;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/onesignal/session/internal/outcomes/impl/f;",
            "Lcom/onesignal/session/internal/outcomes/impl/l;",
            "Li9/e<",
            "-",
            "Lcom/onesignal/session/internal/outcomes/impl/l$g;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/onesignal/session/internal/outcomes/impl/l$g;->$eventParams:Lcom/onesignal/session/internal/outcomes/impl/f;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/onesignal/session/internal/outcomes/impl/l$g;->this$0:Lcom/onesignal/session/internal/outcomes/impl/l;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lk9/j;-><init>(ILi9/e;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Li9/e;)Li9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Li9/e<",
            "*>;)",
            "Li9/e<",
            "Ld9/r0;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p1, Lcom/onesignal/session/internal/outcomes/impl/l$g;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/onesignal/session/internal/outcomes/impl/l$g;->$eventParams:Lcom/onesignal/session/internal/outcomes/impl/f;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/onesignal/session/internal/outcomes/impl/l$g;->this$0:Lcom/onesignal/session/internal/outcomes/impl/l;

    .line 6
    .line 7
    invoke-direct {p1, v0, v1, p2}, Lcom/onesignal/session/internal/outcomes/impl/l$g;-><init>(Lcom/onesignal/session/internal/outcomes/impl/f;Lcom/onesignal/session/internal/outcomes/impl/l;Li9/e;)V

    .line 8
    .line 9
    .line 10
    return-object p1
.end method

.method public final invoke(Lea/c0;Li9/e;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lea/c0;",
            "Li9/e<",
            "-",
            "Landroid/content/ContentValues;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/onesignal/session/internal/outcomes/impl/l$g;->create(Ljava/lang/Object;Li9/e;)Li9/e;

    move-result-object p1

    check-cast p1, Lcom/onesignal/session/internal/outcomes/impl/l$g;

    sget-object p2, Ld9/r0;->a:Ld9/r0;

    invoke-virtual {p1, p2}, Lcom/onesignal/session/internal/outcomes/impl/l$g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, Lea/c0;

    check-cast p2, Li9/e;

    invoke-virtual {p0, p1, p2}, Lcom/onesignal/session/internal/outcomes/impl/l$g;->invoke(Lea/c0;Li9/e;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lj9/a;->j:Lj9/a;

    .line 2
    .line 3
    iget v0, p0, Lcom/onesignal/session/internal/outcomes/impl/l$g;->label:I

    .line 4
    .line 5
    if-nez v0, :cond_4

    .line 6
    .line 7
    invoke-static {p1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    new-instance p1, Lkotlin/jvm/internal/l0;

    .line 11
    .line 12
    invoke-direct {p1}, Lkotlin/jvm/internal/l0;-><init>()V

    .line 13
    .line 14
    .line 15
    new-instance v0, Lorg/json/JSONArray;

    .line 16
    .line 17
    invoke-direct {v0}, Lorg/json/JSONArray;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object v0, p1, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 21
    .line 22
    new-instance v0, Lkotlin/jvm/internal/l0;

    .line 23
    .line 24
    invoke-direct {v0}, Lkotlin/jvm/internal/l0;-><init>()V

    .line 25
    .line 26
    .line 27
    new-instance v1, Lorg/json/JSONArray;

    .line 28
    .line 29
    invoke-direct {v1}, Lorg/json/JSONArray;-><init>()V

    .line 30
    .line 31
    .line 32
    iput-object v1, v0, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 33
    .line 34
    new-instance v1, Lkotlin/jvm/internal/l0;

    .line 35
    .line 36
    invoke-direct {v1}, Lkotlin/jvm/internal/l0;-><init>()V

    .line 37
    .line 38
    .line 39
    sget-object v2, Lm7/d;->UNATTRIBUTED:Lm7/d;

    .line 40
    .line 41
    iput-object v2, v1, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 42
    .line 43
    new-instance v3, Lkotlin/jvm/internal/l0;

    .line 44
    .line 45
    invoke-direct {v3}, Lkotlin/jvm/internal/l0;-><init>()V

    .line 46
    .line 47
    .line 48
    iput-object v2, v3, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 49
    .line 50
    iget-object v2, p0, Lcom/onesignal/session/internal/outcomes/impl/l$g;->$eventParams:Lcom/onesignal/session/internal/outcomes/impl/f;

    .line 51
    .line 52
    invoke-virtual {v2}, Lcom/onesignal/session/internal/outcomes/impl/f;->getOutcomeSource()Lcom/onesignal/session/internal/outcomes/impl/m;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    if-eqz v2, :cond_1

    .line 57
    .line 58
    invoke-virtual {v2}, Lcom/onesignal/session/internal/outcomes/impl/m;->getDirectBody()Lcom/onesignal/session/internal/outcomes/impl/n;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    if-eqz v2, :cond_1

    .line 63
    .line 64
    invoke-virtual {v2}, Lcom/onesignal/session/internal/outcomes/impl/n;->getNotificationIds()Lorg/json/JSONArray;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    if-eqz v4, :cond_0

    .line 69
    .line 70
    invoke-virtual {v4}, Lorg/json/JSONArray;->length()I

    .line 71
    .line 72
    .line 73
    move-result v5

    .line 74
    if-lez v5, :cond_0

    .line 75
    .line 76
    sget-object v5, Lm7/d;->DIRECT:Lm7/d;

    .line 77
    .line 78
    iput-object v5, v1, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 79
    .line 80
    iput-object v4, p1, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 81
    .line 82
    :cond_0
    invoke-virtual {v2}, Lcom/onesignal/session/internal/outcomes/impl/n;->getInAppMessagesIds()Lorg/json/JSONArray;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    if-eqz v2, :cond_1

    .line 87
    .line 88
    invoke-virtual {v2}, Lorg/json/JSONArray;->length()I

    .line 89
    .line 90
    .line 91
    move-result v4

    .line 92
    if-lez v4, :cond_1

    .line 93
    .line 94
    sget-object v4, Lm7/d;->DIRECT:Lm7/d;

    .line 95
    .line 96
    iput-object v4, v3, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 97
    .line 98
    iput-object v2, v0, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 99
    .line 100
    :cond_1
    iget-object v2, p0, Lcom/onesignal/session/internal/outcomes/impl/l$g;->$eventParams:Lcom/onesignal/session/internal/outcomes/impl/f;

    .line 101
    .line 102
    invoke-virtual {v2}, Lcom/onesignal/session/internal/outcomes/impl/f;->getOutcomeSource()Lcom/onesignal/session/internal/outcomes/impl/m;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    if-eqz v2, :cond_3

    .line 107
    .line 108
    invoke-virtual {v2}, Lcom/onesignal/session/internal/outcomes/impl/m;->getIndirectBody()Lcom/onesignal/session/internal/outcomes/impl/n;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    if-eqz v2, :cond_3

    .line 113
    .line 114
    invoke-virtual {v2}, Lcom/onesignal/session/internal/outcomes/impl/n;->getNotificationIds()Lorg/json/JSONArray;

    .line 115
    .line 116
    .line 117
    move-result-object v4

    .line 118
    if-eqz v4, :cond_2

    .line 119
    .line 120
    invoke-virtual {v4}, Lorg/json/JSONArray;->length()I

    .line 121
    .line 122
    .line 123
    move-result v5

    .line 124
    if-lez v5, :cond_2

    .line 125
    .line 126
    sget-object v5, Lm7/d;->INDIRECT:Lm7/d;

    .line 127
    .line 128
    iput-object v5, v1, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 129
    .line 130
    iput-object v4, p1, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 131
    .line 132
    :cond_2
    invoke-virtual {v2}, Lcom/onesignal/session/internal/outcomes/impl/n;->getInAppMessagesIds()Lorg/json/JSONArray;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    if-eqz v2, :cond_3

    .line 137
    .line 138
    invoke-virtual {v2}, Lorg/json/JSONArray;->length()I

    .line 139
    .line 140
    .line 141
    move-result v4

    .line 142
    if-lez v4, :cond_3

    .line 143
    .line 144
    sget-object v4, Lm7/d;->INDIRECT:Lm7/d;

    .line 145
    .line 146
    iput-object v4, v3, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 147
    .line 148
    iput-object v2, v0, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 149
    .line 150
    :cond_3
    new-instance v2, Landroid/content/ContentValues;

    .line 151
    .line 152
    invoke-direct {v2}, Landroid/content/ContentValues;-><init>()V

    .line 153
    .line 154
    .line 155
    iget-object v4, p0, Lcom/onesignal/session/internal/outcomes/impl/l$g;->$eventParams:Lcom/onesignal/session/internal/outcomes/impl/f;

    .line 156
    .line 157
    iget-object p1, p1, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 158
    .line 159
    check-cast p1, Lorg/json/JSONArray;

    .line 160
    .line 161
    invoke-virtual {p1}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    const-string v5, "notification_ids"

    .line 166
    .line 167
    invoke-virtual {v2, v5, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    iget-object p1, v0, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 171
    .line 172
    check-cast p1, Lorg/json/JSONArray;

    .line 173
    .line 174
    invoke-virtual {p1}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object p1

    .line 178
    const-string v0, "iam_ids"

    .line 179
    .line 180
    invoke-virtual {v2, v0, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    iget-object p1, v1, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 184
    .line 185
    check-cast p1, Lm7/d;

    .line 186
    .line 187
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object p1

    .line 191
    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 192
    .line 193
    const-string v1, "ROOT"

    .line 194
    .line 195
    invoke-static {v0, v1}, Lkotlin/jvm/internal/s;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    invoke-virtual {p1, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object p1

    .line 202
    const-string v5, "toLowerCase(...)"

    .line 203
    .line 204
    invoke-static {p1, v5}, Lkotlin/jvm/internal/s;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    const-string v6, "notification_influence_type"

    .line 208
    .line 209
    invoke-virtual {v2, v6, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 210
    .line 211
    .line 212
    iget-object p1, v3, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 213
    .line 214
    check-cast p1, Lm7/d;

    .line 215
    .line 216
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object p1

    .line 220
    invoke-static {v0, v1}, Lkotlin/jvm/internal/s;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {p1, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object p1

    .line 227
    invoke-static {p1, v5}, Lkotlin/jvm/internal/s;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 228
    .line 229
    .line 230
    const-string v0, "iam_influence_type"

    .line 231
    .line 232
    invoke-virtual {v2, v0, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 233
    .line 234
    .line 235
    const-string p1, "name"

    .line 236
    .line 237
    invoke-virtual {v4}, Lcom/onesignal/session/internal/outcomes/impl/f;->getOutcomeId()Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    invoke-virtual {v2, p1, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 242
    .line 243
    .line 244
    invoke-virtual {v4}, Lcom/onesignal/session/internal/outcomes/impl/f;->getWeight()F

    .line 245
    .line 246
    .line 247
    move-result p1

    .line 248
    new-instance v0, Ljava/lang/Float;

    .line 249
    .line 250
    invoke-direct {v0, p1}, Ljava/lang/Float;-><init>(F)V

    .line 251
    .line 252
    .line 253
    const-string p1, "weight"

    .line 254
    .line 255
    invoke-virtual {v2, p1, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Float;)V

    .line 256
    .line 257
    .line 258
    invoke-virtual {v4}, Lcom/onesignal/session/internal/outcomes/impl/f;->getTimestamp()J

    .line 259
    .line 260
    .line 261
    move-result-wide v0

    .line 262
    new-instance p1, Ljava/lang/Long;

    .line 263
    .line 264
    invoke-direct {p1, v0, v1}, Ljava/lang/Long;-><init>(J)V

    .line 265
    .line 266
    .line 267
    const-string v0, "timestamp"

    .line 268
    .line 269
    invoke-virtual {v2, v0, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 270
    .line 271
    .line 272
    invoke-virtual {v4}, Lcom/onesignal/session/internal/outcomes/impl/f;->getSessionTime()J

    .line 273
    .line 274
    .line 275
    move-result-wide v0

    .line 276
    new-instance p1, Ljava/lang/Long;

    .line 277
    .line 278
    invoke-direct {p1, v0, v1}, Ljava/lang/Long;-><init>(J)V

    .line 279
    .line 280
    .line 281
    const-string v0, "session_time"

    .line 282
    .line 283
    invoke-virtual {v2, v0, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 284
    .line 285
    .line 286
    iget-object p1, p0, Lcom/onesignal/session/internal/outcomes/impl/l$g;->this$0:Lcom/onesignal/session/internal/outcomes/impl/l;

    .line 287
    .line 288
    invoke-static {p1}, Lcom/onesignal/session/internal/outcomes/impl/l;->access$get_databaseProvider$p(Lcom/onesignal/session/internal/outcomes/impl/l;)Lf5/d;

    .line 289
    .line 290
    .line 291
    move-result-object p1

    .line 292
    invoke-interface {p1}, Lf5/d;->getOs()Lf5/c;

    .line 293
    .line 294
    .line 295
    move-result-object p1

    .line 296
    const-string v0, "outcome"

    .line 297
    .line 298
    const/4 v1, 0x0

    .line 299
    invoke-interface {p1, v0, v1, v2}, Lf5/c;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)V

    .line 300
    .line 301
    .line 302
    return-object v2

    .line 303
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 304
    .line 305
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 306
    .line 307
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 308
    .line 309
    .line 310
    throw p1
.end method
