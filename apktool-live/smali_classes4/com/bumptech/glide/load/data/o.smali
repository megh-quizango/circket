.class public final Lcom/bumptech/glide/load/data/o;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lcom/bumptech/glide/load/data/g;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/bumptech/glide/load/data/o$a;
    }
.end annotation


# instance fields
.field public final j:Ls0/f0;


# direct methods
.method public constructor <init>(Ljava/io/InputStream;Lm0/b;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ls0/f0;

    .line 5
    .line 6
    invoke-direct {v0, p1, p2}, Ls0/f0;-><init>(Ljava/io/InputStream;Lm0/b;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/bumptech/glide/load/data/o;->j:Ls0/f0;

    .line 10
    .line 11
    const/high16 p1, 0x500000

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Ls0/f0;->mark(I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/load/data/o;->j:Ls0/f0;

    .line 2
    .line 3
    invoke-virtual {v0}, Ls0/f0;->reset()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final b()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/load/data/o;->j:Ls0/f0;

    .line 2
    .line 3
    invoke-virtual {v0}, Ls0/f0;->release()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
