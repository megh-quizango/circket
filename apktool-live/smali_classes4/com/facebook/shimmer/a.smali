.class public Lcom/facebook/shimmer/a;
.super Lcom/facebook/shimmer/b;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/facebook/shimmer/b;-><init>()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/facebook/shimmer/b;->a:Lcom/facebook/shimmer/d;

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    iput-boolean v1, v0, Lcom/facebook/shimmer/d;->p:Z

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final c()Lcom/facebook/shimmer/b;
    .locals 0

    .line 1
    return-object p0
.end method
