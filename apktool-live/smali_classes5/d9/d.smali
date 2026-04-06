.class public final Ld9/d;
.super Ld9/c;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Li9/e;


# instance fields
.field public final j:Ls9/f;

.field public k:Ljava/lang/Object;

.field public l:Li9/e;

.field public m:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Ls9/f;Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls9/f;",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "block"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-direct {p0, v0}, Ld9/c;-><init>(Lkotlin/jvm/internal/k;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, Ld9/d;->j:Ls9/f;

    .line 11
    .line 12
    iput-object p2, p0, Ld9/d;->k:Ljava/lang/Object;

    .line 13
    .line 14
    iput-object p0, p0, Ld9/d;->l:Li9/e;

    .line 15
    .line 16
    sget-object p1, Ld9/b;->a:Lj9/a;

    .line 17
    .line 18
    iput-object p1, p0, Ld9/d;->m:Ljava/lang/Object;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final a(Lva/b0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ld9/d;->l:Li9/e;

    .line 2
    .line 3
    sget-object p1, Ld9/r0;->a:Ld9/r0;

    .line 4
    .line 5
    iput-object p1, p0, Ld9/d;->k:Ljava/lang/Object;

    .line 6
    .line 7
    sget-object p1, Lj9/a;->j:Lj9/a;

    .line 8
    .line 9
    return-void
.end method

.method public final getContext()Li9/j;
    .locals 1

    .line 1
    sget-object v0, Li9/k;->j:Li9/k;

    .line 2
    .line 3
    return-object v0
.end method

.method public final resumeWith(Ljava/lang/Object;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Ld9/d;->l:Li9/e;

    .line 3
    .line 4
    iput-object p1, p0, Ld9/d;->m:Ljava/lang/Object;

    .line 5
    .line 6
    return-void
.end method
