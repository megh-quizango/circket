.class public final Lea/p;
.super Lea/m1;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lea/o;


# instance fields
.field public final n:Lea/q;


# direct methods
.method public constructor <init>(Lea/q;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lea/m1;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lea/p;->n:Lea/q;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lea/m1;->h()Lea/n1;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lea/n1;->z(Ljava/lang/Throwable;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public final i()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final j(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lea/m1;->h()Lea/n1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Lea/p;->n:Lea/q;

    .line 6
    .line 7
    check-cast v0, Lea/n1;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Lea/n1;->v(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    return-void
.end method
