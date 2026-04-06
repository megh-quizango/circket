.class public final Lra/r;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/lang/Iterable;
.implements Lt9/a;


# instance fields
.field public final synthetic j:Lra/p;


# direct methods
.method public constructor <init>(Lra/p;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lra/r;->j:Lra/p;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final iterator()Ljava/util/Iterator;
    .locals 2

    .line 1
    new-instance v0, Laa/b;

    .line 2
    .line 3
    iget-object v1, p0, Lra/r;->j:Lra/p;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Laa/b;-><init>(Lra/p;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method
