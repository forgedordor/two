package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class atuq extends atus {
    private final coid a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public atuq(coid coidVar) {
        coidVar.getClass();
        this.a = coidVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof atuq) && this.a == ((atuq) obj).a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Failure(fileTransferFailureReason=" + this.a + ")";
    }
}
