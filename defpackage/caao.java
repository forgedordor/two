package defpackage;

import android.app.Notification;
import android.content.Context;
import j$.util.Optional;
import java.util.concurrent.CancellationException;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class caao extends cayv {
    public static final cczi a = cdag.j(cdag.b, "default_cms_work_handler_attempt_limit", 10);
    public static final cczi b = cdag.k(cdag.b, "default_cms_work_handler_retry_delay_millis", 10000);
    public final axlf c;
    public final caas d;
    public final apqc e;
    public final cden f;
    private final Context g;
    private final pzj h;
    private final fdjx i;
    private final caap j;
    private final Class k;
    private final Class l;
    private final evuo m;
    private final pza n;
    private final int o;
    private final long p;
    private final caze q;
    private final Optional r;
    private final Notification s;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public caao(Context context, pzj pzjVar, fdjx fdjxVar, caap caapVar, Class cls, axlf axlfVar, caas caasVar, Class cls2, evuo evuoVar, pza pzaVar, apqc apqcVar, int i, long j, caze cazeVar, Optional optional, Notification notification, cden cdenVar) {
        pzjVar.getClass();
        pzaVar.getClass();
        cazeVar.getClass();
        this.g = context;
        this.h = pzjVar;
        this.i = fdjxVar;
        this.j = caapVar;
        this.k = cls;
        this.c = axlfVar;
        this.d = caasVar;
        this.l = cls2;
        this.m = evuoVar;
        this.n = pzaVar;
        this.e = apqcVar;
        this.o = i;
        this.p = j;
        this.q = cazeVar;
        this.r = optional;
        this.s = notification;
        this.f = cdenVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv, defpackage.cazg
    public final caya a() {
        caxz caxzVarL = caya.l();
        caxzVarL.c(this.o);
        caxzVarL.f(this.n);
        caxzVarL.g(this.p);
        caxk caxkVar = (caxk) caxzVarL;
        caxkVar.a = this.h;
        caxzVarL.b(this.q);
        caxkVar.e = this.r;
        caxkVar.b = this.s;
        caxzVarL.e(true);
        return caxzVarL.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final eieu b() {
        return eiiy.a("CmsSingleItemWorkHandler");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final evuo d() {
        return this.m;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv
    protected final eiju j(cayy cayyVar, evuh evuhVar) {
        evuhVar.getClass();
        return auvw.c(this.i, fcyi.a, fdjz.a, new caal(this, evuhVar, cayyVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0047, code lost:
    
        if (r9 != r1) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005c, code lost:
    
        if (r9 != r1) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(cayy cayyVar, Object obj, evuh evuhVar, fcxy fcxyVar) throws Throwable {
        caaj caajVar;
        if (fcxyVar instanceof caaj) {
            caajVar = (caaj) fcxyVar;
            int i = caajVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                caajVar.c = i - Integer.MIN_VALUE;
            } else {
                caajVar = new caaj(this, fcxyVar);
            }
        }
        Object objC = caajVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = caajVar.c;
        if (i2 != 0) {
            if (i2 == 1) {
                fctl.b(objC);
                return (cbcw) objC;
            }
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            objC.getClass();
            return (cbcw) objC;
        }
        fctl.b(objC);
        caas caasVar = this.d;
        if (caasVar instanceof caar) {
            caajVar.c = 1;
            objC = ((caar) caasVar).d(obj, cayyVar, evuhVar, caajVar);
        } else {
            if (!(caasVar instanceof caaq)) {
                throw new fctg();
            }
            eiju eijuVarC = ((caaq) caasVar).c(cayyVar, obj, evuhVar);
            caajVar.c = 2;
            objC = fdxs.c(eijuVarC, caajVar);
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(efwo efwoVar, evuh evuhVar, cayy cayyVar, Exception exc, fcxy fcxyVar) {
        caak caakVar;
        Object obj;
        if (fcxyVar instanceof caak) {
            caakVar = (caak) fcxyVar;
            int i = caakVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                caakVar.d = i - Integer.MIN_VALUE;
            } else {
                caakVar = new caak(this, fcxyVar);
            }
        }
        caak caakVar2 = caakVar;
        Object obj2 = caakVar2.b;
        fcyl fcylVar = fcyl.a;
        int i2 = caakVar2.d;
        if (i2 == 0) {
            fctl.b(obj2);
            caap caapVar = this.j;
            cqbd cqbdVarE = cayv.E.e();
            cqbdVarE.I("Queue hit a permanent failure. Calling the ErrorHandler.");
            caas caasVar = this.d;
            cqbdVarE.A("processor", caasVar.getClass().getCanonicalName());
            cqbdVarE.A("errorHandler", caapVar.getClass().getCanonicalName());
            cqbdVarE.r();
            Object objA = ehlh.a(this.g, this.k, efwoVar);
            objA.getClass();
            caakVar2.a = exc;
            caakVar2.d = 1;
            if (caapVar.a(objA, evuhVar, cayyVar, caasVar, exc, caakVar2) == fcylVar) {
                return fcylVar;
            }
            obj = exc;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = caakVar2.a;
            fctl.b(obj2);
        }
        return cbcw.l((Exception) obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r3v2, resolved type: java.lang.Object */
    /* JADX WARN: Can't wrap try/catch for region: R(11:0|2|(2:4|(1:6)(1:7))(0)|8|(2:64|(1:(1:(3:13|58|59)(2:14|15))(6:16|17|18|62|45|46))(3:19|20|21))(5:25|65|26|(1:29)|57)|61|30|(2:32|(1:34)(2:35|(2:37|(1:39))(4:41|42|(4:44|62|45|46)|57)))|40|(0)|57) */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00cd, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ce, code lost:
    
        r9 = r6;
        r5 = r3;
        r6 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00dd, code lost:
    
        r10 = defpackage.eicg.a(defpackage.fdmk.a);
        r0 = new defpackage.caam(null, r12, r3, (defpackage.efwo) r11, r5, r6);
        r9.a = null;
        r9.b = null;
        r9.c = null;
        r9.f = 3;
        r0 = defpackage.fdin.a(r10, r0, r9);
        r0 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00f9, code lost:
    
        if (r0 == r7) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00ff, code lost:
    
        throw r3;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0054: MOVE (r5 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]) (LINE:85), block:B:23:0x0054 */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0055: MOVE (r11 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]) (LINE:86), block:B:23:0x0054 */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(efwo efwoVar, cayy cayyVar, evuh evuhVar, fcxy fcxyVar) {
        caan caanVar;
        evuh evuhVar2;
        evuh evuhVar3;
        Object obj;
        Object obj2;
        caan caanVar2;
        cayy cayyVar2;
        evuh evuhVar4;
        cayy cayyVar3;
        Exception exc;
        cayy cayyVar4;
        evuh evuhVar5;
        Object obj3;
        Object obj4;
        Object objL;
        if (fcxyVar instanceof caan) {
            caanVar = (caan) fcxyVar;
            int i = caanVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                caanVar.f = i - Integer.MIN_VALUE;
            } else {
                caanVar = new caan(this, fcxyVar);
            }
        }
        caan caanVar3 = caanVar;
        Object obj5 = caanVar3.d;
        Object obj6 = fcyl.a;
        int i2 = caanVar3.f;
        if (i2 == 0) {
            fctl.b(obj5);
            try {
                Object objA = ehlh.a(this.g, this.l, efwoVar);
                caanVar3.a = efwoVar;
                caanVar3.b = cayyVar;
                caanVar3.c = evuhVar;
                caanVar3.f = 1;
                Object objK = k(cayyVar, objA, evuhVar, caanVar3);
                if (objK != obj6) {
                    obj2 = efwoVar;
                    cayyVar2 = cayyVar;
                    evuhVar4 = evuhVar;
                    obj4 = objK;
                }
            } catch (Exception e) {
                e = e;
                caanVar2 = caanVar3;
                obj2 = efwoVar;
                cayyVar3 = cayyVar;
                evuhVar3 = evuhVar;
                exc = e;
                if (exc instanceof CancellationException) {
                }
            }
            return obj6;
        }
        try {
        } catch (Exception e2) {
            e = e2;
            evuhVar3 = evuhVar2;
            obj2 = obj;
            caanVar2 = caanVar3;
            cayyVar3 = cayyVar4;
            exc = e;
            if (exc instanceof CancellationException) {
            }
        }
        if (i2 == 1) {
            Object obj7 = caanVar3.c;
            Object obj8 = caanVar3.b;
            Object obj9 = caanVar3.a;
            fctl.b(obj5);
            obj2 = obj9;
            cayyVar2 = obj8;
            evuhVar4 = obj7;
            obj4 = obj5;
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj5);
                Object obj10 = obj5;
                return (cbcw) obj10;
            }
            Object obj11 = caanVar3.c;
            Object obj12 = caanVar3.b;
            Object obj13 = caanVar3.a;
            fctl.b(obj5);
            obj2 = obj13;
            caanVar2 = caanVar3;
            obj3 = obj5;
            evuhVar5 = obj11;
            cayyVar4 = obj12;
            try {
                return (cbcw) obj3;
            } catch (Exception e3) {
                e = e3;
                evuhVar3 = evuhVar5;
                cayyVar3 = cayyVar4;
                exc = e;
                if (exc instanceof CancellationException) {
                }
            }
        }
        cbcw cbcwVar = (cbcw) obj4;
        caanVar3.a = obj2;
        caanVar3.b = cayyVar2;
        caanVar3.c = evuhVar4;
        caanVar3.f = 2;
        boolean zE = cbcwVar.e();
        Object objL2 = cbcwVar;
        if (!zE) {
            if (cbcwVar.g()) {
                objL2 = cbcwVar;
            } else {
                if (!cbcwVar.f()) {
                    caanVar2 = caanVar3;
                    objL = l((efwo) obj2, evuhVar4, cayyVar2, cbcwVar.d(), caanVar3);
                    if (objL != obj6) {
                        evuhVar5 = evuhVar4;
                        cayyVar4 = cayyVar2;
                        obj3 = objL;
                        return (cbcw) obj3;
                    }
                    return obj6;
                }
                objL2 = cbcwVar;
                if (((caxm) cayyVar2.a()).c + 1 >= ((caxl) a()).d) {
                    objL2 = l((efwo) obj2, evuhVar4, cayyVar2, cbcwVar.d(), caanVar3);
                }
            }
        }
        caanVar2 = caanVar3;
        objL = objL2;
        if (objL != obj6) {
        }
        return obj6;
    }
}
