package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class dmx extends icr implements jfv {
    public ebk a;
    private ebh b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dmx(ebk ebkVar) {
        this.a = ebkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jfv
    public final /* synthetic */ long a() {
        return jge.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        dmt dmtVar;
        ebh ebhVar;
        if (fcxyVar instanceof dmt) {
            dmtVar = (dmt) fcxyVar;
            int i = dmtVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dmtVar.c = i - Integer.MIN_VALUE;
            } else {
                dmtVar = new dmt(this, fcxyVar);
            }
        }
        Object obj = dmtVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dmtVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            if (this.b == null) {
                ebh ebhVar2 = new ebh();
                ebk ebkVar = this.a;
                dmtVar.d = ebhVar2;
                dmtVar.c = 1;
                if (ebkVar.a(ebhVar2, dmtVar) == fcylVar) {
                    return fcylVar;
                }
                ebhVar = ebhVar2;
            }
            return fctx.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ebhVar = dmtVar.d;
        fctl.b(obj);
        this.b = ebhVar;
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.icr
    public final /* synthetic */ void dM() {
        jfu.a(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jfv
    public final void dV() {
        f();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jfv
    public final void dW(irs irsVar, iru iruVar, long j) {
        if (iruVar == iru.b) {
            int i = irsVar.e;
            if (irw.a(i, 4)) {
                fdil.d(E(), null, null, new dmv(this, null), 3);
            } else if (irw.a(i, 5)) {
                fdil.d(E(), null, null, new dmw(this, null), 3);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fcxy fcxyVar) throws Throwable {
        dmu dmuVar;
        if (fcxyVar instanceof dmu) {
            dmuVar = (dmu) fcxyVar;
            int i = dmuVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dmuVar.c = i - Integer.MIN_VALUE;
            } else {
                dmuVar = new dmu(this, fcxyVar);
            }
        }
        Object obj = dmuVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dmuVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            ebh ebhVar = this.b;
            if (ebhVar != null) {
                ebi ebiVar = new ebi(ebhVar);
                ebk ebkVar = this.a;
                dmuVar.c = 1;
                if (ebkVar.a(ebiVar, dmuVar) == fcylVar) {
                    return fcylVar;
                }
            }
            return fctx.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(obj);
        this.b = null;
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jfv
    public final /* synthetic */ void eb() {
        jfu.b(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f() {
        ebh ebhVar = this.b;
        if (ebhVar != null) {
            this.a.b(new ebi(ebhVar));
            this.b = null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.icr
    public final void s() {
        f();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jfv
    public final /* synthetic */ boolean y() {
        return false;
    }

    @Override // defpackage.jfv
    public final /* synthetic */ void A() {
    }
}
