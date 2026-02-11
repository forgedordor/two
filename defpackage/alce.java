package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class alce implements cmxw {
    final /* synthetic */ alcm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public alce(alcm alcmVar) {
        this.a = alcmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmxw
    public final bbew a() {
        return new bbew();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmxw
    public final /* synthetic */ Object b(fcxy fcxyVar) {
        return cmxs.d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cmxw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) throws Throwable {
        alby albyVar;
        if (fcxyVar instanceof alby) {
            albyVar = (alby) fcxyVar;
            int i = albyVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                albyVar.c = i - Integer.MIN_VALUE;
            } else {
                albyVar = new alby(this, fcxyVar);
            }
        }
        Object objC = albyVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = albyVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarB = this.a.h.b();
            eijuVarB.getClass();
            albyVar.c = 1;
            objC = fdxs.c(eijuVarB, albyVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        return Boolean.valueOf(((ajlh) objC).d() == ajli.NONE);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cmxw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fcxy fcxyVar) throws Throwable {
        albz albzVar;
        if (fcxyVar instanceof albz) {
            albzVar = (albz) fcxyVar;
            int i = albzVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                albzVar.c = i - Integer.MIN_VALUE;
            } else {
                albzVar = new albz(this, fcxyVar);
            }
        }
        Object objC = albzVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = albzVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarB = this.a.j.b();
            eijuVarB.getClass();
            albzVar.c = 1;
            objC = fdxs.c(eijuVarB, albzVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        return Boolean.valueOf(((ajlk) objC).c() == ajlj.GROUP);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0068, code lost:
    
        if (r7 != r1) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cmxw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fcxy fcxyVar) throws Throwable {
        alca alcaVar;
        if (fcxyVar instanceof alca) {
            alcaVar = (alca) fcxyVar;
            int i = alcaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                alcaVar.c = i - Integer.MIN_VALUE;
            } else {
                alcaVar = new alca(this, fcxyVar);
            }
        }
        Object objC = alcaVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = alcaVar.c;
        boolean z = false;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarB = this.a.j.b();
            eijuVarB.getClass();
            alcaVar.c = 1;
            objC = fdxs.c(eijuVarB, alcaVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            objC.getClass();
            if (!((ResolvedRecipient) fcva.N((List) objC)).A()) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
        fctl.b(objC);
        if (((ajlk) objC).c() == ajlj.ONE_ON_ONE) {
            eiju eijuVarB2 = this.a.i.b();
            eijuVarB2.getClass();
            alcaVar.c = 2;
            objC = fdxs.c(eijuVarB2, alcaVar);
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0068, code lost:
    
        if (r7 != r1) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cmxw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(fcxy fcxyVar) throws Throwable {
        alcb alcbVar;
        if (fcxyVar instanceof alcb) {
            alcbVar = (alcb) fcxyVar;
            int i = alcbVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                alcbVar.c = i - Integer.MIN_VALUE;
            } else {
                alcbVar = new alcb(this, fcxyVar);
            }
        }
        Object objC = alcbVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = alcbVar.c;
        boolean z = false;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarB = this.a.j.b();
            eijuVarB.getClass();
            alcbVar.c = 1;
            objC = fdxs.c(eijuVarB, alcbVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            objC.getClass();
            if (((ResolvedRecipient) fcva.N((List) objC)).g().C()) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
        fctl.b(objC);
        if (((ajlk) objC).c() == ajlj.ONE_ON_ONE) {
            eiju eijuVarB2 = this.a.i.b();
            eijuVarB2.getClass();
            alcbVar.c = 2;
            objC = fdxs.c(eijuVarB2, alcbVar);
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0068, code lost:
    
        if (r7 != r1) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cmxw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(fcxy fcxyVar) throws Throwable {
        alcc alccVar;
        if (fcxyVar instanceof alcc) {
            alccVar = (alcc) fcxyVar;
            int i = alccVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                alccVar.c = i - Integer.MIN_VALUE;
            } else {
                alccVar = new alcc(this, fcxyVar);
            }
        }
        Object objC = alccVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = alccVar.c;
        boolean z = false;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarB = this.a.j.b();
            eijuVarB.getClass();
            alccVar.c = 1;
            objC = fdxs.c(eijuVarB, alccVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            objC.getClass();
            if (((ResolvedRecipient) fcva.N((List) objC)).H().b()) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
        fctl.b(objC);
        if (((ajlk) objC).c() == ajlj.ONE_ON_ONE) {
            eiju eijuVarB2 = this.a.i.b();
            eijuVarB2.getClass();
            alccVar.c = 2;
            objC = fdxs.c(eijuVarB2, alccVar);
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0098 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [csyj] */
    /* JADX WARN: Type inference failed for: r4v5 */
    @Override // defpackage.cmxw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(fcxy fcxyVar) throws Throwable {
        alcd alcdVar;
        Object obj;
        Object obj2;
        ?? r4;
        if (fcxyVar instanceof alcd) {
            alcdVar = (alcd) fcxyVar;
            int i = alcdVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                alcdVar.e = i - Integer.MIN_VALUE;
            } else {
                alcdVar = new alcd(this, fcxyVar);
            }
        }
        Object objC = alcdVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = alcdVar.e;
        if (i2 == 0) {
            fctl.b(objC);
            alcm alcmVar = this.a;
            obj = (csyj) alcmVar.c.b();
            eiju eijuVarB = alcmVar.i.b();
            eijuVarB.getClass();
            alcdVar.a = obj;
            alcdVar.e = 1;
            objC = fdxs.c(eijuVarB, alcdVar);
            if (objC != fcylVar) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objC);
                return objC;
            }
            obj2 = alcdVar.b;
            Object obj3 = alcdVar.a;
            fctl.b(objC);
            r4 = obj3;
            objC.getClass();
            alcdVar.a = null;
            alcdVar.b = null;
            alcdVar.e = 3;
            Object objB = r4.b((ekgb) obj2, (ajlk) objC, alcdVar);
            return objB != fcylVar ? fcylVar : objB;
        }
        obj = alcdVar.a;
        fctl.b(objC);
        objC.getClass();
        ekgb ekgbVar = (ekgb) objC;
        eiju eijuVarB2 = this.a.j.b();
        eijuVarB2.getClass();
        alcdVar.a = obj;
        alcdVar.b = ekgbVar;
        alcdVar.e = 2;
        Object objC2 = fdxs.c(eijuVarB2, alcdVar);
        if (objC2 != fcylVar) {
            Object obj4 = obj;
            obj2 = ekgbVar;
            objC = objC2;
            r4 = obj4;
            objC.getClass();
            alcdVar.a = null;
            alcdVar.b = null;
            alcdVar.e = 3;
            Object objB2 = r4.b((ekgb) obj2, (ajlk) objC, alcdVar);
            if (objB2 != fcylVar) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmxw
    public final boolean i() {
        return false;
    }

    @Override // defpackage.cmxw
    public final void j() {
    }
}
