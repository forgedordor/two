package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class ork extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ orl d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ork(orl orlVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = orlVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ork) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0090  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objInvoke;
        Object obj2;
        owc owcVar;
        fcyl fcylVar = fcyl.a;
        int i = this.c;
        if (i == 0) {
            fctl.b(obj);
            orl orlVar = this.d;
            owd owdVarA = orlVar.l.a();
            fdae fdaeVar = orlVar.m;
            owdVarA.g(fdaeVar);
            objInvoke = orlVar.i.invoke();
            ((owd) objInvoke).f(fdaeVar);
            ((orh) objInvoke).a(orlVar.h.a);
            orj orjVar = new orj(orlVar, null);
            this.a = objInvoke;
            this.c = 1;
            if (fdin.a(orlVar.j, orjVar, this) != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            Object obj3 = this.b;
            objInvoke = this.a;
            fctl.b(obj);
            obj2 = obj3;
            owcVar = (owc) obj;
            if (!(owcVar instanceof ovz)) {
                this.d.l.i(orr.a, new oro(false));
                ((owd) objInvoke).e();
            } else if (owcVar instanceof ovy) {
                this.d.l.i(orr.a, new orm(((ovy) owcVar).a));
            } else {
                if (!(owcVar instanceof owb)) {
                    throw new fctg();
                }
                owb owbVar = (owb) owcVar;
                orl orlVar2 = this.d;
                objInvoke.getClass();
                fdjx fdjxVar = orlVar2.a;
                fdjxVar.getClass();
                fdjq fdjqVar = orlVar2.j;
                fdjqVar.getClass();
                fdjq fdjqVar2 = orlVar2.k;
                fdjqVar2.getClass();
                ouj oujVar = orlVar2.h;
                oujVar.getClass();
                if (owbVar == null) {
                    owbVar = (owb) fdim.a(fcyi.a, new oui((owd) objInvoke, new ovw(obj2, oujVar.c, true), null));
                }
                opi opiVar = new opi((owd) objInvoke, fdjxVar, fdjqVar, fdjqVar2, oujVar, owbVar, obj2);
                orlVar2.l = opiVar;
                orlVar2.j(opiVar);
            }
            return fctx.a;
        }
        objInvoke = this.a;
        fctl.b(obj);
        orl orlVar3 = this.d;
        Object objB = orlVar3.l.b();
        ouj oujVar2 = orlVar3.h;
        oujVar2.getClass();
        ovw ovwVar = new ovw(objB, oujVar2.c, true);
        this.a = objInvoke;
        this.b = objB;
        this.c = 2;
        obj = ((owd) objInvoke).c(ovwVar, this);
        if (obj != fcylVar) {
            obj2 = objB;
            owcVar = (owc) obj;
            if (!(owcVar instanceof ovz)) {
            }
            return fctx.a;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new ork(this.d, fcxyVar);
    }
}
