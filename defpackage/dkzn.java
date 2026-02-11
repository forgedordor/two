package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dkzn implements dkzp {
    public final String a;
    public final String b;
    public final dkzw c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dkzn(String str, String str2, dkzw dkzwVar) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = dkzwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dkzn)) {
            return false;
        }
        dkzn dkznVar = (dkzn) obj;
        return fdbq.f(this.a, dkznVar.a) && fdbq.f(this.b, dkznVar.b) && fdbq.f(this.c, dkznVar.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = (this.a.hashCode() * 31) + this.b.hashCode();
        dkzw dkzwVar = this.c;
        return (iHashCode * 31) + (dkzwVar == null ? 0 : dkzwVar.hashCode());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Full(title=" + this.a + ", description=" + this.b + ", thumbnail=" + this.c + ")";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0001: CONSTRUCTOR (r2v0 java.lang.String), (r3v0 java.lang.String), (null dkzw) A[MD:(java.lang.String, java.lang.String, dkzw):void (m)] (LINE:2) call: dkzn.<init>(java.lang.String, java.lang.String, dkzw):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ dkzn(String str, String str2) {
        this(str, str2, null);
    }
}
