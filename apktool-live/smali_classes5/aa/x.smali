.class public final Laa/x;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Laa/h;


# instance fields
.field public final a:Laa/h;

.field public final b:Ls9/c;


# direct methods
.method public constructor <init>(Laa/h;Ls9/c;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Laa/h;",
            "Ls9/c;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "sequence"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "transformer"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Laa/x;->a:Laa/h;

    .line 15
    .line 16
    iput-object p2, p0, Laa/x;->b:Ls9/c;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final iterator()Ljava/util/Iterator;
    .locals 1

    .line 1
    new-instance v0, Laa/w;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Laa/w;-><init>(Laa/x;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
