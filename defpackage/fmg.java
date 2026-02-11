package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class fmg extends fcyz implements fdat {
    int a;
    final /* synthetic */ fmx b;
    final /* synthetic */ boolean c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fmg(fmx fmxVar, boolean z, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = fmxVar;
        this.c = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((fmg) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            fmx fmxVar = this.b;
            if (!jyo.i(fmxVar.f().c)) {
                jgu jguVar = fmxVar.s;
                if (jguVar != null) {
                    jlf jlfVarA = ebp.a(kex.a(fmxVar.f()));
                    this.a = 1;
                    if (jguVar.b(jlfVarA) == fcylVar) {
                        return fcylVar;
                    }
                }
                if (this.c) {
                }
            }
        } else if (this.c) {
            fmx fmxVar2 = this.b;
            int iC = jyo.c(fmxVar2.f().c);
            fmxVar2.c.invoke(new kew(fmxVar2.f().b, jyp.a(iC, iC)));
            fmxVar2.q(ezm.a);
            return fctx.a;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new fmg(this.b, this.c, fcxyVar);
    }
}
