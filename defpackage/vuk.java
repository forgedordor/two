package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vuk {
    public final int a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vuk(int i) {
        this.a = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vuk) && this.a == ((vuk) obj).a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        StringBuilder sb = new StringBuilder("RemovingState(surface=");
        sb.append((Object) (this.a != 2 ? "SELECTOR_TOGGLE" : "ATTACHMENT_PREVIEW"));
        sb.append(")");
        return sb.toString();
    }
}
