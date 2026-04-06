.class public Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Scorecard;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/io/Serializable;


# instance fields
.field private fixture:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Fixture;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Fixture"
    .end annotation
.end field

.field private fixtureTitle:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/FixtureTitle;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "FixtureTitle"
    .end annotation
.end field

.field private players:Ljava/util/ArrayList;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Players"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;",
            ">;"
        }
    .end annotation
.end field

.field private responseError:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "ResponseError"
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
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Scorecard;->players:Ljava/util/ArrayList;

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public getFixture()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Fixture;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Scorecard;->fixture:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Fixture;

    .line 2
    .line 3
    return-object v0
.end method

.method public getFixtureTitle()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/FixtureTitle;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Scorecard;->fixtureTitle:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/FixtureTitle;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPlayers()Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Scorecard;->players:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object v0
.end method

.method public getResponseError()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Scorecard;->responseError:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public setFixture(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Fixture;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Scorecard;->fixture:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Fixture;

    .line 2
    .line 3
    return-void
.end method

.method public setFixtureTitle(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/FixtureTitle;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Scorecard;->fixtureTitle:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/FixtureTitle;

    .line 2
    .line 3
    return-void
.end method

.method public setPlayers(Ljava/util/ArrayList;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Scorecard;->players:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-void
.end method

.method public setResponseError(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Scorecard;->responseError:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method
