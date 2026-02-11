package defpackage;

import j$.time.Instant;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cdky extends fcyz implements fdat {
    int a;
    final /* synthetic */ cdla b;
    private /* synthetic */ Object c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cdky(fcxy fcxyVar, cdla cdlaVar) {
        super(2, fcxyVar);
        this.b = cdlaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cdky) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a7, code lost:
    
        if (r0.a(r5, r2, r4, true, r3, r14, r7, r15) == r9) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0090  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objC;
        Instant instantOfEpochMilli;
        int i;
        fcyl fcylVar = fcyl.a;
        int i2 = this.a;
        fctl.b(obj);
        if (i2 != 0) {
            if (i2 == 1) {
                objC = obj;
            }
            return fctx.a;
        }
        eiju eijuVarH = ((cdku) this.b.d.b()).c.h();
        this.a = 1;
        objC = fdxs.c(eijuVarH, this);
        if (objC != fcylVar) {
        }
        return fcylVar;
        cdjt cdjtVar = (cdjt) objC;
        Instant instantOfEpochMilli2 = Instant.EPOCH;
        Instant instantOfEpochSecond = Instant.EPOCH;
        Instant instant = Instant.EPOCH;
        int i3 = true != cdjtVar.e ? 1 : 2;
        long j = cdjtVar.d;
        boolean z = false;
        if (j > 0) {
            instantOfEpochMilli2 = Instant.ofEpochMilli(j);
            if (!cdjtVar.e) {
                evvp evvpVar = cdjtVar.g;
                if (evvpVar == null) {
                    evvpVar = evvp.a;
                }
                if (evvpVar.b > 0) {
                    evvp evvpVar2 = cdjtVar.g;
                    if (evvpVar2 == null) {
                        evvpVar2 = evvp.a;
                    }
                    instantOfEpochSecond = Instant.ofEpochSecond(evvpVar2.b);
                    i3 = 2;
                }
                instantOfEpochMilli = Instant.ofEpochMilli(cdjtVar.d);
                i = i3;
                i3 = 4;
                z = true;
                if (cdjtVar.f) {
                    evvp evvpVar3 = cdjtVar.g;
                    if (evvpVar3 == null) {
                        evvpVar3 = evvp.a;
                    }
                    instantOfEpochSecond = Instant.ofEpochSecond(evvpVar3.b);
                    i = 3;
                }
                if (i3 != 1) {
                    cdla cdlaVar = this.b;
                    instantOfEpochMilli2.getClass();
                    instantOfEpochSecond.getClass();
                    instantOfEpochMilli.getClass();
                    this.a = 2;
                }
                return fctx.a;
            }
            instantOfEpochSecond = Instant.ofEpochMilli(cdjtVar.d);
        }
        instantOfEpochMilli = instant;
        i = i3;
        if (cdjtVar.f) {
        }
        if (i3 != 1) {
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        cdky cdkyVar = new cdky(fcxyVar, this.b);
        cdkyVar.c = obj;
        return cdkyVar;
    }
}
