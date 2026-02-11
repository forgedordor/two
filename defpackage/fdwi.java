package defpackage;

import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fdwi extends fdvt {
    private final Iterable d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdwi(Iterable iterable, fcyh fcyhVar, int i, int i2) {
        super(fcyhVar, i, i2);
        this.d = iterable;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdvt
    protected final Object b(fdos fdosVar, fcxy fcxyVar) {
        fdxf fdxfVar = new fdxf(fdosVar);
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            fdil.d(fdosVar, null, null, new fdwh((fdpl) it.next(), fdxfVar, null), 3);
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdvt
    protected final fdvt c(fcyh fcyhVar, int i, int i2) {
        return new fdwi(this.d, fcyhVar, i, i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdvt
    public final fdou e(fdjx fdjxVar) {
        return fdor.a(fdjxVar, this.a, this.b, new fdvs(this, null));
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0004: CONSTRUCTOR (r4v0 java.lang.Iterable), (wrap:fcyi:0x0000: SGET  A[WRAPPED] (LINE:2) fcyi.a fcyi), (-2 int), (1 int) A[MD:(java.lang.Iterable, fcyh, int, int):void (m)] (LINE:2) call: fdwi.<init>(java.lang.Iterable, fcyh, int, int):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ fdwi(Iterable iterable) {
        this(iterable, fcyi.a, -2, 1);
    }
}
