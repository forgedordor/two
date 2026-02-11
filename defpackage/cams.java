package defpackage;

import j$.time.Duration;
import j$.time.Instant;
import j$.time.ZoneOffset;
import j$.time.format.DateTimeFormatter;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.io.Closeable;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cams implements caar {
    public static final fctc a;
    public static final cqce b;
    public final aurx c;
    public final cogw d;
    public final aukz e;
    public final autx f;
    private final carl g;
    private final apqe h;
    private final ejya i;
    private final fcyh j;
    private final fcsu k;
    private final appi l;
    private final apps m;
    private final apoy n;
    private final fcyh o;
    private final fdjx p;
    private final aqfp q;
    private final caiy r;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        cdag.f(cdag.b, "retry_delay_millis_cms_restore_page_work_handler", 10000L);
        a = fctd.a(new fdae() { // from class: calz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                fctc fctcVar = cams.a;
                return DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss").withZone(ZoneOffset.UTC);
            }
        });
        b = cqce.g("BugleCms", "CmsRestorePageWorkHandler");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cams(calx calxVar, calv calvVar, carl carlVar, apqe apqeVar, aurx aurxVar, cogw cogwVar, ejya ejyaVar, aukz aukzVar, fcyh fcyhVar, fcsu fcsuVar, appi appiVar, autx autxVar, apps appsVar, apoy apoyVar, fcyh fcyhVar2, fdjx fdjxVar, aqfp aqfpVar, caiy caiyVar) {
        calxVar.getClass();
        calvVar.getClass();
        aurxVar.getClass();
        cogwVar.getClass();
        aukzVar.getClass();
        fcyhVar.getClass();
        fcsuVar.getClass();
        autxVar.getClass();
        fcyhVar2.getClass();
        fdjxVar.getClass();
        caiyVar.getClass();
        this.g = carlVar;
        this.h = apqeVar;
        this.c = aurxVar;
        this.d = cogwVar;
        this.i = ejyaVar;
        this.e = aukzVar;
        this.j = fcyhVar;
        this.k = fcsuVar;
        this.l = appiVar;
        this.f = autxVar;
        this.m = appsVar;
        this.n = apoyVar;
        this.o = fcyhVar2;
        this.p = fdjxVar;
        this.q = aqfpVar;
        this.r = caiyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final cbcu i(cang cangVar) {
        return ((Boolean) ((cczi) cpyl.M.get()).e()).booleanValue() ? cangVar.l ? calv.a(cangVar) : cako.a(cangVar) : calx.a(cangVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.caas
    public final /* bridge */ /* synthetic */ int a(Object obj) {
        return ((cang) obj).d;
    }

    /* JADX DEBUG: Class process forced to load method for inline: camx.a(canh):cani */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00c1, code lost:
    
        if (r2 != r4) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x018c, code lost:
    
        if (r2.g(r3) == r4) goto L54;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0168 A[PHI: r1
      0x0168: PHI (r1v4 cang) = (r1v1 cang), (r1v3 cang), (r1v22 cang) binds: [B:36:0x0137, B:40:0x0166, B:17:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(caly calyVar, cang cangVar, Optional optional, pzs pzsVar, fcxy fcxyVar) throws Throwable {
        camg camgVar;
        caly calyVar2;
        pzs pzsVar2;
        long epochMilli;
        Duration durationOfMillis;
        fcyh fcyhVarA;
        camf camfVar;
        final cang cangVar2 = cangVar;
        if (fcxyVar instanceof camg) {
            camgVar = (camg) fcxyVar;
            int i = camgVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                camgVar.e = i - Integer.MIN_VALUE;
            } else {
                camgVar = new camg(this, fcxyVar);
            }
        }
        Object objC = camgVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = camgVar.e;
        if (i2 == 0) {
            fctl.b(objC);
            if (!this.h.a()) {
                calyVar2 = calyVar;
                pzsVar2 = pzsVar;
                if (!this.m.a()) {
                    eiju eijuVarJ = calyVar2.cK().j(pzsVar2);
                    camgVar.a = cangVar2;
                    camgVar.f = null;
                    camgVar.g = null;
                    camgVar.h = null;
                    camgVar.e = 2;
                    if (fdxs.c(eijuVarJ, camgVar) != fcylVar) {
                        fcyhVarA = eicg.a(this.j);
                        camfVar = new camf(null, this);
                        camgVar.a = cangVar2;
                        camgVar.e = 3;
                        if (fdin.a(fcyhVarA, camfVar, camgVar) != fcylVar) {
                        }
                    }
                }
                return fcylVar;
            }
            final fdap fdapVar = new fdap() { // from class: camc
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    cark carkVar = (cark) obj;
                    carkVar.getClass();
                    String str = carkVar.d;
                    evvp evvpVar = cangVar2.j;
                    if (evvpVar == null) {
                        evvpVar = evvp.a;
                    }
                    cams camsVar = this.a;
                    evvpVar.getClass();
                    camsVar.g(str, evvpVar, carkVar.f);
                    return fctx.a;
                }
            };
            optional.ifPresent(new Consumer() { // from class: camd
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj) {
                    fctc fctcVar = cams.a;
                    fdapVar.invoke(obj);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            epochMilli = this.d.f().toEpochMilli();
            evvp evvpVar = cangVar2.i;
            if (evvpVar == null) {
                evvpVar = evvp.a;
            }
            long jA = epochMilli - evxc.a(evvpVar);
            aurx aurxVar = this.c;
            durationOfMillis = Duration.ofMillis(jA);
            eiju eijuVarK = aurxVar.k();
            calyVar2 = calyVar;
            camgVar.a = calyVar2;
            camgVar.f = cangVar2;
            pzsVar2 = pzsVar;
            camgVar.g = pzsVar2;
            camgVar.h = durationOfMillis;
            camgVar.b = epochMilli;
            camgVar.e = 1;
            objC = fdxs.c(eijuVarK, camgVar);
        } else if (i2 == 1) {
            epochMilli = camgVar.b;
            Duration duration = camgVar.h;
            pzs pzsVar3 = camgVar.g;
            cang cangVar3 = camgVar.f;
            caly calyVar3 = (caly) camgVar.a;
            fctl.b(objC);
            durationOfMillis = duration;
            cangVar2 = cangVar3;
            calyVar2 = calyVar3;
            pzsVar2 = pzsVar3;
        } else {
            if (i2 == 2) {
                cangVar2 = (cang) camgVar.a;
                fctl.b(objC);
                fcyhVarA = eicg.a(this.j);
                camfVar = new camf(null, this);
                camgVar.a = cangVar2;
                camgVar.e = 3;
                if (fdin.a(fcyhVarA, camfVar, camgVar) != fcylVar) {
                    if (this.q.a()) {
                    }
                    cobl coblVar = (cobl) this.k.b();
                    camgVar.a = cangVar2;
                    camgVar.f = null;
                    camgVar.g = null;
                    camgVar.h = null;
                    camgVar.e = 4;
                }
                return fcylVar;
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cangVar2 = (cang) camgVar.a;
                fctl.b(objC);
                b.p("Scheduling restore validation");
                canh canhVar = (canh) cani.a.createBuilder();
                canhVar.getClass();
                int i3 = cangVar2.d;
                canhVar.copyOnWrite();
                cani caniVar = (cani) canhVar.instance;
                caniVar.b |= 1;
                caniVar.c = i3;
                boolean z = cangVar2.g;
                canhVar.copyOnWrite();
                cani caniVar2 = (cani) canhVar.instance;
                caniVar2.b |= 2;
                caniVar2.d = z;
                int i4 = cangVar2.h;
                canhVar.copyOnWrite();
                cani caniVar3 = (cani) canhVar.instance;
                caniVar3.b |= 4;
                caniVar3.e = i4;
                evvp evvpVar2 = cangVar2.i;
                if (evvpVar2 == null) {
                    evvpVar2 = evvp.a;
                }
                evvpVar2.getClass();
                canhVar.copyOnWrite();
                cani caniVar4 = (cani) canhVar.instance;
                caniVar4.f = evvpVar2;
                caniVar4.b |= 8;
                evvp evvpVar3 = cangVar2.j;
                if (evvpVar3 == null) {
                    evvpVar3 = evvp.a;
                }
                evvpVar3.getClass();
                camx.b(evvpVar3, canhVar);
                canh canhVar2 = (canh) camx.a(canhVar).toBuilder();
                canhVar2.getClass();
                evvp evvpVarC = evxc.c(this.d.f().toEpochMilli());
                evvpVarC.getClass();
                camx.b(evvpVarC, canhVar2);
                return cbcw.j(ekfv.a(fcva.b(casf.a(camx.a(canhVar2)))));
            }
            cangVar2 = (cang) camgVar.a;
            fctl.b(objC);
            if (this.q.a()) {
                this.r.d();
            }
            cobl coblVar2 = (cobl) this.k.b();
            camgVar.a = cangVar2;
            camgVar.f = null;
            camgVar.g = null;
            camgVar.h = null;
            camgVar.e = 4;
        }
        carl carlVar = this.g;
        aumq aumqVar = (aumq) objC;
        evvp evvpVar4 = cangVar2.i;
        if (evvpVar4 == null) {
            evvpVar4 = evvp.a;
        }
        evvpVar4.getClass();
        Instant instantOfEpochSecond = Instant.ofEpochSecond(evvpVar4.b, evvpVar4.c);
        instantOfEpochSecond.getClass();
        String strA = came.a(instantOfEpochSecond);
        Instant instantOfEpochMilli = Instant.ofEpochMilli(epochMilli);
        instantOfEpochMilli.getClass();
        carlVar.b("\n\nrestoreStart: " + strA + " in UTC\nrestoreEnd: " + came.a(instantOfEpochMilli) + " in UTC\nrestoreDuration: " + durationOfMillis + "\nsessionId: " + aumqVar.j + "\n\n");
        carr carrVar = ((carq) carlVar).b;
        cqby cqbyVar = carrVar.c;
        if (cqbyVar != null) {
            cqbyVar.close();
        }
        carrVar.c = null;
        if (!this.m.a()) {
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: d(Ljava/lang/Object;Lcayy;Ljava/lang/Object;Lfcxy;)Ljava/lang/Object; */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0332, code lost:
    
        if (r8.a(r9, r6) != r7) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x037f, code lost:
    
        if (defpackage.fdin.a(r12, r0, r6) == r7) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0186, code lost:
    
        if (r4 == r7) goto L136;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0345 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x029a  */
    /* JADX WARN: Type inference failed for: r0v57, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v4, types: [cams] */
    /* JADX WARN: Type inference failed for: r2v53, types: [caly] */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.lang.Object] */
    @Override // defpackage.caar
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(caly calyVar, cayy cayyVar, cang cangVar, fcxy fcxyVar) throws Throwable {
        camj camjVar;
        caly calyVar2;
        cayy cayyVar2;
        Object objA;
        ejxm ejxmVarC;
        cang cangVar2;
        cayy cayyVar3;
        Closeable closeable;
        cang cangVar3;
        ejxm ejxmVar;
        cayy cayyVar4;
        caly calyVar3;
        Throwable th;
        cank cankVarB;
        calt caltVar;
        Optional optionalOf;
        Object obj;
        evvp evvpVar;
        ejxm ejxmVar2;
        cang cangVar4;
        calt caltVar2;
        Optional optional;
        cajn cajnVar;
        cakt caktVar;
        cajn cajnVar2;
        cakt caktVar2;
        Optional optional2;
        calt caltVar3;
        final cang cangVar5;
        ejxm ejxmVar3;
        Object obj2;
        boolean zA;
        cakt caktVar3;
        cajn cajnVar3;
        Optional optional3;
        caks caksVar;
        final ?? r1;
        Object objB;
        cams camsVar = this;
        cang cangVar6 = cangVar;
        if (fcxyVar instanceof camj) {
            camjVar = (camj) fcxyVar;
            int i = camjVar.j;
            if ((i & Integer.MIN_VALUE) != 0) {
                camjVar.j = i - Integer.MIN_VALUE;
            } else {
                camjVar = new camj(camsVar, fcxyVar);
            }
        }
        camj camjVar2 = camjVar;
        Object objB2 = camjVar2.h;
        fcyl fcylVar = fcyl.a;
        switch (camjVar2.j) {
            case 0:
                fctl.b(objB2);
                if (((Boolean) ((cczi) cpyl.M.get()).e()).booleanValue()) {
                    boolean z = cangVar6.l;
                    evvp evvpVar2 = cangVar6.i;
                    if (evvpVar2 == null) {
                        evvpVar2 = evvp.a;
                    }
                    long jA = evxc.a(evvpVar2);
                    if (z) {
                        long epochMilli = camsVar.d.f().toEpochMilli() - jA;
                        if (epochMilli > ((Number) cpyl.N.e()).longValue()) {
                            cqce cqceVar = b;
                            cqceVar.p(a.A(epochMilli, "Restore has been running as a Foreground Service for ", " ms, should move to a Background Service."));
                            cqceVar.p("Stopping Restore with Foreground Service and moving to a Background Service.");
                            canf canfVar = (canf) cangVar6.toBuilder();
                            canfVar.getClass();
                            calw.j(false, canfVar);
                            return cbcw.j(ekfv.a(fcva.b(cako.a(calw.a(canfVar)))));
                        }
                    }
                }
                cank cankVarB2 = cank.b(cangVar6.e);
                if (cankVarB2 == null) {
                    cankVarB2 = cank.NONE;
                }
                if (cankVarB2 == cank.BACKUP_KEY && ((caxm) cayyVar.a()).c == 0) {
                    calyVar2 = calyVar;
                    camjVar2.a = calyVar2;
                    cayyVar2 = cayyVar;
                    camjVar2.b = cayyVar2;
                    camjVar2.c = cangVar6;
                    camjVar2.j = 1;
                    objA = fdin.a(eicg.a(camsVar.o), new camh(null, camsVar), camjVar2);
                    break;
                } else {
                    calyVar2 = calyVar;
                    cayyVar2 = cayyVar;
                    ejxmVarC = !camsVar.l.a() ? ejxm.c(camsVar.i) : null;
                    if (camt.a(cangVar6)) {
                        cank cankVarB3 = cank.b(cangVar6.e);
                        if (cankVarB3 == null) {
                            cankVarB3 = cank.NONE;
                        }
                        if (cankVarB3 == cank.PARTICIPANTS) {
                            eieu eieuVarH = eiiy.h("CmsRestorePageWorkItemProcessor#setTotalCounts");
                            try {
                                camjVar2.a = calyVar2;
                                camjVar2.b = cayyVar2;
                                camjVar2.c = cangVar6;
                                camjVar2.d = ejxmVarC;
                                camjVar2.e = eieuVarH;
                                camjVar2.j = 2;
                                if (camsVar.f(calyVar2, camjVar2) != fcylVar) {
                                    ejxm ejxmVar4 = ejxmVarC;
                                    cangVar3 = cangVar6;
                                    ejxmVar = ejxmVar4;
                                    cayyVar4 = cayyVar2;
                                    closeable = eieuVarH;
                                    calyVar3 = calyVar2;
                                    fczl.a(closeable, null);
                                    calyVar2 = calyVar3;
                                    cayyVar3 = cayyVar4;
                                    cangVar2 = cangVar3;
                                    ejxmVarC = ejxmVar;
                                    Map mapHe = calyVar2.he();
                                    cankVarB = cank.b(cangVar2.e);
                                    if (cankVarB == null) {
                                        cankVarB = cank.NONE;
                                    }
                                    caltVar = (calt) mapHe.get(Integer.valueOf(cankVarB.g));
                                    if (caltVar != null) {
                                        cank cankVarB4 = cank.b(cangVar2.e);
                                        if (cankVarB4 == null) {
                                            cankVarB4 = cank.NONE;
                                        }
                                        cankVarB4.getClass();
                                        throw new cait(cankVarB4);
                                    }
                                    cqbd cqbdVarC = b.c();
                                    cqbdVarC.I("Starting page restore");
                                    cqbdVarC.B("isFirstPage", camt.a(cangVar2));
                                    cqbdVarC.y("attemptCount", ((caxm) cayyVar3.a()).c);
                                    cqbdVarC.A("typeName", caltVar.n);
                                    cqbdVarC.B("useForegroundService", cangVar2.l);
                                    cqbdVarC.r();
                                    optionalOf = camsVar.h.a() ? Optional.of(new cark(((carq) camsVar.g).a)) : Optional.empty();
                                    cobl coblVar = (cobl) camsVar.k.b();
                                    camjVar2.a = calyVar2;
                                    camjVar2.b = cayyVar3;
                                    camjVar2.c = cangVar2;
                                    camjVar2.d = ejxmVarC;
                                    camjVar2.e = caltVar;
                                    camjVar2.f = optionalOf;
                                    camjVar2.j = 3;
                                    if (coblVar.f(camjVar2) != fcylVar) {
                                        obj = calyVar2;
                                        int i2 = ((caxm) cayyVar3.a()).c;
                                        int i3 = cangVar2.d;
                                        evvpVar = cangVar2.i;
                                        if (evvpVar == null) {
                                            evvpVar = evvp.a;
                                        }
                                        long jA2 = evxc.a(evvpVar);
                                        boolean z2 = cangVar2.l;
                                        int i4 = cangVar2.h;
                                        boolean z3 = cangVar2.g;
                                        pzn pznVar = new pzn();
                                        pznVar.g("account_id", i3);
                                        pznVar.h("restore_start_time_millis", jA2);
                                        pznVar.f("use_foreground_service", z2);
                                        cajn cajnVar4 = new cajn(i4, z3, i2, pznVar.a(), i3);
                                        cqbd cqbdVarC2 = b.c();
                                        cqbdVarC2.I("Created restore context.");
                                        cqbdVarC2.A("workData", cajnVar4.c);
                                        cqbdVarC2.r();
                                        String str = cangVar2.f;
                                        str.getClass();
                                        camjVar2.a = obj;
                                        camjVar2.b = cangVar2;
                                        camjVar2.c = ejxmVarC;
                                        camjVar2.d = caltVar;
                                        camjVar2.e = optionalOf;
                                        camjVar2.f = cajnVar4;
                                        camjVar2.j = 4;
                                        objB2 = caltVar.b(str, optionalOf, cajnVar4, camjVar2);
                                        if (objB2 != fcylVar) {
                                            ejxmVar2 = ejxmVarC;
                                            cangVar4 = cangVar2;
                                            caltVar2 = caltVar;
                                            optional = optionalOf;
                                            cajnVar = cajnVar4;
                                            caktVar = (cakt) objB2;
                                            if (camsVar.h.a() && optional.isPresent()) {
                                                carl carlVar = camsVar.g;
                                                cark carkVar = (cark) optional.get();
                                                camjVar2.a = obj;
                                                camjVar2.b = cangVar4;
                                                camjVar2.c = ejxmVar2;
                                                camjVar2.d = caltVar2;
                                                camjVar2.e = optional;
                                                camjVar2.f = cajnVar;
                                                camjVar2.g = caktVar;
                                                camjVar2.j = 5;
                                                break;
                                            }
                                            cajnVar2 = cajnVar;
                                            caktVar2 = caktVar;
                                            optional2 = optional;
                                            caltVar3 = caltVar2;
                                            cangVar5 = cangVar4;
                                            ejxmVar3 = ejxmVar2;
                                            obj2 = obj;
                                            zA = camsVar.l.a();
                                            cams camsVar2 = camsVar;
                                            camsVar2 = camsVar;
                                            if (zA && ejxmVar3 != null) {
                                                caksVar = !(caktVar2 instanceof caks) ? (caks) caktVar2 : null;
                                                if ((caksVar == null ? caksVar.a : null) instanceof CancellationException) {
                                                    fcyh fcyhVarA = eicg.a(camsVar.j);
                                                    cami camiVar = new cami(null, this, caltVar3, ejxmVar3, cangVar5);
                                                    camsVar2 = this;
                                                    camjVar2.a = obj2;
                                                    camjVar2.b = cangVar5;
                                                    camjVar2.c = optional2;
                                                    camjVar2.d = cajnVar2;
                                                    camjVar2.e = caktVar2;
                                                    camjVar2.f = null;
                                                    camjVar2.g = null;
                                                    camjVar2.j = 6;
                                                    break;
                                                } else {
                                                    b.p("Hit cancellation exception skip the logging");
                                                    camsVar2 = camsVar;
                                                }
                                            }
                                            caktVar3 = caktVar2;
                                            cajnVar3 = cajnVar2;
                                            optional3 = optional2;
                                            r1 = camsVar2;
                                            ?? r2 = obj2;
                                            cqce cqceVar2 = b;
                                            cqbd cqbdVarC3 = cqceVar2.c();
                                            cqbdVarC3.I("Page restore completed");
                                            Class<?> cls = caktVar3.getClass();
                                            int i5 = fdcj.a;
                                            cqbdVarC3.A("outcome", new fdbi(cls).c());
                                            cqbdVarC3.r();
                                            if (caktVar3 instanceof cakp) {
                                                cang cangVar7 = cangVar5;
                                                if (caktVar3 instanceof cakr) {
                                                    canf canfVar2 = (canf) cangVar7.toBuilder();
                                                    canfVar2.getClass();
                                                    calw.f(((cakr) caktVar3).a, canfVar2);
                                                    return cbcw.j(ekfv.a(fcva.b(i(calw.a(canfVar2)))));
                                                }
                                                if (!(caktVar3 instanceof caks)) {
                                                    if (caktVar3 instanceof cakq) {
                                                        return cbcw.l(((cakq) caktVar3).a);
                                                    }
                                                    throw new fctg();
                                                }
                                                Exception exc = ((caks) caktVar3).a;
                                                cbcv cbcvVarH = caxq.h();
                                                cbcvVarH.b(false);
                                                cbcvVarH.c(true);
                                                cbcvVarH.d(false);
                                                ((caxp) cbcvVarH).b = exc;
                                                return cbcvVarH.a();
                                            }
                                            pzs pzsVar = cajnVar3.c;
                                            camjVar2.a = null;
                                            camjVar2.b = null;
                                            camjVar2.c = null;
                                            camjVar2.d = null;
                                            camjVar2.e = null;
                                            camjVar2.f = null;
                                            camjVar2.g = null;
                                            camjVar2.j = 7;
                                            if (cangVar5.k.size() > 0) {
                                                cqceVar2.p("Starting to restore next type");
                                                if (r1.h.a()) {
                                                    final fdap fdapVar = new fdap() { // from class: cama
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // defpackage.fdap
                                                        public final Object invoke(Object obj3) {
                                                            cark carkVar2 = (cark) obj3;
                                                            carkVar2.getClass();
                                                            String str2 = carkVar2.d;
                                                            evvp evvpVar3 = cangVar5.j;
                                                            if (evvpVar3 == null) {
                                                                evvpVar3 = evvp.a;
                                                            }
                                                            cams camsVar3 = this.a;
                                                            evvpVar3.getClass();
                                                            camsVar3.g(str2, evvpVar3, carkVar2.f);
                                                            return fctx.a;
                                                        }
                                                    };
                                                    optional3.ifPresent(new Consumer() { // from class: camb
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // java.util.function.Consumer
                                                        /* renamed from: accept */
                                                        public final void z(Object obj3) {
                                                            fctc fctcVar = cams.a;
                                                            fdapVar.invoke(obj3);
                                                        }

                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                                            return Consumer$CC.$default$andThen(this, consumer);
                                                        }
                                                    });
                                                }
                                                objB = r1.e(cangVar5, camjVar2);
                                            } else {
                                                objB = r1.b(r2, cangVar5, optional3, pzsVar, camjVar2);
                                            }
                                            if (objB != fcylVar) {
                                                return objB;
                                            }
                                        }
                                    }
                                }
                                return fcylVar;
                            } catch (Throwable th2) {
                                th = th2;
                                closeable = eieuVarH;
                                th = th;
                                try {
                                    throw th;
                                } catch (Throwable th3) {
                                    fczl.a(closeable, th);
                                    throw th3;
                                }
                            }
                        }
                    }
                    cangVar2 = cangVar6;
                    cayyVar3 = cayyVar2;
                    Map mapHe2 = calyVar2.he();
                    cankVarB = cank.b(cangVar2.e);
                    if (cankVarB == null) {
                    }
                    caltVar = (calt) mapHe2.get(Integer.valueOf(cankVarB.g));
                    if (caltVar != null) {
                    }
                }
                break;
            case 1:
                cangVar6 = (cang) camjVar2.c;
                cayyVar2 = (cayy) camjVar2.b;
                ?? r4 = camjVar2.a;
                fctl.b(objB2);
                objA = objB2;
                calyVar2 = r4;
                cbcw cbcwVar = (cbcw) objA;
                if (cbcwVar != null) {
                    return cbcwVar;
                }
                if (!camsVar.l.a()) {
                }
                if (camt.a(cangVar6)) {
                }
                cangVar2 = cangVar6;
                cayyVar3 = cayyVar2;
                Map mapHe22 = calyVar2.he();
                cankVarB = cank.b(cangVar2.e);
                if (cankVarB == null) {
                }
                caltVar = (calt) mapHe22.get(Integer.valueOf(cankVarB.g));
                if (caltVar != null) {
                }
                break;
            case 2:
                closeable = (Closeable) camjVar2.e;
                ejxmVar = (ejxm) camjVar2.d;
                cangVar3 = (cang) camjVar2.c;
                cayyVar4 = (cayy) camjVar2.b;
                ?? r11 = camjVar2.a;
                try {
                    fctl.b(objB2);
                    calyVar3 = r11;
                    fczl.a(closeable, null);
                    calyVar2 = calyVar3;
                    cayyVar3 = cayyVar4;
                    cangVar2 = cangVar3;
                    ejxmVarC = ejxmVar;
                    Map mapHe222 = calyVar2.he();
                    cankVarB = cank.b(cangVar2.e);
                    if (cankVarB == null) {
                    }
                    caltVar = (calt) mapHe222.get(Integer.valueOf(cankVarB.g));
                    if (caltVar != null) {
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th = th;
                    throw th;
                }
                break;
            case 3:
                optionalOf = (Optional) camjVar2.f;
                caltVar = (calt) camjVar2.e;
                ejxmVarC = (ejxm) camjVar2.d;
                cangVar2 = (cang) camjVar2.c;
                cayyVar3 = (cayy) camjVar2.b;
                obj = camjVar2.a;
                fctl.b(objB2);
                int i22 = ((caxm) cayyVar3.a()).c;
                int i32 = cangVar2.d;
                evvpVar = cangVar2.i;
                if (evvpVar == null) {
                }
                long jA22 = evxc.a(evvpVar);
                boolean z22 = cangVar2.l;
                int i42 = cangVar2.h;
                boolean z32 = cangVar2.g;
                pzn pznVar2 = new pzn();
                pznVar2.g("account_id", i32);
                pznVar2.h("restore_start_time_millis", jA22);
                pznVar2.f("use_foreground_service", z22);
                cajn cajnVar42 = new cajn(i42, z32, i22, pznVar2.a(), i32);
                cqbd cqbdVarC22 = b.c();
                cqbdVarC22.I("Created restore context.");
                cqbdVarC22.A("workData", cajnVar42.c);
                cqbdVarC22.r();
                String str2 = cangVar2.f;
                str2.getClass();
                camjVar2.a = obj;
                camjVar2.b = cangVar2;
                camjVar2.c = ejxmVarC;
                camjVar2.d = caltVar;
                camjVar2.e = optionalOf;
                camjVar2.f = cajnVar42;
                camjVar2.j = 4;
                objB2 = caltVar.b(str2, optionalOf, cajnVar42, camjVar2);
                if (objB2 != fcylVar) {
                }
                return fcylVar;
            case 4:
                cajnVar = (cajn) camjVar2.f;
                optional = (Optional) camjVar2.e;
                calt caltVar4 = (calt) camjVar2.d;
                ejxm ejxmVar5 = (ejxm) camjVar2.c;
                cang cangVar8 = (cang) camjVar2.b;
                obj = camjVar2.a;
                fctl.b(objB2);
                caltVar2 = caltVar4;
                cangVar4 = cangVar8;
                ejxmVar2 = ejxmVar5;
                caktVar = (cakt) objB2;
                if (camsVar.h.a()) {
                    carl carlVar2 = camsVar.g;
                    cark carkVar2 = (cark) optional.get();
                    camjVar2.a = obj;
                    camjVar2.b = cangVar4;
                    camjVar2.c = ejxmVar2;
                    camjVar2.d = caltVar2;
                    camjVar2.e = optional;
                    camjVar2.f = cajnVar;
                    camjVar2.g = caktVar;
                    camjVar2.j = 5;
                    break;
                }
                cajnVar2 = cajnVar;
                caktVar2 = caktVar;
                optional2 = optional;
                caltVar3 = caltVar2;
                cangVar5 = cangVar4;
                ejxmVar3 = ejxmVar2;
                obj2 = obj;
                zA = camsVar.l.a();
                cams camsVar22 = camsVar;
                camsVar22 = camsVar;
                if (zA) {
                    if (!(caktVar2 instanceof caks)) {
                    }
                    if ((caksVar == null ? caksVar.a : null) instanceof CancellationException) {
                    }
                }
                caktVar3 = caktVar2;
                cajnVar3 = cajnVar2;
                optional3 = optional2;
                r1 = camsVar22;
                ?? r22 = obj2;
                cqce cqceVar22 = b;
                cqbd cqbdVarC32 = cqceVar22.c();
                cqbdVarC32.I("Page restore completed");
                Class<?> cls2 = caktVar3.getClass();
                int i52 = fdcj.a;
                cqbdVarC32.A("outcome", new fdbi(cls2).c());
                cqbdVarC32.r();
                if (caktVar3 instanceof cakp) {
                }
                break;
            case 5:
                ?? r0 = camjVar2.g;
                cajn cajnVar5 = (cajn) camjVar2.f;
                Optional optional4 = (Optional) camjVar2.e;
                calt caltVar5 = (calt) camjVar2.d;
                ejxm ejxmVar6 = (ejxm) camjVar2.c;
                cang cangVar9 = (cang) camjVar2.b;
                Object obj3 = camjVar2.a;
                fctl.b(objB2);
                caktVar2 = r0;
                cajnVar2 = cajnVar5;
                optional2 = optional4;
                caltVar3 = caltVar5;
                ejxmVar3 = ejxmVar6;
                cangVar5 = cangVar9;
                obj2 = obj3;
                zA = camsVar.l.a();
                cams camsVar222 = camsVar;
                camsVar222 = camsVar;
                if (zA) {
                }
                caktVar3 = caktVar2;
                cajnVar3 = cajnVar2;
                optional3 = optional2;
                r1 = camsVar222;
                ?? r222 = obj2;
                cqce cqceVar222 = b;
                cqbd cqbdVarC322 = cqceVar222.c();
                cqbdVarC322.I("Page restore completed");
                Class<?> cls22 = caktVar3.getClass();
                int i522 = fdcj.a;
                cqbdVarC322.A("outcome", new fdbi(cls22).c());
                cqbdVarC322.r();
                if (caktVar3 instanceof cakp) {
                }
                break;
            case 6:
                caktVar3 = (cakt) camjVar2.e;
                cajnVar3 = (cajn) camjVar2.d;
                optional3 = (Optional) camjVar2.c;
                cangVar5 = (cang) camjVar2.b;
                obj2 = camjVar2.a;
                fctl.b(objB2);
                r1 = camsVar;
                ?? r2222 = obj2;
                cqce cqceVar2222 = b;
                cqbd cqbdVarC3222 = cqceVar2222.c();
                cqbdVarC3222.I("Page restore completed");
                Class<?> cls222 = caktVar3.getClass();
                int i5222 = fdcj.a;
                cqbdVarC3222.A("outcome", new fdbi(cls222).c());
                cqbdVarC3222.r();
                if (caktVar3 instanceof cakp) {
                }
                break;
            case 7:
                fctl.b(objB2);
                return objB2;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(cang cangVar, fcxy fcxyVar) throws Throwable {
        caml camlVar;
        cang cangVarA;
        if (fcxyVar instanceof caml) {
            camlVar = (caml) fcxyVar;
            int i = camlVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                camlVar.c = i - Integer.MIN_VALUE;
            } else {
                camlVar = new caml(this, fcxyVar);
            }
        }
        Object obj = camlVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = camlVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            canf canfVar = (canf) cangVar.toBuilder();
            canfVar.getClass();
            calw.i((cank) fcva.N(calw.b(canfVar)), canfVar);
            List<cank> listSubList = calw.b(canfVar).subList(1, calw.b(canfVar).a());
            calw.b(canfVar);
            canfVar.copyOnWrite();
            ((cang) canfVar.instance).k = cang.emptyIntList();
            for (cank cankVar : listSubList) {
                calw.b(canfVar);
                calw.k(cankVar, canfVar);
            }
            calw.f("", canfVar);
            evvp evvpVarC = evxc.c(this.d.f().toEpochMilli());
            evvpVarC.getClass();
            calw.g(evvpVarC, canfVar);
            cangVarA = calw.a(canfVar);
            cank cankVarB = cank.b(cangVarA.e);
            if (cankVarB == null) {
                cankVarB = cank.NONE;
            }
            int iOrdinal = cankVarB.ordinal();
            emec emecVar = iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? iOrdinal != 5 ? emec.UNSPECIFIED_STAGE : emec.RESTORE_MESSAGE : emec.RESTORE_CONVERSATION : emec.RESTORE_PARTICIPANT : emec.RESTORE_ENCRYPTION_KEY;
            if (emecVar != emec.UNSPECIFIED_STAGE) {
                fcyh fcyhVarA = eicg.a(this.j);
                camk camkVar = new camk(null, this, emecVar);
                camlVar.d = cangVarA;
                camlVar.c = 1;
                if (fdin.a(fcyhVarA, camkVar, camlVar) == fcylVar) {
                    return fcylVar;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cangVarA = camlVar.d;
            fctl.b(obj);
        }
        return cbcw.j(ekfv.a(fcva.b(i(cangVarA))));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0110, code lost:
    
        if (defpackage.fdin.a(r9, r0, r6) != r7) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(caly calyVar, fcxy fcxyVar) throws Throwable {
        camr camrVar;
        caly calyVar2;
        fdkf fdkfVar;
        fdkf fdkfVar2;
        Object objC;
        Integer num;
        fdkf fdkfVar3;
        Object objC2;
        Integer num2;
        Integer num3;
        if (fcxyVar instanceof camr) {
            camrVar = (camr) fcxyVar;
            int i = camrVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                camrVar.e = i - Integer.MIN_VALUE;
            } else {
                camrVar = new camr(this, fcxyVar);
            }
        }
        camr camrVar2 = camrVar;
        Object objC3 = camrVar2.c;
        fcyl fcylVar = fcyl.a;
        int i2 = camrVar2.e;
        if (i2 == 0) {
            fctl.b(objC3);
            fdjx fdjxVar = this.p;
            fcyi fcyiVar = fcyi.a;
            fdkf fdkfVarB = fdin.b(fdjxVar, eicg.a(fcyiVar), fdjz.a, new camm(null, this));
            calyVar2 = calyVar;
            camrVar2.a = calyVar2;
            camrVar2.e = 1;
            objC3 = fdkfVarB.c(camrVar2);
            if (objC3 != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 == 1) {
            calyVar2 = (caly) camrVar2.a;
            fctl.b(objC3);
        } else {
            if (i2 == 2) {
                fdkfVar = (fdkf) camrVar2.b;
                fdkfVar2 = (fdkf) camrVar2.a;
                fctl.b(objC3);
                Integer num4 = (Integer) objC3;
                camrVar2.a = fdkfVar;
                camrVar2.b = num4;
                camrVar2.e = 3;
                objC = fdkfVar2.c(camrVar2);
                if (objC != fcylVar) {
                    fdkf fdkfVar4 = fdkfVar;
                    num = num4;
                    objC3 = objC;
                    fdkfVar3 = fdkfVar4;
                    Integer num5 = (Integer) objC3;
                    camrVar2.a = num;
                    camrVar2.b = num5;
                    camrVar2.e = 4;
                    objC2 = fdkfVar3.c(camrVar2);
                    if (objC2 != fcylVar) {
                    }
                }
                return fcylVar;
            }
            if (i2 == 3) {
                num = (Integer) camrVar2.b;
                fdkfVar3 = (fdkf) camrVar2.a;
                fctl.b(objC3);
                Integer num52 = (Integer) objC3;
                camrVar2.a = num;
                camrVar2.b = num52;
                camrVar2.e = 4;
                objC2 = fdkfVar3.c(camrVar2);
                if (objC2 != fcylVar) {
                    num2 = num52;
                    objC3 = objC2;
                    num3 = num;
                    fcyh fcyhVarA = eicg.a(this.o);
                    camq camqVar = new camq(null, this, num3, num2, (Integer) objC3);
                    camrVar2.a = null;
                    camrVar2.b = null;
                    camrVar2.e = 5;
                }
                return fcylVar;
            }
            if (i2 != 4) {
                if (i2 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objC3);
                return fctx.a;
            }
            Integer num6 = (Integer) camrVar2.b;
            num3 = (Integer) camrVar2.a;
            fctl.b(objC3);
            num2 = num6;
            fcyh fcyhVarA2 = eicg.a(this.o);
            camq camqVar2 = new camq(null, this, num3, num2, (Integer) objC3);
            camrVar2.a = null;
            camrVar2.b = null;
            camrVar2.e = 5;
        }
        fdjx fdjxVar2 = this.p;
        evvp evvpVar = (evvp) objC3;
        fcyi fcyiVar2 = fcyi.a;
        fdjz fdjzVar = fdjz.a;
        fdkf fdkfVarB2 = fdin.b(fdjxVar2, eicg.a(fcyiVar2), fdjzVar, new camn(null, this, evvpVar, calyVar2));
        fdkf fdkfVarB3 = fdin.b(fdjxVar2, eicg.a(fcyiVar2), fdjzVar, new camo(null, this, evvpVar, calyVar2));
        fdkf fdkfVarB4 = fdin.b(fdjxVar2, eicg.a(fcyiVar2), fdjzVar, new camp(null, this, evvpVar, calyVar2));
        camrVar2.a = fdkfVarB3;
        camrVar2.b = fdkfVarB4;
        camrVar2.e = 2;
        Object objC4 = fdkfVarB2.c(camrVar2);
        if (objC4 != fcylVar) {
            fdkfVar = fdkfVarB4;
            objC3 = objC4;
            fdkfVar2 = fdkfVarB3;
            Integer num42 = (Integer) objC3;
            camrVar2.a = fdkfVar;
            camrVar2.b = num42;
            camrVar2.e = 3;
            objC = fdkfVar2.c(camrVar2);
            if (objC != fcylVar) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(String str, evvp evvpVar, int i) {
        if (evvpVar.isInitialized()) {
            long epochMilli = this.d.f().toEpochMilli() - evxc.a(evvpVar);
            if (epochMilli > 0) {
                this.g.b("\n=== " + str + " phase End. Time: " + (epochMilli / 1000) + "(s). Size: " + i + ". Speed: " + ((i * 60000) / epochMilli) + "/minute.\n");
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean h() {
        return this.n.a();
    }
}
