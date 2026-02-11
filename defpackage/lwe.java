package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class lwe extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ lvc d;
    final /* synthetic */ lvb e;
    final /* synthetic */ fdjx f;
    final /* synthetic */ fdat g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lwe(lvc lvcVar, lvb lvbVar, fdjx fdjxVar, fdat fdatVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = lvcVar;
        this.e = lvbVar;
        this.f = fdjxVar;
        this.g = fdatVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((lwe) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[SYNTHETIC] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Throwable th;
        Object obj2;
        Object obj3;
        fdlr fdlrVar;
        lvh lvhVar;
        Object obj4;
        fdlr fdlrVar2;
        lvh lvhVar2;
        fcyl fcylVar = fcyl.a;
        if (this.c != 0) {
            Object obj5 = this.b;
            obj2 = this.a;
            try {
                fctl.b(obj);
                obj4 = obj5;
                fdlrVar2 = (fdlr) ((fdci) obj2).a;
                if (fdlrVar2 != null) {
                    fdlrVar2.t(null);
                }
                lvhVar2 = (lvh) ((fdci) obj4).a;
                if (lvhVar2 != null) {
                    this.d.d(lvhVar2);
                }
            } catch (Throwable th2) {
                th = th2;
                obj3 = obj5;
                fdlrVar = (fdlr) ((fdci) obj2).a;
                if (fdlrVar != null) {
                }
                lvhVar = (lvh) ((fdci) obj3).a;
                if (lvhVar != null) {
                }
            }
        } else {
            fctl.b(obj);
            lvc lvcVar = this.d;
            if (lvcVar.a() != lvb.a) {
                fdci fdciVar = new fdci();
                fdci fdciVar2 = new fdci();
                try {
                    lvb lvbVar = this.e;
                    fdjx fdjxVar = this.f;
                    fdat fdatVar = this.g;
                    this.a = fdciVar;
                    this.b = fdciVar2;
                    this.c = 1;
                    fdiu fdiuVar = new fdiu(fcym.c(this), 1);
                    fdiuVar.B();
                    luz luzVar = lva.Companion;
                    fdciVar2.a = new lwd(luz.c(lvbVar), fdciVar, fdjxVar, luz.a(lvbVar), fdiuVar, new feaz(), fdatVar);
                    Object obj6 = fdciVar2.a;
                    obj6.getClass();
                    lvcVar.c((lvh) obj6);
                    if (fdiuVar.m() == fcylVar) {
                        return fcylVar;
                    }
                    obj2 = fdciVar;
                    obj4 = fdciVar2;
                    fdlrVar2 = (fdlr) ((fdci) obj2).a;
                    if (fdlrVar2 != null) {
                    }
                    lvhVar2 = (lvh) ((fdci) obj4).a;
                    if (lvhVar2 != null) {
                    }
                } catch (Throwable th3) {
                    th = th3;
                    obj2 = fdciVar;
                    obj3 = fdciVar2;
                    fdlrVar = (fdlr) ((fdci) obj2).a;
                    if (fdlrVar != null) {
                        fdlrVar.t(null);
                    }
                    lvhVar = (lvh) ((fdci) obj3).a;
                    if (lvhVar != null) {
                        throw th;
                    }
                    this.d.d(lvhVar);
                    throw th;
                }
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new lwe(this.d, this.e, this.f, this.g, fcxyVar);
    }
}
