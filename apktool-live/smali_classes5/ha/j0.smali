.class public final Lha/j0;
.super Lk9/c;


# instance fields
.field public j:Lha/k0;

.field public synthetic k:Ljava/lang/Object;

.field public l:I

.field public final synthetic m:Lha/k0;

.field public n:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lha/k0;Li9/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lha/j0;->m:Lha/k0;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lk9/c;-><init>(Li9/e;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iput-object p1, p0, Lha/j0;->k:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lha/j0;->l:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lha/j0;->l:I

    .line 9
    .line 10
    iget-object p1, p0, Lha/j0;->m:Lha/k0;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, p0}, Lha/k0;->emit(Ljava/lang/Object;Li9/e;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
