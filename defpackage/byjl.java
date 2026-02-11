package defpackage;

import androidx.car.app.model.Alert;
import io.grpc.Status;
import j$.time.Duration;
import j$.util.Collection;
import j$.util.Objects;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Stream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.logging.Level;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class byjl {
    private static final ekrg b = ekrg.c("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsBackupSingleItemProcessor");
    public final fdjx a;
    private final aukz c;
    private final cogw d;
    private final byik e;
    private final bykf f;
    private final cpup g;
    private final cden h;
    private final apqc i;
    private final byiv j;
    private final cazc k;
    private final String l;
    private final int m;
    private final bypt n;
    private final emcd o;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public byjl(Map map, aukz aukzVar, cogw cogwVar, byik byikVar, bykf bykfVar, cpup cpupVar, cden cdenVar, fdjx fdjxVar, apqc apqcVar, byiv byivVar, cazc cazcVar, String str, int i) {
        this.c = aukzVar;
        this.d = cogwVar;
        this.e = byikVar;
        this.f = bykfVar;
        this.g = cpupVar;
        this.h = cdenVar;
        this.a = fdjxVar;
        this.i = apqcVar;
        this.j = byivVar;
        this.k = cazcVar;
        this.l = str;
        this.m = i;
        bypt byptVar = (bypt) map.get(Integer.valueOf(byivVar.d));
        if (byptVar == null) {
            throw new IllegalArgumentException("No handler registered for table type " + byivVar + ".tableType");
        }
        this.n = byptVar;
        emcd emcdVarA = aukk.a(byivVar.d, byivVar.f);
        emcdVarA.getClass();
        this.o = emcdVarA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static /* synthetic */ cbcw g(byjl byjlVar) {
        return byjlVar.h(fcvo.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final cbcw h(List list) {
        ekrd ekrdVarA = b.a(Level.FINE);
        ekrdVarA.X(eksq.a, "BugleCms");
        ((ekrd) ekrdVarA.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsBackupSingleItemProcessor", "reEnqueueResult", 247, "CmsBackupSingleItemProcessor.kt")).B("%s Re-enqueuing work at attempt threshold: pwqAttemptCount=%d.", k(), this.m);
        cazc cazcVar = this.k;
        byiv byivVar = this.j;
        int i = byivVar.h;
        int i2 = ((caxm) cazcVar).c + i;
        evvp evvpVarC = evxc.c(this.d.f().toEpochMilli());
        ArrayList arrayList = new ArrayList(fcva.p(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            byiu byiuVar = (byiu) ((byiv) it.next()).toBuilder();
            byiuVar.copyOnWrite();
            byiv byivVar2 = (byiv) byiuVar.instance;
            evvpVarC.getClass();
            byivVar2.i = evvpVarC;
            byivVar2.b |= 64;
            arrayList.add((byiv) byiuVar.build());
        }
        ArrayList arrayList2 = new ArrayList(fcva.p(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(this.f.b((byiv) it2.next(), Duration.ZERO));
        }
        int i3 = i2 + 1;
        if (i3 < i) {
            i3 = Alert.DURATION_SHOW_INDEFINITELY;
        }
        byiu byiuVar2 = (byiu) byivVar.toBuilder();
        byiuVar2.copyOnWrite();
        byiv byivVar3 = (byiv) byiuVar2.instance;
        byivVar3.b |= 32;
        byivVar3.h = i3;
        evsn evsnVarBuild = byiuVar2.build();
        evsnVarBuild.getClass();
        return cbcw.j(ekfv.a(fcva.ah(arrayList2, fcva.b(this.f.b((byiv) evsnVarBuild, byjd.a(i3, byivVar.d))))));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final cbcw i() {
        if (((caxm) this.k).c >= ((Number) byil.a.e()).intValue()) {
            return g(this);
        }
        ekrd ekrdVarA = b.a(Level.FINE);
        ekrdVarA.X(eksq.a, "BugleCms");
        ((ekrd) ekrdVarA.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsBackupSingleItemProcessor", "retryResult", 236, "CmsBackupSingleItemProcessor.kt")).t("%s Returning pwq retry result.", k());
        return cbcw.m();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Object j(Throwable th, fcxy fcxyVar) {
        ekrd ekrdVarA = b.a(Level.WARNING);
        ekrdVarA.X(eksq.a, "BugleCms");
        ((ekrd) ekrdVarA.g(th).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsBackupSingleItemProcessor", "abandonWorkToDeadLetterQueue", 315, "CmsBackupSingleItemProcessor.kt")).t("%s Abandoning repeatedly failing work to DLQ.", k());
        byik byikVar = this.e;
        byiv byivVar = this.j;
        Object objC = fdxs.c(byikVar.a(byivVar, th, byivVar.g, this.m), fcxyVar);
        return objC == fcyl.a ? objC : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final String k() {
        byiv byivVar = this.j;
        return "className=CmsBackupSingleItemProcessor, tableType=" + byivVar.d + ", itemId=" + byivVar.e + ", flags=" + byivVar.f + ", queue=" + ((caxm) this.k).b + ", accountId=" + byivVar.c + ", priorAttempts=" + byivVar.h + ", triggerName=" + byivVar.j + ".";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean l(Throwable th) {
        byiv byivVar = this.j;
        int i = byivVar.d;
        if (i == 7) {
            return false;
        }
        return this.m >= (cpzi.b(Status.c(th)) ? ((Integer) cpyl.c.e()).intValue() : ((Integer) cpyl.d.e()).intValue()) + (byik.d(byivVar.f, i) == bmqz.BACKUP_DELETE ? ((Integer) byil.b.e()).intValue() : 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(byqq byqqVar, fcxy fcxyVar) throws Throwable {
        byje byjeVar;
        if (fcxyVar instanceof byje) {
            byjeVar = (byje) fcxyVar;
            int i = byjeVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                byjeVar.c = i - Integer.MIN_VALUE;
            } else {
                byjeVar = new byje(this, fcxyVar);
            }
        }
        Object obj = byjeVar.a;
        Object obj2 = fcyl.a;
        int i2 = byjeVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            Throwable th = byqqVar.a;
            byjeVar.c = 1;
            if (j(th, byjeVar) == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
        }
        return cbcw.k();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0047, code lost:
    
        if (j(r6, r0) == r1) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(byqr byqrVar, fcxy fcxyVar) throws Throwable {
        byjf byjfVar;
        if (fcxyVar instanceof byjf) {
            byjfVar = (byjf) fcxyVar;
            int i = byjfVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                byjfVar.c = i - Integer.MIN_VALUE;
            } else {
                byjfVar = new byjf(this, fcxyVar);
            }
        }
        Object obj = byjfVar.a;
        Object obj2 = fcyl.a;
        int i2 = byjfVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            Throwable th = byqrVar.a;
            if (l(th)) {
                byjfVar.c = 1;
            } else {
                if (!(th instanceof cpyx)) {
                    return th instanceof bzzu ? g(this) : i();
                }
                byjfVar.c = 2;
                Object objE = e((cpyx) th, byjfVar);
                if (objE != obj2) {
                    return objE;
                }
            }
            return obj2;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return obj;
        }
        fctl.b(obj);
        return cbcw.k();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0069, code lost:
    
        if (j(r6, r0) == r1) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(byqu byquVar, fcxy fcxyVar) throws Throwable {
        byjg byjgVar;
        if (fcxyVar instanceof byjg) {
            byjgVar = (byjg) fcxyVar;
            int i = byjgVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                byjgVar.c = i - Integer.MIN_VALUE;
            } else {
                byjgVar = new byjg(this, fcxyVar);
            }
        }
        Object objC = byjgVar.a;
        Object obj = fcyl.a;
        int i2 = byjgVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarA = this.g.a(1);
            byjgVar.d = byquVar;
            byjgVar.c = 1;
            objC = fdxs.c(eijuVarA, byjgVar);
            if (objC != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            return cbcw.k();
        }
        byquVar = byjgVar.d;
        fctl.b(objC);
        if (((Boolean) objC).booleanValue()) {
            return cbcw.i();
        }
        Throwable th = byquVar.a;
        if (!l(th)) {
            return i();
        }
        byjgVar.d = null;
        byjgVar.c = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(Exception exc, fcxy fcxyVar) throws Throwable {
        byjh byjhVar;
        if (fcxyVar instanceof byjh) {
            byjhVar = (byjh) fcxyVar;
            int i = byjhVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                byjhVar.c = i - Integer.MIN_VALUE;
            } else {
                byjhVar = new byjh(this, fcxyVar);
            }
        }
        Object obj = byjhVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = byjhVar.c;
        try {
        } catch (Exception e) {
            ekrd ekrdVarA = b.a(Level.WARNING);
            ekrdVarA.X(eksq.a, "BugleCms");
            ((ekrd) ekrdVarA.g(e).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsBackupSingleItemProcessor", "buildUnexpectedExceptionResult", 130, "CmsBackupSingleItemProcessor.kt")).t("%s Exception while trying to log previous exception.", k());
        }
        if (i2 == 0) {
            fctl.b(obj);
            ekrd ekrdVarA2 = b.a(Level.WARNING);
            ekrdVarA2.X(eksq.a, "BugleCms");
            ((ekrd) ekrdVarA2.g(exc).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsBackupSingleItemProcessor", "buildUnexpectedExceptionResult", 106, "CmsBackupSingleItemProcessor.kt")).t("%s Unexpected failure while handling process result.", k());
            if (this.m == 1) {
                this.c.g(this.o, this.j.g, 1, exc);
                if (this.i.a()) {
                    cpri.c("Unexpected failure while handling process result", exc);
                } else {
                    eiju eijuVarB = this.h.b(exc);
                    byjhVar.c = 1;
                    if (fdxs.c(eijuVarB, byjhVar) == fcylVar) {
                        return fcylVar;
                    }
                }
            }
            return i();
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(obj);
        return i();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v3, resolved type: E */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0109, code lost:
    
        if (r11 == r1) goto L33;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(cpyx cpyxVar, fcxy fcxyVar) throws Throwable {
        byji byjiVar;
        final ekgb ekgbVarA;
        Object objC;
        if (fcxyVar instanceof byji) {
            byjiVar = (byji) fcxyVar;
            int i = byjiVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                byjiVar.c = i - Integer.MIN_VALUE;
            } else {
                byjiVar = new byji(this, fcxyVar);
            }
        }
        Object obj = byjiVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = byjiVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            ekgbVarA = bykk.a(this.j, cpyxVar.a);
            byik byikVar = this.e;
            ekha ekhaVar = new ekha();
            ekqh it = ekgbVarA.iterator();
            while (it.hasNext()) {
                byiv byivVar = (byiv) it.next();
                ekhaVar.l(Integer.valueOf(byivVar.d), byivVar.e);
            }
            final ekhe ekheVarF = ekhaVar.f();
            bmqr bmqrVarA = bmqy.a();
            bmqrVarA.A("+filterCmsBackupDependenciesInDeadLetterQueue");
            bmqrVarA.c(new Function() { // from class: byhu
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    bmqx bmqxVar = (bmqx) obj2;
                    bmqxVar.b(bmqz.BACKUP_CREATE, bmqz.INITIAL_BACKUP_CREATE, bmqz.INCREMENTAL_BACKUP_CREATE);
                    final ekhe ekheVar = ekheVarF;
                    bmqxVar.aq((bmqx[]) Collection.EL.stream(ekheVar.x()).map(new Function() { // from class: byii
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj3) {
                            Integer num = (Integer) obj3;
                            String[] strArr = bmqy.a;
                            bmqx bmqxVar2 = new bmqx();
                            bmqxVar2.c(num.intValue());
                            ekfn ekfnVarC = ekheVar.c(num);
                            int iIntValue = bmqy.c().intValue();
                            if (iIntValue < 57090) {
                                dqru.x("bugle_id", iIntValue);
                            }
                            bmqxVar2.ap(new dqpm("cms_dead_letter_queue.bugle_id", 3, bmqx.as(ekfnVarC), false));
                            return bmqxVar2;
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    }).toArray(new IntFunction() { // from class: byij
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.IntFunction
                        public final Object apply(int i3) {
                            return new bmqx[i3];
                        }
                    }));
                    return bmqxVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            eiju eijuVarH = bmqrVarA.b().x().h(new ejvr() { // from class: byhv
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj2) {
                    final ekgb ekgbVar = (ekgb) obj2;
                    Stream streamFilter = Collection.EL.stream(ekgbVarA).filter(new Predicate() { // from class: byhw
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Predicate and(Predicate predicate) {
                            return Predicate$CC.$default$and(this, predicate);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Predicate
                        /* renamed from: negate */
                        public final /* synthetic */ Predicate mo538negate() {
                            return Predicate$CC.$default$negate(this);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Predicate or(Predicate predicate) {
                            return Predicate$CC.$default$or(this, predicate);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj3) {
                            final byiv byivVar2 = (byiv) obj3;
                            return Collection.EL.stream(ekgbVar).anyMatch(new Predicate() { // from class: byic
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Predicate and(Predicate predicate) {
                                    return Predicate$CC.$default$and(this, predicate);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Predicate
                                /* renamed from: negate */
                                public final /* synthetic */ Predicate mo538negate() {
                                    return Predicate$CC.$default$negate(this);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Predicate or(Predicate predicate) {
                                    return Predicate$CC.$default$or(this, predicate);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Predicate
                                public final boolean test(Object obj4) {
                                    bmou bmouVar = (bmou) obj4;
                                    bmouVar.aA(5, "bugle_table_type");
                                    int i3 = bmouVar.f;
                                    byiv byivVar3 = byivVar2;
                                    if (i3 != byivVar3.d) {
                                        return false;
                                    }
                                    bmouVar.aA(6, "bugle_id");
                                    return Objects.equals(bmouVar.g, byivVar3.e);
                                }
                            });
                        }
                    });
                    int i3 = ekgb.d;
                    return (ekgb) streamFilter.collect(ekcv.a);
                }
            }, byikVar.c);
            byjiVar.d = cpyxVar;
            byjiVar.e = (ekoe) ekgbVarA;
            byjiVar.c = 1;
            objC = fdxs.c(eijuVarH, byjiVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return cbcw.k();
        }
        ekoe ekoeVar = byjiVar.e;
        cpyx cpyxVar2 = byjiVar.d;
        fctl.b(obj);
        ekgbVarA = ekoeVar;
        cpyxVar = cpyxVar2;
        objC = obj;
        ekgb ekgbVar = (ekgb) objC;
        if (ekgbVar.isEmpty()) {
            aukz aukzVar = this.c;
            emcd emcdVar = this.o;
            byiv byivVar2 = this.j;
            aukzVar.g(emcdVar, byivVar2.g, this.m, cpyxVar);
            ekgbVarA.getClass();
            return h(ekgbVarA);
        }
        ekgbVar.getClass();
        byjiVar.d = null;
        byjiVar.e = null;
        byjiVar.c = 2;
        ekrd ekrdVarA = b.a(Level.WARNING);
        ekrdVarA.X(eksq.a, "BugleCms");
        ((ekrd) ekrdVarA.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsBackupSingleItemProcessor", "abandonBlockedDependencyWorkToDeadLetterQueue", 325, "CmsBackupSingleItemProcessor.kt")).t("%s Abandoning dependent work to DLQ.", k());
        byik byikVar2 = this.e;
        byiv byivVar3 = this.j;
        Object objC2 = fdxs.c(byikVar2.c(byivVar3, ekfv.a(ekgbVar), byivVar3.g, this.m), byjiVar);
        if (objC2 != fcylVar) {
            objC2 = fctx.a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d6, code lost:
    
        if (r12 != r1) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00e7, code lost:
    
        if (r12 != r1) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00f8, code lost:
    
        if (r12 != r1) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0109, code lost:
    
        if (r12 != r1) goto L60;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(fcxy fcxyVar) throws Throwable {
        byjk byjkVar;
        if (fcxyVar instanceof byjk) {
            byjkVar = (byjk) fcxyVar;
            int i = byjkVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                byjkVar.c = i - Integer.MIN_VALUE;
            } else {
                byjkVar = new byjk(this, fcxyVar);
            }
        }
        Object objD = byjkVar.a;
        Object obj = fcyl.a;
        int i2 = byjkVar.c;
        try {
        } catch (Exception e) {
            byjkVar.c = 5;
            objD = d(e, byjkVar);
        }
        if (i2 == 0) {
            fctl.b(objD);
            bypt byptVar = this.n;
            String str = this.l;
            byiv byivVar = this.j;
            eiju eijuVarB = byptVar.b(str, byivVar.e, byivVar.f, byivVar.g);
            eijuVarB.getClass();
            byjkVar.c = 1;
            objD = fdxs.c(eijuVarB, byjkVar);
            if (objD != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                fctl.b(objD);
                return (cbcw) objD;
            }
            if (i2 == 3) {
                fctl.b(objD);
                return (cbcw) objD;
            }
            if (i2 == 4) {
                fctl.b(objD);
                return (cbcw) objD;
            }
            if (i2 != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objD);
            return (cbcw) objD;
        }
        fctl.b(objD);
        byqv byqvVar = (byqv) objD;
        if (byqvVar instanceof byqt) {
            ekrd ekrdVarA = b.a(Level.FINE);
            ekrdVarA.X(eksq.a, "BugleCms");
            ((ekrd) ekrdVarA.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsBackupSingleItemProcessor", "buildSuccessResult", 138, "CmsBackupSingleItemProcessor.kt")).t("%s Success.", k());
            return cbcw.i();
        }
        if (byqvVar instanceof byqs) {
            ekrd ekrdVarA2 = b.a(Level.FINE);
            ekrdVarA2.X(eksq.a, "BugleCms");
            ((ekrd) ekrdVarA2.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsBackupSingleItemProcessor", "buildSkipResult", 143, "CmsBackupSingleItemProcessor.kt")).t("%s Skipped.", k());
            return cbcw.i();
        }
        if (byqvVar instanceof byqr) {
            byjkVar.c = 2;
            objD = b((byqr) byqvVar, byjkVar);
        } else if (byqvVar instanceof byqq) {
            byjkVar.c = 3;
            objD = a((byqq) byqvVar, byjkVar);
        } else {
            if (!(byqvVar instanceof byqu)) {
                throw new fctg();
            }
            byjkVar.c = 4;
            objD = c((byqu) byqvVar, byjkVar);
        }
        return obj;
    }
}
