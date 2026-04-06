.class public Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Team;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/io/Serializable;


# static fields
.field private static final serialVersionUID:J = 0xc7bd1d6808401b7L


# instance fields
.field private backgroundImageUrl:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "BackgroundImageUrl"
    .end annotation
.end field

.field private id:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Id"
    .end annotation
.end field

.field private isActive:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "IsActive"
    .end annotation
.end field

.field private legacyTeamId:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "LegacyTeamId"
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

.field private shortName:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "ShortName"
    .end annotation
.end field

.field private teamColor:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "TeamColor"
    .end annotation
.end field

.field private teambadgeImageUrl:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "TeambadgeImageUrl"
    .end annotation
.end field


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


# virtual methods
.method public getBackgroundImageUrl()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Team;->backgroundImageUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getId()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Team;->id:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getIsActive()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Team;->isActive:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLegacyTeamId()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Team;->legacyTeamId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLogoUrl()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Team;->logoUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Team;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getShortName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Team;->shortName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTeamColor()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Team;->teamColor:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTeambadgeImageUrl()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Team;->teambadgeImageUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public setBackgroundImageUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Team;->backgroundImageUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setId(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Team;->id:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setIsActive(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Team;->isActive:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public setLegacyTeamId(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Team;->legacyTeamId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setLogoUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Team;->logoUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Team;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setShortName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Team;->shortName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setTeamColor(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Team;->teamColor:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setTeambadgeImageUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Team;->teambadgeImageUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
