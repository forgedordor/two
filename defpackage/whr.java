package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class whr extends fcyz implements fdat {
    int a;
    final /* synthetic */ wiq b;
    final /* synthetic */ vvs c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public whr(fcxy fcxyVar, wiq wiqVar, vvs vvsVar) {
        super(2, fcxyVar);
        this.b = wiqVar;
        this.c = vvsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((whr) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0094, code lost:
    
        if (r8 != r0) goto L20;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        wlk wlkVar;
        Object objE;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            wiq wiqVar = this.b;
            vth vthVar = (vth) wiqVar.o.b();
            vvs vvsVar = this.c;
            vthVar.a(vvsVar.a());
            this.a = 1;
            obj = wiqVar.g(vvsVar, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i == 1) {
            fctl.b(obj);
        } else {
            if (i != 2) {
                fctl.b(obj);
                whp whpVar = (whp) obj;
                if (whpVar == null || whpVar.a != wmq.g) {
                    wiq wiqVar2 = this.b;
                    ((vth) wiqVar2.o.b()).b(this.c, whpVar != null ? whpVar.b.size() : ((vvw) wiqVar2.f.a.c()).b.size());
                }
                return Boolean.valueOf(whpVar != null ? whpVar.a.h : false);
            }
            wlkVar = (wlk) this.d;
            fctl.b(obj);
            objE = ((whq) obj).a;
            this.d = null;
            this.a = 3;
            obj = this.b.c((vvs) objE, wlkVar, this);
        }
        if (((Boolean) obj).booleanValue()) {
            wiq wiqVar3 = this.b;
            ((vth) wiqVar3.o.b()).b(this.c, ((vvw) wiqVar3.f.a.c()).b.size());
            return false;
        }
        wiq wiqVar4 = this.b;
        wlkVar = (wlk) wiqVar4.p.c();
        vvs vvsVar2 = this.c;
        this.d = wlkVar;
        this.a = 2;
        objE = wiqVar4.e(vvsVar2, this);
        if (objE != fcylVar) {
            this.d = null;
            this.a = 3;
            obj = this.b.c((vvs) objE, wlkVar, this);
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        whr whrVar = new whr(fcxyVar, this.b, this.c);
        whrVar.d = obj;
        return whrVar;
    }
}
