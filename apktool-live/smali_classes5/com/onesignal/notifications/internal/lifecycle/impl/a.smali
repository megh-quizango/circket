.class public final Lcom/onesignal/notifications/internal/lifecycle/impl/a;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ld7/b;
.implements Lcom/onesignal/notifications/internal/a;


# instance fields
.field private final _analyticsTracker:Lp6/a;

.field private final _applicationService:Lc5/f;

.field private final _backend:Lr6/a;

.field private final _configModelStore:Lcom/onesignal/core/internal/config/b;

.field private final _deviceService:Lh5/c;

.field private final _influenceManager:Lm7/a;

.field private final _receiveReceiptWorkManager:Lh7/b;

.field private final _subscriptionManager:La8/b;

.field private final _time:Lq5/a;

.field private final extOpenedCallback:Lcom/onesignal/common/events/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/onesignal/common/events/b;"
        }
    .end annotation
.end field

.field private final extRemoteReceivedCallback:Lcom/onesignal/common/events/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/onesignal/common/events/a;"
        }
    .end annotation
.end field

.field private final extWillShowInForegroundCallback:Lcom/onesignal/common/events/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/onesignal/common/events/b;"
        }
    .end annotation
.end field

.field private final intLifecycleCallback:Lcom/onesignal/common/events/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/onesignal/common/events/a;"
        }
    .end annotation
.end field

.field private final postedOpenedNotifIds:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final unprocessedOpenedNotifs:Le9/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Le9/q;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc5/f;Lq5/a;Lcom/onesignal/core/internal/config/b;Lm7/a;La8/b;Lh5/c;Lr6/a;Lh7/b;Lp6/a;)V
    .locals 1

    .line 1
    const-string v0, "_applicationService"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "_time"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "_configModelStore"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "_influenceManager"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "_subscriptionManager"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "_deviceService"

    .line 27
    .line 28
    invoke-static {p6, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v0, "_backend"

    .line 32
    .line 33
    invoke-static {p7, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string v0, "_receiveReceiptWorkManager"

    .line 37
    .line 38
    invoke-static {p8, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const-string v0, "_analyticsTracker"

    .line 42
    .line 43
    invoke-static {p9, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 47
    .line 48
    .line 49
    iput-object p1, p0, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->_applicationService:Lc5/f;

    .line 50
    .line 51
    iput-object p2, p0, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->_time:Lq5/a;

    .line 52
    .line 53
    iput-object p3, p0, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->_configModelStore:Lcom/onesignal/core/internal/config/b;

    .line 54
    .line 55
    iput-object p4, p0, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->_influenceManager:Lm7/a;

    .line 56
    .line 57
    iput-object p5, p0, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->_subscriptionManager:La8/b;

    .line 58
    .line 59
    iput-object p6, p0, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->_deviceService:Lh5/c;

    .line 60
    .line 61
    iput-object p7, p0, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->_backend:Lr6/a;

    .line 62
    .line 63
    iput-object p8, p0, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->_receiveReceiptWorkManager:Lh7/b;

    .line 64
    .line 65
    iput-object p9, p0, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->_analyticsTracker:Lp6/a;

    .line 66
    .line 67
    new-instance p2, Lcom/onesignal/common/events/a;

    .line 68
    .line 69
    invoke-direct {p2}, Lcom/onesignal/common/events/a;-><init>()V

    .line 70
    .line 71
    .line 72
    iput-object p2, p0, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->intLifecycleCallback:Lcom/onesignal/common/events/a;

    .line 73
    .line 74
    new-instance p2, Lcom/onesignal/common/events/a;

    .line 75
    .line 76
    invoke-direct {p2}, Lcom/onesignal/common/events/a;-><init>()V

    .line 77
    .line 78
    .line 79
    iput-object p2, p0, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->extRemoteReceivedCallback:Lcom/onesignal/common/events/a;

    .line 80
    .line 81
    new-instance p2, Lcom/onesignal/common/events/b;

    .line 82
    .line 83
    invoke-direct {p2}, Lcom/onesignal/common/events/b;-><init>()V

    .line 84
    .line 85
    .line 86
    iput-object p2, p0, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->extWillShowInForegroundCallback:Lcom/onesignal/common/events/b;

    .line 87
    .line 88
    new-instance p2, Lcom/onesignal/common/events/b;

    .line 89
    .line 90
    invoke-direct {p2}, Lcom/onesignal/common/events/b;-><init>()V

    .line 91
    .line 92
    .line 93
    iput-object p2, p0, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->extOpenedCallback:Lcom/onesignal/common/events/b;

    .line 94
    .line 95
    new-instance p2, Le9/q;

    .line 96
    .line 97
    invoke-direct {p2}, Le9/q;-><init>()V

    .line 98
    .line 99
    .line 100
    iput-object p2, p0, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->unprocessedOpenedNotifs:Le9/q;

    .line 101
    .line 102
    new-instance p2, Ljava/util/LinkedHashSet;

    .line 103
    .line 104
    invoke-direct {p2}, Ljava/util/LinkedHashSet;-><init>()V

    .line 105
    .line 106
    .line 107
    iput-object p2, p0, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->postedOpenedNotifIds:Ljava/util/Set;

    .line 108
    .line 109
    invoke-interface {p1}, Lc5/f;->getAppContext()Landroid/content/Context;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    invoke-virtual {p0, p1}, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->setupNotificationServiceExtension(Landroid/content/Context;)V

    .line 114
    .line 115
    .line 116
    return-void
.end method

.method public static final synthetic access$get_backend$p(Lcom/onesignal/notifications/internal/lifecycle/impl/a;)Lr6/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->_backend:Lr6/a;

    .line 2
    .line 3
    return-object p0
.end method

.method private final getLatestNotificationId(Lorg/json/JSONArray;)Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p1}, Lorg/json/JSONArray;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-lez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p1, v0}, Lorg/json/JSONArray;->get(I)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    const-string v0, "null cannot be cast to non-null type org.json.JSONObject"

    .line 13
    .line 14
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    check-cast p1, Lorg/json/JSONObject;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p1, 0x0

    .line 21
    :goto_0
    sget-object v0, Lz6/c;->INSTANCE:Lz6/c;

    .line 22
    .line 23
    invoke-virtual {v0, p1}, Lz6/c;->getOSNotificationIdFromJson(Lorg/json/JSONObject;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    return-object p1
.end method

.method private final shouldInitDirectSessionFromNotificationOpen(Landroid/app/Activity;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->_applicationService:Lc5/f;

    .line 2
    .line 3
    invoke-interface {v0}, Lc5/f;->isInForeground()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    return p1

    .line 11
    :cond_0
    :try_start_0
    sget-object v0, Lz6/f;->INSTANCE:Lz6/f;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lz6/f;->getShouldOpenActivity(Landroid/content/Context;)Z

    .line 14
    .line 15
    .line 16
    move-result p1
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    return p1

    .line 18
    :catch_0
    move-exception p1

    .line 19
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 20
    .line 21
    .line 22
    const/4 p1, 0x1

    .line 23
    return p1
.end method


# virtual methods
.method public addExternalClickListener(Lo6/h;)V
    .locals 3

    .line 1
    const-string v0, "callback"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->extOpenedCallback:Lcom/onesignal/common/events/b;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/onesignal/common/events/b;->subscribe(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->extOpenedCallback:Lcom/onesignal/common/events/b;

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/onesignal/common/events/b;->getHasSubscribers()Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    iget-object p1, p0, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->unprocessedOpenedNotifs:Le9/q;

    .line 20
    .line 21
    const-string v0, "<this>"

    .line 22
    .line 23
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    if-nez p1, :cond_0

    .line 31
    .line 32
    iget-object p1, p0, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->unprocessedOpenedNotifs:Le9/q;

    .line 33
    .line 34
    invoke-virtual {p1}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_0

    .line 43
    .line 44
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    check-cast v0, Lorg/json/JSONArray;

    .line 49
    .line 50
    sget-object v1, Lz6/e;->INSTANCE:Lz6/e;

    .line 51
    .line 52
    iget-object v2, p0, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->_time:Lq5/a;

    .line 53
    .line 54
    invoke-virtual {v1, v0, v2}, Lz6/e;->generateNotificationOpenedResult$com_onesignal_notifications(Lorg/json/JSONArray;Lq5/a;)Lcom/onesignal/notifications/internal/d;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    iget-object v1, p0, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->extOpenedCallback:Lcom/onesignal/common/events/b;

    .line 59
    .line 60
    new-instance v2, Lcom/onesignal/notifications/internal/lifecycle/impl/a$a;

    .line 61
    .line 62
    invoke-direct {v2, v0}, Lcom/onesignal/notifications/internal/lifecycle/impl/a$a;-><init>(Lcom/onesignal/notifications/internal/d;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v1, v2}, Lcom/onesignal/common/events/b;->fireOnMain(Ls9/c;)V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_0
    return-void
.end method

.method public addExternalForegroundLifecycleListener(Lo6/j;)V
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->extWillShowInForegroundCallback:Lcom/onesignal/common/events/b;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/onesignal/common/events/b;->subscribe(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public canOpenNotification(Landroid/app/Activity;Lorg/json/JSONObject;Li9/e;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "Lorg/json/JSONObject;",
            "Li9/e<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p3, Lcom/onesignal/notifications/internal/lifecycle/impl/a$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lcom/onesignal/notifications/internal/lifecycle/impl/a$b;

    .line 7
    .line 8
    iget v1, v0, Lcom/onesignal/notifications/internal/lifecycle/impl/a$b;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/onesignal/notifications/internal/lifecycle/impl/a$b;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/onesignal/notifications/internal/lifecycle/impl/a$b;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lcom/onesignal/notifications/internal/lifecycle/impl/a$b;-><init>(Lcom/onesignal/notifications/internal/lifecycle/impl/a;Li9/e;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lcom/onesignal/notifications/internal/lifecycle/impl/a$b;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lj9/a;->j:Lj9/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/onesignal/notifications/internal/lifecycle/impl/a$b;->label:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p1, v0, Lcom/onesignal/notifications/internal/lifecycle/impl/a$b;->L$0:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast p1, Lkotlin/jvm/internal/h0;

    .line 39
    .line 40
    invoke-static {p3}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    .line 48
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p1

    .line 52
    :cond_2
    invoke-static {p3}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    new-instance p3, Lkotlin/jvm/internal/h0;

    .line 56
    .line 57
    invoke-direct {p3}, Lkotlin/jvm/internal/h0;-><init>()V

    .line 58
    .line 59
    .line 60
    iput-boolean v3, p3, Lkotlin/jvm/internal/h0;->j:Z

    .line 61
    .line 62
    iget-object v2, p0, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->intLifecycleCallback:Lcom/onesignal/common/events/a;

    .line 63
    .line 64
    new-instance v4, Lcom/onesignal/notifications/internal/lifecycle/impl/a$c;

    .line 65
    .line 66
    const/4 v5, 0x0

    .line 67
    invoke-direct {v4, p3, p1, p2, v5}, Lcom/onesignal/notifications/internal/lifecycle/impl/a$c;-><init>(Lkotlin/jvm/internal/h0;Landroid/app/Activity;Lorg/json/JSONObject;Li9/e;)V

    .line 68
    .line 69
    .line 70
    iput-object p3, v0, Lcom/onesignal/notifications/internal/lifecycle/impl/a$b;->L$0:Ljava/lang/Object;

    .line 71
    .line 72
    iput v3, v0, Lcom/onesignal/notifications/internal/lifecycle/impl/a$b;->label:I

    .line 73
    .line 74
    invoke-virtual {v2, v4, v0}, Lcom/onesignal/common/events/a;->suspendingFire(Ls9/e;Li9/e;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    if-ne p1, v1, :cond_3

    .line 79
    .line 80
    return-object v1

    .line 81
    :cond_3
    move-object p1, p3

    .line 82
    :goto_1
    iget-boolean p1, p1, Lkotlin/jvm/internal/h0;->j:Z

    .line 83
    .line 84
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    return-object p1
.end method

.method public canReceiveNotification(Lorg/json/JSONObject;Li9/e;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/json/JSONObject;",
            "Li9/e<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/onesignal/notifications/internal/lifecycle/impl/a$d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/onesignal/notifications/internal/lifecycle/impl/a$d;

    .line 7
    .line 8
    iget v1, v0, Lcom/onesignal/notifications/internal/lifecycle/impl/a$d;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/onesignal/notifications/internal/lifecycle/impl/a$d;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/onesignal/notifications/internal/lifecycle/impl/a$d;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/onesignal/notifications/internal/lifecycle/impl/a$d;-><init>(Lcom/onesignal/notifications/internal/lifecycle/impl/a;Li9/e;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/onesignal/notifications/internal/lifecycle/impl/a$d;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lj9/a;->j:Lj9/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/onesignal/notifications/internal/lifecycle/impl/a$d;->label:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p1, v0, Lcom/onesignal/notifications/internal/lifecycle/impl/a$d;->L$0:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast p1, Lkotlin/jvm/internal/h0;

    .line 39
    .line 40
    invoke-static {p2}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    .line 48
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p1

    .line 52
    :cond_2
    invoke-static {p2}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    new-instance p2, Lkotlin/jvm/internal/h0;

    .line 56
    .line 57
    invoke-direct {p2}, Lkotlin/jvm/internal/h0;-><init>()V

    .line 58
    .line 59
    .line 60
    iput-boolean v3, p2, Lkotlin/jvm/internal/h0;->j:Z

    .line 61
    .line 62
    iget-object v2, p0, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->intLifecycleCallback:Lcom/onesignal/common/events/a;

    .line 63
    .line 64
    new-instance v4, Lcom/onesignal/notifications/internal/lifecycle/impl/a$e;

    .line 65
    .line 66
    const/4 v5, 0x0

    .line 67
    invoke-direct {v4, p2, p1, v5}, Lcom/onesignal/notifications/internal/lifecycle/impl/a$e;-><init>(Lkotlin/jvm/internal/h0;Lorg/json/JSONObject;Li9/e;)V

    .line 68
    .line 69
    .line 70
    iput-object p2, v0, Lcom/onesignal/notifications/internal/lifecycle/impl/a$d;->L$0:Ljava/lang/Object;

    .line 71
    .line 72
    iput v3, v0, Lcom/onesignal/notifications/internal/lifecycle/impl/a$d;->label:I

    .line 73
    .line 74
    invoke-virtual {v2, v4, v0}, Lcom/onesignal/common/events/a;->suspendingFire(Ls9/e;Li9/e;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    if-ne p1, v1, :cond_3

    .line 79
    .line 80
    return-object v1

    .line 81
    :cond_3
    move-object p1, p2

    .line 82
    :goto_1
    iget-boolean p1, p1, Lkotlin/jvm/internal/h0;->j:Z

    .line 83
    .line 84
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    return-object p1
.end method

.method public externalNotificationWillShowInForeground(Lo6/m;)V
    .locals 2

    .line 1
    const-string v0, "willDisplayEvent"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->extWillShowInForegroundCallback:Lcom/onesignal/common/events/b;

    .line 7
    .line 8
    new-instance v1, Lcom/onesignal/notifications/internal/lifecycle/impl/a$f;

    .line 9
    .line 10
    invoke-direct {v1, p1}, Lcom/onesignal/notifications/internal/lifecycle/impl/a$f;-><init>(Lo6/m;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lcom/onesignal/common/events/b;->fire(Ls9/c;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public externalRemoteNotificationReceived(Lo6/k;)V
    .locals 2

    .line 1
    const-string v0, "notificationReceivedEvent"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->extRemoteReceivedCallback:Lcom/onesignal/common/events/a;

    .line 7
    .line 8
    new-instance v1, Lcom/onesignal/notifications/internal/lifecycle/impl/a$g;

    .line 9
    .line 10
    invoke-direct {v1, p1}, Lcom/onesignal/notifications/internal/lifecycle/impl/a$g;-><init>(Lo6/k;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lcom/onesignal/common/events/a;->fire(Ls9/c;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public notificationOpened(Landroid/app/Activity;Lorg/json/JSONArray;Li9/e;)Ljava/lang/Object;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "Lorg/json/JSONArray;",
            "Li9/e<",
            "-",
            "Ld9/r0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p3, Lcom/onesignal/notifications/internal/lifecycle/impl/a$h;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lcom/onesignal/notifications/internal/lifecycle/impl/a$h;

    .line 7
    .line 8
    iget v1, v0, Lcom/onesignal/notifications/internal/lifecycle/impl/a$h;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/onesignal/notifications/internal/lifecycle/impl/a$h;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/onesignal/notifications/internal/lifecycle/impl/a$h;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lcom/onesignal/notifications/internal/lifecycle/impl/a$h;-><init>(Lcom/onesignal/notifications/internal/lifecycle/impl/a;Li9/e;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lcom/onesignal/notifications/internal/lifecycle/impl/a$h;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lj9/a;->j:Lj9/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/onesignal/notifications/internal/lifecycle/impl/a$h;->label:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p1, v0, Lcom/onesignal/notifications/internal/lifecycle/impl/a$h;->L$1:Ljava/lang/Object;

    .line 37
    .line 38
    move-object p2, p1

    .line 39
    check-cast p2, Lorg/json/JSONArray;

    .line 40
    .line 41
    iget-object p1, v0, Lcom/onesignal/notifications/internal/lifecycle/impl/a$h;->L$0:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast p1, Lcom/onesignal/notifications/internal/lifecycle/impl/a;

    .line 44
    .line 45
    invoke-static {p3}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    move-object v5, p0

    .line 49
    goto/16 :goto_4

    .line 50
    .line 51
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 52
    .line 53
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 54
    .line 55
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw p1

    .line 59
    :cond_2
    invoke-static {p3}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    iget-object p3, p0, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->_configModelStore:Lcom/onesignal/core/internal/config/b;

    .line 63
    .line 64
    invoke-virtual {p3}, Lcom/onesignal/common/modeling/m;->getModel()Lcom/onesignal/common/modeling/i;

    .line 65
    .line 66
    .line 67
    move-result-object p3

    .line 68
    check-cast p3, Lcom/onesignal/core/internal/config/a;

    .line 69
    .line 70
    invoke-virtual {p3}, Lcom/onesignal/core/internal/config/a;->getAppId()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p3

    .line 74
    if-nez p3, :cond_3

    .line 75
    .line 76
    const-string p3, ""

    .line 77
    .line 78
    :cond_3
    move-object v6, p3

    .line 79
    iget-object p3, p0, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->_subscriptionManager:La8/b;

    .line 80
    .line 81
    invoke-interface {p3}, La8/b;->getSubscriptions()La8/c;

    .line 82
    .line 83
    .line 84
    move-result-object p3

    .line 85
    invoke-virtual {p3}, La8/c;->getPush()Lc8/b;

    .line 86
    .line 87
    .line 88
    move-result-object p3

    .line 89
    invoke-interface {p3}, Lc8/b;->getId()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v8

    .line 93
    iget-object p3, p0, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->_deviceService:Lh5/c;

    .line 94
    .line 95
    invoke-interface {p3}, Lh5/c;->getDeviceType()Lh5/a;

    .line 96
    .line 97
    .line 98
    move-result-object v9

    .line 99
    invoke-virtual {p2}, Lorg/json/JSONArray;->length()I

    .line 100
    .line 101
    .line 102
    move-result p3

    .line 103
    const/4 v2, 0x0

    .line 104
    :goto_1
    if-ge v2, p3, :cond_6

    .line 105
    .line 106
    sget-object v4, Lz6/c;->INSTANCE:Lz6/c;

    .line 107
    .line 108
    invoke-virtual {p2, v2}, Lorg/json/JSONArray;->get(I)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v5

    .line 112
    check-cast v5, Lorg/json/JSONObject;

    .line 113
    .line 114
    invoke-virtual {v4, v5}, Lz6/c;->getOSNotificationIdFromJson(Lorg/json/JSONObject;)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v7

    .line 118
    if-nez v7, :cond_4

    .line 119
    .line 120
    :goto_2
    move-object v5, p0

    .line 121
    goto :goto_3

    .line 122
    :cond_4
    iget-object v4, p0, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->postedOpenedNotifIds:Ljava/util/Set;

    .line 123
    .line 124
    invoke-interface {v4, v7}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result v4

    .line 128
    if-eqz v4, :cond_5

    .line 129
    .line 130
    goto :goto_2

    .line 131
    :cond_5
    iget-object v4, p0, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->postedOpenedNotifIds:Ljava/util/Set;

    .line 132
    .line 133
    invoke-interface {v4, v7}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    sget-object v11, Lcom/onesignal/common/threading/a;->INSTANCE:Lcom/onesignal/common/threading/a;

    .line 137
    .line 138
    new-instance v4, Lcom/onesignal/notifications/internal/lifecycle/impl/a$i;

    .line 139
    .line 140
    const/4 v10, 0x0

    .line 141
    move-object v5, p0

    .line 142
    invoke-direct/range {v4 .. v10}, Lcom/onesignal/notifications/internal/lifecycle/impl/a$i;-><init>(Lcom/onesignal/notifications/internal/lifecycle/impl/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lh5/a;Li9/e;)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {v11, v4}, Lcom/onesignal/common/threading/a;->execute(Ls9/c;)V

    .line 146
    .line 147
    .line 148
    :goto_3
    add-int/lit8 v2, v2, 0x1

    .line 149
    .line 150
    goto :goto_1

    .line 151
    :cond_6
    move-object v5, p0

    .line 152
    sget-object p3, Lz6/e;->INSTANCE:Lz6/e;

    .line 153
    .line 154
    iget-object v2, v5, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->_time:Lq5/a;

    .line 155
    .line 156
    invoke-virtual {p3, p2, v2}, Lz6/e;->generateNotificationOpenedResult$com_onesignal_notifications(Lorg/json/JSONArray;Lq5/a;)Lcom/onesignal/notifications/internal/d;

    .line 157
    .line 158
    .line 159
    move-result-object v2

    .line 160
    iget-object v4, v5, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->_analyticsTracker:Lp6/a;

    .line 161
    .line 162
    invoke-virtual {v2}, Lcom/onesignal/notifications/internal/d;->getNotification()Lo6/f;

    .line 163
    .line 164
    .line 165
    move-result-object v6

    .line 166
    invoke-interface {v6}, Lo6/f;->getNotificationId()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v6

    .line 170
    invoke-static {v6}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {v2}, Lcom/onesignal/notifications/internal/d;->getNotification()Lo6/f;

    .line 174
    .line 175
    .line 176
    move-result-object v2

    .line 177
    invoke-virtual {p3, v2}, Lz6/e;->getCampaignNameFromNotification(Lo6/f;)Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object p3

    .line 181
    invoke-interface {v4, v6, p3}, Lp6/a;->trackOpenedEvent(Ljava/lang/String;Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    invoke-direct {p0, p2}, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->getLatestNotificationId(Lorg/json/JSONArray;)Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object p3

    .line 188
    invoke-direct {p0, p1}, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->shouldInitDirectSessionFromNotificationOpen(Landroid/app/Activity;)Z

    .line 189
    .line 190
    .line 191
    move-result v2

    .line 192
    if-eqz v2, :cond_7

    .line 193
    .line 194
    iget-object v2, v5, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->_applicationService:Lc5/f;

    .line 195
    .line 196
    sget-object v4, Lc5/b;->NOTIFICATION_CLICK:Lc5/b;

    .line 197
    .line 198
    invoke-interface {v2, v4}, Lc5/f;->setEntryState(Lc5/b;)V

    .line 199
    .line 200
    .line 201
    if-eqz p3, :cond_7

    .line 202
    .line 203
    iget-object v2, v5, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->_influenceManager:Lm7/a;

    .line 204
    .line 205
    invoke-interface {v2, p3}, Lm7/a;->onDirectInfluenceFromNotification(Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    :cond_7
    iput-object v5, v0, Lcom/onesignal/notifications/internal/lifecycle/impl/a$h;->L$0:Ljava/lang/Object;

    .line 209
    .line 210
    iput-object p2, v0, Lcom/onesignal/notifications/internal/lifecycle/impl/a$h;->L$1:Ljava/lang/Object;

    .line 211
    .line 212
    iput v3, v0, Lcom/onesignal/notifications/internal/lifecycle/impl/a$h;->label:I

    .line 213
    .line 214
    invoke-virtual {p0, p1, p2, v0}, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->openDestinationActivity(Landroid/app/Activity;Lorg/json/JSONArray;Li9/e;)Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object p1

    .line 218
    if-ne p1, v1, :cond_8

    .line 219
    .line 220
    return-object v1

    .line 221
    :cond_8
    move-object p1, v5

    .line 222
    :goto_4
    iget-object p3, p1, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->extOpenedCallback:Lcom/onesignal/common/events/b;

    .line 223
    .line 224
    invoke-virtual {p3}, Lcom/onesignal/common/events/b;->getHasSubscribers()Z

    .line 225
    .line 226
    .line 227
    move-result p3

    .line 228
    if-eqz p3, :cond_9

    .line 229
    .line 230
    sget-object p3, Lz6/e;->INSTANCE:Lz6/e;

    .line 231
    .line 232
    iget-object v0, p1, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->_time:Lq5/a;

    .line 233
    .line 234
    invoke-virtual {p3, p2, v0}, Lz6/e;->generateNotificationOpenedResult$com_onesignal_notifications(Lorg/json/JSONArray;Lq5/a;)Lcom/onesignal/notifications/internal/d;

    .line 235
    .line 236
    .line 237
    move-result-object p2

    .line 238
    iget-object p1, p1, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->extOpenedCallback:Lcom/onesignal/common/events/b;

    .line 239
    .line 240
    new-instance p3, Lcom/onesignal/notifications/internal/lifecycle/impl/a$j;

    .line 241
    .line 242
    invoke-direct {p3, p2}, Lcom/onesignal/notifications/internal/lifecycle/impl/a$j;-><init>(Lcom/onesignal/notifications/internal/d;)V

    .line 243
    .line 244
    .line 245
    invoke-virtual {p1, p3}, Lcom/onesignal/common/events/b;->fireOnMain(Ls9/c;)V

    .line 246
    .line 247
    .line 248
    goto :goto_5

    .line 249
    :cond_9
    iget-object p1, p1, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->unprocessedOpenedNotifs:Le9/q;

    .line 250
    .line 251
    invoke-virtual {p1, p2}, Le9/q;->addLast(Ljava/lang/Object;)V

    .line 252
    .line 253
    .line 254
    :goto_5
    sget-object p1, Ld9/r0;->a:Ld9/r0;

    .line 255
    .line 256
    return-object p1
.end method

.method public notificationReceived(Lz6/d;Li9/e;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz6/d;",
            "Li9/e<",
            "-",
            "Ld9/r0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object p2, p0, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->_receiveReceiptWorkManager:Lh7/b;

    .line 2
    .line 3
    invoke-virtual {p1}, Lz6/d;->getApiNotificationId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {p2, v0}, Lh7/b;->enqueueReceiveReceipt(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object p2, p0, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->_influenceManager:Lm7/a;

    .line 11
    .line 12
    invoke-virtual {p1}, Lz6/d;->getApiNotificationId()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {p2, v0}, Lm7/a;->onNotificationReceived(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    :try_start_0
    new-instance p2, Lorg/json/JSONObject;

    .line 20
    .line 21
    invoke-virtual {p1}, Lz6/d;->getJsonPayload()Lorg/json/JSONObject;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-direct {p2, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    const-string v0, "androidNotificationId"

    .line 33
    .line 34
    invoke-virtual {p1}, Lz6/d;->getAndroidId()I

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    invoke-virtual {p2, v0, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 39
    .line 40
    .line 41
    sget-object p1, Lz6/e;->INSTANCE:Lz6/e;

    .line 42
    .line 43
    sget-object v0, Lcom/onesignal/common/f;->INSTANCE:Lcom/onesignal/common/f;

    .line 44
    .line 45
    invoke-virtual {v0, p2}, Lcom/onesignal/common/f;->wrapInJsonArray(Lorg/json/JSONObject;)Lorg/json/JSONArray;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    iget-object v0, p0, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->_time:Lq5/a;

    .line 50
    .line 51
    invoke-virtual {p1, p2, v0}, Lz6/e;->generateNotificationOpenedResult$com_onesignal_notifications(Lorg/json/JSONArray;Lq5/a;)Lcom/onesignal/notifications/internal/d;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    iget-object v0, p0, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->_analyticsTracker:Lp6/a;

    .line 56
    .line 57
    invoke-virtual {p2}, Lcom/onesignal/notifications/internal/d;->getNotification()Lo6/f;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-interface {v1}, Lo6/f;->getNotificationId()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-static {v1}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p2}, Lcom/onesignal/notifications/internal/d;->getNotification()Lo6/f;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    invoke-virtual {p1, p2}, Lz6/e;->getCampaignNameFromNotification(Lo6/f;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-interface {v0, v1, p1}, Lp6/a;->trackReceivedEvent(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :catch_0
    move-exception p1

    .line 81
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 82
    .line 83
    .line 84
    :goto_0
    sget-object p1, Ld9/r0;->a:Ld9/r0;

    .line 85
    .line 86
    return-object p1
.end method

.method public openDestinationActivity(Landroid/app/Activity;Lorg/json/JSONArray;Li9/e;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "Lorg/json/JSONArray;",
            "Li9/e<",
            "-",
            "Ld9/r0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    const-string p3, "SDK running startActivity with Intent: "

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x2

    .line 5
    const/4 v2, 0x0

    .line 6
    :try_start_0
    invoke-virtual {p2, v0}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    sget-object v0, Lz6/b;->INSTANCE:Lz6/b;

    .line 11
    .line 12
    invoke-static {p2}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, p1, p2}, Lz6/b;->create(Landroid/content/Context;Lorg/json/JSONObject;)Lz6/a;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    invoke-virtual {p2}, Lz6/a;->getIntentVisible()Landroid/content/Intent;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    if-eqz p2, :cond_0

    .line 24
    .line 25
    new-instance v0, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {v0, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p3

    .line 37
    invoke-static {p3, v2, v1, v2}, Lcom/onesignal/debug/internal/logging/b;->info$default(Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1, p2}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 41
    .line 42
    .line 43
    goto :goto_3

    .line 44
    :catch_0
    move-exception p1

    .line 45
    goto :goto_0

    .line 46
    :catch_1
    move-exception p1

    .line 47
    goto :goto_1

    .line 48
    :catch_2
    move-exception p1

    .line 49
    goto :goto_2

    .line 50
    :cond_0
    const-string p1, "SDK not showing an Activity automatically due to it\'s settings."

    .line 51
    .line 52
    invoke-static {p1, v2, v1, v2}, Lcom/onesignal/debug/internal/logging/b;->info$default(Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Landroid/content/ActivityNotFoundException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 53
    .line 54
    .line 55
    goto :goto_3

    .line 56
    :goto_0
    const-string p2, "Could not open notification activity."

    .line 57
    .line 58
    invoke-static {p2, v2, v1, v2}, Lcom/onesignal/debug/internal/logging/b;->error$default(Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 62
    .line 63
    .line 64
    goto :goto_3

    .line 65
    :goto_1
    const-string p2, "No activity found to handle notification open intent."

    .line 66
    .line 67
    invoke-static {p2, v2, v1, v2}, Lcom/onesignal/debug/internal/logging/b;->error$default(Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 71
    .line 72
    .line 73
    goto :goto_3

    .line 74
    :goto_2
    const-string p2, "Could not parse JSON to open notification activity."

    .line 75
    .line 76
    invoke-static {p2, v2, v1, v2}, Lcom/onesignal/debug/internal/logging/b;->error$default(Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 80
    .line 81
    .line 82
    :goto_3
    sget-object p1, Ld9/r0;->a:Ld9/r0;

    .line 83
    .line 84
    return-object p1
.end method

.method public removeExternalClickListener(Lo6/h;)V
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->extOpenedCallback:Lcom/onesignal/common/events/b;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/onesignal/common/events/b;->unsubscribe(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public removeExternalForegroundLifecycleListener(Lo6/j;)V
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->extWillShowInForegroundCallback:Lcom/onesignal/common/events/b;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/onesignal/common/events/b;->unsubscribe(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public setInternalNotificationLifecycleCallback(Ld7/a;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/onesignal/notifications/internal/lifecycle/impl/a;->intLifecycleCallback:Lcom/onesignal/common/events/a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/onesignal/common/events/a;->set(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setupNotificationServiceExtension(Landroid/content/Context;)V
    .locals 4

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/onesignal/common/AndroidUtils;->INSTANCE:Lcom/onesignal/common/AndroidUtils;

    .line 7
    .line 8
    const-string v1, "com.onesignal.NotificationServiceExtension"

    .line 9
    .line 10
    invoke-virtual {v0, p1, v1}, Lcom/onesignal/common/AndroidUtils;->getManifestMeta(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const/4 v0, 0x2

    .line 15
    const/4 v1, 0x0

    .line 16
    if-nez p1, :cond_0

    .line 17
    .line 18
    const-string p1, "No class found, not setting up OSRemoteNotificationReceivedHandler"

    .line 19
    .line 20
    invoke-static {p1, v1, v0, v1}, Lcom/onesignal/debug/internal/logging/b;->verbose$default(Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    const-string v2, "Found class: "

    .line 25
    .line 26
    const-string v3, ", attempting to call constructor"

    .line 27
    .line 28
    invoke-static {v2, p1, v3}, La5/a;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-static {v2, v1, v0, v1}, Lcom/onesignal/debug/internal/logging/b;->verbose$default(Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    :try_start_0
    invoke-static {p1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {p1}, Ljava/lang/Class;->newInstance()Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/InstantiationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :catch_0
    move-exception p1

    .line 44
    goto :goto_0

    .line 45
    :catch_1
    move-exception p1

    .line 46
    goto :goto_1

    .line 47
    :catch_2
    move-exception p1

    .line 48
    goto :goto_2

    .line 49
    :goto_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 50
    .line 51
    .line 52
    goto :goto_3

    .line 53
    :goto_1
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 54
    .line 55
    .line 56
    goto :goto_3

    .line 57
    :goto_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 58
    .line 59
    .line 60
    :goto_3
    return-void
.end method
