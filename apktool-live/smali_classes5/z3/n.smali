.class public final Lz3/n;
.super Landroid/os/CountDownTimer;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final synthetic a:Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;


# direct methods
.method public constructor <init>(Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;J)V
    .locals 2

    .line 1
    iput-object p1, p0, Lz3/n;->a:Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;

    .line 2
    .line 3
    const-wide/16 v0, 0x3e8

    .line 4
    .line 5
    invoke-direct {p0, p2, p3, v0, v1}, Landroid/os/CountDownTimer;-><init>(JJ)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onFinish()V
    .locals 3

    .line 1
    iget-object v0, p0, Lz3/n;->a:Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;

    .line 2
    .line 3
    iget-boolean v1, v0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->z:Z

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    sget-object v1, Lcom/personal/sdk/AdConstValue;->Ads_CountDown:Ljava/lang/String;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-static {v1, v2}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    const/4 v2, 0x1

    .line 19
    if-lt v1, v2, :cond_0

    .line 20
    .line 21
    iput-boolean v2, v0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->z:Z

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->a()V

    .line 24
    .line 25
    .line 26
    new-instance v1, Lo3/x;

    .line 27
    .line 28
    const/16 v2, 0x17

    .line 29
    .line 30
    invoke-direct {v1, p0, v2}, Lo3/x;-><init>(Ljava/lang/Object;I)V

    .line 31
    .line 32
    .line 33
    invoke-static {v0, v1}, Lcom/personal/sdk/FlowManage;->showRewardedVideoView(Landroid/app/Activity;Lcom/personal/sdk/MyCallback;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    return-void
.end method

.method public final onTick(J)V
    .locals 2

    .line 1
    const-wide/16 v0, 0x3e8

    .line 2
    .line 3
    div-long/2addr p1, v0

    .line 4
    new-instance v0, Ljava/lang/StringBuilder;

    .line 5
    .line 6
    const-string v1, "onTick: Time left: "

    .line 7
    .line 8
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    const-string p1, "s"

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    const-string p2, "Tiger"

    .line 24
    .line 25
    invoke-static {p2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 26
    .line 27
    .line 28
    return-void
.end method
