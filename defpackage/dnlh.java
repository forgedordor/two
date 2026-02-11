package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dnlh {
    public dnjw a;
    public dnjz b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dnlh() {
        this(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dnlh)) {
            return false;
        }
        dnlh dnlhVar = (dnlh) obj;
        return this.a == dnlhVar.a && this.b == dnlhVar.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        dnjw dnjwVar = this.a;
        int iHashCode = dnjwVar == null ? 0 : dnjwVar.hashCode();
        dnjz dnjzVar = this.b;
        return (iHashCode * 31) + (dnjzVar != null ? dnjzVar.hashCode() : 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ModifierPreferences(gender=" + this.a + ", skinTone=" + this.b + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public dnlh(dnjw dnjwVar, dnjz dnjzVar) {
        this.a = dnjwVar;
        this.b = dnjzVar;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0001: CONSTRUCTOR (null dnjw), (null dnjz) A[MD:(dnjw, dnjz):void (m)] (LINE:3) call: dnlh.<init>(dnjw, dnjz):void type: THIS */
    public /* synthetic */ dnlh(byte[] bArr) {
        this(null, null);
    }
}
