package androidx.compose.foundation.text;

import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import kotlin.jvm.internal.d0;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class KeyMappingKt {
    private static final KeyMapping defaultKeyMapping;

    static {
        final KeyMapping keyMappingCommonKeyMapping = commonKeyMapping(new d0() { // from class: androidx.compose.foundation.text.KeyMappingKt$defaultKeyMapping$1
            @Override // kotlin.jvm.internal.d0, z9.o
            public Object get(Object obj) {
                return Boolean.valueOf(KeyEvent_androidKt.m5273isCtrlPressedZmokQxo(((KeyEvent) obj).m5258unboximpl()));
            }
        });
        defaultKeyMapping = new KeyMapping() { // from class: androidx.compose.foundation.text.KeyMappingKt$defaultKeyMapping$2$1
            @Override // androidx.compose.foundation.text.KeyMapping
            /* JADX INFO: renamed from: map-ZmokQxo */
            public KeyCommand mo1018mapZmokQxo(android.view.KeyEvent keyEvent) {
                KeyCommand keyCommand = null;
                if (KeyEvent_androidKt.m5275isShiftPressedZmokQxo(keyEvent) && KeyEvent_androidKt.m5273isCtrlPressedZmokQxo(keyEvent)) {
                    long jM5269getKeyZmokQxo = KeyEvent_androidKt.m5269getKeyZmokQxo(keyEvent);
                    MappedKeys mappedKeys = MappedKeys.INSTANCE;
                    if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo, mappedKeys.m1061getDirectionLeftEK5gGoQ())) {
                        keyCommand = KeyCommand.SELECT_LEFT_WORD;
                    } else if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo, mappedKeys.m1062getDirectionRightEK5gGoQ())) {
                        keyCommand = KeyCommand.SELECT_RIGHT_WORD;
                    } else if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo, mappedKeys.m1063getDirectionUpEK5gGoQ())) {
                        keyCommand = KeyCommand.SELECT_PREV_PARAGRAPH;
                    } else if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo, mappedKeys.m1060getDirectionDownEK5gGoQ())) {
                        keyCommand = KeyCommand.SELECT_NEXT_PARAGRAPH;
                    }
                } else if (KeyEvent_androidKt.m5273isCtrlPressedZmokQxo(keyEvent)) {
                    long jM5269getKeyZmokQxo2 = KeyEvent_androidKt.m5269getKeyZmokQxo(keyEvent);
                    MappedKeys mappedKeys2 = MappedKeys.INSTANCE;
                    if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo2, mappedKeys2.m1061getDirectionLeftEK5gGoQ())) {
                        keyCommand = KeyCommand.LEFT_WORD;
                    } else if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo2, mappedKeys2.m1062getDirectionRightEK5gGoQ())) {
                        keyCommand = KeyCommand.RIGHT_WORD;
                    } else if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo2, mappedKeys2.m1063getDirectionUpEK5gGoQ())) {
                        keyCommand = KeyCommand.PREV_PARAGRAPH;
                    } else if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo2, mappedKeys2.m1060getDirectionDownEK5gGoQ())) {
                        keyCommand = KeyCommand.NEXT_PARAGRAPH;
                    } else if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo2, mappedKeys2.m1065getHEK5gGoQ())) {
                        keyCommand = KeyCommand.DELETE_PREV_CHAR;
                    } else if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo2, mappedKeys2.m1059getDeleteEK5gGoQ())) {
                        keyCommand = KeyCommand.DELETE_NEXT_WORD;
                    } else if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo2, mappedKeys2.m1055getBackspaceEK5gGoQ())) {
                        keyCommand = KeyCommand.DELETE_PREV_WORD;
                    } else if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo2, mappedKeys2.m1054getBackslashEK5gGoQ())) {
                        keyCommand = KeyCommand.DESELECT;
                    }
                } else if (KeyEvent_androidKt.m5275isShiftPressedZmokQxo(keyEvent)) {
                    long jM5269getKeyZmokQxo3 = KeyEvent_androidKt.m5269getKeyZmokQxo(keyEvent);
                    MappedKeys mappedKeys3 = MappedKeys.INSTANCE;
                    if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo3, mappedKeys3.m1068getMoveHomeEK5gGoQ())) {
                        keyCommand = KeyCommand.SELECT_LINE_LEFT;
                    } else if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo3, mappedKeys3.m1067getMoveEndEK5gGoQ())) {
                        keyCommand = KeyCommand.SELECT_LINE_RIGHT;
                    }
                } else if (KeyEvent_androidKt.m5272isAltPressedZmokQxo(keyEvent)) {
                    long jM5269getKeyZmokQxo4 = KeyEvent_androidKt.m5269getKeyZmokQxo(keyEvent);
                    MappedKeys mappedKeys4 = MappedKeys.INSTANCE;
                    if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo4, mappedKeys4.m1055getBackspaceEK5gGoQ())) {
                        keyCommand = KeyCommand.DELETE_FROM_LINE_START;
                    } else if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo4, mappedKeys4.m1059getDeleteEK5gGoQ())) {
                        keyCommand = KeyCommand.DELETE_TO_LINE_END;
                    }
                }
                return keyCommand == null ? keyMappingCommonKeyMapping.mo1018mapZmokQxo(keyEvent) : keyCommand;
            }
        };
    }

    public static final KeyMapping commonKeyMapping(final c cVar) {
        return new KeyMapping() { // from class: androidx.compose.foundation.text.KeyMappingKt.commonKeyMapping.1
            @Override // androidx.compose.foundation.text.KeyMapping
            /* JADX INFO: renamed from: map-ZmokQxo */
            public KeyCommand mo1018mapZmokQxo(android.view.KeyEvent keyEvent) {
                if (((Boolean) cVar.invoke(KeyEvent.m5252boximpl(keyEvent))).booleanValue() && KeyEvent_androidKt.m5275isShiftPressedZmokQxo(keyEvent)) {
                    if (Key.m4961equalsimpl0(KeyEvent_androidKt.m5269getKeyZmokQxo(keyEvent), MappedKeys.INSTANCE.m1076getZEK5gGoQ())) {
                        return KeyCommand.REDO;
                    }
                    return null;
                }
                if (((Boolean) cVar.invoke(KeyEvent.m5252boximpl(keyEvent))).booleanValue()) {
                    long jM5269getKeyZmokQxo = KeyEvent_androidKt.m5269getKeyZmokQxo(keyEvent);
                    MappedKeys mappedKeys = MappedKeys.INSTANCE;
                    if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo, mappedKeys.m1056getCEK5gGoQ()) ? true : Key.m4961equalsimpl0(jM5269getKeyZmokQxo, mappedKeys.m1066getInsertEK5gGoQ())) {
                        return KeyCommand.COPY;
                    }
                    if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo, mappedKeys.m1073getVEK5gGoQ())) {
                        return KeyCommand.PASTE;
                    }
                    if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo, mappedKeys.m1074getXEK5gGoQ())) {
                        return KeyCommand.CUT;
                    }
                    if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo, mappedKeys.m1053getAEK5gGoQ())) {
                        return KeyCommand.SELECT_ALL;
                    }
                    if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo, mappedKeys.m1075getYEK5gGoQ())) {
                        return KeyCommand.REDO;
                    }
                    if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo, mappedKeys.m1076getZEK5gGoQ())) {
                        return KeyCommand.UNDO;
                    }
                    return null;
                }
                if (KeyEvent_androidKt.m5273isCtrlPressedZmokQxo(keyEvent)) {
                    return null;
                }
                if (KeyEvent_androidKt.m5275isShiftPressedZmokQxo(keyEvent)) {
                    long jM5269getKeyZmokQxo2 = KeyEvent_androidKt.m5269getKeyZmokQxo(keyEvent);
                    MappedKeys mappedKeys2 = MappedKeys.INSTANCE;
                    if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo2, mappedKeys2.m1061getDirectionLeftEK5gGoQ())) {
                        return KeyCommand.SELECT_LEFT_CHAR;
                    }
                    if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo2, mappedKeys2.m1062getDirectionRightEK5gGoQ())) {
                        return KeyCommand.SELECT_RIGHT_CHAR;
                    }
                    if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo2, mappedKeys2.m1063getDirectionUpEK5gGoQ())) {
                        return KeyCommand.SELECT_UP;
                    }
                    if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo2, mappedKeys2.m1060getDirectionDownEK5gGoQ())) {
                        return KeyCommand.SELECT_DOWN;
                    }
                    if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo2, mappedKeys2.m1070getPageUpEK5gGoQ())) {
                        return KeyCommand.SELECT_PAGE_UP;
                    }
                    if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo2, mappedKeys2.m1069getPageDownEK5gGoQ())) {
                        return KeyCommand.SELECT_PAGE_DOWN;
                    }
                    if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo2, mappedKeys2.m1068getMoveHomeEK5gGoQ())) {
                        return KeyCommand.SELECT_LINE_START;
                    }
                    if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo2, mappedKeys2.m1067getMoveEndEK5gGoQ())) {
                        return KeyCommand.SELECT_LINE_END;
                    }
                    if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo2, mappedKeys2.m1066getInsertEK5gGoQ())) {
                        return KeyCommand.PASTE;
                    }
                    return null;
                }
                long jM5269getKeyZmokQxo3 = KeyEvent_androidKt.m5269getKeyZmokQxo(keyEvent);
                MappedKeys mappedKeys3 = MappedKeys.INSTANCE;
                if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo3, mappedKeys3.m1061getDirectionLeftEK5gGoQ())) {
                    return KeyCommand.LEFT_CHAR;
                }
                if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo3, mappedKeys3.m1062getDirectionRightEK5gGoQ())) {
                    return KeyCommand.RIGHT_CHAR;
                }
                if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo3, mappedKeys3.m1063getDirectionUpEK5gGoQ())) {
                    return KeyCommand.UP;
                }
                if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo3, mappedKeys3.m1060getDirectionDownEK5gGoQ())) {
                    return KeyCommand.DOWN;
                }
                if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo3, mappedKeys3.m1070getPageUpEK5gGoQ())) {
                    return KeyCommand.PAGE_UP;
                }
                if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo3, mappedKeys3.m1069getPageDownEK5gGoQ())) {
                    return KeyCommand.PAGE_DOWN;
                }
                if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo3, mappedKeys3.m1068getMoveHomeEK5gGoQ())) {
                    return KeyCommand.LINE_START;
                }
                if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo3, mappedKeys3.m1067getMoveEndEK5gGoQ())) {
                    return KeyCommand.LINE_END;
                }
                if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo3, mappedKeys3.m1064getEnterEK5gGoQ())) {
                    return KeyCommand.NEW_LINE;
                }
                if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo3, mappedKeys3.m1055getBackspaceEK5gGoQ())) {
                    return KeyCommand.DELETE_PREV_CHAR;
                }
                if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo3, mappedKeys3.m1059getDeleteEK5gGoQ())) {
                    return KeyCommand.DELETE_NEXT_CHAR;
                }
                if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo3, mappedKeys3.m1071getPasteEK5gGoQ())) {
                    return KeyCommand.PASTE;
                }
                if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo3, mappedKeys3.m1058getCutEK5gGoQ())) {
                    return KeyCommand.CUT;
                }
                if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo3, mappedKeys3.m1057getCopyEK5gGoQ())) {
                    return KeyCommand.COPY;
                }
                if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo3, mappedKeys3.m1072getTabEK5gGoQ())) {
                    return KeyCommand.TAB;
                }
                return null;
            }
        };
    }

    public static final KeyMapping getDefaultKeyMapping() {
        return defaultKeyMapping;
    }
}
