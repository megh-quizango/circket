.class public Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Over;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field private balls:Ljava/util/ArrayList;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Balls"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Ball;",
            ">;"
        }
    .end annotation
.end field

.field private id:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Id"
    .end annotation
.end field

.field private overNumber:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "OverNumber"
    .end annotation
.end field

.field private runrate:Ljava/lang/Double;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Runrate"
    .end annotation
.end field

.field private runsConceded:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "RunsConceded"
    .end annotation
.end field

.field private runsExtras:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "RunsExtras"
    .end annotation
.end field

.field private totalInningRuns:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "TotalInningRuns"
    .end annotation
.end field

.field private totalInningWickets:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "TotalInningWickets"
    .end annotation
.end field

.field private totalRuns:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "TotalRuns"
    .end annotation
.end field

.field private wickets:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Wickets"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Over;->balls:Ljava/util/ArrayList;

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public getBalls()Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Ball;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Over;->balls:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object v0
.end method

.method public getId()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Over;->id:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getOverNumber()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Over;->overNumber:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRunrate()Ljava/lang/Double;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Over;->runrate:Ljava/lang/Double;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRunsConceded()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Over;->runsConceded:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRunsExtras()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Over;->runsExtras:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTotalInningRuns()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Over;->totalInningRuns:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTotalInningWickets()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Over;->totalInningWickets:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTotalRuns()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Over;->totalRuns:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getWickets()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Over;->wickets:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public setBalls(Ljava/util/ArrayList;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Ball;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Over;->balls:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-void
.end method

.method public setId(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Over;->id:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setOverNumber(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Over;->overNumber:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setRunrate(Ljava/lang/Double;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Over;->runrate:Ljava/lang/Double;

    .line 2
    .line 3
    return-void
.end method

.method public setRunsConceded(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Over;->runsConceded:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setRunsExtras(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Over;->runsExtras:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setTotalInningRuns(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Over;->totalInningRuns:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setTotalInningWickets(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Over;->totalInningWickets:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setTotalRuns(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Over;->totalRuns:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setWickets(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Over;->wickets:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method
