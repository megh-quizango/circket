.class public final Ls8/m6;
.super Ly8/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final j:Ly8/a;

.field public final k:Lg8/l;


# direct methods
.method public constructor <init>(Ly8/a;Lg8/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ly8/a;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/m6;->j:Ly8/a;

    .line 5
    .line 6
    iput-object p2, p0, Ls8/m6;->k:Lg8/l;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final d(Lk8/f;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/m6;->j:Ly8/a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ly8/a;->d(Lk8/f;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final subscribeActual(Lg8/r;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/m6;->k:Lg8/l;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lg8/l;->subscribe(Lg8/r;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
