.class public final synthetic Lg0/v;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic j:Lg0/e;

.field public final synthetic k:Lg0/b;

.field public final synthetic l:Lg0/a;


# direct methods
.method public synthetic constructor <init>(Lg0/e;Lg0/b;Lg0/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lg0/v;->j:Lg0/e;

    .line 5
    .line 6
    iput-object p2, p0, Lg0/v;->k:Lg0/b;

    .line 7
    .line 8
    iput-object p3, p0, Lg0/v;->l:Lg0/a;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 11

    .line 1
    iget-object v0, p0, Lg0/v;->j:Lg0/e;

    .line 2
    .line 3
    iget-object v1, p0, Lg0/v;->k:Lg0/b;

    .line 4
    .line 5
    iget-object v2, p0, Lg0/v;->l:Lg0/a;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    :try_start_0
    invoke-virtual {v0}, Lg0/e;->u()Z

    .line 12
    .line 13
    .line 14
    move-result v4

    .line 15
    const/4 v5, 0x3

    .line 16
    if-nez v4, :cond_0

    .line 17
    .line 18
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzjd;->zzb:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 19
    .line 20
    sget-object v4, Lg0/s0;->i:Lg0/h;

    .line 21
    .line 22
    invoke-virtual {v0, v5, v2, v4}, Lg0/e;->x(ILcom/google/android/gms/internal/play_billing/zzjd;Lg0/h;)V

    .line 23
    .line 24
    .line 25
    move-object v2, v1

    .line 26
    check-cast v2, Ln4/c;

    .line 27
    .line 28
    invoke-virtual {v2, v4}, Ln4/c;->a(Lg0/h;)V

    .line 29
    .line 30
    .line 31
    return-object v3

    .line 32
    :catch_0
    move-exception v2

    .line 33
    goto/16 :goto_0

    .line 34
    .line 35
    :catch_1
    move-exception v2

    .line 36
    goto/16 :goto_1

    .line 37
    .line 38
    :cond_0
    iget-object v4, v2, Lg0/a;->a:Ljava/lang/String;

    .line 39
    .line 40
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    if-eqz v4, :cond_1

    .line 45
    .line 46
    const-string v2, "BillingClient"

    .line 47
    .line 48
    const-string v4, "Please provide a valid purchase token."

    .line 49
    .line 50
    invoke-static {v2, v4}, Lcom/google/android/gms/internal/play_billing/zzc;->zzo(Ljava/lang/String;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzjd;->zzz:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 54
    .line 55
    sget-object v4, Lg0/s0;->f:Lg0/h;

    .line 56
    .line 57
    invoke-virtual {v0, v5, v2, v4}, Lg0/e;->x(ILcom/google/android/gms/internal/play_billing/zzjd;Lg0/h;)V

    .line 58
    .line 59
    .line 60
    move-object v2, v1

    .line 61
    check-cast v2, Ln4/c;

    .line 62
    .line 63
    invoke-virtual {v2, v4}, Ln4/c;->a(Lg0/h;)V

    .line 64
    .line 65
    .line 66
    return-object v3

    .line 67
    :cond_1
    iget-boolean v4, v0, Lg0/e;->n:Z

    .line 68
    .line 69
    if-nez v4, :cond_2

    .line 70
    .line 71
    sget-object v2, Lcom/google/android/gms/internal/play_billing/zzjd;->zzA:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 72
    .line 73
    sget-object v4, Lg0/s0;->a:Lg0/h;

    .line 74
    .line 75
    invoke-virtual {v0, v5, v2, v4}, Lg0/e;->x(ILcom/google/android/gms/internal/play_billing/zzjd;Lg0/h;)V

    .line 76
    .line 77
    .line 78
    move-object v2, v1

    .line 79
    check-cast v2, Ln4/c;

    .line 80
    .line 81
    invoke-virtual {v2, v4}, Ln4/c;->a(Lg0/h;)V

    .line 82
    .line 83
    .line 84
    return-object v3

    .line 85
    :cond_2
    iget-object v4, v0, Lg0/e;->a:Ljava/lang/Object;

    .line 86
    .line 87
    monitor-enter v4
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 88
    :try_start_1
    iget-object v5, v0, Lg0/e;->i:Lcom/google/android/gms/internal/play_billing/zzap;

    .line 89
    .line 90
    monitor-exit v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 91
    if-nez v5, :cond_3

    .line 92
    .line 93
    :try_start_2
    sget-object v2, Lg0/s0;->i:Lg0/h;

    .line 94
    .line 95
    sget-object v4, Lcom/google/android/gms/internal/play_billing/zzjd;->zzbc:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 96
    .line 97
    invoke-virtual {v0, v1, v2, v4, v3}, Lg0/e;->i(Lg0/b;Lg0/h;Lcom/google/android/gms/internal/play_billing/zzjd;Ljava/lang/Exception;)V

    .line 98
    .line 99
    .line 100
    return-object v3

    .line 101
    :cond_3
    iget-object v4, v0, Lg0/e;->g:Landroid/content/Context;

    .line 102
    .line 103
    invoke-virtual {v4}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v4

    .line 107
    iget-object v2, v2, Lg0/a;->a:Ljava/lang/String;

    .line 108
    .line 109
    iget-object v6, v0, Lg0/e;->c:Ljava/lang/String;

    .line 110
    .line 111
    iget-object v7, v0, Lg0/e;->d:Ljava/lang/String;

    .line 112
    .line 113
    iget-object v8, v0, Lg0/e;->y:Ljava/lang/Long;

    .line 114
    .line 115
    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    .line 116
    .line 117
    .line 118
    move-result-wide v8

    .line 119
    sget v10, Lcom/google/android/gms/internal/play_billing/zzc;->zza:I

    .line 120
    .line 121
    new-instance v10, Landroid/os/Bundle;

    .line 122
    .line 123
    invoke-direct {v10}, Landroid/os/Bundle;-><init>()V

    .line 124
    .line 125
    .line 126
    invoke-static {v10, v6, v7, v8, v9}, Lcom/google/android/gms/internal/play_billing/zzc;->zzc(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;J)Landroid/os/Bundle;

    .line 127
    .line 128
    .line 129
    const/16 v6, 0x9

    .line 130
    .line 131
    invoke-interface {v5, v6, v4, v2, v10}, Lcom/google/android/gms/internal/play_billing/zzap;->zzd(ILjava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 132
    .line 133
    .line 134
    move-result-object v0
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 135
    const-string v2, "BillingClient"

    .line 136
    .line 137
    invoke-static {v0, v2}, Lcom/google/android/gms/internal/play_billing/zzc;->zzb(Landroid/os/Bundle;Ljava/lang/String;)I

    .line 138
    .line 139
    .line 140
    move-result v2

    .line 141
    const-string v4, "BillingClient"

    .line 142
    .line 143
    invoke-static {v0, v4}, Lcom/google/android/gms/internal/play_billing/zzc;->zzk(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    invoke-static {v2, v0}, Lg0/s0;->a(ILjava/lang/String;)Lg0/h;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    check-cast v1, Ln4/c;

    .line 152
    .line 153
    invoke-virtual {v1, v0}, Ln4/c;->a(Lg0/h;)V

    .line 154
    .line 155
    .line 156
    return-object v3

    .line 157
    :catchall_0
    move-exception v2

    .line 158
    :try_start_3
    monitor-exit v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 159
    :try_start_4
    throw v2
    :try_end_4
    .catch Landroid/os/DeadObjectException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 160
    :goto_0
    sget-object v4, Lg0/s0;->g:Lg0/h;

    .line 161
    .line 162
    sget-object v5, Lcom/google/android/gms/internal/play_billing/zzjd;->zzB:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 163
    .line 164
    invoke-virtual {v0, v1, v4, v5, v2}, Lg0/e;->i(Lg0/b;Lg0/h;Lcom/google/android/gms/internal/play_billing/zzjd;Ljava/lang/Exception;)V

    .line 165
    .line 166
    .line 167
    goto :goto_2

    .line 168
    :goto_1
    sget-object v4, Lg0/s0;->i:Lg0/h;

    .line 169
    .line 170
    sget-object v5, Lcom/google/android/gms/internal/play_billing/zzjd;->zzB:Lcom/google/android/gms/internal/play_billing/zzjd;

    .line 171
    .line 172
    invoke-virtual {v0, v1, v4, v5, v2}, Lg0/e;->i(Lg0/b;Lg0/h;Lcom/google/android/gms/internal/play_billing/zzjd;Ljava/lang/Exception;)V

    .line 173
    .line 174
    .line 175
    :goto_2
    return-object v3
.end method
