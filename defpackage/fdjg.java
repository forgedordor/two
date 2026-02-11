package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public class fdjg {
    public final Throwable b;
    public final fdhw c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdjg(Throwable th, boolean z) {
        this.b = th;
        this.c = new fdhw(z, fdia.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean a() {
        return this.c.a(false, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return fdkc.a(this) + "[" + this.b + "]";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0001: CONSTRUCTOR (r2v0 java.lang.Throwable), false A[MD:(java.lang.Throwable, boolean):void (m)] (LINE:2) call: fdjg.<init>(java.lang.Throwable, boolean):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ fdjg(Throwable th) {
        this(th, false);
    }
}
