package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dikz implements dilc {
    public final String a;
    public final String b;
    private final String c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dikz(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dilm
    public final String e() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dikz)) {
            return false;
        }
        dikz dikzVar = (dikz) obj;
        return fdbq.f(this.a, dikzVar.a) && fdbq.f(this.b, dikzVar.b) && fdbq.f(this.c, dikzVar.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.c.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Error(title=" + this.a + ", subtitle=" + this.b + ", contentDescription=" + this.c + ")";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0001: CONSTRUCTOR (r2v0 java.lang.String), (null java.lang.String), (r3v0 java.lang.String) A[MD:(java.lang.String, java.lang.String, java.lang.String):void (m)] (LINE:2) call: dikz.<init>(java.lang.String, java.lang.String, java.lang.String):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ dikz(String str, String str2) {
        this(str, null, str2);
    }
}
