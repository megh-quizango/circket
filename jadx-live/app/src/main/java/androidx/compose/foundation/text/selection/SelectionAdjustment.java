package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.StringHelpersKt;
import androidx.compose.foundation.text.selection.Selection;
import androidx.compose.foundation.text.selection.SelectionAdjustment;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public interface SelectionAdjustment {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final SelectionAdjustment Character;
        private static final SelectionAdjustment CharacterWithWordAccelerate;
        private static final SelectionAdjustment None;
        private static final SelectionAdjustment Paragraph;
        private static final SelectionAdjustment Word;

        static {
            final int i10 = 0;
            None = new SelectionAdjustment() { // from class: androidx.compose.foundation.text.selection.a
                @Override // androidx.compose.foundation.text.selection.SelectionAdjustment
                public final Selection adjust(SelectionLayout selectionLayout) {
                    switch (i10) {
                        case 0:
                            return SelectionAdjustment.Companion.None$lambda$0(selectionLayout);
                        case 1:
                            return SelectionAdjustment.Companion.Character$lambda$1(selectionLayout);
                        case 2:
                            return SelectionAdjustment.Companion.Word$lambda$2(selectionLayout);
                        case 3:
                            return SelectionAdjustment.Companion.Paragraph$lambda$3(selectionLayout);
                        default:
                            return SelectionAdjustment.Companion.CharacterWithWordAccelerate$lambda$4(selectionLayout);
                    }
                }
            };
            final int i11 = 1;
            Character = new SelectionAdjustment() { // from class: androidx.compose.foundation.text.selection.a
                @Override // androidx.compose.foundation.text.selection.SelectionAdjustment
                public final Selection adjust(SelectionLayout selectionLayout) {
                    switch (i11) {
                        case 0:
                            return SelectionAdjustment.Companion.None$lambda$0(selectionLayout);
                        case 1:
                            return SelectionAdjustment.Companion.Character$lambda$1(selectionLayout);
                        case 2:
                            return SelectionAdjustment.Companion.Word$lambda$2(selectionLayout);
                        case 3:
                            return SelectionAdjustment.Companion.Paragraph$lambda$3(selectionLayout);
                        default:
                            return SelectionAdjustment.Companion.CharacterWithWordAccelerate$lambda$4(selectionLayout);
                    }
                }
            };
            final int i12 = 2;
            Word = new SelectionAdjustment() { // from class: androidx.compose.foundation.text.selection.a
                @Override // androidx.compose.foundation.text.selection.SelectionAdjustment
                public final Selection adjust(SelectionLayout selectionLayout) {
                    switch (i12) {
                        case 0:
                            return SelectionAdjustment.Companion.None$lambda$0(selectionLayout);
                        case 1:
                            return SelectionAdjustment.Companion.Character$lambda$1(selectionLayout);
                        case 2:
                            return SelectionAdjustment.Companion.Word$lambda$2(selectionLayout);
                        case 3:
                            return SelectionAdjustment.Companion.Paragraph$lambda$3(selectionLayout);
                        default:
                            return SelectionAdjustment.Companion.CharacterWithWordAccelerate$lambda$4(selectionLayout);
                    }
                }
            };
            final int i13 = 3;
            Paragraph = new SelectionAdjustment() { // from class: androidx.compose.foundation.text.selection.a
                @Override // androidx.compose.foundation.text.selection.SelectionAdjustment
                public final Selection adjust(SelectionLayout selectionLayout) {
                    switch (i13) {
                        case 0:
                            return SelectionAdjustment.Companion.None$lambda$0(selectionLayout);
                        case 1:
                            return SelectionAdjustment.Companion.Character$lambda$1(selectionLayout);
                        case 2:
                            return SelectionAdjustment.Companion.Word$lambda$2(selectionLayout);
                        case 3:
                            return SelectionAdjustment.Companion.Paragraph$lambda$3(selectionLayout);
                        default:
                            return SelectionAdjustment.Companion.CharacterWithWordAccelerate$lambda$4(selectionLayout);
                    }
                }
            };
            final int i14 = 4;
            CharacterWithWordAccelerate = new SelectionAdjustment() { // from class: androidx.compose.foundation.text.selection.a
                @Override // androidx.compose.foundation.text.selection.SelectionAdjustment
                public final Selection adjust(SelectionLayout selectionLayout) {
                    switch (i14) {
                        case 0:
                            return SelectionAdjustment.Companion.None$lambda$0(selectionLayout);
                        case 1:
                            return SelectionAdjustment.Companion.Character$lambda$1(selectionLayout);
                        case 2:
                            return SelectionAdjustment.Companion.Word$lambda$2(selectionLayout);
                        case 3:
                            return SelectionAdjustment.Companion.Paragraph$lambda$3(selectionLayout);
                        default:
                            return SelectionAdjustment.Companion.CharacterWithWordAccelerate$lambda$4(selectionLayout);
                    }
                }
            };
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Selection Character$lambda$1(SelectionLayout selectionLayout) {
            return SelectionAdjustmentKt.ensureAtLeastOneChar(None.adjust(selectionLayout), selectionLayout);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Selection CharacterWithWordAccelerate$lambda$4(SelectionLayout selectionLayout) {
            Selection.AnchorInfo end;
            Selection.AnchorInfo anchorInfoUpdateSelectionBoundary;
            Selection.AnchorInfo start;
            Selection.AnchorInfo end2;
            Selection previousSelection = selectionLayout.getPreviousSelection();
            if (previousSelection == null) {
                return Word.adjust(selectionLayout);
            }
            if (selectionLayout.isStartHandle()) {
                end = previousSelection.getStart();
                anchorInfoUpdateSelectionBoundary = SelectionAdjustmentKt.updateSelectionBoundary(selectionLayout, selectionLayout.getStartInfo(), end);
                end2 = previousSelection.getEnd();
                start = anchorInfoUpdateSelectionBoundary;
            } else {
                end = previousSelection.getEnd();
                anchorInfoUpdateSelectionBoundary = SelectionAdjustmentKt.updateSelectionBoundary(selectionLayout, selectionLayout.getEndInfo(), end);
                start = previousSelection.getStart();
                end2 = anchorInfoUpdateSelectionBoundary;
            }
            if (s.b(anchorInfoUpdateSelectionBoundary, end)) {
                return previousSelection;
            }
            return SelectionAdjustmentKt.ensureAtLeastOneChar(new Selection(start, end2, selectionLayout.getCrossStatus() == CrossStatus.CROSSED || (selectionLayout.getCrossStatus() == CrossStatus.COLLAPSED && start.getOffset() > end2.getOffset())), selectionLayout);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Selection None$lambda$0(SelectionLayout selectionLayout) {
            return new Selection(selectionLayout.getStartInfo().anchorForOffset(selectionLayout.getStartInfo().getRawStartHandleOffset()), selectionLayout.getEndInfo().anchorForOffset(selectionLayout.getEndInfo().getRawEndHandleOffset()), selectionLayout.getCrossStatus() == CrossStatus.CROSSED);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Selection Paragraph$lambda$3(SelectionLayout selectionLayout) {
            return SelectionAdjustmentKt.adjustToBoundaries(selectionLayout, new BoundaryFunction() { // from class: androidx.compose.foundation.text.selection.SelectionAdjustment$Companion$Paragraph$1$1
                @Override // androidx.compose.foundation.text.selection.BoundaryFunction
                /* JADX INFO: renamed from: getBoundary-fzxv0v0 */
                public final long mo1369getBoundaryfzxv0v0(SelectableInfo selectableInfo, int i10) {
                    return StringHelpersKt.getParagraphBoundary(selectableInfo.getInputText(), i10);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Selection Word$lambda$2(SelectionLayout selectionLayout) {
            return SelectionAdjustmentKt.adjustToBoundaries(selectionLayout, new BoundaryFunction() { // from class: androidx.compose.foundation.text.selection.SelectionAdjustment$Companion$Word$1$1
                @Override // androidx.compose.foundation.text.selection.BoundaryFunction
                /* JADX INFO: renamed from: getBoundary-fzxv0v0 */
                public final long mo1369getBoundaryfzxv0v0(SelectableInfo selectableInfo, int i10) {
                    return selectableInfo.getTextLayoutResult().m6278getWordBoundaryjx7JFs(i10);
                }
            });
        }

        public final SelectionAdjustment getCharacter() {
            return Character;
        }

        public final SelectionAdjustment getCharacterWithWordAccelerate() {
            return CharacterWithWordAccelerate;
        }

        public final SelectionAdjustment getNone() {
            return None;
        }

        public final SelectionAdjustment getParagraph() {
            return Paragraph;
        }

        public final SelectionAdjustment getWord() {
            return Word;
        }
    }

    Selection adjust(SelectionLayout selectionLayout);
}
