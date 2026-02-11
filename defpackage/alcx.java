package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class alcx implements cmxw {
    final /* synthetic */ aldf a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public alcx(aldf aldfVar) {
        this.a = aldfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmxw
    public final bbew a() {
        return new bbew();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cmxw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        alcq alcqVar;
        if (fcxyVar instanceof alcq) {
            alcqVar = (alcq) fcxyVar;
            int i = alcqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                alcqVar.c = i - Integer.MIN_VALUE;
            } else {
                alcqVar = new alcq(this, fcxyVar);
            }
        }
        Object objC = alcqVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = alcqVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarB = this.a.h.b();
            eijuVarB.getClass();
            alcqVar.c = 1;
            objC = fdxs.c(eijuVarB, alcqVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        return Boolean.valueOf(((ajlh) objC).e() != ajna.SATELLITE);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cmxw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) throws Throwable {
        alcr alcrVar;
        if (fcxyVar instanceof alcr) {
            alcrVar = (alcr) fcxyVar;
            int i = alcrVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                alcrVar.c = i - Integer.MIN_VALUE;
            } else {
                alcrVar = new alcr(this, fcxyVar);
            }
        }
        Object objC = alcrVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = alcrVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarB = this.a.h.b();
            eijuVarB.getClass();
            alcrVar.c = 1;
            objC = fdxs.c(eijuVarB, alcrVar);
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
        alcs alcsVar;
        if (fcxyVar instanceof alcs) {
            alcsVar = (alcs) fcxyVar;
            int i = alcsVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                alcsVar.c = i - Integer.MIN_VALUE;
            } else {
                alcsVar = new alcs(this, fcxyVar);
            }
        }
        Object objC = alcsVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = alcsVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarB = this.a.j.b();
            eijuVarB.getClass();
            alcsVar.c = 1;
            objC = fdxs.c(eijuVarB, alcsVar);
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
        alct alctVar;
        if (fcxyVar instanceof alct) {
            alctVar = (alct) fcxyVar;
            int i = alctVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                alctVar.c = i - Integer.MIN_VALUE;
            } else {
                alctVar = new alct(this, fcxyVar);
            }
        }
        Object objC = alctVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = alctVar.c;
        boolean z = false;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarB = this.a.j.b();
            eijuVarB.getClass();
            alctVar.c = 1;
            objC = fdxs.c(eijuVarB, alctVar);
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
            alctVar.c = 2;
            objC = fdxs.c(eijuVarB2, alctVar);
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
        alcu alcuVar;
        if (fcxyVar instanceof alcu) {
            alcuVar = (alcu) fcxyVar;
            int i = alcuVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                alcuVar.c = i - Integer.MIN_VALUE;
            } else {
                alcuVar = new alcu(this, fcxyVar);
            }
        }
        Object objC = alcuVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = alcuVar.c;
        boolean z = false;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarB = this.a.j.b();
            eijuVarB.getClass();
            alcuVar.c = 1;
            objC = fdxs.c(eijuVarB, alcuVar);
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
            alcuVar.c = 2;
            objC = fdxs.c(eijuVarB2, alcuVar);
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
        alcv alcvVar;
        if (fcxyVar instanceof alcv) {
            alcvVar = (alcv) fcxyVar;
            int i = alcvVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                alcvVar.c = i - Integer.MIN_VALUE;
            } else {
                alcvVar = new alcv(this, fcxyVar);
            }
        }
        Object objC = alcvVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = alcvVar.c;
        boolean z = false;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarB = this.a.j.b();
            eijuVarB.getClass();
            alcvVar.c = 1;
            objC = fdxs.c(eijuVarB, alcvVar);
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
            alcvVar.c = 2;
            objC = fdxs.c(eijuVarB2, alcvVar);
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
        alcw alcwVar;
        Object obj;
        Object obj2;
        ?? r4;
        if (fcxyVar instanceof alcw) {
            alcwVar = (alcw) fcxyVar;
            int i = alcwVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                alcwVar.e = i - Integer.MIN_VALUE;
            } else {
                alcwVar = new alcw(this, fcxyVar);
            }
        }
        Object objC = alcwVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = alcwVar.e;
        if (i2 == 0) {
            fctl.b(objC);
            aldf aldfVar = this.a;
            obj = (csyj) aldfVar.d.b();
            eiju eijuVarB = aldfVar.i.b();
            eijuVarB.getClass();
            alcwVar.a = obj;
            alcwVar.e = 1;
            objC = fdxs.c(eijuVarB, alcwVar);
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
            obj2 = alcwVar.b;
            Object obj3 = alcwVar.a;
            fctl.b(objC);
            r4 = obj3;
            objC.getClass();
            alcwVar.a = null;
            alcwVar.b = null;
            alcwVar.e = 3;
            Object objB = r4.b((ekgb) obj2, (ajlk) objC, alcwVar);
            return objB != fcylVar ? fcylVar : objB;
        }
        obj = alcwVar.a;
        fctl.b(objC);
        objC.getClass();
        ekgb ekgbVar = (ekgb) objC;
        eiju eijuVarB2 = this.a.j.b();
        eijuVarB2.getClass();
        alcwVar.a = obj;
        alcwVar.b = ekgbVar;
        alcwVar.e = 2;
        Object objC2 = fdxs.c(eijuVarB2, alcwVar);
        if (objC2 != fcylVar) {
            Object obj4 = obj;
            obj2 = ekgbVar;
            objC = objC2;
            r4 = obj4;
            objC.getClass();
            alcwVar.a = null;
            alcwVar.b = null;
            alcwVar.e = 3;
            Object objB2 = r4.b((ekgb) obj2, (ajlk) objC, alcwVar);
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
