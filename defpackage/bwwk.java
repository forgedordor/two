package defpackage;

import android.content.Context;
import android.content.Intent;
import android.provider.Telephony;
import android.text.TextUtils;
import com.google.android.apps.messaging.shared.datamodel.action.FixupMessageStatusOnStartupAction;
import com.google.android.apps.messaging.shared.datamodel.action.common.Action;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.gms.common.Feature;
import com.google.android.gms.gmscompliance.GmsDeviceComplianceResponse;
import com.google.android.gms.gmscompliance.IGmsDeviceComplianceService;
import com.google.android.gms.gmscompliance.ui.UncertifiedDeviceActivity;
import com.google.common.util.concurrent.ListenableFuture;
import j$.time.Instant;
import j$.util.Optional;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bwwk implements bwwe {
    public final fcsu b;
    public final fcsu c;
    public final fcsu d;
    public final eigp e;
    public final ejxr f;
    private final Context h;
    private final cqbm i;
    private final fcsu j;
    private final fcsu k;
    private final fcsu l;
    private final fcsu m;
    private final fcsu n;
    private final fcsu o;
    private final fcsu p;
    private final fcsu q;
    private final egpm r;
    private final fcsu s;
    private final fcsu t;
    private final fcsu u;
    private final fcsu v;
    private final AtomicReference w = new AtomicReference(barn.a);
    private final AtomicBoolean x = new AtomicBoolean(false);
    private static final cqce g = cqce.g("BugleDataModel", "DataModelImpl");
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/datamodel/impl/DataModelImpl");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bwwk(Context context, final eosc eoscVar, cqbm cqbmVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, fcsu fcsuVar9, fcsu fcsuVar10, fcsu fcsuVar11, fcsu fcsuVar12, fcsu fcsuVar13, fcsu fcsuVar14, egpm egpmVar, eigp eigpVar, fcsu fcsuVar15, fcsu fcsuVar16, fcsu fcsuVar17, final eygg eyggVar, fcsu fcsuVar18, fcsu fcsuVar19, fcsu fcsuVar20, fcsu fcsuVar21) {
        this.h = context;
        this.i = cqbmVar;
        this.j = fcsuVar;
        this.k = fcsuVar2;
        this.l = fcsuVar3;
        this.m = fcsuVar4;
        this.n = fcsuVar5;
        this.o = fcsuVar7;
        this.b = fcsuVar8;
        this.c = fcsuVar10;
        this.d = fcsuVar11;
        this.p = fcsuVar13;
        this.q = fcsuVar14;
        this.r = egpmVar;
        this.e = eigpVar;
        this.s = fcsuVar15;
        this.t = fcsuVar16;
        this.u = fcsuVar17;
        this.v = fcsuVar18;
        final bwwm bwwmVar = new bwwm(fcsuVar8, fcsuVar19, fcsuVar12, fcsuVar9, fcsuVar6, fcsuVar20, fcsuVar21);
        this.f = ejxx.a(new ejxr() { // from class: bwwf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                final bwwm bwwmVar2 = bwwmVar;
                return new auwp(new eooy() { // from class: bwwg
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eooy
                    public final ListenableFuture a() {
                        bwwm bwwmVar3 = bwwmVar2;
                        ((ains) bwwmVar3.g.b()).c("Bugle.Datamodel.SubscriptionChanged.CallbackEvent.Count");
                        ekrg ekrgVar = bwwk.a;
                        ekrw ekrwVarH = ekrgVar.h();
                        ekrz ekrzVar = eksq.a;
                        ekrwVarH.X(ekrzVar, "BugleDataModel");
                        ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/datamodel/impl/DataModelImpl", "scheduleCountryCodeDetectorAction", 299, "DataModelImpl.java")).q("Scheduling country code detector action, because a subscription changed its state.");
                        ((axms) bwwmVar3.a.b()).b().E(((Long) bwwmVar3.b.b()).longValue());
                        final cmum cmumVar = (cmum) bwwmVar3.c.b();
                        final cmup cmupVar = (cmup) bwwmVar3.d.b();
                        eiju eijuVarF = eijx.f(new Runnable() { // from class: cmuk
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.lang.Runnable
                            public final void run() {
                                cmumVar.c(cmupVar);
                            }
                        }, cmumVar.c);
                        ekrw ekrwVarH2 = ekrgVar.h();
                        ekrwVarH2.X(ekrzVar, "BugleDataModel");
                        ((ekrd) ((ekrd) ekrwVarH2).h("com/google/android/apps/messaging/shared/datamodel/impl/DataModelImpl", "scheduleSelfParticipantsRefreshAction", 309, "DataModelImpl.java")).q("Scheduling self participants refresh action, because a subscription changed its state.");
                        ((ayge) bwwmVar3.e.b()).b().E(((Long) bwwmVar3.f.b()).longValue());
                        return eijuVarF;
                    }
                }, eoscVar);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean h() {
        return ((Optional) ((eyig) this.l).a).isPresent();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bwwe
    public final aymn a() {
        return (aymn) this.m.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bwwe
    public final void b() {
        if (!h() && ((crnp) this.t.b()).d()) {
            if (craf.i(this.h)) {
                bwwn bwwnVar = (bwwn) this.u.b();
                ((egxv) bwwnVar.a.b()).d(Telephony.MmsSms.CONTENT_URI, true, bwwnVar);
                ((cmqf) this.n.b()).l(enqq.SECONDARY_USER_SYNC);
            } else {
                bwwn bwwnVar2 = (bwwn) this.u.b();
                ((egxv) bwwnVar2.a.b()).e(bwwnVar2);
                cpik cpikVar = (cpik) this.p.b();
                auvw.k(cpikVar.c, null, null, new cpij(cpikVar, null), 3);
            }
        }
        final cdmb cdmbVar = (cdmb) this.s.b();
        final dzub dzubVarA = ((ajfo) cdmbVar.d.b()).a();
        ddaj ddajVar = cdmbVar.f;
        final defr defrVar = new defr();
        final ddaq ddaqVar = (ddaq) ddajVar;
        ddaqVar.b.execute(new Runnable() { // from class: ddap
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                ejwi ejwiVarJ;
                ddaq.a.g("start reading cache", new Object[0]);
                ddaq ddaqVar2 = ddaqVar;
                dday ddayVar = ddaqVar2.c.a;
                long jNanoTime = System.nanoTime();
                ejwi ejwiVarA = ddayVar.a();
                if (ejwiVarA.g()) {
                    etzn etznVar = (etzn) ejwiVarA.c();
                    try {
                        etzm etzmVar = (etzm) evsn.parseFrom(etzm.a, etznVar.c, evrr.a());
                        long seconds = TimeUnit.MILLISECONDS.toSeconds(Instant.now().toEpochMilli());
                        evvp evvpVar = etzmVar.f;
                        if (evvpVar == null) {
                            evvpVar = evvp.a;
                        }
                        ejwiVarJ = seconds >= evvpVar.b ? ejud.a : ejwi.j(etznVar);
                    } catch (evtj unused) {
                        ejwiVarJ = ejud.a;
                    }
                } else {
                    ejwiVarJ = ejud.a;
                }
                final defr defrVar2 = defrVar;
                ddak ddakVarA = ddba.a(ejwiVarJ);
                double dNanoTime = System.nanoTime() - jNanoTime;
                ddbn ddbnVar = ddaq.a;
                ddbnVar.g("finished reading cache in %f ms", Double.valueOf(dNanoTime / 1000000.0d));
                if (ddakVarA.b()) {
                    ddbnVar.g("responding based on cache", new Object[0]);
                    defrVar2.d(ddakVarA);
                }
                final ddbm ddbmVar = ddaqVar2.d;
                eooy eooyVar = new eooy() { // from class: ddal
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eooy
                    public final ListenableFuture a() {
                        final ddbm ddbmVar2 = ddbmVar;
                        return eork.n(new eooy() { // from class: ddbd
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.eooy
                            public final ListenableFuture a() {
                                dciz dcizVar = new dciz();
                                dcizVar.a = new dcir() { // from class: ddbu
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.dcir
                                    public final void a(Object obj, Object obj2) {
                                        ddbt ddbtVar = (ddbt) obj;
                                        int i = ddby.a;
                                        ddbw ddbwVar = new ddbw((defr) obj2);
                                        IGmsDeviceComplianceService iGmsDeviceComplianceService = (IGmsDeviceComplianceService) ddbtVar.w();
                                        Context context = ddbtVar.c;
                                        iGmsDeviceComplianceService.getGmsDeviceCompliance(ddbwVar, ddlh.a());
                                    }
                                };
                                dcizVar.b = new Feature[]{ddaf.a};
                                dcizVar.b();
                                dcizVar.c = 13801;
                                dcja dcjaVarA = dcizVar.a();
                                final ddbm ddbmVar3 = ddbmVar2;
                                eoqt eoqtVarT = eoqt.t(drgi.a(((dcfm) ddbmVar3.d).j(dcjaVarA)));
                                ejvr ejvrVar = new ejvr() { // from class: ddbl
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.ejvr
                                    public final Object apply(Object obj) {
                                        return ejwi.j((GmsDeviceComplianceResponse) obj);
                                    }
                                };
                                Executor executor = ddbmVar3.c;
                                return eooq.g(eooh.f(eooq.f(eoqtVarT, ejvrVar, executor), Exception.class, new ejvr() { // from class: ddbb
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.ejvr
                                    public final Object apply(Object obj) {
                                        ddbm.a.f("apk call failed", (Exception) obj, new Object[0]);
                                        return ejud.a;
                                    }
                                }, executor), new eooz() { // from class: ddbc
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
                                    @Override // defpackage.eooz
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                    */
                                    public final ListenableFuture a(Object obj) {
                                        ejwi ejwiVarJ2;
                                        final ejwi ejwiVar = (ejwi) obj;
                                        if (ejwiVar.g()) {
                                            GmsDeviceComplianceResponse gmsDeviceComplianceResponse = (GmsDeviceComplianceResponse) ejwiVar.c();
                                            long j = ddba.a;
                                            byte[] bArr = gmsDeviceComplianceResponse.f;
                                            if (bArr != null) {
                                                try {
                                                    ejwiVarJ2 = ejwi.j((etzn) evsn.parseFrom(etzn.a, bArr, evrr.a()));
                                                } catch (evtj unused2) {
                                                }
                                            } else {
                                                ejwiVarJ2 = ejud.a;
                                            }
                                        }
                                        final ddbm ddbmVar4 = ddbmVar3;
                                        ddbs ddbsVar = ddbmVar4.e;
                                        Long l = (Long) ((ejwi) ddbsVar.c.get()).e(0L);
                                        l.longValue();
                                        final ddbr ddbrVar = new ddbr(ddbsVar.a, new ddlz(ejwi.j(l), ejud.a));
                                        return (ListenableFuture) ddbm.a(ejwiVarJ2, new ejwm() { // from class: ddbi
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            /* JADX WARN: Removed duplicated region for block: B:24:0x00b9  */
                                            /* JADX WARN: Removed duplicated region for block: B:29:0x00d6  */
                                            /* JADX WARN: Removed duplicated region for block: B:30:0x00e6  */
                                            /* JADX WARN: Removed duplicated region for block: B:68:0x0191  */
                                            /* JADX WARN: Removed duplicated region for block: B:72:0x01a6 A[RETURN] */
                                            /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
                                            @Override // defpackage.ejwm
                                            /*
                                                Code decompiled incorrectly, please refer to instructions dump.
                                            */
                                            public final boolean a(Object obj2) {
                                                boolean z;
                                                ddmo ddmoVarC;
                                                etzm etzmVar2;
                                                ddma ddmaVar;
                                                long j2;
                                                ddma ddmaVar2;
                                                ejwi ejwiVarJ3;
                                                etzn etznVar2 = (etzn) obj2;
                                                ddbn ddbnVar2 = ddbm.a;
                                                if (!((Boolean) ddbm.a(ddba.b(etznVar2), new ejwm() { // from class: ddbe
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.ejwm
                                                    public final boolean a(Object obj3) {
                                                        return (((etzm) obj3).b & 16) != 0;
                                                    }
                                                }).b(new ejvr() { // from class: ddbf
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.ejvr
                                                    public final Object apply(Object obj3) {
                                                        etzp etzpVar = ((etzm) obj3).g;
                                                        return etzpVar == null ? etzp.a : etzpVar;
                                                    }
                                                }).b(new ejvr() { // from class: ddbg
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.ejvr
                                                    public final Object apply(Object obj3) {
                                                        return Boolean.valueOf(1 == (((etzp) obj3).b & 1));
                                                    }
                                                }).e(false)).booleanValue()) {
                                                    return false;
                                                }
                                                ddmf ddmfVar = ddbrVar.get();
                                                ddmm ddmmVar = ddbm.b;
                                                ddmk ddmkVar = new ddmk();
                                                try {
                                                    etzmVar2 = (etzm) evsn.parseFrom(etzm.a, etznVar2.c, evrr.a());
                                                    if ((etzmVar2.b & 1) != 0) {
                                                        ddmkVar.c = ejwi.j(etzmVar2.c);
                                                    }
                                                    ddmaVar = (ddma) ddmfVar;
                                                    j2 = ddmaVar.c;
                                                } catch (evtj unused3) {
                                                    z = false;
                                                    ddmoVarC = ddmkVar.c(1);
                                                }
                                                if ((etzmVar2.b & 4) != 0) {
                                                    evvp evvpVar2 = etzmVar2.e;
                                                    if (evvpVar2 == null) {
                                                        evvpVar2 = evvp.a;
                                                    }
                                                    ddmj ddmjVar = (ddmj) ddmmVar;
                                                    long j3 = ddmjVar.a;
                                                    long millis = TimeUnit.DAYS.toMillis(-30L);
                                                    long j4 = ddmjVar.b;
                                                    z = false;
                                                    ddmaVar2 = ddmaVar;
                                                    if (ddmp.a(evvpVar2, j2, millis, TimeUnit.DAYS.toMillis(3L))) {
                                                        if ((etzmVar2.b & 8) == 0) {
                                                            ejwiVarJ3 = ejwi.j(3);
                                                        } else {
                                                            evvp evvpVar3 = etzmVar2.f;
                                                            if (evvpVar3 == null) {
                                                                evvpVar3 = evvp.a;
                                                            }
                                                            evvp evvpVar4 = evvpVar3;
                                                            long millis2 = TimeUnit.DAYS.toMillis(0L);
                                                            long j5 = ddmjVar.c;
                                                            if (ddmp.a(evvpVar4, j2, millis2, TimeUnit.DAYS.toMillis(30L))) {
                                                                ejwiVarJ3 = ejud.a;
                                                            }
                                                        }
                                                        if (((ddml) ddmoVarC).a.g()) {
                                                            return true;
                                                        }
                                                        return z;
                                                    }
                                                    if (ejwiVarJ3.g()) {
                                                        int i = etzmVar2.b;
                                                        if ((i & 32) == 0 || (i & 16) == 0) {
                                                            ddmoVarC = ddmkVar.c(4);
                                                        } else {
                                                            etzf etzfVar = etzmVar2.h;
                                                            if (etzfVar == null) {
                                                                etzfVar = etzf.a;
                                                            }
                                                            etzp etzpVar = etzmVar2.g;
                                                            if (etzpVar == null) {
                                                                etzpVar = etzp.a;
                                                            }
                                                            ddma ddmaVar3 = ddmaVar2;
                                                            ddlx ddlxVar = (ddlx) ddmaVar3.a;
                                                            if (ddlxVar.a.equals(etzfVar.b)) {
                                                                if (ddlxVar.b.equals(etzfVar.c)) {
                                                                    if (ddlxVar.c.equals(etzfVar.d)) {
                                                                        if (ddlxVar.d.equals(etzfVar.e)) {
                                                                            if (ddlxVar.e.equals(etzfVar.g)) {
                                                                                if (ddlxVar.f.equals(etzfVar.f)) {
                                                                                    if (ddlxVar.g.equals(etzfVar.h)) {
                                                                                        if (ddlxVar.h == etzfVar.i && ((Long) ((ejwt) ((ddlz) ddmaVar3.b).a).a).longValue() == etzpVar.c) {
                                                                                            if ((etzmVar2.b & 128) != 0) {
                                                                                                etzl etzlVar = etzmVar2.i;
                                                                                                if (etzlVar == null) {
                                                                                                    etzlVar = etzl.a;
                                                                                                }
                                                                                                ddmkVar.d = ejwi.j(etzlVar);
                                                                                            }
                                                                                            etzj etzjVarB = etzj.b(etzmVar2.d);
                                                                                            if (etzjVarB == null) {
                                                                                                etzjVarB = etzj.UNKNOWN;
                                                                                            }
                                                                                            ddmkVar.a = ejwi.j(etzjVarB);
                                                                                            ddmkVar.b = ejwi.j(etznVar2);
                                                                                            ddmoVarC = ddmkVar.b();
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        ddmoVarC = ddmkVar.c(((Integer) ejwiVarJ3.c()).intValue());
                                                    }
                                                    if (((ddml) ddmoVarC).a.g()) {
                                                    }
                                                } else {
                                                    z = false;
                                                    ddmaVar2 = ddmaVar;
                                                }
                                                ejwiVarJ3 = ejwi.j(2);
                                                if (ejwiVarJ3.g()) {
                                                }
                                                if (((ddml) ddmoVarC).a.g()) {
                                                }
                                            }
                                        }).b(new ejvr() { // from class: ddbj
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.ejvr
                                            public final Object apply(Object obj2) {
                                                return ddbmVar4.b((etzn) obj2);
                                            }
                                        }).d(new ejxr() { // from class: ddbk
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.ejxr
                                            public final Object get() {
                                                ejwi ejwiVar2 = ejwiVar;
                                                if (!ejwiVar2.g()) {
                                                    return eork.i(ejud.a);
                                                }
                                                GmsDeviceComplianceResponse gmsDeviceComplianceResponse2 = (GmsDeviceComplianceResponse) ejwiVar2.c();
                                                long j2 = ddba.a;
                                                evvp evvpVarC = evxc.c(Instant.now().toEpochMilli() + ddba.a);
                                                etzj etzjVar = gmsDeviceComplianceResponse2.b ? etzj.DO_NOT_ENFORCE : etzj.ENFORCE;
                                                ddbm ddbmVar5 = ddbmVar4;
                                                etzg etzgVar = (etzg) etzn.a.createBuilder();
                                                etzh etzhVar = (etzh) etzm.a.createBuilder();
                                                etzhVar.copyOnWrite();
                                                etzm etzmVar2 = (etzm) etzhVar.instance;
                                                etzmVar2.d = etzjVar.d;
                                                etzmVar2.b |= 2;
                                                etzhVar.copyOnWrite();
                                                etzm etzmVar3 = (etzm) etzhVar.instance;
                                                evvpVarC.getClass();
                                                etzmVar3.f = evvpVarC;
                                                etzmVar3.b |= 8;
                                                evqs byteString = ((etzm) etzhVar.build()).toByteString();
                                                etzgVar.copyOnWrite();
                                                etzn etznVar2 = (etzn) etzgVar.instance;
                                                etznVar2.b |= 1;
                                                etznVar2.c = byteString;
                                                return ddbmVar5.b((etzn) etzgVar.build());
                                            }
                                        });
                                    }
                                }, executor);
                            }
                        }, ddbmVar2.c);
                    }
                };
                Executor executor = ddaqVar2.b;
                defn defnVarA = drgf.a(eooq.f(eoqt.t(eork.n(eooyVar, executor)), new ejvr() { // from class: ddam
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj) {
                        return ddba.a((ejwi) obj);
                    }
                }, executor));
                defnVarA.q(executor, new defh() { // from class: ddan
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.defh
                    public final void e(Object obj) {
                        defrVar2.d((ddak) obj);
                    }
                });
                defnVarA.p(executor, new defe() { // from class: ddao
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.defe
                    public final void d(Exception exc) {
                        defrVar2.c(exc);
                    }
                });
            }
        });
        defv defvVar = defrVar.a;
        eosc eoscVar = cdmbVar.e;
        defvVar.p(eoscVar, new defe() { // from class: cdlz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.defe
            public final void d(Exception exc) {
                cdmb cdmbVar2 = cdmbVar;
                ((ains) cdmbVar2.c.b()).e("Bugle.IPCompliance.EnforcementResult.Counts", 3);
                ((ajfo) cdmbVar2.d.b()).g(dzubVarA, ajfo.v);
                cdmb.a.r("GmsDeviceCompliance API threw an exception.");
            }
        });
        defvVar.q(eoscVar, new defh() { // from class: cdma
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.defh
            public final void e(Object obj) {
                boolean zB = ((ddak) obj).b();
                cdmb cdmbVar2 = cdmbVar;
                if (zB) {
                    ((ains) cdmbVar2.c.b()).e("Bugle.IPCompliance.EnforcementResult.Counts", 1);
                    Context context = cdmbVar2.b;
                    Intent intent = new Intent(context, (Class<?>) UncertifiedDeviceActivity.class);
                    TextUtils.isEmpty(null);
                    if (!TextUtils.isEmpty(null)) {
                        intent = intent.putExtra("customBodyText", (String) null);
                    }
                    intent.putExtra("overrideNavBarColor", false);
                    intent.setFlags(268468224);
                    context.startActivity(intent);
                } else {
                    ((ains) cdmbVar2.c.b()).e("Bugle.IPCompliance.EnforcementResult.Counts", 2);
                }
                ((ajfo) cdmbVar2.d.b()).g(dzubVarA, ajfo.v);
            }
        });
        ((bxjn) this.j.b()).b();
        ((aipo) this.k.b()).f();
        ((cdpb) this.v.b()).b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bwwe
    public final void c() {
        axog axogVar = (axog) this.o.b();
        bxmv bxmvVar = (bxmv) axogVar.a.b();
        bxmvVar.getClass();
        dqsn dqsnVar = (dqsn) axogVar.b.b();
        dqsnVar.getClass();
        cogw cogwVar = (cogw) axogVar.d.b();
        cogwVar.getClass();
        fcsu fcsuVar = axogVar.f;
        new FixupMessageStatusOnStartupAction(bxmvVar, dqsnVar, axogVar.c, cogwVar, axogVar.e, fcsuVar).E(Action.t);
        ((aypv) this.q.b()).d();
        if (h()) {
            if (((Boolean) ((cczi) cmqf.a.get()).e()).booleanValue()) {
                ((cmqf) this.n.b()).l(enqq.DATA_MODEL_INIT_MICRO_APP);
            } else {
                ((cmqf) this.n.b()).h();
            }
        }
        ((cqey) this.i.a()).l(new bwwj(this));
        this.r.post(new Runnable() { // from class: bwwh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                bwwk bwwkVar = this.a;
                croc crocVar = (croc) bwwkVar.d.b();
                bwwi bwwiVar = new bwwi(bwwkVar);
                crocVar.l.addOnSubscriptionsChangedListener(bwwiVar);
                if (crocVar.k == null) {
                    crocVar.k = new ArrayList();
                }
                crocVar.k.add(bwwiVar);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bwwe
    public final void d(boolean z) {
        if (this.x.getAndSet(z) != z) {
            g.q(a.r(z, "scrolledToNewest="));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bwwe
    public final void e(ConversationIdType conversationIdType) {
        if (((ConversationIdType) this.w.getAndSet(conversationIdType)).equals(conversationIdType)) {
            return;
        }
        g.q("focusedConversation=".concat(String.valueOf(String.valueOf(conversationIdType))));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bwwe
    public final boolean f(ConversationIdType conversationIdType) {
        ConversationIdType conversationIdType2 = (ConversationIdType) this.w.get();
        return !conversationIdType2.b() && conversationIdType2.equals(conversationIdType);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bwwe
    public final boolean g(ConversationIdType conversationIdType) {
        return f(conversationIdType);
    }
}
