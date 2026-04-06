.class public Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/series/CurrentCompetitionDetail;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field private bannerUrl:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "BannerUrl"
    .end annotation
.end field

.field private competitionId:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "CompetitionId"
    .end annotation
.end field

.field private endDateTime:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "EndDateTime"
    .end annotation
.end field

.field private formats:Ljava/util/ArrayList;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Formats"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/series/Format;",
            ">;"
        }
    .end annotation
.end field

.field private isTour:Z
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "IsTour"
    .end annotation
.end field

.field private logoUrl:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "LogoUrl"
    .end annotation
.end field

.field private name:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Name"
    .end annotation
.end field

.field private order:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Order"
    .end annotation
.end field

.field private seriesUrl:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "SeriesUrl"
    .end annotation
.end field

.field private startDateTime:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "StartDateTime"
    .end annotation
.end field

.field private tourCompetitions:Ljava/util/ArrayList;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "TourCompetitions"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/series/TourCompetition;",
            ">;"
        }
    .end annotation
.end field

.field private tourId:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "TourId"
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
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/series/CurrentCompetitionDetail;->formats:Ljava/util/ArrayList;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/series/CurrentCompetitionDetail;->tourCompetitions:Ljava/util/ArrayList;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public getBannerUrl()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/series/CurrentCompetitionDetail;->bannerUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCompetitionId()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/series/CurrentCompetitionDetail;->competitionId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getEndDateTime()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/series/CurrentCompetitionDetail;->endDateTime:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getFormats()Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/series/Format;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/series/CurrentCompetitionDetail;->formats:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object v0
.end method

.method public getIsTour()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/series/CurrentCompetitionDetail;->isTour:Z

    .line 2
    .line 3
    return v0
.end method

.method public getLogoUrl()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/series/CurrentCompetitionDetail;->logoUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/series/CurrentCompetitionDetail;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getOrder()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/series/CurrentCompetitionDetail;->order:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSeriesUrl()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/series/CurrentCompetitionDetail;->seriesUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getStartDateTime()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/series/CurrentCompetitionDetail;->startDateTime:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTourCompetitions()Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/series/TourCompetition;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/series/CurrentCompetitionDetail;->tourCompetitions:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTourId()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/series/CurrentCompetitionDetail;->tourId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public setBannerUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/series/CurrentCompetitionDetail;->bannerUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setCompetitionId(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/series/CurrentCompetitionDetail;->competitionId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setEndDateTime(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/series/CurrentCompetitionDetail;->endDateTime:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setFormats(Ljava/util/ArrayList;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/series/Format;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/series/CurrentCompetitionDetail;->formats:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-void
.end method

.method public setIsTour(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/series/CurrentCompetitionDetail;->isTour:Z

    .line 2
    .line 3
    return-void
.end method

.method public setLogoUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/series/CurrentCompetitionDetail;->logoUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/series/CurrentCompetitionDetail;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setOrder(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/series/CurrentCompetitionDetail;->order:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setSeriesUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/series/CurrentCompetitionDetail;->seriesUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setStartDateTime(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/series/CurrentCompetitionDetail;->startDateTime:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setTourCompetitions(Ljava/util/ArrayList;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/series/TourCompetition;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/series/CurrentCompetitionDetail;->tourCompetitions:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-void
.end method

.method public setTourId(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/series/CurrentCompetitionDetail;->tourId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method
