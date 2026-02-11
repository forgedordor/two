package defpackage;

import j$.time.Instant;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cdla {
    public final fcyh a;
    public final fdjx b;
    public final fcsu c;
    public final fcsu d;
    public final fcsu e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cdla(fcyh fcyhVar, fdjx fdjxVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3) {
        fcyhVar.getClass();
        fdjxVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        this.a = fcyhVar;
        this.b = fdjxVar;
        this.c = fcsuVar;
        this.d = fcsuVar2;
        this.e = fcsuVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x007c, code lost:
    
        if (r8.b(r12, r0) != r1) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x009f, code lost:
    
        if (defpackage.fdin.a(defpackage.eicg.a(r8.a), new defpackage.cdls(null, r8, r9), r0) == r1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(int i, Instant instant, int i2, boolean z, Instant instant2, boolean z2, Instant instant3, fcxy fcxyVar) throws Throwable {
        cdkz cdkzVar;
        boolean z3;
        Instant instant4;
        if (fcxyVar instanceof cdkz) {
            cdkzVar = (cdkz) fcxyVar;
            int i3 = cdkzVar.e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                cdkzVar.e = i3 - Integer.MIN_VALUE;
            } else {
                cdkzVar = new cdkz(this, fcxyVar);
            }
        }
        Object obj = cdkzVar.c;
        fcyl fcylVar = fcyl.a;
        int i4 = cdkzVar.e;
        if (i4 == 0) {
            fctl.b(obj);
            cdlu cdluVar = (cdlu) this.e.b();
            cdkzVar.f = instant2;
            cdkzVar.g = instant3;
            cdkzVar.a = z;
            cdkzVar.b = z2;
            cdkzVar.e = 1;
            if (cdluVar.c(i, instant, i2, cdkzVar) != fcylVar) {
            }
            return fcylVar;
        }
        if (i4 != 1) {
            if (i4 != 2) {
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj);
                return fctx.a;
            }
            z3 = cdkzVar.a;
            instant4 = cdkzVar.f;
            fctl.b(obj);
            if (z3) {
                cdlu cdluVar2 = (cdlu) this.e.b();
                cdkzVar.f = null;
                cdkzVar.g = null;
                cdkzVar.e = 3;
            }
            return fctx.a;
        }
        z2 = cdkzVar.b;
        z = cdkzVar.a;
        instant3 = cdkzVar.g;
        instant2 = cdkzVar.f;
        fctl.b(obj);
        if (z) {
            cdlu cdluVar3 = (cdlu) this.e.b();
            cdkzVar.f = instant3;
            cdkzVar.g = null;
            cdkzVar.a = z2;
            cdkzVar.e = 2;
        }
        z3 = z2;
        instant4 = instant3;
        if (z3) {
        }
        return fctx.a;
    }
}
