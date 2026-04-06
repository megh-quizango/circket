.class public final Lt5/a;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls5/a;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Ls5/c;->WARN:Ls5/c;

    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lt5/a;->setLogLevel(Ls5/c;)V

    .line 7
    .line 8
    .line 9
    sget-object v0, Ls5/c;->NONE:Ls5/c;

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lt5/a;->setAlertLevel(Ls5/c;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public addLogListener(Ls5/b;)V
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/onesignal/debug/internal/logging/b;->INSTANCE:Lcom/onesignal/debug/internal/logging/b;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/onesignal/debug/internal/logging/b;->addListener(Ls5/b;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public getAlertLevel()Ls5/c;
    .locals 1

    .line 1
    invoke-static {}, Lcom/onesignal/debug/internal/logging/b;->getVisualLogLevel()Ls5/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public getLogLevel()Ls5/c;
    .locals 1

    .line 1
    invoke-static {}, Lcom/onesignal/debug/internal/logging/b;->getLogLevel()Ls5/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public removeLogListener(Ls5/b;)V
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/onesignal/debug/internal/logging/b;->INSTANCE:Lcom/onesignal/debug/internal/logging/b;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/onesignal/debug/internal/logging/b;->removeListener(Ls5/b;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public setAlertLevel(Ls5/c;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lcom/onesignal/debug/internal/logging/b;->setVisualLogLevel(Ls5/c;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public setLogLevel(Ls5/c;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lcom/onesignal/debug/internal/logging/b;->setLogLevel(Ls5/c;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
