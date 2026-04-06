.class public final Lwa/g;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lwa/f;


# instance fields
.field public final synthetic a:Lwa/e;


# direct methods
.method public constructor <init>(Lwa/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lwa/g;->a:Lwa/e;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Lz9/c;Ls9/c;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lwa/g;->a:Lwa/e;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, p1, p2, v1}, Lwa/e;->h(Lz9/c;Ls9/c;Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final b(Lz9/c;Lpa/b;)V
    .locals 2

    .line 1
    const-string v0, "serializer"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lwa/a$a;

    .line 7
    .line 8
    invoke-direct {v0, p2}, Lwa/a$a;-><init>(Lpa/b;)V

    .line 9
    .line 10
    .line 11
    const/4 p2, 0x1

    .line 12
    iget-object v1, p0, Lwa/g;->a:Lwa/e;

    .line 13
    .line 14
    invoke-virtual {v1, p1, v0, p2}, Lwa/e;->j(Lz9/c;Lwa/a;Z)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final c(Lz9/c;Lz9/c;Lpa/b;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lwa/g;->a:Lwa/e;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, p1, p2, p3, v1}, Lwa/e;->i(Lz9/c;Lz9/c;Lpa/b;Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final d(Lz9/c;Ls9/c;)V
    .locals 2

    .line 1
    const-string v0, "kClass"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "provider"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lwa/a$b;

    .line 12
    .line 13
    invoke-direct {v0, p2}, Lwa/a$b;-><init>(Ls9/c;)V

    .line 14
    .line 15
    .line 16
    const/4 p2, 0x1

    .line 17
    iget-object v1, p0, Lwa/g;->a:Lwa/e;

    .line 18
    .line 19
    invoke-virtual {v1, p1, v0, p2}, Lwa/e;->j(Lz9/c;Lwa/a;Z)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final e(Lz9/c;Ls9/c;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lwa/g;->a:Lwa/e;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, p1, p2, v1}, Lwa/e;->g(Lz9/c;Ls9/c;Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method
