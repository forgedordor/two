package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class fmi extends fcyz implements fdat {
    int a;
    final /* synthetic */ fmx b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fmi(fmx fmxVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = fmxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((fmi) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0081  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdy fdyVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            fmx fmxVar = this.b;
            juo juoVarC = kex.c(fmxVar.f(), fmxVar.f().a().length()).c(kex.b(fmxVar.f(), fmxVar.f().a().length()));
            int iD = jyo.d(fmxVar.f().c);
            fmxVar.c.invoke(new kew(juoVarC, jyp.a(iD, iD)));
            fmxVar.q(ezm.a);
            fdyVar = fmxVar.a;
            if (fdyVar != null) {
                fdyVar.a();
            }
        } else {
            fmx fmxVar2 = this.b;
            if (!jyo.i(fmxVar2.f().c)) {
                jgu jguVar = fmxVar2.s;
                if (jguVar != null) {
                    jlf jlfVarA = ebp.a(kex.a(fmxVar2.f()));
                    this.a = 1;
                    if (jguVar.b(jlfVarA) == fcylVar) {
                        return fcylVar;
                    }
                }
                fmx fmxVar3 = this.b;
                juo juoVarC2 = kex.c(fmxVar3.f(), fmxVar3.f().a().length()).c(kex.b(fmxVar3.f(), fmxVar3.f().a().length()));
                int iD2 = jyo.d(fmxVar3.f().c);
                fmxVar3.c.invoke(new kew(juoVarC2, jyp.a(iD2, iD2)));
                fmxVar3.q(ezm.a);
                fdyVar = fmxVar3.a;
                if (fdyVar != null) {
                }
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new fmi(this.b, fcxyVar);
    }
}
