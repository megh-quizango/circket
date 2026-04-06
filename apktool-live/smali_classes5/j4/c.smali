.class public abstract Lj4/c;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final a:J

.field public final b:Lj4/b;

.field public c:J

.field public d:J

.field public final e:Z

.field public f:J


# direct methods
.method public constructor <init>(JJZ)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lj4/b;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lj4/b;-><init>(Lj4/c;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lj4/c;->b:Lj4/b;

    .line 10
    .line 11
    iput-wide p1, p0, Lj4/c;->c:J

    .line 12
    .line 13
    iput-wide p3, p0, Lj4/c;->a:J

    .line 14
    .line 15
    iput-boolean p5, p0, Lj4/c;->e:Z

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public abstract a()V
.end method

.method public final b()V
    .locals 6

    .line 1
    iget-wide v0, p0, Lj4/c;->d:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-lez v4, :cond_0

    .line 8
    .line 9
    iput-wide v0, p0, Lj4/c;->c:J

    .line 10
    .line 11
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    iget-wide v4, p0, Lj4/c;->c:J

    .line 16
    .line 17
    add-long/2addr v0, v4

    .line 18
    iput-wide v0, p0, Lj4/c;->f:J

    .line 19
    .line 20
    const/4 v0, 0x1

    .line 21
    iget-object v1, p0, Lj4/c;->b:Lj4/b;

    .line 22
    .line 23
    invoke-virtual {v1, v0}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 28
    .line 29
    .line 30
    iput-wide v2, p0, Lj4/c;->d:J

    .line 31
    .line 32
    :cond_0
    return-void
.end method
