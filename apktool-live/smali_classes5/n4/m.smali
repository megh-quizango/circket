.class public final Ln4/m;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SwipeScreenActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SwipeScreenActivity;I)V
    .locals 0

    .line 1
    iput p2, p0, Ln4/m;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Ln4/m;->k:Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SwipeScreenActivity;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    iget p1, p0, Ln4/m;->j:I

    .line 2
    .line 3
    const/16 v0, 0x1c

    .line 4
    .line 5
    iget-object v1, p0, Ln4/m;->k:Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SwipeScreenActivity;

    .line 6
    .line 7
    packed-switch p1, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SwipeScreenActivity;->s:I

    .line 11
    .line 12
    new-instance p1, La4/g;

    .line 13
    .line 14
    invoke-direct {p1, v1, v0}, La4/g;-><init>(Ljava/lang/Object;I)V

    .line 15
    .line 16
    .line 17
    invoke-static {v1, p1}, Lcom/personal/sdk/FlowManage;->showInterstitialView(Landroid/app/Activity;Lcom/personal/sdk/MyCallback;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :pswitch_0
    iget p1, v1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SwipeScreenActivity;->q:I

    .line 22
    .line 23
    const/4 v2, 0x1

    .line 24
    if-nez p1, :cond_0

    .line 25
    .line 26
    iget-object p1, v1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SwipeScreenActivity;->j:Landroidx/viewpager/widget/ViewPager;

    .line 27
    .line 28
    invoke-virtual {p1, v2}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 v3, 0x2

    .line 33
    if-ne p1, v2, :cond_1

    .line 34
    .line 35
    iget-object p1, v1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SwipeScreenActivity;->j:Landroidx/viewpager/widget/ViewPager;

    .line 36
    .line 37
    invoke-virtual {p1, v3}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    if-ne p1, v3, :cond_2

    .line 42
    .line 43
    new-instance p1, La4/g;

    .line 44
    .line 45
    invoke-direct {p1, v1, v0}, La4/g;-><init>(Ljava/lang/Object;I)V

    .line 46
    .line 47
    .line 48
    invoke-static {v1, p1}, Lcom/personal/sdk/FlowManage;->showInterstitialView(Landroid/app/Activity;Lcom/personal/sdk/MyCallback;)V

    .line 49
    .line 50
    .line 51
    :cond_2
    :goto_0
    return-void

    .line 52
    nop

    .line 53
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
