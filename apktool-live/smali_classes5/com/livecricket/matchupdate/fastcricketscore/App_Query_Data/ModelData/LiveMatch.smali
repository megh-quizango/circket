.class public Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/LiveMatch;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field private image:Ljava/lang/String;

.field private server_data:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/ServerData;",
            ">;"
        }
    .end annotation
.end field

.field private title:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/ServerData;",
            ">;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/LiveMatch;->title:Ljava/lang/String;

    .line 4
    iput-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/LiveMatch;->image:Ljava/lang/String;

    .line 5
    iput-object p3, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/LiveMatch;->server_data:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public getImage()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/LiveMatch;->image:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getServer_data()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/ServerData;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/LiveMatch;->server_data:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTitle()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/LiveMatch;->title:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
