package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.ParcelUuid;
import android.telephony.SubscriptionInfo;
import com.google.android.ims.rcsservice.businessinfo.BasePaymentResult;
import j$.util.Optional;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cmll implements cmlb {
    private static final ekrg b = ekrg.c("com/google/android/apps/messaging/shared/simstatetracker/SimSubscriptionInfoRetrieverImpl");
    public final fcsu a;
    private final Context c;
    private final fdjx d;
    private final fcsu e;
    private final cmjk f;
    private final fcsu g;
    private final fcsu h;
    private final fcsu i;
    private final fcsu j;
    private final apwv k;
    private final fcsu l;
    private final fcsu m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cmll(Context context, fdjx fdjxVar, fcsu fcsuVar, cmjk cmjkVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, apwv apwvVar, fcsu fcsuVar7, fcsu fcsuVar8) {
        context.getClass();
        fdjxVar.getClass();
        fcsuVar.getClass();
        cmjkVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        apwvVar.getClass();
        fcsuVar7.getClass();
        this.c = context;
        this.d = fdjxVar;
        this.e = fcsuVar;
        this.f = cmjkVar;
        this.g = fcsuVar2;
        this.h = fcsuVar3;
        this.i = fcsuVar4;
        this.a = fcsuVar5;
        this.j = fcsuVar6;
        this.k = apwvVar;
        this.l = fcsuVar7;
        this.m = fcsuVar8;
        fdvf.a(cmmi.a((cmmg) cmmh.a.createBuilder()).a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmlb
    public final cmmb a() {
        return ((cmkj) this.g.b()).a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmlb
    public final eiju b() {
        return auvw.b(new cmld(this), this.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmlb
    public final eiju c() {
        return auvw.b(new cmle(this), this.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmlb
    public final eiju d() {
        return auvw.c(this.d, fcyi.a, fdjz.a, new cmlg(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmlb
    public final eiju e(cmla cmlaVar) {
        cmlaVar.getClass();
        return auvw.c(this.d, fcyi.a, fdjz.a, new cmli(this, cmlaVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmlb
    public final Optional f() throws cmjj {
        Object next;
        cmme cmmeVar = (cmme) this.f.a.get();
        if (cmmeVar == null) {
            throw new cmjj();
        }
        cmmb cmmbVar = cmmeVar.d;
        if (cmmbVar == null) {
            cmmbVar = cmmb.a;
        }
        String str = cmmbVar.c;
        str.getClass();
        evtg evtgVar = cmmeVar.c;
        evtgVar.getClass();
        Iterator<E> it = evtgVar.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (fdbq.f(((cmmh) next).c, str)) {
                break;
            }
        }
        return Optional.ofNullable(next);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmlb
    public final /* bridge */ /* synthetic */ Optional g(int i, boolean z) throws dhkf {
        String strO;
        Set setAv;
        dggn dggnVarA = this.f.a(i);
        if (dggnVarA != null) {
            ((ekrd) b.h().h("com/google/android/apps/messaging/shared/simstatetracker/SimSubscriptionInfoRetrieverImpl", "getCachedRcsProvisioningIdForSubscriptionId-bYZ02fE", 331, "SimSubscriptionInfoRetrieverImpl.kt")).D("Found provisioning id for sub id in simStateCache. subId %s: provisioning id: %s", new dggr(i), dhiz.SIM_ID.c(dggo.a(dggnVarA).a));
            return Optional.ofNullable(dggnVarA);
        }
        cmlm cmlmVar = (cmlm) this.h.b();
        if (Build.VERSION.SDK_INT >= 29 && (strO = cmlmVar.b.h(i).o()) != null) {
            try {
                List opportunisticSubscriptions = dhks.b(cmlmVar.a).a.getOpportunisticSubscriptions();
                opportunisticSubscriptions.getClass();
                ArrayList arrayList = new ArrayList();
                for (Object obj : opportunisticSubscriptions) {
                    ParcelUuid groupUuid = ((SubscriptionInfo) obj).getGroupUuid();
                    if (fdbq.f(groupUuid != null ? groupUuid.toString() : null, strO)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(fcva.p(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new dggr(((SubscriptionInfo) it.next()).getSubscriptionId()));
                }
                setAv = fcva.av(arrayList2);
            } catch (SecurityException e) {
                throw new dhkf("READ_PHONE_STATE permission is missing.", e);
            }
        } else {
            setAv = fcvq.a;
        }
        Iterator it2 = setAv.iterator();
        while (it2.hasNext()) {
            dggn dggnVarA2 = this.f.a(((dggr) it2.next()).a);
            if (dggnVarA2 != null) {
                ((ekrd) b.h().h("com/google/android/apps/messaging/shared/simstatetracker/SimSubscriptionInfoRetrieverImpl", "getCachedRcsProvisioningIdForSubscriptionId-bYZ02fE", 346, "SimSubscriptionInfoRetrieverImpl.kt")).D("Found provisioning id for sub id in opportunisticSubs. subId %s: provisioning id: %s", new dggr(i), dhiz.SIM_ID.c(dggo.a(dggnVarA2).a));
                return Optional.of(dggnVarA2);
            }
        }
        ekrg ekrgVar = b;
        ((ekrd) ekrgVar.h().h("com/google/android/apps/messaging/shared/simstatetracker/SimSubscriptionInfoRetrieverImpl", "getCachedRcsProvisioningIdForSubscriptionId-bYZ02fE", 354, "SimSubscriptionInfoRetrieverImpl.kt")).t("No match for subId %s", new dggr(i));
        if (z) {
            ((ekrd) ekrgVar.j().h("com/google/android/apps/messaging/shared/simstatetracker/SimSubscriptionInfoRetrieverImpl", "getCachedRcsProvisioningIdForSubscriptionId-bYZ02fE", 358, "SimSubscriptionInfoRetrieverImpl.kt")).t("No SimSubscriptionInfo found in cache for subId %s. Looking up cached availability based on the ICCID from SubscriptionMetadataUtils.", new dggr(i));
            String strW = ((crny) this.e.b()).h(i).w();
            if (strW != null && strW.length() != 0) {
                return Optional.of(new dggp(strW));
            }
            ((ekrd) ekrgVar.j().h("com/google/android/apps/messaging/shared/simstatetracker/SimSubscriptionInfoRetrieverImpl", "getCachedRcsProvisioningIdForSubscriptionId-bYZ02fE", 367, "SimSubscriptionInfoRetrieverImpl.kt")).t("ICCID empty for subId %s", new dggr(i));
        }
        return Optional.empty();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmlb
    public final Optional h(cmla cmlaVar) {
        cmlaVar.getClass();
        Optional optionalOfNullable = Optional.ofNullable(((cmkj) this.g.b()).b(cmlaVar));
        if (cmlaVar == cmla.a) {
        }
        return optionalOfNullable;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:19:0x0064 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Object] */
    @Override // defpackage.cmlb
    public final /* bridge */ /* synthetic */ Optional i(int i) {
        cmmh next;
        cmmh cmmhVarD = ((cmkj) this.g.b()).d(i);
        if (cmmhVarD != null) {
            ((ekrd) b.e().h("com/google/android/apps/messaging/shared/simstatetracker/SimSubscriptionInfoRetrieverImpl", "getSimSubscriptionInfoInternalSync-0jkzt_0", 197, "SimSubscriptionInfoRetrieverImpl.kt")).t("Found simSubscriptionInfo for subId: %s", new dggr(i));
        } else {
            ekrg ekrgVar = b;
            ((ekrd) ekrgVar.e().h("com/google/android/apps/messaging/shared/simstatetracker/SimSubscriptionInfoRetrieverImpl", "getSimSubscriptionInfoInternalSync-0jkzt_0", BasePaymentResult.ERROR_REQUEST_CONNECTION_FAILED, "SimSubscriptionInfoRetrieverImpl.kt")).t("No simSubscriptionInfo found for subId: %s. Checking if subId is in a subscription group with an another subscription.", new dggr(i));
            Iterator it = q().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = 0;
                    break;
                }
                next = it.next();
                if (r(i, ((cmmh) next).d)) {
                    break;
                }
            }
            cmmh cmmhVar = next;
            if (cmmhVar == null) {
                ((ekrd) ekrgVar.e().h("com/google/android/apps/messaging/shared/simstatetracker/SimSubscriptionInfoRetrieverImpl", "getSimSubscriptionInfoInternalSync-0jkzt_0", 213, "SimSubscriptionInfoRetrieverImpl.kt")).t("Subscription is not in a group with another subscription: %s. Returning null.", new dggr(i));
            }
            cmmhVarD = cmmhVar;
        }
        return Optional.ofNullable(cmmhVarD);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmlb
    public final Optional j(dggn dggnVar) {
        dggnVar.getClass();
        return Optional.ofNullable(((cmkj) this.g.b()).c(dggnVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0045, code lost:
    
        if (r7 != r1) goto L18;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0073 -> B:24:0x0074). Please report as a decompilation issue!!! */
    @Override // defpackage.cmlb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(fcxy fcxyVar) throws Throwable {
        cmlf cmlfVar;
        Iterator it;
        ArrayList<cmmh> arrayList;
        if (fcxyVar instanceof cmlf) {
            cmlfVar = (cmlf) fcxyVar;
            int i = cmlfVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                cmlfVar.f = i - Integer.MIN_VALUE;
            } else {
                cmlfVar = new cmlf(this, fcxyVar);
            }
        }
        Object objO = cmlfVar.d;
        fcyl fcylVar = fcyl.a;
        int i2 = cmlfVar.f;
        if (i2 == 0) {
            fctl.b(objO);
            cmlfVar.f = 1;
            objO = o();
        } else if (i2 == 1) {
            fctl.b(objO);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ?? r2 = cmlfVar.c;
            ?? r4 = cmlfVar.b;
            ?? r5 = cmlfVar.a;
            fctl.b(objO);
            ArrayList arrayList2 = r2;
            Iterator it2 = r4;
            arrayList2.add((cmmh) objO);
            arrayList = r5;
            it = it2;
            if (it.hasNext()) {
                dggn dggnVar = (dggn) it.next();
                cmlfVar.a = arrayList;
                cmlfVar.b = it;
                cmlfVar.c = arrayList;
                cmlfVar.f = 2;
                objO = w(dggnVar);
                if (objO != fcylVar) {
                    r5 = arrayList;
                    arrayList2 = arrayList;
                    it2 = it;
                    arrayList2.add((cmmh) objO);
                    arrayList = r5;
                    it = it2;
                    if (it.hasNext()) {
                        ArrayList arrayList3 = new ArrayList();
                        for (cmmh cmmhVar : arrayList) {
                            if (cmmhVar != null) {
                                arrayList3.add(cmmhVar);
                            }
                        }
                        return fcva.av(arrayList3);
                    }
                }
                return fcylVar;
            }
        }
        Iterable iterable = (Iterable) objO;
        ArrayList arrayList4 = new ArrayList(fcva.p(iterable, 10));
        it = iterable.iterator();
        arrayList = arrayList4;
        if (it.hasNext()) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cmlb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(cmla cmlaVar, fcxy fcxyVar) throws Throwable {
        cmlh cmlhVar;
        if (fcxyVar instanceof cmlh) {
            cmlhVar = (cmlh) fcxyVar;
            int i = cmlhVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cmlhVar.c = i - Integer.MIN_VALUE;
            } else {
                cmlhVar = new cmlh(this, fcxyVar);
            }
        }
        Object objH = cmlhVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cmlhVar.c;
        if (i2 == 0) {
            fctl.b(objH);
            cmkj cmkjVar = (cmkj) this.g.b();
            cmlhVar.d = cmlaVar;
            cmlhVar.c = 1;
            objH = cmkjVar.h(cmlaVar);
            if (objH == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cmlaVar = cmlhVar.d;
            fctl.b(objH);
        }
        cmmh cmmhVar = (cmmh) objH;
        if (cmlaVar == cmla.a) {
        }
        return cmmhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmlb
    public final Object m(int i, fcxy fcxyVar) {
        return y(i, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmlb
    public final Set n() {
        Set setE = ((cmkj) this.g.b()).e();
        ArrayList arrayList = new ArrayList(fcva.p(setE, 10));
        Iterator it = setE.iterator();
        while (it.hasNext()) {
            String str = ((cmmh) it.next()).c;
            str.getClass();
            arrayList.add(new dggp(str));
        }
        return fcva.av(arrayList);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmlb
    public final Set o() {
        if (this.k.a()) {
            return n();
        }
        cmmh cmmhVarB = ((cmkj) this.g.b()).b(cmla.a);
        if (cmmhVarB == null) {
            return fcvq.a;
        }
        String str = cmmhVarB.c;
        str.getClass();
        return fcwm.b(new dggp(str));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmlb
    public final Set p() {
        Set setO = o();
        ArrayList arrayList = new ArrayList();
        Iterator it = setO.iterator();
        while (it.hasNext()) {
            cmmh cmmhVar = (cmmh) fdct.b(j((dggn) it.next()));
            if (cmmhVar != null) {
                arrayList.add(cmmhVar);
            }
        }
        return fcva.av(arrayList);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmlb
    public final Set q() {
        return ((cmkj) this.g.b()).e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmlb
    public final /* bridge */ /* synthetic */ boolean s(int i) {
        if (!((crma) this.m.b()).j()) {
            return false;
        }
        boolean z = dhks.b(this.c).a(i) != null;
        if (!((dfme) this.l.b()).a()) {
            return z;
        }
        ensi ensiVar = (ensi) ensj.a.createBuilder();
        ensiVar.getClass();
        ensiVar.copyOnWrite();
        ensj ensjVar = (ensj) ensiVar.instance;
        ensjVar.b = 1 | ensjVar.b;
        ensjVar.c = i;
        ensiVar.copyOnWrite();
        ensj ensjVar2 = (ensj) ensiVar.instance;
        ensjVar2.b |= 2;
        ensjVar2.d = z;
        boolean zF = ((dhet) this.i.b()).f();
        ensiVar.copyOnWrite();
        ensj ensjVar3 = (ensj) ensiVar.instance;
        ensjVar3.b |= 8;
        ensjVar3.f = zF;
        ensiVar.copyOnWrite();
        ensj ensjVar4 = (ensj) ensiVar.instance;
        ensjVar4.e = 2;
        ensjVar4.b |= 4;
        evsn evsnVarBuild = ensiVar.build();
        evsnVarBuild.getClass();
        auvw.k(this.d, null, null, new cmlk(this, (ensj) evsnVarBuild, null), 3);
        return z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmlb
    public final Object t() {
        return o();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmlb
    public final Object u() {
        return ((cmkj) this.g.b()).g();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmlb
    public final Object v(dggn dggnVar) {
        return ((cmkj) this.g.b()).i(dggo.a(dggnVar).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmlb
    public final Object w(dggn dggnVar) {
        return ((cmkj) this.g.b()).k(dggnVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object x(fcxy fcxyVar) throws Throwable {
        cmlc cmlcVar;
        if (fcxyVar instanceof cmlc) {
            cmlcVar = (cmlc) fcxyVar;
            int i = cmlcVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cmlcVar.c = i - Integer.MIN_VALUE;
            } else {
                cmlcVar = new cmlc(this, fcxyVar);
            }
        }
        Object objG = cmlcVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cmlcVar.c;
        if (i2 == 0) {
            fctl.b(objG);
            cmkj cmkjVar = (cmkj) this.g.b();
            cmlcVar.c = 1;
            objG = cmkjVar.g();
            if (objG == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objG);
        }
        Iterable iterable = (Iterable) objG;
        ArrayList arrayList = new ArrayList(fcva.p(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            String str = ((cmmh) it.next()).c;
            str.getClass();
            arrayList.add(new dggp(str));
        }
        return fcva.av(arrayList);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0092, code lost:
    
        if (r10 != r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object y(int i, fcxy fcxyVar) throws Throwable {
        cmlj cmljVar;
        Object next;
        if (fcxyVar instanceof cmlj) {
            cmljVar = (cmlj) fcxyVar;
            int i2 = cmljVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cmljVar.d = i2 - Integer.MIN_VALUE;
            } else {
                cmljVar = new cmlj(this, fcxyVar);
            }
        }
        Object objL = cmljVar.b;
        fcyl fcylVar = fcyl.a;
        int i3 = cmljVar.d;
        if (i3 == 0) {
            fctl.b(objL);
            cmkj cmkjVar = (cmkj) this.g.b();
            cmljVar.a = i;
            cmljVar.d = 1;
            objL = cmkjVar.l(i);
            if (objL != fcylVar) {
            }
            return fcylVar;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = cmljVar.a;
            fctl.b(objL);
            Iterator it = ((Iterable) objL).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (r(i, ((cmmh) next).d)) {
                    break;
                }
            }
            cmmh cmmhVar = (cmmh) next;
            if (cmmhVar == null) {
                ((ekrd) b.e().h("com/google/android/apps/messaging/shared/simstatetracker/SimSubscriptionInfoRetrieverImpl", "getSimSubscriptionInfoInternal-bYZ02fE", 183, "SimSubscriptionInfoRetrieverImpl.kt")).t("Subscription is not in a group with another subscription: %s. Returning null.", new dggr(i));
            }
            return cmmhVar;
        }
        i = cmljVar.a;
        fctl.b(objL);
        cmmh cmmhVar2 = (cmmh) objL;
        if (cmmhVar2 != null) {
            ((ekrd) b.e().h("com/google/android/apps/messaging/shared/simstatetracker/SimSubscriptionInfoRetrieverImpl", "getSimSubscriptionInfoInternal-bYZ02fE", 169, "SimSubscriptionInfoRetrieverImpl.kt")).t("Found simSubscriptionInfo for subId: %s", new dggr(i));
            return cmmhVar2;
        }
        ((ekrd) b.e().h("com/google/android/apps/messaging/shared/simstatetracker/SimSubscriptionInfoRetrieverImpl", "getSimSubscriptionInfoInternal-bYZ02fE", 174, "SimSubscriptionInfoRetrieverImpl.kt")).t("No simSubscriptionInfo found for subId: %s. Checking if subId is in a subscription group with an another subscription.", new dggr(i));
        cmljVar.a = i;
        cmljVar.d = 2;
        objL = u();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: r(II)Z */
    @Override // defpackage.cmlb
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public final boolean r(int i, int i2) throws dhkf {
        if (Build.VERSION.SDK_INT < 29) {
            return false;
        }
        fcsu fcsuVar = this.e;
        String strO = ((crny) fcsuVar.b()).h(i).o();
        if ((strO == null && (strO = ((crny) fcsuVar.b()).h(i2).o()) == null) || strO.length() == 0) {
            return false;
        }
        List listE = dhks.b(this.c).e(ParcelUuid.fromString(strO));
        listE.getClass();
        ArrayList arrayList = new ArrayList(fcva.p(listE, 10));
        Iterator it = listE.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((SubscriptionInfo) it.next()).getSubscriptionId()));
        }
        return arrayList.contains(Integer.valueOf(i)) && arrayList.contains(Integer.valueOf(i2));
    }
}
