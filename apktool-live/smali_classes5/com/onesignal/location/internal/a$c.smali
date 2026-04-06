.class public final Lcom/onesignal/location/internal/a$c;
.super Lk9/j;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/onesignal/location/internal/a;->requestPermission(Li9/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic $result:Lkotlin/jvm/internal/h0;

.field L$0:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/onesignal/location/internal/a;


# direct methods
.method public constructor <init>(Lcom/onesignal/location/internal/a;Lkotlin/jvm/internal/h0;Li9/e;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/onesignal/location/internal/a;",
            "Lkotlin/jvm/internal/h0;",
            "Li9/e<",
            "-",
            "Lcom/onesignal/location/internal/a$c;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/onesignal/location/internal/a$c;->this$0:Lcom/onesignal/location/internal/a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/onesignal/location/internal/a$c;->$result:Lkotlin/jvm/internal/h0;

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
    new-instance p1, Lcom/onesignal/location/internal/a$c;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/onesignal/location/internal/a$c;->this$0:Lcom/onesignal/location/internal/a;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/onesignal/location/internal/a$c;->$result:Lkotlin/jvm/internal/h0;

    .line 6
    .line 7
    invoke-direct {p1, v0, v1, p2}, Lcom/onesignal/location/internal/a$c;-><init>(Lcom/onesignal/location/internal/a;Lkotlin/jvm/internal/h0;Li9/e;)V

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
            "Ljava/lang/Object;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/onesignal/location/internal/a$c;->create(Ljava/lang/Object;Li9/e;)Li9/e;

    move-result-object p1

    check-cast p1, Lcom/onesignal/location/internal/a$c;

    sget-object p2, Ld9/r0;->a:Ld9/r0;

    invoke-virtual {p1, p2}, Lcom/onesignal/location/internal/a$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, Lea/c0;

    check-cast p2, Li9/e;

    invoke-virtual {p0, p1, p2}, Lcom/onesignal/location/internal/a$c;->invoke(Lea/c0;Li9/e;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    sget-object v0, Lj9/a;->j:Lj9/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/onesignal/location/internal/a$c;->label:I

    .line 4
    .line 5
    const/4 v2, 0x4

    .line 6
    const/4 v3, 0x3

    .line 7
    const/4 v4, 0x2

    .line 8
    const/4 v5, 0x1

    .line 9
    if-eqz v1, :cond_4

    .line 10
    .line 11
    if-eq v1, v5, :cond_3

    .line 12
    .line 13
    if-eq v1, v4, :cond_2

    .line 14
    .line 15
    if-eq v1, v3, :cond_1

    .line 16
    .line 17
    if-ne v1, v2, :cond_0

    .line 18
    .line 19
    invoke-static {p1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    goto/16 :goto_5

    .line 23
    .line 24
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 25
    .line 26
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 27
    .line 28
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw p1

    .line 32
    :cond_1
    iget-object v0, p0, Lcom/onesignal/location/internal/a$c;->L$0:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v0, Lkotlin/jvm/internal/h0;

    .line 35
    .line 36
    invoke-static {p1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto/16 :goto_3

    .line 40
    .line 41
    :cond_2
    iget-object v0, p0, Lcom/onesignal/location/internal/a$c;->L$0:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast v0, Lkotlin/jvm/internal/h0;

    .line 44
    .line 45
    invoke-static {p1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    goto/16 :goto_2

    .line 49
    .line 50
    :cond_3
    invoke-static {p1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    iget-object p1, p0, Lcom/onesignal/location/internal/a$c;->$result:Lkotlin/jvm/internal/h0;

    .line 54
    .line 55
    iput-boolean v5, p1, Lkotlin/jvm/internal/h0;->j:Z

    .line 56
    .line 57
    goto/16 :goto_5

    .line 58
    .line 59
    :cond_4
    invoke-static {p1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    iget-object p1, p0, Lcom/onesignal/location/internal/a$c;->this$0:Lcom/onesignal/location/internal/a;

    .line 63
    .line 64
    invoke-virtual {p1}, Lcom/onesignal/location/internal/a;->isShared()Z

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    const/4 v1, 0x0

    .line 69
    if-nez p1, :cond_5

    .line 70
    .line 71
    const-string p1, "Requesting location permission, but location sharing must also be enabled by setting isShared to true"

    .line 72
    .line 73
    invoke-static {p1, v1, v4, v1}, Lcom/onesignal/debug/internal/logging/b;->warn$default(Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    :cond_5
    sget-object p1, Lcom/onesignal/common/AndroidUtils;->INSTANCE:Lcom/onesignal/common/AndroidUtils;

    .line 77
    .line 78
    iget-object v6, p0, Lcom/onesignal/location/internal/a$c;->this$0:Lcom/onesignal/location/internal/a;

    .line 79
    .line 80
    invoke-static {v6}, Lcom/onesignal/location/internal/a;->access$get_applicationService$p(Lcom/onesignal/location/internal/a;)Lc5/f;

    .line 81
    .line 82
    .line 83
    move-result-object v6

    .line 84
    const-string v7, "android.permission.ACCESS_FINE_LOCATION"

    .line 85
    .line 86
    invoke-virtual {p1, v7, v5, v6}, Lcom/onesignal/common/AndroidUtils;->hasPermission(Ljava/lang/String;ZLc5/f;)Z

    .line 87
    .line 88
    .line 89
    move-result v6

    .line 90
    const/4 v8, 0x0

    .line 91
    const-string v9, "android.permission.ACCESS_COARSE_LOCATION"

    .line 92
    .line 93
    if-nez v6, :cond_6

    .line 94
    .line 95
    iget-object v10, p0, Lcom/onesignal/location/internal/a$c;->this$0:Lcom/onesignal/location/internal/a;

    .line 96
    .line 97
    invoke-static {v10}, Lcom/onesignal/location/internal/a;->access$get_applicationService$p(Lcom/onesignal/location/internal/a;)Lc5/f;

    .line 98
    .line 99
    .line 100
    move-result-object v10

    .line 101
    invoke-virtual {p1, v9, v5, v10}, Lcom/onesignal/common/AndroidUtils;->hasPermission(Ljava/lang/String;ZLc5/f;)Z

    .line 102
    .line 103
    .line 104
    move-result v10

    .line 105
    iget-object v11, p0, Lcom/onesignal/location/internal/a$c;->this$0:Lcom/onesignal/location/internal/a;

    .line 106
    .line 107
    invoke-static {v11}, Lcom/onesignal/location/internal/a;->access$get_capturer$p(Lcom/onesignal/location/internal/a;)Li6/a;

    .line 108
    .line 109
    .line 110
    move-result-object v11

    .line 111
    invoke-interface {v11, v5}, Li6/a;->setLocationCoarse(Z)V

    .line 112
    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_6
    move v10, v8

    .line 116
    :goto_0
    sget v11, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 117
    .line 118
    const/16 v12, 0x1d

    .line 119
    .line 120
    const-string v13, "android.permission.ACCESS_BACKGROUND_LOCATION"

    .line 121
    .line 122
    if-lt v11, v12, :cond_7

    .line 123
    .line 124
    iget-object v8, p0, Lcom/onesignal/location/internal/a$c;->this$0:Lcom/onesignal/location/internal/a;

    .line 125
    .line 126
    invoke-static {v8}, Lcom/onesignal/location/internal/a;->access$get_applicationService$p(Lcom/onesignal/location/internal/a;)Lc5/f;

    .line 127
    .line 128
    .line 129
    move-result-object v8

    .line 130
    invoke-virtual {p1, v13, v5, v8}, Lcom/onesignal/common/AndroidUtils;->hasPermission(Ljava/lang/String;ZLc5/f;)Z

    .line 131
    .line 132
    .line 133
    move-result v8

    .line 134
    :cond_7
    if-nez v6, :cond_e

    .line 135
    .line 136
    filled-new-array {v7, v9, v13}, [Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    invoke-static {v2}, Le9/d0;->i([Ljava/lang/Object;)Ljava/util/List;

    .line 141
    .line 142
    .line 143
    move-result-object v2

    .line 144
    iget-object v3, p0, Lcom/onesignal/location/internal/a$c;->this$0:Lcom/onesignal/location/internal/a;

    .line 145
    .line 146
    invoke-static {v3}, Lcom/onesignal/location/internal/a;->access$get_applicationService$p(Lcom/onesignal/location/internal/a;)Lc5/f;

    .line 147
    .line 148
    .line 149
    move-result-object v3

    .line 150
    invoke-virtual {p1, v2, v3}, Lcom/onesignal/common/AndroidUtils;->filterManifestPermissions(Ljava/util/List;Lc5/f;)Ljava/util/List;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    invoke-interface {p1, v7}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    move-result v2

    .line 158
    if-eqz v2, :cond_8

    .line 159
    .line 160
    move-object v1, v7

    .line 161
    goto :goto_1

    .line 162
    :cond_8
    invoke-interface {p1, v9}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    move-result v2

    .line 166
    if-eqz v2, :cond_a

    .line 167
    .line 168
    if-nez v10, :cond_9

    .line 169
    .line 170
    move-object v1, v9

    .line 171
    goto :goto_1

    .line 172
    :cond_9
    if-lt v11, v12, :cond_b

    .line 173
    .line 174
    invoke-interface {p1, v13}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    move-result p1

    .line 178
    if-eqz p1, :cond_b

    .line 179
    .line 180
    move-object v1, v13

    .line 181
    goto :goto_1

    .line 182
    :cond_a
    const-string p1, "Location permissions not added on AndroidManifest file >= M"

    .line 183
    .line 184
    invoke-static {p1, v1, v4, v1}, Lcom/onesignal/debug/internal/logging/b;->info$default(Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)V

    .line 185
    .line 186
    .line 187
    :cond_b
    :goto_1
    iget-object p1, p0, Lcom/onesignal/location/internal/a$c;->$result:Lkotlin/jvm/internal/h0;

    .line 188
    .line 189
    if-eqz v1, :cond_d

    .line 190
    .line 191
    iget-object v2, p0, Lcom/onesignal/location/internal/a$c;->this$0:Lcom/onesignal/location/internal/a;

    .line 192
    .line 193
    invoke-static {v2}, Lcom/onesignal/location/internal/a;->access$get_locationPermissionController$p(Lcom/onesignal/location/internal/a;)Lcom/onesignal/location/internal/permissions/b;

    .line 194
    .line 195
    .line 196
    move-result-object v2

    .line 197
    iput-object p1, p0, Lcom/onesignal/location/internal/a$c;->L$0:Ljava/lang/Object;

    .line 198
    .line 199
    iput v4, p0, Lcom/onesignal/location/internal/a$c;->label:I

    .line 200
    .line 201
    invoke-virtual {v2, v5, v1, p0}, Lcom/onesignal/location/internal/permissions/b;->prompt(ZLjava/lang/String;Li9/e;)Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object v1

    .line 205
    if-ne v1, v0, :cond_c

    .line 206
    .line 207
    goto :goto_4

    .line 208
    :cond_c
    move-object v0, p1

    .line 209
    move-object p1, v1

    .line 210
    :goto_2
    check-cast p1, Ljava/lang/Boolean;

    .line 211
    .line 212
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 213
    .line 214
    .line 215
    move-result v10

    .line 216
    move-object p1, v0

    .line 217
    :cond_d
    iput-boolean v10, p1, Lkotlin/jvm/internal/h0;->j:Z

    .line 218
    .line 219
    goto :goto_5

    .line 220
    :cond_e
    if-lt v11, v12, :cond_10

    .line 221
    .line 222
    if-nez v8, :cond_10

    .line 223
    .line 224
    iget-object p1, p0, Lcom/onesignal/location/internal/a$c;->$result:Lkotlin/jvm/internal/h0;

    .line 225
    .line 226
    iget-object v1, p0, Lcom/onesignal/location/internal/a$c;->this$0:Lcom/onesignal/location/internal/a;

    .line 227
    .line 228
    iput-object p1, p0, Lcom/onesignal/location/internal/a$c;->L$0:Ljava/lang/Object;

    .line 229
    .line 230
    iput v3, p0, Lcom/onesignal/location/internal/a$c;->label:I

    .line 231
    .line 232
    invoke-static {v1, v5, p0}, Lcom/onesignal/location/internal/a;->access$backgroundLocationPermissionLogic(Lcom/onesignal/location/internal/a;ZLi9/e;)Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object v1

    .line 236
    if-ne v1, v0, :cond_f

    .line 237
    .line 238
    goto :goto_4

    .line 239
    :cond_f
    move-object v0, p1

    .line 240
    move-object p1, v1

    .line 241
    :goto_3
    check-cast p1, Ljava/lang/Boolean;

    .line 242
    .line 243
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 244
    .line 245
    .line 246
    move-result p1

    .line 247
    iput-boolean p1, v0, Lkotlin/jvm/internal/h0;->j:Z

    .line 248
    .line 249
    goto :goto_5

    .line 250
    :cond_10
    iget-object p1, p0, Lcom/onesignal/location/internal/a$c;->$result:Lkotlin/jvm/internal/h0;

    .line 251
    .line 252
    iput-boolean v5, p1, Lkotlin/jvm/internal/h0;->j:Z

    .line 253
    .line 254
    iget-object p1, p0, Lcom/onesignal/location/internal/a$c;->this$0:Lcom/onesignal/location/internal/a;

    .line 255
    .line 256
    iput v2, p0, Lcom/onesignal/location/internal/a$c;->label:I

    .line 257
    .line 258
    invoke-static {p1, p0}, Lcom/onesignal/location/internal/a;->access$startGetLocation(Lcom/onesignal/location/internal/a;Li9/e;)Ljava/lang/Object;

    .line 259
    .line 260
    .line 261
    move-result-object p1

    .line 262
    if-ne p1, v0, :cond_11

    .line 263
    .line 264
    :goto_4
    return-object v0

    .line 265
    :cond_11
    :goto_5
    sget-object p1, Ld9/r0;->a:Ld9/r0;

    .line 266
    .line 267
    return-object p1
.end method
