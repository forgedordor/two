package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class afnr {
    public final boolean a;
    private final boolean b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public afnr(boolean z) {
        this.a = z;
        this.b = false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof afnr)) {
            return false;
        }
        afnr afnrVar = (afnr) obj;
        if (this.a != afnrVar.a) {
            return false;
        }
        boolean z = afnrVar.b;
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (afnq.a(this.a) * 31) + afnq.a(false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Flags(enableMultiShareCoolRanchPhase3=" + this.a + ", enablePolishAnimationInMultishare=false)";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public afnr() {
        this(false);
    }
}
