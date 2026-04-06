.class public final synthetic Lr/q;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lr/u;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lr/w;

.field public final synthetic c:F


# direct methods
.method public synthetic constructor <init>(Lr/w;FI)V
    .locals 0

    .line 1
    iput p3, p0, Lr/q;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lr/q;->b:Lr/w;

    .line 4
    .line 5
    iput p2, p0, Lr/q;->c:F

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget v0, p0, Lr/q;->a:I

    .line 2
    .line 3
    iget v1, p0, Lr/q;->c:F

    .line 4
    .line 5
    iget-object v2, p0, Lr/q;->b:Lr/w;

    .line 6
    .line 7
    packed-switch v0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    sget-boolean v0, Lr/w;->d0:Z

    .line 11
    .line 12
    invoke-virtual {v2, v1}, Lr/w;->u(F)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    sget-boolean v0, Lr/w;->d0:Z

    .line 17
    .line 18
    iget-object v0, v2, Lr/w;->j:Lr/i;

    .line 19
    .line 20
    if-nez v0, :cond_0

    .line 21
    .line 22
    iget-object v0, v2, Lr/w;->o:Ljava/util/ArrayList;

    .line 23
    .line 24
    new-instance v3, Lr/q;

    .line 25
    .line 26
    const/4 v4, 0x1

    .line 27
    invoke-direct {v3, v2, v1, v4}, Lr/q;-><init>(Lr/w;FI)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    iget v3, v0, Lr/i;->l:F

    .line 35
    .line 36
    iget v0, v0, Lr/i;->m:F

    .line 37
    .line 38
    invoke-static {v3, v0, v1}, Le0/i;->f(FFF)F

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    float-to-int v0, v0

    .line 43
    invoke-virtual {v2, v0}, Lr/w;->s(I)V

    .line 44
    .line 45
    .line 46
    :goto_0
    return-void

    .line 47
    :pswitch_1
    sget-boolean v0, Lr/w;->d0:Z

    .line 48
    .line 49
    iget-object v0, v2, Lr/w;->j:Lr/i;

    .line 50
    .line 51
    if-nez v0, :cond_1

    .line 52
    .line 53
    iget-object v0, v2, Lr/w;->o:Ljava/util/ArrayList;

    .line 54
    .line 55
    new-instance v3, Lr/q;

    .line 56
    .line 57
    const/4 v4, 0x0

    .line 58
    invoke-direct {v3, v2, v1, v4}, Lr/q;-><init>(Lr/w;FI)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_1
    iget-object v2, v2, Lr/w;->k:Le0/g;

    .line 66
    .line 67
    iget v3, v0, Lr/i;->l:F

    .line 68
    .line 69
    iget v0, v0, Lr/i;->m:F

    .line 70
    .line 71
    invoke-static {v3, v0, v1}, Le0/i;->f(FFF)F

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    iget v1, v2, Le0/g;->s:F

    .line 76
    .line 77
    invoke-virtual {v2, v1, v0}, Le0/g;->i(FF)V

    .line 78
    .line 79
    .line 80
    :goto_1
    return-void

    .line 81
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
