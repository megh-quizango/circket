.class public final synthetic Lcom/google/android/material/timepicker/t;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/google/android/material/timepicker/t;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/google/android/material/timepicker/t;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(IZ)V
    .locals 4

    .line 1
    iget v0, p0, Lcom/google/android/material/timepicker/t;->a:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    iget-object v3, p0, Lcom/google/android/material/timepicker/t;->b:Ljava/lang/Object;

    .line 6
    .line 7
    packed-switch v0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v3, Lcom/google/android/material/timepicker/s;

    .line 11
    .line 12
    if-nez p2, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    sget p2, Lcom/google/android/material/R$id;->material_clock_period_pm_button:I

    .line 16
    .line 17
    if-ne p1, p2, :cond_1

    .line 18
    .line 19
    move v1, v2

    .line 20
    :cond_1
    iget-object p1, v3, Lcom/google/android/material/timepicker/s;->k:Lcom/google/android/material/timepicker/k;

    .line 21
    .line 22
    invoke-virtual {p1, v1}, Lcom/google/android/material/timepicker/k;->d(I)V

    .line 23
    .line 24
    .line 25
    :goto_0
    return-void

    .line 26
    :pswitch_0
    check-cast v3, Lcom/google/android/material/timepicker/TimePickerView;

    .line 27
    .line 28
    if-nez p2, :cond_2

    .line 29
    .line 30
    sget p1, Lcom/google/android/material/timepicker/TimePickerView;->r:I

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_2
    iget-object p2, v3, Lcom/google/android/material/timepicker/TimePickerView;->o:Lcom/google/android/material/timepicker/m;

    .line 34
    .line 35
    if-eqz p2, :cond_4

    .line 36
    .line 37
    sget v0, Lcom/google/android/material/R$id;->material_clock_period_pm_button:I

    .line 38
    .line 39
    if-ne p1, v0, :cond_3

    .line 40
    .line 41
    move v1, v2

    .line 42
    :cond_3
    iget-object p1, p2, Lcom/google/android/material/timepicker/m;->k:Lcom/google/android/material/timepicker/k;

    .line 43
    .line 44
    invoke-virtual {p1, v1}, Lcom/google/android/material/timepicker/k;->d(I)V

    .line 45
    .line 46
    .line 47
    :cond_4
    :goto_1
    return-void

    .line 48
    nop

    .line 49
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
