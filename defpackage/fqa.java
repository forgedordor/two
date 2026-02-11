package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class fqa {
    public float a = 6.0f;
    public float b = 12.0f;
    public float c = 8.0f;
    public float d = 8.0f;
    public final ddp e = new ddp(new kir(6.0f), diu.c, null, 12);
    private ebj f;
    private ebj g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final float c(ebj ebjVar) {
        return ebjVar instanceof ebm ? this.b : ebjVar instanceof ebh ? this.c : ebjVar instanceof ebc ? this.d : this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:56:0x00ad */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r8v0, types: [ebj, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v1, types: [ebj] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ebj ebjVar, fcxy fcxyVar) throws Throwable {
        fpy fpyVar;
        Object objE;
        if (fcxyVar instanceof fpy) {
            fpyVar = (fpy) fcxyVar;
            int i = fpyVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                fpyVar.d = i - Integer.MIN_VALUE;
            } else {
                fpyVar = new fpy(this, fcxyVar);
            }
        }
        fpy fpyVar2 = fpyVar;
        Object obj = fpyVar2.b;
        fcyl fcylVar = fcyl.a;
        int i2 = fpyVar2.d;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                float fC = c(ebjVar);
                this.g = ebjVar;
                ddp ddpVar = this.e;
                if (!kir.b(((kir) ddpVar.c()).a, fC)) {
                    ebj ebjVar2 = this.f;
                    fpyVar2.a = ebjVar;
                    fpyVar2.d = 1;
                    dia diaVar = fpq.a;
                    dia diaVar2 = null;
                    if (ebjVar != 0) {
                        if ((ebjVar instanceof ebm) || (ebjVar instanceof eba) || (ebjVar instanceof ebh) || (ebjVar instanceof ebc)) {
                            diaVar2 = fpq.a;
                        }
                    } else if (ebjVar2 != null) {
                        if ((ebjVar2 instanceof ebm) || (ebjVar2 instanceof eba)) {
                            diaVar2 = fpq.b;
                        } else if (ebjVar2 instanceof ebh) {
                            diaVar2 = fpq.c;
                        } else if (ebjVar2 instanceof ebc) {
                            diaVar2 = fpq.b;
                        }
                    }
                    dia diaVar3 = diaVar2;
                    if (diaVar3 == null ? (objE = ddpVar.e(new kir(fC), fpyVar2)) != fcylVar : (objE = ddp.k(ddpVar, new kir(fC), diaVar3, null, fpyVar2, 12)) != fcylVar) {
                        objE = fctx.a;
                    }
                    if (objE == fcylVar) {
                        return fcylVar;
                    }
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ebjVar = fpyVar2.a;
                fctl.b(obj);
            }
            this.f = ebjVar;
            return fctx.a;
        } catch (Throwable th) {
            this.f = ebjVar;
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        fpz fpzVar;
        if (fcxyVar instanceof fpz) {
            fpzVar = (fpz) fcxyVar;
            int i = fpzVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                fpzVar.c = i - Integer.MIN_VALUE;
            } else {
                fpzVar = new fpz(this, fcxyVar);
            }
        }
        Object obj = fpzVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = fpzVar.c;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                float fC = c(this.g);
                ddp ddpVar = this.e;
                if (!kir.b(((kir) ddpVar.c()).a, fC)) {
                    kir kirVar = new kir(fC);
                    fpzVar.c = 1;
                    if (ddpVar.e(kirVar, fpzVar) == fcylVar) {
                        return fcylVar;
                    }
                }
                return fctx.a;
            }
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return fctx.a;
        } finally {
            this.f = this.g;
        }
    }
}
