.class public final Ly0/s;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic j:Z

.field public final synthetic k:Ly0/t;


# direct methods
.method public constructor <init>(Ly0/t;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ly0/s;->k:Ly0/t;

    .line 5
    .line 6
    iput-boolean p2, p0, Ly0/s;->j:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    invoke-static {}, Lf1/q;->a()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Ly0/s;->k:Ly0/t;

    .line 5
    .line 6
    iget-object v0, v0, Ly0/t;->a:Lh0/c;

    .line 7
    .line 8
    iget-boolean v1, v0, Lh0/c;->a:Z

    .line 9
    .line 10
    iget-boolean v2, p0, Ly0/s;->j:Z

    .line 11
    .line 12
    iput-boolean v2, v0, Lh0/c;->a:Z

    .line 13
    .line 14
    if-eq v1, v2, :cond_0

    .line 15
    .line 16
    iget-object v0, v0, Lh0/c;->b:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v0, Ly0/r;

    .line 19
    .line 20
    invoke-virtual {v0, v2}, Ly0/r;->a(Z)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method
