.class public final synthetic Landroidx/activity/l;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Ljava/lang/Object;

.field public final synthetic l:I

.field public final synthetic m:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Landroidx/activity/l;->j:I

    iput-object p3, p0, Landroidx/activity/l;->k:Ljava/lang/Object;

    iput p1, p0, Landroidx/activity/l;->l:I

    iput-object p4, p0, Landroidx/activity/l;->m:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/media3/exoplayer/drm/DrmSessionEventListener$EventDispatcher;Landroidx/media3/exoplayer/drm/DrmSessionEventListener;I)V
    .locals 1

    .line 2
    const/4 v0, 0x3

    iput v0, p0, Landroidx/activity/l;->j:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/activity/l;->k:Ljava/lang/Object;

    iput-object p2, p0, Landroidx/activity/l;->m:Ljava/lang/Object;

    iput p3, p0, Landroidx/activity/l;->l:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget v0, p0, Landroidx/activity/l;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Landroidx/activity/l;->k:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Landroidx/profileinstaller/DeviceProfileWriter;

    .line 9
    .line 10
    iget v1, p0, Landroidx/activity/l;->l:I

    .line 11
    .line 12
    iget-object v2, p0, Landroidx/activity/l;->m:Ljava/lang/Object;

    .line 13
    .line 14
    invoke-static {v0, v1, v2}, Landroidx/profileinstaller/DeviceProfileWriter;->a(Landroidx/profileinstaller/DeviceProfileWriter;ILjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_0
    iget-object v0, p0, Landroidx/activity/l;->k:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, Landroidx/media3/exoplayer/drm/DrmSessionEventListener$EventDispatcher;

    .line 21
    .line 22
    iget-object v1, p0, Landroidx/activity/l;->m:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v1, Landroidx/media3/exoplayer/drm/DrmSessionEventListener;

    .line 25
    .line 26
    iget v2, p0, Landroidx/activity/l;->l:I

    .line 27
    .line 28
    invoke-static {v0, v1, v2}, Landroidx/media3/exoplayer/drm/DrmSessionEventListener$EventDispatcher;->c(Landroidx/media3/exoplayer/drm/DrmSessionEventListener$EventDispatcher;Landroidx/media3/exoplayer/drm/DrmSessionEventListener;I)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :pswitch_1
    iget-object v0, p0, Landroidx/activity/l;->k:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v0, Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 35
    .line 36
    iget-object v1, p0, Landroidx/activity/l;->m:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v1, Landroidx/media3/common/util/ListenerSet$Event;

    .line 39
    .line 40
    iget v2, p0, Landroidx/activity/l;->l:I

    .line 41
    .line 42
    invoke-static {v0, v2, v1}, Landroidx/media3/common/util/ListenerSet;->a(Ljava/util/concurrent/CopyOnWriteArraySet;ILandroidx/media3/common/util/ListenerSet$Event;)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :pswitch_2
    iget-object v0, p0, Landroidx/activity/l;->k:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v0, Landroidx/activity/ComponentActivity$activityResultRegistry$1;

    .line 49
    .line 50
    iget-object v1, p0, Landroidx/activity/l;->m:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v1, Landroid/content/IntentSender$SendIntentException;

    .line 53
    .line 54
    iget v2, p0, Landroidx/activity/l;->l:I

    .line 55
    .line 56
    invoke-static {v0, v2, v1}, Landroidx/activity/ComponentActivity$activityResultRegistry$1;->c(Landroidx/activity/ComponentActivity$activityResultRegistry$1;ILandroid/content/IntentSender$SendIntentException;)V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :pswitch_3
    iget-object v0, p0, Landroidx/activity/l;->k:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v0, Landroidx/activity/ComponentActivity$activityResultRegistry$1;

    .line 63
    .line 64
    iget-object v1, p0, Landroidx/activity/l;->m:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v1, Landroidx/activity/result/contract/ActivityResultContract$SynchronousResult;

    .line 67
    .line 68
    iget v2, p0, Landroidx/activity/l;->l:I

    .line 69
    .line 70
    invoke-static {v0, v2, v1}, Landroidx/activity/ComponentActivity$activityResultRegistry$1;->d(Landroidx/activity/ComponentActivity$activityResultRegistry$1;ILandroidx/activity/result/contract/ActivityResultContract$SynchronousResult;)V

    .line 71
    .line 72
    .line 73
    return-void

    .line 74
    nop

    .line 75
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
