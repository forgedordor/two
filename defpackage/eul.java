package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: PG */
/* loaded from: classes.dex */
final class eul extends fcyz implements fdat {
    int a;
    final /* synthetic */ euo b;
    final /* synthetic */ ivy c;
    final /* synthetic */ fdae d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eul(euo euoVar, ivy ivyVar, fdae fdaeVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = euoVar;
        this.c = ivyVar;
        this.d = fdaeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((eul) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c4  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            euo euoVar = this.b;
            euk eukVar = new euk(euoVar, this.c, this.d);
            this.a = 1;
            Object objInvoke = eukVar.invoke();
            if (objInvoke != null) {
                dss dssVar = (dss) euoVar.a;
                if (!dssVar.j((ihu) objInvoke, dssVar.i)) {
                    fdiu fdiuVar = new fdiu(fcym.c(this), 1);
                    fdiuVar.B();
                    final dsn dsnVar = new dsn(eukVar, fdiuVar);
                    final dsg dsgVar = dssVar.e;
                    Object objInvoke2 = dsnVar.a.invoke();
                    if (objInvoke2 == null) {
                        dsnVar.b.w(fctx.a);
                    } else {
                        dsnVar.b.d(new fdap() { // from class: dsf
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj2) {
                                dsgVar.a.m(dsnVar);
                                return fctx.a;
                            }
                        });
                        hum humVar = dsgVar.a;
                        fddq fddqVarR = fddu.r(0, humVar.b);
                        int i2 = fddqVarR.a;
                        int i3 = fddqVarR.b;
                        if (i2 <= i3) {
                            while (true) {
                                Object objInvoke3 = ((dsn) humVar.a[i3]).a.invoke();
                                if (objInvoke3 != null) {
                                    ihu ihuVarD = ((ihu) objInvoke2).d((ihu) objInvoke3);
                                    if (fdbq.f(ihuVarD, objInvoke2)) {
                                        humVar.f(i3 + 1, dsnVar);
                                        break;
                                    }
                                    if (!fdbq.f(ihuVarD, objInvoke3)) {
                                        CancellationException cancellationException = new CancellationException("bringIntoView call interrupted by a newer, non-overlapping call");
                                        int i4 = humVar.b - 1;
                                        if (i4 <= i3) {
                                            while (true) {
                                                ((dsn) humVar.a[i3]).b.h(cancellationException);
                                                if (i4 == i3) {
                                                    break;
                                                }
                                                i4++;
                                            }
                                        }
                                    }
                                }
                                if (i3 == i2) {
                                    break;
                                }
                                i3--;
                            }
                            humVar.f(0, dsnVar);
                            if (!dssVar.j) {
                                dssVar.g();
                            }
                        } else {
                            humVar.f(0, dsnVar);
                            if (!dssVar.j) {
                            }
                        }
                    }
                    Object objM = fdiuVar.m();
                    if (objM != fcylVar) {
                        objM = fctx.a;
                    }
                    if (objM == fcylVar) {
                        return fcylVar;
                    }
                }
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new eul(this.b, this.c, this.d, fcxyVar);
    }
}
