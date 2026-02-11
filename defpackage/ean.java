package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ean implements dzo {
    public final eat a;
    public final ddz b;
    public final dep c;
    private final icv d = dxk.c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ean(eat eatVar, dep depVar, ddz ddzVar) {
        this.a = eatVar;
        this.c = depVar;
        this.b = ddzVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dvj
    public final /* synthetic */ Object a(dwy dwyVar, float f, fcxy fcxyVar) {
        return b(dwyVar, f, dzq.a, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.dzo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(dwy dwyVar, float f, fdap fdapVar, fcxy fcxyVar) throws Throwable {
        eal ealVar;
        if (fcxyVar instanceof eal) {
            ealVar = (eal) fcxyVar;
            int i = ealVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ealVar.c = i - Integer.MIN_VALUE;
            } else {
                ealVar = new eal(this, fcxyVar);
            }
        }
        Object objC = ealVar.a;
        Object obj = fcyl.a;
        int i2 = ealVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            ealVar.c = 1;
            objC = c(dwyVar, f, fdapVar, ealVar);
            if (objC == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        dzy dzyVar = (dzy) objC;
        return new Float(((Number) dzyVar.a).floatValue() != 0.0f ? ((Number) dzyVar.b.b()).floatValue() : 0.0f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r13v3, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(dwy dwyVar, float f, fdap fdapVar, fcxy fcxyVar) throws Throwable {
        eah eahVar;
        fdap fdapVar2;
        if (fcxyVar instanceof eah) {
            eahVar = (eah) fcxyVar;
            int i = eahVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                eahVar.d = i - Integer.MIN_VALUE;
            } else {
                eahVar = new eah(this, fcxyVar);
            }
        }
        Object objA = eahVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = eahVar.d;
        if (i2 == 0) {
            fctl.b(objA);
            icv icvVar = this.d;
            eak eakVar = new eak(this, f, fdapVar, dwyVar, null);
            eahVar.a = fdapVar;
            eahVar.d = 1;
            objA = fdin.a(icvVar, eakVar, eahVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
            fdapVar2 = fdapVar;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = eahVar.a;
            fctl.b(objA);
            fdapVar2 = obj;
        }
        dzy dzyVar = (dzy) objA;
        fdapVar2.invoke(new Float(0.0f));
        return dzyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(dwy dwyVar, float f, float f2, fdap fdapVar, fcxy fcxyVar) throws Throwable {
        eam eamVar;
        if (fcxyVar instanceof eam) {
            eamVar = (eam) fcxyVar;
            int i = eamVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                eamVar.c = i - Integer.MIN_VALUE;
            } else {
                eamVar = new eam(this, fcxyVar);
            }
        }
        eam eamVar2 = eamVar;
        Object objA = eamVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = eamVar2.c;
        if (i2 == 0) {
            fctl.b(objA);
            if (Math.abs(f) == 0.0f || Math.abs(f2) == 0.0f) {
                return dec.b(f, f2, 28);
            }
            eamVar2.c = 1;
            dep depVar = this.c;
            objA = (Math.abs(deq.b(depVar, f2)) >= Math.abs(f) ? new eaa(depVar) : new eay(this.b)).a(dwyVar, new Float(f), new Float(f2), fdapVar, eamVar2);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        return ((dzy) objA).b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (!(obj instanceof ean)) {
            return false;
        }
        ean eanVar = (ean) obj;
        return fdbq.f(eanVar.b, this.b) && fdbq.f(eanVar.c, this.c) && fdbq.f(eanVar.a, this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (((this.b.hashCode() * 31) + this.c.hashCode()) * 31) + this.a.hashCode();
    }
}
