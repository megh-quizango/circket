.class public final synthetic Lg3/i;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroid/view/View$OnTouchListener;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lg3/i;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Lg3/i;->k:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 6

    .line 1
    iget p1, p0, Lg3/i;->j:I

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    iget-object v1, p0, Lg3/i;->k:Ljava/lang/Object;

    .line 5
    .line 6
    packed-switch p1, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    check-cast v1, Lcom/google/android/material/search/SearchView;

    .line 10
    .line 11
    sget p1, Lcom/google/android/material/search/SearchView;->N:I

    .line 12
    .line 13
    invoke-virtual {v1}, Lcom/google/android/material/search/SearchView;->h()Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    invoke-virtual {v1}, Lcom/google/android/material/search/SearchView;->f()V

    .line 20
    .line 21
    .line 22
    :cond_0
    return v0

    .line 23
    :pswitch_0
    check-cast v1, Lg3/l;

    .line 24
    .line 25
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getAction()I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    const/4 p2, 0x1

    .line 30
    if-ne p1, p2, :cond_3

    .line 31
    .line 32
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 33
    .line 34
    .line 35
    move-result-wide v2

    .line 36
    iget-wide v4, v1, Lg3/l;->o:J

    .line 37
    .line 38
    sub-long/2addr v2, v4

    .line 39
    const-wide/16 v4, 0x0

    .line 40
    .line 41
    cmp-long p1, v2, v4

    .line 42
    .line 43
    if-ltz p1, :cond_1

    .line 44
    .line 45
    const-wide/16 v4, 0x12c

    .line 46
    .line 47
    cmp-long p1, v2, v4

    .line 48
    .line 49
    if-lez p1, :cond_2

    .line 50
    .line 51
    :cond_1
    iput-boolean v0, v1, Lg3/l;->m:Z

    .line 52
    .line 53
    :cond_2
    invoke-virtual {v1}, Lg3/l;->t()V

    .line 54
    .line 55
    .line 56
    iput-boolean p2, v1, Lg3/l;->m:Z

    .line 57
    .line 58
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 59
    .line 60
    .line 61
    move-result-wide p1

    .line 62
    iput-wide p1, v1, Lg3/l;->o:J

    .line 63
    .line 64
    :cond_3
    return v0

    .line 65
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
