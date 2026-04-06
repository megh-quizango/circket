.class public final synthetic Lr/p;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lr/u;


# instance fields
.field public final synthetic a:Lr/w;

.field public final synthetic b:Lx/f;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Lf0/c;


# direct methods
.method public synthetic constructor <init>(Lr/w;Lx/f;Ljava/lang/Object;Lf0/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lr/p;->a:Lr/w;

    .line 5
    .line 6
    iput-object p2, p0, Lr/p;->b:Lx/f;

    .line 7
    .line 8
    iput-object p3, p0, Lr/p;->c:Ljava/lang/Object;

    .line 9
    .line 10
    iput-object p4, p0, Lr/p;->d:Lf0/c;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    sget-boolean v0, Lr/w;->d0:Z

    .line 2
    .line 3
    iget-object v0, p0, Lr/p;->a:Lr/w;

    .line 4
    .line 5
    iget-object v1, p0, Lr/p;->b:Lx/f;

    .line 6
    .line 7
    iget-object v2, p0, Lr/p;->c:Ljava/lang/Object;

    .line 8
    .line 9
    iget-object v3, p0, Lr/p;->d:Lf0/c;

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2, v3}, Lr/w;->a(Lx/f;Ljava/lang/Object;Lf0/c;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
