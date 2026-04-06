.class public final Ls8/f;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/util/Iterator;


# instance fields
.field public j:Ljava/lang/Object;

.field public final synthetic k:Ls8/g;


# direct methods
.method public constructor <init>(Ls8/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/f;->k:Ls8/g;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final hasNext()Z
    .locals 3

    .line 1
    iget-object v0, p0, Ls8/f;->k:Ls8/g;

    .line 2
    .line 3
    iget-object v0, v0, Ls8/g;->k:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object v0, p0, Ls8/f;->j:Ljava/lang/Object;

    .line 6
    .line 7
    sget-object v1, Lx8/l;->j:Lx8/l;

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    if-ne v0, v1, :cond_0

    .line 11
    .line 12
    move v0, v2

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    xor-int/2addr v0, v2

    .line 16
    return v0
.end method

.method public final next()Ljava/lang/Object;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget-object v1, p0, Ls8/f;->j:Ljava/lang/Object;

    .line 3
    .line 4
    if-nez v1, :cond_0

    .line 5
    .line 6
    iget-object v1, p0, Ls8/f;->k:Ls8/g;

    .line 7
    .line 8
    iget-object v1, v1, Ls8/g;->k:Ljava/lang/Object;

    .line 9
    .line 10
    iput-object v1, p0, Ls8/f;->j:Ljava/lang/Object;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :catchall_0
    move-exception v1

    .line 14
    goto :goto_2

    .line 15
    :cond_0
    :goto_0
    iget-object v1, p0, Ls8/f;->j:Ljava/lang/Object;

    .line 16
    .line 17
    sget-object v2, Lx8/l;->j:Lx8/l;

    .line 18
    .line 19
    if-ne v1, v2, :cond_1

    .line 20
    .line 21
    const/4 v2, 0x1

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    const/4 v2, 0x0

    .line 24
    :goto_1
    if-nez v2, :cond_3

    .line 25
    .line 26
    instance-of v2, v1, Lx8/k;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    .line 28
    if-nez v2, :cond_2

    .line 29
    .line 30
    iput-object v0, p0, Ls8/f;->j:Ljava/lang/Object;

    .line 31
    .line 32
    return-object v1

    .line 33
    :cond_2
    :try_start_1
    check-cast v1, Lx8/k;

    .line 34
    .line 35
    iget-object v1, v1, Lx8/k;->j:Ljava/lang/Throwable;

    .line 36
    .line 37
    invoke-static {v1}, Lx8/h;->d(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    throw v1

    .line 42
    :cond_3
    new-instance v1, Ljava/util/NoSuchElementException;

    .line 43
    .line 44
    invoke-direct {v1}, Ljava/util/NoSuchElementException;-><init>()V

    .line 45
    .line 46
    .line 47
    throw v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 48
    :goto_2
    iput-object v0, p0, Ls8/f;->j:Ljava/lang/Object;

    .line 49
    .line 50
    throw v1
.end method

.method public final remove()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v1, "Read only iterator"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw v0
.end method
