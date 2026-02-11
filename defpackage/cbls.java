package defpackage;

import android.text.TextUtils;
import android.util.Log;
import com.google.android.ims.rcsservice.businessinfo.BusinessInfoDatabaseConstants;
import com.google.common.util.concurrent.ListenableFuture;
import j$.time.Duration;
import j$.util.Collection;
import j$.util.DesugarCollections;
import j$.util.Map;
import j$.util.Optional;
import j$.util.function.Function$CC;
import j$.util.stream.Stream;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cbls implements cbkt {
    public static final cqce a = cqce.g("BugleWorkQueue", "WorkQueueWorkerImpl");
    static final cczv b = cdag.p(151866670);
    public final fcsu c;
    public final eosc d;
    public final eosd e;
    public final dqsn f;
    public final eygg g;
    public final cbbj h;
    public final cogw i;
    public final cden k;
    public final aipo l;
    public final cbfv m;
    final cayi n;
    public final Executor j = eoqg.a;
    private final Map o = DesugarCollections.synchronizedMap(new HashMap());

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cbls(fcsu fcsuVar, eosc eoscVar, eosd eosdVar, dqsn dqsnVar, eygg eyggVar, cbbj cbbjVar, cogw cogwVar, cden cdenVar, aipo aipoVar, cbfv cbfvVar) {
        this.c = fcsuVar;
        this.d = eoscVar;
        this.e = eosdVar;
        this.f = dqsnVar;
        this.g = eyggVar;
        this.h = cbbjVar;
        this.i = cogwVar;
        this.k = cdenVar;
        this.l = aipoVar;
        this.m = cbfvVar;
        this.n = new cayi(dqsnVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int d(ekgb ekgbVar) {
        Stream map = Collection.EL.stream(ekgbVar).map(new Function() { // from class: cbli
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Long.valueOf(((cbdg) obj).m());
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        int i = ekgb.d;
        return ((ekgb) map.collect(ekcv.a)).hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cbkt
    public final eiju a(final String str, final cazk cazkVar) {
        cbaz cbazVar = (cbaz) this.c.b();
        String str2 = ((caxn) cazkVar).a;
        final int iA = cbazVar.a(str2);
        cqbd cqbdVarD = a.d();
        cqbdVarD.I("startWork");
        cqbdVarD.A("src", str);
        cqbdVarD.A("queue", str2);
        cqbdVarD.r();
        eoqr eoqrVar = (eoqr) Map.EL.computeIfAbsent(this.o, str2, new Function() { // from class: cbkw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                cqce cqceVar = cbls.a;
                return new eoqr();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        cbfd cbfdVarA = cbfi.a();
        cbfdVarA.A("WorkQueueWorkerImpl#startWork");
        cbfdVarA.e(new Function() { // from class: cbkx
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
                cbfhVar.g(((caxn) cazkVar).a);
                cbfhVar.f(new Date(this.a.i.f().toEpochMilli()));
                return cbfhVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        cbeg cbegVar = cbfi.c;
        cbfdVarA.d(new cbfa(cbegVar.j), new cbfa(cbegVar.a));
        cbfdVarA.y(iA);
        final cbfb cbfbVarB = cbfdVarA.b();
        return eiju.g(eoqrVar.b(eiid.c(new eooy() { // from class: cbky
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooy
            public final ListenableFuture a() {
                final cbls cblsVar = this.a;
                cblsVar.n.d();
                final String str3 = str;
                final cazk cazkVar2 = cazkVar;
                final cbfb cbfbVar = cbfbVarB;
                final int i = iA;
                return (ListenableFuture) cblsVar.f.c("WorkQueueWorkerImpl.startWork", new ejxr() { // from class: cbla
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        String str4 = ((caxn) cazkVar2).a;
                        return cblsVar.f(str3, str4, cbfbVar, i);
                    }
                });
            }
        }), this.d));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cbkt
    public final eiju b(final String str, final String str2) {
        final int iA = ((cbaz) this.c.b()).a(str2);
        cqbd cqbdVarD = a.d();
        cqbdVarD.I("startWork");
        cqbdVarD.A("src", str);
        cqbdVarD.A("queue", str2);
        cqbdVarD.r();
        eoqr eoqrVar = (eoqr) Map.EL.computeIfAbsent(this.o, str2, new Function() { // from class: cbln
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                cqce cqceVar = cbls.a;
                return new eoqr();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        cbfd cbfdVarA = cbfi.a();
        cbfdVarA.A("WorkQueueWorkerImpl#startWork");
        cbfdVarA.e(new Function() { // from class: cblo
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
                cbfhVar.f(new Date(this.a.i.f().toEpochMilli()));
                return cbfhVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        cbeg cbegVar = cbfi.c;
        cbfdVarA.d(new cbfa(cbegVar.j), new cbfa(cbegVar.a));
        cbfdVarA.y(iA);
        final cbfb cbfbVarB = cbfdVarA.b();
        return eiju.g(eoqrVar.b(eiid.c(new eooy() { // from class: cblp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooy
            public final ListenableFuture a() {
                final cbls cblsVar = this.a;
                cblsVar.n.d();
                final String str3 = str;
                final String str4 = str2;
                final cbfb cbfbVar = cbfbVarB;
                final int i = iA;
                return (ListenableFuture) cblsVar.f.c("WorkQueueWorkerImpl.startWork", new ejxr() { // from class: cblk
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return cblsVar.f(str3, str4, cbfbVar, i);
                    }
                });
            }
        }), this.d));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cbkt
    public final void c(final caxw caxwVar, final Pattern pattern) {
        final cayi cayiVar = this.n;
        cayiVar.c(new Runnable() { // from class: cayh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                caxw caxwVar2 = caxwVar;
                caxwVar2.b("PWQ Execution State:");
                cayi cayiVar2 = cayiVar;
                caxv caxvVarA = caxwVar2.a();
                try {
                    for (Map.Entry entry : cayiVar2.c.entrySet()) {
                        Pattern pattern2 = pattern;
                        if (pattern2 == null || pattern2.matcher(((caye) entry.getValue()).a).matches()) {
                            caxwVar2.b(String.valueOf(entry.getKey()) + " ==> " + String.valueOf(entry.getValue()));
                        }
                    }
                    caxvVarA.close();
                } catch (Throwable th) {
                    try {
                        caxvVarA.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final cbcw e(final cazg cazgVar, final ekgb ekgbVar, final cbcw cbcwVar, final cayd caydVar) {
        this.n.d();
        return cbcwVar.g() ? cbcwVar : (cbcw) this.f.c("WorkQueueWorkerImpl#handleResultInner", new ejxr() { // from class: cblm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                Boolean bool = true;
                final cbls cblsVar = this.a;
                final ekgb ekgbVar2 = ekgbVar;
                final cayd caydVar2 = caydVar;
                final cbcw cbcwVar2 = cbcwVar;
                final cazg cazgVar2 = cazgVar;
                ejxr ejxrVar = new ejxr() { // from class: cblb
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    /* JADX DEBUG: Multi-variable search result rejected for r11v2, resolved type: E */
                    /* JADX DEBUG: Multi-variable search result rejected for r2v3, resolved type: E */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:25:0x00d9  */
                    /* JADX WARN: Removed duplicated region for block: B:7:0x0037  */
                    @Override // defpackage.ejxr
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object get() {
                        cbcw cbcwVar3;
                        cayd caydVar3;
                        cbls cblsVar2;
                        cqce cqceVar;
                        int i;
                        cblb cblbVar = this;
                        cqce cqceVar2 = cbls.a;
                        cqbd cqbdVarD = cqceVar2.d();
                        cqbdVarD.I("tranche execution complete");
                        ekgb ekgbVar3 = ekgbVar2;
                        cqbdVarD.y("trancheId", cbls.d(ekgbVar3));
                        cqbdVarD.r();
                        int size = ekgbVar3.size();
                        int i2 = 0;
                        while (true) {
                            cbcwVar3 = cbcwVar2;
                            caydVar3 = caydVar2;
                            cblsVar2 = cblsVar;
                            if (i2 >= size) {
                                break;
                            }
                            final cbdg cbdgVar = (cbdg) ekgbVar3.get(i2);
                            cayi cayiVar = cblsVar2.n;
                            if (cayiVar.g(cbdgVar)) {
                                caye cayeVarA = cayiVar.a(cbdgVar);
                                cayd caydVar4 = cayd.CANCELLED;
                                if (!cayeVarA.d(caydVar4)) {
                                    cazg cazgVar3 = cazgVar2;
                                    cayeVarA.c(caydVar3);
                                    if (cbcwVar3.e() || !cbcwVar3.f() || cbdgVar.k() + 1 >= ((caxl) cazgVar3.a()).d || caydVar3 == caydVar4) {
                                        cqceVar = cqceVar2;
                                        String[] strArr = cbfi.a;
                                        cbew cbewVar = new cbew();
                                        cbewVar.f("WorkQueueWorkerImpl#handleResult#workqueue#delete");
                                        cbewVar.c(new Function() { // from class: cbll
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
                                                cqce cqceVar3 = cbls.a;
                                                cbfhVar.c(cbdgVar.m());
                                                return cbfhVar;
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ Function compose(Function function) {
                                                return Function$CC.$default$compose(this, function);
                                            }
                                        });
                                        if (cbewVar.d() == 0) {
                                            cqbd cqbdVarE = cqceVar.e();
                                            cqbdVarE.I("delete returned 0 for row");
                                            i = size;
                                            cqbdVarE.z("rowId", cbdgVar.m());
                                            cqbdVarE.r();
                                        }
                                        cayiVar.f(cbdgVar, cbcwVar3);
                                        cblsVar2.m.b(cbdgVar.m(), cbcwVar3);
                                        if (caydVar3 == caydVar4) {
                                            cayeVarA.b();
                                            cayeVarA.a();
                                            cazgVar3.g();
                                        }
                                        cayiVar.e(cbdgVar.m());
                                    } else {
                                        String[] strArr2 = cbfi.a;
                                        cbff cbffVar = new cbff();
                                        cbffVar.ap("WorkQueueResult#handleResult#workqueue#update");
                                        cqceVar = cqceVar2;
                                        cbffVar.a.put("attempts", Integer.valueOf(cbdgVar.k() + 1));
                                        cbffVar.c(cbdgVar.m());
                                    }
                                    i = size;
                                    cayiVar.f(cbdgVar, cbcwVar3);
                                    cblsVar2.m.b(cbdgVar.m(), cbcwVar3);
                                    if (caydVar3 == caydVar4) {
                                    }
                                    cayiVar.e(cbdgVar.m());
                                }
                            } else {
                                cqceVar = cqceVar2;
                                i = size;
                            }
                            i2++;
                            cblbVar = this;
                            size = i;
                            cqceVar2 = cqceVar;
                        }
                        cqce cqceVar3 = cqceVar2;
                        ekgb ekgbVarC = cbcwVar3.c();
                        if (ekgbVarC != null) {
                            boolean z = cbcwVar3.e() && caydVar3 != cayd.CANCELLED;
                            int size2 = ekgbVarC.size();
                            for (int i3 = 0; i3 < size2; i3++) {
                                cbcu cbcuVar = (cbcu) ekgbVarC.get(i3);
                                cqbd cqbdVarD2 = cqceVar3.d();
                                cqbdVarD2.I("found add on");
                                cqbdVarD2.A(BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.TYPE, cbcuVar.d());
                                cqbdVarD2.B("skipping", !z);
                                cqbdVarD2.r();
                                if (z) {
                                    ((cazj) cblsVar2.g.b()).a(cbcuVar);
                                }
                            }
                        }
                        cqbd cqbdVarD3 = cqceVar3.d();
                        cqbdVarD3.I("tranche complete");
                        cqbdVarD3.y("trancheId", cbls.d(ekgbVar3));
                        cqbdVarD3.r();
                        return (cbcwVar3.e() || !cbcwVar3.f()) ? cbcwVar3 : cbcw.n();
                    }
                };
                bool.getClass();
                return (cbcw) cblsVar.n.b(ejxrVar);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju f(final String str, final String str2, final cbfb cbfbVar, final int i) {
        return (eiju) this.n.b(new ejxr() { // from class: cbkv
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Multi-variable search result rejected for r1v14, resolved type: E */
            /* JADX DEBUG: Multi-variable search result rejected for r1v15, resolved type: E */
            /* JADX DEBUG: Multi-variable search result rejected for r1v32, resolved type: E */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.ejxr
            public final Object get() {
                caxl caxlVar;
                ainv ainvVarA;
                final cbls cblsVar = this.a;
                fcsu fcsuVar = cblsVar.c;
                final ekgb ekgbVarZ = cbfbVar.z();
                cayw caywVar = new cayw(cblsVar.n, (cbaz) fcsuVar.b());
                while (caywVar.e < ekgbVarZ.size()) {
                    cbdg cbdgVar = (cbdg) ekgbVarZ.get(caywVar.e);
                    if (caywVar.h && !TextUtils.isEmpty(cbdgVar.o())) {
                        break;
                    }
                    String str3 = caywVar.c;
                    if (str3 == null || str3.equals(cbdgVar.r())) {
                        caywVar.f.h(cbdgVar);
                        caywVar.e++;
                        caywVar.c = cbdgVar.r();
                        caywVar.a.a(cbdgVar).a = cbdgVar.r();
                        int i2 = caywVar.g + 1;
                        caywVar.g = i2;
                        caywVar.h = true;
                        if (i2 >= ((caxl) caywVar.b.c(cbdgVar.r()).a()).c || cbdgVar.o() != null) {
                            caywVar.a(null);
                            if (cbdgVar.o() != null) {
                                break;
                            }
                        }
                    } else {
                        caywVar.a(cbdgVar.r());
                    }
                }
                if (caywVar.g > 0) {
                    caywVar.d.h(caywVar.f.g());
                }
                final String str4 = str2;
                ekgb ekgbVarG = caywVar.d.g();
                cqbd cqbdVarD = cbls.a.d();
                cqbdVarD.I("initiateExecution");
                cqbdVarD.A("queue", str4);
                cqbdVarD.y("rows", ekgbVarZ.size());
                int i3 = ((ekoe) ekgbVarG).c;
                cqbdVarD.y("tranches", i3);
                cqbdVarD.r();
                if (ekgbVarG.isEmpty()) {
                    return eijx.e(cbks.NO_RETRY);
                }
                int i4 = 0;
                eiju eijuVarE = eijx.e(cbcw.i());
                int i5 = 0;
                while (i5 < i3) {
                    final ekgb ekgbVar = (ekgb) ekgbVarG.get(i5);
                    cbdg cbdgVar2 = (cbdg) ekgbVar.get(i4);
                    cblsVar.g(ekgbVar, cayd.SUBMITTED);
                    final cazg cazgVarC = ((cbaz) fcsuVar.b()).c(cbdgVar2.r());
                    caxl caxlVar2 = (caxl) cazgVarC.a();
                    elgm elgmVar = caxlVar2.h;
                    if (elgmVar != null) {
                        caxlVar = caxlVar2;
                        ainvVarA = cblsVar.l.a("Bugle.DataModel.ActionBreakdown.Execution.Latency", elgmVar, String.valueOf(cbdgVar2.m()));
                    } else {
                        caxlVar = caxlVar2;
                        ainvVarA = null;
                    }
                    final cblr cblrVar = new cblr(cblsVar, cbdgVar2, str, ekgbVar, cazgVarC);
                    final Duration duration = caxlVar.i;
                    if (duration != null && duration.compareTo(Duration.ZERO) > 0) {
                        eijuVarE = eijuVarE.i(new eooz() { // from class: cblj
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.eooz
                            public final ListenableFuture a(Object obj) {
                                return cblsVar.e.schedule(new eopa((cbcw) obj), duration.toMillis(), TimeUnit.MILLISECONDS);
                            }
                        }, eoqg.a);
                    }
                    final eiju eijuVar = eijuVarE;
                    final ainv ainvVar = ainvVarA;
                    eooz eoozVar = new eooz() { // from class: cblc
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: E */
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // defpackage.eooz
                        public final ListenableFuture a(Object obj) {
                            final cbcw cbcwVar = (cbcw) obj;
                            final cbls cblsVar2 = cblsVar;
                            final eiju eijuVar2 = eijuVar;
                            final ekgb ekgbVar2 = ekgbVar;
                            Optional optional = (Optional) cblsVar2.n.b(new ejxr() { // from class: cblf
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: E */
                                /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: E */
                                /* JADX DEBUG: Multi-variable search result rejected for r4v5, resolved type: E */
                                /* JADX DEBUG: Multi-variable search result rejected for r5v2, resolved type: E */
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // defpackage.ejxr
                                public final Object get() {
                                    if (!eijuVar2.isCancelled()) {
                                        ekgb ekgbVar3 = ekgbVar2;
                                        cbls cblsVar3 = cblsVar2;
                                        cbdg cbdgVar3 = (cbdg) ekgbVar3.get(0);
                                        cayi cayiVar = cblsVar3.n;
                                        if (cayiVar.g(cbdgVar3)) {
                                            cbcw cbcwVar2 = cbcwVar;
                                            if (!cbcwVar2.e() && cbcwVar2.f()) {
                                                return Optional.of(cbcw.n());
                                            }
                                            if (cbcwVar2.g()) {
                                                return Optional.of(cbcw.n());
                                            }
                                            if (cayiVar.a((cbdg) ekgbVar3.get(0)).d(cayd.CANCELLED)) {
                                                return Optional.of(cbcwVar2);
                                            }
                                            cqbd cqbdVarD2 = cbls.a.d();
                                            cqbdVarD2.I("executing tranche");
                                            cqbdVarD2.y("trancheId", cbls.d(ekgbVar3));
                                            cqbdVarD2.A("queue", ((cbdg) ekgbVar3.get(0)).q());
                                            cqbdVarD2.z("delay", cblsVar3.i.f().toEpochMilli() - ((cbdg) ekgbVar3.get(0)).n());
                                            cqbdVarD2.r();
                                            cblsVar3.g(ekgbVar3, cayd.EXECUTING);
                                            return Optional.empty();
                                        }
                                    }
                                    throw new CancellationException();
                                }
                            });
                            if (optional.isPresent()) {
                                return eijx.e((cbcw) optional.get());
                            }
                            final cazg cazgVar = cazgVarC;
                            cogw cogwVar = cblsVar2.i;
                            eieu eieuVarB = cazgVar.b();
                            final long epochMilli = cogwVar.f().toEpochMilli();
                            cbbj cbbjVar = cblsVar2.h;
                            synchronized (cbbjVar.d) {
                                cbbjVar.e.add(new cbbi(cbbjVar.b.f().toEpochMilli(), 6, new cbbh(cbbjVar, cazgVar, (Long[]) Collection.EL.stream(ekgbVar2).map(new Function() { // from class: cbbd
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj2) {
                                        cczv cczvVar = cbbj.a;
                                        return Long.valueOf(((cbdg) obj2).m());
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                }).toArray(new IntFunction() { // from class: cbbe
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.IntFunction
                                    public final Object apply(int i6) {
                                        cczv cczvVar = cbbj.a;
                                        return new Long[i6];
                                    }
                                }), null)));
                            }
                            final cayy cayyVar = cblrVar;
                            eiju eijuVarS = cazgVar.s(cayyVar, ekgbVar2);
                            eieuVarB.b(eijuVarS);
                            final eiju eijuVarH = eijuVarS.h(new ejvr() { // from class: cblg
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                /* JADX DEBUG: Multi-variable search result rejected for r1v4, resolved type: E */
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // defpackage.ejvr
                                public final Object apply(Object obj2) {
                                    cbcw cbcwVar2 = (cbcw) obj2;
                                    cqbd cqbdVarD2 = cbls.a.d();
                                    cqbdVarD2.I("handler execution");
                                    ekgb ekgbVar3 = ekgbVar2;
                                    cqbdVarD2.y("trancheId", cbls.d(ekgbVar3));
                                    cazg cazgVar2 = cazgVar;
                                    cqbdVarD2.A("handlerName", cazgVar2.e());
                                    cqbdVarD2.A(BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.TYPE, ((cbdg) ekgbVar3.get(0)).r());
                                    cbls cblsVar3 = cblsVar2;
                                    cqbdVarD2.z("duration", cblsVar3.i.f().toEpochMilli() - epochMilli);
                                    cqbdVarD2.y("attemptCount", ((caxm) ((cblr) cayyVar).b).c);
                                    cqbdVarD2.y("maxAttempts", ((caxl) cazgVar2.a()).d);
                                    cqbdVarD2.r();
                                    cbbj cbbjVar2 = cblsVar3.h;
                                    synchronized (cbbjVar2.d) {
                                        cbbjVar2.e.add(new cbbi(cbbjVar2.b.f().toEpochMilli(), 7, new cbbh(cbbjVar2, cazgVar2, (Long[]) Collection.EL.stream(ekgbVar3).map(new Function() { // from class: cbbb
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            /* renamed from: andThen */
                                            public final /* synthetic */ Function mo536andThen(Function function) {
                                                return Function$CC.$default$andThen(this, function);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            public final Object apply(Object obj3) {
                                                cczv cczvVar = cbbj.a;
                                                return Long.valueOf(((cbdg) obj3).m());
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ Function compose(Function function) {
                                                return Function$CC.$default$compose(this, function);
                                            }
                                        }).toArray(new IntFunction() { // from class: cbbc
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.IntFunction
                                            public final Object apply(int i6) {
                                                cczv cczvVar = cbbj.a;
                                                return new Long[i6];
                                            }
                                        }), cbcwVar2)));
                                    }
                                    return cbcwVar2;
                                }
                            }, cblsVar2.e);
                            int size = ekgbVar2.size();
                            for (int i6 = 0; i6 < size; i6++) {
                                final cbdg cbdgVar3 = (cbdg) ekgbVar2.get(i6);
                                cblsVar2.n.b(new ejxr() { // from class: cbkz
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.ejxr
                                    public final Object get() {
                                        cayi cayiVar = cblsVar2.n;
                                        cbdg cbdgVar4 = cbdgVar3;
                                        if (!cayiVar.g(cbdgVar4)) {
                                            throw new CancellationException();
                                        }
                                        cayiVar.a(cbdgVar4).c = eijuVarH;
                                        return null;
                                    }
                                });
                            }
                            ainv ainvVar2 = ainvVar;
                            if (ainvVar2 == null) {
                                return eijuVarH;
                            }
                            eijuVarH.k(new cblq(ainvVar2), eoqg.a);
                            return eijuVarH;
                        }
                    };
                    eosc eoscVar = cblsVar.d;
                    eijuVarE = eijuVar.i(eoozVar, eoscVar).e(Throwable.class, new ejvr() { // from class: cbld
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: E */
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj) {
                            ekgb ekgbVar2 = ekgbVar;
                            Throwable th = (Throwable) obj;
                            cbcw cbcwVarK = cbcw.k();
                            String strR = ((cbdg) ekgbVar2.get(0)).r();
                            boolean z = th instanceof CancellationException;
                            cbls cblsVar2 = cblsVar;
                            if (z) {
                                cqbd cqbdVarE = cbls.a.e();
                                cqbdVarE.I("got CancellationException");
                                cqbdVarE.y("trancheId", cbls.d(ekgbVar2));
                                cqbdVarE.A(BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.TYPE, strR);
                                cqbdVarE.r();
                                cbcwVarK = cbcw.m();
                            } else if (th instanceof TimeoutException) {
                                cqbd cqbdVarE2 = cbls.a.e();
                                cqbdVarE2.I("got TimeoutException");
                                cqbdVarE2.y("trancheId", cbls.d(ekgbVar2));
                                cqbdVarE2.A(BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.TYPE, strR);
                                cqbdVarE2.r();
                                cbcwVarK = cbcw.m();
                            } else {
                                cqbd cqbdVarB = cbls.a.b();
                                cqbdVarB.I("got throwable executing work");
                                cqbdVarB.y("trancheId", cbls.d(ekgbVar2));
                                cqbdVarB.A(BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.TYPE, strR);
                                cqbdVarB.A("exception", th.getClass().getName());
                                cqbdVarB.s(th);
                                if (((Boolean) cbls.b.e()).booleanValue()) {
                                    cblsVar2.k.b(th);
                                }
                            }
                            cazg cazgVar = cazgVarC;
                            cqbd cqbdVarE3 = cbls.a.e();
                            cqbdVarE3.I(Log.getStackTraceString(th));
                            cqbdVarE3.r();
                            return cblsVar2.e(cazgVar, ekgbVar2, cbcwVarK, cayd.COMPLETED);
                        }
                    }, eoscVar).h(new ejvr() { // from class: cble
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj) {
                            return cblsVar.e(cazgVarC, ekgbVar, (cbcw) obj, cayd.COMPLETED);
                        }
                    }, cblsVar.j);
                    i5++;
                    i4 = 0;
                }
                final int i6 = i;
                return eijuVarE.h(new ejvr() { // from class: cblh
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj) {
                        cbcw cbcwVar = (cbcw) obj;
                        cqbd cqbdVarD2 = cbls.a.d();
                        cqbdVarD2.I("completion");
                        cqbdVarD2.A("queue", str4);
                        cqbdVarD2.A("result", cbcwVar);
                        cqbdVarD2.r();
                        if (cbcwVar.e() || !cbcwVar.f()) {
                            return ekgbVarZ.size() == i6 ? cbks.CONTINUE : cbks.NO_RETRY;
                        }
                        return cbks.RETRY;
                    }
                }, cblsVar.j);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    public final void g(ekgb ekgbVar, cayd caydVar) {
        int size = ekgbVar.size();
        for (int i = 0; i < size; i++) {
            this.n.a((cbdg) ekgbVar.get(i)).c(caydVar);
        }
    }
}
