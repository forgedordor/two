package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ehpd extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ lvb d;
    final /* synthetic */ lvc e;
    final /* synthetic */ fdat f;
    private /* synthetic */ Object g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ehpd(lvb lvbVar, lvc lvcVar, fdat fdatVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = lvbVar;
        this.e = lvcVar;
        this.f = fdatVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ehpd) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[SYNTHETIC] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        Object obj3;
        fdlr fdlrVar;
        lvh lvhVar;
        fdlr fdlrVar2;
        lvh lvhVar2;
        fcyl fcylVar = fcyl.a;
        if (this.c != 0) {
            obj2 = this.b;
            obj3 = this.a;
            try {
                fctl.b(obj);
                fdlrVar2 = (fdlr) ((fdci) obj3).a;
                if (fdlrVar2 != null) {
                    fdlrVar2.t(null);
                }
                lvhVar2 = (lvh) ((fdci) obj2).a;
                if (lvhVar2 != null) {
                    this.e.d(lvhVar2);
                }
                return fctx.a;
            } catch (Throwable th) {
                th = th;
                Throwable th2 = th;
                fdlrVar = (fdlr) ((fdci) obj3).a;
                if (fdlrVar != null) {
                    fdlrVar.t(null);
                }
                lvhVar = (lvh) ((fdci) obj2).a;
                if (lvhVar != null) {
                    throw th2;
                }
                this.e.d(lvhVar);
                throw th2;
            }
        }
        fctl.b(obj);
        fdjx fdjxVar = (fdjx) this.g;
        fdci fdciVar = new fdci();
        fdci fdciVar2 = new fdci();
        try {
            lvb lvbVar = this.d;
            lvc lvcVar = this.e;
            fdat fdatVar = this.f;
            this.g = fdjxVar;
            this.a = fdciVar;
            this.b = fdciVar2;
            this.c = 1;
            fdiu fdiuVar = new fdiu(fcym.c(this), 1);
            fdiuVar.B();
            luz luzVar = lva.Companion;
            fdciVar2.a = new ehpc(luz.c(lvbVar), fdciVar, fdjxVar, luz.a(lvbVar), fdiuVar, new feaz(), fdatVar);
            Object obj4 = fdciVar2.a;
            obj4.getClass();
            lvcVar.c((lvh) obj4);
            if (fdiuVar.m() == fcylVar) {
                return fcylVar;
            }
            obj2 = fdciVar2;
            obj3 = fdciVar;
            fdlrVar2 = (fdlr) ((fdci) obj3).a;
            if (fdlrVar2 != null) {
            }
            lvhVar2 = (lvh) ((fdci) obj2).a;
            if (lvhVar2 != null) {
            }
            return fctx.a;
        } catch (Throwable th3) {
            th = th3;
            obj2 = fdciVar2;
            obj3 = fdciVar;
            Throwable th22 = th;
            fdlrVar = (fdlr) ((fdci) obj3).a;
            if (fdlrVar != null) {
            }
            lvhVar = (lvh) ((fdci) obj2).a;
            if (lvhVar != null) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        ehpd ehpdVar = new ehpd(this.d, this.e, this.f, fcxyVar);
        ehpdVar.g = obj;
        return ehpdVar;
    }
}
