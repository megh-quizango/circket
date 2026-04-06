.class public final Lcom/onesignal/user/internal/operations/impl/executors/h;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ll5/d;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/onesignal/user/internal/operations/impl/executors/h$a;
    }
.end annotation


# static fields
.field public static final Companion:Lcom/onesignal/user/internal/operations/impl/executors/h$a;

.field public static final REFRESH_USER:Ljava/lang/String; = "refresh-user"


# instance fields
.field private final _buildUserService:Lt7/a;

.field private final _configModelStore:Lcom/onesignal/core/internal/config/b;

.field private final _identityModelStore:Lv7/b;

.field private final _newRecordState:Ly7/a;

.field private final _propertiesModelStore:Lcom/onesignal/user/internal/properties/b;

.field private final _subscriptionsModelStore:La8/e;

.field private final _userBackend:Ls7/d;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/onesignal/user/internal/operations/impl/executors/h$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/onesignal/user/internal/operations/impl/executors/h$a;-><init>(Lkotlin/jvm/internal/k;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/onesignal/user/internal/operations/impl/executors/h;->Companion:Lcom/onesignal/user/internal/operations/impl/executors/h$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ls7/d;Lv7/b;Lcom/onesignal/user/internal/properties/b;La8/e;Lcom/onesignal/core/internal/config/b;Lt7/a;Ly7/a;)V
    .locals 1

    .line 1
    const-string v0, "_userBackend"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "_identityModelStore"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "_propertiesModelStore"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "_subscriptionsModelStore"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "_configModelStore"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "_buildUserService"

    .line 27
    .line 28
    invoke-static {p6, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v0, "_newRecordState"

    .line 32
    .line 33
    invoke-static {p7, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 37
    .line 38
    .line 39
    iput-object p1, p0, Lcom/onesignal/user/internal/operations/impl/executors/h;->_userBackend:Ls7/d;

    .line 40
    .line 41
    iput-object p2, p0, Lcom/onesignal/user/internal/operations/impl/executors/h;->_identityModelStore:Lv7/b;

    .line 42
    .line 43
    iput-object p3, p0, Lcom/onesignal/user/internal/operations/impl/executors/h;->_propertiesModelStore:Lcom/onesignal/user/internal/properties/b;

    .line 44
    .line 45
    iput-object p4, p0, Lcom/onesignal/user/internal/operations/impl/executors/h;->_subscriptionsModelStore:La8/e;

    .line 46
    .line 47
    iput-object p5, p0, Lcom/onesignal/user/internal/operations/impl/executors/h;->_configModelStore:Lcom/onesignal/core/internal/config/b;

    .line 48
    .line 49
    iput-object p6, p0, Lcom/onesignal/user/internal/operations/impl/executors/h;->_buildUserService:Lt7/a;

    .line 50
    .line 51
    iput-object p7, p0, Lcom/onesignal/user/internal/operations/impl/executors/h;->_newRecordState:Ly7/a;

    .line 52
    .line 53
    return-void
.end method

.method public static final synthetic access$getUser(Lcom/onesignal/user/internal/operations/impl/executors/h;Lw7/h;Li9/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/onesignal/user/internal/operations/impl/executors/h;->getUser(Lw7/h;Li9/e;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final getUser(Lw7/h;Li9/e;)Ljava/lang/Object;
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lw7/h;",
            "Li9/e<",
            "-",
            "Ll5/a;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p2

    .line 4
    .line 5
    const-string v2, "HYDRATE"

    .line 6
    .line 7
    instance-of v3, v0, Lcom/onesignal/user/internal/operations/impl/executors/h$b;

    .line 8
    .line 9
    if-eqz v3, :cond_0

    .line 10
    .line 11
    move-object v3, v0

    .line 12
    check-cast v3, Lcom/onesignal/user/internal/operations/impl/executors/h$b;

    .line 13
    .line 14
    iget v4, v3, Lcom/onesignal/user/internal/operations/impl/executors/h$b;->label:I

    .line 15
    .line 16
    const/high16 v5, -0x80000000

    .line 17
    .line 18
    and-int v6, v4, v5

    .line 19
    .line 20
    if-eqz v6, :cond_0

    .line 21
    .line 22
    sub-int/2addr v4, v5

    .line 23
    iput v4, v3, Lcom/onesignal/user/internal/operations/impl/executors/h$b;->label:I

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    new-instance v3, Lcom/onesignal/user/internal/operations/impl/executors/h$b;

    .line 27
    .line 28
    invoke-direct {v3, v1, v0}, Lcom/onesignal/user/internal/operations/impl/executors/h$b;-><init>(Lcom/onesignal/user/internal/operations/impl/executors/h;Li9/e;)V

    .line 29
    .line 30
    .line 31
    :goto_0
    iget-object v0, v3, Lcom/onesignal/user/internal/operations/impl/executors/h$b;->result:Ljava/lang/Object;

    .line 32
    .line 33
    sget-object v4, Lj9/a;->j:Lj9/a;

    .line 34
    .line 35
    iget v5, v3, Lcom/onesignal/user/internal/operations/impl/executors/h$b;->label:I

    .line 36
    .line 37
    const/4 v6, 0x2

    .line 38
    const/4 v7, 0x1

    .line 39
    if-eqz v5, :cond_2

    .line 40
    .line 41
    if-ne v5, v7, :cond_1

    .line 42
    .line 43
    iget-object v4, v3, Lcom/onesignal/user/internal/operations/impl/executors/h$b;->L$1:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v4, Lw7/h;

    .line 46
    .line 47
    iget-object v3, v3, Lcom/onesignal/user/internal/operations/impl/executors/h$b;->L$0:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast v3, Lcom/onesignal/user/internal/operations/impl/executors/h;

    .line 50
    .line 51
    :try_start_0
    invoke-static {v0}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V
    :try_end_0
    .catch Lx4/a; {:try_start_0 .. :try_end_0} :catch_0

    .line 52
    .line 53
    .line 54
    goto :goto_1

    .line 55
    :catch_0
    move-exception v0

    .line 56
    goto/16 :goto_a

    .line 57
    .line 58
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 59
    .line 60
    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 61
    .line 62
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    throw v0

    .line 66
    :cond_2
    invoke-static {v0}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    :try_start_1
    iget-object v0, v1, Lcom/onesignal/user/internal/operations/impl/executors/h;->_userBackend:Ls7/d;

    .line 70
    .line 71
    invoke-virtual/range {p1 .. p1}, Lw7/h;->getAppId()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v5

    .line 75
    const-string v8, "onesignal_id"

    .line 76
    .line 77
    invoke-virtual/range {p1 .. p1}, Lw7/h;->getOnesignalId()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v9

    .line 81
    iput-object v1, v3, Lcom/onesignal/user/internal/operations/impl/executors/h$b;->L$0:Ljava/lang/Object;
    :try_end_1
    .catch Lx4/a; {:try_start_1 .. :try_end_1} :catch_2

    .line 82
    .line 83
    move-object/from16 v10, p1

    .line 84
    .line 85
    :try_start_2
    iput-object v10, v3, Lcom/onesignal/user/internal/operations/impl/executors/h$b;->L$1:Ljava/lang/Object;

    .line 86
    .line 87
    iput v7, v3, Lcom/onesignal/user/internal/operations/impl/executors/h$b;->label:I

    .line 88
    .line 89
    invoke-interface {v0, v5, v8, v9, v3}, Ls7/d;->getUser(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Li9/e;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v0
    :try_end_2
    .catch Lx4/a; {:try_start_2 .. :try_end_2} :catch_1

    .line 93
    if-ne v0, v4, :cond_3

    .line 94
    .line 95
    return-object v4

    .line 96
    :cond_3
    move-object v3, v1

    .line 97
    move-object v4, v10

    .line 98
    :goto_1
    :try_start_3
    check-cast v0, Ls7/a;

    .line 99
    .line 100
    invoke-virtual {v4}, Lw7/h;->getOnesignalId()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v5

    .line 104
    iget-object v8, v3, Lcom/onesignal/user/internal/operations/impl/executors/h;->_identityModelStore:Lv7/b;

    .line 105
    .line 106
    invoke-virtual {v8}, Lcom/onesignal/common/modeling/m;->getModel()Lcom/onesignal/common/modeling/i;

    .line 107
    .line 108
    .line 109
    move-result-object v8

    .line 110
    check-cast v8, Lv7/a;

    .line 111
    .line 112
    invoke-virtual {v8}, Lv7/a;->getOnesignalId()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v8

    .line 116
    invoke-static {v5, v8}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v5

    .line 120
    if-nez v5, :cond_4

    .line 121
    .line 122
    new-instance v8, Ll5/a;

    .line 123
    .line 124
    sget-object v9, Ll5/b;->SUCCESS:Ll5/b;

    .line 125
    .line 126
    const/16 v13, 0xe

    .line 127
    .line 128
    const/4 v14, 0x0

    .line 129
    const/4 v10, 0x0

    .line 130
    const/4 v11, 0x0

    .line 131
    const/4 v12, 0x0

    .line 132
    invoke-direct/range {v8 .. v14}, Ll5/a;-><init>(Ll5/b;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/k;)V

    .line 133
    .line 134
    .line 135
    return-object v8

    .line 136
    :cond_4
    new-instance v5, Lv7/a;

    .line 137
    .line 138
    invoke-direct {v5}, Lv7/a;-><init>()V

    .line 139
    .line 140
    .line 141
    invoke-virtual {v0}, Ls7/a;->getIdentities()Ljava/util/Map;

    .line 142
    .line 143
    .line 144
    move-result-object v8

    .line 145
    invoke-interface {v8}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 146
    .line 147
    .line 148
    move-result-object v8

    .line 149
    invoke-interface {v8}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 150
    .line 151
    .line 152
    move-result-object v8

    .line 153
    :goto_2
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 154
    .line 155
    .line 156
    move-result v9

    .line 157
    if-eqz v9, :cond_5

    .line 158
    .line 159
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v9

    .line 163
    check-cast v9, Ljava/util/Map$Entry;

    .line 164
    .line 165
    invoke-interface {v9}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v10

    .line 169
    invoke-interface {v9}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v9

    .line 173
    invoke-interface {v5, v10, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    goto :goto_2

    .line 177
    :cond_5
    new-instance v8, Lcom/onesignal/user/internal/properties/a;

    .line 178
    .line 179
    invoke-direct {v8}, Lcom/onesignal/user/internal/properties/a;-><init>()V

    .line 180
    .line 181
    .line 182
    invoke-virtual {v4}, Lw7/h;->getOnesignalId()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v9

    .line 186
    invoke-virtual {v8, v9}, Lcom/onesignal/user/internal/properties/a;->setOnesignalId(Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v0}, Ls7/a;->getProperties()Ls7/f;

    .line 190
    .line 191
    .line 192
    move-result-object v9

    .line 193
    invoke-virtual {v9}, Ls7/f;->getCountry()Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object v9

    .line 197
    if-eqz v9, :cond_6

    .line 198
    .line 199
    invoke-virtual {v0}, Ls7/a;->getProperties()Ls7/f;

    .line 200
    .line 201
    .line 202
    move-result-object v9

    .line 203
    invoke-virtual {v9}, Ls7/f;->getCountry()Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v9

    .line 207
    invoke-virtual {v8, v9}, Lcom/onesignal/user/internal/properties/a;->setCountry(Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    :cond_6
    invoke-virtual {v0}, Ls7/a;->getProperties()Ls7/f;

    .line 211
    .line 212
    .line 213
    move-result-object v9

    .line 214
    invoke-virtual {v9}, Ls7/f;->getLanguage()Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v9

    .line 218
    if-eqz v9, :cond_7

    .line 219
    .line 220
    invoke-virtual {v0}, Ls7/a;->getProperties()Ls7/f;

    .line 221
    .line 222
    .line 223
    move-result-object v9

    .line 224
    invoke-virtual {v9}, Ls7/f;->getLanguage()Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v9

    .line 228
    invoke-virtual {v8, v9}, Lcom/onesignal/user/internal/properties/a;->setLanguage(Ljava/lang/String;)V

    .line 229
    .line 230
    .line 231
    :cond_7
    invoke-virtual {v0}, Ls7/a;->getProperties()Ls7/f;

    .line 232
    .line 233
    .line 234
    move-result-object v9

    .line 235
    invoke-virtual {v9}, Ls7/f;->getTags()Ljava/util/Map;

    .line 236
    .line 237
    .line 238
    move-result-object v9

    .line 239
    if-eqz v9, :cond_9

    .line 240
    .line 241
    invoke-virtual {v0}, Ls7/a;->getProperties()Ls7/f;

    .line 242
    .line 243
    .line 244
    move-result-object v9

    .line 245
    invoke-virtual {v9}, Ls7/f;->getTags()Ljava/util/Map;

    .line 246
    .line 247
    .line 248
    move-result-object v9

    .line 249
    invoke-interface {v9}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 250
    .line 251
    .line 252
    move-result-object v9

    .line 253
    invoke-interface {v9}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 254
    .line 255
    .line 256
    move-result-object v9

    .line 257
    :cond_8
    :goto_3
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 258
    .line 259
    .line 260
    move-result v10

    .line 261
    if-eqz v10, :cond_9

    .line 262
    .line 263
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    move-result-object v10

    .line 267
    check-cast v10, Ljava/util/Map$Entry;

    .line 268
    .line 269
    invoke-interface {v10}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    move-result-object v11

    .line 273
    if-eqz v11, :cond_8

    .line 274
    .line 275
    invoke-virtual {v8}, Lcom/onesignal/user/internal/properties/a;->getTags()Lcom/onesignal/common/modeling/h;

    .line 276
    .line 277
    .line 278
    move-result-object v11

    .line 279
    invoke-interface {v10}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 280
    .line 281
    .line 282
    move-result-object v12

    .line 283
    invoke-interface {v10}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 284
    .line 285
    .line 286
    move-result-object v10

    .line 287
    invoke-static {v10}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    .line 288
    .line 289
    .line 290
    invoke-interface {v11, v12, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    goto :goto_3

    .line 294
    :cond_9
    sget-object v9, Lcom/onesignal/common/k;->INSTANCE:Lcom/onesignal/common/k;

    .line 295
    .line 296
    invoke-virtual {v9}, Lcom/onesignal/common/k;->getTimeZoneId()Ljava/lang/String;

    .line 297
    .line 298
    .line 299
    move-result-object v9

    .line 300
    invoke-virtual {v8, v9}, Lcom/onesignal/user/internal/properties/a;->setTimezone(Ljava/lang/String;)V

    .line 301
    .line 302
    .line 303
    new-instance v9, Ljava/util/ArrayList;

    .line 304
    .line 305
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 306
    .line 307
    .line 308
    invoke-virtual {v0}, Ls7/a;->getSubscriptions()Ljava/util/List;

    .line 309
    .line 310
    .line 311
    move-result-object v0

    .line 312
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 313
    .line 314
    .line 315
    move-result-object v0

    .line 316
    :cond_a
    :goto_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 317
    .line 318
    .line 319
    move-result v10

    .line 320
    if-eqz v10, :cond_15

    .line 321
    .line 322
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 323
    .line 324
    .line 325
    move-result-object v10

    .line 326
    check-cast v10, Ls7/h;

    .line 327
    .line 328
    new-instance v11, La8/d;

    .line 329
    .line 330
    invoke-direct {v11}, La8/d;-><init>()V

    .line 331
    .line 332
    .line 333
    invoke-virtual {v10}, Ls7/h;->getId()Ljava/lang/String;

    .line 334
    .line 335
    .line 336
    move-result-object v12

    .line 337
    invoke-static {v12}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    .line 338
    .line 339
    .line 340
    invoke-virtual {v11, v12}, Lcom/onesignal/common/modeling/i;->setId(Ljava/lang/String;)V

    .line 341
    .line 342
    .line 343
    invoke-virtual {v10}, Ls7/h;->getToken()Ljava/lang/String;

    .line 344
    .line 345
    .line 346
    move-result-object v12
    :try_end_3
    .catch Lx4/a; {:try_start_3 .. :try_end_3} :catch_0

    .line 347
    const-string v13, ""

    .line 348
    .line 349
    if-nez v12, :cond_b

    .line 350
    .line 351
    move-object v12, v13

    .line 352
    :cond_b
    :try_start_4
    invoke-virtual {v11, v12}, La8/d;->setAddress(Ljava/lang/String;)V

    .line 353
    .line 354
    .line 355
    sget-object v12, La8/f;->Companion:La8/f$a;

    .line 356
    .line 357
    invoke-virtual {v10}, Ls7/h;->getNotificationTypes()Ljava/lang/Integer;

    .line 358
    .line 359
    .line 360
    move-result-object v14

    .line 361
    if-eqz v14, :cond_c

    .line 362
    .line 363
    invoke-virtual {v14}, Ljava/lang/Integer;->intValue()I

    .line 364
    .line 365
    .line 366
    move-result v14

    .line 367
    goto :goto_5

    .line 368
    :cond_c
    sget-object v14, La8/f;->SUBSCRIBED:La8/f;

    .line 369
    .line 370
    invoke-virtual {v14}, La8/f;->getValue()I

    .line 371
    .line 372
    .line 373
    move-result v14

    .line 374
    :goto_5
    invoke-virtual {v12, v14}, La8/f$a;->fromInt(I)La8/f;

    .line 375
    .line 376
    .line 377
    move-result-object v12

    .line 378
    if-nez v12, :cond_d

    .line 379
    .line 380
    sget-object v12, La8/f;->SUBSCRIBED:La8/f;

    .line 381
    .line 382
    :cond_d
    invoke-virtual {v11, v12}, La8/d;->setStatus(La8/f;)V

    .line 383
    .line 384
    .line 385
    invoke-virtual {v10}, Ls7/h;->getType()Ls7/j;

    .line 386
    .line 387
    .line 388
    move-result-object v12

    .line 389
    invoke-static {v12}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    .line 390
    .line 391
    .line 392
    sget-object v14, Lcom/onesignal/user/internal/operations/impl/executors/i;->$EnumSwitchMapping$0:[I

    .line 393
    .line 394
    invoke-virtual {v12}, Ljava/lang/Enum;->ordinal()I

    .line 395
    .line 396
    .line 397
    move-result v12

    .line 398
    aget v12, v14, v12

    .line 399
    .line 400
    if-eq v12, v7, :cond_f

    .line 401
    .line 402
    if-eq v12, v6, :cond_e

    .line 403
    .line 404
    sget-object v12, La8/g;->PUSH:La8/g;

    .line 405
    .line 406
    goto :goto_6

    .line 407
    :cond_e
    sget-object v12, La8/g;->SMS:La8/g;

    .line 408
    .line 409
    goto :goto_6

    .line 410
    :cond_f
    sget-object v12, La8/g;->EMAIL:La8/g;

    .line 411
    .line 412
    :goto_6
    invoke-virtual {v11, v12}, La8/d;->setType(La8/g;)V

    .line 413
    .line 414
    .line 415
    invoke-virtual {v11}, La8/d;->getStatus()La8/f;

    .line 416
    .line 417
    .line 418
    move-result-object v12

    .line 419
    sget-object v14, La8/f;->UNSUBSCRIBE:La8/f;

    .line 420
    .line 421
    if-eq v12, v14, :cond_10

    .line 422
    .line 423
    invoke-virtual {v11}, La8/d;->getStatus()La8/f;

    .line 424
    .line 425
    .line 426
    move-result-object v12

    .line 427
    sget-object v14, La8/f;->DISABLED_FROM_REST_API_DEFAULT_REASON:La8/f;

    .line 428
    .line 429
    if-eq v12, v14, :cond_10

    .line 430
    .line 431
    move v12, v7

    .line 432
    goto :goto_7

    .line 433
    :cond_10
    const/4 v12, 0x0

    .line 434
    :goto_7
    invoke-virtual {v11, v12}, La8/d;->setOptedIn(Z)V

    .line 435
    .line 436
    .line 437
    invoke-virtual {v10}, Ls7/h;->getSdk()Ljava/lang/String;

    .line 438
    .line 439
    .line 440
    move-result-object v12

    .line 441
    if-nez v12, :cond_11

    .line 442
    .line 443
    move-object v12, v13

    .line 444
    :cond_11
    invoke-virtual {v11, v12}, La8/d;->setSdk(Ljava/lang/String;)V

    .line 445
    .line 446
    .line 447
    invoke-virtual {v10}, Ls7/h;->getDeviceOS()Ljava/lang/String;

    .line 448
    .line 449
    .line 450
    move-result-object v12

    .line 451
    if-nez v12, :cond_12

    .line 452
    .line 453
    move-object v12, v13

    .line 454
    :cond_12
    invoke-virtual {v11, v12}, La8/d;->setDeviceOS(Ljava/lang/String;)V

    .line 455
    .line 456
    .line 457
    invoke-virtual {v10}, Ls7/h;->getCarrier()Ljava/lang/String;

    .line 458
    .line 459
    .line 460
    move-result-object v12

    .line 461
    if-nez v12, :cond_13

    .line 462
    .line 463
    move-object v12, v13

    .line 464
    :cond_13
    invoke-virtual {v11, v12}, La8/d;->setCarrier(Ljava/lang/String;)V

    .line 465
    .line 466
    .line 467
    invoke-virtual {v10}, Ls7/h;->getAppVersion()Ljava/lang/String;

    .line 468
    .line 469
    .line 470
    move-result-object v10

    .line 471
    if-nez v10, :cond_14

    .line 472
    .line 473
    goto :goto_8

    .line 474
    :cond_14
    move-object v13, v10

    .line 475
    :goto_8
    invoke-virtual {v11, v13}, La8/d;->setAppVersion(Ljava/lang/String;)V

    .line 476
    .line 477
    .line 478
    invoke-virtual {v11}, La8/d;->getType()La8/g;

    .line 479
    .line 480
    .line 481
    move-result-object v10

    .line 482
    sget-object v12, La8/g;->PUSH:La8/g;

    .line 483
    .line 484
    if-eq v10, v12, :cond_a

    .line 485
    .line 486
    invoke-interface {v9, v11}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 487
    .line 488
    .line 489
    goto/16 :goto_4

    .line 490
    .line 491
    :cond_15
    iget-object v0, v3, Lcom/onesignal/user/internal/operations/impl/executors/h;->_configModelStore:Lcom/onesignal/core/internal/config/b;

    .line 492
    .line 493
    invoke-virtual {v0}, Lcom/onesignal/common/modeling/m;->getModel()Lcom/onesignal/common/modeling/i;

    .line 494
    .line 495
    .line 496
    move-result-object v0

    .line 497
    check-cast v0, Lcom/onesignal/core/internal/config/a;

    .line 498
    .line 499
    invoke-virtual {v0}, Lcom/onesignal/core/internal/config/a;->getPushSubscriptionId()Ljava/lang/String;

    .line 500
    .line 501
    .line 502
    move-result-object v0

    .line 503
    if-eqz v0, :cond_16

    .line 504
    .line 505
    iget-object v10, v3, Lcom/onesignal/user/internal/operations/impl/executors/h;->_subscriptionsModelStore:La8/e;

    .line 506
    .line 507
    invoke-virtual {v10, v0}, Lcom/onesignal/common/modeling/k;->get(Ljava/lang/String;)Lcom/onesignal/common/modeling/i;

    .line 508
    .line 509
    .line 510
    move-result-object v0

    .line 511
    check-cast v0, La8/d;

    .line 512
    .line 513
    if-eqz v0, :cond_16

    .line 514
    .line 515
    invoke-interface {v9, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 516
    .line 517
    .line 518
    :cond_16
    iget-object v0, v3, Lcom/onesignal/user/internal/operations/impl/executors/h;->_identityModelStore:Lv7/b;

    .line 519
    .line 520
    invoke-virtual {v0, v5, v2}, Lcom/onesignal/common/modeling/m;->replace(Lcom/onesignal/common/modeling/i;Ljava/lang/String;)V

    .line 521
    .line 522
    .line 523
    iget-object v0, v3, Lcom/onesignal/user/internal/operations/impl/executors/h;->_propertiesModelStore:Lcom/onesignal/user/internal/properties/b;

    .line 524
    .line 525
    invoke-virtual {v0, v8, v2}, Lcom/onesignal/common/modeling/m;->replace(Lcom/onesignal/common/modeling/i;Ljava/lang/String;)V

    .line 526
    .line 527
    .line 528
    iget-object v0, v3, Lcom/onesignal/user/internal/operations/impl/executors/h;->_subscriptionsModelStore:La8/e;

    .line 529
    .line 530
    invoke-virtual {v0, v9, v2}, La8/e;->replaceAll(Ljava/util/List;Ljava/lang/String;)V

    .line 531
    .line 532
    .line 533
    new-instance v10, Ll5/a;

    .line 534
    .line 535
    sget-object v11, Ll5/b;->SUCCESS:Ll5/b;

    .line 536
    .line 537
    const/16 v15, 0xe

    .line 538
    .line 539
    const/16 v16, 0x0

    .line 540
    .line 541
    const/4 v12, 0x0

    .line 542
    const/4 v13, 0x0

    .line 543
    const/4 v14, 0x0

    .line 544
    invoke-direct/range {v10 .. v16}, Ll5/a;-><init>(Ll5/b;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/k;)V
    :try_end_4
    .catch Lx4/a; {:try_start_4 .. :try_end_4} :catch_0

    .line 545
    .line 546
    .line 547
    return-object v10

    .line 548
    :catch_1
    move-exception v0

    .line 549
    :goto_9
    move-object v3, v1

    .line 550
    move-object v4, v10

    .line 551
    goto :goto_a

    .line 552
    :catch_2
    move-exception v0

    .line 553
    move-object/from16 v10, p1

    .line 554
    .line 555
    goto :goto_9

    .line 556
    :goto_a
    sget-object v2, Lcom/onesignal/common/g;->INSTANCE:Lcom/onesignal/common/g;

    .line 557
    .line 558
    invoke-virtual {v0}, Lx4/a;->getStatusCode()I

    .line 559
    .line 560
    .line 561
    move-result v5

    .line 562
    invoke-virtual {v2, v5}, Lcom/onesignal/common/g;->getResponseStatusType(I)Lcom/onesignal/common/g$a;

    .line 563
    .line 564
    .line 565
    move-result-object v2

    .line 566
    sget-object v5, Lcom/onesignal/user/internal/operations/impl/executors/i;->$EnumSwitchMapping$1:[I

    .line 567
    .line 568
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 569
    .line 570
    .line 571
    move-result v2

    .line 572
    aget v2, v5, v2

    .line 573
    .line 574
    if-eq v2, v7, :cond_1b

    .line 575
    .line 576
    if-eq v2, v6, :cond_1a

    .line 577
    .line 578
    const/4 v5, 0x3

    .line 579
    if-eq v2, v5, :cond_17

    .line 580
    .line 581
    new-instance v6, Ll5/a;

    .line 582
    .line 583
    sget-object v7, Ll5/b;->FAIL_NORETRY:Ll5/b;

    .line 584
    .line 585
    const/16 v11, 0xe

    .line 586
    .line 587
    const/4 v12, 0x0

    .line 588
    const/4 v8, 0x0

    .line 589
    const/4 v9, 0x0

    .line 590
    const/4 v10, 0x0

    .line 591
    invoke-direct/range {v6 .. v12}, Ll5/a;-><init>(Ll5/b;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/k;)V

    .line 592
    .line 593
    .line 594
    goto/16 :goto_c

    .line 595
    .line 596
    :cond_17
    invoke-virtual {v0}, Lx4/a;->getStatusCode()I

    .line 597
    .line 598
    .line 599
    move-result v2

    .line 600
    const/16 v5, 0x194

    .line 601
    .line 602
    if-ne v2, v5, :cond_18

    .line 603
    .line 604
    iget-object v2, v3, Lcom/onesignal/user/internal/operations/impl/executors/h;->_newRecordState:Ly7/a;

    .line 605
    .line 606
    invoke-virtual {v4}, Lw7/h;->getOnesignalId()Ljava/lang/String;

    .line 607
    .line 608
    .line 609
    move-result-object v5

    .line 610
    invoke-virtual {v2, v5}, Ly7/a;->isInMissingRetryWindow(Ljava/lang/String;)Z

    .line 611
    .line 612
    .line 613
    move-result v2

    .line 614
    if-eqz v2, :cond_18

    .line 615
    .line 616
    new-instance v5, Ll5/a;

    .line 617
    .line 618
    sget-object v6, Ll5/b;->FAIL_RETRY:Ll5/b;

    .line 619
    .line 620
    invoke-virtual {v0}, Lx4/a;->getRetryAfterSeconds()Ljava/lang/Integer;

    .line 621
    .line 622
    .line 623
    move-result-object v9

    .line 624
    const/4 v10, 0x6

    .line 625
    const/4 v11, 0x0

    .line 626
    const/4 v7, 0x0

    .line 627
    const/4 v8, 0x0

    .line 628
    invoke-direct/range {v5 .. v11}, Ll5/a;-><init>(Ll5/b;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/k;)V

    .line 629
    .line 630
    .line 631
    return-object v5

    .line 632
    :cond_18
    iget-object v2, v3, Lcom/onesignal/user/internal/operations/impl/executors/h;->_buildUserService:Lt7/a;

    .line 633
    .line 634
    invoke-virtual {v4}, Lw7/h;->getAppId()Ljava/lang/String;

    .line 635
    .line 636
    .line 637
    move-result-object v3

    .line 638
    invoke-virtual {v4}, Lw7/h;->getOnesignalId()Ljava/lang/String;

    .line 639
    .line 640
    .line 641
    move-result-object v4

    .line 642
    invoke-interface {v2, v3, v4}, Lt7/a;->getRebuildOperationsIfCurrentUser(Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;

    .line 643
    .line 644
    .line 645
    move-result-object v8

    .line 646
    if-nez v8, :cond_19

    .line 647
    .line 648
    new-instance v9, Ll5/a;

    .line 649
    .line 650
    sget-object v10, Ll5/b;->FAIL_NORETRY:Ll5/b;

    .line 651
    .line 652
    const/16 v14, 0xe

    .line 653
    .line 654
    const/4 v15, 0x0

    .line 655
    const/4 v11, 0x0

    .line 656
    const/4 v12, 0x0

    .line 657
    const/4 v13, 0x0

    .line 658
    invoke-direct/range {v9 .. v15}, Ll5/a;-><init>(Ll5/b;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/k;)V

    .line 659
    .line 660
    .line 661
    goto :goto_b

    .line 662
    :cond_19
    new-instance v5, Ll5/a;

    .line 663
    .line 664
    sget-object v6, Ll5/b;->FAIL_RETRY:Ll5/b;

    .line 665
    .line 666
    invoke-virtual {v0}, Lx4/a;->getRetryAfterSeconds()Ljava/lang/Integer;

    .line 667
    .line 668
    .line 669
    move-result-object v9

    .line 670
    const/4 v10, 0x2

    .line 671
    const/4 v11, 0x0

    .line 672
    const/4 v7, 0x0

    .line 673
    invoke-direct/range {v5 .. v11}, Ll5/a;-><init>(Ll5/b;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/k;)V

    .line 674
    .line 675
    .line 676
    move-object v9, v5

    .line 677
    :goto_b
    return-object v9

    .line 678
    :cond_1a
    new-instance v2, Ll5/a;

    .line 679
    .line 680
    sget-object v3, Ll5/b;->FAIL_UNAUTHORIZED:Ll5/b;

    .line 681
    .line 682
    invoke-virtual {v0}, Lx4/a;->getRetryAfterSeconds()Ljava/lang/Integer;

    .line 683
    .line 684
    .line 685
    move-result-object v6

    .line 686
    const/4 v7, 0x6

    .line 687
    const/4 v8, 0x0

    .line 688
    const/4 v4, 0x0

    .line 689
    const/4 v5, 0x0

    .line 690
    invoke-direct/range {v2 .. v8}, Ll5/a;-><init>(Ll5/b;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/k;)V

    .line 691
    .line 692
    .line 693
    move-object v6, v2

    .line 694
    goto :goto_c

    .line 695
    :cond_1b
    new-instance v3, Ll5/a;

    .line 696
    .line 697
    sget-object v4, Ll5/b;->FAIL_RETRY:Ll5/b;

    .line 698
    .line 699
    invoke-virtual {v0}, Lx4/a;->getRetryAfterSeconds()Ljava/lang/Integer;

    .line 700
    .line 701
    .line 702
    move-result-object v7

    .line 703
    const/4 v8, 0x6

    .line 704
    const/4 v9, 0x0

    .line 705
    const/4 v5, 0x0

    .line 706
    const/4 v6, 0x0

    .line 707
    invoke-direct/range {v3 .. v9}, Ll5/a;-><init>(Ll5/b;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/k;)V

    .line 708
    .line 709
    .line 710
    move-object v6, v3

    .line 711
    :goto_c
    return-object v6
.end method


# virtual methods
.method public execute(Ljava/util/List;Li9/e;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Ll5/g;",
            ">;",
            "Li9/e<",
            "-",
            "Ll5/a;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object v0, Ls5/c;->DEBUG:Ls5/c;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    const-string v2, "RefreshUserOperationExecutor(operation: "

    .line 6
    .line 7
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const/16 v2, 0x29

    .line 14
    .line 15
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-static {v0, v1}, Lcom/onesignal/debug/internal/logging/b;->log(Ls5/c;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_0
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-eqz v1, :cond_2

    .line 43
    .line 44
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    check-cast v1, Ll5/g;

    .line 49
    .line 50
    instance-of v1, v1, Lw7/h;

    .line 51
    .line 52
    if-eqz v1, :cond_1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    new-instance p2, Ljava/lang/Exception;

    .line 56
    .line 57
    new-instance v0, Ljava/lang/StringBuilder;

    .line 58
    .line 59
    const-string v1, "Unrecognized operation(s)! Attempted operations:\n"

    .line 60
    .line 61
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-direct {p2, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    throw p2

    .line 75
    :cond_2
    :goto_1
    invoke-static {p1}, Le9/m0;->B(Ljava/util/List;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    check-cast p1, Ll5/g;

    .line 80
    .line 81
    instance-of v0, p1, Lw7/h;

    .line 82
    .line 83
    if-eqz v0, :cond_3

    .line 84
    .line 85
    check-cast p1, Lw7/h;

    .line 86
    .line 87
    invoke-direct {p0, p1, p2}, Lcom/onesignal/user/internal/operations/impl/executors/h;->getUser(Lw7/h;Li9/e;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    return-object p1

    .line 92
    :cond_3
    new-instance p2, Ljava/lang/Exception;

    .line 93
    .line 94
    new-instance v0, Ljava/lang/StringBuilder;

    .line 95
    .line 96
    const-string v1, "Unrecognized operation: "

    .line 97
    .line 98
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    invoke-direct {p2, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    throw p2
.end method

.method public getOperations()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "refresh-user"

    .line 2
    .line 3
    invoke-static {v0}, Le9/c0;->c(Ljava/lang/Object;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
