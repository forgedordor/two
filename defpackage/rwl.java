package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class rwl extends rxt {
    public static final rwl a = new rwl(0);
    public final int b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public rwl(int i) {
        this.b = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return String.format("#%06x", Integer.valueOf(this.b));
    }
}
