.class public final Lha/q1;
.super Lk9/c;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public j:Lha/r1;

.field public k:Lia/s;

.field public synthetic l:Ljava/lang/Object;

.field public final synthetic m:Lha/r1;

.field public n:I


# direct methods
.method public constructor <init>(Lha/r1;Lk9/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lha/q1;->m:Lha/r1;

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
    iput-object p1, p0, Lha/q1;->l:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lha/q1;->n:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lha/q1;->n:I

    .line 9
    .line 10
    iget-object p1, p0, Lha/q1;->m:Lha/r1;

    .line 11
    .line 12
    invoke-virtual {p1, p0}, Lha/r1;->b(Lk9/c;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method
