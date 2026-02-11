package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cmdb {
    public final boolean a;
    public final String b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cmdb(boolean z, String str) {
        this.a = z;
        this.b = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cmdb)) {
            return false;
        }
        cmdb cmdbVar = (cmdb) obj;
        return this.a == cmdbVar.a && fdbq.f(this.b, cmdbVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        String str = this.b;
        return ((true != this.a ? 1237 : 1231) * 31) + (str == null ? 0 : str.hashCode());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ScreenDetectionResult(isProbablyActive=" + this.a + ", packageName=" + this.b + ")";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0002: CONSTRUCTOR false, (null java.lang.String) A[MD:(boolean, java.lang.String):void (m)] (LINE:2) call: cmdb.<init>(boolean, java.lang.String):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ cmdb() {
        this(false, null);
    }
}
