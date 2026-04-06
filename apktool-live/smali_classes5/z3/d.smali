.class public final synthetic Lz3/d;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroid/media/MediaPlayer$OnPreparedListener;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Landroid/app/Activity;


# direct methods
.method public synthetic constructor <init>(Landroid/app/Activity;I)V
    .locals 0

    .line 1
    iput p2, p0, Lz3/d;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Lz3/d;->k:Landroid/app/Activity;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onPrepared(Landroid/media/MediaPlayer;)V
    .locals 2

    .line 1
    iget p1, p0, Lz3/d;->j:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lz3/d;->k:Landroid/app/Activity;

    .line 7
    .line 8
    check-cast p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;

    .line 9
    .line 10
    iget-object v0, p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->k:Landroid/widget/ProgressBar;

    .line 11
    .line 12
    const/16 v1, 0x8

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 15
    .line 16
    .line 17
    iget-object p1, p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->n:Landroid/widget/VideoView;

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/widget/VideoView;->start()V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :pswitch_0
    iget-object p1, p0, Lz3/d;->k:Landroid/app/Activity;

    .line 24
    .line 25
    check-cast p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;

    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    iput-boolean v0, p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->n:Z

    .line 29
    .line 30
    iget-object v0, p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->p:Landroid/widget/ProgressBar;

    .line 31
    .line 32
    const/16 v1, 0x8

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 35
    .line 36
    .line 37
    iget-object p1, p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->q:Landroid/widget/VideoView;

    .line 38
    .line 39
    invoke-virtual {p1}, Landroid/widget/VideoView;->start()V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
