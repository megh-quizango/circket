.class public final Lt8/a;
.super Lg8/w;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final a:Lg8/y;

.field public final b:Lk8/n;


# direct methods
.method public constructor <init>(Lg8/y;Lk8/n;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/y;",
            "Lk8/n;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lg8/w;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lt8/a;->a:Lg8/y;

    .line 5
    .line 6
    iput-object p2, p0, Lt8/a;->b:Lk8/n;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final c(Lg8/x;)V
    .locals 3

    .line 1
    new-instance v0, Ld0/c;

    .line 2
    .line 3
    iget-object v1, p0, Lt8/a;->b:Lk8/n;

    .line 4
    .line 5
    const/16 v2, 0x1c

    .line 6
    .line 7
    invoke-direct {v0, v2, p1, v1}, Ld0/c;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lt8/a;->a:Lg8/y;

    .line 11
    .line 12
    check-cast p1, Lg8/w;

    .line 13
    .line 14
    invoke-virtual {p1, v0}, Lg8/w;->b(Lg8/x;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
