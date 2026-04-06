.class public abstract Lz8/a;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Li8/b;


# instance fields
.field public final j:Ljava/util/concurrent/CountDownLatch;

.field public final k:Lx8/n;

.field public final l:Lx8/n;

.field public m:Z


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lx8/n;

    .line 5
    .line 6
    invoke-direct {v0}, Lx8/n;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lz8/a;->k:Lx8/n;

    .line 10
    .line 11
    new-instance v0, Lx8/n;

    .line 12
    .line 13
    invoke-direct {v0}, Lx8/n;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lz8/a;->l:Lx8/n;

    .line 17
    .line 18
    new-instance v0, Ljava/util/concurrent/CountDownLatch;

    .line 19
    .line 20
    const/4 v1, 0x1

    .line 21
    invoke-direct {v0, v1}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, Lz8/a;->j:Ljava/util/concurrent/CountDownLatch;

    .line 25
    .line 26
    return-void
.end method
