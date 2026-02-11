package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class canu implements cajw {
    private static final cqce b = cqce.g("BugleCms", "CmsRestoreBackupKeyDelegate");
    public final aukz a;
    private final cpup c;
    private final fcyh d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public canu(cpup cpupVar, aukz aukzVar, fcyh fcyhVar) {
        cpupVar.getClass();
        aukzVar.getClass();
        fcyhVar.getClass();
        this.c = cpupVar;
        this.a = aukzVar;
        this.d = fcyhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cajw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Exception exc, cajn cajnVar, fcxy fcxyVar) throws Throwable {
        cant cantVar;
        Object obj;
        if (fcxyVar instanceof cant) {
            cantVar = (cant) fcxyVar;
            int i = cantVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cantVar.d = i - Integer.MIN_VALUE;
            } else {
                cantVar = new cant(this, fcxyVar);
            }
        }
        Object obj2 = cantVar.b;
        Object obj3 = fcyl.a;
        int i2 = cantVar.d;
        if (i2 == 0) {
            fctl.b(obj2);
            if (exc instanceof cpyy) {
                int i3 = cajnVar.b;
                cantVar.d = 1;
                Object objD = d((cpyy) exc, i3, cantVar);
                if (objD != obj3) {
                    return objD;
                }
            } else {
                fcyh fcyhVarA = eicg.a(this.d);
                cans cansVar = new cans(null, this, cajnVar, exc);
                cantVar.a = exc;
                cantVar.e = cajnVar;
                cantVar.d = 2;
                obj = exc;
                if (fdin.a(fcyhVarA, cansVar, cantVar) != obj3) {
                }
            }
        }
        if (i2 == 1) {
            fctl.b(obj2);
            return obj2;
        }
        if (i2 != 2) {
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj2);
            return obj2;
        }
        cajnVar = cantVar.e;
        Object obj4 = cantVar.a;
        fctl.b(obj2);
        obj = obj4;
        cajv cajvVar = cajv.a;
        cantVar.a = null;
        cantVar.e = null;
        cantVar.d = 3;
        Object objA = cajvVar.a((Exception) obj, cajnVar, cantVar);
        return objA == obj3 ? obj3 : objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cajw
    public final Object b(boolean z, cajn cajnVar, fcxy fcxyVar) {
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cajw
    public final Object c(cpvs cpvsVar) {
        int size = cpvsVar.a.size();
        if (size == 0) {
            b.p("No BACKUP_KEY in CMS. This is a fresh backup or Backup Key may not been backed up successfully.");
            return fctx.a;
        }
        if (size == 1) {
            return fctx.a;
        }
        if (!((Boolean) ((cczi) cpyl.X.get()).e()).booleanValue()) {
            b.n("Attempted to restore more than 1 BACKUP_KEY");
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(cpyy cpyyVar, int i, fcxy fcxyVar) throws Throwable {
        canr canrVar;
        if (fcxyVar instanceof canr) {
            canrVar = (canr) fcxyVar;
            int i2 = canrVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                canrVar.d = i2 - Integer.MIN_VALUE;
            } else {
                canrVar = new canr(this, fcxyVar);
            }
        }
        Object objC = canrVar.b;
        fcyl fcylVar = fcyl.a;
        int i3 = canrVar.d;
        if (i3 == 0) {
            fctl.b(objC);
            eiju eijuVarA = this.c.a(cpyyVar.a);
            canrVar.e = cpyyVar;
            canrVar.a = i;
            canrVar.d = 1;
            objC = fdxs.c(eijuVarA, canrVar);
            if (objC != fcylVar) {
            }
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            return objC;
        }
        i = canrVar.a;
        cpyyVar = canrVar.e;
        fctl.b(objC);
        if (((Boolean) objC).booleanValue()) {
            return cpyz.NO_RETRY;
        }
        fcyh fcyhVarA = eicg.a(this.d);
        canq canqVar = new canq(null, this, i, cpyyVar);
        canrVar.e = null;
        canrVar.d = 2;
        Object objA = fdin.a(fcyhVarA, canqVar, canrVar);
        return objA == fcylVar ? fcylVar : objA;
    }
}
