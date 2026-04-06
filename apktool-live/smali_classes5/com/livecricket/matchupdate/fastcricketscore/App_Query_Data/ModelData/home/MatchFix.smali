.class public Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/MatchFix;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field private completedFixtures:Ljava/util/ArrayList;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "CompletedFixtures"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/CompletedFixture;",
            ">;"
        }
    .end annotation
.end field

.field private inProgressFixtures:Ljava/util/ArrayList;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "InProgressFixtures"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/CompletedFixture;",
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

.field private upcomingFixtures:Ljava/util/ArrayList;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "UpcomingFixtures"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/CompletedFixture;",
            ">;"
        }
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
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/MatchFix;->completedFixtures:Ljava/util/ArrayList;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/MatchFix;->inProgressFixtures:Ljava/util/ArrayList;

    .line 8
    .line 9
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/MatchFix;->upcomingFixtures:Ljava/util/ArrayList;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public getCompletedFixtures()Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/CompletedFixture;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/MatchFix;->completedFixtures:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object v0
.end method

.method public getInProgressFixtures()Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/CompletedFixture;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/MatchFix;->inProgressFixtures:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object v0
.end method

.method public getResponseError()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/MatchFix;->responseError:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getUpcomingFixtures()Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/CompletedFixture;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/MatchFix;->upcomingFixtures:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object v0
.end method

.method public setCompletedFixtures(Ljava/util/ArrayList;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/CompletedFixture;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/MatchFix;->completedFixtures:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-void
.end method

.method public setInProgressFixtures(Ljava/util/ArrayList;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/CompletedFixture;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/MatchFix;->inProgressFixtures:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-void
.end method

.method public setResponseError(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/MatchFix;->responseError:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public setUpcomingFixtures(Ljava/util/ArrayList;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/CompletedFixture;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/MatchFix;->upcomingFixtures:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-void
.end method
