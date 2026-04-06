package androidx.compose.ui.node;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class MyersDiffKt {
    private static final void applyDiff(IntStack intStack, DiffCallback diffCallback) {
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < intStack.getSize()) {
            int i13 = i10 + 2;
            int i14 = intStack.get(i10) - intStack.get(i13);
            int i15 = intStack.get(i10 + 1) - intStack.get(i13);
            int i16 = intStack.get(i13);
            i10 += 3;
            while (i11 < i14) {
                diffCallback.remove(i12, i11);
                i11++;
            }
            while (i12 < i15) {
                diffCallback.insert(i12);
                i12++;
            }
            while (true) {
                int i17 = i16 - 1;
                if (i16 > 0) {
                    diffCallback.same(i11, i12);
                    i11++;
                    i12++;
                    i16 = i17;
                }
            }
        }
    }

    /* JADX INFO: renamed from: backward-4l5_RBY, reason: not valid java name */
    private static final boolean m5808backward4l5_RBY(int i10, int i11, int i12, int i13, DiffCallback diffCallback, int[] iArr, int[] iArr2, int i14, int[] iArr3) {
        int iM5685getimpl;
        int i15;
        int i16;
        int i17 = (i11 - i10) - (i13 - i12);
        boolean z10 = (i17 & 1) == 0;
        int i18 = -i14;
        for (int i19 = i18; i19 <= i14; i19 += 2) {
            if (i19 == i18 || (i19 != i14 && CenteredArray.m5685getimpl(iArr2, i19 + 1) < CenteredArray.m5685getimpl(iArr2, i19 - 1))) {
                iM5685getimpl = CenteredArray.m5685getimpl(iArr2, i19 + 1);
                i15 = iM5685getimpl;
            } else {
                iM5685getimpl = CenteredArray.m5685getimpl(iArr2, i19 - 1);
                i15 = iM5685getimpl - 1;
            }
            int i20 = i13 - ((i11 - i15) - i19);
            int i21 = ((i14 != 0 ? 1 : 0) & (i15 == iM5685getimpl ? 1 : 0)) + i20;
            while (i15 > i10 && i20 > i12) {
                if (!diffCallback.areItemsTheSame(i15 - 1, i20 - 1)) {
                    break;
                }
                i15--;
                i20--;
            }
            CenteredArray.m5688setimpl(iArr2, i19, i15);
            if (z10 && (i16 = i17 - i19) >= i18 && i16 <= i14) {
                if (CenteredArray.m5685getimpl(iArr, i16) >= i15) {
                    fillSnake(i15, i20, iM5685getimpl, i21, true, iArr3);
                    return true;
                }
            }
        }
        return false;
    }

    private static final IntStack calculateDiff(int i10, int i11, DiffCallback diffCallback) {
        char c = 1;
        int i12 = ((i10 + i11) + 1) / 2;
        IntStack intStack = new IntStack(i12 * 3);
        IntStack intStack2 = new IntStack(i12 * 4);
        intStack2.pushRange(0, i10, 0, i11);
        int i13 = (i12 * 2) + 1;
        int[] iArrM5682constructorimpl = CenteredArray.m5682constructorimpl(new int[i13]);
        int[] iArrM5682constructorimpl2 = CenteredArray.m5682constructorimpl(new int[i13]);
        int[] iArrM5923constructorimpl = Snake.m5923constructorimpl(new int[5]);
        while (intStack2.isNotEmpty()) {
            int iPop = intStack2.pop();
            int iPop2 = intStack2.pop();
            int iPop3 = intStack2.pop();
            int iPop4 = intStack2.pop();
            int[] iArr = iArrM5923constructorimpl;
            if (m5810midPointq5eDKzI(iPop4, iPop3, iPop2, iPop, diffCallback, iArrM5682constructorimpl, iArrM5682constructorimpl2, iArrM5923constructorimpl)) {
                char c10 = c;
                if (Math.min(iArr[2] - iArr[0], iArr[3] - iArr[c]) > 0) {
                    Snake.m5921addDiagonalToStackimpl(iArr, intStack);
                }
                intStack2.pushRange(iPop4, iArr[0], iPop2, iArr[c10]);
                intStack2.pushRange(iArr[2], iPop3, iArr[3], iPop);
                iArrM5923constructorimpl = iArr;
                c = c10;
            } else {
                iArrM5923constructorimpl = iArr;
            }
        }
        intStack.sortDiagonals();
        intStack.pushDiagonal(i10, i11, 0);
        return intStack;
    }

    public static final void executeDiff(int i10, int i11, DiffCallback diffCallback) {
        applyDiff(calculateDiff(i10, i11, diffCallback), diffCallback);
    }

    public static final void fillSnake(int i10, int i11, int i12, int i13, boolean z10, int[] iArr) {
        if (iArr.length < 5) {
            return;
        }
        iArr[0] = i10;
        iArr[1] = i11;
        iArr[2] = i12;
        iArr[3] = i13;
        iArr[4] = z10 ? 1 : 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: forward-4l5_RBY, reason: not valid java name */
    private static final boolean m5809forward4l5_RBY(int i10, int i11, int i12, int i13, DiffCallback diffCallback, int[] iArr, int[] iArr2, int i14, int[] iArr3) {
        int iM5685getimpl;
        int i15;
        boolean z10;
        int i16 = (i11 - i10) - (i13 - i12);
        boolean z11 = true;
        boolean z12 = (Math.abs(i16) & 1) == 1;
        int i17 = -i14;
        int i18 = i17;
        while (i18 <= i14) {
            if (i18 == i17 || (i18 != i14 && CenteredArray.m5685getimpl(iArr, i18 + 1) > CenteredArray.m5685getimpl(iArr, i18 - 1))) {
                iM5685getimpl = CenteredArray.m5685getimpl(iArr, i18 + 1);
                i15 = iM5685getimpl;
            } else {
                iM5685getimpl = CenteredArray.m5685getimpl(iArr, i18 - 1);
                i15 = iM5685getimpl + 1;
            }
            int i19 = ((i15 - i10) + i12) - i18;
            int i20 = i19 - ((i14 != 0 ? z11 : 0) & (i15 == iM5685getimpl ? z11 : 0));
            while (i15 < i11 && i19 < i13) {
                if (!diffCallback.areItemsTheSame(i15, i19)) {
                    break;
                }
                i15++;
                i19++;
            }
            CenteredArray.m5688setimpl(iArr, i18, i15);
            if (z12) {
                int i21 = i16 - i18;
                z10 = z11;
                if (i21 >= i17 + 1 && i21 <= i14 - 1) {
                    if (CenteredArray.m5685getimpl(iArr2, i21) <= i15) {
                        fillSnake(iM5685getimpl, i20, i15, i19, false, iArr3);
                        return z10;
                    }
                }
                i18 += 2;
                z11 = z10;
            } else {
                z10 = z11;
            }
            i18 += 2;
            z11 = z10;
        }
        return false;
    }

    /* JADX INFO: renamed from: midPoint-q5eDKzI, reason: not valid java name */
    private static final boolean m5810midPointq5eDKzI(int i10, int i11, int i12, int i13, DiffCallback diffCallback, int[] iArr, int[] iArr2, int[] iArr3) {
        int i14 = i11 - i10;
        int i15 = i13 - i12;
        if (i14 >= 1 && i15 >= 1) {
            int i16 = ((i14 + i15) + 1) / 2;
            int[] iArr4 = iArr;
            CenteredArray.m5688setimpl(iArr4, 1, i10);
            int[] iArr5 = iArr2;
            CenteredArray.m5688setimpl(iArr5, 1, i11);
            int i17 = 0;
            while (i17 < i16) {
                if (m5809forward4l5_RBY(i10, i11, i12, i13, diffCallback, iArr4, iArr5, i17, iArr3) || m5808backward4l5_RBY(i10, i11, i12, i13, diffCallback, iArr, iArr2, i17, iArr3)) {
                    return true;
                }
                i17++;
                iArr4 = iArr;
                iArr5 = iArr2;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void swap(int[] iArr, int i10, int i11) {
        int i12 = iArr[i10];
        iArr[i10] = iArr[i11];
        iArr[i11] = i12;
    }

    private static final int toInt(boolean z10) {
        return z10 ? 1 : 0;
    }
}
