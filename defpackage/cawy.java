package defpackage;

import j$.time.Duration;
import j$.util.Optional;
import java.util.concurrent.Callable;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cawy extends cayv {
    public static final eksp a = eksp.c("BugleNotifications");
    public final fcsu b;
    public final Optional c;
    private final eosd d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cawy(eosd eosdVar, fcsu fcsuVar, Optional optional) {
        this.d = eosdVar;
        this.b = fcsuVar;
        this.c = optional;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv, defpackage.cazg
    public final caya a() {
        caxz caxzVarL = caya.l();
        ((caxk) caxzVarL).d = Duration.ofSeconds(1L);
        return caxzVarL.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final eieu b() {
        return eiiy.k("UpdateUnreadCounterHandler");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final evuo d() {
        return caxa.a.getParserForType();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv, defpackage.cazg
    public final /* synthetic */ boolean h(evuh evuhVar) {
        return k();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv
    public final /* bridge */ /* synthetic */ eiju j(cayy cayyVar, evuh evuhVar) {
        final caxa caxaVar = (caxa) evuhVar;
        return eijx.g(new Callable() { // from class: cawx
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
            /* JADX WARN: Removed duplicated region for block: B:12:0x004b  */
            @Override // java.util.concurrent.Callable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object call() throws fekk {
                cawy cawyVar = this.a;
                if (cawyVar.k()) {
                    boolean zD = ((crnp) cawyVar.b.b()).d();
                    if (zD) {
                        caxa caxaVar2 = caxaVar;
                        if ((caxaVar2.b & 1) == 0 || !caxaVar2.c) {
                            Optional optional = cawyVar.c;
                            int iA = bxjj.a();
                            ((crah) optional.get()).a(iA);
                            ((eksl) ((eksl) cawy.a.h()).h("com/google/android/apps/messaging/shared/datamodel/workhandlers/UpdateUnreadCounterHandler", "processPendingWorkItemAsync", 86, "UpdateUnreadCounterHandler.java")).r("Set shortcut badge counter to %d", iA);
                        } else {
                            ((crah) cawyVar.c.get()).a(0);
                            ((eksl) ((eksl) cawy.a.h()).h("com/google/android/apps/messaging/shared/datamodel/workhandlers/UpdateUnreadCounterHandler", "processPendingWorkItemAsync", 80, "UpdateUnreadCounterHandler.java")).q("Cleared shortcut badge counter");
                            if (zD) {
                            }
                        }
                    }
                }
                return cbcw.i();
            }
        }, this.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean k() {
        Optional optional = this.c;
        optional.isPresent();
        return fekl.b(((crah) optional.get()).a) && ((crah) optional.get()).b();
    }
}
