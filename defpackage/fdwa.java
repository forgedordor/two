package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public abstract class fdwa extends fdvt {
    protected final fdpl d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdwa(fdpl fdplVar, fcyh fcyhVar, int i, int i2) {
        super(fcyhVar, i, i2);
        this.d = fdplVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0053  */
    @Override // defpackage.fdvt, defpackage.fdpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fdpm fdpmVar, fcxy fcxyVar) {
        if (this.b == -3) {
            fcyh fcyhVarU = fcxyVar.u();
            fcyh fcyhVarA = fdjn.a(fcyhVarU, this.a);
            if (fdbq.f(fcyhVarA, fcyhVarU)) {
                Object objG = g(fdpmVar, fcxyVar);
                if (objG == fcyl.a) {
                    return objG;
                }
            } else {
                fcxz fcxzVar = fcya.k;
                if (fdbq.f(fcyhVarA.get(fcxzVar), fcyhVarU.get(fcxzVar))) {
                    fcyh fcyhVarU2 = fcxyVar.u();
                    if (!(fdpmVar instanceof fdxf) && !(fdpmVar instanceof fdwy)) {
                        fdpmVar = new fdxj(fdpmVar, fcyhVarU2);
                    }
                    Object objA = fdvu.a(fcyhVarA, fdpmVar, fdzp.a(fcyhVarA), new fdvz(this, null), fcxyVar);
                    if (objA == fcyl.a) {
                        return objA;
                    }
                } else {
                    Object objH = fdvt.h(this, fdpmVar, fcxyVar);
                    if (objH == fcyl.a) {
                        return objH;
                    }
                }
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdvt
    protected final Object b(fdos fdosVar, fcxy fcxyVar) {
        Object objG = g(new fdxf(fdosVar), fcxyVar);
        return objG == fcyl.a ? objG : fctx.a;
    }

    protected abstract Object g(fdpm fdpmVar, fcxy fcxyVar);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdvt
    public final String toString() {
        return this.d + " -> " + super.toString();
    }
}
