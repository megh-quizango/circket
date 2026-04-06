.class public final synthetic Lr/r;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lr/u;


# instance fields
.field public final synthetic a:Lr/w;

.field public final synthetic b:I

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lr/w;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lr/r;->a:Lr/w;

    .line 5
    .line 6
    iput p2, p0, Lr/r;->b:I

    .line 7
    .line 8
    iput p3, p0, Lr/r;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    sget-boolean v0, Lr/w;->d0:Z

    .line 2
    .line 3
    iget-object v0, p0, Lr/r;->a:Lr/w;

    .line 4
    .line 5
    iget-object v1, v0, Lr/w;->j:Lr/i;

    .line 6
    .line 7
    iget v2, p0, Lr/r;->b:I

    .line 8
    .line 9
    iget v3, p0, Lr/r;->c:I

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    iget-object v1, v0, Lr/w;->o:Ljava/util/ArrayList;

    .line 14
    .line 15
    new-instance v4, Lr/r;

    .line 16
    .line 17
    invoke-direct {v4, v0, v2, v3}, Lr/r;-><init>(Lr/w;II)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    iget-object v0, v0, Lr/w;->k:Le0/g;

    .line 25
    .line 26
    int-to-float v1, v2

    .line 27
    int-to-float v2, v3

    .line 28
    const v3, 0x3f7d70a4    # 0.99f

    .line 29
    .line 30
    .line 31
    add-float/2addr v2, v3

    .line 32
    invoke-virtual {v0, v1, v2}, Le0/g;->i(FF)V

    .line 33
    .line 34
    .line 35
    return-void
.end method
