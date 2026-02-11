package defpackage;

import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.notifications.capping.internal.INotificationsCappingGetNotificationsCountCallback;
import com.google.android.gms.notifications.capping.internal.INotificationsCappingService;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.dcjb;
import j$.time.Duration;
import j$.time.Instant;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class drzz implements drzn {
    private static final eksp b = eksp.c("GnpSdk");
    private static final Duration c;
    public final diep a;
    private final String d;
    private final dsbr e;
    private final dsah f;
    private final eygg g;
    private final dski h;
    private final ddud i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        Duration durationOfMinutes = Duration.ofMinutes(1L);
        durationOfMinutes.getClass();
        c = durationOfMinutes;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public drzz(String str, diep diepVar, dsbr dsbrVar, dsah dsahVar, eygg eyggVar, dski dskiVar, ddud ddudVar) {
        str.getClass();
        diepVar.getClass();
        dsbrVar.getClass();
        dsahVar.getClass();
        eyggVar.getClass();
        dskiVar.getClass();
        this.d = str;
        this.a = diepVar;
        this.e = dsbrVar;
        this.f = dsahVar;
        this.g = eyggVar;
        this.h = dskiVar;
        this.i = ddudVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void e(long j, boolean z) {
        ((ecog) ((dxtx) this.g.b()).u.get()).b(SystemClock.elapsedRealtime() - j, this.d, Boolean.valueOf(z));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r11v11, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r11v12, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r13v3, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r9v13, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00de -> B:17:0x0078). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x012f -> B:37:0x0131). Please report as a decompilation issue!!! */
    @Override // defpackage.drzn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(List list, fcxy fcxyVar) throws Throwable {
        drzv drzvVar;
        elge elgeVar;
        Iterator it;
        Object obj;
        elge elgeVar2;
        Object obj2;
        Iterator it2;
        Object obj3;
        drzz drzzVar;
        Object obj4;
        Map map;
        etht ethtVar;
        String strValueOf;
        if (fcxyVar instanceof drzv) {
            drzvVar = (drzv) fcxyVar;
            int i = drzvVar.h;
            if ((i & Integer.MIN_VALUE) != 0) {
                drzvVar.h = i - Integer.MIN_VALUE;
            } else {
                drzvVar = new drzv(this, fcxyVar);
            }
        }
        Object objC = drzvVar.f;
        fcyl fcylVar = fcyl.a;
        int i2 = drzvVar.h;
        char c2 = 0;
        if (i2 == 0) {
            fctl.b(objC);
            b.o().r("Checking capping for [%d] targeted promotions.", list.size());
            elgeVar = new elge(new drzw(this, null));
            it = list.iterator();
            obj = null;
            while (it.hasNext()) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj5 = drzvVar.d;
            Object obj6 = drzvVar.c;
            Object obj7 = drzvVar.b;
            Object obj8 = drzvVar.a;
            fctl.b(objC);
            char c3 = 0;
            obj2 = obj7;
            Object obj9 = obj5;
            elgeVar = obj8;
            Iterator it3 = obj6;
            c2 = c3;
            if (((Boolean) objC).booleanValue()) {
                it = it3;
                obj = obj9;
            } else {
                it = it3;
                obj = obj2;
            }
            while (it.hasNext()) {
                dsbi dsbiVar = (dsbi) it.next();
                if (obj == null) {
                    drzvVar.a = elgeVar;
                    drzvVar.b = null;
                    drzvVar.c = it;
                    drzvVar.d = dsbiVar;
                    drzvVar.i = this;
                    drzvVar.e = dsbiVar;
                    drzvVar.h = 1;
                    Object objInvoke = elgeVar.invoke(drzvVar);
                    if (objInvoke != fcylVar) {
                        it2 = it;
                        objC = objInvoke;
                        elgeVar2 = elgeVar;
                        obj2 = obj;
                        obj4 = dsbiVar;
                        drzzVar = this;
                        obj3 = dsbiVar;
                        map = (Map) objC;
                        dsbi dsbiVar2 = (dsbi) obj4;
                        ethtVar = dsbiVar2.c().c;
                        if (ethtVar == null) {
                            ethtVar = etht.a;
                        }
                        strValueOf = String.valueOf(ethtVar.b);
                        if (map.containsKey(strValueOf)) {
                            dxtx dxtxVar = (dxtx) drzzVar.g.b();
                            String str = drzzVar.d;
                            ecoe ecoeVar = (ecoe) dxtxVar.p.get();
                            c3 = c2;
                            Object[] objArr = new Object[1];
                            objArr[c3] = str;
                            ecoeVar.a(objArr);
                            dsbr dsbrVar = drzzVar.e;
                            Object[] objArr2 = new Object[1];
                            objArr2[c3] = strValueOf;
                            dsbrVar.c(dsbiVar2, "Promotion [%s] is not same-app capped and might be displayed.", objArr2);
                            drzvVar.a = elgeVar2;
                            drzvVar.b = obj2;
                            drzvVar.c = it2;
                            drzvVar.d = obj3;
                            drzvVar.i = null;
                            drzvVar.e = null;
                            drzvVar.h = 2;
                            objC = c((dsbi) obj3, drzvVar);
                            if (objC != fcylVar) {
                                it3 = it2;
                                elgeVar = elgeVar2;
                                obj9 = obj3;
                                c2 = c3;
                                if (((Boolean) objC).booleanValue()) {
                                }
                                while (it.hasNext()) {
                                }
                            }
                        } else {
                            drzzVar.f.g(dsbiVar2);
                            dsbr dsbrVar2 = drzzVar.e;
                            Object[] objArr3 = new Object[1];
                            objArr3[c2] = strValueOf;
                            dsbrVar2.c(dsbiVar2, "Promotion [%s] is same-app capped and might not be displayed.", objArr3);
                            it = it2;
                            obj = obj2;
                            elgeVar = elgeVar2;
                            while (it.hasNext()) {
                            }
                        }
                    }
                    return fcylVar;
                }
                this.f.e(dsbiVar, evok.PROMO_NOT_SHOWN_ANOTHER_PROMO_SELECTED);
                etht ethtVar2 = dsbiVar.c().c;
                if (ethtVar2 == null) {
                    ethtVar2 = etht.a;
                }
                String strValueOf2 = String.valueOf(ethtVar2.b);
                dsbr dsbrVar3 = this.e;
                Object[] objArr4 = new Object[1];
                objArr4[c2] = strValueOf2;
                dsbrVar3.c(dsbiVar, "Promotion [%s] has not been evalated further as another one was prioritized.", objArr4);
            }
            return obj;
        }
        obj4 = drzvVar.e;
        drzzVar = drzvVar.i;
        Object obj10 = drzvVar.d;
        Object obj11 = drzvVar.c;
        obj2 = drzvVar.b;
        Object obj12 = drzvVar.a;
        fctl.b(objC);
        obj3 = obj10;
        it2 = obj11;
        elgeVar2 = obj12;
        map = (Map) objC;
        dsbi dsbiVar22 = (dsbi) obj4;
        ethtVar = dsbiVar22.c().c;
        if (ethtVar == null) {
        }
        strValueOf = String.valueOf(ethtVar.b);
        if (map.containsKey(strValueOf)) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(final long j, final Instant instant, fcxy fcxyVar) throws Throwable {
        drzu drzuVar;
        Exception e;
        long j2;
        if (fcxyVar instanceof drzu) {
            drzuVar = (drzu) fcxyVar;
            int i = drzuVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                drzuVar.d = i - Integer.MIN_VALUE;
            } else {
                drzuVar = new drzu(this, fcxyVar);
            }
        }
        Object objA = drzuVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = drzuVar.d;
        if (i2 == 0) {
            fctl.b(objA);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                b.o().q("Getting cross-app impression count.");
                ddud ddudVar = this.i;
                instant.getClass();
                dciz dcizVar = new dciz();
                dcizVar.b();
                dcizVar.a = new dcir() { // from class: ddub
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.dcir
                    public final void a(Object obj, Object obj2) {
                        ddug ddugVar = (ddug) obj;
                        final defr defrVar = (defr) obj2;
                        INotificationsCappingGetNotificationsCountCallback.Stub stub = new INotificationsCappingGetNotificationsCountCallback.Stub() { // from class: com.google.android.gms.notifications.capping.internal.InternalNotificationsCappingClient$getNotificationImpressionsCount$1$callback$1
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // com.google.android.gms.notifications.capping.internal.INotificationsCappingGetNotificationsCountCallback
                            public void onGetNotificationImpressionsCount(Status status, int i3) {
                                status.getClass();
                                dcjb.b(status, Integer.valueOf(i3), defrVar);
                            }
                        };
                        INotificationsCappingService iNotificationsCappingService = (INotificationsCappingService) ddugVar.w();
                        Context context = ddugVar.c;
                        iNotificationsCappingService.getNotificationImpressionsCount(stub, j, instant.toEpochMilli(), ddlh.a());
                    }
                };
                dcizVar.c = 34602;
                defn defnVarJ = ddudVar.j(dcizVar.a());
                drzuVar.a = jElapsedRealtime;
                drzuVar.d = 1;
                objA = febo.a(defnVarJ, drzuVar);
                if (objA == fcylVar) {
                    return fcylVar;
                }
                j2 = jElapsedRealtime;
            } catch (Exception e2) {
                e = e2;
                j2 = jElapsedRealtime;
                e(j2, true);
                ((eksl) ((eksl) b.j()).g(e)).q("Failed to get cross-app capping for promotions, API might not be available.");
                return new Integer(0);
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j2 = drzuVar.a;
            try {
                fctl.b(objA);
            } catch (Exception e3) {
                e = e3;
                e(j2, true);
                ((eksl) ((eksl) b.j()).g(e)).q("Failed to get cross-app capping for promotions, API might not be available.");
                return new Integer(0);
            }
        }
        int iIntValue = ((Number) objA).intValue();
        e(j2, false);
        b.o().r("Got cross-app impression count: %d", iIntValue);
        return new Integer(iIntValue);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:38:0x00b1 */
    /* JADX DEBUG: Multi-variable search result rejected for r8v0, resolved type: dsbi */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0040, code lost:
    
        if (defpackage.fbch.b() != false) goto L18;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(dsbi dsbiVar, fcxy fcxyVar) throws Throwable {
        drzx drzxVar;
        dsbi dsbiVar2;
        boolean z;
        dsbi dsbiVar3;
        boolean z2;
        if (fcxyVar instanceof drzx) {
            drzxVar = (drzx) fcxyVar;
            int i = drzxVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                drzxVar.d = i - Integer.MIN_VALUE;
            } else {
                drzxVar = new drzx(this, fcxyVar);
            }
        }
        Object num = drzxVar.b;
        Object obj = fcyl.a;
        int i2 = drzxVar.d;
        if (i2 == 0) {
            fctl.b(num);
            if (!fbch.c()) {
                dsbiVar2 = dsbiVar;
            }
            drzxVar.a = dsbiVar;
            drzxVar.d = 1;
            eksp ekspVar = b;
            ekrw ekrwVarO = ekspVar.o();
            ethr ethrVar = dsbiVar.c().j;
            if (ethrVar == null) {
                ethrVar = ethr.a;
            }
            ekrwVarO.t("On device capping enabled cross-apps status: %s", Boolean.valueOf(ethrVar.e));
            ethr ethrVar2 = dsbiVar.c().j;
            if (ethrVar2 == null) {
                ethrVar2 = ethr.a;
            }
            ethrVar2.getClass();
            Duration durationA = ethrVar2.e ? dsag.a(ethrVar2, dsez.a) : null;
            if (durationA == null && fbch.b()) {
                durationA = c;
            }
            if (durationA != null) {
                ekspVar.o().t("Got cross-app capping duration: %s", durationA);
                etht ethtVar = dsbiVar.c().c;
                if (ethtVar == null) {
                    ethtVar = etht.a;
                }
                long j = ethtVar.b;
                Instant instantMinus = Instant.now().minus(durationA);
                instantMinus.getClass();
                num = b(j, instantMinus, drzxVar);
            } else {
                num = new Integer(0);
            }
            if (num == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dsbiVar = drzxVar.a;
            fctl.b(num);
        }
        dsbiVar2 = dsbiVar;
        if (((Number) num).intValue() > 0) {
            z = true;
            dsbiVar3 = dsbiVar;
        } else {
            z = false;
            dsbiVar3 = dsbiVar2;
        }
        if (fbch.c()) {
            ethr ethrVar3 = dsbiVar3.c().j;
            if (ethrVar3 == null) {
                ethrVar3 = ethr.a;
            }
            if (ethrVar3.e) {
                z2 = true;
            }
        } else {
            z2 = false;
        }
        boolean z3 = z && z2;
        if (z3) {
            dsbi dsbiVar4 = dsbiVar3;
            this.f.g(dsbiVar4);
            dsbr dsbrVar = this.e;
            etht ethtVar2 = dsbiVar4.c().c;
            if (ethtVar2 == null) {
                ethtVar2 = etht.a;
            }
            dsbrVar.c(dsbiVar4, "Promotion [%s] is cross-app capped and might not be displayed.", String.valueOf(ethtVar2.b));
        } else {
            dsbr dsbrVar2 = this.e;
            dsbi dsbiVar5 = dsbiVar3;
            etht ethtVar3 = dsbiVar5.c().c;
            if (ethtVar3 == null) {
                ethtVar3 = etht.a;
            }
            dsbrVar2.c(dsbiVar5, "Promotion [%s] is not cross-app capped and might be displayed.", String.valueOf(ethtVar3.b));
        }
        return Boolean.valueOf(z3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fcxy fcxyVar) throws Throwable {
        drzy drzyVar;
        if (fcxyVar instanceof drzy) {
            drzyVar = (drzy) fcxyVar;
            int i = drzyVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                drzyVar.c = i - Integer.MIN_VALUE;
            } else {
                drzyVar = new drzy(this, fcxyVar);
            }
        }
        Object objC = drzyVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = drzyVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            ListenableFuture listenableFutureC = this.h.c();
            listenableFutureC.getClass();
            drzyVar.c = 1;
            objC = fdxs.c(listenableFutureC, drzyVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        Map map = (Map) objC;
        fcva.A(map.entrySet(), new fdap() { // from class: drzt
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                evvp evvpVar = ((ethb) entry.getValue()).d;
                if (evvpVar == null) {
                    evvpVar = evvp.a;
                }
                long millis = TimeUnit.SECONDS.toMillis(evvpVar.b);
                evvp evvpVar2 = ((ethb) entry.getValue()).d;
                if (evvpVar2 == null) {
                    evvpVar2 = evvp.a;
                }
                return Boolean.valueOf(millis + TimeUnit.NANOSECONDS.toMillis((long) evvpVar2.c) < this.a.a.f().toEpochMilli());
            }
        });
        map.getClass();
        return map;
    }
}
