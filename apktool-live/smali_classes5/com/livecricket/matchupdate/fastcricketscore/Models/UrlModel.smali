.class public Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroid/os/Parcelable;


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private banner:Ljava/lang/String;

.field private hide_logo:Ljava/lang/String;

.field private hide_logo_bottom:Ljava/lang/String;

.field private isRedirect:Z

.field private link:Ljava/lang/String;

.field private name:Ljava/lang/String;

.field private web:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Landroid/os/Parcel;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->banner:Ljava/lang/String;

    .line 4
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iput-boolean v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->isRedirect:Z

    .line 5
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->link:Ljava/lang/String;

    .line 6
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->name:Ljava/lang/String;

    .line 7
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->web:Ljava/lang/String;

    .line 8
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->hide_logo:Ljava/lang/String;

    .line 9
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->hide_logo_bottom:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public describeContents()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public getBanner()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->banner:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getHideBottomLogo()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->hide_logo_bottom:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getHideLogo()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->hide_logo:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLink()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->link:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getWeb()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->web:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public isRedirect()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->isRedirect:Z

    .line 2
    .line 3
    return v0
.end method

.method public setBanner(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->banner:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setHideBottomLogo(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->hide_logo_bottom:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setHideLogo(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->hide_logo:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setLink(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->link:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setRedirect(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->isRedirect:Z

    .line 2
    .line 3
    return-void
.end method

.method public setWeb(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->web:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 0

    .line 1
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->banner:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-boolean p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->isRedirect:Z

    .line 7
    .line 8
    int-to-byte p2, p2

    .line 9
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeByte(B)V

    .line 10
    .line 11
    .line 12
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->link:Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->name:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->web:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->hide_logo:Ljava/lang/String;

    .line 28
    .line 29
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->hide_logo_bottom:Ljava/lang/String;

    .line 33
    .line 34
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method
