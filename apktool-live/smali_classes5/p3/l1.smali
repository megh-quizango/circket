.class public final Lp3/l1;
.super Lp3/z2;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final synthetic k:Lo3/l;


# direct methods
.method public constructor <init>(Ljava/util/Iterator;Lo3/l;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lp3/l1;->k:Lo3/l;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lp3/z2;-><init>(Ljava/util/Iterator;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lp3/l1;->k:Lo3/l;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lo3/l;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
