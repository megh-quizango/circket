.class public final Lg0/r;
.super Landroid/content/BroadcastReceiver;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public a:Z

.field public final b:Z

.field public final synthetic c:Lg0/s;


# direct methods
.method public constructor <init>(Lg0/s;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, Lg0/r;->c:Lg0/s;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-boolean p2, p0, Lg0/r;->b:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final declared-synchronized a(Landroid/content/Context;Landroid/content/IntentFilter;)V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lg0/r;->a:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :cond_0
    :try_start_1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 9
    .line 10
    const/16 v1, 0x21

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    if-lt v0, v1, :cond_2

    .line 14
    .line 15
    iget-boolean v0, p0, Lg0/r;->b:Z

    .line 16
    .line 17
    if-eq v2, v0, :cond_1

    .line 18
    .line 19
    const/4 v0, 0x4

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    const/4 v0, 0x2

    .line 22
    :goto_0
    invoke-static {p1, p0, p2, v0}, Lcom/google/android/gms/internal/ads/b;->v(Landroid/content/Context;Lg0/r;Landroid/content/IntentFilter;I)V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    goto :goto_2

    .line 28
    :cond_2
    invoke-virtual {p1, p0, p2}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 29
    .line 30
    .line 31
    :goto_1
    iput-boolean v2, p0, Lg0/r;->a:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 32
    .line 33
    monitor-exit p0

    .line 34
    return-void

    .line 35
    :goto_2
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 36
    throw p1
.end method

.method public final b(Landroid/os/Bundle;Lg0/h;ILcom/google/android/gms/internal/play_billing/zzjk;JZ)V
    .locals 3

    .line 1
    const-string v0, "FAILURE_LOGGING_PAYLOAD"

    .line 2
    .line 3
    :try_start_0
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getByteArray(Ljava/lang/String;)[B

    .line 4
    .line 5
    .line 6
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v2, p0, Lg0/r;->c:Lg0/s;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    :try_start_1
    iget-object p2, v2, Lg0/s;->c:Lg0/r0;

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getByteArray(Ljava/lang/String;)[B

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-static {p1}, Lcom/google/android/gms/internal/play_billing/zziw;->zzc([B)Lcom/google/android/gms/internal/play_billing/zziw;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p2, Ld0/c;

    .line 22
    .line 23
    invoke-virtual {p2, p1, p5, p6, p7}, Ld0/c;->t(Lcom/google/android/gms/internal/play_billing/zziw;JZ)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    iget-object p1, v2, Lg0/s;->c:Lg0/r0;

    .line 28
    .line 29
    sget-object v0, Lcom/google/android/gms/internal/play_billing/zzjd;->zzw:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 30
    .line 31
    const/4 v1, 0x0

    .line 32
    invoke-static {v0, p3, p2, v1, p4}, Lg0/q0;->b(Lcom/google/android/gms/internal/play_billing/zzjd;ILg0/h;Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/zzjk;)Lcom/google/android/gms/internal/play_billing/zziw;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    check-cast p1, Ld0/c;

    .line 37
    .line 38
    invoke-virtual {p1, p2, p5, p6, p7}, Ld0/c;->t(Lcom/google/android/gms/internal/play_billing/zziw;JZ)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :catchall_0
    const-string p1, "BillingBroadcastManager"

    .line 43
    .line 44
    const-string p2, "Failed parsing Api failure."

    .line 45
    .line 46
    invoke-static {p1, p2}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 13

    .line 1
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const v1, -0x58756162

    .line 10
    .line 11
    .line 12
    if-eq v0, v1, :cond_2

    .line 13
    .line 14
    const v1, -0x141f9074

    .line 15
    .line 16
    .line 17
    if-eq v0, v1, :cond_1

    .line 18
    .line 19
    const v1, 0x14937179

    .line 20
    .line 21
    .line 22
    if-eq v0, v1, :cond_0

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_0
    const-string v0, "com.android.vending.billing.ALTERNATIVE_BILLING"

    .line 26
    .line 27
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_3

    .line 32
    .line 33
    sget-object p1, Lcom/google/android/gms/internal/play_billing/zzjk;->zzd:Lcom/google/android/gms/internal/play_billing/zzjk;

    .line 34
    .line 35
    :goto_0
    move-object v5, p1

    .line 36
    goto :goto_2

    .line 37
    :cond_1
    const-string v0, "com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED"

    .line 38
    .line 39
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    if-eqz p1, :cond_3

    .line 44
    .line 45
    sget-object p1, Lcom/google/android/gms/internal/play_billing/zzjk;->zzc:Lcom/google/android/gms/internal/play_billing/zzjk;

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_2
    const-string v0, "com.android.vending.billing.PURCHASES_UPDATED"

    .line 49
    .line 50
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    if-eqz p1, :cond_3

    .line 55
    .line 56
    sget-object p1, Lcom/google/android/gms/internal/play_billing/zzjk;->zzb:Lcom/google/android/gms/internal/play_billing/zzjk;

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_3
    :goto_1
    sget-object p1, Lcom/google/android/gms/internal/play_billing/zzjk;->zza:Lcom/google/android/gms/internal/play_billing/zzjk;

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :goto_2
    sget-object p1, Lcom/google/android/gms/internal/play_billing/zzjk;->zzc:Lcom/google/android/gms/internal/play_billing/zzjk;

    .line 63
    .line 64
    invoke-virtual {v5, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    const/4 v1, 0x2

    .line 69
    if-nez v0, :cond_4

    .line 70
    .line 71
    sget-object v0, Lcom/google/android/gms/internal/play_billing/zzjk;->zzd:Lcom/google/android/gms/internal/play_billing/zzjk;

    .line 72
    .line 73
    invoke-virtual {v5, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-eqz v0, :cond_5

    .line 78
    .line 79
    :cond_4
    move v4, v1

    .line 80
    goto :goto_4

    .line 81
    :cond_5
    sget-object v0, Lcom/google/android/gms/internal/play_billing/zzjk;->zzb:Lcom/google/android/gms/internal/play_billing/zzjk;

    .line 82
    .line 83
    invoke-virtual {v5, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    if-eqz v0, :cond_6

    .line 88
    .line 89
    const/16 v0, 0x20

    .line 90
    .line 91
    :goto_3
    move v4, v0

    .line 92
    goto :goto_4

    .line 93
    :cond_6
    const/4 v0, 0x1

    .line 94
    goto :goto_3

    .line 95
    :goto_4
    invoke-virtual {p2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    const/4 v0, 0x0

    .line 100
    iget-object v9, p0, Lg0/r;->c:Lg0/s;

    .line 101
    .line 102
    const-string v10, "BillingBroadcastManager"

    .line 103
    .line 104
    if-nez v2, :cond_7

    .line 105
    .line 106
    const-string p1, "Bundle is null."

    .line 107
    .line 108
    invoke-static {v10, p1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    iget-object p1, v9, Lg0/s;->c:Lg0/r0;

    .line 112
    .line 113
    sget-object p2, Lcom/google/android/gms/internal/play_billing/zzjd;->zzk:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 114
    .line 115
    sget-object v1, Lg0/s0;->g:Lg0/h;

    .line 116
    .line 117
    invoke-static {p2, v4, v1, v0, v5}, Lg0/q0;->b(Lcom/google/android/gms/internal/play_billing/zzjd;ILg0/h;Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/zzjk;)Lcom/google/android/gms/internal/play_billing/zziw;

    .line 118
    .line 119
    .line 120
    move-result-object p2

    .line 121
    check-cast p1, Ld0/c;

    .line 122
    .line 123
    invoke-virtual {p1, p2}, Ld0/c;->r(Lcom/google/android/gms/internal/play_billing/zziw;)V

    .line 124
    .line 125
    .line 126
    iget-object p1, v9, Lg0/s;->b:Lg0/m;

    .line 127
    .line 128
    if-eqz p1, :cond_f

    .line 129
    .line 130
    check-cast p1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/InApp_Purchase_Activity;

    .line 131
    .line 132
    invoke-virtual {p1, v1, v0}, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/InApp_Purchase_Activity;->s(Lg0/h;Ljava/util/List;)V

    .line 133
    .line 134
    .line 135
    return-void

    .line 136
    :cond_7
    const/4 v3, 0x0

    .line 137
    if-ne v4, v1, :cond_b

    .line 138
    .line 139
    sget v1, Lcom/google/android/gms/internal/play_billing/zzc;->zza:I

    .line 140
    .line 141
    invoke-static {}, Lg0/h;->a()Lf1/b;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    invoke-virtual {p2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 146
    .line 147
    .line 148
    move-result-object v6

    .line 149
    invoke-static {v6, v10}, Lcom/google/android/gms/internal/play_billing/zzc;->zzb(Landroid/os/Bundle;Ljava/lang/String;)I

    .line 150
    .line 151
    .line 152
    move-result v6

    .line 153
    iput v6, v1, Lf1/b;->a:I

    .line 154
    .line 155
    invoke-virtual {p2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 156
    .line 157
    .line 158
    move-result-object v6

    .line 159
    if-nez v6, :cond_8

    .line 160
    .line 161
    const-string v6, "Unexpected null bundle received!"

    .line 162
    .line 163
    invoke-static {v10, v6}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    :goto_5
    move v6, v3

    .line 167
    goto :goto_6

    .line 168
    :cond_8
    const-string v7, "SUB_RESPONSE_CODE"

    .line 169
    .line 170
    invoke-virtual {v6, v7}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object v6

    .line 174
    if-nez v6, :cond_9

    .line 175
    .line 176
    const-string v6, "getOnPurchasesUpdatedSubResponseCodeFromBundle() got null response code, assuming OK"

    .line 177
    .line 178
    invoke-static {v10, v6}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    goto :goto_5

    .line 182
    :cond_9
    instance-of v7, v6, Ljava/lang/Integer;

    .line 183
    .line 184
    if-eqz v7, :cond_a

    .line 185
    .line 186
    check-cast v6, Ljava/lang/Integer;

    .line 187
    .line 188
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 189
    .line 190
    .line 191
    move-result v6

    .line 192
    goto :goto_6

    .line 193
    :cond_a
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 194
    .line 195
    .line 196
    move-result-object v6

    .line 197
    invoke-virtual {v6}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v6

    .line 201
    const-string v7, "Unexpected type for bundle sub response code: "

    .line 202
    .line 203
    invoke-virtual {v7, v6}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v6

    .line 207
    invoke-static {v10, v6}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    goto :goto_5

    .line 211
    :goto_6
    iput v6, v1, Lf1/b;->b:I

    .line 212
    .line 213
    invoke-virtual {p2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 214
    .line 215
    .line 216
    move-result-object p2

    .line 217
    invoke-static {p2, v10}, Lcom/google/android/gms/internal/play_billing/zzc;->zzk(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object p2

    .line 221
    iput-object p2, v1, Lf1/b;->c:Ljava/io/Serializable;

    .line 222
    .line 223
    invoke-virtual {v1}, Lf1/b;->a()Lg0/h;

    .line 224
    .line 225
    .line 226
    move-result-object p2

    .line 227
    goto :goto_7

    .line 228
    :cond_b
    invoke-static {p2, v10}, Lcom/google/android/gms/internal/play_billing/zzc;->zzi(Landroid/content/Intent;Ljava/lang/String;)Lg0/h;

    .line 229
    .line 230
    .line 231
    move-result-object p2

    .line 232
    :goto_7
    const-string v1, "billingClientTransactionId"

    .line 233
    .line 234
    const-wide/16 v6, 0x0

    .line 235
    .line 236
    invoke-virtual {v2, v1, v6, v7}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 237
    .line 238
    .line 239
    move-result-wide v11

    .line 240
    const-string v1, "wasServiceAutoReconnected"

    .line 241
    .line 242
    invoke-virtual {v2, v1, v3}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 243
    .line 244
    .line 245
    move-result v8

    .line 246
    sget-object v1, Lcom/google/android/gms/internal/play_billing/zzjk;->zzb:Lcom/google/android/gms/internal/play_billing/zzjk;

    .line 247
    .line 248
    invoke-virtual {v5, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 249
    .line 250
    .line 251
    move-result v1

    .line 252
    if-nez v1, :cond_c

    .line 253
    .line 254
    invoke-virtual {v5, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 255
    .line 256
    .line 257
    move-result p1

    .line 258
    if-eqz p1, :cond_d

    .line 259
    .line 260
    :cond_c
    move-object v3, p2

    .line 261
    move-wide p1, v11

    .line 262
    goto :goto_8

    .line 263
    :cond_d
    sget-object p1, Lcom/google/android/gms/internal/play_billing/zzjk;->zzd:Lcom/google/android/gms/internal/play_billing/zzjk;

    .line 264
    .line 265
    invoke-virtual {v5, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 266
    .line 267
    .line 268
    move-result p1

    .line 269
    if-eqz p1, :cond_f

    .line 270
    .line 271
    iget p1, p2, Lg0/h;->a:I

    .line 272
    .line 273
    if-eqz p1, :cond_e

    .line 274
    .line 275
    move-object v1, p0

    .line 276
    move-object v3, p2

    .line 277
    move-wide v6, v11

    .line 278
    invoke-virtual/range {v1 .. v8}, Lg0/r;->b(Landroid/os/Bundle;Lg0/h;ILcom/google/android/gms/internal/play_billing/zzjk;JZ)V

    .line 279
    .line 280
    .line 281
    iget-object p1, v9, Lg0/s;->b:Lg0/m;

    .line 282
    .line 283
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzbw;->zzk()Lcom/google/android/gms/internal/play_billing/zzbw;

    .line 284
    .line 285
    .line 286
    move-result-object p2

    .line 287
    check-cast p1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/InApp_Purchase_Activity;

    .line 288
    .line 289
    invoke-virtual {p1, v3, p2}, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/InApp_Purchase_Activity;->s(Lg0/h;Ljava/util/List;)V

    .line 290
    .line 291
    .line 292
    return-void

    .line 293
    :cond_e
    move-wide p1, v11

    .line 294
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 295
    .line 296
    .line 297
    const-string v1, "No valid alternative billing listener is registered."

    .line 298
    .line 299
    invoke-static {v10, v1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;)V

    .line 300
    .line 301
    .line 302
    iget-object v1, v9, Lg0/s;->c:Lg0/r0;

    .line 303
    .line 304
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzjd;->zzbK:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 305
    .line 306
    sget-object v3, Lg0/s0;->g:Lg0/h;

    .line 307
    .line 308
    invoke-static {v2, v4, v3, v0, v5}, Lg0/q0;->b(Lcom/google/android/gms/internal/play_billing/zzjd;ILg0/h;Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/zzjk;)Lcom/google/android/gms/internal/play_billing/zziw;

    .line 309
    .line 310
    .line 311
    move-result-object v0

    .line 312
    check-cast v1, Ld0/c;

    .line 313
    .line 314
    invoke-virtual {v1, v0, p1, p2, v8}, Ld0/c;->t(Lcom/google/android/gms/internal/play_billing/zziw;JZ)V

    .line 315
    .line 316
    .line 317
    iget-object p1, v9, Lg0/s;->b:Lg0/m;

    .line 318
    .line 319
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/zzbw;->zzk()Lcom/google/android/gms/internal/play_billing/zzbw;

    .line 320
    .line 321
    .line 322
    move-result-object p2

    .line 323
    check-cast p1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/InApp_Purchase_Activity;

    .line 324
    .line 325
    invoke-virtual {p1, v3, p2}, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/InApp_Purchase_Activity;->s(Lg0/h;Ljava/util/List;)V

    .line 326
    .line 327
    .line 328
    :cond_f
    return-void

    .line 329
    :goto_8
    invoke-static {v2}, Lcom/google/android/gms/internal/play_billing/zzc;->zzm(Landroid/os/Bundle;)Ljava/util/List;

    .line 330
    .line 331
    .line 332
    move-result-object v10

    .line 333
    iget v0, v3, Lg0/h;->a:I

    .line 334
    .line 335
    if-nez v0, :cond_11

    .line 336
    .line 337
    iget-object v0, v9, Lg0/s;->c:Lg0/r0;

    .line 338
    .line 339
    invoke-static {v4, v5}, Lg0/q0;->c(ILcom/google/android/gms/internal/play_billing/zzjk;)Lcom/google/android/gms/internal/play_billing/zzja;

    .line 340
    .line 341
    .line 342
    move-result-object v1

    .line 343
    check-cast v0, Ld0/c;

    .line 344
    .line 345
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 346
    .line 347
    .line 348
    :try_start_0
    invoke-virtual {v1}, Lcom/google/android/gms/internal/play_billing/zzfu;->zzq()Lcom/google/android/gms/internal/play_billing/zzfq;

    .line 349
    .line 350
    .line 351
    move-result-object v2

    .line 352
    check-cast v2, Lcom/google/android/gms/internal/play_billing/zziy;

    .line 353
    .line 354
    invoke-virtual {v1}, Lcom/google/android/gms/internal/play_billing/zzja;->zzc()Lcom/google/android/gms/internal/play_billing/zzke;

    .line 355
    .line 356
    .line 357
    move-result-object v1

    .line 358
    invoke-virtual {v1}, Lcom/google/android/gms/internal/play_billing/zzfu;->zzq()Lcom/google/android/gms/internal/play_billing/zzfq;

    .line 359
    .line 360
    .line 361
    move-result-object v1

    .line 362
    check-cast v1, Lcom/google/android/gms/internal/play_billing/zzjz;

    .line 363
    .line 364
    invoke-virtual {v1, v8}, Lcom/google/android/gms/internal/play_billing/zzjz;->zza(Z)Lcom/google/android/gms/internal/play_billing/zzjz;

    .line 365
    .line 366
    .line 367
    invoke-virtual {v2, v1}, Lcom/google/android/gms/internal/play_billing/zziy;->zzc(Lcom/google/android/gms/internal/play_billing/zzjz;)Lcom/google/android/gms/internal/play_billing/zziy;

    .line 368
    .line 369
    .line 370
    invoke-virtual {v2}, Lcom/google/android/gms/internal/play_billing/zzfq;->zzi()Lcom/google/android/gms/internal/play_billing/zzfu;

    .line 371
    .line 372
    .line 373
    move-result-object v1

    .line 374
    check-cast v1, Lcom/google/android/gms/internal/play_billing/zzja;

    .line 375
    .line 376
    cmp-long v2, p1, v6

    .line 377
    .line 378
    if-nez v2, :cond_10

    .line 379
    .line 380
    iget-object p1, v0, Ld0/c;->k:Ljava/lang/Object;

    .line 381
    .line 382
    check-cast p1, Lcom/google/android/gms/internal/play_billing/zzjr;

    .line 383
    .line 384
    goto :goto_9

    .line 385
    :cond_10
    iget-object v2, v0, Ld0/c;->k:Ljava/lang/Object;

    .line 386
    .line 387
    check-cast v2, Lcom/google/android/gms/internal/play_billing/zzjr;

    .line 388
    .line 389
    invoke-virtual {v2}, Lcom/google/android/gms/internal/play_billing/zzfu;->zzq()Lcom/google/android/gms/internal/play_billing/zzfq;

    .line 390
    .line 391
    .line 392
    move-result-object v2

    .line 393
    check-cast v2, Lcom/google/android/gms/internal/play_billing/zzjp;

    .line 394
    .line 395
    invoke-virtual {v2, p1, p2}, Lcom/google/android/gms/internal/play_billing/zzjp;->zze(J)Lcom/google/android/gms/internal/play_billing/zzjp;

    .line 396
    .line 397
    .line 398
    invoke-virtual {v2}, Lcom/google/android/gms/internal/play_billing/zzfq;->zzi()Lcom/google/android/gms/internal/play_billing/zzfu;

    .line 399
    .line 400
    .line 401
    move-result-object p1

    .line 402
    check-cast p1, Lcom/google/android/gms/internal/play_billing/zzjr;

    .line 403
    .line 404
    :goto_9
    invoke-virtual {v0, v1, p1}, Ld0/c;->x(Lcom/google/android/gms/internal/play_billing/zzja;Lcom/google/android/gms/internal/play_billing/zzjr;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 405
    .line 406
    .line 407
    goto :goto_a

    .line 408
    :catchall_0
    move-exception v0

    .line 409
    move-object p1, v0

    .line 410
    const-string p2, "BillingLogger"

    .line 411
    .line 412
    const-string v0, "Unable to log."

    .line 413
    .line 414
    invoke-static {p2, v0, p1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzp(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 415
    .line 416
    .line 417
    goto :goto_a

    .line 418
    :cond_11
    move-object v1, p0

    .line 419
    move-wide v6, p1

    .line 420
    invoke-virtual/range {v1 .. v8}, Lg0/r;->b(Landroid/os/Bundle;Lg0/h;ILcom/google/android/gms/internal/play_billing/zzjk;JZ)V

    .line 421
    .line 422
    .line 423
    :goto_a
    iget-object p1, v9, Lg0/s;->b:Lg0/m;

    .line 424
    .line 425
    check-cast p1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/InApp_Purchase_Activity;

    .line 426
    .line 427
    invoke-virtual {p1, v3, v10}, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/InApp_Purchase_Activity;->s(Lg0/h;Ljava/util/List;)V

    .line 428
    .line 429
    .line 430
    return-void
.end method
