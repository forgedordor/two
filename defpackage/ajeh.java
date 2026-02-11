package defpackage;

import j$.time.Instant;
import java.util.logging.Level;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ajeh implements ajed {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/analytics/screen/ScreenFirstVisitLoggingListener");
    private final fcsu b;
    private final fcsu c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ajeh(fcsu fcsuVar, fcsu fcsuVar2) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        this.b = fcsuVar;
        this.c = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.ajed
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(int i, Instant instant, fcxy fcxyVar) throws Throwable {
        ajeg ajegVar;
        if (fcxyVar instanceof ajeg) {
            ajegVar = (ajeg) fcxyVar;
            int i2 = ajegVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ajegVar.c = i2 - Integer.MIN_VALUE;
            } else {
                ajegVar = new ajeg(this, fcxyVar);
            }
        }
        Object obj = ajegVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = ajegVar.c;
        if (i3 == 0) {
            fctl.b(obj);
            ((ajei) this.c.b()).a(i, instant);
            aixr aixrVar = (aixr) this.b.b();
            ajegVar.d = i;
            ajegVar.c = 1;
            if (aixrVar.a(i, ajegVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = ajegVar.d;
            fctl.b(obj);
        }
        ekrd ekrdVar = (ekrd) a.a(Level.INFO).h("com/google/android/apps/messaging/shared/analytics/screen/ScreenFirstVisitLoggingListener", "onFirstVisit", 33, "ScreenFirstVisitLoggingListener.kt");
        if (i == 0) {
            throw null;
        }
        ekrdVar.t("All logging tasks for first visit completed at screen: %s", aiuk.a(i));
        return fctx.a;
    }
}
