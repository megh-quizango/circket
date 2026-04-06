.class public final Lr8/c;
.super Lg8/b;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final a:Lg8/l;

.field public final b:Lk8/n;

.field public final c:Lx8/f;

.field public final d:I


# direct methods
.method public constructor <init>(Lg8/l;Lk8/n;Lx8/f;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/l<",
            "Ljava/lang/Object;",
            ">;",
            "Lk8/n;",
            "Lx8/f;",
            "I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lg8/b;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lr8/c;->a:Lg8/l;

    .line 5
    .line 6
    iput-object p2, p0, Lr8/c;->b:Lk8/n;

    .line 7
    .line 8
    iput-object p3, p0, Lr8/c;->c:Lx8/f;

    .line 9
    .line 10
    iput p4, p0, Lr8/c;->d:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final c(Lg8/c;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lr8/c;->a:Lg8/l;

    .line 2
    .line 3
    iget-object v1, p0, Lr8/c;->b:Lk8/n;

    .line 4
    .line 5
    invoke-static {v0, v1, p1}, Lp9/a;->M(Ljava/lang/Object;Lk8/n;Lg8/c;)Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-nez v2, :cond_0

    .line 10
    .line 11
    new-instance v2, Lr8/b;

    .line 12
    .line 13
    iget-object v3, p0, Lr8/c;->c:Lx8/f;

    .line 14
    .line 15
    iget v4, p0, Lr8/c;->d:I

    .line 16
    .line 17
    invoke-direct {v2, p1, v1, v3, v4}, Lr8/b;-><init>(Lg8/c;Lk8/n;Lx8/f;I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v2}, Lg8/l;->subscribe(Lg8/r;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method
