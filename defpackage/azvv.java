package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class azvv {
    public final boolean a;
    public final boolean b;
    public final boolean c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public azvv(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof azvv)) {
            return false;
        }
        azvv azvvVar = (azvv) obj;
        return this.a == azvvVar.a && this.b == azvvVar.b && this.c == azvvVar.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (((azvu.a(this.a) * 31) + azvu.a(this.b)) * 31) + azvu.a(this.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "DatabaseRestoreConfig(enableBasicXmsMessageDeduplication=" + this.a + ", enableDuplicatePartMapping=" + this.b + ", throwDatabaseRestoreExceptions=" + this.c + ")";
    }
}
