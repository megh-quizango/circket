.class public Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/CommentsMain;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field private awayTeam:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/AwayTeam;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "AwayTeam"
    .end annotation
.end field

.field private fixtureTitle:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/FixtureTitle;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "FixtureTitle"
    .end annotation
.end field

.field private homeTeam:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/HomeTeam;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "HomeTeam"
    .end annotation
.end field

.field private innings:Ljava/util/ArrayList;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Innings"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Inning;",
            ">;"
        }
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
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Player;",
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
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/CommentsMain;->innings:Ljava/util/ArrayList;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/CommentsMain;->players:Ljava/util/ArrayList;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public getAwayTeam()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/AwayTeam;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/CommentsMain;->awayTeam:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/AwayTeam;

    .line 2
    .line 3
    return-object v0
.end method

.method public getFixtureTitle()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/FixtureTitle;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/CommentsMain;->fixtureTitle:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/FixtureTitle;

    .line 2
    .line 3
    return-object v0
.end method

.method public getHomeTeam()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/HomeTeam;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/CommentsMain;->homeTeam:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/HomeTeam;

    .line 2
    .line 3
    return-object v0
.end method

.method public getInnings()Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Inning;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/CommentsMain;->innings:Ljava/util/ArrayList;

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
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Player;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/CommentsMain;->players:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object v0
.end method

.method public getResponseError()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/CommentsMain;->responseError:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public setAwayTeam(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/AwayTeam;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/CommentsMain;->awayTeam:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/AwayTeam;

    .line 2
    .line 3
    return-void
.end method

.method public setFixtureTitle(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/FixtureTitle;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/CommentsMain;->fixtureTitle:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/FixtureTitle;

    .line 2
    .line 3
    return-void
.end method

.method public setHomeTeam(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/HomeTeam;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/CommentsMain;->homeTeam:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/HomeTeam;

    .line 2
    .line 3
    return-void
.end method

.method public setInnings(Ljava/util/ArrayList;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Inning;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/CommentsMain;->innings:Ljava/util/ArrayList;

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
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Player;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/CommentsMain;->players:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-void
.end method

.method public setResponseError(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/CommentsMain;->responseError:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method
