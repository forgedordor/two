package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import j$.time.Duration;
import j$.util.function.Function$CC;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bvpu implements ehwh {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/datamodel/ditto/settings/RemoveStalePairingsSynclet");
    private final fdjx b;
    private final fcsu c;
    private final fcsu d;
    private final fcsu e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bvpu(fdjx fdjxVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3) {
        fdjxVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        this.b = fdjxVar;
        this.c = fcsuVar;
        this.d = fcsuVar2;
        this.e = fcsuVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehwh
    public final ListenableFuture a() {
        return auvw.c(this.b, fcyi.a, fdjz.a, new bvpt(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v14, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        bvps bvpsVar;
        ekqh it;
        if (fcxyVar instanceof bvps) {
            bvpsVar = (bvps) fcxyVar;
            int i = bvpsVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bvpsVar.c = i - Integer.MIN_VALUE;
            } else {
                bvpsVar = new bvps(this, fcxyVar);
            }
        }
        Object obj = bvpsVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bvpsVar.c;
        int i3 = 1;
        if (i2 == 0) {
            fctl.b(obj);
            ekrg ekrgVar = a;
            ekrw ekrwVarH = ekrgVar.h();
            ekrwVarH.X(eksq.a, "BugleDitto");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/RemoveStalePairingsSynclet", "removeStaleDesktops", 33, "RemoveStalePairingsSynclet.kt")).t("%s starting.", "RemoveStalePairingsSynclet");
            bvkr bvkrVar = (bvkr) this.c.b();
            eieu eieuVarK = eiiy.k("DittoDesktops#getStaleDesktops");
            try {
                final long epochMilli = bvkrVar.e.f().toEpochMilli() - Duration.ofDays(((Long) bvkrVar.h.b()).longValue()).toMillis();
                bozw bozwVarA = bpab.a();
                bozwVarA.A("getStaleDesktops");
                bozwVarA.f(new Function() { // from class: bvki
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj2) {
                        bpaa bpaaVar = (bpaa) obj2;
                        cqce cqceVar = bvkr.a;
                        int iIntValue = bpab.c().intValue();
                        if (iIntValue < 59870) {
                            dqru.x("creation_time", iIntValue);
                        }
                        bpaaVar.ap(new dqty("desktop.creation_time", 10, Long.valueOf(epochMilli)));
                        return bpaaVar;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                bozwVarA.f(new Function() { // from class: bvkj
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj2) {
                        bpaa bpaaVar = (bpaa) obj2;
                        cqce cqceVar = bvkr.a;
                        bpaaVar.ap(new dqty("desktop.last_connection_time", 10, Long.valueOf(epochMilli)));
                        return bpaaVar;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                ekgb ekgbVarK = bvkrVar.k(bozwVarA.b().z());
                eieuVarK.close();
                ekrw ekrwVarH2 = ekrgVar.h();
                ekrwVarH2.X(eksq.a, "BugleDitto");
                ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/RemoveStalePairingsSynclet", "removeStaleDesktops", 36, "RemoveStalePairingsSynclet.kt")).B("%s removing %s stale desktops.", "RemoveStalePairingsSynclet", ((ekoe) ekgbVarK).c);
                it = ekgbVarK.iterator();
                it.getClass();
            } finally {
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = bvpsVar.d;
            fctl.b(obj);
        }
        while (it.hasNext()) {
            bvix bvixVar = (bvix) it.next();
            bvixVar.getClass();
            bvpsVar.d = (ekfx) it;
            bvpsVar.c = i3;
            String str = bvixVar.c().b;
            ((bvio) this.d.b()).r(str, 26);
            ekrg ekrgVar2 = a;
            ekrw ekrwVarH3 = ekrgVar2.h();
            ekrz ekrzVar = eksq.a;
            ekrwVarH3.X(ekrzVar, "BugleDitto");
            ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/RemoveStalePairingsSynclet", "removeDesktop", 50, "RemoveStalePairingsSynclet.kt")).D("%s deleting stale %s desktop from ditto desktops.", "RemoveStalePairingsSynclet", true != fdbq.f(bvixVar.c().a.d, "GDitto") ? "QR'" : "GAIA");
            if (!((bvkr) this.c.b()).s(bvixVar.c())) {
                ekrw ekrwVarJ = ekrgVar2.j();
                ekrwVarJ.X(ekrzVar, "BugleDitto");
                ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/RemoveStalePairingsSynclet", "removeDesktop", 67, "RemoveStalePairingsSynclet.kt")).D("%s failed to delete stale desktop id:%s from ditto desktops.", "RemoveStalePairingsSynclet", str);
            }
            fcsu fcsuVar = this.e;
            if (((bviy) fcsuVar.b()).b(bvixVar.d())) {
                ((bviy) fcsuVar.b()).a();
            }
            if (fctx.a == fcylVar) {
                return fcylVar;
            }
            i3 = 1;
        }
        ekrw ekrwVarH4 = a.h();
        ekrwVarH4.X(eksq.a, "BugleDitto");
        ((ekrd) ekrwVarH4.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/RemoveStalePairingsSynclet", "removeStaleDesktops", 40, "RemoveStalePairingsSynclet.kt")).t("%s complete.", "RemoveStalePairingsSynclet");
        return fctx.a;
    }
}
