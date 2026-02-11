package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.ims.provisioning.config.Configuration;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chyw implements chyd {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/rcs/availability/RcsAvailabilityUpdaterLocal");
    private final crnp A;
    private final fcsu B;
    private final cebq C;
    private final dgqr D;
    private final fcsu E;
    private final ctce F;
    private final fcsu G;
    private final fcsu H;
    public final fcsu b;
    public final fcsu c;
    public final cqdx d;
    public final eosc e;
    public final dhkw f;
    public final cmlb h;
    public final fcsu i;
    public final fcsu j;
    public final fcsu k;
    private final fcsu o;
    private final Context p;
    private final fcsu q;
    private final fcsu r;
    private final chya s;
    private final fcsu t;
    private final fcsu u;
    private final fcsu v;
    private final fcsu w;
    private final fcsu x;
    private final fcsu y;
    private final apwv z;
    private final ReadWriteLock m = new ReentrantReadWriteLock();
    public Optional g = Optional.empty();
    public boolean l = false;
    private final CopyOnWriteArraySet n = new CopyOnWriteArraySet();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public chyw(Context context, fcsu fcsuVar, fcsu fcsuVar2, chya chyaVar, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, cqdx cqdxVar, fcsu fcsuVar8, eosc eoscVar, fcsu fcsuVar9, fcsu fcsuVar10, dhkw dhkwVar, fcsu fcsuVar11, cmlb cmlbVar, apwv apwvVar, fcsu fcsuVar12, crnp crnpVar, fcsu fcsuVar13, cebq cebqVar, dgqr dgqrVar, fcsu fcsuVar14, ctce ctceVar, fcsu fcsuVar15, fcsu fcsuVar16, fcsu fcsuVar17, fcsu fcsuVar18) {
        this.p = context;
        this.q = fcsuVar2;
        this.u = fcsuVar5;
        this.o = fcsuVar;
        this.i = fcsuVar12;
        this.b = fcsuVar3;
        this.t = fcsuVar4;
        this.v = fcsuVar6;
        this.c = fcsuVar7;
        this.s = chyaVar;
        this.d = cqdxVar;
        this.r = fcsuVar8;
        this.e = eoscVar;
        this.w = fcsuVar9;
        this.x = fcsuVar10;
        this.f = dhkwVar;
        this.y = fcsuVar11;
        this.h = cmlbVar;
        this.z = apwvVar;
        this.A = crnpVar;
        this.B = fcsuVar13;
        this.C = cebqVar;
        this.D = dgqrVar;
        this.E = fcsuVar14;
        this.F = ctceVar;
        this.j = fcsuVar15;
        this.G = fcsuVar16;
        this.H = fcsuVar17;
        this.k = fcsuVar18;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final eiju w() {
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BugleRcsProvisioning");
        ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/rcs/availability/RcsAvailabilityUpdaterLocal", "canReshowSuccessFuture", 941, "RcsAvailabilityUpdaterLocal.java")).H("canReshowSuccessFuture: cacheReshownStatus: %s, hasReshownSuccess: %s", dfpi.A(), this.l);
        return (dfpi.A() && this.l) ? eijx.e(false) : ((cjxi) this.y.b()).d().h(new ejvr() { // from class: cjwg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return Boolean.valueOf(((cjuu) obj).o);
            }
        }, eoqg.a).h(new ejvr() { // from class: chyv
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                this.a.l = ((Boolean) obj).booleanValue();
                return Boolean.valueOf(!r3.booleanValue());
            }
        }, this.e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chyd
    public final eiju a(final chyx chyxVar) {
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BugleRcsProvisioning");
        ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/rcs/availability/RcsAvailabilityUpdaterLocal", "updateAvailabilityForAllSimsAsync", 279, "RcsAvailabilityUpdaterLocal.java")).I("updateAvailabilityForAllSimsAsync: scheduling updateAvailabilityForRcsProvisioningId call. Hint: %s, enableWelcomePopupWithoutGoogleTos: %s, reshowSuccessPopup: %s", chyxVar, Boolean.valueOf(dfpi.O()), Boolean.valueOf(dfpi.V()));
        return (dfpi.O() && dfpi.V()) ? w().h(new ejvr() { // from class: chyh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                this.a.p(chyxVar, ((Boolean) obj).booleanValue());
                return null;
            }
        }, this.e) : eijx.f(new Runnable() { // from class: chyi
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                this.a.p(chyxVar, false);
            }
        }, this.e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chyd
    public final eiju b(final dggn dggnVar, final chyx chyxVar) {
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BugleRcsProvisioning");
        ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/rcs/availability/RcsAvailabilityUpdaterLocal", "updateAvailabilityForRcsProvisioningIdAsync", 404, "RcsAvailabilityUpdaterLocal.java")).I("updateAvailabilityForRcsProvisioningIdAsync: scheduling updateAvailabilityForRcsProvisioningId call. Hint: %s, enableWelcomePopupWithoutGoogleTos: %s, reshowSuccessPopup: %s", chyxVar, Boolean.valueOf(dfpi.O()), Boolean.valueOf(dfpi.V()));
        return (dfpi.O() && dfpi.V()) ? w().h(new ejvr() { // from class: chye
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                this.a.v(dggnVar, chyxVar, ((Boolean) obj).booleanValue());
                return null;
            }
        }, this.e) : eijx.f(new Runnable() { // from class: chyn
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                this.a.i(dggnVar, chyxVar);
            }
        }, this.e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chyd
    public final enwr c() {
        return ((chzn) this.r.b()).a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chyd
    public final enwr d(String str) {
        return ((chzn) this.r.b()).b(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:11:0x003b  */
    @Override // defpackage.chyd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final enwr e(int i) {
        String strL;
        if (i != -1) {
            fcsu fcsuVar = this.q;
            if (i == ((crny) fcsuVar.b()).f()) {
                strL = ((dhes) this.o.b()).l();
            } else {
                Optional optionalG = this.h.g(i, false);
                strL = optionalG.isPresent() ? dggo.a((dggn) optionalG.get()).a : ((crny) fcsuVar.b()).h(i).w();
            }
        }
        if (strL != null) {
            return ((chzn) this.r.b()).b(strL);
        }
        throw new IllegalStateException("Sim id is null.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chyd
    public final void f(chyy chyyVar) {
        this.g = Optional.ofNullable(chyyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chyd
    @Deprecated
    public final void h(final chyx chyxVar) {
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BugleRcsProvisioning");
        ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/rcs/availability/RcsAvailabilityUpdaterLocal", "updateAvailabilityAsync", 867, "RcsAvailabilityUpdaterLocal.java")).I("updateAvailabilityAsync: scheduling updateRcsAvailability call. Hint: %s, enableWelcomePopupWithoutGoogleTos: %s, reshowSuccessPopup: %s", chyxVar, Boolean.valueOf(dfpi.O()), Boolean.valueOf(dfpi.V()));
        if (dfpi.O() && dfpi.V()) {
            w().h(new ejvr() { // from class: chyr
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj) {
                    this.a.q(chyxVar, ((Boolean) obj).booleanValue());
                    return null;
                }
            }, this.e).k(auvh.b(), eoqg.a);
        } else {
            eijx.f(new Runnable() { // from class: chys
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.j(chyxVar);
                }
            }, this.e).k(auvh.b(), eoqg.a);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chyd
    public final void i(dggn dggnVar, chyx chyxVar) {
        v(dggnVar, chyxVar, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chyd
    @Deprecated
    public final void j(chyx chyxVar) {
        q(chyxVar, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chyd
    public final enwr k(dggn dggnVar) {
        enwr enwrVarD = d(dggo.a(dggnVar).a);
        if (enwrVarD != enwr.BUGLE_LOADING_AVAILABILITY_IN_PROGRESS) {
            return enwrVarD;
        }
        i(dggnVar, chyx.NO_HINT);
        return d(dggo.a(dggnVar).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chyd
    @Deprecated
    public final enwr l() {
        enwr enwrVarC = c();
        if (enwrVarC != enwr.BUGLE_LOADING_AVAILABILITY_IN_PROGRESS) {
            return enwrVarC;
        }
        j(chyx.NO_HINT);
        return c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chyd
    @Deprecated
    public final void m() {
        j(chyx.NO_HINT);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chyd
    public final enwr n(dggn dggnVar) {
        v(dggnVar, chyx.NO_HINT, false);
        return d(dggo.a(dggnVar).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void o(chyz chyzVar) {
        Iterator it = this.n.iterator();
        while (it.hasNext()) {
            ((chyy) it.next()).c(chyzVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void p(final chyx chyxVar, final boolean z) {
        if (!this.z.a()) {
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleRcsProvisioning");
            ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/rcs/availability/RcsAvailabilityUpdaterLocal", "updateRcsAvailabilityForDefaultCallSim", 252, "RcsAvailabilityUpdaterLocal.java")).E("updateRcsAvailabilityForDefaultCallSim: hint: %s, canReshowWelcomeMessage: %s", chyxVar, z);
            this.h.h(cmla.a).ifPresent(new Consumer() { // from class: chyj
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj) {
                    this.a.v(new dggp(((cmmh) obj).c), chyxVar, z);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            return;
        }
        ekrw ekrwVarH2 = a.h();
        ekrwVarH2.X(eksq.a, "BugleRcsProvisioning");
        ((ekrd) ((ekrd) ekrwVarH2).h("com/google/android/apps/messaging/shared/rcs/availability/RcsAvailabilityUpdaterLocal", "updateRcsAvailabilityForMultipleSims", 267, "RcsAvailabilityUpdaterLocal.java")).E("updateRcsAvailabilityForMultipleSims: hint: %s, canReshowWelcomeMessage: %s", chyxVar, z);
        Iterator it = this.h.n().iterator();
        while (it.hasNext()) {
            v((dggn) it.next(), chyxVar, z);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01ba  */
    @Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q(chyx chyxVar, boolean z) {
        enwr enwrVar;
        fcsu fcsuVar = this.w;
        enwr enwrVarC = c();
        if ((((Bundle) fcsuVar.b()).containsKey("disable_rcs") && ((Bundle) fcsuVar.b()).getBoolean("disable_rcs")) || !((cdzx) this.x.b()).c()) {
            enwrVar = enwr.DISABLED_BY_EMM;
        } else if (!((Boolean) dfaq.E().v().a()).booleanValue()) {
            enwrVar = enwr.DISABLED_VIA_FLAGS;
        } else if (!((crmx) this.u.b()).G()) {
            enwrVar = enwr.DISABLED_NOT_DEFAULT_SMS_APP;
        } else if (!((crma) this.t.b()).j()) {
            enwrVar = enwr.DISABLED_NO_PERMISSIONS;
        } else if (!((cjzq) this.B.b()).o()) {
            enwrVar = enwr.DISABLED_FROM_PREFERENCES;
        } else if (this.s.a()) {
            enwrVar = enwr.DISABLED_LEGACY_CLIENT_ENABLED;
        } else {
            Context context = this.p;
            if (craf.i(context)) {
                enwrVar = enwr.DISABLED_FOR_SECONDARY_USER;
            } else {
                fcsu fcsuVar2 = this.o;
                String strL = ((dhes) fcsuVar2.b()).l();
                int iB = ((dhes) fcsuVar2.b()).b();
                dhki dhkiVarA = this.f.a(iB);
                boolean zEquals = dhki.SINGLE_REG.equals(dhkiVarA);
                boolean zS = s(strL, dhkiVarA);
                if (zS) {
                    if (r(strL)) {
                        enwrVar = enwr.CARRIER_TERMS_AND_CONDITIONS_ACCEPTANCE_PENDING;
                    } else if (zS && t(strL)) {
                        enwrVar = enwr.DISABLED_VIA_RCS_CONFIG_CHAT_AUTH;
                    } else {
                        ekrw ekrwVarH = a.h();
                        ekrwVarH.X(eksq.a, "BugleRcsProvisioning");
                        ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/rcs/availability/RcsAvailabilityUpdaterLocal", "getNewAvailability", 690, "RcsAvailabilityUpdaterLocal.java")).J("RcsAvailability: Subscription Id: %s, simId: %s, sipConnectionType: %s, isRcsAvailable: %s", Integer.valueOf(iB), dhiz.SIM_ID.c(strL), dhkiVarA.name(), Boolean.valueOf(zS));
                        if (!((arui) this.j.b()).a() || zS) {
                            enwrVar = zS ? enwr.AVAILABLE : enwr.CARRIER_SETUP_PENDING;
                        } else {
                            dgiq dgiqVarF = ((dgrs) this.b.b()).f(strL);
                            if (dfpi.E() && !dgiqVarF.j().equals(Configuration.InvalidConfigReason.INVALID_CONFIG_REASON_UNSPECIFIED)) {
                                int iOrdinal = dgiqVarF.j().ordinal();
                                enwrVar = (iOrdinal == 1 || iOrdinal == 2) ? enwr.DISABLED_BY_CONFIG_VERSION_CARRIER : iOrdinal != 3 ? iOrdinal != 4 ? iOrdinal != 6 ? enwr.DISABLED_BY_CONFIG_VERSION_OTHER : enwr.DISABLED_BY_CONFIG_VERSION_ATTESTATION_FAILURE : enwr.DISABLED_BY_CONFIG_VERSION_APP_VERSION : enwr.DISABLED_BY_CONFIG_VERSION_VENDOR_NOT_SUPPORTED;
                            } else if (dgiqVarF.U()) {
                                enwrVar = enwr.CARRIER_SETUP_PENDING;
                            } else if (dgiqVarF.W()) {
                                enwrVar = enwr.DISABLED_BY_CONFIG_VERSION_ZERO_POSITIVE_VALIDITY;
                            } else if (dgiqVarF.V()) {
                                enwrVar = enwr.DISABLED_BY_CONFIG_VERSION_PERMANENT;
                            } else if (dgiqVarF.R()) {
                                enwrVar = enwr.DISABLED_BY_CONFIG_VERSION_AWAITING_INPUT;
                            } else if (!dgiqVarF.T()) {
                                enwrVar = enwr.DISABLED_BY_CONFIG_VERSION_OTHER;
                            }
                        }
                    }
                } else if (!((dheq) this.v.b()).l(context)) {
                    enwrVar = enwr.DISABLED_SIM_ABSENT;
                } else if (!zEquals && !((dgtg) this.c.b()).h()) {
                    enwrVar = enwr.DISABLED_VIA_GSERVICES;
                }
            }
        }
        ekrw ekrwVarH2 = a.h();
        ekrwVarH2.X(eksq.a, "BugleRcsProvisioning");
        ((ekrd) ((ekrd) ekrwVarH2).h("com/google/android/apps/messaging/shared/rcs/availability/RcsAvailabilityUpdaterLocal", "updateRcsAvailability", 445, "RcsAvailabilityUpdaterLocal.java")).I("updateRcsAvailability: currentAvailability: %s, newAvailability: %s, hint: %s", enwrVarC, enwrVar, chyxVar);
        if (enwrVar != enwrVarC || (z && enwrVar == enwr.AVAILABLE)) {
            chzn chznVar = (chzn) this.r.b();
            fcsu fcsuVar3 = this.o;
            chznVar.c(((dhes) fcsuVar3.b()).l(), enwrVar);
            this.D.r(((dhes) fcsuVar3.b()).l(), new dgid(enwrVar));
        }
        fcsu fcsuVar4 = this.o;
        final chyz chyzVarE = chyz.e(enwrVar, chyxVar, ((dhes) fcsuVar4.b()).b(), Optional.of(new dggp(((dhes) fcsuVar4.b()).l())));
        this.g.ifPresent(new Consumer() { // from class: chyt
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                chyy chyyVar = (chyy) obj;
                eieu eieuVarK = eiiy.k("onRcsAvailabilityUpdate_updateRcsAvailability");
                try {
                    chyyVar.c(chyzVarE);
                    eieuVarK.close();
                } catch (Throwable th) {
                    try {
                        eieuVarK.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        auwa.a(new Runnable() { // from class: chyu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                this.a.o(chyzVarE);
            }
        }, this.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean r(String str) {
        return ((cjyi) this.E.b()).j(new dggp(str));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean s(String str, dhki dhkiVar) {
        dhki dhkiVar2 = dhki.UNKNOWN;
        Configuration.InvalidConfigReason invalidConfigReason = Configuration.InvalidConfigReason.INVALID_CONFIG_REASON_UNSPECIFIED;
        int iOrdinal = dhkiVar.ordinal();
        boolean zE = iOrdinal != 1 ? iOrdinal != 2 ? false : ((dgrs) this.b.b()).E(str) : ((dgrs) this.b.b()).G(str);
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BugleRcsProvisioning");
        ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/rcs/availability/RcsAvailabilityUpdaterLocal", "isAvailable", 916, "RcsAvailabilityUpdaterLocal.java")).I("RcsAvailability configuration availability and enabled status: simId: %s, SipConnectionType: %s, isConfigurationAvailableAndEnabled: %s", dhiz.SIM_ID.c(str), dhkiVar, Boolean.valueOf(zE));
        return zE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean t(String str) {
        return !((dgrs) this.b.b()).f(str).r().mChatAuth;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean u(String str) {
        return (this.z.a() || this.h.a().f.equals(str)) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0080 A[Catch: all -> 0x0202, TryCatch #0 {all -> 0x0202, blocks: (B:3:0x0011, B:5:0x001b, B:7:0x0020, B:9:0x002e, B:11:0x003a, B:12:0x003d, B:14:0x004b, B:15:0x004e, B:17:0x0055, B:25:0x0080, B:27:0x0088, B:28:0x008b, B:30:0x0099, B:31:0x009c, B:64:0x017a, B:34:0x00bb, B:36:0x00c5, B:38:0x00d3, B:40:0x00e6, B:41:0x00ea, B:43:0x00f8, B:44:0x00fc, B:49:0x011b, B:51:0x0123, B:52:0x0127, B:54:0x012f, B:55:0x0133, B:57:0x013b, B:59:0x0145, B:60:0x0149, B:61:0x016e, B:62:0x0172, B:63:0x0176, B:21:0x0066, B:22:0x0069, B:24:0x007d), top: B:82:0x0011 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(final dggn dggnVar, final chyx chyxVar, boolean z) {
        enwr enwrVar;
        final String str = dggo.a(dggnVar).a;
        this.m.readLock().lock();
        try {
            enwr enwrVarD = d(str);
            if (str.isEmpty()) {
                enwrVar = enwr.DISABLED_SIM_ABSENT;
            } else {
                fcsu fcsuVar = this.w;
                if ((((Bundle) fcsuVar.b()).containsKey("disable_rcs") && ((Bundle) fcsuVar.b()).getBoolean("disable_rcs")) || !((cdzx) this.x.b()).c()) {
                    enwrVar = enwr.DISABLED_BY_EMM;
                } else if (dfpi.z()) {
                    int iA = etsv.a(this.C.c(str).g);
                    if (iA != 0 && iA == 4) {
                        enwrVar = enwr.DISABLED_VIA_FLAGS;
                    } else if (!this.A.d()) {
                        enwrVar = enwr.DISABLED_NOT_DEFAULT_SMS_APP;
                    } else if (((crma) this.t.b()).j()) {
                        cmlb cmlbVar = this.h;
                        Integer num = (Integer) cmlbVar.j(new dggp(str)).map(new Function() { // from class: chyp
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                return Integer.valueOf(((cmmh) obj).d);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        }).orElse(null);
                        if (num == null || !cmlbVar.s(num.intValue())) {
                            enwrVar = enwr.DISABLED_SIM_ABSENT;
                        } else if (((aqsq) this.H.b()).a() && ((cjpl) this.G.b()).a(new dggp(str))) {
                            enwrVar = enwr.DISABLED_BY_PROVISIONING_RULE;
                        } else {
                            fcsu fcsuVar2 = this.B;
                            if (((cjzq) fcsuVar2.b()).o()) {
                                ckcc ckccVarB = ((cjzq) fcsuVar2.b()).b(new dggp(str));
                                dhki dhkiVar = dhki.UNKNOWN;
                                Configuration.InvalidConfigReason invalidConfigReason = Configuration.InvalidConfigReason.INVALID_CONFIG_REASON_UNSPECIFIED;
                                int iOrdinal = ckccVarB.ordinal();
                                enwrVar = iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? this.s.a() ? enwr.DISABLED_LEGACY_CLIENT_ENABLED : craf.i(this.p) ? enwr.DISABLED_FOR_SECONDARY_USER : (!this.F.b() || this.C.c(str).P) ? (enwr) cmlbVar.j(new dggp(str)).map(new Function() { // from class: chyp
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj) {
                                        return Integer.valueOf(((cmmh) obj).d);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                }).map(new Function() { // from class: chyq
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj) {
                                        boolean zH;
                                        Integer num2 = (Integer) obj;
                                        int iIntValue = num2.intValue();
                                        chyw chywVar = this.a;
                                        dhki dhkiVarA = chywVar.f.a(iIntValue);
                                        boolean zEquals = Objects.equals(dhkiVarA, dhki.SINGLE_REG);
                                        String str2 = str;
                                        boolean zS = chywVar.s(str2, dhkiVarA);
                                        if (dfpi.z()) {
                                            ekrw ekrwVarH = chyw.a.h();
                                            ekrwVarH.X(eksq.a, "BugleRcsProvisioning");
                                            ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/rcs/availability/RcsAvailabilityUpdaterLocal", "isConfigServerUrlAvailable", 930, "RcsAvailabilityUpdaterLocal.java")).t("Checking isConfigServerUrlAvailable with simId: %s, ", dhiz.SIM_ID.c(str2));
                                            zH = ((dgtg) chywVar.c.b()).d(str2).filter(new Predicate() { // from class: dgtc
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
                                                public final boolean test(Object obj2) {
                                                    return !TextUtils.isEmpty((String) obj2);
                                                }
                                            }).isPresent();
                                        } else {
                                            ekrw ekrwVarH2 = chyw.a.h();
                                            ekrwVarH2.X(eksq.a, "BugleRcsProvisioning");
                                            ((ekrd) ((ekrd) ekrwVarH2).h("com/google/android/apps/messaging/shared/rcs/availability/RcsAvailabilityUpdaterLocal", "isConfigServerUrlAvailable", 935, "RcsAvailabilityUpdaterLocal.java")).q("Checking isConfigServerUrlAvailable without simId because amberFullLaunch is false");
                                            zH = ((dgtg) chywVar.c.b()).h();
                                        }
                                        if (!zS) {
                                            if (!chywVar.h.s(iIntValue)) {
                                                return enwr.DISABLED_SIM_ABSENT;
                                            }
                                            if (!zEquals && !zH) {
                                                return enwr.DISABLED_VIA_GSERVICES;
                                            }
                                        }
                                        if (chywVar.r(str2)) {
                                            return enwr.CARRIER_TERMS_AND_CONDITIONS_ACCEPTANCE_PENDING;
                                        }
                                        if (zS && chywVar.t(str2)) {
                                            return enwr.DISABLED_VIA_RCS_CONFIG_CHAT_AUTH;
                                        }
                                        ekrw ekrwVarH3 = chyw.a.h();
                                        ekrwVarH3.X(eksq.a, "BugleRcsProvisioning");
                                        ((ekrd) ((ekrd) ekrwVarH3).h("com/google/android/apps/messaging/shared/rcs/availability/RcsAvailabilityUpdaterLocal", "getRcsAvailabilityForSubId", 583, "RcsAvailabilityUpdaterLocal.java")).J("RcsAvailability: Subscription Id: %s, simId: %s, sipConnectionType: %s, isRcsAvailable: %s", num2, dhiz.SIM_ID.c(str2), dhkiVarA.name(), Boolean.valueOf(zS));
                                        if (((arui) chywVar.j.b()).a() && !zS) {
                                            dgiq dgiqVarF = ((dgrs) chywVar.b.b()).f(str2);
                                            if (dfpi.E() && !dgiqVarF.j().equals(Configuration.InvalidConfigReason.INVALID_CONFIG_REASON_UNSPECIFIED)) {
                                                int iOrdinal2 = dgiqVarF.j().ordinal();
                                                return (iOrdinal2 == 1 || iOrdinal2 == 2) ? enwr.DISABLED_BY_CONFIG_VERSION_CARRIER : iOrdinal2 != 3 ? iOrdinal2 != 4 ? iOrdinal2 != 6 ? enwr.DISABLED_BY_CONFIG_VERSION_OTHER : enwr.DISABLED_BY_CONFIG_VERSION_ATTESTATION_FAILURE : enwr.DISABLED_BY_CONFIG_VERSION_APP_VERSION : enwr.DISABLED_BY_CONFIG_VERSION_VENDOR_NOT_SUPPORTED;
                                            }
                                            if (dgiqVarF.U()) {
                                                return enwr.CARRIER_SETUP_PENDING;
                                            }
                                            if (dgiqVarF.W()) {
                                                return enwr.DISABLED_BY_CONFIG_VERSION_ZERO_POSITIVE_VALIDITY;
                                            }
                                            if (dgiqVarF.V()) {
                                                return enwr.DISABLED_BY_CONFIG_VERSION_PERMANENT;
                                            }
                                            if (dgiqVarF.R()) {
                                                return enwr.DISABLED_BY_CONFIG_VERSION_AWAITING_INPUT;
                                            }
                                            if (!dgiqVarF.T()) {
                                                return enwr.DISABLED_BY_CONFIG_VERSION_OTHER;
                                            }
                                        }
                                        fcsu fcsuVar3 = chywVar.k;
                                        return (((apry) fcsuVar3.b()).a() && chywVar.u(str2)) ? enwr.DISABLED_NOT_DEFAULT_SIM : zS ? enwr.AVAILABLE : (((apry) fcsuVar3.b()).a() || !chywVar.u(str2)) ? enwr.CARRIER_SETUP_PENDING : enwr.DISABLED_NOT_DEFAULT_SIM;
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                }).orElse(enwr.DISABLED_SIM_ABSENT) : enwr.DISABLED_FOR_WEAR : enwr.DISABLED_BY_PROVISIONING_RULE : enwr.DISABLED_AUTOMATIC_PROVISIONING_RULE : enwr.DISABLED_FROM_PREFERENCES;
                            } else {
                                enwrVar = enwr.DISABLED_FROM_PREFERENCES;
                            }
                        }
                    } else {
                        enwrVar = enwr.DISABLED_NO_PERMISSIONS;
                    }
                } else if (!((Boolean) dfaq.E().v().a()).booleanValue()) {
                    enwrVar = enwr.DISABLED_VIA_FLAGS;
                }
            }
            final enwr enwrVar2 = enwrVar;
            ReadWriteLock readWriteLock = this.m;
            readWriteLock.readLock().unlock();
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleRcsProvisioning");
            ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/rcs/availability/RcsAvailabilityUpdaterLocal", "updateAvailabilityForRcsProvisioningId", 339, "RcsAvailabilityUpdaterLocal.java")).J("updateAvailabilityForRcsProvisioningId. SimId: %s, currentAvailability: %s, newAvailability: %s, hint: %s", dhiz.SIM_ID.c(str), enwrVarD, enwrVar2, chyxVar);
            if (enwrVar2 != enwrVarD || (z && enwrVar2 == enwr.AVAILABLE)) {
                readWriteLock.writeLock().lock();
                try {
                    ((chzn) this.r.b()).c(str, enwrVar2);
                    this.m.writeLock().unlock();
                    this.D.r(str, new dgid(enwrVar2));
                } catch (Throwable th) {
                    this.m.writeLock().unlock();
                    throw th;
                }
            }
            this.h.j(dggnVar).map(new Function() { // from class: chyf
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return chyz.e(enwrVar2, chyxVar, ((cmmh) obj).d, Optional.of(dggnVar));
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }).ifPresent(new Consumer() { // from class: chyg
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj) {
                    final chyw chywVar = this.a;
                    final chyz chyzVar = (chyz) obj;
                    if (((apwt) chywVar.i.b()).a()) {
                        chywVar.g.ifPresent(new Consumer() { // from class: chyk
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Consumer
                            /* renamed from: accept */
                            public final void z(Object obj2) {
                                final chyy chyyVar = (chyy) obj2;
                                final chyz chyzVar2 = chyzVar;
                                Runnable runnable = new Runnable() { // from class: chym
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        eieu eieuVarK = eiiy.k("notifyListener");
                                        try {
                                            chyyVar.c(chyzVar2);
                                            eieuVarK.close();
                                        } catch (Throwable th2) {
                                            try {
                                                eieuVarK.close();
                                            } catch (Throwable th3) {
                                                th2.addSuppressed(th3);
                                            }
                                            throw th2;
                                        }
                                    }
                                };
                                eosc eoscVar = chywVar.e;
                                eijx.f(runnable, eoscVar).k(auvh.b(), eoscVar);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                return Consumer$CC.$default$andThen(this, consumer);
                            }
                        });
                    } else {
                        chywVar.g.ifPresent(new Consumer() { // from class: chyl
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Consumer
                            /* renamed from: accept */
                            public final void z(Object obj2) {
                                chyy chyyVar = (chyy) obj2;
                                eieu eieuVarK = eiiy.k("onRcsAvailabilityUpdate_notifyListener");
                                try {
                                    chyyVar.c(chyzVar);
                                    eieuVarK.close();
                                } catch (Throwable th2) {
                                    try {
                                        eieuVarK.close();
                                    } catch (Throwable th3) {
                                        th2.addSuppressed(th3);
                                    }
                                    throw th2;
                                }
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                return Consumer$CC.$default$andThen(this, consumer);
                            }
                        });
                    }
                    Runnable runnable = new Runnable() { // from class: chyo
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.lang.Runnable
                        public final void run() {
                            chywVar.o(chyzVar);
                        }
                    };
                    cqdx cqdxVar = chywVar.d;
                    eijx.f(runnable, cqdxVar).k(auvh.b(), cqdxVar);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
        } catch (Throwable th2) {
            this.m.readLock().unlock();
            throw th2;
        }
    }

    @Override // defpackage.chyd
    public final void g() {
    }
}
