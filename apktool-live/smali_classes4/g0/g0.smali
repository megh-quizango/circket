.class public final synthetic Lg0/g0;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroidx/core/util/Consumer;


# instance fields
.field public final synthetic j:Lg0/l;


# direct methods
.method public synthetic constructor <init>(Lg0/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lg0/g0;->j:Lg0/l;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 4

    .line 1
    check-cast p1, Lg0/h;

    .line 2
    .line 3
    new-instance v0, Ld0/c;

    .line 4
    .line 5
    new-instance v1, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    new-instance v2, Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 13
    .line 14
    .line 15
    const/4 v3, 0x4

    .line 16
    invoke-direct {v0, v3, v1, v2}, Ld0/c;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, Lg0/g0;->j:Lg0/l;

    .line 20
    .line 21
    check-cast v1, Ln4/c;

    .line 22
    .line 23
    invoke-virtual {v1, p1, v0}, Ln4/c;->b(Lg0/h;Ld0/c;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method
