package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class aahj {
    public final String a;
    public final djrr b;
    public final boolean c;
    public final boolean d;
    public final fdae e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aahj(String str, djrr djrrVar, boolean z, boolean z2, fdae fdaeVar) {
        fdaeVar.getClass();
        this.a = str;
        this.b = djrrVar;
        this.c = z;
        this.d = z2;
        this.e = fdaeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aahj)) {
            return false;
        }
        aahj aahjVar = (aahj) obj;
        return fdbq.f(this.a, aahjVar.a) && this.b == aahjVar.b && this.c == aahjVar.c && this.d == aahjVar.d && fdbq.f(this.e, aahjVar.e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        djrr djrrVar = this.b;
        return ((((((iHashCode + (djrrVar == null ? 0 : djrrVar.hashCode())) * 31) + aahi.a(this.c)) * 31) + aahi.a(this.d)) * 31) + this.e.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "BackBehaviorUiData(title=" + this.a + ", icon=" + this.b + ", overrideSystemBack=" + this.c + ", canExecute=" + this.d + ", execute=" + this.e + ")";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0006: CONSTRUCTOR (r7v0 java.lang.String), (r8v0 djrr), true, true, (r9v0 fdae) A[MD:(java.lang.String, djrr, boolean, boolean, fdae):void (m)] (LINE:2) call: aahj.<init>(java.lang.String, djrr, boolean, boolean, fdae):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ aahj(String str, djrr djrrVar, fdae fdaeVar) {
        this(str, djrrVar, true, true, fdaeVar);
    }
}
