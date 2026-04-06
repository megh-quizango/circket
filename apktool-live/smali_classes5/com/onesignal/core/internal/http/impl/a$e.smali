.class public final Lcom/onesignal/core/internal/http/impl/a$e;
.super Lk9/j;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/onesignal/core/internal/http/impl/a;->makeRequestIODispatcher(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;ILcom/onesignal/core/internal/http/impl/d;Li9/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic $headers:Lcom/onesignal/core/internal/http/impl/d;

.field final synthetic $jsonBody:Lorg/json/JSONObject;

.field final synthetic $method:Ljava/lang/String;

.field final synthetic $retVal:Lkotlin/jvm/internal/l0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/l0;"
        }
    .end annotation
.end field

.field final synthetic $timeout:I

.field final synthetic $url:Ljava/lang/String;

.field I$0:I

.field L$0:Ljava/lang/Object;

.field L$1:Ljava/lang/Object;

.field L$2:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/onesignal/core/internal/http/impl/a;


# direct methods
.method public constructor <init>(Lcom/onesignal/core/internal/http/impl/a;Ljava/lang/String;ILorg/json/JSONObject;Ljava/lang/String;Lcom/onesignal/core/internal/http/impl/d;Lkotlin/jvm/internal/l0;Li9/e;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/onesignal/core/internal/http/impl/a;",
            "Ljava/lang/String;",
            "I",
            "Lorg/json/JSONObject;",
            "Ljava/lang/String;",
            "Lcom/onesignal/core/internal/http/impl/d;",
            "Lkotlin/jvm/internal/l0;",
            "Li9/e<",
            "-",
            "Lcom/onesignal/core/internal/http/impl/a$e;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/onesignal/core/internal/http/impl/a$e;->this$0:Lcom/onesignal/core/internal/http/impl/a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/onesignal/core/internal/http/impl/a$e;->$url:Ljava/lang/String;

    .line 4
    .line 5
    iput p3, p0, Lcom/onesignal/core/internal/http/impl/a$e;->$timeout:I

    .line 6
    .line 7
    iput-object p4, p0, Lcom/onesignal/core/internal/http/impl/a$e;->$jsonBody:Lorg/json/JSONObject;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/onesignal/core/internal/http/impl/a$e;->$method:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/onesignal/core/internal/http/impl/a$e;->$headers:Lcom/onesignal/core/internal/http/impl/d;

    .line 12
    .line 13
    iput-object p7, p0, Lcom/onesignal/core/internal/http/impl/a$e;->$retVal:Lkotlin/jvm/internal/l0;

    .line 14
    .line 15
    const/4 p1, 0x2

    .line 16
    invoke-direct {p0, p1, p8}, Lk9/j;-><init>(ILi9/e;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Li9/e;)Li9/e;
    .locals 9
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
    new-instance v0, Lcom/onesignal/core/internal/http/impl/a$e;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/onesignal/core/internal/http/impl/a$e;->this$0:Lcom/onesignal/core/internal/http/impl/a;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/onesignal/core/internal/http/impl/a$e;->$url:Ljava/lang/String;

    .line 6
    .line 7
    iget v3, p0, Lcom/onesignal/core/internal/http/impl/a$e;->$timeout:I

    .line 8
    .line 9
    iget-object v4, p0, Lcom/onesignal/core/internal/http/impl/a$e;->$jsonBody:Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v5, p0, Lcom/onesignal/core/internal/http/impl/a$e;->$method:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v6, p0, Lcom/onesignal/core/internal/http/impl/a$e;->$headers:Lcom/onesignal/core/internal/http/impl/d;

    .line 14
    .line 15
    iget-object v7, p0, Lcom/onesignal/core/internal/http/impl/a$e;->$retVal:Lkotlin/jvm/internal/l0;

    .line 16
    .line 17
    move-object v8, p2

    .line 18
    invoke-direct/range {v0 .. v8}, Lcom/onesignal/core/internal/http/impl/a$e;-><init>(Lcom/onesignal/core/internal/http/impl/a;Ljava/lang/String;ILorg/json/JSONObject;Ljava/lang/String;Lcom/onesignal/core/internal/http/impl/d;Lkotlin/jvm/internal/l0;Li9/e;)V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method

.method public final invoke(Lea/c0;Li9/e;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lea/c0;",
            "Li9/e<",
            "-",
            "Ld9/r0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/onesignal/core/internal/http/impl/a$e;->create(Ljava/lang/Object;Li9/e;)Li9/e;

    move-result-object p1

    check-cast p1, Lcom/onesignal/core/internal/http/impl/a$e;

    sget-object p2, Ld9/r0;->a:Ld9/r0;

    invoke-virtual {p1, p2}, Lcom/onesignal/core/internal/http/impl/a$e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, Lea/c0;

    check-cast p2, Li9/e;

    invoke-virtual {p0, p1, p2}, Lcom/onesignal/core/internal/http/impl/a$e;->invoke(Lea/c0;Li9/e;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 29

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const-string v0, "OneSignal"

    .line 4
    .line 5
    const-string v2, "HttpClient: Could not send last request, device is offline. Throwable: "

    .line 6
    .line 7
    const-string v3, "HttpClient: "

    .line 8
    .line 9
    const-string v4, "HttpClient: Got Response = Response has etag of "

    .line 10
    .line 11
    const-string v5, "HttpClient: Adding header if-none-match: "

    .line 12
    .line 13
    const-string v6, "onesignal/"

    .line 14
    .line 15
    const-string v7, "onesignal/android/"

    .line 16
    .line 17
    sget-object v8, Lj9/a;->j:Lj9/a;

    .line 18
    .line 19
    iget v9, v1, Lcom/onesignal/core/internal/http/impl/a$e;->label:I

    .line 20
    .line 21
    const/4 v10, 0x0

    .line 22
    const/4 v11, 0x1

    .line 23
    const/4 v12, 0x2

    .line 24
    const/4 v13, 0x0

    .line 25
    if-eqz v9, :cond_1

    .line 26
    .line 27
    if-ne v9, v11, :cond_0

    .line 28
    .line 29
    iget v6, v1, Lcom/onesignal/core/internal/http/impl/a$e;->I$0:I

    .line 30
    .line 31
    iget-object v7, v1, Lcom/onesignal/core/internal/http/impl/a$e;->L$2:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v7, Ljava/lang/String;

    .line 34
    .line 35
    iget-object v8, v1, Lcom/onesignal/core/internal/http/impl/a$e;->L$1:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v8, Ljava/net/HttpURLConnection;

    .line 38
    .line 39
    iget-object v9, v1, Lcom/onesignal/core/internal/http/impl/a$e;->L$0:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast v9, Ljava/net/HttpURLConnection;

    .line 42
    .line 43
    :try_start_0
    invoke-static/range {p1 .. p1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 44
    .line 45
    .line 46
    move-object v14, v9

    .line 47
    move v9, v6

    .line 48
    move-object/from16 v6, p1

    .line 49
    .line 50
    goto/16 :goto_2

    .line 51
    .line 52
    :catchall_0
    move-exception v0

    .line 53
    move-object v15, v0

    .line 54
    move v13, v6

    .line 55
    goto/16 :goto_11

    .line 56
    .line 57
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 58
    .line 59
    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 60
    .line 61
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    throw v0

    .line 65
    :cond_1
    invoke-static/range {p1 .. p1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    sget v9, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 69
    .line 70
    const/16 v14, 0x1a

    .line 71
    .line 72
    if-lt v9, v14, :cond_2

    .line 73
    .line 74
    const/16 v9, 0x2710

    .line 75
    .line 76
    invoke-static {v9}, Landroid/net/TrafficStats;->setThreadStatsTag(I)V

    .line 77
    .line 78
    .line 79
    :cond_2
    const/4 v9, -0x1

    .line 80
    :try_start_1
    iget-object v14, v1, Lcom/onesignal/core/internal/http/impl/a$e;->this$0:Lcom/onesignal/core/internal/http/impl/a;

    .line 81
    .line 82
    invoke-static {v14}, Lcom/onesignal/core/internal/http/impl/a;->access$get_connectionFactory$p(Lcom/onesignal/core/internal/http/impl/a;)Lcom/onesignal/core/internal/http/impl/c;

    .line 83
    .line 84
    .line 85
    move-result-object v14

    .line 86
    iget-object v15, v1, Lcom/onesignal/core/internal/http/impl/a$e;->$url:Ljava/lang/String;

    .line 87
    .line 88
    invoke-interface {v14, v15}, Lcom/onesignal/core/internal/http/impl/c;->newHttpURLConnection(Ljava/lang/String;)Ljava/net/HttpURLConnection;

    .line 89
    .line 90
    .line 91
    move-result-object v14
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_6

    .line 92
    :try_start_2
    invoke-virtual {v14, v10}, Ljava/net/URLConnection;->setUseCaches(Z)V

    .line 93
    .line 94
    .line 95
    iget v15, v1, Lcom/onesignal/core/internal/http/impl/a$e;->$timeout:I

    .line 96
    .line 97
    invoke-virtual {v14, v15}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    .line 98
    .line 99
    .line 100
    iget v15, v1, Lcom/onesignal/core/internal/http/impl/a$e;->$timeout:I

    .line 101
    .line 102
    invoke-virtual {v14, v15}, Ljava/net/URLConnection;->setReadTimeout(I)V

    .line 103
    .line 104
    .line 105
    const-string v15, "SDK-Version"

    .line 106
    .line 107
    new-instance v10, Ljava/lang/StringBuilder;

    .line 108
    .line 109
    invoke-direct {v10, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    sget-object v7, Lcom/onesignal/common/h;->INSTANCE:Lcom/onesignal/common/h;

    .line 113
    .line 114
    invoke-virtual {v7}, Lcom/onesignal/common/h;->getSdkVersion()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v7

    .line 118
    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v7

    .line 125
    invoke-virtual {v14, v15, v7}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    invoke-static {}, Lcom/onesignal/common/i;->getSdkType()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v7

    .line 132
    if-eqz v7, :cond_3

    .line 133
    .line 134
    invoke-static {}, Lcom/onesignal/common/i;->getSdkVersion()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v7

    .line 138
    if-eqz v7, :cond_3

    .line 139
    .line 140
    const-string v7, "SDK-Wrapper"

    .line 141
    .line 142
    new-instance v10, Ljava/lang/StringBuilder;

    .line 143
    .line 144
    invoke-direct {v10, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    invoke-static {}, Lcom/onesignal/common/i;->getSdkType()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v6

    .line 151
    invoke-virtual {v10, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    const/16 v6, 0x2f

    .line 155
    .line 156
    invoke-virtual {v10, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 157
    .line 158
    .line 159
    invoke-static {}, Lcom/onesignal/common/i;->getSdkVersion()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v6

    .line 163
    invoke-virtual {v10, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v6

    .line 170
    invoke-virtual {v14, v7, v6}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    goto :goto_1

    .line 174
    :catchall_1
    move-exception v0

    .line 175
    move-object v15, v0

    .line 176
    move v13, v9

    .line 177
    :goto_0
    move-object v9, v14

    .line 178
    goto/16 :goto_11

    .line 179
    .line 180
    :cond_3
    :goto_1
    const-string v6, "Accept"

    .line 181
    .line 182
    const-string v7, "application/vnd.onesignal.v1+json"

    .line 183
    .line 184
    invoke-virtual {v14, v6, v7}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    iget-object v6, v1, Lcom/onesignal/core/internal/http/impl/a$e;->this$0:Lcom/onesignal/core/internal/http/impl/a;

    .line 188
    .line 189
    invoke-static {v6}, Lcom/onesignal/core/internal/http/impl/a;->access$get_configModelStore$p(Lcom/onesignal/core/internal/http/impl/a;)Lcom/onesignal/core/internal/config/b;

    .line 190
    .line 191
    .line 192
    move-result-object v6

    .line 193
    invoke-virtual {v6}, Lcom/onesignal/common/modeling/m;->getModel()Lcom/onesignal/common/modeling/i;

    .line 194
    .line 195
    .line 196
    move-result-object v6

    .line 197
    check-cast v6, Lcom/onesignal/core/internal/config/a;

    .line 198
    .line 199
    invoke-virtual {v6}, Lcom/onesignal/core/internal/config/a;->getPushSubscriptionId()Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v6

    .line 203
    if-eqz v6, :cond_4

    .line 204
    .line 205
    invoke-interface {v6}, Ljava/lang/CharSequence;->length()I

    .line 206
    .line 207
    .line 208
    move-result v7

    .line 209
    if-lez v7, :cond_4

    .line 210
    .line 211
    const-string v7, "OneSignal-Subscription-Id"

    .line 212
    .line 213
    invoke-virtual {v14, v7, v6}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    :cond_4
    const-string v7, "OneSignal-Install-Id"

    .line 217
    .line 218
    iget-object v6, v1, Lcom/onesignal/core/internal/http/impl/a$e;->this$0:Lcom/onesignal/core/internal/http/impl/a;

    .line 219
    .line 220
    invoke-static {v6}, Lcom/onesignal/core/internal/http/impl/a;->access$get_installIdService$p(Lcom/onesignal/core/internal/http/impl/a;)Lh5/d;

    .line 221
    .line 222
    .line 223
    move-result-object v6

    .line 224
    iput-object v14, v1, Lcom/onesignal/core/internal/http/impl/a$e;->L$0:Ljava/lang/Object;

    .line 225
    .line 226
    iput-object v14, v1, Lcom/onesignal/core/internal/http/impl/a$e;->L$1:Ljava/lang/Object;

    .line 227
    .line 228
    iput-object v7, v1, Lcom/onesignal/core/internal/http/impl/a$e;->L$2:Ljava/lang/Object;

    .line 229
    .line 230
    iput v9, v1, Lcom/onesignal/core/internal/http/impl/a$e;->I$0:I

    .line 231
    .line 232
    iput v11, v1, Lcom/onesignal/core/internal/http/impl/a$e;->label:I

    .line 233
    .line 234
    invoke-interface {v6, v1}, Lh5/d;->getId(Li9/e;)Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object v6

    .line 238
    if-ne v6, v8, :cond_5

    .line 239
    .line 240
    return-object v8

    .line 241
    :cond_5
    move-object v8, v14

    .line 242
    :goto_2
    check-cast v6, Ljava/util/UUID;

    .line 243
    .line 244
    invoke-virtual {v6}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object v6

    .line 248
    invoke-virtual {v8, v7, v6}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 249
    .line 250
    .line 251
    iget-object v6, v1, Lcom/onesignal/core/internal/http/impl/a$e;->$jsonBody:Lorg/json/JSONObject;

    .line 252
    .line 253
    if-eqz v6, :cond_6

    .line 254
    .line 255
    invoke-virtual {v14, v11}, Ljava/net/URLConnection;->setDoInput(Z)V

    .line 256
    .line 257
    .line 258
    :cond_6
    iget-object v6, v1, Lcom/onesignal/core/internal/http/impl/a$e;->$method:Ljava/lang/String;

    .line 259
    .line 260
    if-eqz v6, :cond_7

    .line 261
    .line 262
    const-string v6, "Content-Type"

    .line 263
    .line 264
    const-string v7, "application/json; charset=UTF-8"

    .line 265
    .line 266
    invoke-virtual {v14, v6, v7}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 267
    .line 268
    .line 269
    iget-object v6, v1, Lcom/onesignal/core/internal/http/impl/a$e;->$method:Ljava/lang/String;

    .line 270
    .line 271
    invoke-virtual {v14, v6}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    .line 272
    .line 273
    .line 274
    invoke-virtual {v14, v11}, Ljava/net/URLConnection;->setDoOutput(Z)V

    .line 275
    .line 276
    .line 277
    :cond_7
    iget-object v6, v1, Lcom/onesignal/core/internal/http/impl/a$e;->this$0:Lcom/onesignal/core/internal/http/impl/a;

    .line 278
    .line 279
    invoke-virtual {v14}, Ljava/net/HttpURLConnection;->getRequestMethod()Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    move-result-object v7

    .line 283
    invoke-virtual {v14}, Ljava/net/URLConnection;->getURL()Ljava/net/URL;

    .line 284
    .line 285
    .line 286
    move-result-object v8

    .line 287
    const-string v10, "getURL(...)"

    .line 288
    .line 289
    invoke-static {v8, v10}, Lkotlin/jvm/internal/s;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 290
    .line 291
    .line 292
    iget-object v10, v1, Lcom/onesignal/core/internal/http/impl/a$e;->$jsonBody:Lorg/json/JSONObject;

    .line 293
    .line 294
    invoke-virtual {v14}, Ljava/net/URLConnection;->getRequestProperties()Ljava/util/Map;

    .line 295
    .line 296
    .line 297
    move-result-object v11

    .line 298
    const-string v15, "getRequestProperties(...)"

    .line 299
    .line 300
    invoke-static {v11, v15}, Lkotlin/jvm/internal/s;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 301
    .line 302
    .line 303
    invoke-static {v6, v7, v8, v10, v11}, Lcom/onesignal/core/internal/http/impl/a;->access$logHTTPSent(Lcom/onesignal/core/internal/http/impl/a;Ljava/lang/String;Ljava/net/URL;Lorg/json/JSONObject;Ljava/util/Map;)V

    .line 304
    .line 305
    .line 306
    iget-object v6, v1, Lcom/onesignal/core/internal/http/impl/a$e;->$jsonBody:Lorg/json/JSONObject;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 307
    .line 308
    const-string v7, "UTF-8"

    .line 309
    .line 310
    if-eqz v6, :cond_8

    .line 311
    .line 312
    :try_start_3
    sget-object v8, Lcom/onesignal/common/f;->INSTANCE:Lcom/onesignal/common/f;

    .line 313
    .line 314
    invoke-virtual {v8, v6}, Lcom/onesignal/common/f;->toUnescapedEUIDString(Lorg/json/JSONObject;)Ljava/lang/String;

    .line 315
    .line 316
    .line 317
    move-result-object v6

    .line 318
    invoke-static {v7}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 319
    .line 320
    .line 321
    move-result-object v8

    .line 322
    const-string v10, "forName(...)"

    .line 323
    .line 324
    invoke-static {v8, v10}, Lkotlin/jvm/internal/s;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 325
    .line 326
    .line 327
    invoke-virtual {v6, v8}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 328
    .line 329
    .line 330
    move-result-object v6

    .line 331
    const-string v8, "getBytes(...)"

    .line 332
    .line 333
    invoke-static {v6, v8}, Lkotlin/jvm/internal/s;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 334
    .line 335
    .line 336
    array-length v8, v6

    .line 337
    invoke-virtual {v14, v8}, Ljava/net/HttpURLConnection;->setFixedLengthStreamingMode(I)V

    .line 338
    .line 339
    .line 340
    invoke-virtual {v14}, Ljava/net/URLConnection;->getOutputStream()Ljava/io/OutputStream;

    .line 341
    .line 342
    .line 343
    move-result-object v8

    .line 344
    invoke-virtual {v8, v6}, Ljava/io/OutputStream;->write([B)V

    .line 345
    .line 346
    .line 347
    :cond_8
    iget-object v6, v1, Lcom/onesignal/core/internal/http/impl/a$e;->$headers:Lcom/onesignal/core/internal/http/impl/d;

    .line 348
    .line 349
    if-eqz v6, :cond_9

    .line 350
    .line 351
    invoke-virtual {v6}, Lcom/onesignal/core/internal/http/impl/d;->getCacheKey()Ljava/lang/String;

    .line 352
    .line 353
    .line 354
    move-result-object v6
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 355
    goto :goto_3

    .line 356
    :cond_9
    move-object v6, v13

    .line 357
    :goto_3
    const-string v8, "PREFS_OS_ETAG_PREFIX_"

    .line 358
    .line 359
    if-eqz v6, :cond_a

    .line 360
    .line 361
    :try_start_4
    iget-object v6, v1, Lcom/onesignal/core/internal/http/impl/a$e;->this$0:Lcom/onesignal/core/internal/http/impl/a;

    .line 362
    .line 363
    invoke-static {v6}, Lcom/onesignal/core/internal/http/impl/a;->access$get_prefs$p(Lcom/onesignal/core/internal/http/impl/a;)Lo5/b;

    .line 364
    .line 365
    .line 366
    move-result-object v17

    .line 367
    const-string v18, "OneSignal"

    .line 368
    .line 369
    new-instance v6, Ljava/lang/StringBuilder;

    .line 370
    .line 371
    invoke-direct {v6, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 372
    .line 373
    .line 374
    iget-object v10, v1, Lcom/onesignal/core/internal/http/impl/a$e;->$headers:Lcom/onesignal/core/internal/http/impl/d;

    .line 375
    .line 376
    invoke-virtual {v10}, Lcom/onesignal/core/internal/http/impl/d;->getCacheKey()Ljava/lang/String;

    .line 377
    .line 378
    .line 379
    move-result-object v10

    .line 380
    invoke-virtual {v6, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 381
    .line 382
    .line 383
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 384
    .line 385
    .line 386
    move-result-object v19

    .line 387
    const/16 v21, 0x4

    .line 388
    .line 389
    const/16 v22, 0x0

    .line 390
    .line 391
    const/16 v20, 0x0

    .line 392
    .line 393
    invoke-static/range {v17 .. v22}, Lo5/a;->getString$default(Lo5/b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 394
    .line 395
    .line 396
    move-result-object v6

    .line 397
    if-eqz v6, :cond_a

    .line 398
    .line 399
    const-string v10, "If-None-Match"

    .line 400
    .line 401
    invoke-virtual {v14, v10, v6}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 402
    .line 403
    .line 404
    invoke-virtual {v5, v6}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 405
    .line 406
    .line 407
    move-result-object v5

    .line 408
    invoke-static {v5, v13, v12, v13}, Lcom/onesignal/debug/internal/logging/b;->debug$default(Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)V

    .line 409
    .line 410
    .line 411
    :cond_a
    iget-object v5, v1, Lcom/onesignal/core/internal/http/impl/a$e;->$headers:Lcom/onesignal/core/internal/http/impl/d;

    .line 412
    .line 413
    if-eqz v5, :cond_b

    .line 414
    .line 415
    invoke-virtual {v5}, Lcom/onesignal/core/internal/http/impl/d;->getRywToken()Ljava/lang/String;

    .line 416
    .line 417
    .line 418
    move-result-object v5

    .line 419
    goto :goto_4

    .line 420
    :cond_b
    move-object v5, v13

    .line 421
    :goto_4
    if-eqz v5, :cond_c

    .line 422
    .line 423
    const-string v5, "OneSignal-RYW-Token"

    .line 424
    .line 425
    iget-object v6, v1, Lcom/onesignal/core/internal/http/impl/a$e;->$headers:Lcom/onesignal/core/internal/http/impl/d;

    .line 426
    .line 427
    invoke-virtual {v6}, Lcom/onesignal/core/internal/http/impl/d;->getRywToken()Ljava/lang/String;

    .line 428
    .line 429
    .line 430
    move-result-object v6

    .line 431
    invoke-virtual {v6}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 432
    .line 433
    .line 434
    move-result-object v6

    .line 435
    invoke-virtual {v14, v5, v6}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 436
    .line 437
    .line 438
    :cond_c
    iget-object v5, v1, Lcom/onesignal/core/internal/http/impl/a$e;->$headers:Lcom/onesignal/core/internal/http/impl/d;

    .line 439
    .line 440
    if-eqz v5, :cond_d

    .line 441
    .line 442
    invoke-virtual {v5}, Lcom/onesignal/core/internal/http/impl/d;->getRetryCount()Ljava/lang/Integer;

    .line 443
    .line 444
    .line 445
    move-result-object v5

    .line 446
    goto :goto_5

    .line 447
    :cond_d
    move-object v5, v13

    .line 448
    :goto_5
    if-eqz v5, :cond_e

    .line 449
    .line 450
    const-string v5, "Onesignal-Retry-Count"

    .line 451
    .line 452
    iget-object v6, v1, Lcom/onesignal/core/internal/http/impl/a$e;->$headers:Lcom/onesignal/core/internal/http/impl/d;

    .line 453
    .line 454
    invoke-virtual {v6}, Lcom/onesignal/core/internal/http/impl/d;->getRetryCount()Ljava/lang/Integer;

    .line 455
    .line 456
    .line 457
    move-result-object v6

    .line 458
    invoke-virtual {v6}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    .line 459
    .line 460
    .line 461
    move-result-object v6

    .line 462
    invoke-virtual {v14, v5, v6}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 463
    .line 464
    .line 465
    :cond_e
    iget-object v5, v1, Lcom/onesignal/core/internal/http/impl/a$e;->$headers:Lcom/onesignal/core/internal/http/impl/d;

    .line 466
    .line 467
    if-eqz v5, :cond_f

    .line 468
    .line 469
    invoke-virtual {v5}, Lcom/onesignal/core/internal/http/impl/d;->getSessionDuration()Ljava/lang/Long;

    .line 470
    .line 471
    .line 472
    move-result-object v5

    .line 473
    goto :goto_6

    .line 474
    :cond_f
    move-object v5, v13

    .line 475
    :goto_6
    if-eqz v5, :cond_10

    .line 476
    .line 477
    const-string v5, "OneSignal-Session-Duration"

    .line 478
    .line 479
    iget-object v6, v1, Lcom/onesignal/core/internal/http/impl/a$e;->$headers:Lcom/onesignal/core/internal/http/impl/d;

    .line 480
    .line 481
    invoke-virtual {v6}, Lcom/onesignal/core/internal/http/impl/d;->getSessionDuration()Ljava/lang/Long;

    .line 482
    .line 483
    .line 484
    move-result-object v6

    .line 485
    invoke-virtual {v6}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 486
    .line 487
    .line 488
    move-result-object v6

    .line 489
    invoke-virtual {v14, v5, v6}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 490
    .line 491
    .line 492
    :cond_10
    invoke-virtual {v14}, Ljava/net/HttpURLConnection;->getResponseCode()I

    .line 493
    .line 494
    .line 495
    move-result v6
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 496
    :try_start_5
    iget-object v5, v1, Lcom/onesignal/core/internal/http/impl/a$e;->this$0:Lcom/onesignal/core/internal/http/impl/a;

    .line 497
    .line 498
    invoke-static {v5, v14}, Lcom/onesignal/core/internal/http/impl/a;->access$retryAfterFromResponse(Lcom/onesignal/core/internal/http/impl/a;Ljava/net/HttpURLConnection;)Ljava/lang/Integer;

    .line 499
    .line 500
    .line 501
    move-result-object v19

    .line 502
    iget-object v5, v1, Lcom/onesignal/core/internal/http/impl/a$e;->this$0:Lcom/onesignal/core/internal/http/impl/a;

    .line 503
    .line 504
    invoke-static {v5, v14}, Lcom/onesignal/core/internal/http/impl/a;->access$retryLimitFromResponse(Lcom/onesignal/core/internal/http/impl/a;Ljava/net/HttpURLConnection;)Ljava/lang/Integer;

    .line 505
    .line 506
    .line 507
    move-result-object v20

    .line 508
    iget-object v5, v1, Lcom/onesignal/core/internal/http/impl/a$e;->this$0:Lcom/onesignal/core/internal/http/impl/a;

    .line 509
    .line 510
    invoke-static {v5}, Lcom/onesignal/core/internal/http/impl/a;->access$get_time$p(Lcom/onesignal/core/internal/http/impl/a;)Lq5/a;

    .line 511
    .line 512
    .line 513
    move-result-object v5

    .line 514
    invoke-interface {v5}, Lq5/a;->getCurrentTimeMillis()J

    .line 515
    .line 516
    .line 517
    move-result-wide v9
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    .line 518
    if-eqz v19, :cond_11

    .line 519
    .line 520
    :try_start_6
    invoke-virtual/range {v19 .. v19}, Ljava/lang/Integer;->intValue()I

    .line 521
    .line 522
    .line 523
    move-result v5
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 524
    goto :goto_8

    .line 525
    :catchall_2
    move-exception v0

    .line 526
    :goto_7
    move-object v15, v0

    .line 527
    move v13, v6

    .line 528
    goto/16 :goto_0

    .line 529
    .line 530
    :cond_11
    const/4 v5, 0x0

    .line 531
    :goto_8
    mul-int/lit16 v5, v5, 0x3e8

    .line 532
    .line 533
    int-to-long v12, v5

    .line 534
    add-long/2addr v9, v12

    .line 535
    :try_start_7
    iget-object v5, v1, Lcom/onesignal/core/internal/http/impl/a$e;->this$0:Lcom/onesignal/core/internal/http/impl/a;

    .line 536
    .line 537
    invoke-static {v5}, Lcom/onesignal/core/internal/http/impl/a;->access$getDelayNewRequestsUntil$p(Lcom/onesignal/core/internal/http/impl/a;)J

    .line 538
    .line 539
    .line 540
    move-result-wide v12
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    .line 541
    cmp-long v5, v9, v12

    .line 542
    .line 543
    if-lez v5, :cond_12

    .line 544
    .line 545
    :try_start_8
    iget-object v5, v1, Lcom/onesignal/core/internal/http/impl/a$e;->this$0:Lcom/onesignal/core/internal/http/impl/a;

    .line 546
    .line 547
    invoke-static {v5, v9, v10}, Lcom/onesignal/core/internal/http/impl/a;->access$setDelayNewRequestsUntil$p(Lcom/onesignal/core/internal/http/impl/a;J)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 548
    .line 549
    .line 550
    :cond_12
    const/16 v5, 0x130

    .line 551
    .line 552
    const-string v10, "GET"

    .line 553
    .line 554
    const-string v12, "HttpClient: Got Response = "

    .line 555
    .line 556
    const-string v13, "PREFS_OS_HTTP_CACHE_PREFIX_"

    .line 557
    .line 558
    if-eq v6, v5, :cond_1b

    .line 559
    .line 560
    const-string v5, " - Body: "

    .line 561
    .line 562
    const-string v15, ""

    .line 563
    .line 564
    const-string v11, "\\A"

    .line 565
    .line 566
    const-string v9, " - STATUS: "

    .line 567
    .line 568
    packed-switch v6, :pswitch_data_0

    .line 569
    .line 570
    .line 571
    :try_start_9
    new-instance v0, Ljava/lang/StringBuilder;

    .line 572
    .line 573
    invoke-direct {v0, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 574
    .line 575
    .line 576
    iget-object v4, v1, Lcom/onesignal/core/internal/http/impl/a$e;->$method:Ljava/lang/String;

    .line 577
    .line 578
    if-nez v4, :cond_13

    .line 579
    .line 580
    goto :goto_9

    .line 581
    :cond_13
    move-object v10, v4

    .line 582
    :goto_9
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 583
    .line 584
    .line 585
    const/16 v4, 0x20

    .line 586
    .line 587
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 588
    .line 589
    .line 590
    invoke-virtual {v14}, Ljava/net/URLConnection;->getURL()Ljava/net/URL;

    .line 591
    .line 592
    .line 593
    move-result-object v4

    .line 594
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 595
    .line 596
    .line 597
    const-string v4, " - FAILED STATUS: "

    .line 598
    .line 599
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 600
    .line 601
    .line 602
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 603
    .line 604
    .line 605
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 606
    .line 607
    .line 608
    move-result-object v0

    .line 609
    const/4 v4, 0x2

    .line 610
    const/4 v8, 0x0

    .line 611
    invoke-static {v0, v8, v4, v8}, Lcom/onesignal/debug/internal/logging/b;->debug$default(Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)V

    .line 612
    .line 613
    .line 614
    invoke-virtual {v14}, Ljava/net/HttpURLConnection;->getErrorStream()Ljava/io/InputStream;

    .line 615
    .line 616
    .line 617
    move-result-object v0

    .line 618
    if-nez v0, :cond_14

    .line 619
    .line 620
    invoke-virtual {v14}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    .line 621
    .line 622
    .line 623
    move-result-object v0

    .line 624
    :cond_14
    if-eqz v0, :cond_16

    .line 625
    .line 626
    new-instance v8, Ljava/util/Scanner;

    .line 627
    .line 628
    invoke-direct {v8, v0, v7}, Ljava/util/Scanner;-><init>(Ljava/io/InputStream;Ljava/lang/String;)V

    .line 629
    .line 630
    .line 631
    invoke-virtual {v8, v11}, Ljava/util/Scanner;->useDelimiter(Ljava/lang/String;)Ljava/util/Scanner;

    .line 632
    .line 633
    .line 634
    move-result-object v0

    .line 635
    invoke-virtual {v0}, Ljava/util/Scanner;->hasNext()Z

    .line 636
    .line 637
    .line 638
    move-result v0

    .line 639
    if-eqz v0, :cond_15

    .line 640
    .line 641
    invoke-virtual {v8}, Ljava/util/Scanner;->next()Ljava/lang/String;

    .line 642
    .line 643
    .line 644
    move-result-object v0

    .line 645
    move-object v15, v0

    .line 646
    :cond_15
    invoke-virtual {v8}, Ljava/util/Scanner;->close()V

    .line 647
    .line 648
    .line 649
    new-instance v0, Ljava/lang/StringBuilder;

    .line 650
    .line 651
    invoke-direct {v0, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 652
    .line 653
    .line 654
    iget-object v7, v1, Lcom/onesignal/core/internal/http/impl/a$e;->$method:Ljava/lang/String;

    .line 655
    .line 656
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 657
    .line 658
    .line 659
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 660
    .line 661
    .line 662
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 663
    .line 664
    .line 665
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 666
    .line 667
    .line 668
    invoke-virtual {v0, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 669
    .line 670
    .line 671
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 672
    .line 673
    .line 674
    move-result-object v0

    .line 675
    const/4 v8, 0x0

    .line 676
    const/4 v11, 0x2

    .line 677
    invoke-static {v0, v8, v11, v8}, Lcom/onesignal/debug/internal/logging/b;->warn$default(Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)V

    .line 678
    .line 679
    .line 680
    move-object/from16 v17, v15

    .line 681
    .line 682
    goto :goto_a

    .line 683
    :cond_16
    new-instance v0, Ljava/lang/StringBuilder;

    .line 684
    .line 685
    invoke-direct {v0, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 686
    .line 687
    .line 688
    iget-object v4, v1, Lcom/onesignal/core/internal/http/impl/a$e;->$method:Ljava/lang/String;

    .line 689
    .line 690
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 691
    .line 692
    .line 693
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 694
    .line 695
    .line 696
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 697
    .line 698
    .line 699
    const-string v4, " - No response body!"

    .line 700
    .line 701
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 702
    .line 703
    .line 704
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 705
    .line 706
    .line 707
    move-result-object v0

    .line 708
    const/4 v8, 0x0

    .line 709
    const/4 v11, 0x2

    .line 710
    invoke-static {v0, v8, v11, v8}, Lcom/onesignal/debug/internal/logging/b;->warn$default(Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)V

    .line 711
    .line 712
    .line 713
    const/16 v17, 0x0

    .line 714
    .line 715
    :goto_a
    iget-object v0, v1, Lcom/onesignal/core/internal/http/impl/a$e;->$retVal:Lkotlin/jvm/internal/l0;

    .line 716
    .line 717
    new-instance v15, Li5/a;
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    .line 718
    .line 719
    const/16 v21, 0x4

    .line 720
    .line 721
    const/16 v22, 0x0

    .line 722
    .line 723
    const/16 v18, 0x0

    .line 724
    .line 725
    move/from16 v16, v6

    .line 726
    .line 727
    :try_start_a
    invoke-direct/range {v15 .. v22}, Li5/a;-><init>(ILjava/lang/String;Ljava/lang/Throwable;Ljava/lang/Integer;Ljava/lang/Integer;ILkotlin/jvm/internal/k;)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    .line 728
    .line 729
    .line 730
    :try_start_b
    iput-object v15, v0, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 731
    .line 732
    goto/16 :goto_f

    .line 733
    .line 734
    :catchall_3
    move-exception v0

    .line 735
    move/from16 v6, v16

    .line 736
    .line 737
    goto/16 :goto_7

    .line 738
    .line 739
    :pswitch_0
    move-object/from16 p1, v10

    .line 740
    .line 741
    invoke-virtual {v14}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    .line 742
    .line 743
    .line 744
    move-result-object v10

    .line 745
    move-object/from16 v17, v15

    .line 746
    .line 747
    new-instance v15, Ljava/util/Scanner;

    .line 748
    .line 749
    invoke-direct {v15, v10, v7}, Ljava/util/Scanner;-><init>(Ljava/io/InputStream;Ljava/lang/String;)V

    .line 750
    .line 751
    .line 752
    invoke-virtual {v15, v11}, Ljava/util/Scanner;->useDelimiter(Ljava/lang/String;)Ljava/util/Scanner;

    .line 753
    .line 754
    .line 755
    move-result-object v7

    .line 756
    invoke-virtual {v7}, Ljava/util/Scanner;->hasNext()Z

    .line 757
    .line 758
    .line 759
    move-result v7

    .line 760
    if-eqz v7, :cond_17

    .line 761
    .line 762
    invoke-virtual {v15}, Ljava/util/Scanner;->next()Ljava/lang/String;

    .line 763
    .line 764
    .line 765
    move-result-object v7

    .line 766
    goto :goto_b

    .line 767
    :cond_17
    move-object/from16 v7, v17

    .line 768
    .line 769
    :goto_b
    invoke-virtual {v15}, Ljava/util/Scanner;->close()V

    .line 770
    .line 771
    .line 772
    new-instance v10, Ljava/lang/StringBuilder;

    .line 773
    .line 774
    invoke-direct {v10, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 775
    .line 776
    .line 777
    iget-object v11, v1, Lcom/onesignal/core/internal/http/impl/a$e;->$method:Ljava/lang/String;

    .line 778
    .line 779
    if-nez v11, :cond_18

    .line 780
    .line 781
    move-object/from16 v11, p1

    .line 782
    .line 783
    :cond_18
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 784
    .line 785
    .line 786
    const/16 v11, 0x20

    .line 787
    .line 788
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 789
    .line 790
    .line 791
    invoke-virtual {v14}, Ljava/net/URLConnection;->getURL()Ljava/net/URL;

    .line 792
    .line 793
    .line 794
    move-result-object v11

    .line 795
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 796
    .line 797
    .line 798
    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 799
    .line 800
    .line 801
    invoke-virtual {v10, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 802
    .line 803
    .line 804
    invoke-virtual {v10, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 805
    .line 806
    .line 807
    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 808
    .line 809
    .line 810
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 811
    .line 812
    .line 813
    move-result-object v5

    .line 814
    const/4 v9, 0x0

    .line 815
    const/4 v11, 0x2

    .line 816
    invoke-static {v5, v9, v11, v9}, Lcom/onesignal/debug/internal/logging/b;->debug$default(Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)V

    .line 817
    .line 818
    .line 819
    iget-object v5, v1, Lcom/onesignal/core/internal/http/impl/a$e;->$headers:Lcom/onesignal/core/internal/http/impl/d;

    .line 820
    .line 821
    if-eqz v5, :cond_19

    .line 822
    .line 823
    invoke-virtual {v5}, Lcom/onesignal/core/internal/http/impl/d;->getCacheKey()Ljava/lang/String;

    .line 824
    .line 825
    .line 826
    move-result-object v5

    .line 827
    goto :goto_c

    .line 828
    :cond_19
    const/4 v5, 0x0

    .line 829
    :goto_c
    if-eqz v5, :cond_1a

    .line 830
    .line 831
    const-string v5, "etag"

    .line 832
    .line 833
    invoke-virtual {v14, v5}, Ljava/net/URLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    .line 834
    .line 835
    .line 836
    move-result-object v5

    .line 837
    if-eqz v5, :cond_1a

    .line 838
    .line 839
    new-instance v9, Ljava/lang/StringBuilder;

    .line 840
    .line 841
    invoke-direct {v9, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 842
    .line 843
    .line 844
    invoke-virtual {v9, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 845
    .line 846
    .line 847
    const-string v4, " so caching the response."

    .line 848
    .line 849
    invoke-virtual {v9, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 850
    .line 851
    .line 852
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 853
    .line 854
    .line 855
    move-result-object v4

    .line 856
    const/4 v9, 0x0

    .line 857
    const/4 v11, 0x2

    .line 858
    invoke-static {v4, v9, v11, v9}, Lcom/onesignal/debug/internal/logging/b;->debug$default(Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)V

    .line 859
    .line 860
    .line 861
    iget-object v4, v1, Lcom/onesignal/core/internal/http/impl/a$e;->this$0:Lcom/onesignal/core/internal/http/impl/a;

    .line 862
    .line 863
    invoke-static {v4}, Lcom/onesignal/core/internal/http/impl/a;->access$get_prefs$p(Lcom/onesignal/core/internal/http/impl/a;)Lo5/b;

    .line 864
    .line 865
    .line 866
    move-result-object v4

    .line 867
    new-instance v9, Ljava/lang/StringBuilder;

    .line 868
    .line 869
    invoke-direct {v9, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 870
    .line 871
    .line 872
    iget-object v8, v1, Lcom/onesignal/core/internal/http/impl/a$e;->$headers:Lcom/onesignal/core/internal/http/impl/d;

    .line 873
    .line 874
    invoke-virtual {v8}, Lcom/onesignal/core/internal/http/impl/d;->getCacheKey()Ljava/lang/String;

    .line 875
    .line 876
    .line 877
    move-result-object v8

    .line 878
    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 879
    .line 880
    .line 881
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 882
    .line 883
    .line 884
    move-result-object v8

    .line 885
    invoke-interface {v4, v0, v8, v5}, Lo5/b;->saveString(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 886
    .line 887
    .line 888
    iget-object v4, v1, Lcom/onesignal/core/internal/http/impl/a$e;->this$0:Lcom/onesignal/core/internal/http/impl/a;

    .line 889
    .line 890
    invoke-static {v4}, Lcom/onesignal/core/internal/http/impl/a;->access$get_prefs$p(Lcom/onesignal/core/internal/http/impl/a;)Lo5/b;

    .line 891
    .line 892
    .line 893
    move-result-object v4

    .line 894
    new-instance v5, Ljava/lang/StringBuilder;

    .line 895
    .line 896
    invoke-direct {v5, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 897
    .line 898
    .line 899
    iget-object v8, v1, Lcom/onesignal/core/internal/http/impl/a$e;->$headers:Lcom/onesignal/core/internal/http/impl/d;

    .line 900
    .line 901
    invoke-virtual {v8}, Lcom/onesignal/core/internal/http/impl/d;->getCacheKey()Ljava/lang/String;

    .line 902
    .line 903
    .line 904
    move-result-object v8

    .line 905
    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 906
    .line 907
    .line 908
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 909
    .line 910
    .line 911
    move-result-object v5

    .line 912
    invoke-interface {v4, v0, v5, v7}, Lo5/b;->saveString(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 913
    .line 914
    .line 915
    :cond_1a
    iget-object v0, v1, Lcom/onesignal/core/internal/http/impl/a$e;->$retVal:Lkotlin/jvm/internal/l0;

    .line 916
    .line 917
    new-instance v15, Li5/a;
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_2

    .line 918
    .line 919
    const/16 v21, 0x4

    .line 920
    .line 921
    const/16 v22, 0x0

    .line 922
    .line 923
    const/16 v18, 0x0

    .line 924
    .line 925
    move/from16 v16, v6

    .line 926
    .line 927
    move-object/from16 v17, v7

    .line 928
    .line 929
    :try_start_c
    invoke-direct/range {v15 .. v22}, Li5/a;-><init>(ILjava/lang/String;Ljava/lang/Throwable;Ljava/lang/Integer;Ljava/lang/Integer;ILkotlin/jvm/internal/k;)V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_3

    .line 930
    .line 931
    .line 932
    :try_start_d
    iput-object v15, v0, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_2

    .line 933
    .line 934
    goto :goto_f

    .line 935
    :cond_1b
    move-object/from16 p1, v10

    .line 936
    .line 937
    :try_start_e
    iget-object v0, v1, Lcom/onesignal/core/internal/http/impl/a$e;->this$0:Lcom/onesignal/core/internal/http/impl/a;

    .line 938
    .line 939
    invoke-static {v0}, Lcom/onesignal/core/internal/http/impl/a;->access$get_prefs$p(Lcom/onesignal/core/internal/http/impl/a;)Lo5/b;

    .line 940
    .line 941
    .line 942
    move-result-object v23

    .line 943
    const-string v24, "OneSignal"

    .line 944
    .line 945
    new-instance v0, Ljava/lang/StringBuilder;

    .line 946
    .line 947
    invoke-direct {v0, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 948
    .line 949
    .line 950
    iget-object v4, v1, Lcom/onesignal/core/internal/http/impl/a$e;->$headers:Lcom/onesignal/core/internal/http/impl/d;
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_5

    .line 951
    .line 952
    if-eqz v4, :cond_1c

    .line 953
    .line 954
    :try_start_f
    invoke-virtual {v4}, Lcom/onesignal/core/internal/http/impl/d;->getCacheKey()Ljava/lang/String;

    .line 955
    .line 956
    .line 957
    move-result-object v4
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_2

    .line 958
    goto :goto_d

    .line 959
    :cond_1c
    const/4 v4, 0x0

    .line 960
    :goto_d
    :try_start_10
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 961
    .line 962
    .line 963
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 964
    .line 965
    .line 966
    move-result-object v25

    .line 967
    const/16 v27, 0x4

    .line 968
    .line 969
    const/16 v28, 0x0

    .line 970
    .line 971
    const/16 v26, 0x0

    .line 972
    .line 973
    invoke-static/range {v23 .. v28}, Lo5/a;->getString$default(Lo5/b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 974
    .line 975
    .line 976
    move-result-object v0

    .line 977
    new-instance v4, Ljava/lang/StringBuilder;

    .line 978
    .line 979
    invoke-direct {v4, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 980
    .line 981
    .line 982
    iget-object v5, v1, Lcom/onesignal/core/internal/http/impl/a$e;->$method:Ljava/lang/String;

    .line 983
    .line 984
    if-nez v5, :cond_1d

    .line 985
    .line 986
    move-object/from16 v10, p1

    .line 987
    .line 988
    goto :goto_e

    .line 989
    :cond_1d
    move-object v10, v5

    .line 990
    :goto_e
    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 991
    .line 992
    .line 993
    const/16 v5, 0x20

    .line 994
    .line 995
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 996
    .line 997
    .line 998
    invoke-virtual {v14}, Ljava/net/URLConnection;->getURL()Ljava/net/URL;

    .line 999
    .line 1000
    .line 1001
    move-result-object v5

    .line 1002
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1003
    .line 1004
    .line 1005
    const-string v5, " - Using Cached response due to 304: "

    .line 1006
    .line 1007
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1008
    .line 1009
    .line 1010
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1011
    .line 1012
    .line 1013
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1014
    .line 1015
    .line 1016
    move-result-object v4

    .line 1017
    const/4 v8, 0x0

    .line 1018
    const/4 v11, 0x2

    .line 1019
    invoke-static {v4, v8, v11, v8}, Lcom/onesignal/debug/internal/logging/b;->debug$default(Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)V

    .line 1020
    .line 1021
    .line 1022
    iget-object v4, v1, Lcom/onesignal/core/internal/http/impl/a$e;->$retVal:Lkotlin/jvm/internal/l0;

    .line 1023
    .line 1024
    new-instance v15, Li5/a;
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_5

    .line 1025
    .line 1026
    const/16 v21, 0x4

    .line 1027
    .line 1028
    const/16 v22, 0x0

    .line 1029
    .line 1030
    const/16 v18, 0x0

    .line 1031
    .line 1032
    move-object/from16 v17, v0

    .line 1033
    .line 1034
    move/from16 v16, v6

    .line 1035
    .line 1036
    :try_start_11
    invoke-direct/range {v15 .. v22}, Li5/a;-><init>(ILjava/lang/String;Ljava/lang/Throwable;Ljava/lang/Integer;Ljava/lang/Integer;ILkotlin/jvm/internal/k;)V

    .line 1037
    .line 1038
    .line 1039
    iput-object v15, v4, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_4

    .line 1040
    .line 1041
    :goto_f
    invoke-virtual {v14}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 1042
    .line 1043
    .line 1044
    goto :goto_14

    .line 1045
    :catchall_4
    move-exception v0

    .line 1046
    :goto_10
    move-object v15, v0

    .line 1047
    move-object v9, v14

    .line 1048
    move/from16 v13, v16

    .line 1049
    .line 1050
    goto :goto_11

    .line 1051
    :catchall_5
    move-exception v0

    .line 1052
    move/from16 v16, v6

    .line 1053
    .line 1054
    goto :goto_10

    .line 1055
    :catchall_6
    move-exception v0

    .line 1056
    move-object v15, v0

    .line 1057
    move v13, v9

    .line 1058
    const/4 v9, 0x0

    .line 1059
    :goto_11
    :try_start_12
    instance-of v0, v15, Ljava/net/ConnectException;

    .line 1060
    .line 1061
    if-nez v0, :cond_1f

    .line 1062
    .line 1063
    instance-of v0, v15, Ljava/net/UnknownHostException;

    .line 1064
    .line 1065
    if-eqz v0, :cond_1e

    .line 1066
    .line 1067
    goto :goto_12

    .line 1068
    :cond_1e
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1069
    .line 1070
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1071
    .line 1072
    .line 1073
    iget-object v2, v1, Lcom/onesignal/core/internal/http/impl/a$e;->$method:Ljava/lang/String;

    .line 1074
    .line 1075
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1076
    .line 1077
    .line 1078
    const-string v2, " Error thrown from network stack. "

    .line 1079
    .line 1080
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1081
    .line 1082
    .line 1083
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1084
    .line 1085
    .line 1086
    move-result-object v0

    .line 1087
    invoke-static {v0, v15}, Lcom/onesignal/debug/internal/logging/b;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 1088
    .line 1089
    .line 1090
    goto :goto_13

    .line 1091
    :catchall_7
    move-exception v0

    .line 1092
    goto :goto_15

    .line 1093
    :cond_1f
    :goto_12
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1094
    .line 1095
    .line 1096
    move-result-object v0

    .line 1097
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 1098
    .line 1099
    .line 1100
    move-result-object v0

    .line 1101
    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 1102
    .line 1103
    .line 1104
    move-result-object v0

    .line 1105
    const/4 v8, 0x0

    .line 1106
    const/4 v11, 0x2

    .line 1107
    invoke-static {v0, v8, v11, v8}, Lcom/onesignal/debug/internal/logging/b;->info$default(Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)V

    .line 1108
    .line 1109
    .line 1110
    :goto_13
    iget-object v0, v1, Lcom/onesignal/core/internal/http/impl/a$e;->$retVal:Lkotlin/jvm/internal/l0;

    .line 1111
    .line 1112
    new-instance v12, Li5/a;

    .line 1113
    .line 1114
    const/16 v18, 0x18

    .line 1115
    .line 1116
    const/16 v19, 0x0

    .line 1117
    .line 1118
    const/4 v14, 0x0

    .line 1119
    const/16 v16, 0x0

    .line 1120
    .line 1121
    const/16 v17, 0x0

    .line 1122
    .line 1123
    invoke-direct/range {v12 .. v19}, Li5/a;-><init>(ILjava/lang/String;Ljava/lang/Throwable;Ljava/lang/Integer;Ljava/lang/Integer;ILkotlin/jvm/internal/k;)V

    .line 1124
    .line 1125
    .line 1126
    iput-object v12, v0, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_7

    .line 1127
    .line 1128
    if-eqz v9, :cond_20

    .line 1129
    .line 1130
    invoke-virtual {v9}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 1131
    .line 1132
    .line 1133
    :cond_20
    :goto_14
    sget-object v0, Ld9/r0;->a:Ld9/r0;

    .line 1134
    .line 1135
    return-object v0

    .line 1136
    :goto_15
    if-eqz v9, :cond_21

    .line 1137
    .line 1138
    invoke-virtual {v9}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 1139
    .line 1140
    .line 1141
    :cond_21
    throw v0

    .line 1142
    nop

    .line 1143
    :pswitch_data_0
    .packed-switch 0xc8
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method
