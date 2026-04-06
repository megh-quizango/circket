.class public final Ln1/o;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/io/Closeable;


# instance fields
.field public j:Ljavax/inject/Provider;

.field public k:Lcom/bumptech/glide/load/data/i;

.field public l:Ljavax/inject/Provider;

.field public m:Lu1/s;

.field public n:Ljavax/inject/Provider;

.field public o:Ljavax/inject/Provider;

.field public p:Ls1/e;

.field public q:Ls1/b;

.field public r:Lt1/k;

.field public s:Ljavax/inject/Provider;


# virtual methods
.method public final close()V
    .locals 1

    .line 1
    iget-object v0, p0, Ln1/o;->o:Ljavax/inject/Provider;

    .line 2
    .line 3
    invoke-interface {v0}, Ljavax/inject/Provider;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lu1/d;

    .line 8
    .line 9
    check-cast v0, Lu1/o;

    .line 10
    .line 11
    invoke-virtual {v0}, Lu1/o;->close()V

    .line 12
    .line 13
    .line 14
    return-void
.end method
