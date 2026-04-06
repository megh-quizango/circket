.class public final Lo3/x;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lo3/y;
.implements Lcom/google/android/gms/tasks/OnCompleteListener;
.implements Lp3/x1;
.implements Ls0/n;
.implements Ls2/j;
.implements Lk8/c;
.implements Lk8/f;
.implements Lk8/n;
.implements Lcom/personal/sdk/MyCallback;
.implements Lp4/i;


# instance fields
.field public final synthetic j:I

.field public final k:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x3

    iput v0, p0, Lo3/x;->j:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, Lo3/x;->k:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lo3/x;->j:I

    iput-object p1, p0, Lo3/x;->k:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p1, p0, Lo3/x;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p1, Lo3/l;

    .line 4
    .line 5
    invoke-interface {p1, p2}, Lo3/l;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Li8/b;

    .line 2
    .line 3
    iget-object v0, p0, Lo3/x;->k:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Ls8/qa;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-static {v0, p1}, Ll8/c;->d(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 3
    iget-object v0, p0, Lo3/x;->k:Ljava/lang/Object;

    check-cast v0, Ls8/la;

    iget-object v0, v0, Ls8/la;->m:Lk8/n;

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    invoke-interface {v0, p1}, Lk8/n;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    const-string v0, "The combiner returned a null value"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1
.end method

.method public apply(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p2, Lg8/e;

    .line 2
    iget-object v0, p0, Lo3/x;->k:Ljava/lang/Object;

    check-cast v0, Lk8/b;

    invoke-interface {v0, p1, p2}, Lk8/b;->accept(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object p1
.end method

.method public b()I
    .locals 2

    .line 1
    invoke-virtual {p0}, Lo3/x;->f()S

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    shl-int/lit8 v0, v0, 0x8

    .line 6
    .line 7
    invoke-virtual {p0}, Lo3/x;->f()S

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    or-int/2addr v0, v1

    .line 12
    return v0
.end method

.method public c(Lo3/z;Ljava/lang/CharSequence;)Ljava/util/Iterator;
    .locals 2

    .line 1
    new-instance v0, Lo3/w;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, p1, p2, v1}, Lo3/w;-><init>(Lo3/y;Lo3/z;Ljava/lang/CharSequence;I)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method public callbackCall()V
    .locals 7

    .line 1
    iget v0, p0, Lo3/x;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    :pswitch_0
    iget-object v0, p0, Lo3/x;->k:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_1
    const-string v0, "Tiger"

    .line 15
    .line 16
    const-string v1, "Restarting..."

    .line 17
    .line 18
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lo3/x;->k:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v0, Lz3/n;

    .line 24
    .line 25
    iget-object v0, v0, Lz3/n;->a:Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    iput-boolean v1, v0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->z:Z

    .line 29
    .line 30
    new-instance v2, Lz3/n;

    .line 31
    .line 32
    sget-object v3, Lcom/personal/sdk/AdConstValue;->Ads_CountDown:Ljava/lang/String;

    .line 33
    .line 34
    invoke-static {v3, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    int-to-long v3, v1

    .line 43
    const-wide/32 v5, 0xea60

    .line 44
    .line 45
    .line 46
    mul-long/2addr v3, v5

    .line 47
    invoke-direct {v2, v0, v3, v4}, Lz3/n;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;J)V

    .line 48
    .line 49
    .line 50
    iput-object v2, v0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->A:Lz3/n;

    .line 51
    .line 52
    invoke-virtual {v2}, Landroid/os/CountDownTimer;->start()Landroid/os/CountDownTimer;

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :pswitch_2
    iget-object v0, p0, Lo3/x;->k:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/TournamentListActivity;

    .line 59
    .line 60
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :pswitch_3
    iget-object v0, p0, Lo3/x;->k:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionViewActivity;

    .line 67
    .line 68
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 69
    .line 70
    .line 71
    return-void

    .line 72
    :pswitch_4
    iget-object v0, p0, Lo3/x;->k:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast v0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionListActivity;

    .line 75
    .line 76
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 77
    .line 78
    .line 79
    return-void

    .line 80
    :pswitch_5
    iget-object v0, p0, Lo3/x;->k:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast v0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;

    .line 83
    .line 84
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 85
    .line 86
    .line 87
    return-void

    .line 88
    :pswitch_6
    iget-object v0, p0, Lo3/x;->k:Ljava/lang/Object;

    .line 89
    .line 90
    check-cast v0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FirstPageActivity;

    .line 91
    .line 92
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 93
    .line 94
    .line 95
    return-void

    .line 96
    :pswitch_7
    new-instance v0, Landroid/content/Intent;

    .line 97
    .line 98
    iget-object v1, p0, Lo3/x;->k:Ljava/lang/Object;

    .line 99
    .line 100
    check-cast v1, Lo3/x;

    .line 101
    .line 102
    iget-object v2, v1, Lo3/x;->k:Ljava/lang/Object;

    .line 103
    .line 104
    check-cast v2, Lz3/b;

    .line 105
    .line 106
    iget-object v2, v2, Lz3/b;->k:Lcom/livecricket/matchupdate/fastcricketscore/Activity/FirstPageActivity;

    .line 107
    .line 108
    const-class v3, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;

    .line 109
    .line 110
    invoke-direct {v0, v2, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 111
    .line 112
    .line 113
    iget-object v1, v1, Lo3/x;->k:Ljava/lang/Object;

    .line 114
    .line 115
    check-cast v1, Lz3/b;

    .line 116
    .line 117
    iget-object v1, v1, Lz3/b;->k:Lcom/livecricket/matchupdate/fastcricketscore/Activity/FirstPageActivity;

    .line 118
    .line 119
    invoke-virtual {v1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 120
    .line 121
    .line 122
    return-void

    .line 123
    :pswitch_8
    iget-object v0, p0, Lo3/x;->k:Ljava/lang/Object;

    .line 124
    .line 125
    check-cast v0, Lo3/x;

    .line 126
    .line 127
    iget-object v1, v0, Lo3/x;->k:Ljava/lang/Object;

    .line 128
    .line 129
    check-cast v1, Lz3/b;

    .line 130
    .line 131
    iget-object v1, v1, Lz3/b;->k:Lcom/livecricket/matchupdate/fastcricketscore/Activity/FirstPageActivity;

    .line 132
    .line 133
    new-instance v2, Landroid/content/Intent;

    .line 134
    .line 135
    iget-object v0, v0, Lo3/x;->k:Ljava/lang/Object;

    .line 136
    .line 137
    check-cast v0, Lz3/b;

    .line 138
    .line 139
    iget-object v0, v0, Lz3/b;->k:Lcom/livecricket/matchupdate/fastcricketscore/Activity/FirstPageActivity;

    .line 140
    .line 141
    const-class v3, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;

    .line 142
    .line 143
    invoke-direct {v2, v0, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v1, v2}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 147
    .line 148
    .line 149
    return-void

    .line 150
    :pswitch_9
    iget-object v0, p0, Lo3/x;->k:Ljava/lang/Object;

    .line 151
    .line 152
    check-cast v0, Lo3/x;

    .line 153
    .line 154
    iget-object v1, v0, Lo3/x;->k:Ljava/lang/Object;

    .line 155
    .line 156
    check-cast v1, Lz3/b;

    .line 157
    .line 158
    iget-object v1, v1, Lz3/b;->k:Lcom/livecricket/matchupdate/fastcricketscore/Activity/FirstPageActivity;

    .line 159
    .line 160
    new-instance v2, Landroid/content/Intent;

    .line 161
    .line 162
    iget-object v0, v0, Lo3/x;->k:Ljava/lang/Object;

    .line 163
    .line 164
    check-cast v0, Lz3/b;

    .line 165
    .line 166
    iget-object v0, v0, Lz3/b;->k:Lcom/livecricket/matchupdate/fastcricketscore/Activity/FirstPageActivity;

    .line 167
    .line 168
    const-class v3, Lcom/livecricket/matchupdate/fastcricketscore/Activity/TournamentListActivity;

    .line 169
    .line 170
    invoke-direct {v2, v0, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {v1, v2}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 174
    .line 175
    .line 176
    return-void

    .line 177
    :pswitch_a
    iget-object v0, p0, Lo3/x;->k:Ljava/lang/Object;

    .line 178
    .line 179
    check-cast v0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;

    .line 180
    .line 181
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 182
    .line 183
    .line 184
    return-void

    .line 185
    :pswitch_data_0
    .packed-switch 0xb
        :pswitch_a
        :pswitch_9
        :pswitch_0
        :pswitch_8
        :pswitch_0
        :pswitch_7
        :pswitch_0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public d()V
    .locals 3

    .line 1
    iget v0, p0, Lo3/x;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    :pswitch_0
    iget-object v0, p0, Lo3/x;->k:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lz3/b;

    .line 9
    .line 10
    iget-object v0, v0, Lz3/b;->k:Lcom/livecricket/matchupdate/fastcricketscore/Activity/FirstPageActivity;

    .line 11
    .line 12
    new-instance v1, Lo3/x;

    .line 13
    .line 14
    const/16 v2, 0x10

    .line 15
    .line 16
    invoke-direct {v1, p0, v2}, Lo3/x;-><init>(Ljava/lang/Object;I)V

    .line 17
    .line 18
    .line 19
    invoke-static {v0, v1}, Lcom/personal/sdk/FlowManage;->showInterstitialView(Landroid/app/Activity;Lcom/personal/sdk/MyCallback;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :pswitch_1
    iget-object v0, p0, Lo3/x;->k:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v0, Lz3/b;

    .line 26
    .line 27
    iget-object v0, v0, Lz3/b;->k:Lcom/livecricket/matchupdate/fastcricketscore/Activity/FirstPageActivity;

    .line 28
    .line 29
    new-instance v1, Lo3/x;

    .line 30
    .line 31
    const/16 v2, 0xe

    .line 32
    .line 33
    invoke-direct {v1, p0, v2}, Lo3/x;-><init>(Ljava/lang/Object;I)V

    .line 34
    .line 35
    .line 36
    invoke-static {v0, v1}, Lcom/personal/sdk/FlowManage;->showInterstitialView(Landroid/app/Activity;Lcom/personal/sdk/MyCallback;)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :pswitch_2
    iget-object v0, p0, Lo3/x;->k:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v0, Lz3/b;

    .line 43
    .line 44
    iget-object v0, v0, Lz3/b;->k:Lcom/livecricket/matchupdate/fastcricketscore/Activity/FirstPageActivity;

    .line 45
    .line 46
    new-instance v1, Lo3/x;

    .line 47
    .line 48
    const/16 v2, 0xc

    .line 49
    .line 50
    invoke-direct {v1, p0, v2}, Lo3/x;-><init>(Ljava/lang/Object;I)V

    .line 51
    .line 52
    .line 53
    invoke-static {v0, v1}, Lcom/personal/sdk/FlowManage;->showInterstitialView(Landroid/app/Activity;Lcom/personal/sdk/MyCallback;)V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :pswitch_data_0
    .packed-switch 0xd
        :pswitch_2
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method

.method public e([BI)I
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    const/4 v2, -0x1

    .line 4
    if-ge v0, p2, :cond_0

    .line 5
    .line 6
    iget-object v1, p0, Lo3/x;->k:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v1, Ljava/io/InputStream;

    .line 9
    .line 10
    sub-int v3, p2, v0

    .line 11
    .line 12
    invoke-virtual {v1, p1, v0, v3}, Ljava/io/InputStream;->read([BII)I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eq v1, v2, :cond_0

    .line 17
    .line 18
    add-int/2addr v0, v1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    if-nez v0, :cond_2

    .line 21
    .line 22
    if-eq v1, v2, :cond_1

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    new-instance p1, Ls0/m;

    .line 26
    .line 27
    invoke-direct {p1}, Ls0/m;-><init>()V

    .line 28
    .line 29
    .line 30
    throw p1

    .line 31
    :cond_2
    :goto_1
    return v0
.end method

.method public f()S
    .locals 2

    .line 1
    iget-object v0, p0, Lo3/x;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/io/InputStream;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/io/InputStream;->read()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, -0x1

    .line 10
    if-eq v0, v1, :cond_0

    .line 11
    .line 12
    int-to-short v0, v0

    .line 13
    return v0

    .line 14
    :cond_0
    new-instance v0, Ls0/m;

    .line 15
    .line 16
    invoke-direct {v0}, Ls0/m;-><init>()V

    .line 17
    .line 18
    .line 19
    throw v0
.end method

.method public onComplete(Lcom/google/android/gms/tasks/Task;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lo3/x;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lea/k;

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/google/android/gms/tasks/Task;->getException()Ljava/lang/Exception;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-nez v1, :cond_1

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/google/android/gms/tasks/Task;->isCanceled()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    invoke-virtual {v0, p1}, Lea/k;->g(Ljava/lang/Throwable;)Z

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    sget v1, Ld9/u;->j:I

    .line 23
    .line 24
    invoke-virtual {p1}, Lcom/google/android/gms/tasks/Task;->getResult()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {v0, p1}, Lea/k;->resumeWith(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_1
    sget p1, Ld9/u;->j:I

    .line 33
    .line 34
    invoke-static {v1}, Lcom/bumptech/glide/d;->D(Ljava/lang/Throwable;)Ld9/t;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {v0, p1}, Lea/k;->resumeWith(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public skip(J)J
    .locals 8

    .line 1
    iget-object v0, p0, Lo3/x;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/io/InputStream;

    .line 4
    .line 5
    const-wide/16 v1, 0x0

    .line 6
    .line 7
    cmp-long v3, p1, v1

    .line 8
    .line 9
    if-gez v3, :cond_0

    .line 10
    .line 11
    return-wide v1

    .line 12
    :cond_0
    move-wide v3, p1

    .line 13
    :goto_0
    cmp-long v5, v3, v1

    .line 14
    .line 15
    if-lez v5, :cond_3

    .line 16
    .line 17
    invoke-virtual {v0, v3, v4}, Ljava/io/InputStream;->skip(J)J

    .line 18
    .line 19
    .line 20
    move-result-wide v5

    .line 21
    cmp-long v7, v5, v1

    .line 22
    .line 23
    if-lez v7, :cond_1

    .line 24
    .line 25
    :goto_1
    sub-long/2addr v3, v5

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    invoke-virtual {v0}, Ljava/io/InputStream;->read()I

    .line 28
    .line 29
    .line 30
    move-result v5

    .line 31
    const/4 v6, -0x1

    .line 32
    if-ne v5, v6, :cond_2

    .line 33
    .line 34
    goto :goto_2

    .line 35
    :cond_2
    const-wide/16 v5, 0x1

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_3
    :goto_2
    sub-long/2addr p1, v3

    .line 39
    return-wide p1
.end method
