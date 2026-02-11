package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class copd extends coqa {
    private final cbcw a;
    private final copy b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public copd(cbcw cbcwVar, copy copyVar) {
        if (cbcwVar == null) {
            throw new NullPointerException("Null workQueueResult");
        }
        this.a = cbcwVar;
        if (copyVar == null) {
            throw new NullPointerException("Null fileDownloadUris");
        }
        this.b = copyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.coqa
    public final cbcw a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.coqa
    public final copy b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof coqa) {
            coqa coqaVar = (coqa) obj;
            if (this.a.equals(coqaVar.a()) && this.b.equals(coqaVar.b())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        copy copyVar = this.b;
        return "WorkQueueResultAndFileDownloadUris{workQueueResult=" + this.a.toString() + ", fileDownloadUris=" + copyVar.toString() + "}";
    }
}
