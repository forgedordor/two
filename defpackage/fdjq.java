package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public abstract class fdjq extends fcxs implements fcya {
    public static final fdjp l = new fdjp();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdjq() {
        super(fcya.k);
    }

    public abstract void a(fcyh fcyhVar, Runnable runnable);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcya
    public final fcxy e(fcxy fcxyVar) {
        return new fdye(this, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean ey(fcyh fcyhVar) {
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcya
    public final void f(fcxy fcxyVar) {
        fdhz fdhzVar = ((fdye) fcxyVar).f;
        while (fdhzVar.a == fdyf.b) {
        }
        Object obj = fdhzVar.a;
        fdiu fdiuVar = obj instanceof fdiu ? (fdiu) obj : null;
        if (fdiuVar != null) {
            fdiuVar.z();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcxs, defpackage.fcyf, defpackage.fcyh
    public final <E extends fcyf> E get(fcyg<E> fcygVar) {
        fcygVar.getClass();
        if (!(fcygVar instanceof fcxt)) {
            if (fcya.k == fcygVar) {
                return this;
            }
            return null;
        }
        fcxt fcxtVar = (fcxt) fcygVar;
        if (!fcxtVar.b(getKey())) {
            return null;
        }
        E e = (E) fcxtVar.a(this);
        if (e instanceof fcyf) {
            return e;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void h(fcyh fcyhVar, Runnable runnable) {
        fdyf.b(this, fcyhVar, runnable);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdjq i(int i) {
        fdys.a(i);
        return new fdyr(this, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
    
        if (defpackage.fcya.k == r2) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0020, code lost:
    
        return defpackage.fcyi.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0017, code lost:
    
        if (r2.a(r1) != null) goto L11;
     */
    @Override // defpackage.fcxs, defpackage.fcyh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fcyh minusKey(fcyg<?> fcygVar) {
        fcygVar.getClass();
        if (fcygVar instanceof fcxt) {
            fcxt fcxtVar = (fcxt) fcygVar;
            if (fcxtVar.b(getKey())) {
            }
            return this;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String toString() {
        return fdkc.a(this) + "@" + fdkc.b(this);
    }
}
