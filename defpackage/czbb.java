package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public abstract class czbb {
    public final int c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public czbb(int i) {
        this.c = i;
    }

    public abstract int a();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof czbb) && this.c == ((czbb) obj).c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int hashCode() {
        throw null;
    }
}
