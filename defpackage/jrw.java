package defpackage;

/* compiled from: PG */
@fdac
/* loaded from: classes.dex */
public final class jrw {
    public final int a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean a(int i, int i2) {
        return i == i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        return (obj instanceof jrw) && this.a == ((jrw) obj).a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        int i = this.a;
        return a(i, 0) ? "Button" : a(i, 1) ? "Checkbox" : a(i, 2) ? "Switch" : a(i, 3) ? "RadioButton" : a(i, 4) ? "Tab" : a(i, 5) ? "Image" : a(i, 6) ? "DropdownList" : a(i, 7) ? "Picker" : a(i, 8) ? "Carousel" : "Unknown";
    }
}
