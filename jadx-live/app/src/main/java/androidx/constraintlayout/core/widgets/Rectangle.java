package androidx.constraintlayout.core.widgets;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public class Rectangle {
    public int height;
    public int width;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f453x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f454y;

    public boolean contains(int i10, int i11) {
        int i12;
        int i13 = this.f453x;
        return i10 >= i13 && i10 < i13 + this.width && i11 >= (i12 = this.f454y) && i11 < i12 + this.height;
    }

    public int getCenterX() {
        return (this.f453x + this.width) / 2;
    }

    public int getCenterY() {
        return (this.f454y + this.height) / 2;
    }

    public void grow(int i10, int i11) {
        this.f453x -= i10;
        this.f454y -= i11;
        this.width = (i10 * 2) + this.width;
        this.height = (i11 * 2) + this.height;
    }

    public boolean intersects(Rectangle rectangle) {
        int i10;
        int i11;
        int i12 = this.f453x;
        int i13 = rectangle.f453x;
        return i12 >= i13 && i12 < i13 + rectangle.width && (i10 = this.f454y) >= (i11 = rectangle.f454y) && i10 < i11 + rectangle.height;
    }

    public void setBounds(int i10, int i11, int i12, int i13) {
        this.f453x = i10;
        this.f454y = i11;
        this.width = i12;
        this.height = i13;
    }
}
