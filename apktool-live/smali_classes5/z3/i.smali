.class public final Lz3/i;
.super Landroid/webkit/WebViewClient;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Landroid/app/Activity;


# direct methods
.method public synthetic constructor <init>(Landroid/app/Activity;I)V
    .locals 0

    .line 1
    iput p2, p0, Lz3/i;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lz3/i;->b:Landroid/app/Activity;

    .line 4
    .line 5
    invoke-direct {p0}, Landroid/webkit/WebViewClient;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget p1, p0, Lz3/i;->a:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lz3/i;->b:Landroid/app/Activity;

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
    return-void

    .line 18
    :pswitch_0
    iget-object p1, p0, Lz3/i;->b:Landroid/app/Activity;

    .line 19
    .line 20
    check-cast p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;

    .line 21
    .line 22
    iget-object p2, p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->p:Landroid/widget/ProgressBar;

    .line 23
    .line 24
    const/16 v0, 0x8

    .line 25
    .line 26
    invoke-virtual {p2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 27
    .line 28
    .line 29
    const/4 p2, 0x0

    .line 30
    iput-boolean p2, p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->n:Z

    .line 31
    .line 32
    return-void

    .line 33
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onPageStarted(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V
    .locals 0

    .line 1
    iget p1, p0, Lz3/i;->a:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lz3/i;->b:Landroid/app/Activity;

    .line 7
    .line 8
    check-cast p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;

    .line 9
    .line 10
    iget-object p1, p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/WebLiveStreamingActivity;->k:Landroid/widget/ProgressBar;

    .line 11
    .line 12
    const/4 p2, 0x0

    .line 13
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :pswitch_0
    iget-object p1, p0, Lz3/i;->b:Landroid/app/Activity;

    .line 18
    .line 19
    check-cast p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;

    .line 20
    .line 21
    iget-object p2, p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->p:Landroid/widget/ProgressBar;

    .line 22
    .line 23
    const/4 p3, 0x0

    .line 24
    invoke-virtual {p2, p3}, Landroid/view/View;->setVisibility(I)V

    .line 25
    .line 26
    .line 27
    const/4 p2, 0x1

    .line 28
    iput-boolean p2, p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->n:Z

    .line 29
    .line 30
    return-void

    .line 31
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
