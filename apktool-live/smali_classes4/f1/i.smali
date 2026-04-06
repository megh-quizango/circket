.class public final Lf1/i;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lf1/j;


# instance fields
.field public final j:Ljava/lang/Object;

.field public volatile k:Ljava/lang/Object;


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-array p1, p1, [Ljava/lang/Object;

    iput-object p1, p0, Lf1/i;->j:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lf1/i;->j:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Ln0/b;
    .locals 4

    .line 1
    iget-object v0, p0, Lf1/i;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ln0/b;

    .line 4
    .line 5
    if-nez v0, :cond_5

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-object v0, p0, Lf1/i;->k:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Ln0/b;

    .line 11
    .line 12
    if-nez v0, :cond_3

    .line 13
    .line 14
    iget-object v0, p0, Lf1/i;->j:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, Ln0/a;

    .line 17
    .line 18
    check-cast v0, Ln0/h;

    .line 19
    .line 20
    iget-object v1, v0, Ln0/h;->b:Ln0/g;

    .line 21
    .line 22
    invoke-interface {v1}, Ln0/g;->d()Ljava/io/File;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    const/4 v2, 0x0

    .line 27
    if-nez v1, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-virtual {v1}, Ljava/io/File;->isDirectory()Z

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    if-nez v3, :cond_1

    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/io/File;->mkdirs()Z

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    if-eqz v3, :cond_2

    .line 41
    .line 42
    :cond_1
    iget-wide v2, v0, Ln0/h;->a:J

    .line 43
    .line 44
    new-instance v0, Ln0/i;

    .line 45
    .line 46
    invoke-direct {v0, v1, v2, v3}, Ln0/i;-><init>(Ljava/io/File;J)V

    .line 47
    .line 48
    .line 49
    move-object v2, v0

    .line 50
    :cond_2
    :goto_0
    iput-object v2, p0, Lf1/i;->k:Ljava/lang/Object;

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :catchall_0
    move-exception v0

    .line 54
    goto :goto_2

    .line 55
    :cond_3
    :goto_1
    iget-object v0, p0, Lf1/i;->k:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast v0, Ln0/b;

    .line 58
    .line 59
    if-nez v0, :cond_4

    .line 60
    .line 61
    new-instance v0, Ln0/c;

    .line 62
    .line 63
    invoke-direct {v0}, Ln0/c;-><init>()V

    .line 64
    .line 65
    .line 66
    iput-object v0, p0, Lf1/i;->k:Ljava/lang/Object;

    .line 67
    .line 68
    :cond_4
    monitor-exit p0

    .line 69
    goto :goto_3

    .line 70
    :goto_2
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 71
    throw v0

    .line 72
    :cond_5
    :goto_3
    iget-object v0, p0, Lf1/i;->k:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast v0, Ln0/b;

    .line 75
    .line 76
    return-object v0
.end method

.method public get()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lf1/i;->k:Ljava/lang/Object;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    monitor-enter p0

    .line 6
    :try_start_0
    iget-object v0, p0, Lf1/i;->k:Ljava/lang/Object;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lf1/i;->j:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, Lf1/j;

    .line 13
    .line 14
    invoke-interface {v0}, Lf1/j;->get()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const-string v1, "Argument must not be null"

    .line 19
    .line 20
    invoke-static {v0, v1}, Lf1/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lf1/i;->k:Ljava/lang/Object;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception v0

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    :goto_0
    monitor-exit p0

    .line 29
    goto :goto_2

    .line 30
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    throw v0

    .line 32
    :cond_1
    :goto_2
    iget-object v0, p0, Lf1/i;->k:Ljava/lang/Object;

    .line 33
    .line 34
    return-object v0
.end method
