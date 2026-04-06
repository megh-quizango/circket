.class final Landroidx/compose/material3/DateRangePickerDefaults$DateRangePickerHeadline$6;
.super Lkotlin/jvm/internal/t;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/DateRangePickerDefaults;->DateRangePickerHeadline-0YIUgSQ(Ljava/lang/Long;Ljava/lang/Long;ILandroidx/compose/material3/DatePickerFormatter;Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Ls9/e;Ls9/e;Ls9/e;Landroidx/compose/runtime/Composer;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/t;",
        "Ls9/e;"
    }
.end annotation


# instance fields
.field final synthetic $$changed:I

.field final synthetic $$changed1:I

.field final synthetic $dateFormatter:Landroidx/compose/material3/DatePickerFormatter;

.field final synthetic $datesDelimiter:Ls9/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ls9/e;"
        }
    .end annotation
.end field

.field final synthetic $displayMode:I

.field final synthetic $endDatePlaceholder:Ls9/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ls9/e;"
        }
    .end annotation
.end field

.field final synthetic $endDateText:Ljava/lang/String;

.field final synthetic $modifier:Landroidx/compose/ui/Modifier;

.field final synthetic $selectedEndDateMillis:Ljava/lang/Long;

.field final synthetic $selectedStartDateMillis:Ljava/lang/Long;

.field final synthetic $startDatePlaceholder:Ls9/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ls9/e;"
        }
    .end annotation
.end field

.field final synthetic $startDateText:Ljava/lang/String;

.field final synthetic $tmp7_rcvr:Landroidx/compose/material3/DateRangePickerDefaults;


# direct methods
.method public constructor <init>(Landroidx/compose/material3/DateRangePickerDefaults;Ljava/lang/Long;Ljava/lang/Long;ILandroidx/compose/material3/DatePickerFormatter;Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Ls9/e;Ls9/e;Ls9/e;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/DateRangePickerDefaults;",
            "Ljava/lang/Long;",
            "Ljava/lang/Long;",
            "I",
            "Landroidx/compose/material3/DatePickerFormatter;",
            "Landroidx/compose/ui/Modifier;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ls9/e;",
            "Ls9/e;",
            "Ls9/e;",
            "II)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Landroidx/compose/material3/DateRangePickerDefaults$DateRangePickerHeadline$6;->$tmp7_rcvr:Landroidx/compose/material3/DateRangePickerDefaults;

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/compose/material3/DateRangePickerDefaults$DateRangePickerHeadline$6;->$selectedStartDateMillis:Ljava/lang/Long;

    .line 4
    .line 5
    iput-object p3, p0, Landroidx/compose/material3/DateRangePickerDefaults$DateRangePickerHeadline$6;->$selectedEndDateMillis:Ljava/lang/Long;

    .line 6
    .line 7
    iput p4, p0, Landroidx/compose/material3/DateRangePickerDefaults$DateRangePickerHeadline$6;->$displayMode:I

    .line 8
    .line 9
    iput-object p5, p0, Landroidx/compose/material3/DateRangePickerDefaults$DateRangePickerHeadline$6;->$dateFormatter:Landroidx/compose/material3/DatePickerFormatter;

    .line 10
    .line 11
    iput-object p6, p0, Landroidx/compose/material3/DateRangePickerDefaults$DateRangePickerHeadline$6;->$modifier:Landroidx/compose/ui/Modifier;

    .line 12
    .line 13
    iput-object p7, p0, Landroidx/compose/material3/DateRangePickerDefaults$DateRangePickerHeadline$6;->$startDateText:Ljava/lang/String;

    .line 14
    .line 15
    iput-object p8, p0, Landroidx/compose/material3/DateRangePickerDefaults$DateRangePickerHeadline$6;->$endDateText:Ljava/lang/String;

    .line 16
    .line 17
    iput-object p9, p0, Landroidx/compose/material3/DateRangePickerDefaults$DateRangePickerHeadline$6;->$startDatePlaceholder:Ls9/e;

    .line 18
    .line 19
    iput-object p10, p0, Landroidx/compose/material3/DateRangePickerDefaults$DateRangePickerHeadline$6;->$endDatePlaceholder:Ls9/e;

    .line 20
    .line 21
    iput-object p11, p0, Landroidx/compose/material3/DateRangePickerDefaults$DateRangePickerHeadline$6;->$datesDelimiter:Ls9/e;

    .line 22
    .line 23
    iput p12, p0, Landroidx/compose/material3/DateRangePickerDefaults$DateRangePickerHeadline$6;->$$changed:I

    .line 24
    .line 25
    iput p13, p0, Landroidx/compose/material3/DateRangePickerDefaults$DateRangePickerHeadline$6;->$$changed1:I

    .line 26
    .line 27
    const/4 p1, 0x2

    .line 28
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/t;-><init>(I)V

    .line 29
    .line 30
    .line 31
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Landroidx/compose/runtime/Composer;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/DateRangePickerDefaults$DateRangePickerHeadline$6;->invoke(Landroidx/compose/runtime/Composer;I)V

    sget-object p1, Ld9/r0;->a:Ld9/r0;

    return-object p1
.end method

.method public final invoke(Landroidx/compose/runtime/Composer;I)V
    .locals 14

    .line 2
    iget-object v0, p0, Landroidx/compose/material3/DateRangePickerDefaults$DateRangePickerHeadline$6;->$tmp7_rcvr:Landroidx/compose/material3/DateRangePickerDefaults;

    iget-object v1, p0, Landroidx/compose/material3/DateRangePickerDefaults$DateRangePickerHeadline$6;->$selectedStartDateMillis:Ljava/lang/Long;

    iget-object v2, p0, Landroidx/compose/material3/DateRangePickerDefaults$DateRangePickerHeadline$6;->$selectedEndDateMillis:Ljava/lang/Long;

    iget v3, p0, Landroidx/compose/material3/DateRangePickerDefaults$DateRangePickerHeadline$6;->$displayMode:I

    iget-object v4, p0, Landroidx/compose/material3/DateRangePickerDefaults$DateRangePickerHeadline$6;->$dateFormatter:Landroidx/compose/material3/DatePickerFormatter;

    iget-object v5, p0, Landroidx/compose/material3/DateRangePickerDefaults$DateRangePickerHeadline$6;->$modifier:Landroidx/compose/ui/Modifier;

    iget-object v6, p0, Landroidx/compose/material3/DateRangePickerDefaults$DateRangePickerHeadline$6;->$startDateText:Ljava/lang/String;

    iget-object v7, p0, Landroidx/compose/material3/DateRangePickerDefaults$DateRangePickerHeadline$6;->$endDateText:Ljava/lang/String;

    iget-object v8, p0, Landroidx/compose/material3/DateRangePickerDefaults$DateRangePickerHeadline$6;->$startDatePlaceholder:Ls9/e;

    iget-object v9, p0, Landroidx/compose/material3/DateRangePickerDefaults$DateRangePickerHeadline$6;->$endDatePlaceholder:Ls9/e;

    iget-object v10, p0, Landroidx/compose/material3/DateRangePickerDefaults$DateRangePickerHeadline$6;->$datesDelimiter:Ls9/e;

    iget v11, p0, Landroidx/compose/material3/DateRangePickerDefaults$DateRangePickerHeadline$6;->$$changed:I

    or-int/lit8 v11, v11, 0x1

    invoke-static {v11}, Landroidx/compose/runtime/RecomposeScopeImplKt;->updateChangedFlags(I)I

    move-result v12

    iget v11, p0, Landroidx/compose/material3/DateRangePickerDefaults$DateRangePickerHeadline$6;->$$changed1:I

    invoke-static {v11}, Landroidx/compose/runtime/RecomposeScopeImplKt;->updateChangedFlags(I)I

    move-result v13

    move-object v11, p1

    invoke-static/range {v0 .. v13}, Landroidx/compose/material3/DateRangePickerDefaults;->access$DateRangePickerHeadline-0YIUgSQ(Landroidx/compose/material3/DateRangePickerDefaults;Ljava/lang/Long;Ljava/lang/Long;ILandroidx/compose/material3/DatePickerFormatter;Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Ls9/e;Ls9/e;Ls9/e;Landroidx/compose/runtime/Composer;II)V

    return-void
.end method
