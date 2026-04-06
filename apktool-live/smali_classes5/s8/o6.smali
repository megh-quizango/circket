.class public final Ls8/o6;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls8/i6;


# instance fields
.field public final j:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Ls8/o6;->j:I

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final call()Ls8/n6;
    .locals 2

    .line 1
    new-instance v0, Ls8/t6;

    .line 2
    .line 3
    iget v1, p0, Ls8/o6;->j:I

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ls8/t6;-><init>(I)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method
