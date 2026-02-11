package defpackage;

import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class amqy extends fcyz implements fdat {
    int a;
    final /* synthetic */ long b;
    final /* synthetic */ amqj c;
    final /* synthetic */ amqz d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public amqy(long j, amqj amqjVar, amqz amqzVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = j;
        this.c = amqjVar;
        this.d = amqzVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((amqy) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x005b, code lost:
    
        if (r2.a(r1, r11) == r0) goto L13;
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
            amqz amqzVar = this.d;
            final amqj amqjVar = this.c;
            amqzVar.f.c(new Supplier() { // from class: amqx
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Supplier
                public final Object get() {
                    return amqjVar;
                }
            }, "EmergencySessionTimeoutTracker::Notify");
            return fctx.a;
        }
        ekrd ekrdVar = (ekrd) amqz.a.h().h("com/google/android/apps/messaging/shared/api/messaging/message/compose/emergency/session/EmergencySessionTimeoutTracker$scheduleSessionTimeout$1$1", "invokeSuspend", 88, "EmergencySessionTimeoutTracker.kt");
        long j = this.b;
        ekrdVar.I("Scheduling emergency session expiry with delay %s for session %s in conversation %s", new Long(j), this.c, this.d.d);
        this.a = 1;
        if (fdkj.c(j, this) != fcylVar) {
        }
        return fcylVar;
        ekrd ekrdVar2 = (ekrd) amqz.a.h().h("com/google/android/apps/messaging/shared/api/messaging/message/compose/emergency/session/EmergencySessionTimeoutTracker$scheduleSessionTimeout$1$1", "invokeSuspend", 97, "EmergencySessionTimeoutTracker.kt");
        amqj amqjVar2 = this.c;
        amqz amqzVar2 = this.d;
        ekrdVar2.D("Emergency session expired for %s in conversation %s", amqjVar2, amqzVar2.d);
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new amqy(this.b, this.c, this.d, fcxyVar);
    }
}
