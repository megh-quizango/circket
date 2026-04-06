.class public final Lcom/onesignal/core/internal/backend/impl/a$e;
.super Lkotlin/jvm/internal/t;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/onesignal/core/internal/backend/impl/a;->processOutcomeJson(Lorg/json/JSONObject;)Ld5/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic $iamLimit:Lkotlin/jvm/internal/l0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/l0;"
        }
    .end annotation
.end field

.field final synthetic $indirectIAMAttributionWindow:Lkotlin/jvm/internal/l0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/l0;"
        }
    .end annotation
.end field

.field final synthetic $indirectNotificationAttributionWindow:Lkotlin/jvm/internal/l0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/l0;"
        }
    .end annotation
.end field

.field final synthetic $isIndirectEnabled:Lkotlin/jvm/internal/l0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/l0;"
        }
    .end annotation
.end field

.field final synthetic $notificationLimit:Lkotlin/jvm/internal/l0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/l0;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/l0;Lkotlin/jvm/internal/l0;Lkotlin/jvm/internal/l0;Lkotlin/jvm/internal/l0;Lkotlin/jvm/internal/l0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/l0;",
            "Lkotlin/jvm/internal/l0;",
            "Lkotlin/jvm/internal/l0;",
            "Lkotlin/jvm/internal/l0;",
            "Lkotlin/jvm/internal/l0;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/onesignal/core/internal/backend/impl/a$e;->$isIndirectEnabled:Lkotlin/jvm/internal/l0;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/onesignal/core/internal/backend/impl/a$e;->$indirectNotificationAttributionWindow:Lkotlin/jvm/internal/l0;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/onesignal/core/internal/backend/impl/a$e;->$notificationLimit:Lkotlin/jvm/internal/l0;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/onesignal/core/internal/backend/impl/a$e;->$indirectIAMAttributionWindow:Lkotlin/jvm/internal/l0;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/onesignal/core/internal/backend/impl/a$e;->$iamLimit:Lkotlin/jvm/internal/l0;

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/t;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lorg/json/JSONObject;

    invoke-virtual {p0, p1}, Lcom/onesignal/core/internal/backend/impl/a$e;->invoke(Lorg/json/JSONObject;)V

    sget-object p1, Ld9/r0;->a:Ld9/r0;

    return-object p1
.end method

.method public final invoke(Lorg/json/JSONObject;)V
    .locals 3

    const-string v0, "indirectJSON"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/onesignal/core/internal/backend/impl/a$e;->$isIndirectEnabled:Lkotlin/jvm/internal/l0;

    const-string v1, "enabled"

    invoke-static {p1, v1}, Lcom/onesignal/common/e;->safeBool(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v1

    iput-object v1, v0, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 3
    new-instance v0, Lcom/onesignal/core/internal/backend/impl/a$e$a;

    iget-object v1, p0, Lcom/onesignal/core/internal/backend/impl/a$e;->$indirectNotificationAttributionWindow:Lkotlin/jvm/internal/l0;

    iget-object v2, p0, Lcom/onesignal/core/internal/backend/impl/a$e;->$notificationLimit:Lkotlin/jvm/internal/l0;

    invoke-direct {v0, v1, v2}, Lcom/onesignal/core/internal/backend/impl/a$e$a;-><init>(Lkotlin/jvm/internal/l0;Lkotlin/jvm/internal/l0;)V

    const-string v1, "notification_attribution"

    invoke-static {p1, v1, v0}, Lcom/onesignal/common/e;->expandJSONObject(Lorg/json/JSONObject;Ljava/lang/String;Ls9/c;)V

    .line 4
    new-instance v0, Lcom/onesignal/core/internal/backend/impl/a$e$b;

    iget-object v1, p0, Lcom/onesignal/core/internal/backend/impl/a$e;->$indirectIAMAttributionWindow:Lkotlin/jvm/internal/l0;

    iget-object v2, p0, Lcom/onesignal/core/internal/backend/impl/a$e;->$iamLimit:Lkotlin/jvm/internal/l0;

    invoke-direct {v0, v1, v2}, Lcom/onesignal/core/internal/backend/impl/a$e$b;-><init>(Lkotlin/jvm/internal/l0;Lkotlin/jvm/internal/l0;)V

    const-string v1, "in_app_message_attribution"

    invoke-static {p1, v1, v0}, Lcom/onesignal/common/e;->expandJSONObject(Lorg/json/JSONObject;Ljava/lang/String;Ls9/c;)V

    return-void
.end method
