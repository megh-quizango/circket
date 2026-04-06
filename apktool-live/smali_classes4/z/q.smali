.class public Lz/q;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lz/c;


# instance fields
.field public final a:Ly/o;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ly/o;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ly/o;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lz/q;->a:Ly/o;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Lr/w;Lr/i;La0/a;)Lt/d;
    .locals 0

    .line 1
    new-instance p2, Lt/r;

    .line 2
    .line 3
    invoke-direct {p2, p1, p3, p0}, Lt/r;-><init>(Lr/w;La0/a;Lz/q;)V

    .line 4
    .line 5
    .line 6
    return-object p2
.end method
