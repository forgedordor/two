package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class coyj extends coyk {
    public final atbq a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public coyj(atbq atbqVar) {
        this.a = atbqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof coyj) && fdbq.f(this.a, ((coyj) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "UploadFailure(fileTransferFailure=" + this.a + ")";
    }
}
