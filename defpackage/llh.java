package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class llh extends fcyz implements fdat {
    int a;
    final /* synthetic */ llo b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public llh(llo lloVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = lloVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((llh) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003a, code lost:
    
        if (r5 == r0) goto L19;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        try {
            if (i == 0) {
                fctl.b(obj);
                llo lloVar = this.b;
                llp llpVar = lloVar.c;
                if (llpVar.a() instanceof lmf) {
                    return llpVar.a();
                }
                this.a = 1;
                if (lloVar.h(this) != fcylVar) {
                }
                return fcylVar;
            }
            if (i != 1) {
                fctl.b(obj);
                return (lmv) obj;
            }
            fctl.b(obj);
            llo lloVar2 = this.b;
            this.a = 2;
            obj = lloVar2.i(false, this);
        } catch (Throwable th) {
            return new lmk(th, -1);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new llh(this.b, fcxyVar);
    }
}
