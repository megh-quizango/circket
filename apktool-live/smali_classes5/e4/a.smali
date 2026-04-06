.class public final synthetic Le4/a;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Ljava/lang/Object;

.field public final synthetic l:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Le4/a;->j:I

    .line 2
    .line 3
    iput-object p2, p0, Le4/a;->l:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Le4/a;->k:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 7

    .line 1
    iget p1, p0, Le4/a;->j:I

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    iget-object v1, p0, Le4/a;->k:Ljava/lang/Object;

    .line 5
    .line 6
    iget-object v2, p0, Le4/a;->l:Ljava/lang/Object;

    .line 7
    .line 8
    packed-switch p1, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    check-cast v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/TournamentListActivity;

    .line 12
    .line 13
    check-cast v1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/TournamentListActivity;

    .line 14
    .line 15
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/TournamentListActivity;->t:I

    .line 16
    .line 17
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 18
    .line 19
    .line 20
    move-result-wide v3

    .line 21
    iget-wide v5, v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/TournamentListActivity;->r:J

    .line 22
    .line 23
    sub-long/2addr v3, v5

    .line 24
    const-wide/16 v5, 0x3e8

    .line 25
    .line 26
    cmp-long p1, v3, v5

    .line 27
    .line 28
    if-gez p1, :cond_0

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_0
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 32
    .line 33
    .line 34
    move-result-wide v3

    .line 35
    iput-wide v3, v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/TournamentListActivity;->r:J

    .line 36
    .line 37
    iget-object p1, v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/TournamentListActivity;->o:Ljava/util/ArrayList;

    .line 38
    .line 39
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    check-cast p1, Lcom/personal/sdk/AnimationViewModel;

    .line 44
    .line 45
    invoke-virtual {p1}, Lcom/personal/sdk/AnimationViewModel;->getAnima_url()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    if-eqz p1, :cond_1

    .line 50
    .line 51
    const-string v3, "http"

    .line 52
    .line 53
    invoke-virtual {p1, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    if-eqz v3, :cond_1

    .line 58
    .line 59
    invoke-static {v1, p1}, Lcom/personal/sdk/FlowManage;->openChromeCustomTabUrl(Landroid/content/Context;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_1
    new-instance v1, Landroid/content/Intent;

    .line 64
    .line 65
    new-instance v3, Ljava/lang/StringBuilder;

    .line 66
    .line 67
    const-string v4, "market://details?id="

    .line 68
    .line 69
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    const-string v3, "android.intent.action.VIEW"

    .line 84
    .line 85
    invoke-direct {v1, v3, p1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v2, v1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 89
    .line 90
    .line 91
    :goto_0
    iget-object p1, v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/TournamentListActivity;->p:Ljava/util/ArrayList;

    .line 92
    .line 93
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    :goto_1
    return-void

    .line 97
    :pswitch_0
    check-cast v2, Le4/e;

    .line 98
    .line 99
    check-cast v1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/CompletedFixture;

    .line 100
    .line 101
    iget-object p1, v2, Le4/e;->a:Landroid/app/Activity;

    .line 102
    .line 103
    new-instance v3, Ld0/c;

    .line 104
    .line 105
    const/4 v4, 0x2

    .line 106
    invoke-direct {v3, v4, v2, v0, v1}, Ld0/c;-><init>(ILjava/lang/Object;ZLjava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    invoke-static {p1, v3}, Lcom/personal/sdk/FlowManage;->showInterstitialView(Landroid/app/Activity;Lcom/personal/sdk/MyCallback;)V

    .line 110
    .line 111
    .line 112
    return-void

    .line 113
    :pswitch_1
    check-cast v2, Le4/c;

    .line 114
    .line 115
    check-cast v1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/CompletedFixture;

    .line 116
    .line 117
    iget-object p1, v2, Le4/c;->a:Landroid/app/Activity;

    .line 118
    .line 119
    new-instance v3, Ld0/c;

    .line 120
    .line 121
    const/4 v4, 0x1

    .line 122
    invoke-direct {v3, v4, v2, v0, v1}, Ld0/c;-><init>(ILjava/lang/Object;ZLjava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    invoke-static {p1, v3}, Lcom/personal/sdk/FlowManage;->showInterstitialView(Landroid/app/Activity;Lcom/personal/sdk/MyCallback;)V

    .line 126
    .line 127
    .line 128
    return-void

    .line 129
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
