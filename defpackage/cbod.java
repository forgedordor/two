package defpackage;

import androidx.car.app.model.Alert;
import j$.time.Instant;
import j$.util.DateRetargetClass;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cbod {
    public static final cqce a = cqce.g("BugleWorkQueue", "WorkQueueWorkerV2");
    public final cogw b;
    public final cazj c;
    public final cbhl d;
    public final cden e;
    public final fcsu f;
    public final byeq g;
    private final cbaz h;
    private final cbfv i;
    private final fdjx j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cbod(byeq byeqVar, cogw cogwVar, cazj cazjVar, cbaz cbazVar, cbhl cbhlVar, cden cdenVar, cbfv cbfvVar, fcsu fcsuVar, fdjx fdjxVar) {
        byeqVar.getClass();
        cogwVar.getClass();
        cazjVar.getClass();
        cbazVar.getClass();
        cbhlVar.getClass();
        cdenVar.getClass();
        cbfvVar.getClass();
        fcsuVar.getClass();
        fdjxVar.getClass();
        this.g = byeqVar;
        this.b = cogwVar;
        this.c = cazjVar;
        this.h = cbazVar;
        this.d = cbhlVar;
        this.e = cdenVar;
        this.i = cbfvVar;
        this.f = fcsuVar;
        this.j = fdjxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void c(cqds cqdsVar, cbno cbnoVar) {
        cqdsVar.A("queue", cbnoVar.b);
        cqdsVar.y("items", cbnoVar.c.size());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void d(final List list) {
        String[] strArr = cbfi.a;
        cbew cbewVar = new cbew();
        cbewVar.f("WorkQueueTikTokWorker#deleteItems");
        cbewVar.c(new Function() { // from class: cbne
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                List list2 = list;
                cbfh cbfhVar = (cbfh) obj;
                ArrayList arrayList = new ArrayList(fcva.p(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(Long.valueOf(((cbdg) it.next()).m()));
                }
                cbfhVar.d(arrayList);
                return cbfhVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        cbewVar.d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0066 A[PHI: r2 r13 r14 r15
      0x0066: PHI (r2v5 java.lang.Object) = (r2v4 java.lang.Object), (r2v10 java.lang.Object) binds: [B:18:0x0062, B:15:0x0033] A[DONT_GENERATE, DONT_INLINE]
      0x0066: PHI (r13v3 java.lang.String) = (r13v2 java.lang.String), (r13v6 java.lang.String) binds: [B:18:0x0062, B:15:0x0033] A[DONT_GENERATE, DONT_INLINE]
      0x0066: PHI (r14v3 cbmm) = (r14v2 cbmm), (r14v4 cbmm) binds: [B:18:0x0062, B:15:0x0033] A[DONT_GENERATE, DONT_INLINE]
      0x0066: PHI (r15v5 fduj) = (r15v4 fduj), (r15v8 fduj) binds: [B:18:0x0062, B:15:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00ed -> B:17:0x0044). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, cbmm cbmmVar, fcxy fcxyVar) throws Throwable {
        cbnp cbnpVar;
        fduj fdujVarA;
        Object objB;
        if (fcxyVar instanceof cbnp) {
            cbnpVar = (cbnp) fcxyVar;
            int i = cbnpVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbnpVar.c = i - Integer.MIN_VALUE;
            } else {
                cbnpVar = new cbnp(this, fcxyVar);
            }
        }
        Object obj = cbnpVar.a;
        Object obj2 = fcyl.a;
        int i2 = cbnpVar.c;
        if (i2 != 0) {
            if (i2 == 1) {
                fdug fdugVar = cbnpVar.f;
                cbmmVar = cbnpVar.e;
                String str2 = cbnpVar.d;
                fctl.b(obj);
                fdujVarA = fdugVar;
                str = str2;
                objB = obj;
                cbno cbnoVar = (cbno) objB;
                if (cbnoVar != null) {
                    return fctx.a;
                }
                List list = cbnoVar.c;
                ArrayList arrayList = new ArrayList(fcva.p(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new Long(((cbdg) it.next()).m()));
                }
                Set setAv = fcva.av(arrayList);
                cqbd cqbdVarD = a.d();
                cqbdVarD.I("Executing tranche");
                cqbdVarD.A("queue", str);
                cqbdVarD.y("items", list.size());
                cqbdVarD.A("handler", cbnoVar.a.getClass().getCanonicalName());
                cqbdVarD.r();
                auux auuxVar = new auux(fcva.g(new cbnr(cbmmVar, cbnoVar, this, null), new cbnv(fdujVarA, setAv, null)));
                cbnpVar.d = str;
                cbnpVar.e = cbmmVar;
                cbnpVar.f = null;
                cbnpVar.c = 2;
                if (auuxVar.a(cbnpVar) != obj2) {
                    fdujVarA = fdtg.a(this.i.c, this.j, fdur.a, Alert.DURATION_SHOW_INDEFINITELY);
                    cbnpVar.d = str;
                    cbnpVar.e = cbmmVar;
                    cbnpVar.f = (fdug) fdujVarA;
                    cbnpVar.c = 1;
                    objB = b(str, cbnpVar);
                    if (objB != obj2) {
                        cbno cbnoVar2 = (cbno) objB;
                        if (cbnoVar2 != null) {
                        }
                    }
                }
                return obj2;
            }
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cbmmVar = cbnpVar.e;
            str = cbnpVar.d;
        }
        fctl.b(obj);
        fdujVarA = fdtg.a(this.i.c, this.j, fdur.a, Alert.DURATION_SHOW_INDEFINITELY);
        cbnpVar.d = str;
        cbnpVar.e = cbmmVar;
        cbnpVar.f = (fdug) fdujVarA;
        cbnpVar.c = 1;
        objB = b(str, cbnpVar);
        if (objB != obj2) {
        }
        return obj2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r12v6, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v5, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int, java.io.Closeable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(final String str, fcxy fcxyVar) throws Throwable {
        cbnx cbnxVar;
        String str2;
        Object obj;
        cazg cazgVar;
        dqqj dqqjVar;
        if (fcxyVar instanceof cbnx) {
            cbnxVar = (cbnx) fcxyVar;
            int i = cbnxVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbnxVar.f = i - Integer.MIN_VALUE;
            } else {
                cbnxVar = new cbnx(this, fcxyVar);
            }
        }
        Object objA = cbnxVar.d;
        Object cbnoVar = fcyl.a;
        ?? r2 = cbnxVar.f;
        try {
            if (r2 == 0) {
                fctl.b(objA);
                Instant instantF = this.b.f();
                cbfd cbfdVarA = cbfi.a();
                cbfdVarA.A("queryFirstTrancheForQueue");
                cbfdVarA.e(new Function() { // from class: cbmz
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj2) {
                        cbfh cbfhVar = (cbfh) obj2;
                        cbfhVar.g(str);
                        return cbfhVar;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                cbfdVarA.d(new cbfa(cbfi.c.a));
                dqqj dqqjVarP = cbfdVarA.b().p();
                cbei cbeiVar = (cbei) dqqjVarP;
                cbdg cbdgVar = (cbdg) cbeiVar.cS();
                if (cbdgVar == null) {
                    fczl.a(dqqjVarP, null);
                    return null;
                }
                if (DateRetargetClass.toInstant(cbdgVar.s()).isAfter(instantF)) {
                    cqbd cqbdVarD = a.d();
                    cqbdVarD.I("The next item in this queue needs to be delayed");
                    cqbdVarD.A("queue", str);
                    cqbdVarD.A("until", cbdgVar.s());
                    cqbdVarD.r();
                    fczl.a(dqqjVarP, null);
                    return null;
                }
                String strR = cbdgVar.r();
                cazg cazgVarC = this.h.c(strR);
                if (((caxl) cazgVarC.a()).c == 1) {
                    cazgVarC.getClass();
                    cbno cbnoVar2 = new cbno(cazgVarC, str, fcva.b(cbdgVar));
                    fczl.a(dqqjVarP, null);
                    return cbnoVar2;
                }
                fdrw fdrwVar = new fdrw(new fdrw(fdsc.b(dqqi.a(cbeiVar), ((caxl) cazgVarC.a()).c - 1), new cbny(instantF, null)), new cbnz(strR, null));
                cbnxVar.g = str;
                cbnxVar.a = dqqjVarP;
                cbnxVar.b = cbdgVar;
                cbnxVar.c = cazgVarC;
                cbnxVar.f = 1;
                objA = fdqb.a(fdrwVar, new ArrayList(), cbnxVar);
                if (objA != cbnoVar) {
                    str2 = str;
                    obj = cbdgVar;
                    cazgVar = cazgVarC;
                    dqqjVar = dqqjVarP;
                }
                return cbnoVar;
            }
            if (r2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = cbnxVar.c;
            obj = cbnxVar.b;
            Object obj3 = cbnxVar.a;
            str2 = cbnxVar.g;
            fctl.b(objA);
            dqqjVar = obj3;
            cazgVar = obj2;
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(obj);
            fdcl.a(((List) objA).toArray(new cbdg[0]), arrayList);
            List listG = fcva.g(arrayList.toArray(new cbdg[arrayList.size()]));
            cazgVar.getClass();
            cbnoVar = new cbno(cazgVar, str2, listG);
            fczl.a(dqqjVar, null);
            return cbnoVar;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(final String str, final Runnable runnable, fcxy fcxyVar) throws Throwable {
        cbnw cbnwVar;
        if (fcxyVar instanceof cbnw) {
            cbnwVar = (cbnw) fcxyVar;
            int i = cbnwVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbnwVar.c = i - Integer.MIN_VALUE;
            } else {
                cbnwVar = new cbnw(this, fcxyVar);
            }
        }
        Object objC = cbnwVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cbnwVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarA = this.g.a("WorkQueueTikTokWorker::maybeScheduleNextWorkForQueue", new ejxr() { // from class: cbnb
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejxr
                public final Object get() {
                    Date dateS;
                    Instant instant;
                    cbfd cbfdVarA = cbfi.a();
                    cbfdVarA.A("getNextItemInQueue");
                    final String str2 = str;
                    cbfdVarA.e(new Function() { // from class: cbnd
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            cbfh cbfhVar = (cbfh) obj;
                            cbfhVar.g(str2);
                            return cbfhVar;
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    });
                    cbfdVarA.d(new cbfa(cbfi.c.a));
                    cbfdVarA.y(1);
                    cbdg cbdgVar = (cbdg) cbfdVarA.b().l();
                    cbod cbodVar = this.a;
                    if (cbdgVar != null && (dateS = cbdgVar.s()) != null && (instant = DateRetargetClass.toInstant(dateS)) != null && instant.isBefore(cbodVar.b.f())) {
                        return cbni.a;
                    }
                    Runnable runnable2 = runnable;
                    String[] strArr = cbjq.a;
                    cbjf cbjfVar = new cbjf();
                    cbjfVar.f("maybeScheduleNextWorkForQueue");
                    cbjfVar.c(new Function() { // from class: cbmy
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            cbjp cbjpVar = (cbjp) obj;
                            cbjpVar.b(str2);
                            return cbjpVar;
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    });
                    cbjfVar.d();
                    ((ains) cbodVar.f.b()).e("Bugle.Pwq.ScheduledWorkManagerItems.Count", cbgp.a());
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                    return cbdgVar != null ? new cbnj(cbodVar.d.i(cbdgVar)) : cbnh.a;
                }
            });
            eijuVarA.getClass();
            cbnwVar.c = 1;
            objC = fdxs.c(eijuVarA, cbnwVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        objC.getClass();
        return objC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v9, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r12v14, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0090 A[Catch: all -> 0x0055, TryCatch #0 {all -> 0x0055, blocks: (B:14:0x002e, B:35:0x008a, B:37:0x0090, B:41:0x00ad, B:44:0x00ce, B:24:0x0051, B:32:0x007b, B:29:0x005b), top: B:58:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ad A[Catch: all -> 0x0055, TryCatch #0 {all -> 0x0055, blocks: (B:14:0x002e, B:35:0x008a, B:37:0x0090, B:41:0x00ad, B:44:0x00ce, B:24:0x0051, B:32:0x007b, B:29:0x005b), top: B:58:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(String str, cbmm cbmmVar, Runnable runnable, fcxy fcxyVar) {
        cboa cboaVar;
        Runnable runnable2;
        Runnable runnable3;
        cbnk cbnkVar;
        if (fcxyVar instanceof cboa) {
            cboaVar = (cboa) fcxyVar;
            int i = cboaVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cboaVar.d = i - Integer.MIN_VALUE;
            } else {
                cboaVar = new cboa(this, fcxyVar);
            }
        }
        Object objE = cboaVar.b;
        Object obj = fcyl.a;
        int i2 = cboaVar.d;
        try {
            if (i2 == 0) {
                fctl.b(objE);
                cqbd cqbdVarC = a.c();
                cqbdVarC.I("Starting Worker for Queue");
                cqbdVarC.A("queue", str);
                cqbdVarC.r();
                cboaVar.e = str;
                cboaVar.f = cbmmVar;
                cboaVar.a = runnable;
                cboaVar.d = 1;
                runnable2 = runnable;
                if (a(str, cbmmVar, cboaVar) == obj) {
                }
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    String str2 = cboaVar.e;
                    fctl.b(objE);
                    return objE;
                }
                Object obj2 = cboaVar.a;
                cbmmVar = cboaVar.f;
                String str3 = cboaVar.e;
                try {
                    fctl.b(objE);
                    runnable3 = obj2;
                    str = str3;
                    cbnkVar = (cbnk) objE;
                    if (cbnkVar instanceof cbni) {
                        cqbd cqbdVarC2 = a.c();
                        cqbdVarC2.I("Completing Worker for Queue");
                        cqbdVarC2.A("queue", str);
                        cqbdVarC2.A("next", cbnkVar);
                        cqbdVarC2.r();
                        return new cbnl(true != fdbq.f(cbnkVar, cbnh.a) ? 2 : 1, new qao(), cbnkVar.b);
                    }
                    a.p(a.a(str, "More work became available while completing worker for ", ". Restarting."));
                    cboaVar.e = str;
                    cboaVar.f = null;
                    cboaVar.a = null;
                    cboaVar.d = 3;
                    Object objF = f(str, cbmmVar, runnable3, cboaVar);
                    return objF == obj ? obj : objF;
                } catch (Throwable th) {
                    th = th;
                    str = str3;
                    if (th instanceof CancellationException) {
                        return new cbnl(3, new qan());
                    }
                    fdjx fdjxVar = this.j;
                    auvw.k(fdjxVar, null, null, new cbob(this, th, null), 3);
                    if (!(th instanceof Exception)) {
                        auvw.k(fdjxVar, null, null, new cboc(th, null), 3);
                    }
                    if (th instanceof cbmo) {
                        return new cbnl(4, new qam());
                    }
                    cqbd cqbdVarB = a.b();
                    cqbdVarB.I("Worker crashed. Will retry");
                    cqbdVarB.A("queue", str);
                    cqbdVarB.s(th);
                    return new cbnl(2, new qan());
                }
            }
            Object obj3 = cboaVar.a;
            cbmmVar = cboaVar.f;
            str = cboaVar.e;
            fctl.b(objE);
            runnable2 = obj3;
            cboaVar.e = str;
            cboaVar.f = cbmmVar;
            cboaVar.a = runnable2;
            cboaVar.d = 2;
            objE = e(str, runnable2, cboaVar);
            runnable3 = runnable2;
            if (objE != obj) {
                cbnkVar = (cbnk) objE;
                if (cbnkVar instanceof cbni) {
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
