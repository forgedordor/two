package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chjq {
    public final fcsu a;
    private final fcsu b;
    private final fcsu c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public chjq(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        this.b = fcsuVar;
        this.c = fcsuVar2;
        this.a = fcsuVar3;
        new feaz();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006d, code lost:
    
        if (r6.c(r0) == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        chjo chjoVar;
        if (fcxyVar instanceof chjo) {
            chjoVar = (chjo) fcxyVar;
            int i = chjoVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chjoVar.c = i - Integer.MIN_VALUE;
            } else {
                chjoVar = new chjo(this, fcxyVar);
            }
        }
        Object objA = chjoVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = chjoVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            chkk chkkVar = (chkk) this.c.b();
            chjoVar.c = 1;
            objA = chkkVar.a(chjoVar);
            if (objA != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
            return fctx.a;
        }
        fctl.b(objA);
        if (!((Boolean) objA).booleanValue()) {
            ((aisp) this.b.b()).a(185819, null);
            chkk chkkVar2 = (chkk) this.c.b();
            chjoVar.c = 2;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006d, code lost:
    
        if (r6.d(r0) == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        chjp chjpVar;
        if (fcxyVar instanceof chjp) {
            chjpVar = (chjp) fcxyVar;
            int i = chjpVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chjpVar.c = i - Integer.MIN_VALUE;
            } else {
                chjpVar = new chjp(this, fcxyVar);
            }
        }
        Object objB = chjpVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = chjpVar.c;
        if (i2 == 0) {
            fctl.b(objB);
            chkk chkkVar = (chkk) this.c.b();
            chjpVar.c = 1;
            objB = chkkVar.b(chjpVar);
            if (objB != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objB);
            return fctx.a;
        }
        fctl.b(objB);
        if (!((Boolean) objB).booleanValue()) {
            ((aisp) this.b.b()).a(185820, null);
            chkk chkkVar2 = (chkk) this.c.b();
            chjpVar.c = 2;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(int i) {
        ((ains) this.a.b()).e("Bugle.Profile.Action.Sent.Event.Count", chrx.b(i));
    }
}
