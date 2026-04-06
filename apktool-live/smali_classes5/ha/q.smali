.class public final Lha/q;
.super Lk9/c;


# instance fields
.field public synthetic j:Ljava/lang/Object;

.field public k:I

.field public final synthetic l:Lha/r;

.field public m:Lha/r;

.field public n:Lha/k;

.field public o:Lia/s;


# direct methods
.method public constructor <init>(Lha/r;Li9/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lha/q;->l:Lha/r;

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
    iput-object p1, p0, Lha/q;->j:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lha/q;->k:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lha/q;->k:I

    .line 9
    .line 10
    iget-object p1, p0, Lha/q;->l:Lha/r;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, p0}, Lha/r;->collect(Lha/k;Li9/e;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
