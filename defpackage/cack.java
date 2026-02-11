package defpackage;

import j$.util.function.Function$CC;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cack implements caar {
    public final cobl a;
    public final fcsu b;
    public final fcsu c;
    private final cogw d;
    private final aurx e;
    private final byeq f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cack(cogw cogwVar, byeq byeqVar, cobl coblVar, fcsu fcsuVar, fcsu fcsuVar2, aurx aurxVar) {
        cogwVar.getClass();
        byeqVar.getClass();
        coblVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        aurxVar.getClass();
        this.d = cogwVar;
        this.f = byeqVar;
        this.a = coblVar;
        this.b = fcsuVar;
        this.c = fcsuVar2;
        this.e = aurxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.caas
    public final /* bridge */ /* synthetic */ int a(Object obj) {
        return ((cang) obj).d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0116, code lost:
    
        if (defpackage.fdxs.c(r7, r0) != r1) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(cach cachVar, cang cangVar, fcxy fcxyVar) throws Throwable {
        cacj cacjVar;
        eiju eijuVarH;
        cach cachVar2;
        cang cangVar2;
        cpmc cpmcVarFr;
        cang cangVar3;
        eiju eijuVar;
        cang cangVar4;
        cpmc cpmcVar;
        cang cangVar5;
        aurx aurxVar;
        if (fcxyVar instanceof cacj) {
            cacjVar = (cacj) fcxyVar;
            int i = cacjVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                cacjVar.e = i - Integer.MIN_VALUE;
            } else {
                cacjVar = new cacj(this, fcxyVar);
            }
        }
        Object objC = cacjVar.c;
        fcyl fcylVar = fcyl.a;
        switch (cacjVar.e) {
            case 0:
                fctl.b(objC);
                eiju eijuVarA = cachVar.fv().a();
                eijuVarA.getClass();
                cacjVar.a = cachVar;
                cacjVar.b = cangVar;
                cacjVar.e = 1;
                if (fdxs.c(eijuVarA, cacjVar) != fcylVar) {
                    eijuVarH = cachVar.fu().h();
                    cacjVar.a = cachVar;
                    cacjVar.b = cangVar;
                    cacjVar.e = 2;
                    if (fdxs.c(eijuVarH, cacjVar) != fcylVar) {
                        cang cangVar6 = cangVar;
                        cachVar2 = cachVar;
                        cangVar2 = cangVar6;
                        cpmcVarFr = cachVar2.fr();
                        eiju eijuVarX = cpmcVarFr.x();
                        eiju eijuVarW = cpmcVarFr.w();
                        cacjVar.a = cangVar2;
                        cacjVar.b = cpmcVarFr;
                        cacjVar.f = eijuVarW;
                        cacjVar.e = 3;
                        objC = fdxs.c(eijuVarX, cacjVar);
                        if (objC != fcylVar) {
                            cangVar3 = cangVar2;
                            eijuVar = eijuVarW;
                            if (!((Boolean) objC).booleanValue()) {
                                cangVar4 = cangVar3;
                                int i2 = cangVar4.h;
                                boolean z = cangVar4.g;
                                int i3 = cangVar4.d;
                                canf canfVar = (canf) cang.b.createBuilder();
                                canfVar.getClass();
                                calw.c(i3, canfVar);
                                calw.i(cank.BACKUP_KEY, canfVar);
                                calw.e(z, canfVar);
                                calw.d(i2, canfVar);
                                cogw cogwVar = this.d;
                                evvp evvpVarC = evxc.c(cogwVar.f().toEpochMilli());
                                evvpVarC.getClass();
                                calw.h(evvpVarC, canfVar);
                                evvp evvpVarC2 = evxc.c(cogwVar.f().toEpochMilli());
                                evvpVarC2.getClass();
                                calw.g(evvpVarC2, canfVar);
                                calw.b(canfVar);
                                calw.k(cank.ENCRYPTION_KEYS, canfVar);
                                calw.b(canfVar);
                                calw.k(cank.PARTICIPANTS, canfVar);
                                calw.b(canfVar);
                                calw.k(cank.CONVERSATIONS, canfVar);
                                calw.b(canfVar);
                                calw.k(cank.MESSAGES, canfVar);
                                byeq byeqVar = this.f;
                                final cang cangVarA = calw.a(canfVar);
                                Object objC2 = byeqVar.a.c("TurnOnBnrProcessor#enqueueRestoreWorkUsingPwq", new ejxr() { // from class: caci
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.ejxr
                                    public final Object get() {
                                        cack cackVar = this.a;
                                        cackVar.a.h();
                                        boolean zBooleanValue = ((Boolean) ((cczi) cpyl.M.get()).e()).booleanValue();
                                        cang cangVar7 = cangVarA;
                                        if (!zBooleanValue) {
                                            return calx.a(cangVar7);
                                        }
                                        canf canfVar2 = (canf) cangVar7.toBuilder();
                                        canfVar2.getClass();
                                        calw.j(true, canfVar2);
                                        return calv.a(calw.a(canfVar2));
                                    }
                                });
                                objC2.getClass();
                                return cbcw.j(ekgb.r((cbcu) objC2));
                            }
                            eijuVar.getClass();
                            cacjVar.a = cangVar3;
                            cacjVar.b = cpmcVarFr;
                            cacjVar.f = null;
                            cacjVar.e = 4;
                            objC = fdxs.c(eijuVar, cacjVar);
                            if (objC != fcylVar) {
                                cpmcVar = cpmcVarFr;
                                cangVar5 = cangVar3;
                                if (!((Boolean) objC).booleanValue()) {
                                    aurx aurxVar2 = this.e;
                                    eiju eijuVarL = cpmcVar.l();
                                    cacjVar.a = cangVar5;
                                    cacjVar.b = aurxVar2;
                                    cacjVar.e = 5;
                                    Object objC3 = fdxs.c(eijuVarL, cacjVar);
                                    if (objC3 != fcylVar) {
                                        objC = objC3;
                                        aurxVar = aurxVar2;
                                        final evvp evvpVar = (evvp) objC;
                                        eiju eijuVarB = aurxVar.B(new Function() { // from class: aumz
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            /* renamed from: andThen */
                                            public final /* synthetic */ Function mo536andThen(Function function) {
                                                return Function$CC.$default$andThen(this, function);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            public final Object apply(Object obj) {
                                                aumg aumgVar = (aumg) obj;
                                                cqce cqceVar = aurx.a;
                                                aumgVar.copyOnWrite();
                                                aumq aumqVar = (aumq) aumgVar.instance;
                                                aumq aumqVar2 = aumq.a;
                                                evvp evvpVar2 = evvpVar;
                                                evvpVar2.getClass();
                                                aumqVar.N = evvpVar2;
                                                aumqVar.c |= 256;
                                                return aumgVar;
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ Function compose(Function function) {
                                                return Function$CC.$default$compose(this, function);
                                            }
                                        });
                                        cacjVar.a = cangVar5;
                                        cacjVar.b = null;
                                        cacjVar.e = 6;
                                        break;
                                    }
                                }
                                cangVar4 = cangVar5;
                                int i22 = cangVar4.h;
                                boolean z2 = cangVar4.g;
                                int i32 = cangVar4.d;
                                canf canfVar2 = (canf) cang.b.createBuilder();
                                canfVar2.getClass();
                                calw.c(i32, canfVar2);
                                calw.i(cank.BACKUP_KEY, canfVar2);
                                calw.e(z2, canfVar2);
                                calw.d(i22, canfVar2);
                                cogw cogwVar2 = this.d;
                                evvp evvpVarC3 = evxc.c(cogwVar2.f().toEpochMilli());
                                evvpVarC3.getClass();
                                calw.h(evvpVarC3, canfVar2);
                                evvp evvpVarC22 = evxc.c(cogwVar2.f().toEpochMilli());
                                evvpVarC22.getClass();
                                calw.g(evvpVarC22, canfVar2);
                                calw.b(canfVar2);
                                calw.k(cank.ENCRYPTION_KEYS, canfVar2);
                                calw.b(canfVar2);
                                calw.k(cank.PARTICIPANTS, canfVar2);
                                calw.b(canfVar2);
                                calw.k(cank.CONVERSATIONS, canfVar2);
                                calw.b(canfVar2);
                                calw.k(cank.MESSAGES, canfVar2);
                                byeq byeqVar2 = this.f;
                                final cang cangVarA2 = calw.a(canfVar2);
                                Object objC22 = byeqVar2.a.c("TurnOnBnrProcessor#enqueueRestoreWorkUsingPwq", new ejxr() { // from class: caci
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.ejxr
                                    public final Object get() {
                                        cack cackVar = this.a;
                                        cackVar.a.h();
                                        boolean zBooleanValue = ((Boolean) ((cczi) cpyl.M.get()).e()).booleanValue();
                                        cang cangVar7 = cangVarA2;
                                        if (!zBooleanValue) {
                                            return calx.a(cangVar7);
                                        }
                                        canf canfVar22 = (canf) cangVar7.toBuilder();
                                        canfVar22.getClass();
                                        calw.j(true, canfVar22);
                                        return calv.a(calw.a(canfVar22));
                                    }
                                });
                                objC22.getClass();
                                return cbcw.j(ekgb.r((cbcu) objC22));
                            }
                        }
                    }
                }
                return fcylVar;
            case 1:
                cangVar = (cang) cacjVar.b;
                cachVar = (cach) cacjVar.a;
                fctl.b(objC);
                eijuVarH = cachVar.fu().h();
                cacjVar.a = cachVar;
                cacjVar.b = cangVar;
                cacjVar.e = 2;
                if (fdxs.c(eijuVarH, cacjVar) != fcylVar) {
                }
                return fcylVar;
            case 2:
                cangVar2 = (cang) cacjVar.b;
                cachVar2 = (cach) cacjVar.a;
                fctl.b(objC);
                cpmcVarFr = cachVar2.fr();
                eiju eijuVarX2 = cpmcVarFr.x();
                eiju eijuVarW2 = cpmcVarFr.w();
                cacjVar.a = cangVar2;
                cacjVar.b = cpmcVarFr;
                cacjVar.f = eijuVarW2;
                cacjVar.e = 3;
                objC = fdxs.c(eijuVarX2, cacjVar);
                if (objC != fcylVar) {
                }
                return fcylVar;
            case 3:
                eijuVar = cacjVar.f;
                cpmcVarFr = (cpmc) cacjVar.b;
                cangVar3 = (cang) cacjVar.a;
                fctl.b(objC);
                if (!((Boolean) objC).booleanValue()) {
                }
                break;
            case 4:
                cpmcVar = (cpmc) cacjVar.b;
                cangVar5 = (cang) cacjVar.a;
                fctl.b(objC);
                if (!((Boolean) objC).booleanValue()) {
                }
                cangVar4 = cangVar5;
                int i222 = cangVar4.h;
                boolean z22 = cangVar4.g;
                int i322 = cangVar4.d;
                canf canfVar22 = (canf) cang.b.createBuilder();
                canfVar22.getClass();
                calw.c(i322, canfVar22);
                calw.i(cank.BACKUP_KEY, canfVar22);
                calw.e(z22, canfVar22);
                calw.d(i222, canfVar22);
                cogw cogwVar22 = this.d;
                evvp evvpVarC32 = evxc.c(cogwVar22.f().toEpochMilli());
                evvpVarC32.getClass();
                calw.h(evvpVarC32, canfVar22);
                evvp evvpVarC222 = evxc.c(cogwVar22.f().toEpochMilli());
                evvpVarC222.getClass();
                calw.g(evvpVarC222, canfVar22);
                calw.b(canfVar22);
                calw.k(cank.ENCRYPTION_KEYS, canfVar22);
                calw.b(canfVar22);
                calw.k(cank.PARTICIPANTS, canfVar22);
                calw.b(canfVar22);
                calw.k(cank.CONVERSATIONS, canfVar22);
                calw.b(canfVar22);
                calw.k(cank.MESSAGES, canfVar22);
                byeq byeqVar22 = this.f;
                final cang cangVarA22 = calw.a(canfVar22);
                Object objC222 = byeqVar22.a.c("TurnOnBnrProcessor#enqueueRestoreWorkUsingPwq", new ejxr() { // from class: caci
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        cack cackVar = this.a;
                        cackVar.a.h();
                        boolean zBooleanValue = ((Boolean) ((cczi) cpyl.M.get()).e()).booleanValue();
                        cang cangVar7 = cangVarA22;
                        if (!zBooleanValue) {
                            return calx.a(cangVar7);
                        }
                        canf canfVar222 = (canf) cangVar7.toBuilder();
                        canfVar222.getClass();
                        calw.j(true, canfVar222);
                        return calv.a(calw.a(canfVar222));
                    }
                });
                objC222.getClass();
                return cbcw.j(ekgb.r((cbcu) objC222));
            case 5:
                aurxVar = (aurx) cacjVar.b;
                cangVar5 = (cang) cacjVar.a;
                fctl.b(objC);
                final evvp evvpVar2 = (evvp) objC;
                eiju eijuVarB2 = aurxVar.B(new Function() { // from class: aumz
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        aumg aumgVar = (aumg) obj;
                        cqce cqceVar = aurx.a;
                        aumgVar.copyOnWrite();
                        aumq aumqVar = (aumq) aumgVar.instance;
                        aumq aumqVar2 = aumq.a;
                        evvp evvpVar22 = evvpVar2;
                        evvpVar22.getClass();
                        aumqVar.N = evvpVar22;
                        aumqVar.c |= 256;
                        return aumgVar;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                cacjVar.a = cangVar5;
                cacjVar.b = null;
                cacjVar.e = 6;
                break;
            case 6:
                cangVar4 = (cang) cacjVar.a;
                fctl.b(objC);
                int i2222 = cangVar4.h;
                boolean z222 = cangVar4.g;
                int i3222 = cangVar4.d;
                canf canfVar222 = (canf) cang.b.createBuilder();
                canfVar222.getClass();
                calw.c(i3222, canfVar222);
                calw.i(cank.BACKUP_KEY, canfVar222);
                calw.e(z222, canfVar222);
                calw.d(i2222, canfVar222);
                cogw cogwVar222 = this.d;
                evvp evvpVarC322 = evxc.c(cogwVar222.f().toEpochMilli());
                evvpVarC322.getClass();
                calw.h(evvpVarC322, canfVar222);
                evvp evvpVarC2222 = evxc.c(cogwVar222.f().toEpochMilli());
                evvpVarC2222.getClass();
                calw.g(evvpVarC2222, canfVar222);
                calw.b(canfVar222);
                calw.k(cank.ENCRYPTION_KEYS, canfVar222);
                calw.b(canfVar222);
                calw.k(cank.PARTICIPANTS, canfVar222);
                calw.b(canfVar222);
                calw.k(cank.CONVERSATIONS, canfVar222);
                calw.b(canfVar222);
                calw.k(cank.MESSAGES, canfVar222);
                byeq byeqVar222 = this.f;
                final cang cangVarA222 = calw.a(canfVar222);
                Object objC2222 = byeqVar222.a.c("TurnOnBnrProcessor#enqueueRestoreWorkUsingPwq", new ejxr() { // from class: caci
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        cack cackVar = this.a;
                        cackVar.a.h();
                        boolean zBooleanValue = ((Boolean) ((cczi) cpyl.M.get()).e()).booleanValue();
                        cang cangVar7 = cangVarA222;
                        if (!zBooleanValue) {
                            return calx.a(cangVar7);
                        }
                        canf canfVar2222 = (canf) cangVar7.toBuilder();
                        canfVar2222.getClass();
                        calw.j(true, canfVar2222);
                        return calv.a(calw.a(canfVar2222));
                    }
                });
                objC2222.getClass();
                return cbcw.j(ekgb.r((cbcu) objC2222));
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.caar
    public final /* bridge */ /* synthetic */ Object d(Object obj, cayy cayyVar, Object obj2, fcxy fcxyVar) {
        return b((cach) obj, (cang) obj2, fcxyVar);
    }
}
