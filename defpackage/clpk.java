package defpackage;

import j$.util.concurrent.atomic.DesugarAtomicReference;
import j$.util.function.Function$CC;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import java.util.function.UnaryOperator;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class clpk implements clox {
    private static final ekrg b = ekrg.c("com/google/android/apps/messaging/shared/satelliteapi/session/SatelliteSessionManagerImpl");
    public final bxjn a;
    private final clhq c;
    private final clhc d;
    private final fdjx e;
    private final fdjx f;
    private final feav g;
    private final CopyOnWriteArrayList h;
    private final AtomicReference i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public clpk(clhq clhqVar, clhc clhcVar, fdjx fdjxVar, fdjx fdjxVar2, bxjn bxjnVar) {
        clhcVar.getClass();
        fdjxVar.getClass();
        fdjxVar2.getClass();
        bxjnVar.getClass();
        this.c = clhqVar;
        this.d = clhcVar;
        this.e = fdjxVar;
        this.f = fdjxVar2;
        this.a = bxjnVar;
        this.g = new feaz();
        this.h = new CopyOnWriteArrayList();
        clob clobVar = (clob) clod.a.createBuilder();
        clobVar.getClass();
        cloe.b(cloc.SESSION_STATUS_UNKNOWN, clobVar);
        this.i = new AtomicReference(cloe.a(clobVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.clox
    public final eiju a() {
        return auvw.c(this.e, fcyi.a, fdjz.a, new clpe(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.clox
    public final eiju b() {
        return auvw.c(this.e, fcyi.a, fdjz.a, new clpi(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ac A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:17:0x003e, B:35:0x00a6, B:37:0x00ac, B:38:0x00ae, B:25:0x007d, B:27:0x008d, B:28:0x008f, B:30:0x0093, B:33:0x009a), top: B:50:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v0, types: [feav, int] */
    @Override // defpackage.clox
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) throws Throwable {
        clpd clpdVar;
        feav feavVar;
        final clod clodVar;
        cloc clocVarB;
        clod clodVar2;
        if (fcxyVar instanceof clpd) {
            clpdVar = (clpd) fcxyVar;
            int i = clpdVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                clpdVar.d = i - Integer.MIN_VALUE;
            } else {
                clpdVar = new clpd(this, fcxyVar);
            }
        }
        Object objB = clpdVar.b;
        Object obj = fcyl.a;
        ?? r2 = clpdVar.d;
        try {
            if (r2 == 0) {
                fctl.b(objB);
                ekrw ekrwVarH = b.h();
                ekrwVarH.X(eksq.a, "BugleSatellite");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/satelliteapi/session/SatelliteSessionManagerImpl", "getCurrentSessionStatus", 146, "SatelliteSessionManagerImpl.kt")).q("Retrieving current session status");
                feav feavVar2 = this.g;
                clpdVar.a = feavVar2;
                clpdVar.d = 1;
                if (feavVar2.b(clpdVar) != obj) {
                    feavVar = feavVar2;
                }
                return obj;
            }
            if (r2 != 1) {
                if (r2 != 2) {
                    if (r2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    clodVar2 = (clod) clpdVar.a;
                    fctl.b(objB);
                    clodVar2.getClass();
                    return clodVar2;
                }
                feavVar = (feav) clpdVar.a;
                fctl.b(objB);
                clodVar = ((clnd) objB).d;
                if (clodVar == null) {
                    clodVar = clod.a;
                }
                clodVar.getClass();
                clod clodVar3 = (clod) DesugarAtomicReference.updateAndGet(this.i, new UnaryOperator() { // from class: cloy
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj2) {
                        return clodVar;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                feavVar.d();
                clocVarB = cloc.b(clodVar3.c);
                if (clocVarB == null) {
                    clocVarB = cloc.UNRECOGNIZED;
                }
                clocVarB.getClass();
                clpdVar.a = clodVar3;
                clpdVar.d = 3;
                if (h(clocVarB, clpdVar) != obj) {
                    clodVar2 = clodVar3;
                    clodVar2.getClass();
                    return clodVar2;
                }
                return obj;
            }
            feavVar = (feav) clpdVar.a;
            fctl.b(objB);
            clod clodVar4 = (clod) this.i.get();
            cloc clocVarB2 = cloc.b(clodVar4.c);
            if (clocVarB2 == null) {
                clocVarB2 = cloc.UNRECOGNIZED;
            }
            if (clocVarB2 != cloc.SESSION_STATUS_UNKNOWN) {
                clodVar4.getClass();
                feavVar.d();
                return clodVar4;
            }
            clhc clhcVar = this.d;
            clpdVar.a = feavVar;
            clpdVar.d = 2;
            objB = clhcVar.b(clpdVar);
            if (objB != obj) {
                clodVar = ((clnd) objB).d;
                if (clodVar == null) {
                }
                clodVar.getClass();
                clod clodVar32 = (clod) DesugarAtomicReference.updateAndGet(this.i, new UnaryOperator() { // from class: cloy
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj2) {
                        return clodVar;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                feavVar.d();
                clocVarB = cloc.b(clodVar32.c);
                if (clocVarB == null) {
                }
                clocVarB.getClass();
                clpdVar.a = clodVar32;
                clpdVar.d = 3;
                if (h(clocVarB, clpdVar) != obj) {
                }
            }
            return obj;
        } catch (Throwable th) {
            r2.d();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c5, code lost:
    
        if (h(r11, r0) == r1) goto L45;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.clox
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(final clod clodVar, fcxy fcxyVar) throws Throwable {
        clpj clpjVar;
        feav feavVar;
        if (fcxyVar instanceof clpj) {
            clpjVar = (clpj) fcxyVar;
            int i = clpjVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                clpjVar.c = i - Integer.MIN_VALUE;
            } else {
                clpjVar = new clpj(this, fcxyVar);
            }
        }
        Object obj = clpjVar.a;
        Object obj2 = fcyl.a;
        int i2 = clpjVar.c;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                feavVar = this.g;
                clpjVar.d = clodVar;
                clpjVar.e = (feaz) feavVar;
                clpjVar.c = 1;
                if (feavVar.b(clpjVar) != obj2) {
                }
                return obj2;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj);
                return fctx.a;
            }
            feaz feazVar = clpjVar.e;
            clod clodVar2 = clpjVar.d;
            fctl.b(obj);
            feavVar = feazVar;
            clodVar = clodVar2;
            AtomicReference atomicReference = this.i;
            if (fdbq.f(atomicReference.get(), clodVar)) {
                ekrw ekrwVarH = b.h();
                ekrwVarH.X(eksq.a, "BugleSatellite");
                ekrd ekrdVar = (ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/satelliteapi/session/SatelliteSessionManagerImpl", "updateAndProcessSessionStatusChange", 81, "SatelliteSessionManagerImpl.kt");
                cloc clocVarB = cloc.b(clodVar.c);
                if (clocVarB == null) {
                    clocVarB = cloc.UNRECOGNIZED;
                }
                ekrdVar.t("Current session status already updated to: [%s], ignoring", clocVarB.name());
                return fctx.a;
            }
            ekrw ekrwVarH2 = b.h();
            ekrwVarH2.X(eksq.a, "BugleSatellite");
            ekrd ekrdVar2 = (ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/satelliteapi/session/SatelliteSessionManagerImpl", "updateAndProcessSessionStatusChange", 72, "SatelliteSessionManagerImpl.kt");
            cloc clocVarB2 = cloc.b(((clod) atomicReference.get()).c);
            if (clocVarB2 == null) {
                clocVarB2 = cloc.UNRECOGNIZED;
            }
            String strName = clocVarB2.name();
            cloc clocVarB3 = cloc.b(clodVar.c);
            if (clocVarB3 == null) {
                clocVarB3 = cloc.UNRECOGNIZED;
            }
            ekrdVar2.D("Updating cached satelliteSessionStatus from [%s] to [%s]", strName, clocVarB3.name());
            feavVar.d();
            cloc clocVarB4 = cloc.b(clodVar.c);
            if (clocVarB4 == null) {
                clocVarB4 = cloc.UNRECOGNIZED;
            }
            clocVarB4.getClass();
            clpjVar.d = null;
            clpjVar.e = null;
            clpjVar.c = 2;
        } finally {
            feavVar.d();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.clox
    public final void e(clpl clplVar) {
        this.h.add(clplVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.clox
    public final void f(clpl clplVar) {
        this.h.remove(clplVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004b, code lost:
    
        if (r6.d(r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(fcxy fcxyVar) throws Throwable {
        clpb clpbVar;
        if (fcxyVar instanceof clpb) {
            clpbVar = (clpb) fcxyVar;
            int i = clpbVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                clpbVar.c = i - Integer.MIN_VALUE;
            } else {
                clpbVar = new clpb(this, fcxyVar);
            }
        }
        Object obj = clpbVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = clpbVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            clhq clhqVar = this.c;
            clpbVar.c = 1;
            if (clhqVar.c(clpbVar) != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return fctx.a;
        }
        fctl.b(obj);
        clhq clhqVar2 = this.c;
        clpbVar.c = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0087, code lost:
    
        if (g(r3) == r4) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0092, code lost:
    
        if (i(r3) == r4) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x009f, code lost:
    
        if (r2.d(r3) == r4) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00bf, code lost:
    
        if (defpackage.fctx.a != r4) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e6 A[LOOP:0: B:40:0x00e0->B:42:0x00e6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(cloc clocVar, fcxy fcxyVar) throws Throwable {
        clpf clpfVar;
        Iterator it;
        cloc clocVar2 = clocVar;
        if (fcxyVar instanceof clpf) {
            clpfVar = (clpf) fcxyVar;
            int i = clpfVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                clpfVar.c = i - Integer.MIN_VALUE;
            } else {
                clpfVar = new clpf(this, fcxyVar);
            }
        }
        Object obj = clpfVar.a;
        Object obj2 = fcyl.a;
        int i2 = clpfVar.c;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    clocVar2 = clpfVar.d;
                    fctl.b(obj);
                    clpfVar.d = clocVar2;
                    clpfVar.c = 3;
                    auvw.k(this.f, null, null, new clpc(this, null), 3);
                } else if (i2 != 3 && i2 != 4 && i2 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
            clocVar2 = clpfVar.d;
            fctl.b(obj);
            it = this.h.iterator();
            while (it.hasNext()) {
                ((clpl) it.next()).l(clocVar2);
            }
            return fctx.a;
        }
        fctl.b(obj);
        ekrg ekrgVar = b;
        ekrw ekrwVarH = ekrgVar.h();
        ekrz ekrzVar = eksq.a;
        ekrwVarH.X(ekrzVar, "BugleSatellite");
        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/satelliteapi/session/SatelliteSessionManagerImpl", "onSatelliteSessionChanged", 100, "SatelliteSessionManagerImpl.kt")).t("Processing onSatelliteSessionChanged to [%s]", clocVar2.name());
        switch (clocVar2) {
            case SESSION_STATUS_UNKNOWN:
            case UNRECOGNIZED:
                ekrw ekrwVarJ = ekrgVar.j();
                ekrwVarJ.X(ekrzVar, "BugleSatellite");
                ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/satelliteapi/session/SatelliteSessionManagerImpl", "onSatelliteSessionChanged", 116, "SatelliteSessionManagerImpl.kt")).t("Ignoring unsupported session status: %s", clocVar2.name());
                it = this.h.iterator();
                while (it.hasNext()) {
                }
                return fctx.a;
            case SESSION_STATUS_OFF:
                clpfVar.d = clocVar2;
                clpfVar.c = 2;
                if (g(clpfVar) != obj2) {
                    clpfVar.d = clocVar2;
                    clpfVar.c = 3;
                    auvw.k(this.f, null, null, new clpc(this, null), 3);
                    break;
                }
                return obj2;
            case SESSION_STATUS_DEMO:
                clhq clhqVar = this.c;
                clpfVar.d = clocVar2;
                clpfVar.c = 4;
                break;
            case SESSION_STATUS_NON_EMERGENCY:
            case SESSION_STATUS_NON_STARGATE_SESSION:
                it = this.h.iterator();
                while (it.hasNext()) {
                }
                return fctx.a;
            case SESSION_STATUS_EMERGENCY:
                clpfVar.d = clocVar2;
                clpfVar.c = 5;
                break;
            case SESSION_STATUS_DISABLING:
            case SESSION_STATUS_ENDING_EMERGENCY:
                clpfVar.d = clocVar2;
                clpfVar.c = 1;
                break;
            default:
                throw new fctg();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0050, code lost:
    
        if (r6.c(r0) == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(fcxy fcxyVar) throws Throwable {
        clpg clpgVar;
        if (fcxyVar instanceof clpg) {
            clpgVar = (clpg) fcxyVar;
            int i = clpgVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                clpgVar.c = i - Integer.MIN_VALUE;
            } else {
                clpgVar = new clpg(this, fcxyVar);
            }
        }
        Object obj = clpgVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = clpgVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            clhq clhqVar = this.c;
            clpgVar.c = 1;
            Object objB = clhqVar.b(0, clpgVar);
            if (objB != fcylVar) {
                objB = fctx.a;
            }
            if (objB != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return fctx.a;
        }
        fctl.b(obj);
        clhq clhqVar2 = this.c;
        clpgVar.c = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:42:0x0021 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008f A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:17:0x003e, B:27:0x0089, B:29:0x008f, B:30:0x0091, B:25:0x007d), top: B:42:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [feav] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v8, types: [feav] */
    /* JADX WARN: Type inference failed for: r9v0, types: [clpk] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(fcxy fcxyVar) throws Throwable {
        clph clphVar;
        feav feavVar;
        final clod clodVar;
        cloc clocVarB;
        clod clodVar2;
        if (fcxyVar instanceof clph) {
            clphVar = (clph) fcxyVar;
            int i = clphVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                clphVar.d = i - Integer.MIN_VALUE;
            } else {
                clphVar = new clph(this, fcxyVar);
            }
        }
        Object objB = clphVar.b;
        fcyl fcylVar = fcyl.a;
        ?? r2 = clphVar.d;
        try {
            if (r2 == 0) {
                fctl.b(objB);
                ekrw ekrwVarH = b.h();
                ekrwVarH.X(eksq.a, "BugleSatellite");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/satelliteapi/session/SatelliteSessionManagerImpl", "syncCurrentSessionStatus", 161, "SatelliteSessionManagerImpl.kt")).q("Syncing and updating cached session status from Stargate");
                feav feavVar2 = this.g;
                clphVar.a = feavVar2;
                clphVar.d = 1;
                if (feavVar2.b(clphVar) != fcylVar) {
                    feavVar = feavVar2;
                }
                return fcylVar;
            }
            if (r2 != 1) {
                if (r2 != 2) {
                    if (r2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    clodVar2 = (clod) clphVar.a;
                    fctl.b(objB);
                    clodVar2.getClass();
                    return clodVar2;
                }
                feav feavVar3 = (feav) clphVar.a;
                fctl.b(objB);
                r2 = feavVar3;
                clodVar = ((clnd) objB).d;
                if (clodVar == null) {
                    clodVar = clod.a;
                }
                clodVar.getClass();
                clod clodVar3 = (clod) DesugarAtomicReference.updateAndGet(this.i, new UnaryOperator() { // from class: clpa
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return clodVar;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                r2.d();
                clocVarB = cloc.b(clodVar3.c);
                if (clocVarB == null) {
                    clocVarB = cloc.UNRECOGNIZED;
                }
                clocVarB.getClass();
                clphVar.a = clodVar3;
                clphVar.d = 3;
                if (h(clocVarB, clphVar) != fcylVar) {
                    clodVar2 = clodVar3;
                    clodVar2.getClass();
                    return clodVar2;
                }
                return fcylVar;
            }
            feav feavVar4 = (feav) clphVar.a;
            fctl.b(objB);
            feavVar = feavVar4;
            clhc clhcVar = this.d;
            clphVar.a = feavVar;
            clphVar.d = 2;
            objB = clhcVar.b(clphVar);
            r2 = feavVar;
            if (objB != fcylVar) {
                clodVar = ((clnd) objB).d;
                if (clodVar == null) {
                }
                clodVar.getClass();
                clod clodVar32 = (clod) DesugarAtomicReference.updateAndGet(this.i, new UnaryOperator() { // from class: clpa
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return clodVar;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                r2.d();
                clocVarB = cloc.b(clodVar32.c);
                if (clocVarB == null) {
                }
                clocVarB.getClass();
                clphVar.a = clodVar32;
                clphVar.d = 3;
                if (h(clocVarB, clphVar) != fcylVar) {
                }
            }
            return fcylVar;
        } catch (Throwable th) {
            r2.d();
            throw th;
        }
    }
}
