.class public final synthetic Lq/a;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lq/a;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Lq/a;->k:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget v0, p0, Lq/a;->j:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    iget-object v2, p0, Lq/a;->k:Ljava/lang/Object;

    .line 5
    .line 6
    packed-switch v0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    check-cast v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/TournamentListActivity;

    .line 10
    .line 11
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/TournamentListActivity;->t:I

    .line 12
    .line 13
    invoke-virtual {v2, v1}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :pswitch_0
    check-cast v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionViewActivity;

    .line 18
    .line 19
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionViewActivity;->s:I

    .line 20
    .line 21
    invoke-virtual {v2, v1}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :pswitch_1
    check-cast v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionListActivity;

    .line 26
    .line 27
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionListActivity;->t:I

    .line 28
    .line 29
    invoke-virtual {v2, v1}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :pswitch_2
    check-cast v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;

    .line 34
    .line 35
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/NoLiveStreamingActivity;->t:I

    .line 36
    .line 37
    invoke-virtual {v2, v1}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :pswitch_3
    check-cast v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;

    .line 42
    .line 43
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->e0:I

    .line 44
    .line 45
    invoke-virtual {v2, v1}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :pswitch_4
    check-cast v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FirstPageActivity;

    .line 50
    .line 51
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FirstPageActivity;->o:I

    .line 52
    .line 53
    invoke-virtual {v2, v1}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :pswitch_5
    check-cast v2, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;

    .line 58
    .line 59
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;->r:I

    .line 60
    .line 61
    invoke-virtual {v2, v1}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :pswitch_6
    check-cast v2, Lu2/f;

    .line 66
    .line 67
    invoke-virtual {v2, v1}, Lu2/f;->a(Z)V

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :pswitch_7
    check-cast v2, Lt1/l;

    .line 72
    .line 73
    iget-object v0, v2, Lt1/l;->d:Lv1/c;

    .line 74
    .line 75
    new-instance v1, Lt1/i;

    .line 76
    .line 77
    const/4 v3, 0x2

    .line 78
    invoke-direct {v1, v2, v3}, Lt1/i;-><init>(Ljava/lang/Object;I)V

    .line 79
    .line 80
    .line 81
    check-cast v0, Lu1/o;

    .line 82
    .line 83
    invoke-virtual {v0, v1}, Lu1/o;->f(Lv1/b;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    return-void

    .line 87
    :pswitch_8
    check-cast v2, Lr/d0;

    .line 88
    .line 89
    sget-object v0, Lr/d0;->e:Ljava/util/concurrent/Executor;

    .line 90
    .line 91
    invoke-virtual {v2}, Lr/d0;->c()V

    .line 92
    .line 93
    .line 94
    return-void

    .line 95
    :pswitch_9
    check-cast v2, Ljava/io/ByteArrayInputStream;

    .line 96
    .line 97
    invoke-static {v2}, Le0/l;->b(Ljava/io/Closeable;)V

    .line 98
    .line 99
    .line 100
    return-void

    .line 101
    :pswitch_a
    check-cast v2, Landroidx/work/impl/workers/ConstraintTrackingWorker;

    .line 102
    .line 103
    invoke-static {v2}, Landroidx/work/impl/workers/ConstraintTrackingWorker;->a(Landroidx/work/impl/workers/ConstraintTrackingWorker;)V

    .line 104
    .line 105
    .line 106
    return-void

    .line 107
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
