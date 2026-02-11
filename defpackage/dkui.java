package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dkui implements dkul {
    public final int a;
    private final boolean b = true;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dkui(int i) {
        this.a = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dkui)) {
            return false;
        }
        dkui dkuiVar = (dkui) obj;
        if (this.a != dkuiVar.a) {
            return false;
        }
        boolean z = dkuiVar.b;
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a * 31) + 1231;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "RichCardActionIconResource(iconResource=" + this.a + ", tint=true)";
    }
}
