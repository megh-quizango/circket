.class public Lcom/livecricket/matchupdate/fastcricketscore/Models/MatchModel;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field private banner:Ljava/lang/String;

.field private match_name:Ljava/lang/String;

.field private tv_name:Ljava/lang/String;

.field private urls:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;",
            ">;"
        }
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
.method public getBanner()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/MatchModel;->banner:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMatch_name()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/MatchModel;->match_name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTv_name()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/MatchModel;->tv_name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getUrls()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/MatchModel;->urls:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public setBanner(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/MatchModel;->banner:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setMatch_name(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/MatchModel;->match_name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setTv_name(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/MatchModel;->tv_name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setUrls(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/MatchModel;->urls:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method
