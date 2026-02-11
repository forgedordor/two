package defpackage;

import android.content.ContentValues;
import android.text.TextUtils;
import android.util.SparseArray;
import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityId;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collector;
import j$.util.stream.Stream;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Function;
import java.util.function.Predicate;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class axfu {
    public static final eksp a = eksp.c("BugleDataModel");
    public static final cqce b = cqce.g("BugleDataModel", "SubscriptionsTracker");
    public final fcsu c;
    public final fcsu d;
    public final fcsu e;
    public final fcsu f;
    public final axjq g;
    public final fcsu h;
    public final fcsu i;
    private final fcsu l;
    private volatile ekgb m;
    private final fcsu n;
    public final ReentrantLock k = new ReentrantLock();
    public final csq j = new csq();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public axfu(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, axjq axjqVar, fcsu fcsuVar7, fcsu fcsuVar8) {
        this.n = fcsuVar;
        this.c = fcsuVar2;
        this.d = fcsuVar3;
        this.e = fcsuVar4;
        this.l = fcsuVar5;
        this.f = fcsuVar6;
        this.g = axjqVar;
        this.h = fcsuVar7;
        this.i = fcsuVar8;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static brvp h(int i) {
        String[] strArr = ParticipantsTable.a;
        brvq brvqVar = new brvq();
        brvqVar.T(i);
        brvqVar.S(-1);
        brvqVar.U(0);
        brvqVar.l(-1L);
        return brvqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static ekhx k() {
        ekhv ekhvVar = new ekhv();
        bsbo bsboVarE = ParticipantsTable.e();
        bsboVarE.A("SelfIdentitiesTracker#getExistingSelfSubIds");
        bsboVarE.h(new Function() { // from class: axfa
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                bsbx bsbxVar = (bsbx) obj;
                eksp ekspVar = axfu.a;
                bsbxVar.w(-2);
                return bsbxVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        ekhvVar.j(bsboVarE.b().g());
        ekhx ekhxVarG = ekhvVar.g();
        ((eksl) a.o().h("com/google/android/apps/messaging/shared/core/myidentity/SubscriptionsTracker", "getExistingSelfSubIds", 1100, "SubscriptionsTracker.java")).t("SelfIdentitiesTracker getExistingSelfSubIds returning %s", ekhxVarG);
        return ekhxVarG;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String l(crof crofVar) {
        return crofVar.w();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean r(brvp brvpVar) {
        return brvpVar.d != -2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final axcy s(final int i) {
        ParticipantsTable.BindData bindData = (ParticipantsTable.BindData) ((dqsn) this.d.b()).c("SelfParticipantsData#insertInactiveSelfParticipant", new ejxr() { // from class: axfk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                bsbo bsboVarE = ParticipantsTable.e();
                bsboVarE.A("insertInactiveSelfParticipant2");
                bsboVarE.s();
                final int i2 = i;
                bsboVarE.h(new Function() { // from class: axfg
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        bsbx bsbxVar = (bsbx) obj;
                        eksp ekspVar = axfu.a;
                        bsbxVar.v(i2);
                        return bsbxVar;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                brzj brzjVar = (brzj) bsboVarE.b().p();
                try {
                    if (brzjVar.getCount() > 0 && brzjVar.moveToFirst()) {
                        ParticipantsTable.BindData bindData2 = (ParticipantsTable.BindData) brzjVar.cQ();
                        ((eksl) axfu.a.o().h("com/google/android/apps/messaging/shared/core/myidentity/SubscriptionsTracker", "insertInactiveSelfParticipant", 406, "SubscriptionsTracker.java")).B("SelfIdentitiesTracker insertInactiveSelfParticipant quick return participant=%s for subId=%s", bindData2.R(), i2);
                        brzjVar.close();
                        return bindData2;
                    }
                    axfu axfuVar = this.a;
                    brzjVar.close();
                    brvp brvpVarH = axfu.h(i2);
                    axfuVar.g.e(brvpVarH);
                    ParticipantsTable.BindData bindDataA = brvpVarH.a();
                    long jB = axjq.b(bindDataA);
                    String[] strArr = btyx.a;
                    btxi btxiVar = new btxi();
                    btxiVar.h(i2);
                    btxiVar.d(String.valueOf(jB));
                    btxiVar.f(-1);
                    long jA = axjq.a(btxiVar.a());
                    cqbd cqbdVarC = axfu.b.c();
                    cqbdVarC.I("insert inactive self participant.");
                    cqbdVarC.z("participantId", jB);
                    cqbdVarC.z("selfParticipantId", jA);
                    cqbdVarC.y("subId", i2);
                    cqbdVarC.r();
                    return bindDataA;
                } catch (Throwable th) {
                    try {
                        brzjVar.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        });
        this.k.lock();
        try {
            String strR = bindData.R();
            csq csqVar = this.j;
            axcy axcyVar = (axcy) csqVar.get(strR);
            if (axcyVar == null) {
                awtt awttVar = new awtt(bindData, ((alrj) this.l.b()).A(bindData));
                csqVar.put(strR, awttVar);
                ((eksl) a.o().h("com/google/android/apps/messaging/shared/core/myidentity/SubscriptionsTracker", "putSubscriptionIfAbsent", 452, "SubscriptionsTracker.java")).B("SelfIdentitiesTracker putSubscriptionIfAbsent adding participant=%s for subId=%s", strR, awttVar.e());
                axcyVar = awttVar;
            }
            return axcyVar;
        } finally {
            this.k.unlock();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int a() {
        ejwl.l(((dqsn) this.d.b()).i());
        int i = 1073741824;
        do {
            i++;
        } while (k().contains(Integer.valueOf(i)));
        return i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public final int b() {
        return ((aqrz) this.n.b()).a() ? ((crny) this.c.b()).f() : ((crny) this.c.b()).c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final axcy c(SelfIdentityId selfIdentityId) {
        axcy axcyVar;
        this.k.lock();
        if (selfIdentityId != null) {
            try {
                axcyVar = (axcy) this.j.get(selfIdentityId.b());
            } catch (Throwable th) {
                this.k.unlock();
                throw th;
            }
        } else {
            axcyVar = null;
        }
        ((eksl) a.o().h("com/google/android/apps/messaging/shared/core/myidentity/SubscriptionsTracker", "getSubscriptionBySelfParticipantId", 276, "SubscriptionsTracker.java")).D("SelfIdentitiesTracker getSubscriptionBySelfParticipantId returning subId=%s for selfId=%s", axcyVar != null ? Integer.valueOf(axcyVar.e()) : "(null)", selfIdentityId);
        this.k.unlock();
        return axcyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final axcy d(int i) {
        axcy axcyVar;
        this.k.lock();
        try {
            csq csqVar = this.j;
            int i2 = csqVar.d;
            do {
                i2--;
                if (i2 < 0) {
                    this.k.unlock();
                    ((eksl) a.o().h("com/google/android/apps/messaging/shared/core/myidentity/SubscriptionsTracker", "getSubscriptionBySubId", 301, "SubscriptionsTracker.java")).r("SubscriptionsTracker getSubscriptionBySubId did not find subId=%s in cache", i);
                    return null;
                }
                axcyVar = (axcy) csqVar.g(i2);
            } while (axcyVar.e() != i);
            return axcyVar;
        } finally {
            this.k.unlock();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public final axcy e() {
        eieu eieuVarK = eiiy.k("loadDefaultSubscription");
        try {
            axcy axcyVarG = g(b());
            eieuVarK.close();
            return axcyVarG;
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
    public final axcy f(SelfIdentityId selfIdentityId) {
        eieu eieuVarK = eiiy.k("loadSubscriptionBySelfParticipantId");
        try {
            axcy axcyVarC = c(selfIdentityId);
            if (axcyVarC != null) {
                eieuVarK.close();
                return axcyVarC;
            }
            ((eksl) a.n().h("com/google/android/apps/messaging/shared/core/myidentity/SubscriptionsTracker", "loadSubscriptionBySelfParticipantId", 347, "SubscriptionsTracker.java")).t("SubscriptionsTracker#loadSubscriptionBySelfParticipantId had cache miss for self %s. Refreshing self participants", selfIdentityId);
            o();
            axcy axcyVarC2 = c(selfIdentityId);
            if (axcyVarC2 == null) {
                cqbd cqbdVarE = b.e();
                cqbdVarE.I("Subscription does not exist.");
                cqbdVarE.A("selfId", selfIdentityId);
                cqbdVarE.r();
            }
            eieuVarK.close();
            return axcyVarC2;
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
    public final axcy g(int i) {
        axcy axcyVarS;
        eieu eieuVarK = eiiy.k("loadSubscriptionBySubId");
        try {
            axcy axcyVarD = d(i);
            if (axcyVarD != null) {
                eieuVarK.close();
                return axcyVarD;
            }
            ((eksl) a.n().h("com/google/android/apps/messaging/shared/core/myidentity/SubscriptionsTracker", "loadSubscriptionBySubId", 366, "SubscriptionsTracker.java")).r("SelfParticipantsData#loadSubscriptionBySubId miss for subId=%s", i);
            if (i == -1 || ((crny) this.c.b()).h(i).d() != -1) {
                o();
                axcy axcyVarD2 = d(i);
                if (axcyVarD2 == null) {
                    cqbd cqbdVarE = b.e();
                    cqbdVarE.I("Subscription is not active after refresh.");
                    cqbdVarE.y("subId", i);
                    cqbdVarE.r();
                    axcyVarS = s(i);
                } else {
                    axcyVarS = axcyVarD2;
                }
            } else {
                cqbd cqbdVarA = b.a();
                cqbdVarA.I("Subscription is not active.");
                cqbdVarA.y("subId", i);
                cqbdVarA.r();
                axcyVarS = s(i);
            }
            eieuVarK.close();
            return axcyVarS;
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
    public final ekgb i() {
        eieu eieuVarK = eiiy.k("getActiveSubscriptions");
        try {
            this.k.lock();
            try {
                csq csqVar = this.j;
                int i = csqVar.d;
                SparseArray sparseArray = new SparseArray(i);
                for (int i2 = 0; i2 < i; i2++) {
                    axcy axcyVar = (axcy) csqVar.g(i2);
                    if (axcyVar.h() && !axcyVar.i()) {
                        sparseArray.put(axcyVar.d(), axcyVar);
                    }
                }
                int size = sparseArray.size();
                ekfw ekfwVarD = ekgb.d(size + 1);
                axcy axcyVarD = d(-1);
                if (axcyVarD == null) {
                    b.r("cannot find subscription with DEFAULT_SELF_SUB_ID.");
                } else if (axcyVarD.h()) {
                    ekfwVarD.h(axcyVarD);
                }
                for (int i3 = 0; i3 < size; i3++) {
                    ekfwVarD.h((axcy) sparseArray.valueAt(i3));
                }
                ekgb ekgbVarG = ekfwVarD.g();
                ((eksl) a.o().h("com/google/android/apps/messaging/shared/core/myidentity/SubscriptionsTracker", "getActiveSubscriptions", 256, "SubscriptionsTracker.java")).w("SelfIdentitiesTracker getActiveSelfIdentities found %s activeSubscriptions and is returning %s", sparseArray.size(), Collection.EL.stream(ekgbVarG).map(new Function() { // from class: axfc
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return Integer.valueOf(((axcy) obj).e());
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                }).collect(ekcv.a));
                eieuVarK.close();
                return ekgbVarG;
            } finally {
                this.k.unlock();
            }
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
    public final ekgb j() {
        if (this.m == null) {
            q();
        }
        ekgb ekgbVar = this.m;
        ekgbVar.getClass();
        return ekgbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void m(int i) {
        int iA = a();
        bsbs bsbsVarF = ParticipantsTable.f();
        bsbsVarF.ap("allocateNewVirtualSubId-participants");
        bsbsVarF.P(iA);
        bsbsVarF.O(-1);
        bsbsVarF.am();
        if (bsbsVarF.a(i) > 0) {
            String[] strArr = btyx.a;
            btyu btyuVar = new btyu();
            btyuVar.ap("allocateNewVirtualSubId-selfParticipants");
            btyuVar.e(iA);
            btyuVar.d(-1);
            btyuVar.am();
            btyuVar.a(i);
            cqbd cqbdVarC = b.c();
            cqbdVarC.I("Successfully allocated new virtual subId.");
            cqbdVarC.m(i);
            cqbdVarC.y("virtualSubId", iA);
            cqbdVarC.r();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void n(List list) {
        this.k.lock();
        try {
            csq csqVar = this.j;
            csqVar.clear();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ParticipantsTable.BindData bindData = (ParticipantsTable.BindData) it.next();
                csqVar.put(bindData.R(), new awtt(bindData, ((alrj) this.l.b()).A(bindData)));
            }
            eksl ekslVar = (eksl) ((eksl) a.h()).h("com/google/android/apps/messaging/shared/core/myidentity/SubscriptionsTracker", "bindToTrackingMap", 146, "SubscriptionsTracker.java");
            Stream map = Collection.EL.stream(csqVar.entrySet()).map(new Function() { // from class: axfb
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    Map.Entry entry = (Map.Entry) obj;
                    eksp ekspVar = axfu.a;
                    return "ParticipantId=" + ((String) entry.getKey()) + " subId=" + ((axcy) entry.getValue()).e();
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            int i = ekgb.d;
            ekslVar.t("SubscriptionsTracker bindToTrackingMap bound participants: %s", map.collect(ekcv.a));
        } finally {
            this.k.unlock();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public final void o() {
        p(((crny) this.c.b()).m());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void p(final List list) {
        eieu eieuVarK = eiiy.k("refreshSelfParticipantList");
        try {
            cqbd cqbdVarA = b.a();
            cqbdVarA.I("refreshSelfParticipantList.");
            cqbdVarA.L("count", list);
            cqbdVarA.r();
            eksl ekslVar = (eksl) ((eksl) a.h()).h("com/google/android/apps/messaging/shared/core/myidentity/SubscriptionsTracker", "refreshSelfParticipantListInternal", 539, "SubscriptionsTracker.java");
            Stream map = Collection.EL.stream(list).map(new Function() { // from class: axfq
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return Integer.valueOf(((crof) obj).a());
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            int i = ekgb.d;
            ekslVar.t("SubscriptionsTracker#refreshSelfParticipantList(%s)", map.collect(ekcv.a));
            ((dqsn) this.d.b()).d("SelfParticipantsData#refreshSelfParticipantList", new Runnable() { // from class: axfr
                /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
                /* JADX DEBUG: Multi-variable search result rejected for r1v47, resolved type: awyr */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:108:0x0139 A[SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:110:0x00cb A[SYNTHETIC] */
                /* JADX WARN: Type inference failed for: r2v17, types: [alqm, java.lang.Object] */
                /* JADX WARN: Type inference failed for: r2v19, types: [alqm, java.lang.Object] */
                /* JADX WARN: Type inference failed for: r8v6, types: [alqm, java.lang.Object] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void run() throws IOException {
                    axfu axfuVar;
                    String str;
                    String str2;
                    String str3;
                    int[] iArr;
                    int i2;
                    String str4;
                    String str5;
                    String str6;
                    String str7;
                    int iE;
                    String str8;
                    ekhx ekhxVar;
                    int i3;
                    btxd btxdVar;
                    btxd btxdVar2;
                    SparseArray sparseArray = new SparseArray();
                    ekhx ekhxVarK = axfu.k();
                    Iterator it = list.iterator();
                    while (true) {
                        axfuVar = this.a;
                        str = "SubscriptionsTracker.java";
                        str2 = "com/google/android/apps/messaging/shared/core/myidentity/SubscriptionsTracker";
                        if (!it.hasNext()) {
                            break;
                        }
                        crof crofVar = (crof) it.next();
                        int iA = crofVar.a();
                        sparseArray.put(iA, crofVar);
                        if (iA == axfuVar.b()) {
                            sparseArray.put(-1, crofVar);
                        }
                        final String strL = axfu.l(crofVar);
                        if (TextUtils.isEmpty(strL)) {
                            ((eksl) axfu.a.n().h("com/google/android/apps/messaging/shared/core/myidentity/SubscriptionsTracker", "findSelfParticipantForSim", 717, "SubscriptionsTracker.java")).r("SelfIdentitiesTracker findSelfParticipantForSim cannot find SelfParticipant for subId=%s because no serial number", crofVar.a());
                        } else {
                            btys btysVarA = btyx.a();
                            btysVarA.A("findSelfParticipantForSim2");
                            btysVarA.c(new Function() { // from class: axfs
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo536andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                public final Object apply(Object obj) {
                                    btyw btywVar = (btyw) obj;
                                    eksp ekspVar = axfu.a;
                                    btywVar.ap(new dqpj("self_participants.sim_serial_number", 1, String.valueOf(strL)));
                                    btywVar.ap(new dqty("self_participants.sub_id", 2, -1));
                                    return btywVar;
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            });
                            btyd btydVar = (btyd) btysVarA.b().p();
                            try {
                                if (btydVar.moveToFirst()) {
                                    int iA2 = crofVar.a();
                                    while (true) {
                                        btxdVar = (btxd) btydVar.cQ();
                                        if (btxdVar.m() == iA2) {
                                            break;
                                        } else if (!btydVar.moveToNext()) {
                                            if (btxdVar == null) {
                                                ((eksl) ((eksl) axfu.a.h()).h("com/google/android/apps/messaging/shared/core/myidentity/SubscriptionsTracker", "findSelfParticipantForSim", 752, "SubscriptionsTracker.java")).r("SelfIdentitiesTracker findSelfParticipantForSim cannot find SelfParticipant for subId=%s because no Selfs have that subId", iA2);
                                            }
                                        }
                                    }
                                    btydVar.close();
                                    btxdVar2 = btxdVar;
                                    if (btxdVar2 == null) {
                                        int iM = btxdVar2.m();
                                        int iA3 = crofVar.a();
                                        if (iM == iA3) {
                                            ((eksl) axfu.a.o().h("com/google/android/apps/messaging/shared/core/myidentity/SubscriptionsTracker", "updateSubIdForKnownSim", 794, "SubscriptionsTracker.java")).B("SelfIdentitiesTracker updateSubIdForKnownSim no-op for SelfParticipant=%s and subId=%s because they already match", btxdVar2.n(), iA3);
                                        } else {
                                            axfuVar.m(iA3);
                                            cqce cqceVar = axfu.b;
                                            cqbd cqbdVarA2 = cqceVar.a();
                                            cqbdVarA2.I("update subId for known SIM.");
                                            cqbdVarA2.y("newSubId", iA3);
                                            cqbdVarA2.y("oldSubId", iM);
                                            cqbdVarA2.y("slotId", crofVar.d());
                                            cqbdVarA2.A("serialNumber", btxdVar2.o());
                                            cqbdVarA2.r();
                                            String[] strArr = btyx.a;
                                            btyu btyuVar = new btyu();
                                            btyuVar.ap("SelfIdentitiesTracker#updateSubIdForKnownSim-selfParticipants");
                                            btyw btywVar = new btyw();
                                            btywVar.ap(new dqpj("self_participants._id", 1, String.valueOf(btxdVar2.n())));
                                            btyuVar.g(btywVar);
                                            btyuVar.e(iA3);
                                            btyuVar.am();
                                            btyuVar.b().e();
                                            btxdVar2.aA(7, "participant_id");
                                            String str9 = btxdVar2.h;
                                            if (str9 != null) {
                                                bsbs bsbsVarF = ParticipantsTable.f();
                                                bsbsVarF.ap("SelfIdentitiesTracker#updateSubIdForKnownSim-participants");
                                                bsbx bsbxVar = new bsbx();
                                                bsbxVar.k(str9);
                                                bsbsVarF.T(bsbxVar);
                                                bsbsVarF.P(iA3);
                                                bsbsVarF.am();
                                                bsbsVarF.b().e();
                                                ((eksl) axfu.a.o().h("com/google/android/apps/messaging/shared/core/myidentity/SubscriptionsTracker", "updateSubIdForKnownSim", 834, "SubscriptionsTracker.java")).B("SelfIdentitiesTracker#updateSubIdForKnownSim updated Participant=%s with subId=%s", str9, iA3);
                                            } else {
                                                cqceVar.r("Skipped update because null self participantId.");
                                            }
                                        }
                                    } else if (ekhxVarK.contains(Integer.valueOf(iA))) {
                                        btys btysVarA2 = btyx.a();
                                        btysVarA2.A("resolveSubIdConflict2");
                                        btyw btywVar2 = new btyw();
                                        btywVar2.b(iA);
                                        btysVarA2.k(new btyv(btywVar2));
                                        btydVar = (btyd) btysVarA2.b().p();
                                        try {
                                            if (!btydVar.moveToFirst()) {
                                                ((eksl) ((eksl) axfu.a.h()).h("com/google/android/apps/messaging/shared/core/myidentity/SubscriptionsTracker", "resolveSubIdConflict", 769, "SubscriptionsTracker.java")).r("SelfIdentitiesTracker resolveSubIdConflict cannot resolve for subId=%s because no Selfs have that subId", iA);
                                            } else if (!TextUtils.isEmpty(((btxd) btydVar.cQ()).o())) {
                                                axfuVar.m(iA);
                                            }
                                            btydVar.close();
                                        } finally {
                                        }
                                    } else {
                                        continue;
                                    }
                                } else {
                                    ((eksl) axfu.a.n().h("com/google/android/apps/messaging/shared/core/myidentity/SubscriptionsTracker", "findSelfParticipantForSim", 733, "SubscriptionsTracker.java")).r("SelfIdentitiesTracker findSelfParticipantForSim cannot find SelfParticipant for subId=%s because none found in db", crofVar.a());
                                    btydVar.close();
                                }
                            } finally {
                            }
                        }
                        btxdVar2 = null;
                        if (btxdVar2 == null) {
                        }
                    }
                    ekhx ekhxVarK2 = axfu.k();
                    int size = sparseArray.size();
                    boolean z = false;
                    int i4 = 0;
                    while (true) {
                        str3 = "subId";
                        if (i4 >= size) {
                            break;
                        }
                        int iKeyAt = sparseArray.keyAt(i4);
                        if (ekhxVarK2.contains(Integer.valueOf(iKeyAt))) {
                            ekhxVar = ekhxVarK2;
                            i3 = i4;
                        } else {
                            crof crofVar2 = (crof) sparseArray.valueAt(i4);
                            String strL2 = axfu.l(crofVar2);
                            Optional optionalEmpty = ejwk.c(strL2) ? Optional.empty() : crofVar2.k(z);
                            axjq axjqVar = axfuVar.g;
                            String[] strArr2 = ParticipantsTable.a;
                            brvq brvqVar = new brvq();
                            brvqVar.T(iKeyAt);
                            ekhxVar = ekhxVarK2;
                            i3 = i4;
                            axcm axcmVarI = ((awyr) axjqVar.c.b()).i(brvqVar.d, strL2, (alqm) optionalEmpty.orElse(null));
                            brvqVar.E(axcmVarI);
                            ParticipantsTable.BindData bindDataC = brvqVar.c();
                            ekrw ekrwVarH = axjq.a.h();
                            ekrwVarH.X(eksq.a, "BugleDataModel");
                            ekrd ekrdVar = (ekrd) ekrwVarH;
                            ekrdVar.X(cqnc.w, Integer.valueOf(brvqVar.d));
                            ekrdVar.X(cqnc.x, strL2);
                            ekrdVar.X(cqnc.z, axcmVarI);
                            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/datamodel/ParticipantsColumnSetter", "buildAndInsertSelf", 133, "ParticipantsColumnSetter.java")).q("set token for new self participant");
                            String strR = bindDataC.R();
                            String[] strArr3 = btyx.a;
                            btxi btxiVar = new btxi();
                            btxiVar.h(iKeyAt);
                            btxiVar.d(String.valueOf(strR));
                            String strN = btxiVar.c().n();
                            cqbd cqbdVarC = axfu.b.c();
                            cqbdVarC.I("insertSelfParticipant.");
                            cqbdVarC.A("participantId", strR);
                            cqbdVarC.A("selfParticipantId", strN);
                            cqbdVarC.y("subId", iKeyAt);
                            cqbdVarC.r();
                            ((bbdg) axfuVar.e.b()).a(4, 2);
                        }
                        i4 = i3 + 1;
                        ekhxVarK2 = ekhxVar;
                        z = false;
                    }
                    int[] iArr2 = new int[size];
                    int i5 = 0;
                    while (i5 < size) {
                        int iKeyAt2 = sparseArray.keyAt(i5);
                        iArr2[i5] = iKeyAt2;
                        crof crofVar3 = (crof) sparseArray.valueAt(i5);
                        int iD = crofVar3.d();
                        int iB = crofVar3.b();
                        String strR2 = crofVar3.r();
                        SparseArray sparseArray2 = sparseArray;
                        bsbs bsbsVarF2 = ParticipantsTable.f();
                        int i6 = i5;
                        bsbsVarF2.ap("updateSelfParticipantSubscriptionInfo-participants");
                        bsbsVarF2.ak();
                        bsbx bsbxVar2 = new bsbx();
                        bsbxVar2.v(iKeyAt2);
                        bsbsVarF2.T(bsbxVar2);
                        bsbsVarF2.O(iD);
                        bsbsVarF2.Q(iB);
                        bsbsVarF2.R(strR2);
                        Optional optionalI = crofVar3.i(true);
                        if (optionalI.isPresent()) {
                            String strL3 = optionalI.get().l();
                            bsbsVarF2.N(strL3);
                            bsbsVarF2.H(strL3);
                            bsbsVarF2.r(optionalI.get().F().a);
                            axjq axjqVar2 = axfuVar.g;
                            i2 = size;
                            String strL4 = axfu.l(crofVar3);
                            str4 = str;
                            ?? r8 = optionalI.get();
                            str5 = str2;
                            if (TextUtils.isEmpty(strL4)) {
                                iArr = iArr2;
                                ekrw ekrwVarJ = axjq.a.j();
                                str7 = str3;
                                ekrwVarJ.X(eksq.a, "BugleDataModel");
                                ekrd ekrdVar2 = (ekrd) ekrwVarJ;
                                str6 = strR2;
                                ekrdVar2.X(cqnc.w, Integer.valueOf(iKeyAt2));
                                ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/datamodel/ParticipantsColumnSetter", "updateMyIdentityTokenForSelfUpdate", 151, "ParticipantsColumnSetter.java")).q("empty IccId when updating self participant");
                            } else {
                                iArr = iArr2;
                                str6 = strR2;
                                str7 = str3;
                            }
                            if (TextUtils.isEmpty(r8.o())) {
                                ekrw ekrwVarJ2 = axjq.a.j();
                                ekrwVarJ2.X(eksq.a, "BugleDataModel");
                                ekrd ekrdVar3 = (ekrd) ekrwVarJ2;
                                ekrdVar3.X(cqnc.w, Integer.valueOf(iKeyAt2));
                                ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/datamodel/ParticipantsColumnSetter", "updateMyIdentityTokenForSelfUpdate", 157, "ParticipantsColumnSetter.java")).q("empty string number when updating self participant");
                            } else {
                                bsbsVarF2.D(((awyr) axjqVar2.c.b()).i(iKeyAt2, strL4, r8));
                            }
                        } else {
                            iArr = iArr2;
                            i2 = size;
                            str4 = str;
                            str5 = str2;
                            str6 = strR2;
                            str7 = str3;
                        }
                        if (((Boolean) ((cczi) bbcb.b.get()).e()).booleanValue()) {
                            bbce bbceVar = (bbce) axfuVar.f.b();
                            bsbsVarF2.am();
                            iE = bbceVar.b(bsbsVarF2, bbcx.d);
                        } else if (((Boolean) ((cczi) bbcb.a.get()).e()).booleanValue()) {
                            bbce bbceVar2 = (bbce) axfuVar.f.b();
                            bsbsVarF2.am();
                            iE = bbceVar2.a(bsbsVarF2.b());
                        } else {
                            bsbsVarF2.am();
                            iE = bsbsVarF2.b().e();
                        }
                        Optional map2 = crofVar3.k(true).map(new Function() { // from class: axfe
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                alqm alqmVar = (alqm) obj;
                                eksp ekspVar = axfu.a;
                                cczv cczvVar = alvx.a;
                                return ((Boolean) new ejxr() { // from class: aluu
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.ejxr
                                    public final Object get() {
                                        return Boolean.valueOf(eotp.a("bugle.enable_mi_as_self_number", "bugle"));
                                    }
                                }.get()).booleanValue() ? (String) alqmVar.c().orElse(alqmVar.j()) : alqmVar.j();
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        });
                        String[] strArr4 = btyx.a;
                        btyu btyuVar2 = new btyu();
                        btyuVar2.ap("updateSelfParticipantSubscriptionInfo-selfParticipants");
                        btyw btywVar3 = new btyw();
                        btywVar3.b(iKeyAt2);
                        btyuVar2.g(btywVar3);
                        btyuVar2.d(iD);
                        btyuVar2.f(iB);
                        ContentValues contentValues = btyuVar2.a;
                        dqru.v(contentValues, "subscription_name", str6);
                        dqru.v(contentValues, "sim_serial_number", crofVar3.w());
                        dqru.v(contentValues, "phone_number", (String) map2.orElse(""));
                        btyuVar2.am();
                        btyuVar2.b().e();
                        if (iE == 1) {
                            cqbd cqbdVarD = axfu.b.d();
                            cqbdVarD.I("Successfully updated self participants' subscription info for");
                            str8 = str7;
                            cqbdVarD.y(str8, iKeyAt2);
                            cqbdVarD.r();
                            ((bbdg) axfuVar.e.b()).a(4, 2);
                        } else {
                            str8 = str7;
                            cqbd cqbdVarA3 = axfu.b.a();
                            cqbdVarA3.I("Didn't update self participants' subscription info for");
                            cqbdVarA3.y(str8, iKeyAt2);
                            cqbdVarA3.y("updateCount", iE);
                            cqbdVarA3.r();
                            ((bbdg) axfuVar.e.b()).a(4, 3);
                        }
                        i5 = i6 + 1;
                        str3 = str8;
                        sparseArray = sparseArray2;
                        size = i2;
                        str = str4;
                        str2 = str5;
                        iArr2 = iArr;
                    }
                    final int[] iArr3 = iArr2;
                    bsbs bsbsVarF3 = ParticipantsTable.f();
                    bsbsVarF3.ap("SelfIdentitiesTracker#clearSelfParticipantInactiveSubscriptionInfo-participants");
                    bsbsVarF3.ak();
                    bsbsVarF3.U(new Function() { // from class: axeu
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            bsbx bsbxVar3 = (bsbx) obj;
                            eksp ekspVar = axfu.a;
                            bsbxVar3.ap(new dqpm("participants.sub_id", 4, bsbx.at(iArr3), true));
                            return bsbxVar3;
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    });
                    bsbsVarF3.O(-1);
                    bsbsVarF3.Q(0);
                    bsbsVarF3.am();
                    bsbsVarF3.b().e();
                    String[] strArr5 = btyx.a;
                    btyu btyuVar3 = new btyu();
                    btyuVar3.ap("SelfIdentitiesTracker#clearSelfParticipantInactiveSubscriptionInfo-selfParticipants");
                    btyuVar3.ak();
                    btyuVar3.af(new btyv((btyw) new Function() { // from class: axev
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            btyw btywVar4 = (btyw) obj;
                            eksp ekspVar = axfu.a;
                            btywVar4.ap(new dqpm("self_participants.sub_id", 4, btyw.at(iArr3), true));
                            return btywVar4;
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    }.apply(new btyw())));
                    btyuVar3.d(-1);
                    btyuVar3.f(0);
                    btyuVar3.am();
                    btyuVar3.b().e();
                    ((eksl) axfu.a.n().h(str2, "clearSelfParticipantInactiveSubscriptionInfo", 667, str)).t("SelfIdentitiesTracker#clearSelfParticipantInactiveSubscriptionInfo cleared out subs not in %s", iArr3);
                }
            });
            q();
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
    public final void q() {
        bsbo bsboVarE = ParticipantsTable.e();
        bsboVarE.A("SelfIdentitiesTracker#repopulateCaches");
        bsboVarE.h(new Function() { // from class: axew
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                bsbx bsbxVar = (bsbx) obj;
                eksp ekspVar = axfu.a;
                bsbxVar.w(-2);
                return bsbxVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        brzh brzhVar = ParticipantsTable.c;
        bsboVarE.d(new bsbl(brzhVar.e, false), new bsbl(brzhVar.a, false));
        ekgb ekgbVarZ = bsboVarE.b().z();
        n(ekgbVarZ);
        Stream map = Collection.EL.stream(ekgbVarZ).filter(new Predicate() { // from class: axex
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
            public final boolean test(Object obj) {
                eksp ekspVar = axfu.a;
                return ((ParticipantsTable.BindData) obj).B() != null;
            }
        }).map(new Function() { // from class: axey
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                ParticipantsTable.BindData bindData = (ParticipantsTable.BindData) obj;
                eksp ekspVar = axfu.a;
                return new awtu(bindData.R(), bindData.B());
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        int i = ekgb.d;
        Collector collector = ekcv.a;
        this.m = (ekgb) map.collect(collector);
        ((eksl) ((eksl) a.h()).h("com/google/android/apps/messaging/shared/core/myidentity/SubscriptionsTracker", "repopulateCaches", 695, "SubscriptionsTracker.java")).t("set orderedRowIdAndTokenPairs: %s", Collection.EL.stream(ekgbVarZ).map(new Function() { // from class: axez
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                ParticipantsTable.BindData bindData = (ParticipantsTable.BindData) obj;
                eksp ekspVar = axfu.a;
                return "rowId=" + bindData.R() + " subId= " + bindData.r() + " token=" + String.valueOf(bindData.B());
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).collect(collector));
    }
}
