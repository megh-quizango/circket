.class public final Lcom/onesignal/notifications/internal/d;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lo6/g;


# instance fields
.field private final _notification:Lcom/onesignal/notifications/internal/c;

.field private final _result:Lcom/onesignal/notifications/internal/e;


# direct methods
.method public constructor <init>(Lcom/onesignal/notifications/internal/c;Lcom/onesignal/notifications/internal/e;)V
    .locals 1

    .line 1
    const-string v0, "_notification"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "_result"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/onesignal/notifications/internal/d;->_notification:Lcom/onesignal/notifications/internal/c;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/onesignal/notifications/internal/d;->_result:Lcom/onesignal/notifications/internal/e;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public getNotification()Lo6/f;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/onesignal/notifications/internal/d;->_notification:Lcom/onesignal/notifications/internal/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public getResult()Lo6/i;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/onesignal/notifications/internal/d;->_result:Lcom/onesignal/notifications/internal/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public final toJSONObject()Lorg/json/JSONObject;
    .locals 3

    .line 1
    new-instance v0, Lorg/json/JSONObject;

    .line 2
    .line 3
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/onesignal/notifications/internal/d;->_notification:Lcom/onesignal/notifications/internal/c;

    .line 7
    .line 8
    invoke-virtual {v1}, Lcom/onesignal/notifications/internal/c;->toJSONObject()Lorg/json/JSONObject;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const-string v2, "notification"

    .line 13
    .line 14
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v1, p0, Lcom/onesignal/notifications/internal/d;->_result:Lcom/onesignal/notifications/internal/e;

    .line 19
    .line 20
    invoke-virtual {v1}, Lcom/onesignal/notifications/internal/e;->toJSONObject()Lorg/json/JSONObject;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    const-string v2, "action"

    .line 25
    .line 26
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    const-string v1, "put(...)"

    .line 31
    .line 32
    invoke-static {v0, v1}, Lkotlin/jvm/internal/s;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    return-object v0
.end method
