package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dlog {
    private final boolean a;
    private final boolean b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dlog() {
        this(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dlog)) {
            return false;
        }
        dlog dlogVar = (dlog) obj;
        boolean z = dlogVar.a;
        boolean z2 = dlogVar.b;
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return 39584;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Flags(addViewIdToDropdownMenu=false, showIconsForOverflowActions=false)";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ dlog(byte[] bArr) {
        this.a = false;
        this.b = false;
    }
}
