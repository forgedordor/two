package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ccak extends ccan {
    public final ccam a;
    private final cbwd b;
    private final String c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ccak(cbwd cbwdVar, ccam ccamVar, String str) {
        cbwdVar.getClass();
        ccamVar.getClass();
        this.b = cbwdVar;
        this.a = ccamVar;
        this.c = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ccak)) {
            return false;
        }
        ccak ccakVar = (ccak) obj;
        return fdbq.f(this.b, ccakVar.b) && this.a == ccakVar.a && fdbq.f(this.c, ccakVar.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = (this.b.hashCode() * 31) + this.a.hashCode();
        String str = this.c;
        return (iHashCode * 31) + (str == null ? 0 : str.hashCode());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "MessageSent(mlsContext=" + this.b + ", resultStatus=" + this.a + ", sentRcsMessageId=" + this.c + ")";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0001: CONSTRUCTOR (r2v0 cbwd), (r3v0 ccam), (null java.lang.String) A[MD:(cbwd, ccam, java.lang.String):void (m)] (LINE:2) call: ccak.<init>(cbwd, ccam, java.lang.String):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ ccak(cbwd cbwdVar, ccam ccamVar) {
        this(cbwdVar, ccamVar, null);
    }
}
