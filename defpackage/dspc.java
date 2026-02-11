package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dspc extends fcyz implements fdat {
    int a;
    final /* synthetic */ dsbi b;
    final /* synthetic */ dspd c;
    final /* synthetic */ dsoo d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dspc(dsbi dsbiVar, dspd dspdVar, dsoo dsooVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = dsbiVar;
        this.c = dspdVar;
        this.d = dsooVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dspc) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0076  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            dsbi dsbiVar = this.b;
            etht ethtVar = dsbiVar.c().c;
            if (ethtVar == null) {
                ethtVar = etht.a;
            }
            String strB = dskj.b(ethtVar);
            etns etnsVar = (etns) dspd.b.get(strB);
            eg egVar = (eg) dspd.c.get(strB);
            if (etnsVar == null || egVar == null) {
                ((eksl) dspd.a.i()).H("Theme or activity not found for promotion logging. IsThemeNull [%s], IsActivityNull [%s]", etnsVar == null, egVar == null);
                this.c.d(dsbiVar);
                return fctx.a;
            }
            dspd dspdVar = this.c;
            dsoo dsooVar = this.d;
            this.a = 1;
            obj = fdin.a(dspdVar.d, new dspa(dsooVar, dspdVar, dsbiVar, egVar, etnsVar, null), this);
            if (obj == fcylVar) {
                return fcylVar;
            }
        }
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        ((eksl) dspd.a.h()).t("Promotion render result - %s", bool);
        dsoo dsooVar2 = this.d;
        dsoo dsooVar3 = dsoo.SUCCESS;
        if (dsooVar2 == dsooVar3) {
            dsbi dsbiVar2 = this.b;
            etnj etnjVar = dsbiVar2.c().f;
            if (etnjVar == null) {
                etnjVar = etnj.a;
            }
            if (etnjVar.f) {
                dspd dspdVar2 = this.c;
                dsbi dsbiVar3 = this.b;
                dspdVar2.d(dsbiVar3);
                if (dsooVar2 != dsooVar3) {
                    dspdVar2.f(dsbiVar3, dsooVar2);
                }
            } else {
                this.c.f(dsbiVar2, dsooVar2);
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dspc(this.b, this.c, this.d, fcxyVar);
    }
}
