package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wyk implements amwf {
    private final String a;
    private final ekgb b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wyk(String str, ekgb ekgbVar) {
        this.a = str;
        this.b = ekgbVar;
        if (str.length() <= 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.amwf
    public final ekgb a() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.amwf, defpackage.amvr
    public final /* synthetic */ String b() {
        return "text/plain";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.amwf
    public final String c() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wyk)) {
            return false;
        }
        wyk wykVar = (wyk) obj;
        return fdbq.f(this.a, wykVar.a) && fdbq.f(this.b, wykVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Text(text=" + ((Object) cqcy.c(this.a)) + ")";
    }
}
