package androidx.compose.runtime;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@Stable
public interface MutableState<T> extends State<T> {
    T component1();

    s9.c component2();

    @Override // androidx.compose.runtime.State
    T getValue();

    void setValue(T t2);
}
