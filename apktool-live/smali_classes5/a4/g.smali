.class public final La4/g;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lcom/personal/sdk/MyCallback;
.implements Lcom/facebook/ads/internal/api/AdViewParentApi;
.implements Lf2/b;
.implements Lcom/facebook/ads/MediaViewListener;
.implements Lk8/f;
.implements Lk8/n;
.implements Lcom/personal/sdk/getDataListner;
.implements Lp4/i;


# instance fields
.field public final synthetic j:I

.field public k:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, La4/g;->j:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p2, p0, La4/g;->j:I

    iput-object p1, p0, La4/g;->k:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/StringBuilder;Ljava/util/Iterator;)V
    .locals 4

    .line 1
    iget-object v0, p0, La4/g;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lo3/m;

    .line 4
    .line 5
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast v1, Ljava/util/Map$Entry;

    .line 16
    .line 17
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-static {v2}, Lo3/m;->c(Ljava/lang/Object;)Ljava/lang/CharSequence;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 26
    .line 27
    .line 28
    const-string v2, "="

    .line 29
    .line 30
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 31
    .line 32
    .line 33
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-static {v1}, Lo3/m;->c(Ljava/lang/Object;)Ljava/lang/CharSequence;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 42
    .line 43
    .line 44
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-eqz v1, :cond_0

    .line 49
    .line 50
    iget-object v1, v0, Lo3/m;->a:Ljava/lang/String;

    .line 51
    .line 52
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 53
    .line 54
    .line 55
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    check-cast v1, Ljava/util/Map$Entry;

    .line 60
    .line 61
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    invoke-static {v3}, Lo3/m;->c(Ljava/lang/Object;)Ljava/lang/CharSequence;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 73
    .line 74
    .line 75
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-static {v1}, Lo3/m;->c(Ljava/lang/Object;)Ljava/lang/CharSequence;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 84
    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_0
    return-void
.end method

.method public accept(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iget-object p1, p0, La4/g;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p1, Lk8/a;

    .line 4
    .line 5
    invoke-interface {p1}, Lk8/a;->run()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, La4/g;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Ljava/util/List;

    .line 7
    .line 8
    iget-object v0, p0, La4/g;->k:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Ljava/util/Comparator;

    .line 11
    .line 12
    invoke-static {p1, v0}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 13
    .line 14
    .line 15
    return-object p1

    .line 16
    :pswitch_0
    check-cast p1, [Ljava/lang/Object;

    .line 17
    .line 18
    array-length v0, p1

    .line 19
    const/4 v1, 0x2

    .line 20
    if-ne v0, v1, :cond_0

    .line 21
    .line 22
    iget-object v0, p0, La4/g;->k:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v0, Lk8/c;

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    aget-object v1, p1, v1

    .line 28
    .line 29
    const/4 v2, 0x1

    .line 30
    aget-object p1, p1, v2

    .line 31
    .line 32
    invoke-interface {v0, v1, p1}, Lk8/c;->apply(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    return-object p1

    .line 37
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 38
    .line 39
    new-instance v1, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    const-string v2, "Array of size 2 expected but got "

    .line 42
    .line 43
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    array-length p1, p1

    .line 47
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw v0

    .line 58
    nop

    .line 59
    :pswitch_data_0
    .packed-switch 0x10
        :pswitch_0
    .end packed-switch
.end method

.method public b(Lb3/d;)Lb3/d;
    .locals 3

    .line 1
    instance-of v0, p1, Lb3/l;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object p1

    .line 6
    :cond_0
    new-instance v0, Lb3/b;

    .line 7
    .line 8
    iget-object v1, p0, La4/g;->k:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v1, Lb3/i;

    .line 11
    .line 12
    sget-object v2, Lb3/i;->O:Landroid/graphics/Paint;

    .line 13
    .line 14
    invoke-virtual {v1}, Lb3/i;->k()F

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    neg-float v1, v1

    .line 19
    invoke-direct {v0, v1, p1}, Lb3/b;-><init>(FLb3/d;)V

    .line 20
    .line 21
    .line 22
    return-object v0
.end method

.method public c()V
    .locals 2

    .line 1
    const-string v0, "BillingDemo"

    .line 2
    .line 3
    const-string v1, "Service disconnected, retrying..."

    .line 4
    .line 5
    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public callbackCall()V
    .locals 10

    .line 1
    iget v0, p0, La4/g;->j:I

    .line 2
    .line 3
    const-string v1, "isActivityFinishToBack"

    .line 4
    .line 5
    const-class v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/InApp_Purchase_Activity;

    .line 6
    .line 7
    const-string v3, "0"

    .line 8
    .line 9
    const-class v4, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Extra_Country;

    .line 10
    .line 11
    const/4 v5, 0x1

    .line 12
    const-class v6, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/OneStartActivity;

    .line 13
    .line 14
    const/4 v7, 0x0

    .line 15
    const-string v8, "1"

    .line 16
    .line 17
    sparse-switch v0, :sswitch_data_0

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, La4/g;->k:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SwipeScreenActivity;

    .line 23
    .line 24
    iget-object v1, v0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SwipeScreenActivity;->r:Ljava/lang/String;

    .line 25
    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    invoke-virtual {v1, v8}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_0

    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SwipeScreenActivity;->onBackPressed()V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    sget-object v1, Lcom/personal/sdk/AdConstValue;->Extra_Screen_Status:Ljava/lang/String;

    .line 39
    .line 40
    invoke-static {v1, v7}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-ne v1, v5, :cond_1

    .line 49
    .line 50
    new-instance v1, Landroid/content/Intent;

    .line 51
    .line 52
    invoke-direct {v1, v0, v4}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, v1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_1
    new-instance v1, Landroid/content/Intent;

    .line 60
    .line 61
    invoke-direct {v1, v0, v6}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0, v1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 65
    .line 66
    .line 67
    :goto_0
    return-void

    .line 68
    :sswitch_0
    iget-object v0, p0, La4/g;->k:Ljava/lang/Object;

    .line 69
    .line 70
    check-cast v0, Lb4/a;

    .line 71
    .line 72
    iget-object v1, v0, Lb4/a;->k:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast v1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity;

    .line 75
    .line 76
    new-instance v2, Landroid/content/Intent;

    .line 77
    .line 78
    iget-object v0, v0, Lb4/a;->k:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast v0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity;

    .line 81
    .line 82
    const-class v3, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectPlayersActivity;

    .line 83
    .line 84
    invoke-direct {v2, v0, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v1, v2}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 88
    .line 89
    .line 90
    return-void

    .line 91
    :sswitch_1
    iget-object v0, p0, La4/g;->k:Ljava/lang/Object;

    .line 92
    .line 93
    check-cast v0, Lb4/a;

    .line 94
    .line 95
    iget-object v1, v0, Lb4/a;->k:Ljava/lang/Object;

    .line 96
    .line 97
    check-cast v1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectPlayersActivity;

    .line 98
    .line 99
    new-instance v2, Landroid/content/Intent;

    .line 100
    .line 101
    iget-object v0, v0, Lb4/a;->k:Ljava/lang/Object;

    .line 102
    .line 103
    check-cast v0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectPlayersActivity;

    .line 104
    .line 105
    invoke-direct {v2, v0, v6}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v1, v2}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 109
    .line 110
    .line 111
    return-void

    .line 112
    :sswitch_2
    iget-object v0, p0, La4/g;->k:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast v0, La4/g;

    .line 115
    .line 116
    iget-object v0, v0, La4/g;->k:Ljava/lang/Object;

    .line 117
    .line 118
    check-cast v0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;

    .line 119
    .line 120
    sget v9, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->u:I

    .line 121
    .line 122
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 123
    .line 124
    .line 125
    sget-object v9, Lcom/personal/sdk/AdConstValue;->InApp_Purchase_Status:Ljava/lang/String;

    .line 126
    .line 127
    invoke-static {v9, v3}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v9

    .line 131
    invoke-virtual {v9, v8}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 132
    .line 133
    .line 134
    move-result v8

    .line 135
    const-string v9, "2"

    .line 136
    .line 137
    if-eqz v8, :cond_2

    .line 138
    .line 139
    new-instance v3, Landroid/content/Intent;

    .line 140
    .line 141
    invoke-direct {v3, v0, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v3, v1, v9}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    invoke-virtual {v0, v1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 149
    .line 150
    .line 151
    goto :goto_1

    .line 152
    :cond_2
    sget-object v1, Lcom/personal/sdk/AdConstValue;->App_Screen:Ljava/lang/String;

    .line 153
    .line 154
    invoke-static {v1, v3}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    invoke-virtual {v1, v9}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 159
    .line 160
    .line 161
    move-result v1

    .line 162
    if-eqz v1, :cond_3

    .line 163
    .line 164
    new-instance v1, Landroid/content/Intent;

    .line 165
    .line 166
    const-class v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SwipeScreenActivity;

    .line 167
    .line 168
    invoke-direct {v1, v0, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {v0, v1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 172
    .line 173
    .line 174
    goto :goto_1

    .line 175
    :cond_3
    sget-object v1, Lcom/personal/sdk/AdConstValue;->Extra_Screen_Status:Ljava/lang/String;

    .line 176
    .line 177
    invoke-static {v1, v7}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 178
    .line 179
    .line 180
    move-result-object v1

    .line 181
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 182
    .line 183
    .line 184
    move-result v1

    .line 185
    if-ne v1, v5, :cond_4

    .line 186
    .line 187
    new-instance v1, Landroid/content/Intent;

    .line 188
    .line 189
    invoke-direct {v1, v0, v4}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {v0, v1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 193
    .line 194
    .line 195
    goto :goto_1

    .line 196
    :cond_4
    new-instance v1, Landroid/content/Intent;

    .line 197
    .line 198
    invoke-direct {v1, v0, v6}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {v0, v1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 202
    .line 203
    .line 204
    :goto_1
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 205
    .line 206
    .line 207
    return-void

    .line 208
    :sswitch_3
    iget-object v0, p0, La4/g;->k:Ljava/lang/Object;

    .line 209
    .line 210
    check-cast v0, La4/g;

    .line 211
    .line 212
    sget-object v4, Lcom/personal/sdk/AdConstValue;->InApp_Purchase_Status:Ljava/lang/String;

    .line 213
    .line 214
    invoke-static {v4, v3}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v4

    .line 218
    invoke-virtual {v4, v8}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 219
    .line 220
    .line 221
    move-result v4

    .line 222
    if-eqz v4, :cond_5

    .line 223
    .line 224
    iget-object v3, v0, La4/g;->k:Ljava/lang/Object;

    .line 225
    .line 226
    check-cast v3, Ln4/d;

    .line 227
    .line 228
    iget-object v3, v3, Ln4/d;->k:Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/OneStartActivity;

    .line 229
    .line 230
    new-instance v4, Landroid/content/Intent;

    .line 231
    .line 232
    iget-object v0, v0, La4/g;->k:Ljava/lang/Object;

    .line 233
    .line 234
    check-cast v0, Ln4/d;

    .line 235
    .line 236
    iget-object v0, v0, Ln4/d;->k:Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/OneStartActivity;

    .line 237
    .line 238
    invoke-direct {v4, v0, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 239
    .line 240
    .line 241
    invoke-virtual {v4, v1, v8}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 242
    .line 243
    .line 244
    move-result-object v0

    .line 245
    invoke-virtual {v3, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 246
    .line 247
    .line 248
    goto :goto_2

    .line 249
    :cond_5
    sget-object v1, Lcom/personal/sdk/AdConstValue;->Start_Screen_Status:Ljava/lang/String;

    .line 250
    .line 251
    invoke-static {v1, v3}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object v1

    .line 255
    invoke-virtual {v1, v8}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 256
    .line 257
    .line 258
    move-result v1

    .line 259
    if-eqz v1, :cond_6

    .line 260
    .line 261
    iget-object v1, v0, La4/g;->k:Ljava/lang/Object;

    .line 262
    .line 263
    check-cast v1, Ln4/d;

    .line 264
    .line 265
    iget-object v1, v1, Ln4/d;->k:Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/OneStartActivity;

    .line 266
    .line 267
    new-instance v2, Landroid/content/Intent;

    .line 268
    .line 269
    iget-object v0, v0, La4/g;->k:Ljava/lang/Object;

    .line 270
    .line 271
    check-cast v0, Ln4/d;

    .line 272
    .line 273
    iget-object v0, v0, Ln4/d;->k:Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/OneStartActivity;

    .line 274
    .line 275
    const-class v3, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FirstPageActivity;

    .line 276
    .line 277
    invoke-direct {v2, v0, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 278
    .line 279
    .line 280
    invoke-virtual {v1, v2}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 281
    .line 282
    .line 283
    goto :goto_2

    .line 284
    :cond_6
    iget-object v1, v0, La4/g;->k:Ljava/lang/Object;

    .line 285
    .line 286
    check-cast v1, Ln4/d;

    .line 287
    .line 288
    iget-object v1, v1, Ln4/d;->k:Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/OneStartActivity;

    .line 289
    .line 290
    new-instance v2, Landroid/content/Intent;

    .line 291
    .line 292
    iget-object v0, v0, La4/g;->k:Ljava/lang/Object;

    .line 293
    .line 294
    check-cast v0, Ln4/d;

    .line 295
    .line 296
    iget-object v0, v0, Ln4/d;->k:Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/OneStartActivity;

    .line 297
    .line 298
    const-class v3, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;

    .line 299
    .line 300
    invoke-direct {v2, v0, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 301
    .line 302
    .line 303
    invoke-virtual {v1, v2}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 304
    .line 305
    .line 306
    :goto_2
    return-void

    .line 307
    :sswitch_4
    iget-object v0, p0, La4/g;->k:Ljava/lang/Object;

    .line 308
    .line 309
    check-cast v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;

    .line 310
    .line 311
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 312
    .line 313
    .line 314
    return-void

    .line 315
    :sswitch_5
    iget-object v0, p0, La4/g;->k:Ljava/lang/Object;

    .line 316
    .line 317
    check-cast v0, La4/n;

    .line 318
    .line 319
    iget-object v1, v0, La4/n;->k:La4/o;

    .line 320
    .line 321
    iget-object v1, v1, La4/o;->a:Landroid/app/Activity;

    .line 322
    .line 323
    new-instance v2, Landroid/content/Intent;

    .line 324
    .line 325
    iget-object v3, v0, La4/n;->k:La4/o;

    .line 326
    .line 327
    iget-object v3, v3, La4/o;->a:Landroid/app/Activity;

    .line 328
    .line 329
    const-class v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;

    .line 330
    .line 331
    invoke-direct {v2, v3, v4}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 332
    .line 333
    .line 334
    new-instance v3, Ljava/util/ArrayList;

    .line 335
    .line 336
    iget-object v4, v0, La4/n;->j:Lcom/livecricket/matchupdate/fastcricketscore/Models/MatchModel;

    .line 337
    .line 338
    invoke-virtual {v4}, Lcom/livecricket/matchupdate/fastcricketscore/Models/MatchModel;->getUrls()Ljava/util/List;

    .line 339
    .line 340
    .line 341
    move-result-object v4

    .line 342
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 343
    .line 344
    .line 345
    const-string v4, "url_list"

    .line 346
    .line 347
    invoke-virtual {v2, v4, v3}, Landroid/content/Intent;->putParcelableArrayListExtra(Ljava/lang/String;Ljava/util/ArrayList;)Landroid/content/Intent;

    .line 348
    .line 349
    .line 350
    move-result-object v2

    .line 351
    iget-object v3, v0, La4/n;->j:Lcom/livecricket/matchupdate/fastcricketscore/Models/MatchModel;

    .line 352
    .line 353
    invoke-virtual {v3}, Lcom/livecricket/matchupdate/fastcricketscore/Models/MatchModel;->getMatch_name()Ljava/lang/String;

    .line 354
    .line 355
    .line 356
    move-result-object v3

    .line 357
    const-string v4, "league_name"

    .line 358
    .line 359
    invoke-virtual {v2, v4, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 360
    .line 361
    .line 362
    move-result-object v2

    .line 363
    iget-object v0, v0, La4/n;->j:Lcom/livecricket/matchupdate/fastcricketscore/Models/MatchModel;

    .line 364
    .line 365
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/Models/MatchModel;->getBanner()Ljava/lang/String;

    .line 366
    .line 367
    .line 368
    move-result-object v0

    .line 369
    const-string v3, "league_banner"

    .line 370
    .line 371
    invoke-virtual {v2, v3, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 372
    .line 373
    .line 374
    move-result-object v0

    .line 375
    invoke-virtual {v1, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 376
    .line 377
    .line 378
    return-void

    .line 379
    :sswitch_6
    iget-object v0, p0, La4/g;->k:Ljava/lang/Object;

    .line 380
    .line 381
    check-cast v0, La4/j;

    .line 382
    .line 383
    iget-object v1, v0, La4/j;->k:La4/k;

    .line 384
    .line 385
    iget-object v1, v1, La4/k;->b:Landroid/app/Activity;

    .line 386
    .line 387
    new-instance v2, Landroid/content/Intent;

    .line 388
    .line 389
    iget-object v3, v0, La4/j;->k:La4/k;

    .line 390
    .line 391
    iget-object v3, v3, La4/k;->b:Landroid/app/Activity;

    .line 392
    .line 393
    const-class v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionViewActivity;

    .line 394
    .line 395
    invoke-direct {v2, v3, v4}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 396
    .line 397
    .line 398
    iget-object v3, v0, La4/j;->k:La4/k;

    .line 399
    .line 400
    iget-object v3, v3, La4/k;->a:[Ljava/lang/String;

    .line 401
    .line 402
    iget v4, v0, La4/j;->j:I

    .line 403
    .line 404
    aget-object v3, v3, v4

    .line 405
    .line 406
    const-string v4, "prediction_image"

    .line 407
    .line 408
    invoke-virtual {v2, v4, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 409
    .line 410
    .line 411
    move-result-object v2

    .line 412
    iget-object v0, v0, La4/j;->k:La4/k;

    .line 413
    .line 414
    iget-object v0, v0, La4/k;->c:Ljava/lang/String;

    .line 415
    .line 416
    const-string v3, "prediction_name"

    .line 417
    .line 418
    invoke-virtual {v2, v3, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 419
    .line 420
    .line 421
    move-result-object v0

    .line 422
    invoke-virtual {v1, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 423
    .line 424
    .line 425
    return-void

    .line 426
    :sswitch_7
    new-instance v0, Ljava/lang/StringBuilder;

    .line 427
    .line 428
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 429
    .line 430
    .line 431
    iget-object v1, p0, La4/g;->k:Ljava/lang/Object;

    .line 432
    .line 433
    check-cast v1, La4/h;

    .line 434
    .line 435
    iget-object v2, v1, La4/h;->k:La4/i;

    .line 436
    .line 437
    iget-object v2, v2, La4/i;->a:Ljava/util/List;

    .line 438
    .line 439
    iget v3, v1, La4/h;->j:I

    .line 440
    .line 441
    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 442
    .line 443
    .line 444
    move-result-object v2

    .line 445
    check-cast v2, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_ResultDatum;

    .line 446
    .line 447
    invoke-virtual {v2}, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_ResultDatum;->getTeam1data()Ljava/util/List;

    .line 448
    .line 449
    .line 450
    move-result-object v2

    .line 451
    invoke-interface {v2, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 452
    .line 453
    .line 454
    move-result-object v2

    .line 455
    check-cast v2, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_Team1datum;

    .line 456
    .line 457
    invoke-virtual {v2}, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_Team1datum;->getTeamName()Ljava/lang/String;

    .line 458
    .line 459
    .line 460
    move-result-object v2

    .line 461
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 462
    .line 463
    .line 464
    const-string v2, " vs "

    .line 465
    .line 466
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 467
    .line 468
    .line 469
    iget-object v2, v1, La4/h;->k:La4/i;

    .line 470
    .line 471
    iget-object v2, v2, La4/i;->a:Ljava/util/List;

    .line 472
    .line 473
    iget v3, v1, La4/h;->j:I

    .line 474
    .line 475
    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 476
    .line 477
    .line 478
    move-result-object v2

    .line 479
    check-cast v2, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_ResultDatum;

    .line 480
    .line 481
    invoke-virtual {v2}, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_ResultDatum;->getTeam2data()Ljava/util/List;

    .line 482
    .line 483
    .line 484
    move-result-object v2

    .line 485
    invoke-interface {v2, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 486
    .line 487
    .line 488
    move-result-object v2

    .line 489
    check-cast v2, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_Team2datum;

    .line 490
    .line 491
    invoke-virtual {v2}, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_Team2datum;->getTeamName()Ljava/lang/String;

    .line 492
    .line 493
    .line 494
    move-result-object v2

    .line 495
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 496
    .line 497
    .line 498
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 499
    .line 500
    .line 501
    move-result-object v0

    .line 502
    iget-object v2, v1, La4/h;->k:La4/i;

    .line 503
    .line 504
    iget-object v2, v2, La4/i;->b:Landroid/app/Activity;

    .line 505
    .line 506
    new-instance v3, Landroid/content/Intent;

    .line 507
    .line 508
    iget-object v4, v1, La4/h;->k:La4/i;

    .line 509
    .line 510
    iget-object v4, v4, La4/i;->b:Landroid/app/Activity;

    .line 511
    .line 512
    const-class v5, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionListActivity;

    .line 513
    .line 514
    invoke-direct {v3, v4, v5}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 515
    .line 516
    .line 517
    iget-object v4, v1, La4/h;->k:La4/i;

    .line 518
    .line 519
    iget-object v4, v4, La4/i;->a:Ljava/util/List;

    .line 520
    .line 521
    iget v1, v1, La4/h;->j:I

    .line 522
    .line 523
    invoke-interface {v4, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 524
    .line 525
    .line 526
    move-result-object v1

    .line 527
    check-cast v1, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_ResultDatum;

    .line 528
    .line 529
    invoke-virtual {v1}, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_ResultDatum;->getPredictionImg()Ljava/lang/String;

    .line 530
    .line 531
    .line 532
    move-result-object v1

    .line 533
    const-string v4, "prediction_list"

    .line 534
    .line 535
    invoke-virtual {v3, v4, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 536
    .line 537
    .line 538
    move-result-object v1

    .line 539
    const-string v3, "prediction_title"

    .line 540
    .line 541
    invoke-virtual {v1, v3, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 542
    .line 543
    .line 544
    move-result-object v0

    .line 545
    invoke-virtual {v2, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 546
    .line 547
    .line 548
    return-void

    .line 549
    :sswitch_data_0
    .sparse-switch
        0x0 -> :sswitch_7
        0x1 -> :sswitch_6
        0x2 -> :sswitch_5
        0x5 -> :sswitch_4
        0x15 -> :sswitch_3
        0x18 -> :sswitch_2
        0x1a -> :sswitch_1
        0x1b -> :sswitch_0
    .end sparse-switch
.end method

.method public d()V
    .locals 3

    .line 1
    iget v0, p0, La4/g;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, La4/g;->k:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;

    .line 9
    .line 10
    new-instance v1, La4/g;

    .line 11
    .line 12
    const/16 v2, 0x18

    .line 13
    .line 14
    invoke-direct {v1, p0, v2}, La4/g;-><init>(Ljava/lang/Object;I)V

    .line 15
    .line 16
    .line 17
    invoke-static {v0, v1}, Lcom/personal/sdk/FlowManage;->showInterstitialView(Landroid/app/Activity;Lcom/personal/sdk/MyCallback;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :pswitch_0
    iget-object v0, p0, La4/g;->k:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v0, Ln4/d;

    .line 24
    .line 25
    iget-object v0, v0, Ln4/d;->k:Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/OneStartActivity;

    .line 26
    .line 27
    new-instance v1, La4/g;

    .line 28
    .line 29
    const/16 v2, 0x15

    .line 30
    .line 31
    invoke-direct {v1, p0, v2}, La4/g;-><init>(Ljava/lang/Object;I)V

    .line 32
    .line 33
    .line 34
    invoke-static {v0, v1}, Lcom/personal/sdk/FlowManage;->showInterstitialView(Landroid/app/Activity;Lcom/personal/sdk/MyCallback;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    nop

    .line 39
    :pswitch_data_0
    .packed-switch 0x16
        :pswitch_0
    .end packed-switch
.end method

.method public e(Lg0/h;)V
    .locals 8

    .line 1
    iget v0, p1, Lg0/h;->a:I

    .line 2
    .line 3
    const-string v1, "BillingDemo"

    .line 4
    .line 5
    if-nez v0, :cond_6

    .line 6
    .line 7
    const-string p1, "Billing client ready"

    .line 8
    .line 9
    invoke-static {v1, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, La4/g;->k:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast p1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/InApp_Purchase_Activity;

    .line 15
    .line 16
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/InApp_Purchase_Activity;->m:I

    .line 17
    .line 18
    new-instance v0, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    new-instance v1, Lg0/n;

    .line 24
    .line 25
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 26
    .line 27
    .line 28
    sget-object v2, Lcom/personal/sdk/AdConstValue;->InApp_Purchase_Product_Id:Ljava/lang/String;

    .line 29
    .line 30
    const-string v3, ""

    .line 31
    .line 32
    invoke-static {v2, v3}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    iput-object v2, v1, Lg0/n;->j:Ljava/lang/String;

    .line 37
    .line 38
    const-string v3, "inapp"

    .line 39
    .line 40
    iput-object v3, v1, Lg0/n;->k:Ljava/lang/String;

    .line 41
    .line 42
    if-eqz v2, :cond_5

    .line 43
    .line 44
    new-instance v2, Lg0/o;

    .line 45
    .line 46
    invoke-direct {v2, v1}, Lg0/o;-><init>(Lg0/n;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    new-instance v1, La4/g;

    .line 53
    .line 54
    const/16 v2, 0x8

    .line 55
    .line 56
    invoke-direct {v1, v2}, La4/g;-><init>(I)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    if-nez v2, :cond_4

    .line 64
    .line 65
    new-instance v2, Ljava/util/HashSet;

    .line 66
    .line 67
    invoke-direct {v2}, Ljava/util/HashSet;-><init>()V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 71
    .line 72
    .line 73
    move-result v3

    .line 74
    const/4 v4, 0x0

    .line 75
    :cond_0
    :goto_0
    if-ge v4, v3, :cond_1

    .line 76
    .line 77
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v5

    .line 81
    add-int/lit8 v4, v4, 0x1

    .line 82
    .line 83
    check-cast v5, Lg0/o;

    .line 84
    .line 85
    iget-object v6, v5, Lg0/o;->b:Ljava/lang/String;

    .line 86
    .line 87
    const-string v7, "play_pass_subs"

    .line 88
    .line 89
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v6

    .line 93
    if-nez v6, :cond_0

    .line 94
    .line 95
    iget-object v5, v5, Lg0/o;->b:Ljava/lang/String;

    .line 96
    .line 97
    invoke-virtual {v2, v5}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_1
    invoke-virtual {v2}, Ljava/util/HashSet;->size()I

    .line 102
    .line 103
    .line 104
    move-result v2

    .line 105
    const/4 v3, 0x1

    .line 106
    if-gt v2, v3, :cond_3

    .line 107
    .line 108
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/zzbw;->zzj(Ljava/util/Collection;)Lcom/google/android/gms/internal/play_billing/zzbw;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    iput-object v0, v1, La4/g;->k:Ljava/lang/Object;

    .line 113
    .line 114
    if-eqz v0, :cond_2

    .line 115
    .line 116
    new-instance v0, Lg0/p;

    .line 117
    .line 118
    invoke-direct {v0, v1}, Lg0/p;-><init>(La4/g;)V

    .line 119
    .line 120
    .line 121
    iget-object v1, p1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/InApp_Purchase_Activity;->j:Lg0/e;

    .line 122
    .line 123
    new-instance v2, Ln4/c;

    .line 124
    .line 125
    invoke-direct {v2, p1}, Ln4/c;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/InApp_Purchase_Activity;)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v1, v0, v2}, Lg0/e;->c(Lg0/p;Lg0/l;)V

    .line 129
    .line 130
    .line 131
    return-void

    .line 132
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 133
    .line 134
    const-string v0, "Product list must be set to a non empty list."

    .line 135
    .line 136
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    throw p1

    .line 140
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 141
    .line 142
    const-string v0, "All products should be of the same product type."

    .line 143
    .line 144
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    throw p1

    .line 148
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 149
    .line 150
    const-string v0, "Product list cannot be empty."

    .line 151
    .line 152
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    throw p1

    .line 156
    :cond_5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 157
    .line 158
    const-string v0, "Product id must be provided."

    .line 159
    .line 160
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    throw p1

    .line 164
    :cond_6
    new-instance v0, Ljava/lang/StringBuilder;

    .line 165
    .line 166
    const-string v2, "Billing setup failed: "

    .line 167
    .line 168
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    iget-object p1, p1, Lg0/h;->c:Ljava/lang/String;

    .line 172
    .line 173
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object p1

    .line 180
    invoke-static {v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 181
    .line 182
    .line 183
    return-void
.end method

.method public f()V
    .locals 2

    .line 1
    iget-object v0, p0, La4/g;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentScoreCard;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->isAdded()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-virtual {v0, v1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentScoreCard;->c(Z)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public onComplete(Lcom/facebook/ads/MediaView;)V
    .locals 0

    .line 1
    iget-object p1, p0, La4/g;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p1, Lj1/c;

    .line 4
    .line 5
    iget-object p1, p1, Lj1/c;->c:Lcom/google/android/gms/ads/mediation/MediationNativeAdCallback;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-interface {p1}, Lcom/google/android/gms/ads/mediation/MediationNativeAdCallback;->onVideoComplete()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 1

    .line 1
    iget-object v0, p0, La4/g;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lcom/facebook/ads/AdView;

    .line 4
    .line 5
    invoke-static {v0, p1}, Lcom/facebook/ads/AdView;->access$001(Lcom/facebook/ads/AdView;Landroid/content/res/Configuration;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onEnterFullscreen(Lcom/facebook/ads/MediaView;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onExitFullscreen(Lcom/facebook/ads/MediaView;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onFullscreenBackground(Lcom/facebook/ads/MediaView;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onFullscreenForeground(Lcom/facebook/ads/MediaView;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onPause(Lcom/facebook/ads/MediaView;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onPlay(Lcom/facebook/ads/MediaView;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onSuccess()Lcom/personal/sdk/MyCallback;
    .locals 3

    .line 1
    iget-object v0, p0, La4/g;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Ad_SplashActivity;

    .line 4
    .line 5
    const-string v1, "isLanguageType"

    .line 6
    .line 7
    const-string v2, "en"

    .line 8
    .line 9
    invoke-static {v1, v2}, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/X_Utils/AppSharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v0, v1}, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Ad_SplashActivity;->setLocale(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Ad_SplashActivity;->s(Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Ad_SplashActivity;)V

    .line 17
    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    return-object v0
.end method

.method public onVolumeChange(Lcom/facebook/ads/MediaView;F)V
    .locals 0

    .line 1
    return-void
.end method
