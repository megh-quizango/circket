.class public Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsMain;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/io/Serializable;


# static fields
.field private static final serialVersionUID:J = -0x1532d2d03cb29526L


# instance fields
.field private responseError:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "ResponseError"
    .end annotation
.end field

.field private standings:Ljava/util/ArrayList;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Standings"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;",
            ">;"
        }
    .end annotation
.end field

.field private standingsFlag:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "StandingsFlag"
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
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsMain;->standings:Ljava/util/ArrayList;

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public getResponseError()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsMain;->responseError:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getStandings()Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsMain;->standings:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object v0
.end method

.method public getStandingsFlag()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsMain;->standingsFlag:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;

    .line 2
    .line 3
    return-object v0
.end method

.method public setResponseError(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsMain;->responseError:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public setStandings(Ljava/util/ArrayList;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsMain;->standings:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-void
.end method

.method public setStandingsFlag(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsMain;->standingsFlag:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;

    .line 2
    .line 3
    return-void
.end method
