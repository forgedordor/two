package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.MessageId;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import j$.time.Duration;
import j$.time.Instant;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class ckdt implements ckdw {
    private final fcyh a;
    private final cogw b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ckdt(fcyh fcyhVar, cogw cogwVar) {
        fcyhVar.getClass();
        cogwVar.getClass();
        this.a = fcyhVar;
        this.b = cogwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(MessageId messageId, fcxy fcxyVar) throws Throwable {
        ckdr ckdrVar;
        if (fcxyVar instanceof ckdr) {
            ckdrVar = (ckdr) fcxyVar;
            int i = ckdrVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ckdrVar.c = i - Integer.MIN_VALUE;
            } else {
                ckdrVar = new ckdr(this, fcxyVar);
            }
        }
        Object objA = ckdrVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ckdrVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            messageId.getClass();
            MessageIdType messageIdTypeC = ((amgc) messageId).c();
            messageIdTypeC.getClass();
            ckdrVar.c = 1;
            objA = fdin.a(eicg.a(this.a), new ckdo(null, messageIdTypeC), ckdrVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        Instant instant = (Instant) objA;
        if (instant != null) {
            return Duration.between(instant, this.b.f());
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.ckdw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ckdu ckduVar, fcxy fcxyVar) throws Throwable {
        ckds ckdsVar;
        if (fcxyVar instanceof ckds) {
            ckdsVar = (ckds) fcxyVar;
            int i = ckdsVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ckdsVar.c = i - Integer.MIN_VALUE;
            } else {
                ckdsVar = new ckds(this, fcxyVar);
            }
        }
        Object objA = ckdsVar.a;
        Object obj = fcyl.a;
        int i2 = ckdsVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            MessageId messageId = ckduVar.a;
            ckdsVar.c = 1;
            objA = a(messageId, ckdsVar);
            if (objA == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        Duration duration = (Duration) objA;
        if (duration == null) {
            duration = Duration.ZERO;
        }
        emvv emvvVar = (emvv) emvw.a.createBuilder();
        emvvVar.getClass();
        enui.b(true, emvvVar);
        duration.getClass();
        enui.c(evxd.a(duration), emvvVar);
        emvx emvxVar = (emvx) emvy.a.createBuilder();
        emvxVar.getClass();
        enuj.c(true, emvxVar);
        enuj.b(true, emvxVar);
        enuj.d(true, emvxVar);
        enui.d(enuj.a(emvxVar), emvvVar);
        return enui.a(emvvVar);
    }
}
