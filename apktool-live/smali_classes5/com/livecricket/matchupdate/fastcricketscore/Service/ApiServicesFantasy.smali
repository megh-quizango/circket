.class public Lcom/livecricket/matchupdate/fastcricketscore/Service/ApiServicesFantasy;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static getPrediction()Lg8/l;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lg8/l<",
            "Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_DataModel;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/livecricket/matchupdate/fastcricketscore/Service/RetrofitConnectionFantasy;->callPrediction()Lcom/livecricket/matchupdate/fastcricketscore/Service/NewApiServiceFantasy;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lcom/livecricket/matchupdate/fastcricketscore/Service/NewApiServiceFantasy;->getAllPrediction()Lg8/l;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Lb9/f;->b:Lg8/v;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lg8/l;->subscribeOn(Lg8/v;)Lg8/l;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sget-object v1, Lh8/b;->a:Lh8/e;

    .line 16
    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lg8/l;->observeOn(Lg8/v;)Lg8/l;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const-wide/16 v1, 0xa

    .line 24
    .line 25
    sget-object v3, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 26
    .line 27
    invoke-virtual {v0, v1, v2, v3}, Lg8/l;->timeout(JLjava/util/concurrent/TimeUnit;)Lg8/l;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    return-object v0

    .line 32
    :cond_0
    new-instance v0, Ljava/lang/NullPointerException;

    .line 33
    .line 34
    const-string v1, "scheduler == null"

    .line 35
    .line 36
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    throw v0
.end method
