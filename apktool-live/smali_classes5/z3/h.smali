.class public final Lz3/h;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lb1/f;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Landroid/app/Activity;


# direct methods
.method public synthetic constructor <init>(Landroid/app/Activity;I)V
    .locals 0

    .line 1
    iput p2, p0, Lz3/h;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lz3/h;->b:Landroid/app/Activity;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget v0, p0, Lz3/h;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Landroid/graphics/drawable/Drawable;

    .line 7
    .line 8
    iget-object p1, p0, Lz3/h;->b:Landroid/app/Activity;

    .line 9
    .line 10
    check-cast p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;

    .line 11
    .line 12
    iget-object p1, p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;->j:Landroid/widget/ProgressBar;

    .line 13
    .line 14
    const/16 v0, 0x8

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :pswitch_0
    check-cast p1, Landroid/graphics/drawable/Drawable;

    .line 21
    .line 22
    iget-object p1, p0, Lz3/h;->b:Landroid/app/Activity;

    .line 23
    .line 24
    check-cast p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;

    .line 25
    .line 26
    iget-object p1, p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->P:Landroid/widget/ProgressBar;

    .line 27
    .line 28
    const/16 v0, 0x8

    .line 29
    .line 30
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    nop

    .line 35
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final b()V
    .locals 3

    .line 1
    iget v0, p0, Lz3/h;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lz3/h;->b:Landroid/app/Activity;

    .line 7
    .line 8
    check-cast v0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;

    .line 9
    .line 10
    iget-object v1, v0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;->j:Landroid/widget/ProgressBar;

    .line 11
    .line 12
    const/16 v2, 0x8

    .line 13
    .line 14
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 15
    .line 16
    .line 17
    invoke-static {v0}, Lcom/bumptech/glide/c;->b(Landroid/content/Context;)Ly0/o;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1, v0}, Ly0/o;->c(Landroidx/fragment/app/FragmentActivity;)Lcom/bumptech/glide/p;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->dk_no_more_banner:I

    .line 26
    .line 27
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v1, v2}, Lcom/bumptech/glide/p;->l(Ljava/lang/Integer;)Lcom/bumptech/glide/m;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    iget-object v0, v0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;->k:Landroid/widget/ImageView;

    .line 36
    .line 37
    invoke-virtual {v1, v0}, Lcom/bumptech/glide/m;->x(Landroid/widget/ImageView;)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :pswitch_0
    iget-object v0, p0, Lz3/h;->b:Landroid/app/Activity;

    .line 42
    .line 43
    check-cast v0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;

    .line 44
    .line 45
    iget-object v1, v0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->P:Landroid/widget/ProgressBar;

    .line 46
    .line 47
    const/16 v2, 0x8

    .line 48
    .line 49
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-static {v1}, Lcom/bumptech/glide/c;->e(Landroid/content/Context;)Lcom/bumptech/glide/p;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->dk_no_more_banner:I

    .line 61
    .line 62
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    invoke-virtual {v1, v2}, Lcom/bumptech/glide/p;->l(Ljava/lang/Integer;)Lcom/bumptech/glide/m;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    iget-object v0, v0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->O:Landroid/widget/ImageView;

    .line 71
    .line 72
    invoke-virtual {v1, v0}, Lcom/bumptech/glide/m;->x(Landroid/widget/ImageView;)V

    .line 73
    .line 74
    .line 75
    return-void

    .line 76
    nop

    .line 77
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
