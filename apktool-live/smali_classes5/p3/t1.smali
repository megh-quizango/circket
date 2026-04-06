.class public final Lp3/t1;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lo3/l;


# instance fields
.field public final synthetic a:Lo3/x;

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lo3/x;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lp3/t1;->a:Lo3/x;

    .line 5
    .line 6
    iput-object p2, p0, Lp3/t1;->b:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lp3/t1;->a:Lo3/x;

    .line 2
    .line 3
    iget-object v0, v0, Lo3/x;->k:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Lo3/l;

    .line 6
    .line 7
    invoke-interface {v0, p1}, Lo3/l;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
