.class public final Ln0/o;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lg1/e;


# instance fields
.field public final j:Ljava/security/MessageDigest;

.field public final k:Lg1/h;


# direct methods
.method public constructor <init>(Ljava/security/MessageDigest;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lg1/h;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Ln0/o;->k:Lg1/h;

    .line 10
    .line 11
    iput-object p1, p0, Ln0/o;->j:Ljava/security/MessageDigest;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final b()Lg1/h;
    .locals 1

    .line 1
    iget-object v0, p0, Ln0/o;->k:Lg1/h;

    .line 2
    .line 3
    return-object v0
.end method
