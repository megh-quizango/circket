.class public Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;
.super Landroid/app/Activity;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field public static final synthetic B:I


# instance fields
.field public A:Lz3/n;

.field public j:Landroid/webkit/WebView;

.field public k:Landroid/widget/ProgressBar;

.field public l:Landroidx/media3/ui/PlayerView;

.field public m:Landroidx/media3/exoplayer/ExoPlayer;

.field public n:Landroid/widget/VideoView;

.field public o:Landroid/widget/LinearLayout;

.field public p:Landroid/widget/RelativeLayout;

.field public q:Landroid/widget/RelativeLayout;

.field public r:Landroid/widget/ImageView;

.field public s:Landroid/widget/ImageView;

.field public t:Landroid/widget/ImageView;

.field public u:Landroid/widget/ImageView;

.field public v:Landroid/widget/ImageView;

.field public w:Ljava/lang/String;

.field public x:Ljava/lang/String;

.field public y:Ljava/lang/String;

.field public z:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->z:Z

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->j:Landroid/webkit/WebView;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-string v1, "(function() { var videos = document.querySelectorAll(\'video\');for(var i=0;i<videos.length;i++){videos[i].pause();}})()"

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-virtual {v0, v1, v2}, Landroid/webkit/WebView;->evaluateJavascript(Ljava/lang/String;Landroid/webkit/ValueCallback;)V

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :catch_0
    move-exception v0

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->j:Landroid/webkit/WebView;

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/webkit/WebView;->canGoBack()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->j:Landroid/webkit/WebView;

    .line 25
    .line 26
    invoke-virtual {v0}, Landroid/webkit/WebView;->goBack()V

    .line 27
    .line 28
    .line 29
    :cond_1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->n:Landroid/widget/VideoView;

    .line 30
    .line 31
    invoke-virtual {v0}, Landroid/widget/VideoView;->isPlaying()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->n:Landroid/widget/VideoView;

    .line 38
    .line 39
    invoke-virtual {v0}, Landroid/widget/VideoView;->pause()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 40
    .line 41
    .line 42
    :cond_2
    return-void

    .line 43
    :goto_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public final onBackPressed()V
    .locals 2

    .line 1
    :try_start_0
    invoke-virtual {p0}, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->a()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->j:Landroid/webkit/WebView;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-virtual {v0, v1}, Landroid/webkit/WebView;->clearCache(Z)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->j:Landroid/webkit/WebView;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/webkit/WebView;->clearFormData()V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->j:Landroid/webkit/WebView;

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/webkit/WebView;->clearHistory()V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catch_0
    move-exception v0

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->n:Landroid/widget/VideoView;

    .line 26
    .line 27
    invoke-virtual {v0}, Landroid/widget/VideoView;->isPlaying()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->n:Landroid/widget/VideoView;

    .line 34
    .line 35
    invoke-virtual {v0}, Landroid/widget/VideoView;->stopPlayback()V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->n:Landroid/widget/VideoView;

    .line 39
    .line 40
    invoke-virtual {v0}, Landroid/view/View;->clearFocus()V

    .line 41
    .line 42
    .line 43
    :cond_1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->m:Landroidx/media3/exoplayer/ExoPlayer;

    .line 44
    .line 45
    if-eqz v0, :cond_2

    .line 46
    .line 47
    invoke-interface {v0}, Landroidx/media3/common/Player;->stop()V

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->m:Landroidx/media3/exoplayer/ExoPlayer;

    .line 51
    .line 52
    invoke-interface {v0}, Landroidx/media3/exoplayer/ExoPlayer;->release()V

    .line 53
    .line 54
    .line 55
    :cond_2
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->A:Lz3/n;

    .line 56
    .line 57
    if-eqz v0, :cond_3

    .line 58
    .line 59
    invoke-virtual {v0}, Landroid/os/CountDownTimer;->cancel()V

    .line 60
    .line 61
    .line 62
    const/4 v0, 0x0

    .line 63
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->A:Lz3/n;

    .line 64
    .line 65
    :cond_3
    new-instance v0, Lo3/x;

    .line 66
    .line 67
    const/16 v1, 0x18

    .line 68
    .line 69
    invoke-direct {v0, p0, v1}, Lo3/x;-><init>(Ljava/lang/Object;I)V

    .line 70
    .line 71
    .line 72
    invoke-static {p0, v0}, Lcom/personal/sdk/FlowManage;->showInterstitialBackView(Landroid/app/Activity;Lcom/personal/sdk/MyCallback;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 73
    .line 74
    .line 75
    return-void

    .line 76
    :goto_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 77
    .line 78
    .line 79
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 10

    .line 1
    invoke-super {p0, p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    const/16 v0, 0x400

    .line 9
    .line 10
    invoke-virtual {p1, v0, v0}, Landroid/view/Window;->setFlags(II)V

    .line 11
    .line 12
    .line 13
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$layout;->activity_web_live_streaming:I

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Landroid/app/Activity;->setContentView(I)V

    .line 16
    .line 17
    .line 18
    new-instance p1, Lz3/n;

    .line 19
    .line 20
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Ads_CountDown:Ljava/lang/String;

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    int-to-long v2, v0

    .line 32
    const-wide/32 v4, 0xea60

    .line 33
    .line 34
    .line 35
    mul-long/2addr v2, v4

    .line 36
    invoke-direct {p1, p0, v2, v3}, Lz3/n;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;J)V

    .line 37
    .line 38
    .line 39
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->A:Lz3/n;

    .line 40
    .line 41
    invoke-virtual {p1}, Landroid/os/CountDownTimer;->start()Landroid/os/CountDownTimer;

    .line 42
    .line 43
    .line 44
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->backapp:I

    .line 45
    .line 46
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    check-cast p1, Landroid/widget/ImageView;

    .line 51
    .line 52
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->r:Landroid/widget/ImageView;

    .line 53
    .line 54
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->webview:I

    .line 55
    .line 56
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    check-cast p1, Landroid/webkit/WebView;

    .line 61
    .line 62
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->j:Landroid/webkit/WebView;

    .line 63
    .line 64
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->progressBar:I

    .line 65
    .line 66
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    check-cast p1, Landroid/widget/ProgressBar;

    .line 71
    .line 72
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->k:Landroid/widget/ProgressBar;

    .line 73
    .line 74
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->videoView:I

    .line 75
    .line 76
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    check-cast p1, Landroid/widget/VideoView;

    .line 81
    .line 82
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->n:Landroid/widget/VideoView;

    .line 83
    .line 84
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->llWebView:I

    .line 85
    .line 86
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    check-cast p1, Landroid/widget/LinearLayout;

    .line 91
    .line 92
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->o:Landroid/widget/LinearLayout;

    .line 93
    .line 94
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->llVideoView:I

    .line 95
    .line 96
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    check-cast p1, Landroid/widget/RelativeLayout;

    .line 101
    .line 102
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->p:Landroid/widget/RelativeLayout;

    .line 103
    .line 104
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ivHideChannelLogoRight:I

    .line 105
    .line 106
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    check-cast p1, Landroid/widget/ImageView;

    .line 111
    .line 112
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->s:Landroid/widget/ImageView;

    .line 113
    .line 114
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ivHideChannelLogoLeft:I

    .line 115
    .line 116
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    check-cast p1, Landroid/widget/ImageView;

    .line 121
    .line 122
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->t:Landroid/widget/ImageView;

    .line 123
    .line 124
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ivHideChannelLogoLeftBottom:I

    .line 125
    .line 126
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    check-cast p1, Landroid/widget/ImageView;

    .line 131
    .line 132
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->u:Landroid/widget/ImageView;

    .line 133
    .line 134
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ivHideChannelLogoRightBottom:I

    .line 135
    .line 136
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    check-cast p1, Landroid/widget/ImageView;

    .line 141
    .line 142
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->v:Landroid/widget/ImageView;

    .line 143
    .line 144
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->llExoPlayer:I

    .line 145
    .line 146
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    check-cast p1, Landroid/widget/RelativeLayout;

    .line 151
    .line 152
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->q:Landroid/widget/RelativeLayout;

    .line 153
    .line 154
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->exoplayerView:I

    .line 155
    .line 156
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 157
    .line 158
    .line 159
    move-result-object p1

    .line 160
    check-cast p1, Landroidx/media3/ui/PlayerView;

    .line 161
    .line 162
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->l:Landroidx/media3/ui/PlayerView;

    .line 163
    .line 164
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->r:Landroid/widget/ImageView;

    .line 165
    .line 166
    new-instance v0, Lb4/j;

    .line 167
    .line 168
    const/4 v2, 0x7

    .line 169
    invoke-direct {v0, p0, v2}, Lb4/j;-><init>(Ljava/lang/Object;I)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 180
    .line 181
    .line 182
    move-result-object p1

    .line 183
    if-eqz p1, :cond_0

    .line 184
    .line 185
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    const-string v0, "liveStreamingUrl"

    .line 194
    .line 195
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object p1

    .line 199
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->w:Ljava/lang/String;

    .line 200
    .line 201
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 202
    .line 203
    .line 204
    move-result-object p1

    .line 205
    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 206
    .line 207
    .line 208
    move-result-object p1

    .line 209
    const-string v0, "HideLogo"

    .line 210
    .line 211
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object p1

    .line 215
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->y:Ljava/lang/String;

    .line 216
    .line 217
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 218
    .line 219
    .line 220
    move-result-object p1

    .line 221
    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 222
    .line 223
    .line 224
    move-result-object p1

    .line 225
    const-string v0, "HideLogoBottom"

    .line 226
    .line 227
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object p1

    .line 231
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->x:Ljava/lang/String;

    .line 232
    .line 233
    :cond_0
    sget-object p1, Lcom/personal/sdk/AdConstValue;->Image_Hide_Logo:Ljava/lang/String;

    .line 234
    .line 235
    const-string v0, ""

    .line 236
    .line 237
    invoke-static {p1, v0}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object p1

    .line 241
    const-string v2, "0"

    .line 242
    .line 243
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 244
    .line 245
    .line 246
    move-result p1

    .line 247
    if-nez p1, :cond_1

    .line 248
    .line 249
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 250
    .line 251
    .line 252
    move-result-object p1

    .line 253
    invoke-static {p1}, Lcom/bumptech/glide/c;->e(Landroid/content/Context;)Lcom/bumptech/glide/p;

    .line 254
    .line 255
    .line 256
    move-result-object p1

    .line 257
    sget-object v2, Lcom/personal/sdk/AdConstValue;->Image_Hide_Logo:Ljava/lang/String;

    .line 258
    .line 259
    invoke-static {v2, v0}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    move-result-object v2

    .line 263
    invoke-virtual {p1, v2}, Lcom/bumptech/glide/p;->m(Ljava/lang/String;)Lcom/bumptech/glide/m;

    .line 264
    .line 265
    .line 266
    move-result-object p1

    .line 267
    iget-object v2, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->t:Landroid/widget/ImageView;

    .line 268
    .line 269
    invoke-virtual {p1, v2}, Lcom/bumptech/glide/m;->x(Landroid/widget/ImageView;)V

    .line 270
    .line 271
    .line 272
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 273
    .line 274
    .line 275
    move-result-object p1

    .line 276
    invoke-static {p1}, Lcom/bumptech/glide/c;->e(Landroid/content/Context;)Lcom/bumptech/glide/p;

    .line 277
    .line 278
    .line 279
    move-result-object p1

    .line 280
    sget-object v2, Lcom/personal/sdk/AdConstValue;->Image_Hide_Logo:Ljava/lang/String;

    .line 281
    .line 282
    invoke-static {v2, v0}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object v2

    .line 286
    invoke-virtual {p1, v2}, Lcom/bumptech/glide/p;->m(Ljava/lang/String;)Lcom/bumptech/glide/m;

    .line 287
    .line 288
    .line 289
    move-result-object p1

    .line 290
    iget-object v2, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->u:Landroid/widget/ImageView;

    .line 291
    .line 292
    invoke-virtual {p1, v2}, Lcom/bumptech/glide/m;->x(Landroid/widget/ImageView;)V

    .line 293
    .line 294
    .line 295
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 296
    .line 297
    .line 298
    move-result-object p1

    .line 299
    invoke-static {p1}, Lcom/bumptech/glide/c;->e(Landroid/content/Context;)Lcom/bumptech/glide/p;

    .line 300
    .line 301
    .line 302
    move-result-object p1

    .line 303
    sget-object v2, Lcom/personal/sdk/AdConstValue;->Image_Hide_Logo:Ljava/lang/String;

    .line 304
    .line 305
    invoke-static {v2, v0}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 306
    .line 307
    .line 308
    move-result-object v2

    .line 309
    invoke-virtual {p1, v2}, Lcom/bumptech/glide/p;->m(Ljava/lang/String;)Lcom/bumptech/glide/m;

    .line 310
    .line 311
    .line 312
    move-result-object p1

    .line 313
    iget-object v2, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->s:Landroid/widget/ImageView;

    .line 314
    .line 315
    invoke-virtual {p1, v2}, Lcom/bumptech/glide/m;->x(Landroid/widget/ImageView;)V

    .line 316
    .line 317
    .line 318
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 319
    .line 320
    .line 321
    move-result-object p1

    .line 322
    invoke-static {p1}, Lcom/bumptech/glide/c;->e(Landroid/content/Context;)Lcom/bumptech/glide/p;

    .line 323
    .line 324
    .line 325
    move-result-object p1

    .line 326
    sget-object v2, Lcom/personal/sdk/AdConstValue;->Image_Hide_Logo:Ljava/lang/String;

    .line 327
    .line 328
    invoke-static {v2, v0}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    move-result-object v0

    .line 332
    invoke-virtual {p1, v0}, Lcom/bumptech/glide/p;->m(Ljava/lang/String;)Lcom/bumptech/glide/m;

    .line 333
    .line 334
    .line 335
    move-result-object p1

    .line 336
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->v:Landroid/widget/ImageView;

    .line 337
    .line 338
    invoke-virtual {p1, v0}, Lcom/bumptech/glide/m;->x(Landroid/widget/ImageView;)V

    .line 339
    .line 340
    .line 341
    goto :goto_0

    .line 342
    :cond_1
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 343
    .line 344
    .line 345
    move-result-object p1

    .line 346
    invoke-static {p1}, Lcom/bumptech/glide/c;->e(Landroid/content/Context;)Lcom/bumptech/glide/p;

    .line 347
    .line 348
    .line 349
    move-result-object p1

    .line 350
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->hide_2:I

    .line 351
    .line 352
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 353
    .line 354
    .line 355
    move-result-object v0

    .line 356
    invoke-virtual {p1, v0}, Lcom/bumptech/glide/p;->l(Ljava/lang/Integer;)Lcom/bumptech/glide/m;

    .line 357
    .line 358
    .line 359
    move-result-object p1

    .line 360
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->t:Landroid/widget/ImageView;

    .line 361
    .line 362
    invoke-virtual {p1, v0}, Lcom/bumptech/glide/m;->x(Landroid/widget/ImageView;)V

    .line 363
    .line 364
    .line 365
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 366
    .line 367
    .line 368
    move-result-object p1

    .line 369
    invoke-static {p1}, Lcom/bumptech/glide/c;->e(Landroid/content/Context;)Lcom/bumptech/glide/p;

    .line 370
    .line 371
    .line 372
    move-result-object p1

    .line 373
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->hide_2:I

    .line 374
    .line 375
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 376
    .line 377
    .line 378
    move-result-object v0

    .line 379
    invoke-virtual {p1, v0}, Lcom/bumptech/glide/p;->l(Ljava/lang/Integer;)Lcom/bumptech/glide/m;

    .line 380
    .line 381
    .line 382
    move-result-object p1

    .line 383
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->u:Landroid/widget/ImageView;

    .line 384
    .line 385
    invoke-virtual {p1, v0}, Lcom/bumptech/glide/m;->x(Landroid/widget/ImageView;)V

    .line 386
    .line 387
    .line 388
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 389
    .line 390
    .line 391
    move-result-object p1

    .line 392
    invoke-static {p1}, Lcom/bumptech/glide/c;->e(Landroid/content/Context;)Lcom/bumptech/glide/p;

    .line 393
    .line 394
    .line 395
    move-result-object p1

    .line 396
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->hide_2:I

    .line 397
    .line 398
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 399
    .line 400
    .line 401
    move-result-object v0

    .line 402
    invoke-virtual {p1, v0}, Lcom/bumptech/glide/p;->l(Ljava/lang/Integer;)Lcom/bumptech/glide/m;

    .line 403
    .line 404
    .line 405
    move-result-object p1

    .line 406
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->s:Landroid/widget/ImageView;

    .line 407
    .line 408
    invoke-virtual {p1, v0}, Lcom/bumptech/glide/m;->x(Landroid/widget/ImageView;)V

    .line 409
    .line 410
    .line 411
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 412
    .line 413
    .line 414
    move-result-object p1

    .line 415
    invoke-static {p1}, Lcom/bumptech/glide/c;->e(Landroid/content/Context;)Lcom/bumptech/glide/p;

    .line 416
    .line 417
    .line 418
    move-result-object p1

    .line 419
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->hide_2:I

    .line 420
    .line 421
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 422
    .line 423
    .line 424
    move-result-object v0

    .line 425
    invoke-virtual {p1, v0}, Lcom/bumptech/glide/p;->l(Ljava/lang/Integer;)Lcom/bumptech/glide/m;

    .line 426
    .line 427
    .line 428
    move-result-object p1

    .line 429
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->v:Landroid/widget/ImageView;

    .line 430
    .line 431
    invoke-virtual {p1, v0}, Lcom/bumptech/glide/m;->x(Landroid/widget/ImageView;)V

    .line 432
    .line 433
    .line 434
    :goto_0
    sget-object p1, Lcom/personal/sdk/AdConstValue;->Channel_Logo_Hide:Ljava/lang/String;

    .line 435
    .line 436
    invoke-static {p1, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 437
    .line 438
    .line 439
    move-result-object p1

    .line 440
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 441
    .line 442
    .line 443
    move-result p1

    .line 444
    const-string v0, "3"

    .line 445
    .line 446
    const-string v2, "2"

    .line 447
    .line 448
    const-string v3, "1"

    .line 449
    .line 450
    const/4 v4, -0x1

    .line 451
    const/4 v5, 0x2

    .line 452
    const/4 v6, 0x3

    .line 453
    const/4 v7, 0x1

    .line 454
    const/16 v8, 0x8

    .line 455
    .line 456
    if-ne p1, v7, :cond_2

    .line 457
    .line 458
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->s:Landroid/widget/ImageView;

    .line 459
    .line 460
    invoke-virtual {p1, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 461
    .line 462
    .line 463
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->t:Landroid/widget/ImageView;

    .line 464
    .line 465
    invoke-virtual {p1, v8}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 466
    .line 467
    .line 468
    goto/16 :goto_3

    .line 469
    .line 470
    :cond_2
    sget-object p1, Lcom/personal/sdk/AdConstValue;->Channel_Logo_Hide:Ljava/lang/String;

    .line 471
    .line 472
    invoke-static {p1, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 473
    .line 474
    .line 475
    move-result-object p1

    .line 476
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 477
    .line 478
    .line 479
    move-result p1

    .line 480
    if-ne p1, v5, :cond_3

    .line 481
    .line 482
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->s:Landroid/widget/ImageView;

    .line 483
    .line 484
    invoke-virtual {p1, v8}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 485
    .line 486
    .line 487
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->t:Landroid/widget/ImageView;

    .line 488
    .line 489
    invoke-virtual {p1, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 490
    .line 491
    .line 492
    goto/16 :goto_3

    .line 493
    .line 494
    :cond_3
    sget-object p1, Lcom/personal/sdk/AdConstValue;->Channel_Logo_Hide:Ljava/lang/String;

    .line 495
    .line 496
    invoke-static {p1, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 497
    .line 498
    .line 499
    move-result-object p1

    .line 500
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 501
    .line 502
    .line 503
    move-result p1

    .line 504
    if-ne p1, v6, :cond_4

    .line 505
    .line 506
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->s:Landroid/widget/ImageView;

    .line 507
    .line 508
    invoke-virtual {p1, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 509
    .line 510
    .line 511
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->t:Landroid/widget/ImageView;

    .line 512
    .line 513
    invoke-virtual {p1, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 514
    .line 515
    .line 516
    goto :goto_3

    .line 517
    :cond_4
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->y:Ljava/lang/String;

    .line 518
    .line 519
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 520
    .line 521
    .line 522
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 523
    .line 524
    .line 525
    move-result v9

    .line 526
    packed-switch v9, :pswitch_data_0

    .line 527
    .line 528
    .line 529
    :goto_1
    move p1, v4

    .line 530
    goto :goto_2

    .line 531
    :pswitch_0
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 532
    .line 533
    .line 534
    move-result p1

    .line 535
    if-nez p1, :cond_5

    .line 536
    .line 537
    goto :goto_1

    .line 538
    :cond_5
    move p1, v5

    .line 539
    goto :goto_2

    .line 540
    :pswitch_1
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 541
    .line 542
    .line 543
    move-result p1

    .line 544
    if-nez p1, :cond_6

    .line 545
    .line 546
    goto :goto_1

    .line 547
    :cond_6
    move p1, v7

    .line 548
    goto :goto_2

    .line 549
    :pswitch_2
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 550
    .line 551
    .line 552
    move-result p1

    .line 553
    if-nez p1, :cond_7

    .line 554
    .line 555
    goto :goto_1

    .line 556
    :cond_7
    move p1, v1

    .line 557
    :goto_2
    packed-switch p1, :pswitch_data_1

    .line 558
    .line 559
    .line 560
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->s:Landroid/widget/ImageView;

    .line 561
    .line 562
    invoke-virtual {p1, v8}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 563
    .line 564
    .line 565
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->t:Landroid/widget/ImageView;

    .line 566
    .line 567
    invoke-virtual {p1, v8}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 568
    .line 569
    .line 570
    goto :goto_3

    .line 571
    :pswitch_3
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->s:Landroid/widget/ImageView;

    .line 572
    .line 573
    invoke-virtual {p1, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 574
    .line 575
    .line 576
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->t:Landroid/widget/ImageView;

    .line 577
    .line 578
    invoke-virtual {p1, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 579
    .line 580
    .line 581
    goto :goto_3

    .line 582
    :pswitch_4
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->s:Landroid/widget/ImageView;

    .line 583
    .line 584
    invoke-virtual {p1, v8}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 585
    .line 586
    .line 587
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->t:Landroid/widget/ImageView;

    .line 588
    .line 589
    invoke-virtual {p1, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 590
    .line 591
    .line 592
    goto :goto_3

    .line 593
    :pswitch_5
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->s:Landroid/widget/ImageView;

    .line 594
    .line 595
    invoke-virtual {p1, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 596
    .line 597
    .line 598
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->t:Landroid/widget/ImageView;

    .line 599
    .line 600
    invoke-virtual {p1, v8}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 601
    .line 602
    .line 603
    :goto_3
    sget-object p1, Lcom/personal/sdk/AdConstValue;->Channel_Logo_Hide_Bottom:Ljava/lang/String;

    .line 604
    .line 605
    invoke-static {p1, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 606
    .line 607
    .line 608
    move-result-object p1

    .line 609
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 610
    .line 611
    .line 612
    move-result p1

    .line 613
    if-ne p1, v7, :cond_8

    .line 614
    .line 615
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->v:Landroid/widget/ImageView;

    .line 616
    .line 617
    invoke-virtual {p1, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 618
    .line 619
    .line 620
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->u:Landroid/widget/ImageView;

    .line 621
    .line 622
    invoke-virtual {p1, v8}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 623
    .line 624
    .line 625
    goto/16 :goto_5

    .line 626
    .line 627
    :cond_8
    sget-object p1, Lcom/personal/sdk/AdConstValue;->Channel_Logo_Hide_Bottom:Ljava/lang/String;

    .line 628
    .line 629
    invoke-static {p1, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 630
    .line 631
    .line 632
    move-result-object p1

    .line 633
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 634
    .line 635
    .line 636
    move-result p1

    .line 637
    if-ne p1, v5, :cond_9

    .line 638
    .line 639
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->u:Landroid/widget/ImageView;

    .line 640
    .line 641
    invoke-virtual {p1, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 642
    .line 643
    .line 644
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->v:Landroid/widget/ImageView;

    .line 645
    .line 646
    invoke-virtual {p1, v8}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 647
    .line 648
    .line 649
    goto/16 :goto_5

    .line 650
    .line 651
    :cond_9
    sget-object p1, Lcom/personal/sdk/AdConstValue;->Channel_Logo_Hide_Bottom:Ljava/lang/String;

    .line 652
    .line 653
    invoke-static {p1, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 654
    .line 655
    .line 656
    move-result-object p1

    .line 657
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 658
    .line 659
    .line 660
    move-result p1

    .line 661
    if-ne p1, v6, :cond_a

    .line 662
    .line 663
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->v:Landroid/widget/ImageView;

    .line 664
    .line 665
    invoke-virtual {p1, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 666
    .line 667
    .line 668
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->u:Landroid/widget/ImageView;

    .line 669
    .line 670
    invoke-virtual {p1, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 671
    .line 672
    .line 673
    goto :goto_5

    .line 674
    :cond_a
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->x:Ljava/lang/String;

    .line 675
    .line 676
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 677
    .line 678
    .line 679
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 680
    .line 681
    .line 682
    move-result v9

    .line 683
    packed-switch v9, :pswitch_data_2

    .line 684
    .line 685
    .line 686
    goto :goto_4

    .line 687
    :pswitch_6
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 688
    .line 689
    .line 690
    move-result p1

    .line 691
    if-nez p1, :cond_b

    .line 692
    .line 693
    goto :goto_4

    .line 694
    :cond_b
    move v4, v5

    .line 695
    goto :goto_4

    .line 696
    :pswitch_7
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 697
    .line 698
    .line 699
    move-result p1

    .line 700
    if-nez p1, :cond_c

    .line 701
    .line 702
    goto :goto_4

    .line 703
    :cond_c
    move v4, v7

    .line 704
    goto :goto_4

    .line 705
    :pswitch_8
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 706
    .line 707
    .line 708
    move-result p1

    .line 709
    if-nez p1, :cond_d

    .line 710
    .line 711
    goto :goto_4

    .line 712
    :cond_d
    move v4, v1

    .line 713
    :goto_4
    packed-switch v4, :pswitch_data_3

    .line 714
    .line 715
    .line 716
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->v:Landroid/widget/ImageView;

    .line 717
    .line 718
    invoke-virtual {p1, v8}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 719
    .line 720
    .line 721
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->u:Landroid/widget/ImageView;

    .line 722
    .line 723
    invoke-virtual {p1, v8}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 724
    .line 725
    .line 726
    goto :goto_5

    .line 727
    :pswitch_9
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->v:Landroid/widget/ImageView;

    .line 728
    .line 729
    invoke-virtual {p1, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 730
    .line 731
    .line 732
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->u:Landroid/widget/ImageView;

    .line 733
    .line 734
    invoke-virtual {p1, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 735
    .line 736
    .line 737
    goto :goto_5

    .line 738
    :pswitch_a
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->v:Landroid/widget/ImageView;

    .line 739
    .line 740
    invoke-virtual {p1, v8}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 741
    .line 742
    .line 743
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->u:Landroid/widget/ImageView;

    .line 744
    .line 745
    invoke-virtual {p1, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 746
    .line 747
    .line 748
    goto :goto_5

    .line 749
    :pswitch_b
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->v:Landroid/widget/ImageView;

    .line 750
    .line 751
    invoke-virtual {p1, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 752
    .line 753
    .line 754
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->u:Landroid/widget/ImageView;

    .line 755
    .line 756
    invoke-virtual {p1, v8}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 757
    .line 758
    .line 759
    :goto_5
    sget-object p1, Lcom/personal/sdk/AdConstValue;->App_Streaming_Player_Status:Ljava/lang/String;

    .line 760
    .line 761
    invoke-static {p1, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 762
    .line 763
    .line 764
    move-result-object p1

    .line 765
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 766
    .line 767
    .line 768
    move-result p1

    .line 769
    if-ne p1, v7, :cond_e

    .line 770
    .line 771
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->o:Landroid/widget/LinearLayout;

    .line 772
    .line 773
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 774
    .line 775
    .line 776
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->p:Landroid/widget/RelativeLayout;

    .line 777
    .line 778
    invoke-virtual {p1, v8}, Landroid/view/View;->setVisibility(I)V

    .line 779
    .line 780
    .line 781
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->q:Landroid/widget/RelativeLayout;

    .line 782
    .line 783
    invoke-virtual {p1, v8}, Landroid/view/View;->setVisibility(I)V

    .line 784
    .line 785
    .line 786
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->j:Landroid/webkit/WebView;

    .line 787
    .line 788
    invoke-virtual {p1}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    .line 789
    .line 790
    .line 791
    move-result-object p1

    .line 792
    invoke-virtual {p1, v7}, Landroid/webkit/WebSettings;->setJavaScriptEnabled(Z)V

    .line 793
    .line 794
    .line 795
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->j:Landroid/webkit/WebView;

    .line 796
    .line 797
    new-instance v0, Lz3/i;

    .line 798
    .line 799
    invoke-direct {v0, p0, v7}, Lz3/i;-><init>(Landroid/app/Activity;I)V

    .line 800
    .line 801
    .line 802
    invoke-virtual {p1, v0}, Landroid/webkit/WebView;->setWebViewClient(Landroid/webkit/WebViewClient;)V

    .line 803
    .line 804
    .line 805
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->j:Landroid/webkit/WebView;

    .line 806
    .line 807
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->w:Ljava/lang/String;

    .line 808
    .line 809
    invoke-virtual {p1, v0}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    .line 810
    .line 811
    .line 812
    return-void

    .line 813
    :cond_e
    sget-object p1, Lcom/personal/sdk/AdConstValue;->App_Streaming_Player_Status:Ljava/lang/String;

    .line 814
    .line 815
    invoke-static {p1, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 816
    .line 817
    .line 818
    move-result-object p1

    .line 819
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 820
    .line 821
    .line 822
    move-result p1

    .line 823
    if-ne p1, v5, :cond_f

    .line 824
    .line 825
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->o:Landroid/widget/LinearLayout;

    .line 826
    .line 827
    invoke-virtual {p1, v8}, Landroid/view/View;->setVisibility(I)V

    .line 828
    .line 829
    .line 830
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->q:Landroid/widget/RelativeLayout;

    .line 831
    .line 832
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 833
    .line 834
    .line 835
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->p:Landroid/widget/RelativeLayout;

    .line 836
    .line 837
    invoke-virtual {p1, v8}, Landroid/view/View;->setVisibility(I)V

    .line 838
    .line 839
    .line 840
    new-instance p1, Landroidx/media3/exoplayer/ExoPlayer$Builder;

    .line 841
    .line 842
    invoke-direct {p1, p0}, Landroidx/media3/exoplayer/ExoPlayer$Builder;-><init>(Landroid/content/Context;)V

    .line 843
    .line 844
    .line 845
    invoke-virtual {p1}, Landroidx/media3/exoplayer/ExoPlayer$Builder;->build()Landroidx/media3/exoplayer/ExoPlayer;

    .line 846
    .line 847
    .line 848
    move-result-object p1

    .line 849
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->m:Landroidx/media3/exoplayer/ExoPlayer;

    .line 850
    .line 851
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->l:Landroidx/media3/ui/PlayerView;

    .line 852
    .line 853
    invoke-virtual {v0, p1}, Landroidx/media3/ui/PlayerView;->setPlayer(Landroidx/media3/common/Player;)V

    .line 854
    .line 855
    .line 856
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->w:Ljava/lang/String;

    .line 857
    .line 858
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 859
    .line 860
    .line 861
    move-result-object p1

    .line 862
    invoke-static {p1}, Landroidx/media3/common/MediaItem;->fromUri(Landroid/net/Uri;)Landroidx/media3/common/MediaItem;

    .line 863
    .line 864
    .line 865
    move-result-object p1

    .line 866
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->m:Landroidx/media3/exoplayer/ExoPlayer;

    .line 867
    .line 868
    invoke-interface {v0, p1}, Landroidx/media3/common/Player;->setMediaItem(Landroidx/media3/common/MediaItem;)V

    .line 869
    .line 870
    .line 871
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->m:Landroidx/media3/exoplayer/ExoPlayer;

    .line 872
    .line 873
    new-instance v0, Lz3/m;

    .line 874
    .line 875
    invoke-direct {v0, p0}, Lz3/m;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;)V

    .line 876
    .line 877
    .line 878
    invoke-interface {p1, v0}, Landroidx/media3/common/Player;->addListener(Landroidx/media3/common/Player$Listener;)V

    .line 879
    .line 880
    .line 881
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->m:Landroidx/media3/exoplayer/ExoPlayer;

    .line 882
    .line 883
    invoke-interface {p1}, Landroidx/media3/common/Player;->prepare()V

    .line 884
    .line 885
    .line 886
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->m:Landroidx/media3/exoplayer/ExoPlayer;

    .line 887
    .line 888
    invoke-interface {p1, v7}, Landroidx/media3/common/Player;->setPlayWhenReady(Z)V

    .line 889
    .line 890
    .line 891
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->m:Landroidx/media3/exoplayer/ExoPlayer;

    .line 892
    .line 893
    invoke-interface {p1}, Landroidx/media3/common/Player;->play()V

    .line 894
    .line 895
    .line 896
    return-void

    .line 897
    :cond_f
    sget-object p1, Lcom/personal/sdk/AdConstValue;->App_Streaming_Player_Status:Ljava/lang/String;

    .line 898
    .line 899
    invoke-static {p1, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 900
    .line 901
    .line 902
    move-result-object p1

    .line 903
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 904
    .line 905
    .line 906
    move-result p1

    .line 907
    if-ne p1, v6, :cond_10

    .line 908
    .line 909
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->o:Landroid/widget/LinearLayout;

    .line 910
    .line 911
    invoke-virtual {p1, v8}, Landroid/view/View;->setVisibility(I)V

    .line 912
    .line 913
    .line 914
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->q:Landroid/widget/RelativeLayout;

    .line 915
    .line 916
    invoke-virtual {p1, v8}, Landroid/view/View;->setVisibility(I)V

    .line 917
    .line 918
    .line 919
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->p:Landroid/widget/RelativeLayout;

    .line 920
    .line 921
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 922
    .line 923
    .line 924
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->w:Ljava/lang/String;

    .line 925
    .line 926
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 927
    .line 928
    .line 929
    move-result-object p1

    .line 930
    new-instance v0, Landroid/widget/MediaController;

    .line 931
    .line 932
    invoke-direct {v0, p0}, Landroid/widget/MediaController;-><init>(Landroid/content/Context;)V

    .line 933
    .line 934
    .line 935
    iget-object v2, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->n:Landroid/widget/VideoView;

    .line 936
    .line 937
    invoke-virtual {v0, v2}, Landroid/widget/MediaController;->setAnchorView(Landroid/view/View;)V

    .line 938
    .line 939
    .line 940
    iget-object v2, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->n:Landroid/widget/VideoView;

    .line 941
    .line 942
    invoke-virtual {v2, v0}, Landroid/widget/VideoView;->setMediaController(Landroid/widget/MediaController;)V

    .line 943
    .line 944
    .line 945
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->n:Landroid/widget/VideoView;

    .line 946
    .line 947
    invoke-virtual {v0, p1}, Landroid/widget/VideoView;->setVideoURI(Landroid/net/Uri;)V

    .line 948
    .line 949
    .line 950
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->n:Landroid/widget/VideoView;

    .line 951
    .line 952
    invoke-virtual {p1}, Landroid/view/View;->requestFocus()Z

    .line 953
    .line 954
    .line 955
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->k:Landroid/widget/ProgressBar;

    .line 956
    .line 957
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 958
    .line 959
    .line 960
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->n:Landroid/widget/VideoView;

    .line 961
    .line 962
    new-instance v0, Lz3/d;

    .line 963
    .line 964
    invoke-direct {v0, p0, v7}, Lz3/d;-><init>(Landroid/app/Activity;I)V

    .line 965
    .line 966
    .line 967
    invoke-virtual {p1, v0}, Landroid/widget/VideoView;->setOnPreparedListener(Landroid/media/MediaPlayer$OnPreparedListener;)V

    .line 968
    .line 969
    .line 970
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->n:Landroid/widget/VideoView;

    .line 971
    .line 972
    new-instance v0, Lz3/e;

    .line 973
    .line 974
    invoke-direct {v0, p0, v7}, Lz3/e;-><init>(Landroid/app/Activity;I)V

    .line 975
    .line 976
    .line 977
    invoke-virtual {p1, v0}, Landroid/widget/VideoView;->setOnErrorListener(Landroid/media/MediaPlayer$OnErrorListener;)V

    .line 978
    .line 979
    .line 980
    return-void

    .line 981
    :cond_10
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->w:Ljava/lang/String;

    .line 982
    .line 983
    const-string v0, "market://details?id="

    .line 984
    .line 985
    :try_start_0
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 986
    .line 987
    .line 988
    const-string v1, "http"

    .line 989
    .line 990
    invoke-virtual {p1, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 991
    .line 992
    .line 993
    move-result v1

    .line 994
    if-eqz v1, :cond_11

    .line 995
    .line 996
    invoke-static {p0, p1}, Lcom/personal/sdk/FlowManage;->openChromeCustomTabUrl(Landroid/content/Context;Ljava/lang/String;)V

    .line 997
    .line 998
    .line 999
    return-void

    .line 1000
    :catch_0
    move-exception p1

    .line 1001
    goto :goto_6

    .line 1002
    :cond_11
    new-instance v1, Landroid/content/Intent;

    .line 1003
    .line 1004
    const-string v2, "android.intent.action.VIEW"

    .line 1005
    .line 1006
    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 1007
    .line 1008
    .line 1009
    move-result-object p1

    .line 1010
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 1011
    .line 1012
    .line 1013
    move-result-object p1

    .line 1014
    invoke-direct {v1, v2, p1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 1015
    .line 1016
    .line 1017
    invoke-virtual {p0, v1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 1018
    .line 1019
    .line 1020
    return-void

    .line 1021
    :goto_6
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 1022
    .line 1023
    .line 1024
    return-void

    .line 1025
    :pswitch_data_0
    .packed-switch 0x31
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 1026
    .line 1027
    .line 1028
    .line 1029
    .line 1030
    .line 1031
    .line 1032
    .line 1033
    .line 1034
    .line 1035
    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
    .end packed-switch

    .line 1036
    .line 1037
    .line 1038
    .line 1039
    .line 1040
    .line 1041
    .line 1042
    .line 1043
    .line 1044
    .line 1045
    :pswitch_data_2
    .packed-switch 0x31
        :pswitch_8
        :pswitch_7
        :pswitch_6
    .end packed-switch

    .line 1046
    .line 1047
    .line 1048
    .line 1049
    .line 1050
    .line 1051
    .line 1052
    .line 1053
    .line 1054
    .line 1055
    :pswitch_data_3
    .packed-switch 0x0
        :pswitch_b
        :pswitch_a
        :pswitch_9
    .end packed-switch
.end method

.method public final onDestroy()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->m:Landroidx/media3/exoplayer/ExoPlayer;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-interface {v0}, Landroidx/media3/exoplayer/ExoPlayer;->release()V

    .line 7
    .line 8
    .line 9
    iput-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->m:Landroidx/media3/exoplayer/ExoPlayer;

    .line 10
    .line 11
    :cond_0
    invoke-super {p0}, Landroid/app/Activity;->onDestroy()V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->A:Lz3/n;

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/os/CountDownTimer;->cancel()V

    .line 19
    .line 20
    .line 21
    iput-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->A:Lz3/n;

    .line 22
    .line 23
    :cond_1
    return-void
.end method

.method public final onPause()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onPause()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->m:Landroidx/media3/exoplayer/ExoPlayer;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Landroidx/media3/common/Player;->pause()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final onResume()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->a()V

    .line 5
    .line 6
    .line 7
    return-void
.end method
