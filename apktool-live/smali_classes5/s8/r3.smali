.class public final Ls8/r3;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lg8/e;
.implements Li8/b;


# instance fields
.field public final j:Lg8/r;

.field public final k:Lk8/f;

.field public l:Ljava/lang/Object;

.field public volatile m:Z

.field public n:Z


# direct methods
.method public constructor <init>(Lg8/r;Lk8/c;Lk8/f;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/r3;->j:Lg8/r;

    .line 5
    .line 6
    iput-object p3, p0, Ls8/r3;->k:Lk8/f;

    .line 7
    .line 8
    iput-object p4, p0, Ls8/r3;->l:Ljava/lang/Object;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)V
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, Ls8/r3;->k:Lk8/f;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lk8/f;->accept(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :catchall_0
    move-exception p1

    .line 8
    invoke-static {p1}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p1}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final dispose()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Ls8/r3;->m:Z

    .line 3
    .line 4
    return-void
.end method
