package defpackage;

import android.content.Context;
import android.os.BatteryManager;
import com.google.common.util.concurrent.ListenableFuture;
import j$.time.Instant;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class ciph implements ehwh {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/rcs/groups/mmsgroupupgrade/MmsGroupUpgradeSynclet");
    public final fcsu b;
    public final ains c;
    public final crnp d;
    public final ecjh e;
    public final cogw f;
    public final fcsu g;
    public final fcsu h;
    public final fctc i;
    private final fdjx j;
    private final fcyh k;
    private final cinr l;
    private final aofc m;
    private final fcsu n;
    private final cqba o;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ciph(fdjx fdjxVar, fcyh fcyhVar, cqba cqbaVar, cinr cinrVar, fcsu fcsuVar, final Context context, ains ainsVar, crnp crnpVar, aofc aofcVar, ecjh ecjhVar, cogw cogwVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4) {
        fdjxVar.getClass();
        fcyhVar.getClass();
        cqbaVar.getClass();
        cinrVar.getClass();
        fcsuVar.getClass();
        context.getClass();
        ainsVar.getClass();
        crnpVar.getClass();
        aofcVar.getClass();
        ecjhVar.getClass();
        cogwVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        this.j = fdjxVar;
        this.k = fcyhVar;
        this.o = cqbaVar;
        this.l = cinrVar;
        this.b = fcsuVar;
        this.c = ainsVar;
        this.d = crnpVar;
        this.m = aofcVar;
        this.e = ecjhVar;
        this.f = cogwVar;
        this.n = fcsuVar2;
        this.g = fcsuVar3;
        this.h = fcsuVar4;
        this.i = fctd.a(new fdae() { // from class: cior
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                Object systemService = context.getSystemService("batterymanager");
                systemService.getClass();
                return (BatteryManager) systemService;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // defpackage.ehwh
    public final /* bridge */ /* synthetic */ ListenableFuture a() throws IOException {
        eieu eieuVarH = eiiy.h("MmsGroupUpgradeSynclet#sync");
        try {
            eiju eijuVarC = auvw.c(this.j, fcyi.a, fdjz.a, new cipg(this, null));
            fczl.a(eieuVarH, null);
            return eijuVarC;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x012a, code lost:
    
        if (r13 == r1) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        cioz ciozVar;
        if (fcxyVar instanceof cioz) {
            ciozVar = (cioz) fcxyVar;
            int i = ciozVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ciozVar.c = i - Integer.MIN_VALUE;
            } else {
                ciozVar = new cioz(this, fcxyVar);
            }
        }
        Object objA = ciozVar.a;
        Object obj = fcyl.a;
        int i2 = ciozVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            ciozVar.c = 1;
            objA = fdin.a(eicg.a(this.k), new cipd(null, this), ciozVar);
            if (objA != obj) {
            }
            return obj;
        }
        if (i2 == 1) {
            fctl.b(objA);
        } else {
            if (i2 == 2) {
                fctl.b(objA);
                if (((Boolean) objA).booleanValue()) {
                    ekrw ekrwVarH = a.h();
                    ekrwVarH.X(eksq.a, "BugleGroupManagement");
                    ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/rcs/groups/mmsgroupupgrade/MmsGroupUpgradeSynclet", "doSyncInTrace", 143, "MmsGroupUpgradeSynclet.kt")).q("RCS is not available, skip MMS group upgrade.");
                    return ciow.a;
                }
                ciozVar.c = 3;
                objA = fdin.a(eicg.a(this.k), new cipc(null, this), ciozVar);
                if (objA != obj) {
                    if (!((Boolean) objA).booleanValue()) {
                    }
                }
                return obj;
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objA);
                int iIntValue = ((Number) objA).intValue();
                ekrw ekrwVarH2 = a.h();
                ekrwVarH2.X(eksq.a, "BugleGroupManagement");
                ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/rcs/groups/mmsgroupupgrade/MmsGroupUpgradeSynclet", "doSyncInTrace", 154, "MmsGroupUpgradeSynclet.kt")).r("Finishing upgradeEligibleMmsGroups, numUpgraded=%d", iIntValue);
                return new ciox(iIntValue);
            }
            fctl.b(objA);
            if (!((Boolean) objA).booleanValue()) {
                ekrw ekrwVarH3 = a.h();
                ekrwVarH3.X(eksq.a, "BugleGroupManagement");
                ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/shared/rcs/groups/mmsgroupupgrade/MmsGroupUpgradeSynclet", "doSyncInTrace", 148, "MmsGroupUpgradeSynclet.kt")).q("Battery is low, skip MMS group upgrade.");
                return ciou.a;
            }
            ekrw ekrwVarH4 = a.h();
            ekrwVarH4.X(eksq.a, "BugleGroupManagement");
            ((ekrd) ekrwVarH4.h("com/google/android/apps/messaging/shared/rcs/groups/mmsgroupupgrade/MmsGroupUpgradeSynclet", "doSyncInTrace", 152, "MmsGroupUpgradeSynclet.kt")).q("Starting upgradeEligibleMmsGroups.");
            cinr cinrVar = this.l;
            ciozVar.c = 4;
            objA = cinrVar.a(ciozVar);
        }
        if (!((Boolean) objA).booleanValue()) {
            ekrw ekrwVarH5 = a.h();
            ekrwVarH5.X(eksq.a, "BugleGroupManagement");
            ((ekrd) ekrwVarH5.h("com/google/android/apps/messaging/shared/rcs/groups/mmsgroupupgrade/MmsGroupUpgradeSynclet", "doSyncInTrace", 133, "MmsGroupUpgradeSynclet.kt")).q("GM is not the default SMS app, skip MMS group upgrade.");
            return ciov.a;
        }
        if (this.o.a) {
            ekrw ekrwVarH6 = a.h();
            ekrwVarH6.X(eksq.a, "BugleGroupManagement");
            ((ekrd) ekrwVarH6.h("com/google/android/apps/messaging/shared/rcs/groups/mmsgroupupgrade/MmsGroupUpgradeSynclet", "doSyncInTrace", 138, "MmsGroupUpgradeSynclet.kt")).q("App is not background, skip MMS group upgrade.");
            return ciot.a;
        }
        ciozVar.c = 2;
        objA = e(ciozVar);
        if (objA != obj) {
            if (((Boolean) objA).booleanValue()) {
            }
        }
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) throws Throwable {
        cipa cipaVar;
        if (fcxyVar instanceof cipa) {
            cipaVar = (cipa) fcxyVar;
            int i = cipaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cipaVar.c = i - Integer.MIN_VALUE;
            } else {
                cipaVar = new cipa(this, fcxyVar);
            }
        }
        Object objC = cipaVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cipaVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            ListenableFuture listenableFutureA = this.e.a();
            listenableFutureA.getClass();
            cipaVar.c = 1;
            objC = fdxs.c(listenableFutureA, cipaVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        evvp evvpVar = ((cipj) objC).d;
        if (evvpVar == null) {
            evvpVar = evvp.a;
        }
        evvpVar.getClass();
        fcsu fcsuVar = this.n;
        Instant instantD = evxd.d(evvpVar);
        Object objB = fcsuVar.b();
        objB.getClass();
        return Boolean.valueOf(instantD.plus(eoob.f(((Number) objB).longValue())).isBefore(this.f.f()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fcxy fcxyVar) throws Throwable {
        cipb cipbVar;
        int i;
        if (fcxyVar instanceof cipb) {
            cipbVar = (cipb) fcxyVar;
            int i2 = cipbVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cipbVar.d = i2 - Integer.MIN_VALUE;
            } else {
                cipbVar = new cipb(this, fcxyVar);
            }
        }
        Object objC = cipbVar.b;
        fcyl fcylVar = fcyl.a;
        int i3 = cipbVar.d;
        if (i3 == 0) {
            fctl.b(objC);
            ListenableFuture listenableFutureA = this.e.a();
            listenableFutureA.getClass();
            cipbVar.d = 1;
            objC = fdxs.c(listenableFutureA, cipbVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = cipbVar.a;
            fctl.b(objC);
            return new Integer(i);
        }
        fctl.b(objC);
        final int i4 = ((cipj) objC).c + 1;
        ecjh ecjhVar = this.e;
        fdap fdapVar = new fdap() { // from class: cioo
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                cipi cipiVar = (cipi) obj;
                cipiVar.copyOnWrite();
                cipj cipjVar = (cipj) cipiVar.instance;
                cipj cipjVar2 = cipj.a;
                cipjVar.b |= 1;
                cipjVar.c = i4;
                return fctx.a;
            }
        };
        cipbVar.a = i4;
        cipbVar.d = 2;
        if (crrj.b(ecjhVar, fdapVar, cipbVar) != fcylVar) {
            i = i4;
            return new Integer(i);
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v8, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004f, code lost:
    
        if (r7 != r1) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0088, code lost:
    
        if (r7 != r1) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0098, code lost:
    
        return r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0088 -> B:28:0x008a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fcxy fcxyVar) throws Throwable {
        cipe cipeVar;
        Iterator it;
        if (fcxyVar instanceof cipe) {
            cipeVar = (cipe) fcxyVar;
            int i = cipeVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cipeVar.d = i - Integer.MIN_VALUE;
            } else {
                cipeVar = new cipe(this, fcxyVar);
            }
        }
        Object objC = cipeVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cipeVar.d;
        boolean z = false;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarB = this.m.a().b();
            eijuVarB.getClass();
            cipeVar.d = 1;
            objC = fdxs.c(eijuVarB, cipeVar);
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj = cipeVar.a;
                fctl.b(objC);
                Iterator it2 = obj;
                it = it2;
                if (((aoio) objC).a()) {
                    z = true;
                } else if (it.hasNext()) {
                    eiju eijuVarB2 = ((aoer) it.next()).f().b();
                    eijuVarB2.getClass();
                    cipeVar.a = it;
                    cipeVar.d = 2;
                    objC = fdxs.c(eijuVarB2, cipeVar);
                    it2 = it;
                }
                return Boolean.valueOf(z);
            }
            fctl.b(objC);
        }
        objC.getClass();
        Iterable iterable = (Iterable) objC;
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            it = iterable.iterator();
            if (it.hasNext()) {
            }
        }
        return Boolean.valueOf(z);
    }
}
