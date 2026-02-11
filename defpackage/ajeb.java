package defpackage;

import j$.time.Instant;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ajeb extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ ajec c;
    final /* synthetic */ Instant d;
    final /* synthetic */ int e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ajeb(ajec ajecVar, int i, Instant instant, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = ajecVar;
        this.e = i;
        this.d = instant;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ajeb) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v8, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002e, code lost:
    
        if (r6 != r0) goto L9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006c  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Iterator it;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            eiju eijuVarK = ((aiul) this.c.b.b()).k(this.e, this.d);
            this.b = 1;
            obj = fdxs.c(eijuVarK, this);
        } else {
            if (i != 1) {
                Object obj2 = this.a;
                fctl.b(obj);
                it = obj2;
                while (it.hasNext()) {
                    ajed ajedVar = (ajed) it.next();
                    int i2 = this.e;
                    Instant instant = this.d;
                    this.a = it;
                    this.b = 2;
                    if (ajedVar.a(i2, instant, this) == fcylVar) {
                        return fcylVar;
                    }
                }
                return fctx.a;
            }
            fctl.b(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            ekrw ekrwVarH = ajec.a.h();
            ekrwVarH.X(eksq.a, "Bugle");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/analytics/screen/ScreenFirstVisit$handleIfFirstVisit$1", "invokeSuspend", 41, "ScreenFirstVisit.kt")).t("Calling all listeners for first visit to screen: %s", aiuk.a(this.e));
            it = this.c.c.iterator();
            while (it.hasNext()) {
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new ajeb(this.c, this.e, this.d, fcxyVar);
    }
}
