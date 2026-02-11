package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.telephony.CarrierConfigManager;
import android.telephony.SubscriptionInfo;
import com.google.android.ims.util.common.RcsIntents;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cmjx implements cmjl {
    private final AtomicBoolean A;
    public final Context c;
    public final fdjx d;
    public final fcsu e;
    public final fcsu f;
    public final fcsu g;
    public final cmjk h;
    public final fcsu i;
    public final fcsu j;
    public final fcsu k;
    public final fcsu l;
    public final arum m;
    private final fdjx o;
    private final fcsu p;
    private final fcsu q;
    private final fcsu r;
    private final fcsu s;
    private final fcsu t;
    private final fcsu u;
    private final fcsu v;
    private final aruo w;
    private final arun x;
    private final fcsu y;
    private final fcsu z;
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/simstatetracker/PhoneSimsStateUpdaterImpl");
    private static final feav n = new feaz();
    public static final feav b = new feaz();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cmjx(Context context, fdjx fdjxVar, fdjx fdjxVar2, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, cmjk cmjkVar, fcsu fcsuVar8, fcsu fcsuVar9, fcsu fcsuVar10, fcsu fcsuVar11, fcsu fcsuVar12, fcsu fcsuVar13, fcsu fcsuVar14, fcsu fcsuVar15, aruo aruoVar, arun arunVar, fcsu fcsuVar16, fcsu fcsuVar17, arum arumVar, fcsu fcsuVar18) {
        context.getClass();
        fdjxVar.getClass();
        fdjxVar2.getClass();
        fcsuVar.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        fcsuVar7.getClass();
        cmjkVar.getClass();
        fcsuVar8.getClass();
        fcsuVar9.getClass();
        fcsuVar10.getClass();
        fcsuVar12.getClass();
        fcsuVar13.getClass();
        fcsuVar14.getClass();
        fcsuVar15.getClass();
        fcsuVar16.getClass();
        fcsuVar17.getClass();
        fcsuVar18.getClass();
        this.c = context;
        this.o = fdjxVar;
        this.d = fdjxVar2;
        this.e = fcsuVar;
        this.p = fcsuVar2;
        this.q = fcsuVar3;
        this.f = fcsuVar4;
        this.g = fcsuVar7;
        this.h = cmjkVar;
        this.i = fcsuVar8;
        this.r = fcsuVar9;
        this.s = fcsuVar10;
        this.j = fcsuVar11;
        this.t = fcsuVar12;
        this.u = fcsuVar13;
        this.k = fcsuVar14;
        this.v = fcsuVar15;
        this.w = aruoVar;
        this.x = arunVar;
        this.l = fcsuVar16;
        this.y = fcsuVar17;
        this.m = arumVar;
        this.z = fcsuVar18;
        this.A = new AtomicBoolean(true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Set j(Set set, Set set2) {
        if (fdbq.f(set, set2)) {
            return fcvq.a;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = set2.iterator();
        int i = 0;
        while (it.hasNext()) {
            cmmh cmmhVar = (cmmh) it.next();
            Iterator it2 = set.iterator();
            while (it2.hasNext()) {
                cmmh cmmhVar2 = (cmmh) it2.next();
                if (fdbq.f(cmmhVar.c, cmmhVar2.c) || cmmhVar.d == cmmhVar2.d || fdbq.f(cmmhVar.f, cmmhVar2.f)) {
                    i++;
                    LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                    if (!fdbq.f(cmmhVar.c, cmmhVar2.c)) {
                        linkedHashSet2.add(eoay.DIFFERENCE_TYPE_SUBSCRIPTION_MODIFIED_PII_SIM_ID);
                    }
                    if (!fdbq.f(cmmhVar.f, cmmhVar2.f)) {
                        linkedHashSet2.add(eoay.DIFFERENCE_TYPE_SUBSCRIPTION_MODIFIED_PII_IMSI);
                    }
                    if (!fdbq.f(cmmhVar.g, cmmhVar2.g)) {
                        linkedHashSet2.add(eoay.DIFFERENCE_TYPE_SUBSCRIPTION_MODIFIED_PII_PHONE_NUMBER);
                    }
                    if (!fdbq.f(cmmhVar.n, cmmhVar2.n)) {
                        linkedHashSet2.add(eoay.DIFFERENCE_TYPE_SUBSCRIPTION_MODIFIED_PII_ICCID);
                    }
                    if (!fdbq.f(cmmhVar.q, cmmhVar2.q)) {
                        linkedHashSet2.add(eoay.DIFFERENCE_TYPE_SUBSCRIPTION_MODIFIED_PII_FORMATTED_PHONE_MSISDN);
                    }
                    if (cmmhVar.d != cmmhVar2.d || cmmhVar.e != cmmhVar2.e || !fdbq.f(cmmhVar.h, cmmhVar2.h) || !fdbq.f(cmmhVar.i, cmmhVar2.i) || !fdbq.f(cmmhVar.j, cmmhVar2.j) || !fdbq.f(cmmhVar.k, cmmhVar2.k) || !fdbq.f(cmmhVar.l, cmmhVar2.l) || cmmhVar.m != cmmhVar2.m || cmmhVar.o != cmmhVar2.o || !fdbq.f(cmmhVar.p, cmmhVar2.p) || !fdbq.f(cmmhVar.r, cmmhVar2.r) || !fdbq.f(cmmhVar.s, cmmhVar2.s) || !fdbq.f(cmmhVar.t, cmmhVar2.t) || !fdbq.f(cmmhVar.u, cmmhVar2.u)) {
                        linkedHashSet2.add(eoay.DIFFERENCE_TYPE_SUBSCRIPTION_MODIFIED_NON_PII_FIELDS);
                    }
                    linkedHashSet.addAll(linkedHashSet2);
                }
            }
        }
        if (i != set.size()) {
            linkedHashSet.add(eoay.DIFFERENCE_TYPE_SUBSCRIPTION_REMOVED);
        }
        if (i != set2.size()) {
            linkedHashSet.add(eoay.DIFFERENCE_TYPE_SUBSCRIPTION_ADDED);
        }
        return linkedHashSet;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final dhkv l(int i) {
        if (!this.w.a()) {
            return dhkv.g(this.c).f(i);
        }
        dhkv dhkvVarF = dhkv.g(this.c).f(i);
        if (dhkvVarF == null) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleSimStateTracker");
            ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/simstatetracker/PhoneSimsStateUpdaterImpl", "createSafeTelephonyManager-0jkzt_0", 1135, "PhoneSimsStateUpdaterImpl.kt")).t("getSimOperator: TelephonyManager is null for subscription ID %s", new dggr(i));
        }
        return dhkvVarF;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final String m(int i) throws dhkf {
        String strI;
        String strI2;
        if (Build.VERSION.SDK_INT >= 33) {
            if (((asce) this.z.b()).a()) {
                try {
                    String strC = dhks.b(this.c).c(i);
                    strC.getClass();
                    if (strC.length() != 0) {
                        return strC;
                    }
                } catch (dhkf unused) {
                    ekrw ekrwVarJ = a.j();
                    ekrwVarJ.X(eksq.a, "BugleSimStateTracker");
                    ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/simstatetracker/PhoneSimsStateUpdaterImpl", "getRawMsisdnInternal-0jkzt_0", 910, "PhoneSimsStateUpdaterImpl.kt")).q("getRawMsisdnInternal: Missing permissions for SubscriptionManager");
                } catch (IllegalStateException unused2) {
                    ekrw ekrwVarJ2 = a.j();
                    ekrwVarJ2.X(eksq.a, "BugleSimStateTracker");
                    ((ekrd) ekrwVarJ2.h("com/google/android/apps/messaging/shared/simstatetracker/PhoneSimsStateUpdaterImpl", "getRawMsisdnInternal-0jkzt_0", 906, "PhoneSimsStateUpdaterImpl.kt")).q("getRawMsisdnInternal: Telephony process currently unavailable");
                }
            } else {
                try {
                    String strC2 = dhks.b(this.c).c(i);
                    strC2.getClass();
                    if (strC2.length() != 0) {
                        return strC2;
                    }
                } catch (IllegalStateException unused3) {
                    ekrw ekrwVarJ3 = a.j();
                    ekrwVarJ3.X(eksq.a, "BugleSimStateTracker");
                    ((ekrd) ekrwVarJ3.h("com/google/android/apps/messaging/shared/simstatetracker/PhoneSimsStateUpdaterImpl", "getRawMsisdnInternal-0jkzt_0", 919, "PhoneSimsStateUpdaterImpl.kt")).q("getRawMsisdnInternal: Telephony process currently unavailable");
                }
            }
        }
        try {
            if (!this.w.a()) {
                dhkv dhkvVarL = l(i);
                return (dhkvVarL == null || (strI = dhkvVarL.i()) == null) ? "" : strI;
            }
            dhkv dhkvVarL2 = l(i);
            if (dhkvVarL2 == null || (strI2 = dhkvVarL2.i()) == null) {
                strI2 = "";
            }
            if (strI2.length() == 0) {
                ekrw ekrwVarJ4 = a.j();
                ekrwVarJ4.X(eksq.a, "BugleSimStateTracker");
                ((ekrd) ekrwVarJ4.h("com/google/android/apps/messaging/shared/simstatetracker/PhoneSimsStateUpdaterImpl", "getRawMsisdnInternal-0jkzt_0", 930, "PhoneSimsStateUpdaterImpl.kt")).t("getRawMsisdnInternal: line1Number is empty for subscription ID %s", new dggr(i));
            }
            return strI2;
        } catch (dhkf unused4) {
            ekrw ekrwVarJ5 = a.j();
            ekrwVarJ5.X(eksq.a, "BugleSimStateTracker");
            ((ekrd) ekrwVarJ5.h("com/google/android/apps/messaging/shared/simstatetracker/PhoneSimsStateUpdaterImpl", "getRawMsisdnInternal-0jkzt_0", 938, "PhoneSimsStateUpdaterImpl.kt")).q("getRawMsisdnInternal: Missing permissions for TelephonyManager");
            return "";
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void n(Set set) {
        Set set2 = (Set) this.k.b();
        if (!set2.isEmpty()) {
            auvw.k(this.d, null, null, new cmjp(set2, set, null), 3);
            return;
        }
        ekrw ekrwVarE = a.e();
        ekrwVarE.X(eksq.a, "BugleSimStateTracker");
        ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/simstatetracker/PhoneSimsStateUpdaterImpl", "handleMultiSimsLoaded", 639, "PhoneSimsStateUpdaterImpl.kt")).q("No sim changed listeners registered.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void o(String str) {
        if (str != null) {
            ((crqv) this.p.b()).h("is_fi_device_".concat(str), true);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean p(int i, String str) {
        String strI = i(str);
        boolean z = true;
        if (strI != null && ((crqv) this.p.b()).q("is_fi_device_".concat(strI), false)) {
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleSimStateTracker");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/simstatetracker/PhoneSimsStateUpdaterImpl", "isFiDevice-bYZ02fE", 998, "PhoneSimsStateUpdaterImpl.kt")).q("Found isFiDevice from Fi cache");
            return true;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                dhkv dhkvVarL = l(i);
                if (dhkvVarL != null && dhkvVarL.d() == 1989) {
                    o(strI);
                    return true;
                }
            } catch (dhkf unused) {
                ekrw ekrwVarJ = a.j();
                ekrwVarJ.X(eksq.a, "BugleSimStateTracker");
                ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/simstatetracker/PhoneSimsStateUpdaterImpl", "isFiDevice-bYZ02fE", 1014, "PhoneSimsStateUpdaterImpl.kt")).q("isFiDevice: Missing permissions for TelephonyManager");
            }
        }
        ekrw ekrwVarH2 = a.h();
        ekrwVarH2.X(eksq.a, "BugleSimStateTracker");
        ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/simstatetracker/PhoneSimsStateUpdaterImpl", "isFiDevice-bYZ02fE", 1019, "PhoneSimsStateUpdaterImpl.kt")).q("Looking up Fi through package names.");
        Object objA = dfbu.i.a();
        objA.getClass();
        String str2 = (String) objA;
        if (str2.length() == 0) {
            return false;
        }
        Iterator it = ejxk.d(",").g(str2).iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            String string = fdgn.x((String) it.next()).toString();
            if (string.length() != 0) {
                try {
                    if (dhkx.a(this.c).b(string, i)) {
                        break;
                    }
                } catch (dhkf unused2) {
                    ekrw ekrwVarH3 = a.h();
                    ekrwVarH3.X(eksq.a, "BugleSimStateTracker");
                    ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/shared/simstatetracker/PhoneSimsStateUpdaterImpl", "hasCarrierPrivileges-0_gSl_s", 1035, "PhoneSimsStateUpdaterImpl.kt")).q("Missing permissions for SystemApiManager");
                } catch (NoSuchMethodException unused3) {
                    ekrw ekrwVarH4 = a.h();
                    ekrwVarH4.X(eksq.a, "BugleSimStateTracker");
                    ((ekrd) ekrwVarH4.h("com/google/android/apps/messaging/shared/simstatetracker/PhoneSimsStateUpdaterImpl", "hasCarrierPrivileges-0_gSl_s", 1037, "PhoneSimsStateUpdaterImpl.kt")).q("Method not found in SystemApiManager");
                }
            }
        }
        if (z) {
            o(strI);
        }
        return z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final String q(String str) {
        if (str.length() == 0) {
            return "";
        }
        String strY = ((crmx) this.q.b()).y(str, false);
        strY.getClass();
        return strY;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final String r(String str, crof crofVar) {
        try {
            String strSubstring = str.substring(0, 3);
            strSubstring.getClass();
            return strSubstring;
        } catch (StringIndexOutOfBoundsException e) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleSimStateTracker");
            ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/shared/simstatetracker/PhoneSimsStateUpdaterImpl", "getMcc", 1086, "PhoneSimsStateUpdaterImpl.kt")).q("Invalid simOperator provided when setting MCC");
            return String.valueOf(crofVar.D()[0]);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final String s(String str, crof crofVar) {
        try {
            String strSubstring = str.substring(3);
            strSubstring.getClass();
            return strSubstring;
        } catch (StringIndexOutOfBoundsException e) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleSimStateTracker");
            ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/shared/simstatetracker/PhoneSimsStateUpdaterImpl", "getMnc", 1095, "PhoneSimsStateUpdaterImpl.kt")).q("Invalid simOperator provided when setting MNC");
            return String.valueOf(crofVar.D()[1]);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:14:0x0032 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r11v0, types: [cmjx] */
    /* JADX WARN: Type inference failed for: r12v0, types: [eoaz] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r12v3 */
    @Override // defpackage.cmjl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(eoaz eoazVar, fcxy fcxyVar) throws Throwable {
        cmjt cmjtVar;
        SecurityException e;
        eieu eieuVar;
        dhkf e2;
        if (fcxyVar instanceof cmjt) {
            cmjtVar = (cmjt) fcxyVar;
            int i = cmjtVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cmjtVar.c = i - Integer.MIN_VALUE;
            } else {
                cmjtVar = new cmjt(this, fcxyVar);
            }
        }
        Object obj = cmjtVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cmjtVar.c;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                eieuVar = cmjtVar.d;
                try {
                    fctl.b(obj);
                    fczl.a(eieuVar, null);
                    return obj;
                } catch (dhkf e3) {
                    e2 = e3;
                    ekrw ekrwVarJ = a.j();
                    ekrwVarJ.X(eksq.a, "BugleSimStateTracker");
                    ekrd ekrdVar = (ekrd) ((ekrd) ekrwVarJ).g(e2);
                    ekrdVar.Z(eksk.FULL);
                    ekrdVar.V(60, TimeUnit.SECONDS);
                    ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/simstatetracker/PhoneSimsStateUpdaterImpl", "updatePhoneSimsState", 153, "PhoneSimsStateUpdaterImpl.kt")).q("updatePhoneSimsState: Missing permissions for TelephonyManager");
                    k(1);
                    cmmd cmmdVar = (cmmd) cmme.a.createBuilder();
                    cmmdVar.getClass();
                    cmme cmmeVarA = cmmf.a(cmmdVar);
                    fczl.a(eieuVar, null);
                    return cmmeVarA;
                } catch (SecurityException e4) {
                    e = e4;
                    ekrw ekrwVarJ2 = a.j();
                    ekrwVarJ2.X(eksq.a, "BugleSimStateTracker");
                    ekrd ekrdVar2 = (ekrd) ((ekrd) ekrwVarJ2).g(e);
                    ekrdVar2.Z(eksk.FULL);
                    ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/simstatetracker/PhoneSimsStateUpdaterImpl", "updatePhoneSimsState", 163, "PhoneSimsStateUpdaterImpl.kt")).q("updatePhoneSimsState: Can't finish update due to security exception");
                    k(1);
                    cmmd cmmdVar2 = (cmmd) cmme.a.createBuilder();
                    cmmdVar2.getClass();
                    cmme cmmeVarA2 = cmmf.a(cmmdVar2);
                    fczl.a(eieuVar, null);
                    return cmmeVarA2;
                }
            }
            fctl.b(obj);
            eieu eieuVarA = eiiy.a("PhoneSimsStateUpdaterImpl#updatePhoneSimsState");
            try {
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "BugleSimStateTracker");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/simstatetracker/PhoneSimsStateUpdaterImpl", "updatePhoneSimsState", 136, "PhoneSimsStateUpdaterImpl.kt")).q("Updating PhoneSimState");
                k(2);
                try {
                    List listM = ((crny) this.e.b()).m();
                    cmjtVar.d = eieuVarA;
                    cmjtVar.c = 1;
                    Object objG = g(listM, eoazVar, cmjtVar);
                    if (objG == fcylVar) {
                        return fcylVar;
                    }
                    obj = objG;
                    eieuVar = eieuVarA;
                    fczl.a(eieuVar, null);
                    return obj;
                } catch (dhkf e5) {
                    e2 = e5;
                    eieuVar = eieuVarA;
                    ekrw ekrwVarJ3 = a.j();
                    ekrwVarJ3.X(eksq.a, "BugleSimStateTracker");
                    ekrd ekrdVar3 = (ekrd) ((ekrd) ekrwVarJ3).g(e2);
                    ekrdVar3.Z(eksk.FULL);
                    ekrdVar3.V(60, TimeUnit.SECONDS);
                    ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/simstatetracker/PhoneSimsStateUpdaterImpl", "updatePhoneSimsState", 153, "PhoneSimsStateUpdaterImpl.kt")).q("updatePhoneSimsState: Missing permissions for TelephonyManager");
                    k(1);
                    cmmd cmmdVar3 = (cmmd) cmme.a.createBuilder();
                    cmmdVar3.getClass();
                    cmme cmmeVarA3 = cmmf.a(cmmdVar3);
                    fczl.a(eieuVar, null);
                    return cmmeVarA3;
                } catch (SecurityException e6) {
                    e = e6;
                    eieuVar = eieuVarA;
                    ekrw ekrwVarJ22 = a.j();
                    ekrwVarJ22.X(eksq.a, "BugleSimStateTracker");
                    ekrd ekrdVar22 = (ekrd) ((ekrd) ekrwVarJ22).g(e);
                    ekrdVar22.Z(eksk.FULL);
                    ((ekrd) ekrdVar22.h("com/google/android/apps/messaging/shared/simstatetracker/PhoneSimsStateUpdaterImpl", "updatePhoneSimsState", 163, "PhoneSimsStateUpdaterImpl.kt")).q("updatePhoneSimsState: Can't finish update due to security exception");
                    k(1);
                    cmmd cmmdVar22 = (cmmd) cmme.a.createBuilder();
                    cmmdVar22.getClass();
                    cmme cmmeVarA22 = cmmf.a(cmmdVar22);
                    fczl.a(eieuVar, null);
                    return cmmeVarA22;
                }
            } catch (Throwable th) {
                th = th;
                eoazVar = eieuVarA;
                try {
                    throw th;
                } catch (Throwable th2) {
                    fczl.a(eoazVar, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmjl
    public final fdkf b(List list, eoaz eoazVar) {
        eoazVar.getClass();
        fcyi fcyiVar = fcyi.a;
        fdjz fdjzVar = fdjz.a;
        return fdin.b(this.o, eicg.a(fcyiVar), fdjzVar, new cmjv(null, list, this, eoazVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmjl
    public final fdkf c(eoaz eoazVar) {
        eoazVar.getClass();
        fcyi fcyiVar = fcyi.a;
        fdjz fdjzVar = fdjz.a;
        return fdin.b(this.o, eicg.a(fcyiVar), fdjzVar, new cmjw(null, this, eoazVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final cmmb d(cmmb cmmbVar) {
        fcsu fcsuVar = this.e;
        String strH = h(((crny) fcsuVar.b()).f());
        if (strH.length() <= 0) {
            strH = null;
        }
        if (strH == null) {
            strH = cmmbVar.c;
            strH.getClass();
        }
        String strH2 = h(((crny) fcsuVar.b()).c());
        if (strH2.length() <= 0) {
            strH2 = null;
        }
        if (strH2 == null) {
            strH2 = cmmbVar.d;
            strH2.getClass();
        }
        String strH3 = h(((crny) fcsuVar.b()).b());
        if (strH3.length() <= 0) {
            strH3 = null;
        }
        if (strH3 == null) {
            strH3 = cmmbVar.e;
            strH3.getClass();
        }
        String strH4 = h(((crny) fcsuVar.b()).f());
        String str = strH4.length() > 0 ? strH4 : null;
        if (str == null) {
            str = cmmbVar.f;
            str.getClass();
        }
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BugleSimStateTracker");
        ekrd ekrdVar = (ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/simstatetracker/PhoneSimsStateUpdaterImpl", "getDefaultSubscriptions", 848, "PhoneSimsStateUpdaterImpl.kt");
        dhiz dhizVar = dhiz.SIM_ID;
        ekrdVar.I("default call SIM: %s, default sms SIM %s. default data SIM %s.", dhizVar.c(strH), dhizVar.c(strH2), dhizVar.c(strH3));
        cmma cmmaVar = (cmma) cmmb.a.createBuilder();
        cmmaVar.getClass();
        cmmc.b(strH, cmmaVar);
        cmmc.e(strH2, cmmaVar);
        cmmc.c(strH3, cmmaVar);
        cmmc.d(str, cmmaVar);
        return cmmc.a(cmmaVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v61, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(crof crofVar, fcxy fcxyVar) throws Throwable {
        cmjn cmjnVar;
        int iA;
        String strM;
        String str;
        String strM2;
        String strM3;
        String strK;
        Object objF;
        String str2;
        cmmj cmmjVar;
        cmmj cmmjVar2;
        cmmj cmmjVar3;
        String strK2;
        String str3;
        String str4;
        String strH;
        String strH2;
        crof crofVar2 = crofVar;
        if (fcxyVar instanceof cmjn) {
            cmjnVar = (cmjn) fcxyVar;
            int i = cmjnVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                cmjnVar.e = i - Integer.MIN_VALUE;
            } else {
                cmjnVar = new cmjn(this, fcxyVar);
            }
        }
        Object obj = cmjnVar.c;
        Object obj2 = fcyl.a;
        int i2 = cmjnVar.e;
        if (i2 == 0) {
            fctl.b(obj);
            iA = crofVar2.a();
            String strH3 = h(iA);
            String strW = ((crny) this.e.b()).h(iA).w();
            strW.getClass();
            strM = m(iA);
            aruo aruoVar = this.w;
            if (aruoVar.a()) {
                dhkv dhkvVarL = l(iA);
                if (dhkvVarL == null || (strM2 = dhkvVarL.m()) == null) {
                    strM2 = "";
                }
                if (strM2.length() == 0) {
                    ekrw ekrwVarJ = a.j();
                    ekrwVarJ.X(eksq.a, "BugleSimStateTracker");
                    str = "";
                    ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/simstatetracker/PhoneSimsStateUpdaterImpl", "getSimOperator-0jkzt_0", 973, "PhoneSimsStateUpdaterImpl.kt")).t("getSimOperator: SimOperator is empty for subscription ID %s", new dggr(iA));
                } else {
                    str = "";
                }
            } else {
                str = "";
                dhkv dhkvVarL2 = l(iA);
                strM2 = (dhkvVarL2 == null || (strM3 = dhkvVarL2.m()) == null) ? str : strM3;
            }
            String strR = r(strM2, crofVar2);
            String strS = s(strM2, crofVar2);
            cmmj cmmjVarA = cmmi.a((cmmg) cmmh.a.createBuilder());
            cmmjVarA.c(strH3);
            cmmjVarA.d(iA);
            int iD = crofVar2.d();
            cmmg cmmgVar = cmmjVarA.a;
            cmmgVar.copyOnWrite();
            String str5 = strM2;
            cmmh cmmhVar = (cmmh) cmmgVar.instance;
            cmjn cmjnVar2 = cmjnVar;
            cmmhVar.b |= 4;
            cmmhVar.e = iD;
            String strY = crofVar2.y(this.c);
            cmmgVar.copyOnWrite();
            cmmh cmmhVar2 = (cmmh) cmmgVar.instance;
            cmmhVar2.b |= 8;
            cmmhVar2.f = strY;
            strM.getClass();
            cmmgVar.copyOnWrite();
            cmmh cmmhVar3 = (cmmh) cmmgVar.instance;
            cmmhVar3.b |= 16;
            cmmhVar3.g = strM;
            String strS2 = crofVar2.s();
            if (strS2 == null) {
                strS2 = str;
            }
            cmmgVar.copyOnWrite();
            cmmh cmmhVar4 = (cmmh) cmmgVar.instance;
            cmmhVar4.b |= 32;
            cmmhVar4.h = strS2;
            if (aruoVar.a()) {
                dhkv dhkvVarL3 = l(iA);
                if (dhkvVarL3 == null || (strK2 = dhkvVarL3.k()) == null) {
                    strK2 = str;
                }
                if (strK2.length() == 0) {
                    ekrw ekrwVarJ2 = a.j();
                    ekrwVarJ2.X(eksq.a, "BugleSimStateTracker");
                    str3 = strK2;
                    ((ekrd) ekrwVarJ2.h("com/google/android/apps/messaging/shared/simstatetracker/PhoneSimsStateUpdaterImpl", "getNetworkOperatorName-0jkzt_0", 955, "PhoneSimsStateUpdaterImpl.kt")).t("getNetworkOperatorName: networkOperatorName is empty for subscription ID %s", new dggr(iA));
                } else {
                    str3 = strK2;
                }
                strK = str3;
            } else {
                dhkv dhkvVarL4 = l(iA);
                if (dhkvVarL4 == null || (strK = dhkvVarL4.k()) == null) {
                    strK = str;
                }
            }
            strK.getClass();
            cmmgVar.copyOnWrite();
            cmmh cmmhVar5 = (cmmh) cmmgVar.instance;
            cmmhVar5.b |= 64;
            cmmhVar5.i = strK;
            String strO = crofVar2.o();
            if (strO == null) {
                strO = str;
            }
            cmmgVar.copyOnWrite();
            cmmh cmmhVar6 = (cmmh) cmmgVar.instance;
            cmmhVar6.b |= 128;
            cmmhVar6.j = strO;
            strR.getClass();
            cmmgVar.copyOnWrite();
            cmmh cmmhVar7 = (cmmh) cmmgVar.instance;
            cmmhVar7.b |= 256;
            cmmhVar7.k = strR;
            strS.getClass();
            cmmgVar.copyOnWrite();
            cmmh cmmhVar8 = (cmmh) cmmgVar.instance;
            cmmhVar8.b |= 512;
            cmmhVar8.l = strS;
            int iC = crofVar2.c();
            cmmgVar.copyOnWrite();
            cmmh cmmhVar9 = (cmmh) cmmgVar.instance;
            cmmhVar9.b |= 1024;
            cmmhVar9.m = iC;
            cmmjVarA.b(strW);
            boolean zP = p(iA, strW);
            cmmgVar.copyOnWrite();
            cmmh cmmhVar10 = (cmmh) cmmgVar.instance;
            cmmhVar10.b |= 4096;
            cmmhVar10.o = zP;
            dggn dggpVar = new dggp(strH3);
            cmjnVar2.a = crofVar2;
            cmjnVar2.f = strM;
            cmjnVar2.g = str5;
            cmjnVar2.h = cmmjVarA;
            cmjnVar2.i = cmmjVarA;
            cmjnVar2.j = cmmjVarA;
            cmjnVar2.b = iA;
            cmjnVar2.e = 1;
            objF = f(dggpVar, cmjnVar2);
            if (objF == obj2) {
                return obj2;
            }
            str2 = str5;
            cmmjVar = cmmjVarA;
            cmmjVar2 = cmmjVar;
            cmmjVar3 = cmmjVar2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i3 = cmjnVar.b;
            cmmjVar = cmjnVar.j;
            cmmjVar2 = cmjnVar.i;
            cmmjVar3 = cmjnVar.h;
            str2 = cmjnVar.g;
            strM = cmjnVar.f;
            Object obj3 = cmjnVar.a;
            fctl.b(obj);
            iA = i3;
            crofVar2 = obj3;
            objF = obj;
            str = "";
        }
        String str6 = (String) objF;
        str6.getClass();
        cmmg cmmgVar2 = cmmjVar.a;
        cmmgVar2.copyOnWrite();
        cmmh cmmhVar11 = (cmmh) cmmgVar2.instance;
        cmmh cmmhVar12 = cmmh.a;
        cmmhVar11.b |= 8192;
        cmmhVar11.p = str6;
        String strQ = q(strM);
        cmmg cmmgVar3 = cmmjVar2.a;
        cmmgVar3.copyOnWrite();
        cmmh cmmhVar13 = (cmmh) cmmgVar3.instance;
        cmmhVar13.b |= 16384;
        cmmhVar13.q = strQ;
        String strU = ((crny) this.e.b()).h(iA).u();
        if (strU == null) {
            strU = str;
        }
        cmmgVar3.copyOnWrite();
        cmmh cmmhVar14 = (cmmh) cmmgVar3.instance;
        cmmhVar14.b |= 32768;
        cmmhVar14.r = strU;
        str2.getClass();
        cmmgVar3.copyOnWrite();
        cmmh cmmhVar15 = (cmmh) cmmgVar3.instance;
        cmmhVar15.b |= 65536;
        cmmhVar15.s = str2;
        if (this.w.a()) {
            dhkv dhkvVarL5 = l(iA);
            str4 = (dhkvVarL5 == null || (strH2 = dhkvVarL5.h()) == null) ? str : strH2;
            if (str4.length() == 0) {
                ekrw ekrwVarJ3 = a.j();
                ekrwVarJ3.X(eksq.a, "BugleSimStateTracker");
                ((ekrd) ekrwVarJ3.h("com/google/android/apps/messaging/shared/simstatetracker/PhoneSimsStateUpdaterImpl", "getGid1-0jkzt_0", 985, "PhoneSimsStateUpdaterImpl.kt")).t("getGid1: Gid1 is empty for subscription ID %s", new dggr(iA));
            }
        } else {
            dhkv dhkvVarL6 = l(iA);
            str4 = (dhkvVarL6 == null || (strH = dhkvVarL6.h()) == null) ? str : strH;
        }
        str4.getClass();
        cmmgVar3.copyOnWrite();
        cmmh cmmhVar16 = (cmmh) cmmgVar3.instance;
        cmmhVar16.b |= 131072;
        cmmhVar16.t = str4;
        String strR2 = crofVar2.r();
        strR2.getClass();
        cmmgVar3.copyOnWrite();
        cmmh cmmhVar17 = (cmmh) cmmgVar3.instance;
        cmmhVar17.b |= 262144;
        cmmhVar17.u = strR2;
        return cmmjVar3.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00e4, code lost:
    
        if (r0 != r1) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008d A[Catch: all -> 0x004d, TryCatch #2 {all -> 0x004d, blocks: (B:21:0x0049, B:31:0x0089, B:33:0x008d, B:35:0x00e2), top: B:49:0x0049 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(dggn dggnVar, fcxy fcxyVar) throws Throwable {
        cmjo cmjoVar;
        feav feavVar;
        feav feavVar2;
        dggn dggnVar2;
        feav feavVar3;
        String string;
        String str;
        if (fcxyVar instanceof cmjo) {
            cmjoVar = (cmjo) fcxyVar;
            int i = cmjoVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                cmjoVar.e = i - Integer.MIN_VALUE;
            } else {
                cmjoVar = new cmjo(this, fcxyVar);
            }
        }
        Object obj = cmjoVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = cmjoVar.e;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                feavVar = n;
                cmjoVar.a = dggnVar;
                cmjoVar.b = feavVar;
                cmjoVar.e = 1;
                if (feavVar.b(cmjoVar) != fcylVar) {
                }
                return fcylVar;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = (String) cmjoVar.b;
                    feavVar2 = (feav) cmjoVar.a;
                    try {
                        fctl.b(obj);
                        feavVar2.d();
                        return str;
                    } catch (Throwable th) {
                        th = th;
                        feavVar2.d();
                        throw th;
                    }
                }
                feavVar3 = (feav) cmjoVar.b;
                dggnVar2 = (dggn) cmjoVar.a;
                try {
                    fctl.b(obj);
                    string = (String) obj;
                    if (string == null) {
                        string = UUID.randomUUID().toString();
                        string.getClass();
                        cmjoVar.a = feavVar3;
                        cmjoVar.b = string;
                        cmjoVar.e = 3;
                        cmly cmlyVar = (cmly) cmlz.a.createBuilder();
                        cmlyVar.getClass();
                        String str2 = dggo.a(dggnVar2).a;
                        cmlyVar.copyOnWrite();
                        cmlz cmlzVar = (cmlz) cmlyVar.instance;
                        cmlzVar.b = 1 | cmlzVar.b;
                        cmlzVar.c = str2;
                        cmlyVar.copyOnWrite();
                        cmlz cmlzVar2 = (cmlz) cmlyVar.instance;
                        cmlzVar2.b |= 2;
                        cmlzVar2.d = string;
                        evsn evsnVarBuild = cmlyVar.build();
                        evsnVarBuild.getClass();
                        Object objF = ((cmkj) this.i.b()).f((cmlz) evsnVarBuild);
                        if (objF != fcylVar) {
                            objF = fctx.a;
                        }
                    }
                    feavVar2 = feavVar3;
                    str = string;
                    feavVar2.d();
                    return str;
                } catch (Throwable th2) {
                    feavVar2 = feavVar3;
                    th = th2;
                    feavVar2.d();
                    throw th;
                }
            }
            feav feavVar4 = (feav) cmjoVar.b;
            dggn dggnVar3 = (dggn) cmjoVar.a;
            fctl.b(obj);
            feavVar = feavVar4;
            dggnVar = dggnVar3;
            cmlb cmlbVar = (cmlb) this.f.b();
            cmjoVar.a = dggnVar;
            cmjoVar.b = feavVar;
            cmjoVar.e = 2;
            Object objV = cmlbVar.v(dggnVar);
            if (objV != fcylVar) {
                dggnVar2 = dggnVar;
                feavVar3 = feavVar;
                obj = objV;
                string = (String) obj;
                if (string == null) {
                }
                feavVar2 = feavVar3;
                str = string;
                feavVar2.d();
                return str;
            }
            return fcylVar;
        } catch (Throwable th3) {
            th = th3;
            feavVar2 = feavVar;
            feavVar2.d();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r13v7, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r4v33, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r6v12, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0551, code lost:
    
        if (r0.n(r4) != r3) goto L141;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0389 A[Catch: all -> 0x00c1, TryCatch #0 {all -> 0x00c1, blocks: (B:25:0x00b4, B:98:0x036c, B:99:0x0383, B:101:0x0389, B:103:0x0394, B:105:0x039a, B:106:0x039e, B:107:0x03ac, B:109:0x03b2, B:111:0x03c5, B:112:0x03c9, B:113:0x03d7, B:115:0x03dd, B:117:0x03ec, B:118:0x03f0, B:119:0x0426, B:121:0x042c, B:122:0x0451, B:124:0x046c, B:126:0x0474, B:127:0x049e, B:129:0x04a4, B:130:0x04b2, B:132:0x04bd, B:133:0x04d2, B:136:0x04fe, B:139:0x0530), top: B:208:0x00b4 }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x03b2 A[Catch: all -> 0x00c1, TryCatch #0 {all -> 0x00c1, blocks: (B:25:0x00b4, B:98:0x036c, B:99:0x0383, B:101:0x0389, B:103:0x0394, B:105:0x039a, B:106:0x039e, B:107:0x03ac, B:109:0x03b2, B:111:0x03c5, B:112:0x03c9, B:113:0x03d7, B:115:0x03dd, B:117:0x03ec, B:118:0x03f0, B:119:0x0426, B:121:0x042c, B:122:0x0451, B:124:0x046c, B:126:0x0474, B:127:0x049e, B:129:0x04a4, B:130:0x04b2, B:132:0x04bd, B:133:0x04d2, B:136:0x04fe, B:139:0x0530), top: B:208:0x00b4 }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x03dd A[Catch: all -> 0x00c1, TryCatch #0 {all -> 0x00c1, blocks: (B:25:0x00b4, B:98:0x036c, B:99:0x0383, B:101:0x0389, B:103:0x0394, B:105:0x039a, B:106:0x039e, B:107:0x03ac, B:109:0x03b2, B:111:0x03c5, B:112:0x03c9, B:113:0x03d7, B:115:0x03dd, B:117:0x03ec, B:118:0x03f0, B:119:0x0426, B:121:0x042c, B:122:0x0451, B:124:0x046c, B:126:0x0474, B:127:0x049e, B:129:0x04a4, B:130:0x04b2, B:132:0x04bd, B:133:0x04d2, B:136:0x04fe, B:139:0x0530), top: B:208:0x00b4 }] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x042c A[Catch: all -> 0x00c1, LOOP:7: B:119:0x0426->B:121:0x042c, LOOP_END, TryCatch #0 {all -> 0x00c1, blocks: (B:25:0x00b4, B:98:0x036c, B:99:0x0383, B:101:0x0389, B:103:0x0394, B:105:0x039a, B:106:0x039e, B:107:0x03ac, B:109:0x03b2, B:111:0x03c5, B:112:0x03c9, B:113:0x03d7, B:115:0x03dd, B:117:0x03ec, B:118:0x03f0, B:119:0x0426, B:121:0x042c, B:122:0x0451, B:124:0x046c, B:126:0x0474, B:127:0x049e, B:129:0x04a4, B:130:0x04b2, B:132:0x04bd, B:133:0x04d2, B:136:0x04fe, B:139:0x0530), top: B:208:0x00b4 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x046c A[Catch: all -> 0x00c1, TryCatch #0 {all -> 0x00c1, blocks: (B:25:0x00b4, B:98:0x036c, B:99:0x0383, B:101:0x0389, B:103:0x0394, B:105:0x039a, B:106:0x039e, B:107:0x03ac, B:109:0x03b2, B:111:0x03c5, B:112:0x03c9, B:113:0x03d7, B:115:0x03dd, B:117:0x03ec, B:118:0x03f0, B:119:0x0426, B:121:0x042c, B:122:0x0451, B:124:0x046c, B:126:0x0474, B:127:0x049e, B:129:0x04a4, B:130:0x04b2, B:132:0x04bd, B:133:0x04d2, B:136:0x04fe, B:139:0x0530), top: B:208:0x00b4 }] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0530 A[Catch: all -> 0x00c1, TRY_LEAVE, TryCatch #0 {all -> 0x00c1, blocks: (B:25:0x00b4, B:98:0x036c, B:99:0x0383, B:101:0x0389, B:103:0x0394, B:105:0x039a, B:106:0x039e, B:107:0x03ac, B:109:0x03b2, B:111:0x03c5, B:112:0x03c9, B:113:0x03d7, B:115:0x03dd, B:117:0x03ec, B:118:0x03f0, B:119:0x0426, B:121:0x042c, B:122:0x0451, B:124:0x046c, B:126:0x0474, B:127:0x049e, B:129:0x04a4, B:130:0x04b2, B:132:0x04bd, B:133:0x04d2, B:136:0x04fe, B:139:0x0530), top: B:208:0x00b4 }] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0572  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x05a0 A[Catch: all -> 0x0053, TRY_ENTER, TryCatch #1 {all -> 0x0053, blocks: (B:13:0x004a, B:145:0x0575, B:148:0x05a0, B:150:0x05d4, B:151:0x0603, B:153:0x060d, B:154:0x0633, B:157:0x063e, B:158:0x0662, B:160:0x0668, B:161:0x067f, B:200:0x077b, B:162:0x0687, B:163:0x0690, B:165:0x0696, B:166:0x06a1, B:168:0x06a7, B:172:0x06ba, B:191:0x070b, B:175:0x06bf, B:177:0x06c9, B:179:0x06d3, B:181:0x06dd, B:183:0x06e7, B:185:0x06f1, B:187:0x06fb, B:189:0x0701, B:192:0x070f, B:194:0x0715, B:195:0x072e, B:196:0x0752, B:198:0x0758, B:199:0x0771), top: B:209:0x004a }] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x060d A[Catch: all -> 0x0053, TryCatch #1 {all -> 0x0053, blocks: (B:13:0x004a, B:145:0x0575, B:148:0x05a0, B:150:0x05d4, B:151:0x0603, B:153:0x060d, B:154:0x0633, B:157:0x063e, B:158:0x0662, B:160:0x0668, B:161:0x067f, B:200:0x077b, B:162:0x0687, B:163:0x0690, B:165:0x0696, B:166:0x06a1, B:168:0x06a7, B:172:0x06ba, B:191:0x070b, B:175:0x06bf, B:177:0x06c9, B:179:0x06d3, B:181:0x06dd, B:183:0x06e7, B:185:0x06f1, B:187:0x06fb, B:189:0x0701, B:192:0x070f, B:194:0x0715, B:195:0x072e, B:196:0x0752, B:198:0x0758, B:199:0x0771), top: B:209:0x004a }] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x063e A[Catch: all -> 0x0053, TRY_ENTER, TryCatch #1 {all -> 0x0053, blocks: (B:13:0x004a, B:145:0x0575, B:148:0x05a0, B:150:0x05d4, B:151:0x0603, B:153:0x060d, B:154:0x0633, B:157:0x063e, B:158:0x0662, B:160:0x0668, B:161:0x067f, B:200:0x077b, B:162:0x0687, B:163:0x0690, B:165:0x0696, B:166:0x06a1, B:168:0x06a7, B:172:0x06ba, B:191:0x070b, B:175:0x06bf, B:177:0x06c9, B:179:0x06d3, B:181:0x06dd, B:183:0x06e7, B:185:0x06f1, B:187:0x06fb, B:189:0x0701, B:192:0x070f, B:194:0x0715, B:195:0x072e, B:196:0x0752, B:198:0x0758, B:199:0x0771), top: B:209:0x004a }] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0687 A[Catch: all -> 0x0053, TryCatch #1 {all -> 0x0053, blocks: (B:13:0x004a, B:145:0x0575, B:148:0x05a0, B:150:0x05d4, B:151:0x0603, B:153:0x060d, B:154:0x0633, B:157:0x063e, B:158:0x0662, B:160:0x0668, B:161:0x067f, B:200:0x077b, B:162:0x0687, B:163:0x0690, B:165:0x0696, B:166:0x06a1, B:168:0x06a7, B:172:0x06ba, B:191:0x070b, B:175:0x06bf, B:177:0x06c9, B:179:0x06d3, B:181:0x06dd, B:183:0x06e7, B:185:0x06f1, B:187:0x06fb, B:189:0x0701, B:192:0x070f, B:194:0x0715, B:195:0x072e, B:196:0x0752, B:198:0x0758, B:199:0x0771), top: B:209:0x004a }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x015c A[Catch: all -> 0x078e, TryCatch #4 {all -> 0x078e, blocks: (B:43:0x0130, B:44:0x0156, B:46:0x015c, B:67:0x01fb, B:50:0x017e, B:52:0x0186, B:56:0x01a3, B:59:0x01b1, B:61:0x01b7, B:66:0x01f7, B:62:0x01ce, B:69:0x020a, B:70:0x022d, B:72:0x0233, B:73:0x0246, B:75:0x024c, B:76:0x0258), top: B:215:0x0130 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0233 A[Catch: all -> 0x078e, LOOP:11: B:70:0x022d->B:72:0x0233, LOOP_END, TryCatch #4 {all -> 0x078e, blocks: (B:43:0x0130, B:44:0x0156, B:46:0x015c, B:67:0x01fb, B:50:0x017e, B:52:0x0186, B:56:0x01a3, B:59:0x01b1, B:61:0x01b7, B:66:0x01f7, B:62:0x01ce, B:69:0x020a, B:70:0x022d, B:72:0x0233, B:73:0x0246, B:75:0x024c, B:76:0x0258), top: B:215:0x0130 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x024c A[Catch: all -> 0x078e, TryCatch #4 {all -> 0x078e, blocks: (B:43:0x0130, B:44:0x0156, B:46:0x015c, B:67:0x01fb, B:50:0x017e, B:52:0x0186, B:56:0x01a3, B:59:0x01b1, B:61:0x01b7, B:66:0x01f7, B:62:0x01ce, B:69:0x020a, B:70:0x022d, B:72:0x0233, B:73:0x0246, B:75:0x024c, B:76:0x0258), top: B:215:0x0130 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0293 A[Catch: all -> 0x00ff, TryCatch #5 {all -> 0x00ff, blocks: (B:86:0x02b3, B:81:0x028d, B:83:0x0293, B:87:0x02bb, B:89:0x02c9, B:95:0x0349, B:90:0x02ef, B:91:0x0317, B:93:0x031d, B:94:0x0342, B:35:0x00f6, B:80:0x0276), top: B:217:0x00f6 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02bb A[Catch: all -> 0x00ff, TryCatch #5 {all -> 0x00ff, blocks: (B:86:0x02b3, B:81:0x028d, B:83:0x0293, B:87:0x02bb, B:89:0x02c9, B:95:0x0349, B:90:0x02ef, B:91:0x0317, B:93:0x031d, B:94:0x0342, B:35:0x00f6, B:80:0x0276), top: B:217:0x00f6 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:85:0x02b0 -> B:86:0x02b3). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(List list, eoaz eoazVar, fcxy fcxyVar) {
        cmju cmjuVar;
        List list2;
        eoaz eoazVar2;
        feav feavVar;
        feav feavVar2;
        Iterator it;
        String str;
        List list3;
        ArrayList arrayList;
        Iterator it2;
        eoaz eoazVar3;
        feav feavVar3;
        ekrg ekrgVar;
        Iterator it3;
        Object obj;
        String str2;
        final ArrayList arrayList2;
        cmmb cmmbVar;
        cmmb cmmbVar2;
        Iterator it4;
        String str3;
        String str4;
        String str5;
        feav feavVar4;
        List list4;
        eoaz eoazVar4;
        cmmb cmmbVar3;
        cmmb cmmbVar4;
        ArrayList arrayList3;
        Iterator it5;
        Set setAv;
        String str6;
        String str7;
        Iterator it6;
        List list5;
        cmmb cmmbVar5;
        cmmb cmmbVar6;
        cmmb cmmbVar7;
        cmmb cmmbVar8;
        feav feavVar5;
        List list6;
        Set<cmmh> set;
        List list7;
        Object next;
        if (fcxyVar instanceof cmju) {
            cmjuVar = (cmju) fcxyVar;
            int i = cmjuVar.j;
            if ((i & Integer.MIN_VALUE) != 0) {
                cmjuVar.j = i - Integer.MIN_VALUE;
            } else {
                cmjuVar = new cmju(this, fcxyVar);
            }
        }
        Object objJ = cmjuVar.h;
        Object obj2 = fcyl.a;
        boolean z = true;
        String str8 = "PhoneSimsStateUpdaterImpl.kt";
        String str9 = "updatePhoneSimsStateInternal";
        String str10 = "com/google/android/apps/messaging/shared/simstatetracker/PhoneSimsStateUpdaterImpl";
        switch (cmjuVar.j) {
            case 0:
                fctl.b(objJ);
                feav feavVar6 = b;
                list2 = list;
                cmjuVar.a = list2;
                eoazVar2 = eoazVar;
                cmjuVar.b = eoazVar2;
                cmjuVar.c = feavVar6;
                cmjuVar.j = 1;
                if (feavVar6.b(cmjuVar) != obj2) {
                    feavVar = feavVar6;
                    try {
                        ekrg ekrgVar2 = a;
                        ekrw ekrwVarH = ekrgVar2.h();
                        ekrz ekrzVar = eksq.a;
                        ekrwVarH.X(ekrzVar, "BugleSimStateTracker");
                        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/simstatetracker/PhoneSimsStateUpdaterImpl", "updatePhoneSimsStateInternal", 282, "PhoneSimsStateUpdaterImpl.kt")).t("Update trigger: %s", eoazVar2);
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = new ArrayList();
                        it = list2.iterator();
                        while (it.hasNext()) {
                            Object next2 = it.next();
                            crof crofVar = (crof) next2;
                            boolean z2 = z;
                            if (((dfmc) this.t.b()).a()) {
                                ekrgVar = ekrgVar2;
                            } else {
                                ekrgVar = ekrgVar2;
                                if (Build.VERSION.SDK_INT >= 28) {
                                    int iA = crofVar.a();
                                    Context context = this.c;
                                    it3 = it;
                                    CarrierConfigManager carrierConfigManager = (CarrierConfigManager) context.getSystemService(CarrierConfigManager.class);
                                    SubscriptionInfo subscriptionInfoA = dhks.b(context).a(iA);
                                    if (subscriptionInfoA == null || carrierConfigManager == null) {
                                        obj = obj2;
                                        str2 = str9;
                                    } else {
                                        str2 = str9;
                                        obj = obj2;
                                        if (Build.VERSION.SDK_INT < 29 || !subscriptionInfoA.isOpportunistic()) {
                                            boolean zIsConfigForIdentifiedCarrier = CarrierConfigManager.isConfigForIdentifiedCarrier(carrierConfigManager.getConfigForSubId(iA));
                                            ekrw ekrwVarH2 = ekrgVar.h();
                                            ekrz ekrzVar2 = eksq.a;
                                            ekrwVarH2.X(ekrzVar, "BugleSimStateTracker");
                                            ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/simstatetracker/PhoneSimsStateUpdaterImpl", "isVerified", 790, "PhoneSimsStateUpdaterImpl.kt")).t("Is carrier config for identified carrier: %s", Boolean.valueOf(zIsConfigForIdentifiedCarrier));
                                            if (zIsConfigForIdentifiedCarrier) {
                                            }
                                        } else {
                                            ekrw ekrwVarH3 = ekrgVar.h();
                                            ekrz ekrzVar3 = eksq.a;
                                            ekrwVarH3.X(ekrzVar, "BugleSimStateTracker");
                                            ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/shared/simstatetracker/PhoneSimsStateUpdaterImpl", "isVerified", 779, "PhoneSimsStateUpdaterImpl.kt")).q("Can not verify opportunistic subscriptions.");
                                        }
                                    }
                                    arrayList5.add(next2);
                                    ekrgVar2 = ekrgVar;
                                    it = it3;
                                    z = z2;
                                    str9 = str2;
                                    obj2 = obj;
                                }
                                arrayList4.add(next2);
                                ekrgVar2 = ekrgVar;
                                it = it3;
                                z = z2;
                                str9 = str2;
                                obj2 = obj;
                            }
                            obj = obj2;
                            it3 = it;
                            str2 = str9;
                            arrayList4.add(next2);
                            ekrgVar2 = ekrgVar;
                            it = it3;
                            z = z2;
                            str9 = str2;
                            obj2 = obj;
                        }
                        Object obj3 = obj2;
                        str = str9;
                        fcti fctiVar = new fcti(arrayList4, arrayList5);
                        list3 = (List) fctiVar.a;
                        List list8 = (List) fctiVar.b;
                        arrayList = new ArrayList(fcva.p(list8, 10));
                        it2 = list8.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(new dggr(((crof) it2.next()).a()));
                        }
                        if (!arrayList.isEmpty()) {
                            auvw.k(this.o, null, null, new cmjs(arrayList, this, null), 3);
                        }
                        cmkj cmkjVar = (cmkj) this.i.b();
                        cmjuVar.a = eoazVar2;
                        cmjuVar.b = feavVar;
                        cmjuVar.c = list3;
                        cmjuVar.j = 2;
                        objJ = cmkjVar.j();
                        obj2 = obj3;
                        if (objJ != obj2) {
                            feav feavVar7 = feavVar;
                            eoazVar3 = eoazVar2;
                            feavVar3 = feavVar7;
                            cmmb cmmbVar9 = (cmmb) objJ;
                            cmmb cmmbVarD = d(cmmbVar9);
                            arrayList2 = new ArrayList(fcva.p(list3, 10));
                            cmmbVar = cmmbVar9;
                            cmmbVar2 = cmmbVarD;
                            it4 = list3.iterator();
                            if (!it4.hasNext()) {
                                crof crofVar2 = (crof) it4.next();
                                cmjuVar.a = eoazVar3;
                                cmjuVar.b = feavVar3;
                                cmjuVar.c = cmmbVar;
                                cmjuVar.d = cmmbVar2;
                                cmjuVar.e = arrayList2;
                                cmjuVar.f = arrayList2;
                                cmjuVar.g = it4;
                                cmjuVar.j = 3;
                                objJ = e(crofVar2, cmjuVar);
                                if (objJ != obj2) {
                                    cmmbVar3 = cmmbVar;
                                    cmmbVar4 = cmmbVar2;
                                    arrayList3 = arrayList2;
                                    it5 = it4;
                                    arrayList3.add((cmmh) objJ);
                                    cmmbVar2 = cmmbVar4;
                                    cmmbVar = cmmbVar3;
                                    it4 = it5;
                                    if (!it4.hasNext()) {
                                        if (((aruj) this.v.b()).a()) {
                                            ekrw ekrwVarH4 = a.h();
                                            ekrwVarH4.X(eksq.a, "BugleSimStateTracker");
                                            String str11 = str;
                                            ((ekrd) ekrwVarH4.h("com/google/android/apps/messaging/shared/simstatetracker/PhoneSimsStateUpdaterImpl", str11, 298, "PhoneSimsStateUpdaterImpl.kt")).t("All newly built SimSubscriptionInfos: %s", new ekri() { // from class: cmjm
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.ekri
                                                public final Object a() {
                                                    ekrg ekrgVar3 = cmjx.a;
                                                    List list9 = arrayList2;
                                                    ArrayList arrayList6 = new ArrayList(fcva.p(list9, 10));
                                                    Iterator it7 = list9.iterator();
                                                    while (it7.hasNext()) {
                                                        cmmh cmmhVar = (cmmh) it7.next();
                                                        cmmhVar.getClass();
                                                        String strC = dhiz.SIM_ID.c(cmmhVar.c);
                                                        int i2 = cmmhVar.d;
                                                        int i3 = cmmhVar.e;
                                                        String strC2 = dhiz.IMSI.c(cmmhVar.f);
                                                        dhiz dhizVar = dhiz.PHONE_NUMBER;
                                                        Iterator it8 = it7;
                                                        ArrayList arrayList7 = arrayList6;
                                                        arrayList7.add(fdgn.b("\n        (simId: " + strC + ",\n        subId: " + i2 + ",\n        simSlot: " + i3 + ",\n        imsi: " + strC2 + ",\n        phoneNumber: " + dhizVar.c(cmmhVar.g) + ",\n        countryCode: " + cmmhVar.h + ",\n        networkOperatorName: " + cmmhVar.i + ",\n        subscriptionGroupUuid: " + cmmhVar.j + ",\n        mcc: " + cmmhVar.k + ",\n        mnc: " + cmmhVar.l + ",\n        simCarrierId: " + cmmhVar.m + ",\n        iccid: " + dhiz.SIM_ICCID.c(cmmhVar.n) + ",\n        isFi: " + cmmhVar.o + ",\n        loggableGuid: " + cmmhVar.p + ",\n        formattedMsisdn: " + dhizVar.c(cmmhVar.q) + ",\n        simOperatorName: " + cmmhVar.r + ",\n        simOperator: " + cmmhVar.s + ",\n        groupIdLevel1: " + cmmhVar.t + ",\n        preferredSubscriptionName: " + cmmhVar.u + ")\n        "));
                                                        arrayList6 = arrayList7;
                                                        it7 = it8;
                                                    }
                                                    return arrayList6;
                                                }
                                            });
                                            str3 = str11;
                                            str4 = "PhoneSimsStateUpdaterImpl.kt";
                                            str5 = "com/google/android/apps/messaging/shared/simstatetracker/PhoneSimsStateUpdaterImpl";
                                        } else {
                                            String str12 = str;
                                            ekrw ekrwVarH5 = a.h();
                                            ekrwVarH5.X(eksq.a, "BugleSimStateTracker");
                                            ekrd ekrdVar = (ekrd) ekrwVarH5.h("com/google/android/apps/messaging/shared/simstatetracker/PhoneSimsStateUpdaterImpl", str12, 307, "PhoneSimsStateUpdaterImpl.kt");
                                            str3 = str12;
                                            ArrayList arrayList6 = new ArrayList(fcva.p(arrayList2, 10));
                                            Iterator it7 = arrayList2.iterator();
                                            while (it7.hasNext()) {
                                                cmmh cmmhVar = (cmmh) it7.next();
                                                arrayList6.add(new fcti(dhiz.SIM_ID.c(cmmhVar.c), cmmhVar.p));
                                                it7 = it7;
                                                str8 = str8;
                                                str10 = str10;
                                            }
                                            str4 = str8;
                                            str5 = str10;
                                            ekrdVar.t("allNewlyBuiltSimSubscriptionInfos (simId, loggableGuid): %s", arrayList6);
                                        }
                                        cmkj cmkjVar2 = (cmkj) this.i.b();
                                        cmjuVar.a = eoazVar3;
                                        cmjuVar.b = feavVar3;
                                        cmjuVar.c = cmmbVar;
                                        cmjuVar.d = cmmbVar2;
                                        cmjuVar.e = arrayList2;
                                        cmjuVar.f = null;
                                        cmjuVar.g = null;
                                        cmjuVar.j = 4;
                                        objJ = cmkjVar2.g();
                                        if (objJ != obj2) {
                                            feavVar4 = feavVar3;
                                            list4 = arrayList2;
                                            eoazVar4 = eoazVar3;
                                            List listAo = fcva.ao((Iterable) objJ);
                                            ArrayList arrayList7 = new ArrayList();
                                            for (Object obj4 : list4) {
                                                String str13 = ((cmmh) obj4).c;
                                                if (str13 != null && str13.length() != 0) {
                                                    arrayList7.add(obj4);
                                                }
                                            }
                                            HashSet hashSet = new HashSet();
                                            ArrayList arrayList8 = new ArrayList();
                                            for (Object obj5 : arrayList7) {
                                                if (hashSet.add(Integer.valueOf(((cmmh) obj5).d))) {
                                                    arrayList8.add(obj5);
                                                }
                                            }
                                            HashSet hashSet2 = new HashSet();
                                            ArrayList arrayList9 = new ArrayList();
                                            for (Object obj6 : arrayList8) {
                                                if (hashSet2.add(((cmmh) obj6).c)) {
                                                    arrayList9.add(obj6);
                                                }
                                            }
                                            setAv = fcva.av(arrayList9);
                                            ekrg ekrgVar3 = a;
                                            ekrw ekrwVarH6 = ekrgVar3.h();
                                            ekrz ekrzVar4 = eksq.a;
                                            ekrwVarH6.X(ekrzVar4, "BugleSimStateTracker");
                                            str6 = str4;
                                            String str14 = str3;
                                            str7 = str5;
                                            ekrd ekrdVar2 = (ekrd) ekrwVarH6.h(str7, str14, 323, str6);
                                            Object obj7 = obj2;
                                            eoaz eoazVar5 = eoazVar4;
                                            ArrayList arrayList10 = new ArrayList(fcva.p(setAv, 10));
                                            it6 = setAv.iterator();
                                            while (it6.hasNext()) {
                                                cmmh cmmhVar2 = (cmmh) it6.next();
                                                arrayList10.add(new fcti(dhiz.SIM_ID.c(cmmhVar2.c), cmmhVar2.p));
                                                it6 = it6;
                                                cmmbVar2 = cmmbVar2;
                                                cmmbVar = cmmbVar;
                                            }
                                            cmmb cmmbVar10 = cmmbVar2;
                                            cmmb cmmbVar11 = cmmbVar;
                                            ekrdVar2.t("Storing updatedSimSubscriptionInfos: %s", arrayList10);
                                            if (((eoth) ((artu) this.x).a.b()).a("bugle.log_sim_subscription_infos_update_event")) {
                                                list5 = listAo;
                                                obj2 = obj7;
                                                cmmbVar5 = cmmbVar10;
                                                cmmbVar6 = cmmbVar11;
                                                cmkj cmkjVar3 = (cmkj) this.i.b();
                                                cmjuVar.a = feavVar4;
                                                cmjuVar.b = cmmbVar6;
                                                cmjuVar.c = cmmbVar5;
                                                cmjuVar.d = list5;
                                                cmjuVar.e = setAv;
                                                cmjuVar.j = 7;
                                                break;
                                            } else if (this.m.a()) {
                                                Set setJ = j(fcva.av(listAo), setAv);
                                                ekrw ekrwVarH7 = ekrgVar3.h();
                                                ekrz ekrzVar5 = eksq.a;
                                                ekrwVarH7.X(ekrzVar4, "BugleSimStateTracker");
                                                ekrd ekrdVar3 = (ekrd) ekrwVarH7.h(str7, str14, 339, str6);
                                                ArrayList arrayList11 = new ArrayList(fcva.p(setJ, 10));
                                                Iterator it8 = setJ.iterator();
                                                while (it8.hasNext()) {
                                                    arrayList11.add(((eoay) it8.next()).name());
                                                }
                                                ekrdVar3.t("SimSubscriptionInfosDifferenceTypes: %s", arrayList11);
                                                if (setJ.contains(eoay.DIFFERENCE_TYPE_SUBSCRIPTION_MODIFIED_NON_PII_FIELDS)) {
                                                    ((cmls) this.g.b()).c(fcva.aw(setAv, fcva.av(listAo)), eoaz.UPDATE_TRIGGER_UNKNOWN, setJ);
                                                }
                                                cmkj cmkjVar4 = (cmkj) this.i.b();
                                                boolean z3 = !setJ.isEmpty();
                                                cmjuVar.a = feavVar4;
                                                cmmbVar6 = cmmbVar11;
                                                cmjuVar.b = cmmbVar6;
                                                cmmbVar5 = cmmbVar10;
                                                cmjuVar.c = cmmbVar5;
                                                list5 = listAo;
                                                cmjuVar.d = list5;
                                                cmjuVar.e = setAv;
                                                cmjuVar.j = 5;
                                                Object objO = cmkjVar4.o(setAv, z3, eoazVar5, setJ);
                                                obj2 = obj7;
                                                if (objO != obj2) {
                                                    cmmbVar7 = cmmbVar5;
                                                    cmmbVar8 = cmmbVar6;
                                                    feavVar5 = feavVar4;
                                                }
                                            } else {
                                                list5 = listAo;
                                                obj2 = obj7;
                                                cmmbVar5 = cmmbVar10;
                                                cmmbVar6 = cmmbVar11;
                                                cmkj cmkjVar5 = (cmkj) this.i.b();
                                                boolean z4 = !fdbq.f(setAv, fcva.av(list5));
                                                fcvq fcvqVar = fcvq.a;
                                                cmjuVar.a = feavVar4;
                                                cmjuVar.b = cmmbVar6;
                                                cmjuVar.c = cmmbVar5;
                                                cmjuVar.d = list5;
                                                cmjuVar.e = setAv;
                                                cmjuVar.j = 6;
                                                if (cmkjVar5.o(setAv, z4, eoazVar5, fcvqVar) != obj2) {
                                                    cmmbVar7 = cmmbVar5;
                                                    cmmbVar8 = cmmbVar6;
                                                    feavVar5 = feavVar4;
                                                }
                                            }
                                            cmkj cmkjVar6 = (cmkj) this.i.b();
                                            cmjuVar.a = feavVar5;
                                            cmjuVar.b = cmmbVar8;
                                            cmjuVar.c = cmmbVar7;
                                            cmjuVar.d = list5;
                                            cmjuVar.e = setAv;
                                            cmjuVar.j = 8;
                                            objJ = cmkjVar6.m(cmmbVar7);
                                            if (objJ != obj2) {
                                                set = setAv;
                                                list7 = list5;
                                                feavVar2 = feavVar5;
                                                cmmd cmmdVar = (cmmd) cmme.a.createBuilder();
                                                cmmdVar.getClass();
                                                cmmf.b((cmmb) objJ, cmmdVar);
                                                DesugarCollections.unmodifiableList(((cmme) cmmdVar.instance).c).getClass();
                                                cmmf.c(set, cmmdVar);
                                                cmme cmmeVarA = cmmf.a(cmmdVar);
                                                this.h.b(cmmeVarA);
                                                if (!fdbq.f(cmmbVar8.c, cmmbVar7.c)) {
                                                    ekrw ekrwVarH8 = a.h();
                                                    ekrwVarH8.X(eksq.a, "BugleSimStateTracker");
                                                    ekrd ekrdVar4 = (ekrd) ekrwVarH8.h(str7, "broadcastSimSwapEventIfNeeded", 665, str6);
                                                    dhiz dhizVar = dhiz.SIM_ID;
                                                    ekrdVar4.D("Default call SIM changed. Broadcasting SIM SWAP. Old simId %s, new simId: %s", dhizVar.c(cmmbVar8.c), dhizVar.c(cmmbVar7.c));
                                                    if (!((apwv) this.s.b()).a()) {
                                                        String str15 = cmmbVar8.c;
                                                        str15.getClass();
                                                        String str16 = cmmbVar7.c;
                                                        str16.getClass();
                                                        cmla cmlaVar = cmla.a;
                                                        Intent intent = new Intent(RcsIntents.ACTION_RCS_SIM_SWAP);
                                                        intent.putExtra(RcsIntents.EXTRA_PREVIOUS_SIM_ID, str15);
                                                        intent.putExtra(RcsIntents.EXTRA_SIM_ID, str16);
                                                        intent.putExtra("rcs.intent.extra.defaultSimType", cmlaVar.toString());
                                                        dhjm.b(this.c, intent, "com.google.android.apps.messaging.rcsprovisioning.RcsProvisioningBroadcastReceiver", dhjl.SIM_STATE_TRACKER);
                                                    }
                                                }
                                                if (!fdbq.f(cmmbVar8.d, cmmbVar7.d)) {
                                                    ekrw ekrwVarH9 = a.h();
                                                    ekrwVarH9.X(eksq.a, "BugleSimStateTracker");
                                                    ekrd ekrdVar5 = (ekrd) ekrwVarH9.h(str7, "broadcastSimSwapEventIfNeeded", 688, str6);
                                                    dhiz dhizVar2 = dhiz.SIM_ID;
                                                    ekrdVar5.D("Default SMS SIM changed. Old simId %s, new simId: %s", dhizVar2.c(cmmbVar8.d), dhizVar2.c(cmmbVar7.d));
                                                }
                                                if (this.A.getAndSet(false)) {
                                                    ArrayList<cmmh> arrayList12 = new ArrayList();
                                                    for (Object obj8 : set) {
                                                        cmmh cmmhVar3 = (cmmh) obj8;
                                                        Iterator it9 = list7.iterator();
                                                        while (true) {
                                                            if (it9.hasNext()) {
                                                                next = it9.next();
                                                                if (fdbq.f(((cmmh) next).c, cmmhVar3.c)) {
                                                                }
                                                            } else {
                                                                next = null;
                                                            }
                                                        }
                                                        cmmh cmmhVar4 = (cmmh) next;
                                                        if (cmmhVar4 == null || !fdbq.f(cmmhVar4.c, cmmhVar3.c) || !fdbq.f(cmmhVar4.f, cmmhVar3.f) || !fdbq.f(cmmhVar4.n, cmmhVar3.n) || !fdbq.f(cmmhVar4.k, cmmhVar3.k) || !fdbq.f(cmmhVar4.l, cmmhVar3.l) || !fdbq.f(cmmhVar4.j, cmmhVar3.j) || cmmhVar4.m != cmmhVar3.m || !fdbq.f(cmmhVar4.u, cmmhVar3.u)) {
                                                            arrayList12.add(obj8);
                                                        }
                                                    }
                                                    if (arrayList12.isEmpty()) {
                                                        ekrw ekrwVarH10 = a.h();
                                                        ekrwVarH10.X(eksq.a, "BugleSimStateTracker");
                                                        ((ekrd) ekrwVarH10.h(str7, "broadcastSimLoadedEventIfNeeded", 623, str6)).q("No newly loaded SIMs on phone sim state update.");
                                                    } else {
                                                        ekrw ekrwVarH11 = a.h();
                                                        ekrwVarH11.X(eksq.a, "BugleSimStateTracker");
                                                        ekrd ekrdVar6 = (ekrd) ekrwVarH11.h(str7, "broadcastSimLoadedEventIfNeeded", 628, str6);
                                                        ArrayList arrayList13 = new ArrayList(fcva.p(arrayList12, 10));
                                                        for (cmmh cmmhVar5 : arrayList12) {
                                                            arrayList13.add(new fcti(dhiz.SIM_ID.c(cmmhVar5.c), cmmhVar5.p));
                                                        }
                                                        ekrdVar6.t("Broadcasting SIM_LOADED event for newly loaded SIMs: %s", arrayList13);
                                                        n(fcva.av(arrayList12));
                                                    }
                                                } else {
                                                    ekrw ekrwVarH12 = a.h();
                                                    ekrwVarH12.X(eksq.a, "BugleSimStateTracker");
                                                    ekrd ekrdVar7 = (ekrd) ekrwVarH12.h(str7, "broadcastSimLoadedEventIfNeeded", 611, str6);
                                                    ArrayList arrayList14 = new ArrayList(fcva.p(set, 10));
                                                    for (cmmh cmmhVar6 : set) {
                                                        arrayList14.add(new fcti(cqcv.b(cmmhVar6.c), cmmhVar6.p));
                                                    }
                                                    ekrdVar7.t("Handling SIM loaded event for all SIMs on first update: %s", arrayList14);
                                                    n(set);
                                                }
                                                auvw.k(this.d, null, null, new cmjr(this, null), 3);
                                                k(3);
                                                feavVar2.d();
                                                return cmmeVarA;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        feavVar2 = feavVar;
                        feavVar2.d();
                        throw th;
                    }
                }
                return obj2;
            case 1:
                feav feavVar8 = (feav) cmjuVar.c;
                eoazVar2 = (eoaz) cmjuVar.b;
                List list9 = (List) cmjuVar.a;
                fctl.b(objJ);
                feavVar = feavVar8;
                list2 = list9;
                ekrg ekrgVar22 = a;
                ekrw ekrwVarH13 = ekrgVar22.h();
                ekrz ekrzVar6 = eksq.a;
                ekrwVarH13.X(ekrzVar6, "BugleSimStateTracker");
                ((ekrd) ekrwVarH13.h("com/google/android/apps/messaging/shared/simstatetracker/PhoneSimsStateUpdaterImpl", "updatePhoneSimsStateInternal", 282, "PhoneSimsStateUpdaterImpl.kt")).t("Update trigger: %s", eoazVar2);
                ArrayList arrayList42 = new ArrayList();
                ArrayList arrayList52 = new ArrayList();
                it = list2.iterator();
                while (it.hasNext()) {
                }
                Object obj32 = obj2;
                str = str9;
                fcti fctiVar2 = new fcti(arrayList42, arrayList52);
                list3 = (List) fctiVar2.a;
                List list82 = (List) fctiVar2.b;
                arrayList = new ArrayList(fcva.p(list82, 10));
                it2 = list82.iterator();
                while (it2.hasNext()) {
                }
                if (!arrayList.isEmpty()) {
                }
                cmkj cmkjVar7 = (cmkj) this.i.b();
                cmjuVar.a = eoazVar2;
                cmjuVar.b = feavVar;
                cmjuVar.c = list3;
                cmjuVar.j = 2;
                objJ = cmkjVar7.j();
                obj2 = obj32;
                if (objJ != obj2) {
                }
                return obj2;
            case 2:
                list3 = (List) cmjuVar.c;
                feavVar3 = (feav) cmjuVar.b;
                eoazVar3 = (eoaz) cmjuVar.a;
                try {
                    fctl.b(objJ);
                    str = "updatePhoneSimsStateInternal";
                    cmmb cmmbVar92 = (cmmb) objJ;
                    cmmb cmmbVarD2 = d(cmmbVar92);
                    arrayList2 = new ArrayList(fcva.p(list3, 10));
                    cmmbVar = cmmbVar92;
                    cmmbVar2 = cmmbVarD2;
                    it4 = list3.iterator();
                    if (!it4.hasNext()) {
                    }
                    return obj2;
                } catch (Throwable th2) {
                    th = th2;
                    feavVar2 = feavVar3;
                    feavVar2.d();
                    throw th;
                }
            case 3:
                Object obj9 = cmjuVar.g;
                Object obj10 = cmjuVar.f;
                Object obj11 = cmjuVar.e;
                cmmbVar4 = (cmmb) cmjuVar.d;
                cmmbVar3 = (cmmb) cmjuVar.c;
                feav feavVar9 = (feav) cmjuVar.b;
                eoazVar3 = (eoaz) cmjuVar.a;
                try {
                    fctl.b(objJ);
                    str = "updatePhoneSimsStateInternal";
                    arrayList2 = obj10;
                    feavVar3 = feavVar9;
                    it5 = obj9;
                    arrayList3 = obj11;
                    arrayList3.add((cmmh) objJ);
                    cmmbVar2 = cmmbVar4;
                    cmmbVar = cmmbVar3;
                    it4 = it5;
                    if (!it4.hasNext()) {
                    }
                    return obj2;
                } catch (Throwable th3) {
                    th = th3;
                    feavVar2 = feavVar9;
                    feavVar2.d();
                    throw th;
                }
            case 4:
                list4 = (List) cmjuVar.e;
                cmmbVar2 = (cmmb) cmjuVar.d;
                cmmbVar = (cmmb) cmjuVar.c;
                feavVar4 = (feav) cmjuVar.b;
                eoazVar4 = (eoaz) cmjuVar.a;
                try {
                    fctl.b(objJ);
                    str4 = "PhoneSimsStateUpdaterImpl.kt";
                    str3 = "updatePhoneSimsStateInternal";
                    str5 = "com/google/android/apps/messaging/shared/simstatetracker/PhoneSimsStateUpdaterImpl";
                    List listAo2 = fcva.ao((Iterable) objJ);
                    ArrayList arrayList72 = new ArrayList();
                    while (r4.hasNext()) {
                    }
                    HashSet hashSet3 = new HashSet();
                    ArrayList arrayList82 = new ArrayList();
                    while (r5.hasNext()) {
                    }
                    HashSet hashSet22 = new HashSet();
                    ArrayList arrayList92 = new ArrayList();
                    while (r7.hasNext()) {
                    }
                    setAv = fcva.av(arrayList92);
                    ekrg ekrgVar32 = a;
                    ekrw ekrwVarH62 = ekrgVar32.h();
                    ekrz ekrzVar42 = eksq.a;
                    ekrwVarH62.X(ekrzVar42, "BugleSimStateTracker");
                    str6 = str4;
                    String str142 = str3;
                    str7 = str5;
                    ekrd ekrdVar22 = (ekrd) ekrwVarH62.h(str7, str142, 323, str6);
                    Object obj72 = obj2;
                    eoaz eoazVar52 = eoazVar4;
                    ArrayList arrayList102 = new ArrayList(fcva.p(setAv, 10));
                    it6 = setAv.iterator();
                    while (it6.hasNext()) {
                    }
                    cmmb cmmbVar102 = cmmbVar2;
                    cmmb cmmbVar112 = cmmbVar;
                    ekrdVar22.t("Storing updatedSimSubscriptionInfos: %s", arrayList102);
                    if (((eoth) ((artu) this.x).a.b()).a("bugle.log_sim_subscription_infos_update_event")) {
                    }
                    cmkj cmkjVar62 = (cmkj) this.i.b();
                    cmjuVar.a = feavVar5;
                    cmjuVar.b = cmmbVar8;
                    cmjuVar.c = cmmbVar7;
                    cmjuVar.d = list5;
                    cmjuVar.e = setAv;
                    cmjuVar.j = 8;
                    objJ = cmkjVar62.m(cmmbVar7);
                    if (objJ != obj2) {
                    }
                    return obj2;
                } catch (Throwable th4) {
                    th = th4;
                    feavVar2 = feavVar4;
                    feavVar2.d();
                    throw th;
                }
            case 5:
                setAv = (Set) cmjuVar.e;
                list6 = (List) cmjuVar.d;
                cmmbVar7 = (cmmb) cmjuVar.c;
                cmmbVar8 = (cmmb) cmjuVar.b;
                feavVar5 = (feav) cmjuVar.a;
                try {
                    fctl.b(objJ);
                    str6 = "PhoneSimsStateUpdaterImpl.kt";
                    list5 = list6;
                    str7 = "com/google/android/apps/messaging/shared/simstatetracker/PhoneSimsStateUpdaterImpl";
                    cmkj cmkjVar622 = (cmkj) this.i.b();
                    cmjuVar.a = feavVar5;
                    cmjuVar.b = cmmbVar8;
                    cmjuVar.c = cmmbVar7;
                    cmjuVar.d = list5;
                    cmjuVar.e = setAv;
                    cmjuVar.j = 8;
                    objJ = cmkjVar622.m(cmmbVar7);
                    if (objJ != obj2) {
                    }
                    return obj2;
                } catch (Throwable th5) {
                    th = th5;
                    feavVar2 = feavVar5;
                    feavVar2.d();
                    throw th;
                }
            case 6:
                setAv = (Set) cmjuVar.e;
                list6 = (List) cmjuVar.d;
                cmmbVar7 = (cmmb) cmjuVar.c;
                cmmbVar8 = (cmmb) cmjuVar.b;
                feavVar5 = (feav) cmjuVar.a;
                fctl.b(objJ);
                str6 = "PhoneSimsStateUpdaterImpl.kt";
                list5 = list6;
                str7 = "com/google/android/apps/messaging/shared/simstatetracker/PhoneSimsStateUpdaterImpl";
                cmkj cmkjVar6222 = (cmkj) this.i.b();
                cmjuVar.a = feavVar5;
                cmjuVar.b = cmmbVar8;
                cmjuVar.c = cmmbVar7;
                cmjuVar.d = list5;
                cmjuVar.e = setAv;
                cmjuVar.j = 8;
                objJ = cmkjVar6222.m(cmmbVar7);
                if (objJ != obj2) {
                }
                return obj2;
            case 7:
                setAv = (Set) cmjuVar.e;
                list6 = (List) cmjuVar.d;
                cmmbVar7 = (cmmb) cmjuVar.c;
                cmmbVar8 = (cmmb) cmjuVar.b;
                feavVar5 = (feav) cmjuVar.a;
                fctl.b(objJ);
                str6 = "PhoneSimsStateUpdaterImpl.kt";
                list5 = list6;
                str7 = "com/google/android/apps/messaging/shared/simstatetracker/PhoneSimsStateUpdaterImpl";
                cmkj cmkjVar62222 = (cmkj) this.i.b();
                cmjuVar.a = feavVar5;
                cmjuVar.b = cmmbVar8;
                cmjuVar.c = cmmbVar7;
                cmjuVar.d = list5;
                cmjuVar.e = setAv;
                cmjuVar.j = 8;
                objJ = cmkjVar62222.m(cmmbVar7);
                if (objJ != obj2) {
                }
                return obj2;
            case 8:
                set = (Set) cmjuVar.e;
                list7 = (List) cmjuVar.d;
                cmmb cmmbVar12 = (cmmb) cmjuVar.c;
                cmmb cmmbVar13 = (cmmb) cmjuVar.b;
                feavVar2 = (feav) cmjuVar.a;
                try {
                    fctl.b(objJ);
                    str6 = "PhoneSimsStateUpdaterImpl.kt";
                    cmmbVar8 = cmmbVar13;
                    cmmbVar7 = cmmbVar12;
                    str7 = "com/google/android/apps/messaging/shared/simstatetracker/PhoneSimsStateUpdaterImpl";
                    cmmd cmmdVar2 = (cmmd) cmme.a.createBuilder();
                    cmmdVar2.getClass();
                    cmmf.b((cmmb) objJ, cmmdVar2);
                    DesugarCollections.unmodifiableList(((cmme) cmmdVar2.instance).c).getClass();
                    cmmf.c(set, cmmdVar2);
                    cmme cmmeVarA2 = cmmf.a(cmmdVar2);
                    this.h.b(cmmeVarA2);
                    if (!fdbq.f(cmmbVar8.c, cmmbVar7.c)) {
                    }
                    if (!fdbq.f(cmmbVar8.d, cmmbVar7.d)) {
                    }
                    if (this.A.getAndSet(false)) {
                    }
                    auvw.k(this.d, null, null, new cmjr(this, null), 3);
                    k(3);
                    feavVar2.d();
                    return cmmeVarA2;
                } catch (Throwable th6) {
                    th = th6;
                    feavVar2.d();
                    throw th;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String h(int i) {
        String strF;
        String strN;
        String strN2;
        cmjk cmjkVar = this.h;
        dggn dggnVarA = cmjkVar.a(i);
        if (dggnVarA != null) {
            return dggo.a(dggnVarA).a;
        }
        String strW = ((crny) this.e.b()).h(i).w();
        strW.getClass();
        if (p(i, strW)) {
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleSimStateTracker");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/simstatetracker/PhoneSimsStateUpdaterImpl", "getRcsProvisioningIdForFi-bYZ02fE", 891, "PhoneSimsStateUpdaterImpl.kt")).q("Getting RcsProvisioningId for Fi subscription.");
            String strI = i(strW);
            strF = strI != null ? ((crqv) this.p.b()).f("msisdn_for_iccid_".concat(strI), null) : null;
            if (strF == null) {
                strF = q(m(i));
            }
        } else {
            strF = "";
            if (this.w.a()) {
                dhkv dhkvVarL = l(i);
                if (dhkvVarL != null && (strN2 = dhkvVarL.n()) != null) {
                    strF = strN2;
                }
                if (strF.length() == 0) {
                    ekrw ekrwVarJ = a.j();
                    ekrwVarJ.X(eksq.a, "BugleSimStateTracker");
                    ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/simstatetracker/PhoneSimsStateUpdaterImpl", "getSimSerialNumberFromTelephony-0jkzt_0", 1106, "PhoneSimsStateUpdaterImpl.kt")).t("getSimSerialNumberFromTelephony: SimSerialNumber is empty for subscription ID %s", new dggr(i));
                }
            } else {
                dhkv dhkvVarL2 = l(i);
                if (dhkvVarL2 != null && (strN = dhkvVarL2.n()) != null) {
                    strF = strN;
                }
            }
        }
        dggp dggpVar = new dggp(strF);
        if (dggo.a(dggpVar).a.length() != 0 && i >= 0 && dggo.a(dggpVar).a.length() != 0) {
            cmjkVar.b.set(true);
            cmjkVar.c.put(new dggr(i), dggpVar);
        }
        return strF;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String i(String str) {
        return ((crqv) this.p.b()).f("rcs_user_id_".concat(str), str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k(int i) {
        ((ains) ((cmlp) this.u.b()).a.b()).e("Bugle.Dsdr.PhoneSimsStateUpdater", i - 1);
    }
}
