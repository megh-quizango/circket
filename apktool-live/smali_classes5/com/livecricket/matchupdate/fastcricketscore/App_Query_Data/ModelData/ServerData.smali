.class public Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/ServerData;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field private server_image:Ljava/lang/String;

.field private title:Ljava/lang/String;

.field private url:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/ServerData;->server_image:Ljava/lang/String;

    .line 4
    iput-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/ServerData;->url:Ljava/lang/String;

    .line 5
    iput-object p3, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/ServerData;->title:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public getServer_image()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/ServerData;->server_image:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTitle()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/ServerData;->title:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getUrl()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/ServerData;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
