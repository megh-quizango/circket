.class public final Lea/y1;
.super Lea/m1;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final n:Li9/e;


# direct methods
.method public constructor <init>(Li9/e;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li9/e<",
            "-",
            "Ld9/r0;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lea/m1;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lea/y1;->n:Li9/e;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final i()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final j(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    sget p1, Ld9/u;->j:I

    .line 2
    .line 3
    sget-object p1, Ld9/r0;->a:Ld9/r0;

    .line 4
    .line 5
    iget-object v0, p0, Lea/y1;->n:Li9/e;

    .line 6
    .line 7
    invoke-interface {v0, p1}, Li9/e;->resumeWith(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
