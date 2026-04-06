.class public final synthetic Lga/b;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/f;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Ljava/lang/Object;

.field public final synthetic l:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lga/b;->j:I

    .line 2
    .line 3
    iput-object p2, p0, Lga/b;->k:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lga/b;->l:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget v0, p0, Lga/b;->j:I

    .line 2
    .line 3
    sget-object v1, Ld9/r0;->a:Ld9/r0;

    .line 4
    .line 5
    iget-object v2, p0, Lga/b;->l:Ljava/lang/Object;

    .line 6
    .line 7
    iget-object v3, p0, Lga/b;->k:Ljava/lang/Object;

    .line 8
    .line 9
    packed-switch v0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    check-cast v3, Lna/b;

    .line 13
    .line 14
    check-cast v2, Lna/b$a;

    .line 15
    .line 16
    check-cast p1, Ljava/lang/Throwable;

    .line 17
    .line 18
    check-cast p2, Ld9/r0;

    .line 19
    .line 20
    check-cast p3, Li9/j;

    .line 21
    .line 22
    sget-object p1, Lna/b;->h:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 23
    .line 24
    iget-object p2, v2, Lna/b$a;->k:Ljava/lang/Object;

    .line 25
    .line 26
    invoke-virtual {p1, v3, p2}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iget-object p1, v2, Lna/b$a;->k:Ljava/lang/Object;

    .line 30
    .line 31
    invoke-virtual {v3, p1}, Lna/b;->f(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    return-object v1

    .line 35
    :pswitch_0
    check-cast v3, Landroid/text/Spannable;

    .line 36
    .line 37
    check-cast v2, Ls9/g;

    .line 38
    .line 39
    check-cast p1, Landroidx/compose/ui/text/SpanStyle;

    .line 40
    .line 41
    check-cast p2, Ljava/lang/Integer;

    .line 42
    .line 43
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 44
    .line 45
    .line 46
    move-result p2

    .line 47
    check-cast p3, Ljava/lang/Integer;

    .line 48
    .line 49
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 50
    .line 51
    .line 52
    move-result p3

    .line 53
    invoke-static {v3, v2, p1, p2, p3}, Landroidx/compose/ui/text/platform/extensions/SpannableExtensions_androidKt;->a(Landroid/text/Spannable;Ls9/g;Landroidx/compose/ui/text/SpanStyle;II)Ld9/r0;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    return-object p1

    .line 58
    :pswitch_1
    check-cast v3, Ls9/c;

    .line 59
    .line 60
    check-cast p1, Ljava/lang/Throwable;

    .line 61
    .line 62
    check-cast p3, Li9/j;

    .line 63
    .line 64
    sget-object p1, Lga/c;->l:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    .line 65
    .line 66
    invoke-static {v3, v2, p3}, Lea/f0;->i(Ls9/c;Ljava/lang/Object;Li9/j;)V

    .line 67
    .line 68
    .line 69
    return-object v1

    .line 70
    nop

    .line 71
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
