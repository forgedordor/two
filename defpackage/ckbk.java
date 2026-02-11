package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.R;
import j$.time.LocalDate;
import j$.util.DesugarCollections;
import j$.util.Map;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class ckbk implements cjzq {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/rcsdata/settings/RcsSettingsDataServiceImpl");
    public static final egyj b = new egyb("RCS_SETTINGS_DATA_SOURCE_KEY");
    private final fcsu A;
    private final fcsu B;
    private final fcsu C;
    private final fcsu D;
    private final cqtq E;
    public final fdjx c;
    public final fcyh d;
    public final eosc e;
    public final cmfo f;
    public final fcsu g;
    public final fcsu h;
    public final fcsu i;
    public final fcsu j;
    public final fcsu k;
    public final fcsu l;
    public final ctce m;
    public final fcsu n;
    public final fcsu o;
    public final fcsu p;
    private final Context q;
    private final fcsu r;
    private final egzh s;
    private final fcsu t;
    private final fcsu u;
    private final fcsu v;
    private final fcsu w;
    private final fcsu x;
    private final cqtp y;
    private final fcsu z;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ckbk(Context context, fcsu fcsuVar, fdjx fdjxVar, fcyh fcyhVar, eosc eoscVar, cmfo cmfoVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, egzh egzhVar, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, fcsu fcsuVar9, fcsu fcsuVar10, fcsu fcsuVar11, fcsu fcsuVar12, cqtp cqtpVar, fcsu fcsuVar13, fcsu fcsuVar14, fcsu fcsuVar15, ctce ctceVar, fcsu fcsuVar16, fcsu fcsuVar17, fcsu fcsuVar18, fcsu fcsuVar19, fcsu fcsuVar20, fcsu fcsuVar21) {
        context.getClass();
        fdjxVar.getClass();
        fcyhVar.getClass();
        eoscVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        egzhVar.getClass();
        fcsuVar7.getClass();
        fcsuVar8.getClass();
        fcsuVar9.getClass();
        fcsuVar10.getClass();
        fcsuVar11.getClass();
        fcsuVar12.getClass();
        cqtpVar.getClass();
        fcsuVar13.getClass();
        fcsuVar14.getClass();
        fcsuVar15.getClass();
        ctceVar.getClass();
        fcsuVar16.getClass();
        fcsuVar17.getClass();
        fcsuVar18.getClass();
        fcsuVar19.getClass();
        fcsuVar20.getClass();
        fcsuVar21.getClass();
        this.q = context;
        this.r = fcsuVar;
        this.c = fdjxVar;
        this.d = fcyhVar;
        this.e = eoscVar;
        this.f = cmfoVar;
        this.g = fcsuVar2;
        this.h = fcsuVar3;
        this.i = fcsuVar5;
        this.s = egzhVar;
        this.j = fcsuVar6;
        this.t = fcsuVar7;
        this.k = fcsuVar8;
        this.u = fcsuVar9;
        this.v = fcsuVar10;
        this.w = fcsuVar11;
        this.x = fcsuVar12;
        this.y = cqtpVar;
        this.z = fcsuVar13;
        this.l = fcsuVar14;
        this.A = fcsuVar15;
        this.m = ctceVar;
        this.B = fcsuVar16;
        this.n = fcsuVar17;
        this.o = fcsuVar18;
        this.p = fcsuVar19;
        this.C = fcsuVar20;
        this.D = fcsuVar21;
        this.E = cqtpVar.a(new ckae());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final ckce F() {
        return (ckce) this.f.l();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object A(ckbz ckbzVar, fcxy fcxyVar) {
        Object objA = fdin.a(eicg.a(this.d), new ckbg(null, this, ckbzVar), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String B(dggn dggnVar) {
        String str = dggo.a(dggnVar).a;
        LocalDate localDate = ((cogw) this.j.b()).g().toLocalDate();
        Objects.toString(localDate);
        return str.concat(String.valueOf(localDate));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void C(ckbz ckbzVar) {
        if (ckbzVar != ckbz.TOGGLE_STATE_UNSPECIFIED) {
            return;
        }
        ckbz ckbzVar2 = ((crqv) this.r.b()).q(this.q.getString(R.string.enable_rcs_pref_key), true) ? ckbz.TOGGLE_STATE_ENABLED : ckbz.TOGGLE_STATE_USER_DISABLED;
        n(ckbzVar2);
        ((ekrd) a.e().h("com/google/android/apps/messaging/shared/rcsdata/settings/RcsSettingsDataServiceImpl", "backfillGlobalToggleFromBuglePrefs", 181, "RcsSettingsDataServiceImpl.kt")).t("backfillGlobalToggleFromBuglePrefs: setting global toggle to %s", ckbzVar2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void D(ckbz ckbzVar) {
        if (ckbzVar == ckbz.TOGGLE_STATE_ENABLED) {
            ((crqv) this.r.b()).h(this.q.getString(R.string.enable_rcs_pref_key), true);
        } else if (ckbzVar == ckbz.TOGGLE_STATE_USER_DISABLED || ckbzVar == ckbz.TOGGLE_STATE_AUTOMATICALLY_DISABLED) {
            ((crqv) this.r.b()).h(this.q.getString(R.string.enable_rcs_pref_key), false);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean E() {
        boolean z;
        Set setO = ((cmlb) this.g.b()).o();
        if (setO.isEmpty()) {
            z = false;
        } else {
            Iterator it = setO.iterator();
            while (it.hasNext()) {
                if (((cebf) this.u.b()).b(dggo.a((dggn) it.next()).a)) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        cjxj cjxjVarB = cjxj.b(((dgrs) this.w.b()).e().h);
        if (cjxjVarB == null) {
            cjxjVarB = cjxj.UNRECOGNIZED;
        }
        cjxjVarB.getClass();
        boolean z2 = cjxjVarB == cjxj.LEGAL_FYI_SEEN || (z && cjxjVarB == cjxj.OOB_CONSENT);
        boolean z3 = ((crqv) this.r.b()).d("rcs_tos_state", 0) == 2;
        ((ekrd) a.e().h("com/google/android/apps/messaging/shared/rcsdata/settings/RcsSettingsDataServiceImpl", "getRcsDefaultOnConsent", 938, "RcsSettingsDataServiceImpl.kt")).H("rcsDefaultOnConsent: %s, googleTosConsent: %s", z2, z3);
        return z2 || z3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cjzq
    public final ckbz a() {
        ckbz ckbzVarB = ckbz.b(F().e);
        if (ckbzVarB == null) {
            ckbzVarB = ckbz.TOGGLE_STATE_UNSPECIFIED;
        }
        ckbzVarB.getClass();
        C(ckbzVarB);
        ckbz ckbzVarB2 = ckbz.b(F().e);
        if (ckbzVarB2 == null) {
            ckbzVarB2 = ckbz.TOGGLE_STATE_UNSPECIFIED;
        }
        ckbzVarB2.getClass();
        return ckbzVarB2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cjzq
    public final ckcc b(dggn dggnVar) {
        Map mapUnmodifiableMap = DesugarCollections.unmodifiableMap(new evtf(F().c, ckce.f));
        mapUnmodifiableMap.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(fcwa.a(mapUnmodifiableMap.size()));
        for (Map.Entry entry : mapUnmodifiableMap.entrySet()) {
            Object key = entry.getKey();
            key.getClass();
            linkedHashMap.put(new dggp((String) key), entry.getValue());
        }
        Object objP = linkedHashMap.get(dggnVar);
        if (objP == null) {
            objP = p(dggnVar);
        }
        return (ckcc) objP;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cjzq
    public final cquc c(cqtk cqtkVar) {
        return this.E.a(cqtkVar, "RCS settings register", "RCS settings callback", "RCS settings unregister");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cjzq
    public final ehaw d(lvc lvcVar) {
        lvcVar.getClass();
        lvcVar.c(new ckay(this, new cqew() { // from class: cjzv
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.cqew
            public final void x() {
                this.a.l();
            }
        }, new chyy() { // from class: cjzw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.chyy
            public final void c(chyz chyzVar) {
                this.a.l();
            }
        }, new cjpn() { // from class: cjzx
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.cjpn
            public final void a() {
                this.a.l();
            }
        }));
        return new ckaq(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cjzq
    public final eiju e(dggn dggnVar) {
        return auvw.c(this.c, fcyi.a, fdjz.a, new ckax(this, dggnVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cjzq
    public final eiju f(dggn dggnVar, ckcc ckccVar) {
        ckccVar.getClass();
        return auvw.c(this.c, fcyi.a, fdjz.a, new ckbf(this, dggnVar, ckccVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cjzq
    public final eiju g(ckbz ckbzVar) {
        ckbzVar.getClass();
        return auvw.c(this.c, fcyi.a, fdjz.a, new ckbi(this, ckbzVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cjzq
    public final eiju h(ckbz ckbzVar) {
        ckbzVar.getClass();
        return auvw.c(this.c, fcyi.a, fdjz.a, new ckbj(this, ckbzVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cjzq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(fcxy fcxyVar) throws Throwable {
        ckan ckanVar;
        if (fcxyVar instanceof ckan) {
            ckanVar = (ckan) fcxyVar;
            int i = ckanVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ckanVar.c = i - Integer.MIN_VALUE;
            } else {
                ckanVar = new ckan(this, fcxyVar);
            }
        }
        Object objA = ckanVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ckanVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.d);
            ckam ckamVar = new ckam(null, this);
            ckanVar.c = 1;
            objA = fdin.a(fcyhVarA, ckamVar, ckanVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        objA.getClass();
        return objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cjzq
    public final Object j(fcxy fcxyVar) {
        return fdin.a(eicg.a(this.d), new ckau(null, this), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cjzq
    public final void k() {
        auvw.k(this.c, null, null, new ckaf(this, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cjzq
    public final void l() {
        this.s.a(eijx.e(null), b);
        this.E.c(new Supplier() { // from class: cjzy
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Supplier
            public final Object get() {
                return null;
            }
        }, "RcsSettingsDataService::notifyDataChanged");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cjzq
    public final void m(final dggn dggnVar, final ckcc ckccVar) {
        dggnVar.getClass();
        ckccVar.getClass();
        final fdap fdapVar = new fdap() { // from class: cjzz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                ckbx ckbxVar = (ckbx) ((ckce) obj).toBuilder();
                ckbxVar.a(dggo.a(dggnVar).a, ckccVar);
                return (ckce) ckbxVar.build();
            }
        };
        this.f.m(new ejvr() { // from class: ckaa
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return fdapVar.invoke(obj);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cjzq
    public final void n(final ckbz ckbzVar) {
        ckbzVar.getClass();
        final fdap fdapVar = new fdap() { // from class: ckab
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                ckbx ckbxVar = (ckbx) ((ckce) obj).toBuilder();
                ckbxVar.copyOnWrite();
                ckce ckceVar = (ckce) ckbxVar.instance;
                ckceVar.e = ckbzVar.e;
                ckceVar.b |= 2;
                return (ckce) ckbxVar.build();
            }
        };
        this.f.m(new ejvr() { // from class: ckac
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return fdapVar.invoke(obj);
            }
        });
        D(ckbzVar);
        l();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cjzq
    public final boolean o() {
        return a().equals(ckbz.TOGGLE_STATE_ENABLED);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ckcc p(dggn dggnVar) {
        int iB = ((cjpl) this.x.b()).b(dggnVar) - 1;
        ckcc ckccVar = iB != 0 ? iB != 1 ? ckcc.PER_SIM_TOGGLE_STATE_PROVISIONING_RULE_DISABLED : ckcc.PER_SIM_TOGGLE_STATE_AUTOMATICALLY_DISABLED : ckcc.PER_SIM_TOGGLE_STATE_ENABLED;
        ((ekrd) a.e().h("com/google/android/apps/messaging/shared/rcsdata/settings/RcsSettingsDataServiceImpl", "getDefaultSimLevelToggleStateForProvisioningRule", 356, "RcsSettingsDataServiceImpl.kt")).D("Default sim level toggle state for rcsProvisioningId: %s is %s", dhiz.SIM_ID.c(dggo.a(dggnVar).a), ckccVar);
        if (ckccVar == ckcc.PER_SIM_TOGGLE_STATE_ENABLED) {
            m(dggnVar, ckccVar);
        }
        return ckccVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v10, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0051, code lost:
    
        if (r8 != r1) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007f, code lost:
    
        if (r8 != r1) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b0, code lost:
    
        if (A(r8, r0) == r1) goto L41;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x007f -> B:32:0x0081). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(fcxy fcxyVar) throws Throwable {
        ckad ckadVar;
        Iterator it;
        if (fcxyVar instanceof ckad) {
            ckadVar = (ckad) fcxyVar;
            int i = ckadVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ckadVar.d = i - Integer.MIN_VALUE;
            } else {
                ckadVar = new ckad(this, fcxyVar);
            }
        }
        Object objT = ckadVar.b;
        Object obj = fcyl.a;
        int i2 = ckadVar.d;
        boolean z = true;
        if (i2 == 0) {
            fctl.b(objT);
            cmlb cmlbVar = (cmlb) this.g.b();
            ckadVar.d = 1;
            objT = cmlbVar.t();
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    fctl.b(objT);
                    return fctx.a;
                }
                Object obj2 = ckadVar.a;
                fctl.b(objT);
                Iterator it2 = obj2;
                it = it2;
                if (!((Boolean) objT).booleanValue()) {
                    if (!it.hasNext()) {
                        dggn dggnVar = (dggn) it.next();
                        ckadVar.a = it;
                        ckadVar.d = 2;
                        objT = v(dggnVar, ckadVar);
                        it2 = it;
                    }
                    return obj;
                }
                z = false;
                if (z) {
                    ((ekrd) a.h().h("com/google/android/apps/messaging/shared/rcsdata/settings/RcsSettingsDataServiceImpl", "automaticallyDisableGlobalToggle", 427, "RcsSettingsDataServiceImpl.kt")).q("All sim level toggles disabled, automatically disabling global toggle");
                    ckbz ckbzVar = ckbz.TOGGLE_STATE_AUTOMATICALLY_DISABLED;
                    ckadVar.a = null;
                    ckadVar.d = 3;
                }
                return fctx.a;
            }
            fctl.b(objT);
        }
        Set set = (Set) objT;
        if (!set.isEmpty()) {
            if (!(set instanceof Collection) || !set.isEmpty()) {
                it = set.iterator();
                if (!it.hasNext()) {
                }
                return obj;
            }
            if (z) {
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v3, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0049, code lost:
    
        if (r11 != r1) goto L18;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object r(fcxy fcxyVar) throws Throwable {
        ckag ckagVar;
        Iterator it;
        if (fcxyVar instanceof ckag) {
            ckagVar = (ckag) fcxyVar;
            int i = ckagVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ckagVar.d = i - Integer.MIN_VALUE;
            } else {
                ckagVar = new ckag(this, fcxyVar);
            }
        }
        Object objT = ckagVar.b;
        Object obj = fcyl.a;
        int i2 = ckagVar.d;
        if (i2 == 0) {
            fctl.b(objT);
            cmlb cmlbVar = (cmlb) this.g.b();
            ckagVar.d = 1;
            objT = cmlbVar.t();
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj2 = ckagVar.a;
                fctl.b(objT);
                it = obj2;
                while (it.hasNext()) {
                    dggn dggnVar = (dggn) it.next();
                    int iB = ((cjpl) this.x.b()).b(dggnVar);
                    boolean zF = fdbq.f(dggo.a(dggnVar).a, ((cmlb) this.g.b()).a().c);
                    if (iB == 1 || (iB == 2 && zF)) {
                        ((ekrd) a.h().h("com/google/android/apps/messaging/shared/rcsdata/settings/RcsSettingsDataServiceImpl", "enableProvisioningRuleEligibleSims", 258, "RcsSettingsDataServiceImpl.kt")).t("Enabling RCS for provisioning rule eligible SIM: %s", dhiz.SIM_ID.c(dggo.a(dggnVar).a));
                        ckcc ckccVar = ckcc.PER_SIM_TOGGLE_STATE_ENABLED;
                        ckagVar.a = it;
                        ckagVar.d = 2;
                        if (z(dggnVar, ckccVar, ckagVar) == obj) {
                            return obj;
                        }
                    }
                }
                return fctx.a;
            }
            fctl.b(objT);
        }
        it = ((Set) objT).iterator();
        while (it.hasNext()) {
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(dggn dggnVar, fcxy fcxyVar) throws Throwable {
        ckai ckaiVar;
        if (fcxyVar instanceof ckai) {
            ckaiVar = (ckai) fcxyVar;
            int i = ckaiVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ckaiVar.c = i - Integer.MIN_VALUE;
            } else {
                ckaiVar = new ckai(this, fcxyVar);
            }
        }
        Object objA = ckaiVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ckaiVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.d);
            ckah ckahVar = new ckah(null, this, dggnVar);
            ckaiVar.c = 1;
            objA = fdin.a(fcyhVarA, ckahVar, ckaiVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        objA.getClass();
        return objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object t(dggn dggnVar, fcxy fcxyVar) throws Throwable {
        ckak ckakVar;
        if (fcxyVar instanceof ckak) {
            ckakVar = (ckak) fcxyVar;
            int i = ckakVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ckakVar.c = i - Integer.MIN_VALUE;
            } else {
                ckakVar = new ckak(this, fcxyVar);
            }
        }
        Object objA = ckakVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ckakVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.d);
            ckaj ckajVar = new ckaj(null, this, dggnVar);
            ckakVar.c = 1;
            objA = fdin.a(fcyhVarA, ckajVar, ckakVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        objA.getClass();
        return objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object u(fcxy fcxyVar) {
        return this.f.c(fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object v(dggn dggnVar, fcxy fcxyVar) {
        return fdin.a(eicg.a(this.d), new ckal(null, this, dggnVar), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object w(fcxy fcxyVar) throws Throwable {
        ckao ckaoVar;
        if (fcxyVar instanceof ckao) {
            ckaoVar = (ckao) fcxyVar;
            int i = ckaoVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ckaoVar.c = i - Integer.MIN_VALUE;
            } else {
                ckaoVar = new ckao(this, fcxyVar);
            }
        }
        Object objU = ckaoVar.a;
        Object obj = fcyl.a;
        int i2 = ckaoVar.c;
        if (i2 == 0) {
            fctl.b(objU);
            ckaoVar.c = 1;
            objU = u(ckaoVar);
            if (objU == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objU);
        }
        Map mapUnmodifiableMap = DesugarCollections.unmodifiableMap(new evtf(((ckce) objU).c, ckce.f));
        mapUnmodifiableMap.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(fcwa.a(mapUnmodifiableMap.size()));
        for (Map.Entry entry : mapUnmodifiableMap.entrySet()) {
            Object key = entry.getKey();
            key.getClass();
            linkedHashMap.put(new dggp((String) key), entry.getValue());
        }
        return linkedHashMap;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Duplicate block (B:134:0x06ac) to fix multi-entry loop: BACK_EDGE: B:134:0x06ac -> B:135:0x06cb */
    /* JADX DEBUG: Multi-variable search result rejected for r10v20, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r10v22, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r11v10, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r11v13, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r1v59, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r1v60, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r1v61, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r1v74, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r1v75, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r1v76, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r33v3, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r33v4, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r33v5, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r34v0, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r34v1, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r34v2, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r37v0, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r37v1, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r37v2, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r38v0, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r38v1, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r38v2, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r39v0, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r39v1, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r39v2, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r7v20, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r8v24, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r8v26, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r9v30, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r9v32, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r9v34, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x06cb, code lost:
    
        r0 = r3;
        ((defpackage.ekrd) r8.e().h("com/google/android/apps/messaging/shared/rcsdata/settings/RcsSettingsDataServiceImpl", "getRcsSettingsSimInfo", 447, "RcsSettingsDataServiceImpl.kt")).t("Provisioning rule disabled, skipping RcsSettingsSimInfo for rcsProvisioningId: %s", r10.c(defpackage.dggo.a(r7).a));
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:102:0x0593, B:106:0x05a1], limit reached: 140 */
    /* JADX WARN: Path cross not found for [B:54:0x0326, B:56:0x0334], limit reached: 140 */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0599  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x05b1  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x05cd  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x062f  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0659  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x065c  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0660  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0663  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0667  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x066a  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x066e  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0671  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0675  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0678  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x06d0  */
    /* JADX WARN: Removed duplicated region for block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x045f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x052c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:115:0x062f -> B:16:0x00ae). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x020d -> B:135:0x06cb). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object x(Set set, fcxy fcxyVar) throws Throwable {
        ckas ckasVar;
        fcww fcwwVar;
        Iterator it;
        ckas ckasVar2;
        fcww fcwwVar2;
        int i;
        int i2;
        boolean z;
        int i3;
        int i4;
        int i5;
        boolean z2;
        int i6;
        boolean z3;
        fcyl fcylVar;
        String str;
        String str2;
        boolean z4;
        fcww fcwwVar3;
        ckas ckasVar3;
        Iterator it2;
        cmmh cmmhVar;
        enwr enwrVar;
        dggp dggpVar;
        String str3;
        evvp evvpVar;
        int iA;
        Optional optional;
        fcww fcwwVar4;
        int i7;
        Boolean bool;
        String str4;
        int i8;
        int i9;
        int iA2;
        Boolean bool2;
        Object objV;
        fcyl fcylVar2;
        int i10;
        fcww fcwwVar5;
        Iterator it3;
        int i11;
        int i12;
        boolean z5;
        int i13;
        int i14;
        Optional optional2;
        String str5;
        int i15;
        Object objC;
        String str6;
        fcww fcwwVar6;
        boolean z6;
        int i16;
        boolean z7;
        fcyl fcylVar3;
        int i17;
        fcww fcwwVar7;
        fcww fcwwVar8;
        Iterator it4;
        Object obj;
        boolean z8;
        int i18;
        int i19;
        fcww fcwwVar9;
        fcww fcwwVar10;
        Iterator it5;
        ckas ckasVar4;
        int i20;
        Object obj2;
        Object objC2;
        fcww fcwwVar11;
        fcww fcwwVar12;
        Iterator it6;
        cmmh cmmhVar2;
        enwr enwrVar2;
        dggp dggpVar2;
        String str7;
        Object obj3;
        Object objT;
        ckbk ckbkVar = this;
        if (fcxyVar instanceof ckas) {
            ckasVar = (ckas) fcxyVar;
            int i21 = ckasVar.q;
            if ((i21 & Integer.MIN_VALUE) != 0) {
                ckasVar.q = i21 - Integer.MIN_VALUE;
            } else {
                ckasVar = new ckas(ckbkVar, fcxyVar);
            }
        }
        Object obj4 = ckasVar.o;
        fcyl fcylVar4 = fcyl.a;
        int i22 = ckasVar.q;
        if (i22 == 0) {
            fctl.b(obj4);
            fcwwVar = new fcww((byte[]) null);
            it = set.iterator();
            ckasVar2 = ckasVar;
            fcwwVar2 = fcwwVar;
            if (it.hasNext()) {
            }
        } else {
            if (i22 == 1) {
                String str8 = ckasVar.t;
                dggp dggpVar3 = ckasVar.z;
                enwr enwrVar3 = ckasVar.s;
                cmmh cmmhVar3 = ckasVar.r;
                Object obj5 = ckasVar.c;
                Object obj6 = ckasVar.b;
                Object obj7 = ckasVar.a;
                fctl.b(obj4);
                fcwwVar11 = obj7;
                fcwwVar12 = obj6;
                it6 = obj5;
                cmmhVar2 = cmmhVar3;
                enwrVar2 = enwrVar3;
                dggpVar2 = dggpVar3;
                str7 = str8;
                obj3 = obj4;
                int iIntValue = ((Number) obj3).intValue();
                ckasVar.a = fcwwVar11;
                ckasVar.b = fcwwVar12;
                ckasVar.c = it6;
                ckasVar.r = cmmhVar2;
                ckasVar.s = enwrVar2;
                ckasVar.z = dggpVar2;
                ckasVar.t = str7;
                ckasVar.e = iIntValue;
                ckasVar.q = 2;
                objT = ckbkVar.t(dggpVar2, ckasVar);
                if (objT != fcylVar4) {
                }
                return fcylVar4;
            }
            if (i22 == 2) {
                int i23 = ckasVar.e;
                String str9 = ckasVar.t;
                dggp dggpVar4 = ckasVar.z;
                enwr enwrVar4 = ckasVar.s;
                cmmh cmmhVar4 = ckasVar.r;
                Object obj8 = ckasVar.c;
                Object obj9 = ckasVar.b;
                Object obj10 = ckasVar.a;
                fctl.b(obj4);
                fcwwVar9 = obj10;
                fcwwVar10 = obj9;
                it5 = obj8;
                cmmhVar = cmmhVar4;
                enwrVar = enwrVar4;
                dggpVar = dggpVar4;
                str3 = str9;
                ckasVar4 = ckasVar;
                i20 = i23;
                obj2 = obj4;
                evvp evvpVar2 = (evvp) obj2;
                cjxi cjxiVar = (cjxi) ckbkVar.t.b();
                final String str10 = dggo.a(dggpVar).a;
                eiju eijuVarH = cjxiVar.d().h(new ejvr() { // from class: cjvm
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj11) {
                        return Optional.ofNullable((cjtu) DesugarCollections.unmodifiableMap(((cjuu) obj11).h).get(dhhe.g("phone_number_record_for_sim_", str10)));
                    }
                }, eoqg.a);
                ckasVar4.a = fcwwVar9;
                ckasVar4.b = fcwwVar10;
                ckasVar4.c = it5;
                ckasVar4.r = cmmhVar;
                ckasVar4.s = enwrVar;
                ckasVar4.z = dggpVar;
                ckasVar4.t = str3;
                ckasVar4.u = evvpVar2;
                ckasVar4.e = i20;
                ckasVar4.q = 3;
                objC2 = fdxs.c(eijuVarH, ckasVar4);
                if (objC2 != fcylVar4) {
                }
                return fcylVar4;
            }
            if (i22 == 3) {
                int i24 = ckasVar.e;
                evvpVar = ckasVar.u;
                str3 = ckasVar.t;
                dggpVar = ckasVar.z;
                enwrVar = ckasVar.s;
                cmmhVar = ckasVar.r;
                Object obj11 = ckasVar.c;
                Object obj12 = ckasVar.b;
                Object obj13 = ckasVar.a;
                fctl.b(obj4);
                i17 = i24;
                obj = obj4;
                it4 = obj11;
                fcwwVar8 = obj12;
                fcwwVar7 = obj13;
                Optional optional3 = (Optional) obj;
                if (!dfpi.z()) {
                }
                int i25 = cmmhVar.e;
                if (!((apwv) ckbkVar.h.b()).a()) {
                }
                i25 = cmmhVar.e + 1;
                fcsu fcsuVar = ckbkVar.k;
                fcylVar = fcylVar4;
                iA = etta.a(((cebq) fcsuVar.b()).c(cmmhVar.c).p);
                if (iA == 0) {
                }
                i13 = i25;
                str2 = ((cebq) fcsuVar.b()).c(cmmhVar.c).q;
                str2.getClass();
                z5 = zA;
                String str11 = ((cebq) fcsuVar.b()).c(cmmhVar.c).r;
                str11.getClass();
                i12 = i17;
                boolean zF = fdbq.f(((cmlb) ckbkVar.g.b()).a().c, cmmhVar.c);
                if (dfpi.z()) {
                }
                i4 = i18;
                boolean zB = ((crny) ckbkVar.z.b()).h(cmmhVar.d).B();
                if (((cqey) ((cqbm) ckbkVar.l.b()).a()).d(0, cmmhVar.d) != cqgk.AVAILABLE) {
                }
                if (((arwx) ckbkVar.p.b()).a()) {
                }
            } else if (i22 == 4) {
                int i26 = ckasVar.j;
                boolean z9 = ckasVar.n;
                int i27 = ckasVar.i;
                int i28 = ckasVar.h;
                int i29 = ckasVar.g;
                boolean z10 = ckasVar.m;
                int i30 = ckasVar.f;
                boolean z11 = ckasVar.l;
                int i31 = ckasVar.e;
                str6 = ckasVar.x;
                int i32 = ckasVar.A;
                String str12 = ckasVar.w;
                Optional optional4 = ckasVar.v;
                i14 = i26;
                evvp evvpVar3 = ckasVar.u;
                String str13 = ckasVar.t;
                dggp dggpVar5 = ckasVar.z;
                enwr enwrVar5 = ckasVar.s;
                cmmh cmmhVar5 = ckasVar.r;
                it3 = ckasVar.c;
                fcwwVar5 = ckasVar.b;
                Object obj14 = ckasVar.a;
                fctl.b(obj4);
                fcwwVar6 = obj14;
                fcylVar3 = fcylVar4;
                z7 = z9;
                evvpVar = evvpVar3;
                i13 = i30;
                i16 = i27;
                str3 = str13;
                z5 = z11;
                z6 = z10;
                cmmhVar = cmmhVar5;
                i4 = i29;
                enwrVar = enwrVar5;
                i11 = i28;
                dggpVar = dggpVar5;
                i12 = i31;
                i15 = i32;
                objC = obj4;
                optional2 = optional4;
                str5 = str12;
                z4 = (Boolean) objC;
                z = z7;
                i2 = i16;
                iA = i15;
                str2 = str5;
                i3 = i14;
                i = i11;
                it2 = it3;
                str = str6;
                i5 = i12;
                z2 = z5;
                i6 = i13;
                z3 = z6;
                ckasVar3 = ckasVar;
                optional = optional2;
                fcylVar = fcylVar3;
                fcwwVar4 = fcwwVar5;
                fcwwVar3 = fcwwVar6;
                int i33 = i4;
                if (((dflm) ckbkVar.A.b()).a()) {
                }
                i9 = i8;
                if (((dflk) ckbkVar.C.b()).a()) {
                }
                ckasVar3.a = fcwwVar3;
                ckasVar3.b = fcwwVar4;
                ckasVar3.c = it2;
                ckasVar3.r = cmmhVar;
                ckasVar3.s = enwrVar;
                ckasVar3.z = dggpVar;
                ckasVar3.t = str3;
                ckasVar3.u = evvpVar;
                ckasVar3.v = optional;
                ckasVar3.w = str2;
                int i34 = i7;
                ckasVar3.A = i34;
                String str14 = str4;
                ckasVar3.x = str14;
                Optional optional5 = optional;
                bool2 = bool;
                ckasVar3.y = bool2;
                ckasVar3.B = iA2;
                ckasVar3.d = fcwwVar4;
                fcww fcwwVar13 = fcwwVar4;
                ckasVar3.e = i5;
                ckasVar3.l = z2;
                ckasVar3.f = i6;
                ckasVar3.m = z3;
                ckasVar3.g = i33;
                int i35 = i;
                ckasVar3.h = i35;
                int i36 = i2;
                ckasVar3.i = i36;
                boolean z12 = z;
                ckasVar3.n = z12;
                int i37 = i3;
                ckasVar3.j = i37;
                ckasVar3.k = i9;
                ckasVar3.q = 5;
                objV = ckbkVar.v(dggpVar, ckasVar3);
                fcylVar2 = fcylVar;
                if (objV != fcylVar2) {
                }
            } else {
                if (i22 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i38 = ckasVar.k;
                int i39 = ckasVar.j;
                boolean z13 = ckasVar.n;
                int i40 = ckasVar.i;
                int i41 = ckasVar.h;
                int i42 = ckasVar.g;
                boolean z14 = ckasVar.m;
                int i43 = ckasVar.f;
                boolean z15 = ckasVar.l;
                int i44 = ckasVar.e;
                Object obj15 = ckasVar.d;
                int i45 = ckasVar.B;
                Boolean bool3 = ckasVar.y;
                String str15 = ckasVar.x;
                int i46 = ckasVar.A;
                String str16 = ckasVar.w;
                Optional optional6 = ckasVar.v;
                evvp evvpVar4 = ckasVar.u;
                String str17 = ckasVar.t;
                dggp dggpVar6 = ckasVar.z;
                enwr enwrVar6 = ckasVar.s;
                cmmh cmmhVar6 = ckasVar.r;
                Object obj16 = ckasVar.c;
                Object obj17 = ckasVar.b;
                Object obj18 = ckasVar.a;
                fctl.b(obj4);
                fcylVar2 = fcylVar4;
                boolean z16 = z14;
                int i47 = i45;
                boolean z17 = z13;
                String str18 = str15;
                int i48 = i46;
                String str19 = str16;
                dggp dggpVar7 = dggpVar6;
                Iterator it7 = obj16;
                fcww fcwwVar14 = obj17;
                i8 = 0;
                i6 = i43;
                boolean z18 = z15;
                fcww fcwwVar15 = obj15;
                Optional optional7 = optional6;
                cmmhVar = cmmhVar6;
                fcww fcwwVar16 = obj18;
                objV = obj4;
                evvp evvpVar5 = evvpVar4;
                String str20 = str17;
                enwr enwrVar7 = enwrVar6;
                int i49 = i44;
                ckasVar3 = ckasVar;
                bool2 = bool3;
                boolean z19 = 1 == i42 ? i8 : 1;
                boolean z20 = 1 == i41 ? i8 : 1;
                boolean z21 = 1 == i39 ? i8 : 1;
                boolean z22 = 1 == i38 ? i8 : 1;
                boolean z23 = 1 == i40 ? i8 : 1;
                boolean zBooleanValue = ((Boolean) objV).booleanValue();
                String str21 = cmmhVar.u;
                str21.getClass();
                str20.getClass();
                enwrVar7.getClass();
                int i50 = cmmhVar.d;
                optional7.getClass();
                bool2.getClass();
                fcwwVar15.add(new ckcg(zBooleanValue, dggpVar7, i6, str21, str20, enwrVar7, i50, i49, evvpVar5, optional7, z18, z16, i48, str19, z19, z20, str18, z17, z21, z22, z23, bool2.booleanValue(), i47));
                fcwwVar2 = fcwwVar14;
                it = it7;
                ckasVar2 = ckasVar3;
                fcwwVar = fcwwVar16;
                fcylVar4 = fcylVar2;
                ckbkVar = this;
                if (it.hasNext()) {
                    cmmh cmmhVar7 = (cmmh) it.next();
                    String str22 = cmmhVar7.c;
                    str22.getClass();
                    dggp dggpVar8 = new dggp(str22);
                    ekrg ekrgVar = a;
                    ekrd ekrdVar = (ekrd) ekrgVar.h().h("com/google/android/apps/messaging/shared/rcsdata/settings/RcsSettingsDataServiceImpl", "getRcsSettingsSimInfo", 440, "RcsSettingsDataServiceImpl.kt");
                    dhiz dhizVar = dhiz.SIM_ID;
                    ekrdVar.t("fetching RcsSettingsSimInfo for rcsProvisioningId: %s", dhizVar.c(dggo.a(dggpVar8).a));
                    boolean z24 = ((aqsq) ckbkVar.B.b()).a() && ((cjpl) ckbkVar.x.b()).a(dggpVar8);
                    if (ckbkVar.b(dggpVar8) == ckcc.PER_SIM_TOGGLE_STATE_PROVISIONING_RULE_DISABLED || z24) {
                        fcylVar2 = fcylVar4;
                        ((ekrd) ekrgVar.e().h("com/google/android/apps/messaging/shared/rcsdata/settings/RcsSettingsDataServiceImpl", "getRcsSettingsSimInfo", 447, "RcsSettingsDataServiceImpl.kt")).t("Provisioning rule disabled, skipping RcsSettingsSimInfo for rcsProvisioningId: %s", dhizVar.c(dggo.a(dggpVar8).a));
                    } else {
                        enwr enwrVarV = ((chza) ((cqbm) ckbkVar.i.b()).a()).v(dggpVar8);
                        if (enwrVarV != enwr.DISABLED_SIM_ABSENT) {
                            Optional optionalA = ((cefq) ckbkVar.v.b()).a(dggpVar8);
                            final fdap fdapVar = new fdap() { // from class: cjzs
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdap
                                public final Object invoke(Object obj19) {
                                    return ((alqm) obj19).F().toString();
                                }
                            };
                            String str23 = (String) optionalA.map(new Function() { // from class: cjzt
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo536andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                public final Object apply(Object obj19) {
                                    return fdapVar.invoke(obj19);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            }).orElse("");
                            ckasVar2.a = fcwwVar;
                            ckasVar2.b = fcwwVar2;
                            ckasVar2.c = it;
                            ckasVar2.r = cmmhVar7;
                            ckasVar2.s = enwrVarV;
                            ckasVar2.z = dggpVar8;
                            ckasVar2.t = str23;
                            ckasVar2.u = null;
                            ckasVar2.v = null;
                            ckasVar2.w = null;
                            ckasVar2.A = 0;
                            ckasVar2.x = null;
                            ckasVar2.y = null;
                            ckasVar2.B = 0;
                            ckasVar2.d = null;
                            ckasVar2.q = 1;
                            Object objS = ckbkVar.s(dggpVar8, ckasVar2);
                            if (objS != fcylVar4) {
                                fcwwVar11 = fcwwVar;
                                obj3 = objS;
                                fcwwVar12 = fcwwVar2;
                                ckasVar = ckasVar2;
                                str7 = str23;
                                it6 = it;
                                dggpVar2 = dggpVar8;
                                cmmhVar2 = cmmhVar7;
                                enwrVar2 = enwrVarV;
                                int iIntValue2 = ((Number) obj3).intValue();
                                ckasVar.a = fcwwVar11;
                                ckasVar.b = fcwwVar12;
                                ckasVar.c = it6;
                                ckasVar.r = cmmhVar2;
                                ckasVar.s = enwrVar2;
                                ckasVar.z = dggpVar2;
                                ckasVar.t = str7;
                                ckasVar.e = iIntValue2;
                                ckasVar.q = 2;
                                objT = ckbkVar.t(dggpVar2, ckasVar);
                                if (objT != fcylVar4) {
                                    ckas ckasVar5 = ckasVar;
                                    i20 = iIntValue2;
                                    obj2 = objT;
                                    fcwwVar9 = fcwwVar11;
                                    fcwwVar10 = fcwwVar12;
                                    it5 = it6;
                                    cmmhVar = cmmhVar2;
                                    enwrVar = enwrVar2;
                                    dggpVar = dggpVar2;
                                    str3 = str7;
                                    ckasVar4 = ckasVar5;
                                    evvp evvpVar22 = (evvp) obj2;
                                    cjxi cjxiVar2 = (cjxi) ckbkVar.t.b();
                                    final String str102 = dggo.a(dggpVar).a;
                                    eiju eijuVarH2 = cjxiVar2.d().h(new ejvr() { // from class: cjvm
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.ejvr
                                        public final Object apply(Object obj112) {
                                            return Optional.ofNullable((cjtu) DesugarCollections.unmodifiableMap(((cjuu) obj112).h).get(dhhe.g("phone_number_record_for_sim_", str102)));
                                        }
                                    }, eoqg.a);
                                    ckasVar4.a = fcwwVar9;
                                    ckasVar4.b = fcwwVar10;
                                    ckasVar4.c = it5;
                                    ckasVar4.r = cmmhVar;
                                    ckasVar4.s = enwrVar;
                                    ckasVar4.z = dggpVar;
                                    ckasVar4.t = str3;
                                    ckasVar4.u = evvpVar22;
                                    ckasVar4.e = i20;
                                    ckasVar4.q = 3;
                                    objC2 = fdxs.c(eijuVarH2, ckasVar4);
                                    if (objC2 != fcylVar4) {
                                        ckas ckasVar6 = ckasVar4;
                                        evvpVar = evvpVar22;
                                        obj = objC2;
                                        i17 = i20;
                                        ckasVar = ckasVar6;
                                        it4 = it5;
                                        fcwwVar8 = fcwwVar10;
                                        fcwwVar7 = fcwwVar9;
                                        Optional optional32 = (Optional) obj;
                                        boolean zA = !dfpi.z() ? ((cebq) ckbkVar.k.b()).c(dggo.a(dggpVar).a).w : dfar.a();
                                        int i252 = cmmhVar.e;
                                        if (!((apwv) ckbkVar.h.b()).a() || ((arwz) ckbkVar.n.b()).a()) {
                                            i252 = cmmhVar.e + 1;
                                        }
                                        fcsu fcsuVar2 = ckbkVar.k;
                                        fcylVar = fcylVar4;
                                        iA = etta.a(((cebq) fcsuVar2.b()).c(cmmhVar.c).p);
                                        if (iA == 0) {
                                            iA = 1;
                                        }
                                        i13 = i252;
                                        str2 = ((cebq) fcsuVar2.b()).c(cmmhVar.c).q;
                                        str2.getClass();
                                        z5 = zA;
                                        String str112 = ((cebq) fcsuVar2.b()).c(cmmhVar.c).r;
                                        str112.getClass();
                                        i12 = i17;
                                        boolean zF2 = fdbq.f(((cmlb) ckbkVar.g.b()).a().c, cmmhVar.c);
                                        if (dfpi.z()) {
                                            z8 = zF2;
                                            i18 = 0;
                                            i19 = 0;
                                            i11 = 0;
                                        } else {
                                            z8 = zF2;
                                            int i51 = (((cebq) fcsuVar2.b()).c(dggo.a(dggpVar).a).t && ((cebq) fcsuVar2.b()).c(dggo.a(dggpVar).a).n) ? 1 : 0;
                                            boolean z25 = ((cebq) fcsuVar2.b()).c(dggo.a(dggpVar).a).o;
                                            if (((arwz) ckbkVar.n.b()).a()) {
                                                i19 = (!((cebq) fcsuVar2.b()).c(dggo.a(dggpVar).a).n || ((cebq) fcsuVar2.b()).c(dggo.a(dggpVar).a).t) ? 0 : 1;
                                                i18 = i51;
                                                i11 = z25 ? 1 : 0;
                                            } else {
                                                i18 = i51;
                                                i11 = z25 ? 1 : 0;
                                                i19 = 0;
                                            }
                                        }
                                        i4 = i18;
                                        boolean zB2 = ((crny) ckbkVar.z.b()).h(cmmhVar.d).B();
                                        int i52 = ((cqey) ((cqbm) ckbkVar.l.b()).a()).d(0, cmmhVar.d) != cqgk.AVAILABLE ? 1 : 0;
                                        if (((arwx) ckbkVar.p.b()).a()) {
                                            str = str112;
                                            z4 = false;
                                            fcwwVar4 = fcwwVar8;
                                            i3 = i52;
                                            i2 = i19;
                                            i = i11;
                                            z = zB2;
                                            ckasVar3 = ckasVar;
                                            i5 = i12;
                                            optional = optional32;
                                            z2 = z5;
                                            i6 = i13;
                                            z3 = z8;
                                            it2 = it4;
                                            fcwwVar3 = fcwwVar7;
                                            int i332 = i4;
                                            if (((dflm) ckbkVar.A.b()).a()) {
                                            }
                                            i9 = i8;
                                            if (((dflk) ckbkVar.C.b()).a()) {
                                            }
                                            ckasVar3.a = fcwwVar3;
                                            ckasVar3.b = fcwwVar4;
                                            ckasVar3.c = it2;
                                            ckasVar3.r = cmmhVar;
                                            ckasVar3.s = enwrVar;
                                            ckasVar3.z = dggpVar;
                                            ckasVar3.t = str3;
                                            ckasVar3.u = evvpVar;
                                            ckasVar3.v = optional;
                                            ckasVar3.w = str2;
                                            int i342 = i7;
                                            ckasVar3.A = i342;
                                            String str142 = str4;
                                            ckasVar3.x = str142;
                                            Optional optional52 = optional;
                                            bool2 = bool;
                                            ckasVar3.y = bool2;
                                            ckasVar3.B = iA2;
                                            ckasVar3.d = fcwwVar4;
                                            fcww fcwwVar132 = fcwwVar4;
                                            ckasVar3.e = i5;
                                            ckasVar3.l = z2;
                                            ckasVar3.f = i6;
                                            ckasVar3.m = z3;
                                            ckasVar3.g = i332;
                                            int i352 = i;
                                            ckasVar3.h = i352;
                                            int i362 = i2;
                                            ckasVar3.i = i362;
                                            boolean z122 = z;
                                            ckasVar3.n = z122;
                                            int i372 = i3;
                                            ckasVar3.j = i372;
                                            ckasVar3.k = i9;
                                            ckasVar3.q = 5;
                                            objV = ckbkVar.v(dggpVar, ckasVar3);
                                            fcylVar2 = fcylVar;
                                            if (objV != fcylVar2) {
                                            }
                                        } else {
                                            eiju eijuVarC = ((cjpo) ckbkVar.o.b()).c(cmmhVar.d);
                                            ckasVar.a = fcwwVar7;
                                            ckasVar.b = fcwwVar8;
                                            ckasVar.c = it4;
                                            ckasVar.r = cmmhVar;
                                            ckasVar.s = enwrVar;
                                            ckasVar.z = dggpVar;
                                            ckasVar.t = str3;
                                            ckasVar.u = evvpVar;
                                            ckasVar.v = optional32;
                                            ckasVar.w = str2;
                                            ckasVar.A = iA;
                                            ckasVar.x = str112;
                                            ckasVar.e = i12;
                                            ckasVar.l = z5;
                                            ckasVar.f = i13;
                                            ckasVar.m = z8;
                                            ckasVar.g = i4;
                                            ckasVar.h = i11;
                                            ckasVar.i = i19;
                                            ckasVar.n = zB2;
                                            ckasVar.j = i52;
                                            ckasVar.q = 4;
                                            objC = fdxs.c(eijuVarC, ckasVar);
                                            fcylVar3 = fcylVar;
                                            if (objC == fcylVar3) {
                                                return fcylVar3;
                                            }
                                            i15 = iA;
                                            z7 = zB2;
                                            it3 = it4;
                                            i16 = i19;
                                            i14 = i52;
                                            str6 = str112;
                                            str5 = str2;
                                            optional2 = optional32;
                                            fcwwVar5 = fcwwVar8;
                                            z6 = z8;
                                            fcwwVar6 = fcwwVar7;
                                            z4 = (Boolean) objC;
                                            z = z7;
                                            i2 = i16;
                                            iA = i15;
                                            str2 = str5;
                                            i3 = i14;
                                            i = i11;
                                            it2 = it3;
                                            str = str6;
                                            i5 = i12;
                                            z2 = z5;
                                            i6 = i13;
                                            z3 = z6;
                                            ckasVar3 = ckasVar;
                                            optional = optional2;
                                            fcylVar = fcylVar3;
                                            fcwwVar4 = fcwwVar5;
                                            fcwwVar3 = fcwwVar6;
                                            int i3322 = i4;
                                            if (((dflm) ckbkVar.A.b()).a()) {
                                                boolean z26 = cmmhVar.o;
                                                bool = z4;
                                                str4 = str;
                                                i7 = iA;
                                                boolean zEquals = ((cjqo) Map.EL.getOrDefault(DesugarCollections.unmodifiableMap(new evtf(((cjuu) ((cjxi) ckbkVar.t.b()).d.l()).t, cjuu.v)), cmmhVar.c, cjqo.FI_MULTI_SYNC_STATUS_UNSPECIFIED)).equals(cjqo.FI_MULTI_SYNC_STATUS_ENABLED);
                                                dgiq dgiqVarF = ((dgrs) ckbkVar.w.b()).f(cmmhVar.c);
                                                if (dgiqVarF.S()) {
                                                    i8 = 0;
                                                } else {
                                                    i8 = 0;
                                                    if (Integer.valueOf(dgiqVarF.e()).equals(0)) {
                                                        i10 = 1;
                                                    }
                                                    if (!z26 && zEquals && i10 != 0) {
                                                        i9 = 1;
                                                    }
                                                    if (((dflk) ckbkVar.C.b()).a()) {
                                                        iA2 = ettr.a(((cebq) ckbkVar.k.b()).c(dggo.a(dggpVar).a).G);
                                                        if (iA2 == 0) {
                                                            iA2 = 1;
                                                        }
                                                    } else {
                                                        iA2 = 2;
                                                    }
                                                    ckasVar3.a = fcwwVar3;
                                                    ckasVar3.b = fcwwVar4;
                                                    ckasVar3.c = it2;
                                                    ckasVar3.r = cmmhVar;
                                                    ckasVar3.s = enwrVar;
                                                    ckasVar3.z = dggpVar;
                                                    ckasVar3.t = str3;
                                                    ckasVar3.u = evvpVar;
                                                    ckasVar3.v = optional;
                                                    ckasVar3.w = str2;
                                                    int i3422 = i7;
                                                    ckasVar3.A = i3422;
                                                    String str1422 = str4;
                                                    ckasVar3.x = str1422;
                                                    Optional optional522 = optional;
                                                    bool2 = bool;
                                                    ckasVar3.y = bool2;
                                                    ckasVar3.B = iA2;
                                                    ckasVar3.d = fcwwVar4;
                                                    fcww fcwwVar1322 = fcwwVar4;
                                                    ckasVar3.e = i5;
                                                    ckasVar3.l = z2;
                                                    ckasVar3.f = i6;
                                                    ckasVar3.m = z3;
                                                    ckasVar3.g = i3322;
                                                    int i3522 = i;
                                                    ckasVar3.h = i3522;
                                                    int i3622 = i2;
                                                    ckasVar3.i = i3622;
                                                    boolean z1222 = z;
                                                    ckasVar3.n = z1222;
                                                    int i3722 = i3;
                                                    ckasVar3.j = i3722;
                                                    ckasVar3.k = i9;
                                                    ckasVar3.q = 5;
                                                    objV = ckbkVar.v(dggpVar, ckasVar3);
                                                    fcylVar2 = fcylVar;
                                                    if (objV != fcylVar2) {
                                                        return fcylVar2;
                                                    }
                                                    i47 = iA2;
                                                    i48 = i3422;
                                                    str19 = str2;
                                                    str18 = str1422;
                                                    z16 = z3;
                                                    i41 = i3522;
                                                    i40 = i3622;
                                                    z17 = z1222;
                                                    i39 = i3722;
                                                    evvpVar5 = evvpVar;
                                                    dggpVar7 = dggpVar;
                                                    z18 = z2;
                                                    i49 = i5;
                                                    optional7 = optional522;
                                                    i38 = i9;
                                                    str20 = str3;
                                                    enwrVar7 = enwrVar;
                                                    i42 = i3322;
                                                    fcwwVar14 = fcwwVar1322;
                                                    fcwwVar15 = fcwwVar14;
                                                    it7 = it2;
                                                    fcwwVar16 = fcwwVar3;
                                                    if (1 == i42) {
                                                    }
                                                    if (1 == i41) {
                                                    }
                                                    if (1 == i39) {
                                                    }
                                                    if (1 == i38) {
                                                    }
                                                    if (1 == i40) {
                                                    }
                                                    boolean zBooleanValue2 = ((Boolean) objV).booleanValue();
                                                    String str212 = cmmhVar.u;
                                                    str212.getClass();
                                                    str20.getClass();
                                                    enwrVar7.getClass();
                                                    int i502 = cmmhVar.d;
                                                    optional7.getClass();
                                                    bool2.getClass();
                                                    fcwwVar15.add(new ckcg(zBooleanValue2, dggpVar7, i6, str212, str20, enwrVar7, i502, i49, evvpVar5, optional7, z18, z16, i48, str19, z19, z20, str18, z17, z21, z22, z23, bool2.booleanValue(), i47));
                                                    fcwwVar2 = fcwwVar14;
                                                    it = it7;
                                                    ckasVar2 = ckasVar3;
                                                    fcwwVar = fcwwVar16;
                                                }
                                                i10 = i8;
                                                if (!z26) {
                                                }
                                            } else {
                                                i7 = iA;
                                                bool = z4;
                                                str4 = str;
                                                i8 = 0;
                                            }
                                            i9 = i8;
                                            if (((dflk) ckbkVar.C.b()).a()) {
                                            }
                                            ckasVar3.a = fcwwVar3;
                                            ckasVar3.b = fcwwVar4;
                                            ckasVar3.c = it2;
                                            ckasVar3.r = cmmhVar;
                                            ckasVar3.s = enwrVar;
                                            ckasVar3.z = dggpVar;
                                            ckasVar3.t = str3;
                                            ckasVar3.u = evvpVar;
                                            ckasVar3.v = optional;
                                            ckasVar3.w = str2;
                                            int i34222 = i7;
                                            ckasVar3.A = i34222;
                                            String str14222 = str4;
                                            ckasVar3.x = str14222;
                                            Optional optional5222 = optional;
                                            bool2 = bool;
                                            ckasVar3.y = bool2;
                                            ckasVar3.B = iA2;
                                            ckasVar3.d = fcwwVar4;
                                            fcww fcwwVar13222 = fcwwVar4;
                                            ckasVar3.e = i5;
                                            ckasVar3.l = z2;
                                            ckasVar3.f = i6;
                                            ckasVar3.m = z3;
                                            ckasVar3.g = i3322;
                                            int i35222 = i;
                                            ckasVar3.h = i35222;
                                            int i36222 = i2;
                                            ckasVar3.i = i36222;
                                            boolean z12222 = z;
                                            ckasVar3.n = z12222;
                                            int i37222 = i3;
                                            ckasVar3.j = i37222;
                                            ckasVar3.k = i9;
                                            ckasVar3.q = 5;
                                            objV = ckbkVar.v(dggpVar, ckasVar3);
                                            fcylVar2 = fcylVar;
                                            if (objV != fcylVar2) {
                                            }
                                        }
                                    }
                                }
                            }
                            return fcylVar4;
                        }
                        ((ekrd) ekrgVar.e().h("com/google/android/apps/messaging/shared/rcsdata/settings/RcsSettingsDataServiceImpl", "getRcsSettingsSimInfo", 464, "RcsSettingsDataServiceImpl.kt")).t("Availability is DISABLED_SIM_ABSENT, skipping RcsSettingsSimInfo for rcsProvisioningId: %s", dhizVar.c(dggo.a(dggpVar8).a));
                        fcylVar2 = fcylVar4;
                    }
                    fcylVar4 = fcylVar2;
                    ckbkVar = this;
                    if (it.hasNext()) {
                        return fcva.al(fcva.a(fcwwVar), new ckar());
                    }
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r14v5, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x007a, code lost:
    
        if (r1 != r3) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0096, code lost:
    
        if (r1 != r3) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x0137 -> B:14:0x0044). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object y(fcxy fcxyVar) throws Throwable {
        ckaw ckawVar;
        Set setB;
        Iterator it;
        fcww fcwwVar;
        fcww fcwwVar2;
        boolean z;
        boolean z2;
        if (fcxyVar instanceof ckaw) {
            ckawVar = (ckaw) fcxyVar;
            int i = ckawVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ckawVar.e = i - Integer.MIN_VALUE;
            } else {
                ckawVar = new ckaw(this, fcxyVar);
            }
        }
        Object objK = ckawVar.c;
        Object obj = fcyl.a;
        int i2 = ckawVar.e;
        int i3 = 3;
        if (i2 == 0) {
            fctl.b(objK);
            if (this.m.b()) {
                cmlb cmlbVar = (cmlb) this.g.b();
                cmla cmlaVar = cmla.a;
                ckawVar.e = 1;
                objK = cmlbVar.l(cmlaVar, ckawVar);
            } else {
                cmlb cmlbVar2 = (cmlb) this.g.b();
                ckawVar.e = 2;
                objK = cmlbVar2.k(ckawVar);
            }
            return obj;
        }
        if (i2 == 1) {
            fctl.b(objK);
            cmmh cmmhVar = (cmmh) objK;
            setB = cmmhVar != null ? fcwm.b(cmmhVar) : fcvq.a;
        } else if (i2 == 2) {
            fctl.b(objK);
            setB = (Set) objK;
        } else {
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean z3 = ckawVar.b;
            fcwwVar2 = ckawVar.l;
            ckbw ckbwVar = ckawVar.h;
            dggp dggpVar = ckawVar.k;
            String str = ckawVar.g;
            cmmh cmmhVar2 = ckawVar.f;
            Object obj2 = ckawVar.a;
            fcww fcwwVar3 = ckawVar.j;
            fcwwVar = ckawVar.i;
            fctl.b(objK);
            fcww fcwwVar4 = fcwwVar3;
            Iterator it2 = obj2;
            boolean z4 = z3;
            fcww fcwwVar5 = fcwwVar;
            cmmh cmmhVar3 = cmmhVar2;
            Iterator it3 = it2;
            ckbw ckbwVar2 = ckbwVar;
            dggp dggpVar2 = dggpVar;
            String str2 = str;
            boolean zBooleanValue = ((Boolean) objK).booleanValue();
            int i4 = cmmhVar3.e;
            String str3 = cmmhVar3.u;
            str3.getClass();
            etsz etszVarC = ((cebq) this.k.b()).c(dggo.a(dggpVar2).a);
            if (etszVarC.n) {
                if (etszVarC.t) {
                    z2 = !E();
                } else {
                    z = false;
                    if (((crqv) this.r.b()).d("rcs_tos_state", 0) != 2) {
                        z2 = true;
                    }
                }
                fcwwVar2.add(new ckci(zBooleanValue, dggpVar2, i4, str3, str2, ckbwVar2, z2, z4));
                fcwwVar = fcwwVar5;
                fcwwVar2 = fcwwVar4;
                it = it3;
                i3 = 3;
                if (!it.hasNext()) {
                    return fcva.al(fcva.a(fcwwVar), new ckav());
                }
                cmmhVar2 = (cmmh) it.next();
                String str4 = cmmhVar2.c;
                str4.getClass();
                dggpVar = new dggp(str4);
                Optional optionalA = ((cefq) this.v.b()).a(dggpVar);
                final fdap fdapVar = new fdap() { // from class: cjzr
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj3) {
                        return ((alqm) obj3).F().toString();
                    }
                };
                Optional map = optionalA.map(new Function() { // from class: cjzu
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj3) {
                        return fdapVar.invoke(obj3);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                map.getClass();
                str = (String) fdct.a(map, "");
                ckbwVar = ((chza) ((cqbm) this.i.b()).a()).v(dggpVar) == enwr.AVAILABLE ? ckbw.CODE_CONNECTED : ckbw.CODE_UNKNOWN;
                etsz etszVarC2 = ((cebq) this.k.b()).c(dggo.a(dggpVar).a);
                z3 = etszVarC2.n && !etszVarC2.t;
                ckawVar.i = fcwwVar;
                ckawVar.j = fcwwVar2;
                ckawVar.a = it;
                ckawVar.f = cmmhVar2;
                ckawVar.g = str;
                ckawVar.k = dggpVar;
                ckawVar.h = ckbwVar;
                ckawVar.l = fcwwVar2;
                ckawVar.b = z3;
                ckawVar.e = i3;
                objK = v(dggpVar, ckawVar);
                if (objK != obj) {
                    fcwwVar4 = fcwwVar2;
                    it2 = it;
                    boolean z42 = z3;
                    fcww fcwwVar52 = fcwwVar;
                    cmmh cmmhVar32 = cmmhVar2;
                    Iterator it32 = it2;
                    ckbw ckbwVar22 = ckbwVar;
                    dggp dggpVar22 = dggpVar;
                    String str22 = str;
                    boolean zBooleanValue2 = ((Boolean) objK).booleanValue();
                    int i42 = cmmhVar32.e;
                    String str32 = cmmhVar32.u;
                    str32.getClass();
                    etsz etszVarC3 = ((cebq) this.k.b()).c(dggo.a(dggpVar22).a);
                    if (etszVarC3.n) {
                    }
                }
                return obj;
            }
            z = false;
            z2 = z;
            fcwwVar2.add(new ckci(zBooleanValue2, dggpVar22, i42, str32, str22, ckbwVar22, z2, z42));
            fcwwVar = fcwwVar52;
            fcwwVar2 = fcwwVar4;
            it = it32;
            i3 = 3;
            if (!it.hasNext()) {
            }
        }
        fcww fcwwVar6 = new fcww((byte[]) null);
        it = setB.iterator();
        fcwwVar = fcwwVar6;
        fcwwVar2 = fcwwVar;
        if (!it.hasNext()) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object z(dggn dggnVar, ckcc ckccVar, fcxy fcxyVar) {
        Object objA = fdin.a(eicg.a(this.d), new ckbd(null, this, dggnVar, ckccVar), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }
}
