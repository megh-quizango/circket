.class public final synthetic Lz3/e;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroid/media/MediaPlayer$OnErrorListener;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Landroid/app/Activity;


# direct methods
.method public synthetic constructor <init>(Landroid/app/Activity;I)V
    .locals 0

    .line 1
    iput p2, p0, Lz3/e;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Lz3/e;->k:Landroid/app/Activity;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onError(Landroid/media/MediaPlayer;II)Z
    .locals 0

    .line 1
    iget p1, p0, Lz3/e;->j:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lz3/e;->k:Landroid/app/Activity;

    .line 7
    .line 8
    check-cast p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;

    .line 9
    .line 10
    iget-object p1, p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->k:Landroid/widget/ProgressBar;

    .line 11
    .line 12
    const/16 p2, 0x8

    .line 13
    .line 14
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 15
    .line 16
    .line 17
    :goto_0
    const/4 p1, 0x1

    .line 18
    return p1

    .line 19
    :pswitch_0
    iget-object p1, p0, Lz3/e;->k:Landroid/app/Activity;

    .line 20
    .line 21
    check-cast p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;

    .line 22
    .line 23
    iget-object p2, p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->p:Landroid/widget/ProgressBar;

    .line 24
    .line 25
    const/16 p3, 0x8

    .line 26
    .line 27
    invoke-virtual {p2, p3}, Landroid/view/View;->setVisibility(I)V

    .line 28
    .line 29
    .line 30
    const/4 p2, 0x0

    .line 31
    iput-boolean p2, p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->n:Z

    .line 32
    .line 33
    goto :goto_0

    .line 34
    nop

    .line 35
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
