.class public final Lcom/onesignal/notifications/internal/limiting/impl/a;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Le7/b;


# instance fields
.field private final _applicationService:Lc5/f;

.field private final _dataController:La7/d;

.field private final _notificationSummaryManager:Lk7/a;


# direct methods
.method public constructor <init>(La7/d;Lc5/f;Lk7/a;)V
    .locals 1

    .line 1
    const-string v0, "_dataController"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "_applicationService"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "_notificationSummaryManager"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lcom/onesignal/notifications/internal/limiting/impl/a;->_dataController:La7/d;

    .line 20
    .line 21
    iput-object p2, p0, Lcom/onesignal/notifications/internal/limiting/impl/a;->_applicationService:Lc5/f;

    .line 22
    .line 23
    iput-object p3, p0, Lcom/onesignal/notifications/internal/limiting/impl/a;->_notificationSummaryManager:Lk7/a;

    .line 24
    .line 25
    return-void
.end method

.method public static final synthetic access$clearOldestOverLimitStandard(Lcom/onesignal/notifications/internal/limiting/impl/a;ILi9/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/onesignal/notifications/internal/limiting/impl/a;->clearOldestOverLimitStandard(ILi9/e;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final clearOldestOverLimitStandard(ILi9/e;)Ljava/lang/Object;
    .locals 13
    .annotation build Landroidx/annotation/RequiresApi;
        api = 0x17
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Li9/e<",
            "-",
            "Ld9/r0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/onesignal/notifications/internal/limiting/impl/a$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/onesignal/notifications/internal/limiting/impl/a$b;

    .line 7
    .line 8
    iget v1, v0, Lcom/onesignal/notifications/internal/limiting/impl/a$b;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/onesignal/notifications/internal/limiting/impl/a$b;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/onesignal/notifications/internal/limiting/impl/a$b;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/onesignal/notifications/internal/limiting/impl/a$b;-><init>(Lcom/onesignal/notifications/internal/limiting/impl/a;Li9/e;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/onesignal/notifications/internal/limiting/impl/a$b;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lj9/a;->j:Lj9/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/onesignal/notifications/internal/limiting/impl/a$b;->label:I

    .line 30
    .line 31
    sget-object v3, Ld9/r0;->a:Ld9/r0;

    .line 32
    .line 33
    const/4 v4, 0x2

    .line 34
    const/4 v5, 0x1

    .line 35
    if-eqz v2, :cond_3

    .line 36
    .line 37
    if-eq v2, v5, :cond_2

    .line 38
    .line 39
    if-ne v2, v4, :cond_1

    .line 40
    .line 41
    iget p1, v0, Lcom/onesignal/notifications/internal/limiting/impl/a$b;->I$0:I

    .line 42
    .line 43
    iget-object v2, v0, Lcom/onesignal/notifications/internal/limiting/impl/a$b;->L$1:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v2, Ljava/util/Iterator;

    .line 46
    .line 47
    iget-object v6, v0, Lcom/onesignal/notifications/internal/limiting/impl/a$b;->L$0:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast v6, Lcom/onesignal/notifications/internal/limiting/impl/a;

    .line 50
    .line 51
    invoke-static {p2}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    goto/16 :goto_5

    .line 55
    .line 56
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 57
    .line 58
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 59
    .line 60
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    throw p1

    .line 64
    :cond_2
    iget p1, v0, Lcom/onesignal/notifications/internal/limiting/impl/a$b;->I$0:I

    .line 65
    .line 66
    iget-object v2, v0, Lcom/onesignal/notifications/internal/limiting/impl/a$b;->L$2:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v2, Ljava/lang/Integer;

    .line 69
    .line 70
    iget-object v6, v0, Lcom/onesignal/notifications/internal/limiting/impl/a$b;->L$1:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast v6, Ljava/util/Iterator;

    .line 73
    .line 74
    iget-object v7, v0, Lcom/onesignal/notifications/internal/limiting/impl/a$b;->L$0:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast v7, Lcom/onesignal/notifications/internal/limiting/impl/a;

    .line 77
    .line 78
    invoke-static {p2}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    goto/16 :goto_3

    .line 82
    .line 83
    :cond_3
    invoke-static {p2}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    sget-object p2, Lz6/e;->INSTANCE:Lz6/e;

    .line 87
    .line 88
    iget-object v2, p0, Lcom/onesignal/notifications/internal/limiting/impl/a;->_applicationService:Lc5/f;

    .line 89
    .line 90
    invoke-interface {v2}, Lc5/f;->getAppContext()Landroid/content/Context;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    invoke-virtual {p2, v2}, Lz6/e;->getActiveNotifications(Landroid/content/Context;)[Landroid/service/notification/StatusBarNotification;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    array-length v2, p2

    .line 99
    sget-object v6, Le7/a;->INSTANCE:Le7/a;

    .line 100
    .line 101
    invoke-virtual {v6}, Le7/a;->getMaxNumberOfNotifications()I

    .line 102
    .line 103
    .line 104
    move-result v6

    .line 105
    sub-int/2addr v2, v6

    .line 106
    add-int/2addr v2, p1

    .line 107
    if-ge v2, v5, :cond_4

    .line 108
    .line 109
    return-object v3

    .line 110
    :cond_4
    new-instance p1, Ljava/util/TreeMap;

    .line 111
    .line 112
    invoke-direct {p1}, Ljava/util/TreeMap;-><init>()V

    .line 113
    .line 114
    .line 115
    array-length v6, p2

    .line 116
    const/4 v7, 0x0

    .line 117
    :goto_1
    if-ge v7, v6, :cond_6

    .line 118
    .line 119
    aget-object v8, p2, v7

    .line 120
    .line 121
    sget-object v9, Lz6/e;->INSTANCE:Lz6/e;

    .line 122
    .line 123
    invoke-virtual {v9, v8}, Lz6/e;->isGroupSummary(Landroid/service/notification/StatusBarNotification;)Z

    .line 124
    .line 125
    .line 126
    move-result v9

    .line 127
    if-nez v9, :cond_5

    .line 128
    .line 129
    invoke-virtual {v8}, Landroid/service/notification/StatusBarNotification;->getNotification()Landroid/app/Notification;

    .line 130
    .line 131
    .line 132
    move-result-object v9

    .line 133
    iget-wide v9, v9, Landroid/app/Notification;->when:J

    .line 134
    .line 135
    new-instance v11, Ljava/lang/Long;

    .line 136
    .line 137
    invoke-direct {v11, v9, v10}, Ljava/lang/Long;-><init>(J)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v8}, Landroid/service/notification/StatusBarNotification;->getId()I

    .line 141
    .line 142
    .line 143
    move-result v8

    .line 144
    new-instance v9, Ljava/lang/Integer;

    .line 145
    .line 146
    invoke-direct {v9, v8}, Ljava/lang/Integer;-><init>(I)V

    .line 147
    .line 148
    .line 149
    invoke-interface {p1, v11, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    :cond_5
    add-int/lit8 v7, v7, 0x1

    .line 153
    .line 154
    goto :goto_1

    .line 155
    :cond_6
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    move-object p2, p0

    .line 164
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 165
    .line 166
    .line 167
    move-result v6

    .line 168
    if-eqz v6, :cond_b

    .line 169
    .line 170
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object v6

    .line 174
    check-cast v6, Ljava/util/Map$Entry;

    .line 175
    .line 176
    invoke-interface {v6}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v6

    .line 180
    check-cast v6, Ljava/lang/Integer;

    .line 181
    .line 182
    iget-object v7, p2, Lcom/onesignal/notifications/internal/limiting/impl/a;->_dataController:La7/d;

    .line 183
    .line 184
    invoke-static {v6}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 188
    .line 189
    .line 190
    move-result v8

    .line 191
    iput-object p2, v0, Lcom/onesignal/notifications/internal/limiting/impl/a$b;->L$0:Ljava/lang/Object;

    .line 192
    .line 193
    iput-object p1, v0, Lcom/onesignal/notifications/internal/limiting/impl/a$b;->L$1:Ljava/lang/Object;

    .line 194
    .line 195
    iput-object v6, v0, Lcom/onesignal/notifications/internal/limiting/impl/a$b;->L$2:Ljava/lang/Object;

    .line 196
    .line 197
    iput v2, v0, Lcom/onesignal/notifications/internal/limiting/impl/a$b;->I$0:I

    .line 198
    .line 199
    iput v5, v0, Lcom/onesignal/notifications/internal/limiting/impl/a$b;->label:I

    .line 200
    .line 201
    invoke-interface {v7, v8, v0}, La7/d;->markAsDismissed(ILi9/e;)Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object v7

    .line 205
    if-ne v7, v1, :cond_7

    .line 206
    .line 207
    goto :goto_4

    .line 208
    :cond_7
    move-object v12, v6

    .line 209
    move-object v6, p1

    .line 210
    move p1, v2

    .line 211
    move-object v2, v12

    .line 212
    move-object v12, v7

    .line 213
    move-object v7, p2

    .line 214
    move-object p2, v12

    .line 215
    :goto_3
    check-cast p2, Ljava/lang/Boolean;

    .line 216
    .line 217
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 218
    .line 219
    .line 220
    move-result p2

    .line 221
    if-eqz p2, :cond_9

    .line 222
    .line 223
    iget-object p2, v7, Lcom/onesignal/notifications/internal/limiting/impl/a;->_notificationSummaryManager:Lk7/a;

    .line 224
    .line 225
    invoke-static {v2}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    .line 226
    .line 227
    .line 228
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 229
    .line 230
    .line 231
    move-result v2

    .line 232
    iput-object v7, v0, Lcom/onesignal/notifications/internal/limiting/impl/a$b;->L$0:Ljava/lang/Object;

    .line 233
    .line 234
    iput-object v6, v0, Lcom/onesignal/notifications/internal/limiting/impl/a$b;->L$1:Ljava/lang/Object;

    .line 235
    .line 236
    const/4 v8, 0x0

    .line 237
    iput-object v8, v0, Lcom/onesignal/notifications/internal/limiting/impl/a$b;->L$2:Ljava/lang/Object;

    .line 238
    .line 239
    iput p1, v0, Lcom/onesignal/notifications/internal/limiting/impl/a$b;->I$0:I

    .line 240
    .line 241
    iput v4, v0, Lcom/onesignal/notifications/internal/limiting/impl/a$b;->label:I

    .line 242
    .line 243
    invoke-interface {p2, v2, v0}, Lk7/a;->updatePossibleDependentSummaryOnDismiss(ILi9/e;)Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    move-result-object p2

    .line 247
    if-ne p2, v1, :cond_8

    .line 248
    .line 249
    :goto_4
    return-object v1

    .line 250
    :cond_8
    move-object v2, v6

    .line 251
    move-object v6, v7

    .line 252
    :goto_5
    move-object p2, v6

    .line 253
    goto :goto_6

    .line 254
    :cond_9
    move-object v2, v6

    .line 255
    move-object p2, v7

    .line 256
    :goto_6
    add-int/lit8 p1, p1, -0x1

    .line 257
    .line 258
    if-gtz p1, :cond_a

    .line 259
    .line 260
    goto :goto_7

    .line 261
    :cond_a
    move-object v12, v2

    .line 262
    move v2, p1

    .line 263
    move-object p1, v12

    .line 264
    goto :goto_2

    .line 265
    :cond_b
    :goto_7
    return-object v3
.end method


# virtual methods
.method public clearOldestOverLimit(ILi9/e;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Li9/e<",
            "-",
            "Ld9/r0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/onesignal/notifications/internal/limiting/impl/a$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/onesignal/notifications/internal/limiting/impl/a$a;

    .line 7
    .line 8
    iget v1, v0, Lcom/onesignal/notifications/internal/limiting/impl/a$a;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/onesignal/notifications/internal/limiting/impl/a$a;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/onesignal/notifications/internal/limiting/impl/a$a;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/onesignal/notifications/internal/limiting/impl/a$a;-><init>(Lcom/onesignal/notifications/internal/limiting/impl/a;Li9/e;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/onesignal/notifications/internal/limiting/impl/a$a;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lj9/a;->j:Lj9/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/onesignal/notifications/internal/limiting/impl/a$a;->label:I

    .line 30
    .line 31
    const/4 v3, 0x3

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v4, :cond_2

    .line 36
    .line 37
    const/4 p1, 0x2

    .line 38
    if-eq v2, p1, :cond_2

    .line 39
    .line 40
    if-ne v2, v3, :cond_1

    .line 41
    .line 42
    invoke-static {p2}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p1

    .line 54
    :cond_2
    iget p1, v0, Lcom/onesignal/notifications/internal/limiting/impl/a$a;->I$0:I

    .line 55
    .line 56
    iget-object v2, v0, Lcom/onesignal/notifications/internal/limiting/impl/a$a;->L$0:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v2, Lcom/onesignal/notifications/internal/limiting/impl/a;

    .line 59
    .line 60
    :try_start_0
    invoke-static {p2}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 61
    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_3
    invoke-static {p2}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    :try_start_1
    iput-object p0, v0, Lcom/onesignal/notifications/internal/limiting/impl/a$a;->L$0:Ljava/lang/Object;

    .line 68
    .line 69
    iput p1, v0, Lcom/onesignal/notifications/internal/limiting/impl/a$a;->I$0:I

    .line 70
    .line 71
    iput v4, v0, Lcom/onesignal/notifications/internal/limiting/impl/a$a;->label:I

    .line 72
    .line 73
    invoke-direct {p0, p1, v0}, Lcom/onesignal/notifications/internal/limiting/impl/a;->clearOldestOverLimitStandard(ILi9/e;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 77
    if-ne p1, v1, :cond_4

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :catchall_0
    move-object v2, p0

    .line 81
    :catchall_1
    iget-object p2, v2, Lcom/onesignal/notifications/internal/limiting/impl/a;->_dataController:La7/d;

    .line 82
    .line 83
    sget-object v2, Le7/a;->INSTANCE:Le7/a;

    .line 84
    .line 85
    invoke-virtual {v2}, Le7/a;->getMaxNumberOfNotifications()I

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    const/4 v4, 0x0

    .line 90
    iput-object v4, v0, Lcom/onesignal/notifications/internal/limiting/impl/a$a;->L$0:Ljava/lang/Object;

    .line 91
    .line 92
    iput v3, v0, Lcom/onesignal/notifications/internal/limiting/impl/a$a;->label:I

    .line 93
    .line 94
    invoke-interface {p2, p1, v2, v0}, La7/d;->clearOldestOverLimitFallback(IILi9/e;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    if-ne p1, v1, :cond_4

    .line 99
    .line 100
    :goto_1
    return-object v1

    .line 101
    :cond_4
    :goto_2
    sget-object p1, Ld9/r0;->a:Ld9/r0;

    .line 102
    .line 103
    return-object p1
.end method
