package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fdtf extends fcyz implements fdat {
    int a;
    final /* synthetic */ fdus b;
    final /* synthetic */ fdpl c;
    final /* synthetic */ fdue d;
    final /* synthetic */ Object e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fdtf(fdus fdusVar, fdpl fdplVar, fdue fdueVar, Object obj, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = fdusVar;
        this.c = fdplVar;
        this.d = fdueVar;
        this.e = obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((fdtf) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0029, code lost:
    
        if (r7.a(r1, r6) == r0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004e, code lost:
    
        if (r7.a(r1, r6) != r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006f, code lost:
    
        if (defpackage.fdpy.b(r7, r5, r6) == r0) goto L23;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            fdus fdusVar = this.b;
            if (fdusVar != fdur.a) {
                if (fdusVar == fdur.b) {
                    fdvc fdvcVarB = this.d.b();
                    fdtd fdtdVar = new fdtd(null);
                    this.a = 2;
                    if (fdtc.b(fdvcVarB, fdtdVar, this) != fcylVar) {
                        fdpl fdplVar = this.c;
                        fdue fdueVar = this.d;
                        this.a = 3;
                    }
                } else {
                    fdue fdueVar2 = this.d;
                    fdpl fdplVarA = fdqq.a(fdusVar.a(fdueVar2.b()));
                    fdte fdteVar = new fdte(this.c, fdueVar2, this.e, null);
                    this.a = 4;
                }
                return fcylVar;
            }
            fdpl fdplVar2 = this.c;
            fdue fdueVar3 = this.d;
            this.a = 1;
        } else {
            if (i == 1 || i != 2) {
                fctl.b(obj);
                return fctx.a;
            }
            fctl.b(obj);
            fdpl fdplVar3 = this.c;
            fdue fdueVar4 = this.d;
            this.a = 3;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new fdtf(this.b, this.c, this.d, this.e, fcxyVar);
    }
}
