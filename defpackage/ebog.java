package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public abstract class ebog extends ebob {
    public ebmk e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected ebog() {
        this.e = new ebmk();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebob
    public ebmk d() {
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebob
    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ebog) && this.e.equals(((ebog) obj).e)) {
            return super.equals(obj);
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebob
    public int hashCode() {
        return (super.hashCode() * 37) + 187654;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String i(String str) {
        return this.e.d(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j(ebmj ebmjVar) {
        this.e.g(ebmjVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k(String str, String str2) {
        ebmj ebmjVarA = this.e.a(str);
        if (ebmjVarA != null) {
            ebmjVarA.e = str2;
        } else {
            this.e.g(new ebmj(str, str2));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean l(String str) {
        return this.e.a(str) != null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean m() {
        ebmk ebmkVar = this.e;
        return (ebmkVar == null || ebmkVar.h()) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void n(String str) {
        ebmj ebmjVarA = this.e.a("boundary");
        if (ebmjVarA != null) {
            ebmjVarA.e = str;
            ebmjVarA.b();
        } else {
            ebmj ebmjVar = new ebmj("boundary", str);
            ebmjVar.b();
            this.e.g(ebmjVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    protected ebog(String str) {
        super(str);
        this.e = new ebmk();
    }
}
