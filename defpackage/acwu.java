package defpackage;

import android.os.CancellationSignal;
import com.google.android.apps.messaging.label.data.classification.SuperSortLabel;
import j$.util.Optional;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class acwu extends oqw {
    final CancellationSignal c = new CancellationSignal();
    public final dqpi d = new acwt(this);
    final /* synthetic */ acwx e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public acwu(acwx acwxVar) {
        this.e = acwxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.opq
    public final void c() {
        final acwx acwxVar = this.e;
        if (!((arfq) acwxVar.p.b()).a()) {
            this.c.cancel();
            if (acwxVar.w == acww.FINISHED) {
                acwxVar.w = acww.REFRESHING;
            }
            long epochMilli = acwxVar.c.f().toEpochMilli();
            AtomicLong atomicLong = acwxVar.B;
            long j = epochMilli - atomicLong.get();
            if (j < ((Integer) acwxVar.D.e()).intValue()) {
                ekrw ekrwVarE = acwx.b.e();
                ekrwVarE.X(eksq.a, "ConversationListDataSources");
                ((ekrd) ((ekrd) ((ekrd) ekrwVarE).g(eiip.b(new RuntimeException("HomeScreenInvalidationFrequencyException")))).h("com/google/android/apps/messaging/home/list/ConversationListDataSources$ConversationListDataSource", "invalidateWithoutDebouncing", 950, "ConversationListDataSources.java")).s("Home Screen invalidated too quickly. timeSinceLastInvalidation: %d", j);
            }
            atomicLong.set(epochMilli);
            super.c();
            return;
        }
        long epochMilli2 = acwxVar.c.f().toEpochMilli();
        AtomicLong atomicLong2 = acwxVar.B;
        long j2 = epochMilli2 - atomicLong2.get();
        if (j2 < ((Integer) acwxVar.D.e()).intValue()) {
            ekrw ekrwVarE2 = acwx.b.e();
            ekrwVarE2.X(eksq.a, "ConversationListDataSources");
            ((ekrd) ((ekrd) ((ekrd) ekrwVarE2).g(eiip.b(new RuntimeException("HomeScreenInvalidationFrequencyException")))).h("com/google/android/apps/messaging/home/list/ConversationListDataSources$ConversationListDataSource", "checkInvalidationFrequency", 969, "ConversationListDataSources.java")).s("Home Screen invalidated too quickly. timeSinceLastInvalidation: %d", j2);
        }
        AtomicBoolean atomicBoolean = acwxVar.C;
        if (atomicBoolean.get()) {
            ekrw ekrwVarE3 = acwx.b.e();
            ekrwVarE3.X(eksq.a, "ConversationListDataSources");
            ((ekrd) ((ekrd) ekrwVarE3).h("com/google/android/apps/messaging/home/list/ConversationListDataSources$ConversationListDataSource", "invalidateWithDebouncing", 924, "ConversationListDataSources.java")).q("Home Screen invalidation already scheduled; skipping");
            return;
        }
        if (acwxVar.w == acww.FINISHED) {
            acwxVar.w = acww.REFRESHING;
        }
        atomicLong2.set(epochMilli2);
        if (j2 >= ((Long) acwxVar.q.b()).longValue()) {
            j();
            return;
        }
        if (atomicBoolean.compareAndSet(false, true)) {
            eosd eosdVar = acwxVar.j;
            Runnable runnable = new Runnable() { // from class: acwo
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    oqw oqwVar;
                    acwx acwxVar2 = acwxVar;
                    if (acwxVar2.C.compareAndSet(true, false) && (oqwVar = acwxVar2.s) != null) {
                        ((acwu) oqwVar).j();
                        return;
                    }
                    ekrw ekrwVarE4 = acwx.b.e();
                    ekrwVarE4.X(eksq.a, "ConversationListDataSources");
                    ((ekrd) ((ekrd) ekrwVarE4).h("com/google/android/apps/messaging/home/list/ConversationListDataSources", "tryScheduleDataSourceInvalidation", 450, "ConversationListDataSources.java")).q("Scheduled Home Screen invalidation was unscheduled; skipping");
                }
            };
            long jLongValue = cqbe.j() ? 0L : ((Long) acwxVar.r.b()).longValue();
            Long.valueOf(jLongValue).getClass();
            eosdVar.schedule(runnable, jLongValue, TimeUnit.MILLISECONDS);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.oqw
    public final /* bridge */ /* synthetic */ Object d(Object obj) {
        adao adaoVar = (adao) obj;
        return new acvs(adaoVar.k().w(), adaoVar.k().o(), adaoVar.k().af(), adaoVar.k().D());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.oqw
    public final void g(final oqt oqtVar, final oqq oqqVar) {
        acwx acwxVar = this.e;
        eieh eiehVarC = acwxVar.f.c("ConversationListDataSources.create#loadAfter", "com/google/android/apps/messaging/home/list/ConversationListDataSources$ConversationListDataSource", "loadAfter", 613);
        try {
            auvh.h(eijx.e(crku.a).h(new ejvr() { // from class: acws
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj) {
                    acwu acwuVar = this.a;
                    acwx acwxVar2 = acwuVar.e;
                    crku crkuVar = (crku) obj;
                    acwxVar2.e();
                    oqt oqtVar2 = oqtVar;
                    try {
                        adms admsVar = acwxVar2.n;
                        cdpg cdpgVar = acwxVar2.l;
                        SuperSortLabel superSortLabel = (SuperSortLabel) acwxVar2.m.get();
                        afcy afcyVarG = afcz.g();
                        acwb acwbVar = (acwb) oqtVar2.a;
                        afcyVarG.f(acwx.a(acwbVar));
                        ((admw) afcyVarG).a = acwbVar.b();
                        afcyVarG.b(acwbVar.d());
                        afcyVarG.d(oqtVar2.b);
                        afcyVarG.e(crkuVar);
                        afcz afczVarA = afcyVarG.a();
                        dqpi dqpiVar = acwuVar.d;
                        Map map = acwxVar2.A;
                        CancellationSignal cancellationSignal = acwuVar.c;
                        adms.d("queryNextPage", cdpgVar, superSortLabel);
                        List listC = admsVar.c(admsVar.a(admsVar.b(cdpgVar, superSortLabel).j(afczVarA, admsVar.b), dqpiVar, cancellationSignal), map, cancellationSignal);
                        oqq oqqVar2 = oqqVar;
                        cqbd cqbdVarD = acwx.a.d();
                        cqbdVarD.I("loadAfter");
                        cqbdVarD.A("key", ((acwb) oqtVar2.a).b());
                        cqbdVarD.y("load size", oqtVar2.b);
                        cqbdVarD.y("returned list size", listC.size());
                        cqbdVarD.r();
                        acwuVar.e.w = acww.FINISHED;
                        oqqVar2.a(listC);
                        return null;
                    } catch (dqwt unused) {
                        cqbd cqbdVarD2 = acwx.a.d();
                        cqbdVarD2.I("Inflight query was cancelled, due to invalidation.");
                        cqbdVarD2.r();
                        return null;
                    }
                }
            }, acwxVar.g));
            eiehVarC.close();
        } catch (Throwable th) {
            try {
                eiehVarC.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.oqw
    public final void h(final oqt oqtVar, final oqq oqqVar) {
        acwx acwxVar = this.e;
        eieh eiehVarC = acwxVar.f.c("ConversationListDataSources.create#loadBefore", "com/google/android/apps/messaging/home/list/ConversationListDataSources$ConversationListDataSource", "loadBefore", 670);
        try {
            auvh.h(eijx.e(crku.a).h(new ejvr() { // from class: acwr
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj) {
                    acwu acwuVar = this.a;
                    acwx acwxVar2 = acwuVar.e;
                    crku crkuVar = (crku) obj;
                    acwxVar2.e();
                    oqt oqtVar2 = oqtVar;
                    try {
                        adms admsVar = acwxVar2.n;
                        cdpg cdpgVar = acwxVar2.l;
                        SuperSortLabel superSortLabel = (SuperSortLabel) acwxVar2.m.get();
                        afcy afcyVarG = afcz.g();
                        acwb acwbVar = (acwb) oqtVar2.a;
                        afcyVarG.f(acwx.a(acwbVar));
                        ((admw) afcyVarG).a = acwbVar.b();
                        afcyVarG.b(acwbVar.d());
                        afcyVarG.d(oqtVar2.b);
                        afcyVarG.e(crkuVar);
                        afcz afczVarA = afcyVarG.a();
                        dqpi dqpiVar = acwuVar.d;
                        Map map = acwxVar2.A;
                        CancellationSignal cancellationSignal = acwuVar.c;
                        adms.d("queryPrevPage", cdpgVar, superSortLabel);
                        List listC = admsVar.c(admsVar.a(admsVar.b(cdpgVar, superSortLabel).l(afczVarA, admsVar.b), dqpiVar, cancellationSignal), map, cancellationSignal);
                        oqq oqqVar2 = oqqVar;
                        cqbd cqbdVarD = acwx.a.d();
                        cqbdVarD.I("loadBefore");
                        cqbdVarD.A("key", ((acwb) oqtVar2.a).b());
                        cqbdVarD.y("load size", oqtVar2.b);
                        cqbdVarD.y("returned list size", listC.size());
                        cqbdVarD.r();
                        acwuVar.e.w = acww.FINISHED;
                        oqqVar2.a(listC);
                        return null;
                    } catch (dqwt unused) {
                        cqbd cqbdVarD2 = acwx.a.d();
                        cqbdVarD2.I("Inflight query was cancelled, due to invalidation.");
                        cqbdVarD2.r();
                        return null;
                    }
                }
            }, acwxVar.g));
            eiehVarC.close();
        } catch (Throwable th) {
            try {
                eiehVarC.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.oqw
    public final void i(oqs oqsVar, final oqr oqrVar) {
        acwx acwxVar = this.e;
        eieh eiehVarC = acwxVar.f.c("ConversationListDataSources.create#loadInitial", "com/google/android/apps/messaging/home/list/ConversationListDataSources$ConversationListDataSource", "loadInitial", 470);
        try {
            final acwb acwbVar = (acwb) oqsVar.a;
            if (acwbVar != null) {
                acwxVar.u = false;
            }
            final int i = acwxVar.u ? acwxVar.x : oqsVar.b;
            eieu eieuVarK = eiiy.k("ConversationListDataSources#loadInitialSync");
            try {
                if (acwxVar.z == null) {
                    acwxVar.z = eijx.e(crku.a);
                }
                eiju eijuVarH = acwxVar.z.h(new ejvr() { // from class: acwq
                    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:107:0x0293  */
                    /* JADX WARN: Removed duplicated region for block: B:120:0x02d5  */
                    /* JADX WARN: Removed duplicated region for block: B:121:0x02d7  */
                    /* JADX WARN: Removed duplicated region for block: B:124:0x02dd  */
                    /* JADX WARN: Removed duplicated region for block: B:126:0x02e0  */
                    /* JADX WARN: Removed duplicated region for block: B:127:0x02e2  */
                    /* JADX WARN: Removed duplicated region for block: B:18:0x003b  */
                    /* JADX WARN: Removed duplicated region for block: B:21:0x004b A[Catch: all -> 0x0035, TRY_ENTER, TryCatch #13 {all -> 0x0035, blocks: (B:5:0x0019, B:7:0x001d, B:9:0x0023, B:21:0x004b, B:23:0x0058, B:24:0x005c, B:29:0x0092, B:30:0x0099, B:36:0x00a9, B:14:0x002d), top: B:183:0x0019 }] */
                    /* JADX WARN: Removed duplicated region for block: B:26:0x0086 A[Catch: all -> 0x040d, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x040d, blocks: (B:3:0x0015, B:26:0x0086, B:37:0x00b5, B:38:0x00c2), top: B:172:0x0015 }] */
                    /* JADX WARN: Removed duplicated region for block: B:74:0x0203  */
                    /* JADX WARN: Removed duplicated region for block: B:79:0x0229 A[Catch: all -> 0x040b, TryCatch #5 {all -> 0x040b, blocks: (B:57:0x015f, B:58:0x0162, B:60:0x0173, B:63:0x017b, B:65:0x01f4, B:75:0x0204, B:77:0x0219, B:79:0x0229, B:81:0x0230, B:83:0x023b, B:85:0x0241, B:93:0x025d, B:92:0x025a, B:73:0x0202, B:72:0x01ff, B:103:0x026f, B:100:0x0269, B:99:0x0266, B:76:0x020a, B:64:0x0198, B:89:0x0255, B:69:0x01fa), top: B:171:0x00b5, inners: #10, #14, #16, #20 }] */
                    /* JADX WARN: Removed duplicated region for block: B:80:0x022e  */
                    /* JADX WARN: Removed duplicated region for block: B:83:0x023b A[Catch: all -> 0x040b, TryCatch #5 {all -> 0x040b, blocks: (B:57:0x015f, B:58:0x0162, B:60:0x0173, B:63:0x017b, B:65:0x01f4, B:75:0x0204, B:77:0x0219, B:79:0x0229, B:81:0x0230, B:83:0x023b, B:85:0x0241, B:93:0x025d, B:92:0x025a, B:73:0x0202, B:72:0x01ff, B:103:0x026f, B:100:0x0269, B:99:0x0266, B:76:0x020a, B:64:0x0198, B:89:0x0255, B:69:0x01fa), top: B:171:0x00b5, inners: #10, #14, #16, #20 }] */
                    /* JADX WARN: Removed duplicated region for block: B:84:0x0240  */
                    /* JADX WARN: Type inference failed for: r14v10, types: [int] */
                    /* JADX WARN: Type inference failed for: r14v11 */
                    /* JADX WARN: Type inference failed for: r14v5 */
                    /* JADX WARN: Type inference failed for: r14v6 */
                    /* JADX WARN: Type inference failed for: r14v7 */
                    /* JADX WARN: Type inference failed for: r14v8 */
                    /* JADX WARN: Type inference failed for: r14v9 */
                    /* JADX WARN: Type inference failed for: r1v50, types: [ains] */
                    /* JADX WARN: Type inference failed for: r20v0 */
                    /* JADX WARN: Type inference failed for: r20v1 */
                    /* JADX WARN: Type inference failed for: r20v2 */
                    @Override // defpackage.ejvr
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object apply(Object obj) throws Throwable {
                        eieu eieuVar;
                        Throwable th;
                        acwv acvtVar;
                        Object obj2;
                        oqr oqrVar2;
                        boolean z;
                        Throwable th2;
                        acwb acwbVar2;
                        ?? r20;
                        List listC;
                        aewb aewbVar;
                        int iH;
                        boolean z2;
                        ?? r14;
                        crku crkuVar = (crku) obj;
                        acwu acwuVar = this.a;
                        acwx acwxVar2 = acwuVar.e;
                        acwxVar2.e();
                        eieu eieuVarK2 = eiiy.k("ConversationListDataSources#query");
                        oqr oqrVar3 = oqrVar;
                        try {
                            if (acwxVar2.u) {
                                try {
                                    eiju eijuVar = acwxVar2.y;
                                    if (eijuVar != null && eijuVar.isDone()) {
                                        try {
                                            acvtVar = (acwv) eork.q(eijuVar);
                                        } catch (IllegalStateException | ExecutionException e) {
                                            acwx.a.s("Errors in getting firstLoadInitialQuery future", e);
                                        }
                                        acwb acwbVar3 = acwbVar;
                                        if (acvtVar != null) {
                                        }
                                        z = false;
                                        eieuVar.close();
                                        if (!acvtVar.d()) {
                                        }
                                        return obj2;
                                    }
                                    acvtVar = null;
                                    acwb acwbVar32 = acwbVar;
                                    if (acvtVar != null) {
                                        acwx acwxVar3 = acwuVar.e;
                                        obj2 = null;
                                        eiju eijuVar2 = acwxVar3.y;
                                        if (acwxVar3.u && eijuVar2 != null) {
                                            acwx.a.p("Prefetch pending - waiting for it");
                                            try {
                                                acvtVar = (acwv) dqle.a(eijuVar2);
                                                eieuVar = eieuVarK2;
                                                oqrVar2 = oqrVar3;
                                            } catch (InterruptedException | ExecutionException e2) {
                                                cqbd cqbdVarE = acwx.a.e();
                                                cqbdVarE.I(e2);
                                                cqbdVarE.r();
                                            }
                                        }
                                        try {
                                            acwx acwxVar4 = acwuVar.e;
                                            SuperSortLabel superSortLabel = (SuperSortLabel) acwxVar4.m.get();
                                            acwxVar4.e();
                                            try {
                                                eieu eieuVarK3 = eiiy.k("queryList");
                                                int i2 = i;
                                                if (acwbVar32 == null) {
                                                    try {
                                                        adms admsVar = acwxVar4.n;
                                                        eieuVar = eieuVarK2;
                                                        try {
                                                            cdpg cdpgVar = acwxVar4.l;
                                                            oqrVar2 = oqrVar3;
                                                            try {
                                                                dqpi dqpiVar = acwuVar.d;
                                                                Map map = acwxVar4.A;
                                                                acwbVar2 = acwbVar32;
                                                                CancellationSignal cancellationSignal = acwuVar.c;
                                                                r20 = "N/A";
                                                                adms.d("queryFirstPage", cdpgVar, superSortLabel);
                                                                aewb aewbVarB = admsVar.b(cdpgVar, superSortLabel);
                                                                afcy afcyVarG = afcz.g();
                                                                afcyVarG.d(i2);
                                                                afcyVarG.e(crkuVar);
                                                                listC = admsVar.c(admsVar.a(aewbVarB.i(afcyVarG.a(), admsVar.b), dqpiVar, cancellationSignal), map, cancellationSignal);
                                                                try {
                                                                    eieuVarK3.close();
                                                                    acwx acwxVar5 = acwuVar.e;
                                                                    aewbVar = (aewb) acwxVar5.n.f.get(superSortLabel);
                                                                    aewbVar.getClass();
                                                                    if (acwbVar2 != null || listC.isEmpty()) {
                                                                        iH = 0;
                                                                    } else {
                                                                        acyx acyxVarK = ((adao) listC.get(0)).k();
                                                                        long jA = agkk.a(acyxVarK.D(), acyxVarK.o());
                                                                        eieu eieuVarK4 = eiiy.k("getPosition");
                                                                        try {
                                                                            afcy afcyVarG2 = afcz.g();
                                                                            afcyVarG2.f(jA);
                                                                            ((admw) afcyVarG2).a = ((adao) listC.get(0)).k().w();
                                                                            afcyVarG2.b(((adao) listC.get(0)).k().af());
                                                                            afcyVarG2.e(crkuVar);
                                                                            afcz afczVarA = afcyVarG2.a();
                                                                            cogw cogwVar = acwxVar5.c;
                                                                            adts adtsVarH = aewbVar.h();
                                                                            crku crkuVar2 = ((admx) afczVarA).f;
                                                                            boolean z3 = ((admx) afczVarA).d;
                                                                            adts adtsVarG = aewb.g(adtsVarH, crkuVar2, z3, cogwVar);
                                                                            aewb.m(adtsVarG, afczVarA, cogwVar);
                                                                            adts adtsVarG2 = aewb.g(adtsVarG, crkuVar2, z3, cogwVar);
                                                                            adtsVarG2.A("HomeScreenQueryBuilder#newInnerQueryAfter");
                                                                            iH = adtsVarG2.b().h();
                                                                            eieuVarK4.close();
                                                                        } finally {
                                                                        }
                                                                    }
                                                                    eieu eieuVarK5 = eiiy.k("getTotalCount");
                                                                    try {
                                                                        adts adtsVarH2 = aewbVar.h();
                                                                        adtsVarH2.A("ConversationListDataSources#query");
                                                                        int iH2 = adtsVarH2.b().h();
                                                                        eieuVarK5.close();
                                                                        cqbd cqbdVarC = acwx.a.c();
                                                                        cqbdVarC.I("loadInitial, prefetch not finished");
                                                                        cqbdVarC.A("key", acwbVar2 == null ? acwbVar2.b() : r20);
                                                                        cqbdVarC.y("total", iH2);
                                                                        cqbdVarC.y("position", iH);
                                                                        cqbdVarC.y("returned list size", listC == null ? listC.size() : 0);
                                                                        cqbdVarC.r();
                                                                        z = false;
                                                                        acwuVar.e.t = false;
                                                                        acvtVar = new acvt(listC, iH, iH2, false);
                                                                    } finally {
                                                                    }
                                                                } catch (dqwt unused) {
                                                                    z = false;
                                                                    cqbd cqbdVarD = acwx.a.d();
                                                                    cqbdVarD.I("Inflight query was cancelled, due to invalidation.");
                                                                    cqbdVarD.r();
                                                                    int i3 = ekgb.d;
                                                                    acvtVar = new acvt(ekoe.a, -1, -1, true);
                                                                    eieuVar.close();
                                                                    if (!acvtVar.d()) {
                                                                    }
                                                                    return obj2;
                                                                }
                                                            } catch (Throwable th3) {
                                                                th = th3;
                                                                th2 = th;
                                                                z = false;
                                                                try {
                                                                    eieuVarK3.close();
                                                                    throw th2;
                                                                } catch (Throwable th4) {
                                                                    try {
                                                                        th2.addSuppressed(th4);
                                                                        throw th2;
                                                                    } catch (dqwt unused2) {
                                                                        cqbd cqbdVarD2 = acwx.a.d();
                                                                        cqbdVarD2.I("Inflight query was cancelled, due to invalidation.");
                                                                        cqbdVarD2.r();
                                                                        int i32 = ekgb.d;
                                                                        acvtVar = new acvt(ekoe.a, -1, -1, true);
                                                                        eieuVar.close();
                                                                        if (!acvtVar.d()) {
                                                                        }
                                                                        return obj2;
                                                                    }
                                                                }
                                                            }
                                                        } catch (Throwable th5) {
                                                            th = th5;
                                                            oqrVar2 = oqrVar3;
                                                            th2 = th;
                                                            z = false;
                                                            eieuVarK3.close();
                                                            throw th2;
                                                        }
                                                    } catch (Throwable th6) {
                                                        th = th6;
                                                        eieuVar = eieuVarK2;
                                                    }
                                                } else {
                                                    eieuVar = eieuVarK2;
                                                    oqrVar2 = oqrVar3;
                                                    acwbVar2 = acwbVar32;
                                                    r20 = "N/A";
                                                    try {
                                                        afcy afcyVarG3 = afcz.g();
                                                        afcyVarG3.f(acwx.a(acwbVar2));
                                                        ((admw) afcyVarG3).a = acwbVar2.b();
                                                        afcyVarG3.b(acwbVar2.d());
                                                        afcyVarG3.d(i2);
                                                        afcyVarG3.e(crkuVar);
                                                        afcz afczVarA2 = afcyVarG3.a();
                                                        adms admsVar2 = acwxVar4.n;
                                                        cdpg cdpgVar2 = acwxVar4.l;
                                                        dqpi dqpiVar2 = acwuVar.d;
                                                        Map map2 = acwxVar4.A;
                                                        CancellationSignal cancellationSignal2 = acwuVar.c;
                                                        adms.d("queryPagesAround", cdpgVar2, superSortLabel);
                                                        listC = admsVar2.c(admsVar2.a(admsVar2.b(cdpgVar2, superSortLabel).k(afczVarA2, admsVar2.b), dqpiVar2, cancellationSignal2), map2, cancellationSignal2);
                                                        eieuVarK3.close();
                                                        acwx acwxVar52 = acwuVar.e;
                                                        aewbVar = (aewb) acwxVar52.n.f.get(superSortLabel);
                                                        aewbVar.getClass();
                                                        if (acwbVar2 != null) {
                                                            iH = 0;
                                                            eieu eieuVarK52 = eiiy.k("getTotalCount");
                                                            adts adtsVarH22 = aewbVar.h();
                                                            adtsVarH22.A("ConversationListDataSources#query");
                                                            int iH22 = adtsVarH22.b().h();
                                                            eieuVarK52.close();
                                                            cqbd cqbdVarC2 = acwx.a.c();
                                                            cqbdVarC2.I("loadInitial, prefetch not finished");
                                                            cqbdVarC2.A("key", acwbVar2 == null ? acwbVar2.b() : r20);
                                                            cqbdVarC2.y("total", iH22);
                                                            cqbdVarC2.y("position", iH);
                                                            cqbdVarC2.y("returned list size", listC == null ? listC.size() : 0);
                                                            cqbdVarC2.r();
                                                            z = false;
                                                            acwuVar.e.t = false;
                                                            acvtVar = new acvt(listC, iH, iH22, false);
                                                        }
                                                    } catch (Throwable th7) {
                                                        z = false;
                                                        th2 = th7;
                                                        eieuVarK3.close();
                                                        throw th2;
                                                    }
                                                }
                                            } catch (dqwt unused3) {
                                                eieuVar = eieuVarK2;
                                                oqrVar2 = oqrVar3;
                                            }
                                            eieuVar.close();
                                            if (!acvtVar.d()) {
                                                final int iB = acvtVar.b();
                                                int iA = acvtVar.a();
                                                int size = (iB - acvtVar.c().size()) - iA;
                                                if (acvtVar.c().isEmpty() && (iA > 0 || size > 0)) {
                                                    acwx acwxVar6 = acwuVar.e;
                                                    boolean zB = ((SuperSortLabel) acwxVar6.m.get()).b();
                                                    if (iA <= 0 || size <= 0) {
                                                        if (iA > 0 || size <= 0) {
                                                            if (iA > 0) {
                                                                z2 = zB;
                                                            } else if (zB) {
                                                                r14 = 3;
                                                            } else {
                                                                z2 = z;
                                                            }
                                                            r14 = iA <= 0 ? 4 : z2 ? 6 : 7;
                                                        } else {
                                                            r14 = 1;
                                                        }
                                                        ((ains) acwxVar6.h.b()).e("Bugle.ConvList.Paging3Error.Count", r14);
                                                        acwuVar.c();
                                                        cqbd cqbdVarC3 = acwx.a.c();
                                                        cqbdVarC3.I("invalidate data source due to convList paging 3 error");
                                                        cqbdVarC3.A("loadingStatus", acwxVar6.w);
                                                        cqbdVarC3.r();
                                                    } else if (zB) {
                                                        r14 = z;
                                                        ((ains) acwxVar6.h.b()).e("Bugle.ConvList.Paging3Error.Count", r14);
                                                        acwuVar.c();
                                                        cqbd cqbdVarC32 = acwx.a.c();
                                                        cqbdVarC32.I("invalidate data source due to convList paging 3 error");
                                                        cqbdVarC32.A("loadingStatus", acwxVar6.w);
                                                        cqbdVarC32.r();
                                                    } else {
                                                        zB = z;
                                                        if (iA > 0) {
                                                            if (iA > 0) {
                                                            }
                                                            if (iA <= 0) {
                                                            }
                                                            ((ains) acwxVar6.h.b()).e("Bugle.ConvList.Paging3Error.Count", r14);
                                                            acwuVar.c();
                                                            cqbd cqbdVarC322 = acwx.a.c();
                                                            cqbdVarC322.I("invalidate data source due to convList paging 3 error");
                                                            cqbdVarC322.A("loadingStatus", acwxVar6.w);
                                                            cqbdVarC322.r();
                                                        }
                                                    }
                                                } else if (size >= 0 || size == Integer.MIN_VALUE) {
                                                    acwx acwxVar7 = acwuVar.e;
                                                    acwxVar7.v = true;
                                                    acwxVar7.w = acww.FINISHED;
                                                    try {
                                                        List listC2 = acvtVar.c();
                                                        oqw oqwVar = ((oqv) oqrVar2).b;
                                                        ((oqv) oqrVar2).a.w(new opl(listC2, oqwVar.f(listC2), oqwVar.e(listC2), iA, (iB - listC2.size()) - iA));
                                                        acwx acwxVar8 = acwuVar.e;
                                                        if (acwxVar8.u) {
                                                            acwxVar8.u = false;
                                                            ajfo ajfoVar = acwxVar8.d;
                                                            ajfoVar.b(new dzfh("Conversation list data loaded"));
                                                            ajfoVar.e(ajfo.q);
                                                            final adaw adawVar = acwxVar8.e;
                                                            final cdpg cdpgVar3 = cdpg.HOME;
                                                            Runnable runnable = new Runnable() { // from class: adau
                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    adaw adawVar2 = adawVar;
                                                                    if (!((ajhd) adawVar2.g.b()).Y()) {
                                                                        adaw.e.m("Clearcut loggings are disabled.");
                                                                        return;
                                                                    }
                                                                    cdpg cdpgVar4 = cdpgVar3;
                                                                    aill aillVar = (aill) adawVar2.h.b();
                                                                    ellg ellgVar = (ellg) ellh.a.createBuilder();
                                                                    ellf ellfVar = ellf.BUGLE_PERFORMANCE;
                                                                    ellgVar.copyOnWrite();
                                                                    ellh ellhVar = (ellh) ellgVar.instance;
                                                                    ellhVar.j = ellfVar.f11do;
                                                                    ellhVar.b |= 1;
                                                                    elrc elrcVar = (elrc) elrd.a.createBuilder();
                                                                    elrcVar.copyOnWrite();
                                                                    elrd elrdVar = (elrd) elrcVar.instance;
                                                                    elrdVar.c = 5;
                                                                    elrdVar.b |= 1;
                                                                    int i4 = true != cdpgVar4.b() ? 3 : 2;
                                                                    int i5 = iB;
                                                                    elrcVar.copyOnWrite();
                                                                    elrd elrdVar2 = (elrd) elrcVar.instance;
                                                                    elrdVar2.d = i4 - 1;
                                                                    elrdVar2.b |= 2;
                                                                    elrcVar.copyOnWrite();
                                                                    elrd elrdVar3 = (elrd) elrcVar.instance;
                                                                    elrdVar3.b |= 8;
                                                                    elrdVar3.e = i5;
                                                                    ellgVar.copyOnWrite();
                                                                    ellh ellhVar2 = (ellh) ellgVar.instance;
                                                                    elrd elrdVar4 = (elrd) elrcVar.build();
                                                                    elrdVar4.getClass();
                                                                    ellhVar2.n = elrdVar4;
                                                                    ellhVar2.b |= 16;
                                                                    aillVar.j(ellgVar);
                                                                }
                                                            };
                                                            eosc eoscVar = adawVar.f;
                                                            eijx.f(runnable, eoscVar);
                                                            eijx.f(new Runnable() { // from class: adat
                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    crqv crqvVar = (crqv) adawVar.i.b();
                                                                    int iD = crqvVar.d("max_conversation_count", 0);
                                                                    int i4 = iB;
                                                                    if (i4 > iD) {
                                                                        crqvVar.j("max_conversation_count", i4);
                                                                    }
                                                                }
                                                            }, eoscVar);
                                                            ((ains) acwxVar8.i.b()).e("Bugle.ConvList.InitialLoadSource.Count", !acwxVar8.t ? 1 : 0);
                                                        }
                                                    } catch (RuntimeException e3) {
                                                        acwx acwxVar9 = acwuVar.e;
                                                        fcsu fcsuVar = acwxVar9.k;
                                                        if (!((Optional) fcsuVar.b()).isPresent()) {
                                                            ((ains) acwxVar9.h.b()).e("Bugle.ConvList.OnResultError.Count", !acwxVar9.t ? 1 : 0);
                                                            throw e3;
                                                        }
                                                        ((cdvn) ((Optional) fcsuVar.b()).get()).c();
                                                        cqbd cqbdVarC4 = acwx.a.c();
                                                        cqbdVarC4.I("invalidate data source after wiping out nudges");
                                                        cqbdVarC4.A("loadingStatus", acwxVar9.w);
                                                        cqbdVarC4.r();
                                                        acwxVar9.s.c();
                                                    }
                                                } else {
                                                    acwx acwxVar10 = acwuVar.e;
                                                    ((ains) acwxVar10.h.b()).e("Bugle.ConvList.Paging3Error.Count", true != ((SuperSortLabel) acwxVar10.m.get()).b() ? 10 : 9);
                                                    acwuVar.c();
                                                    cqbd cqbdVarC5 = acwx.a.c();
                                                    cqbdVarC5.I("invalidate data source in convList paging 3 error");
                                                    cqbdVarC5.A("loadingStatus", acwxVar10.w);
                                                    cqbdVarC5.r();
                                                }
                                            }
                                            return obj2;
                                        } catch (Throwable th8) {
                                            th = th8;
                                            th = th;
                                            eieuVar.close();
                                            throw th;
                                        }
                                    }
                                    cqbd cqbdVarC6 = acwx.a.c();
                                    cqbdVarC6.I("loadInitial, prefetch finished");
                                    cqbdVarC6.A("key", acwbVar32 != null ? acwbVar32.b() : "N/A");
                                    cqbdVarC6.y("total", acvtVar.b());
                                    cqbdVarC6.y("position", acvtVar.a());
                                    cqbdVarC6.y("returned list size", acvtVar.c().size());
                                    cqbdVarC6.r();
                                    acwuVar.e.t = true;
                                    eieuVar = eieuVarK2;
                                    oqrVar2 = oqrVar3;
                                    obj2 = null;
                                    z = false;
                                    eieuVar.close();
                                    if (!acvtVar.d()) {
                                    }
                                    return obj2;
                                } catch (Throwable th9) {
                                    th = th9;
                                    eieuVar = eieuVarK2;
                                }
                            }
                        } catch (Throwable th10) {
                            th = th10;
                            eieuVar = eieuVarK2;
                        }
                        try {
                            eieuVar.close();
                            throw th;
                        } catch (Throwable th11) {
                            th.addSuppressed(th11);
                            throw th;
                        }
                    }
                }, acwxVar.g);
                eieuVarK.b(eijuVarH);
                auvh.h(eijuVarH);
                eieuVarK.close();
                eiehVarC.close();
            } finally {
            }
        } catch (Throwable th) {
            try {
                eiehVarC.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j() {
        this.c.cancel();
        super.c();
    }
}
