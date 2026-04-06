.class public final Lcom/onesignal/notifications/activities/NotificationOpenedActivityBase$b;
.super Lkotlin/jvm/internal/t;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/onesignal/notifications/activities/NotificationOpenedActivityBase;->processIntent$com_onesignal_notifications()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/onesignal/notifications/activities/NotificationOpenedActivityBase;


# direct methods
.method public constructor <init>(Lcom/onesignal/notifications/activities/NotificationOpenedActivityBase;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/onesignal/notifications/activities/NotificationOpenedActivityBase$b;->this$0:Lcom/onesignal/notifications/activities/NotificationOpenedActivityBase;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/t;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public static synthetic a(Lcom/onesignal/notifications/activities/NotificationOpenedActivityBase;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/onesignal/notifications/activities/NotificationOpenedActivityBase$b;->invoke$lambda$0(Lcom/onesignal/notifications/activities/NotificationOpenedActivityBase;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final invoke$lambda$0(Lcom/onesignal/notifications/activities/NotificationOpenedActivityBase;)V
    .locals 1

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/onesignal/common/AndroidUtils;->INSTANCE:Lcom/onesignal/common/AndroidUtils;

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Lcom/onesignal/common/AndroidUtils;->finishSafely(Landroid/app/Activity;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/onesignal/notifications/activities/NotificationOpenedActivityBase$b;->invoke()V

    sget-object v0, Ld9/r0;->a:Ld9/r0;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, Lcom/onesignal/notifications/activities/NotificationOpenedActivityBase$b;->this$0:Lcom/onesignal/notifications/activities/NotificationOpenedActivityBase;

    new-instance v1, Landroidx/compose/material/ripple/a;

    const/16 v2, 0xf

    invoke-direct {v1, v0, v2}, Landroidx/compose/material/ripple/a;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    return-void
.end method
