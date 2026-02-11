package defpackage;

import j$.time.Instant;
import java.util.logging.Level;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ajee extends fcyz implements fdat {
    int a;
    final /* synthetic */ ajef b;
    final /* synthetic */ Instant c;
    final /* synthetic */ int d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ajee(ajef ajefVar, int i, Instant instant, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = ajefVar;
        this.d = i;
        this.c = instant;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ajee) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0052, code lost:
    
        if (r5.a(r2, r4) == r0) goto L17;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            if (i == 1) {
            }
            ((ekrd) ajef.a.a(Level.INFO).h("com/google/android/apps/messaging/shared/analytics/screen/ScreenFirstVisitLoggerImpl$logEventsOnFirstScreenVisit$1", "invokeSuspend", 40, "ScreenFirstVisitLoggerImpl.kt")).t("All logging tasks for first visit completed at screen: %s", aiuk.a(this.d));
            return fctx.a;
        }
        eiju eijuVarK = ((aiul) this.b.d.b()).k(this.d, this.c);
        this.a = 1;
        obj = fdxs.c(eijuVarK, this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        if (!((Boolean) obj).booleanValue()) {
            return fctx.a;
        }
        ajef ajefVar = this.b;
        ajei ajeiVar = (ajei) ajefVar.c.b();
        int i2 = this.d;
        ajeiVar.a(i2, this.c);
        aixr aixrVar = (aixr) ajefVar.b.b();
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new ajee(this.b, this.d, this.c, fcxyVar);
    }
}
