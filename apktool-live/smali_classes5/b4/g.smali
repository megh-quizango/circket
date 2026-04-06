.class public final Lb4/g;
.super Landroidx/viewpager/widget/ViewPager$SimpleOnPageChangeListener;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final synthetic a:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;


# direct methods
.method public constructor <init>(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb4/g;->a:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Landroidx/viewpager/widget/ViewPager$SimpleOnPageChangeListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onPageSelected(I)V
    .locals 1

    .line 1
    new-instance p1, Lb4/c;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    invoke-direct {p1, v0}, Lb4/c;-><init>(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lb4/g;->a:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;

    .line 8
    .line 9
    invoke-static {v0, p1}, Lcom/personal/sdk/FlowManage;->showInterstitialView(Landroid/app/Activity;Lcom/personal/sdk/MyCallback;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
