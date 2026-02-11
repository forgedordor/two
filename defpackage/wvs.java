package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import java.util.LinkedHashMap;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wvs implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wvs(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        wvr wvrVar;
        if (fcxyVar instanceof wvr) {
            wvrVar = (wvr) fcxyVar;
            int i = wvrVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                wvrVar.b = i - Integer.MIN_VALUE;
            } else {
                wvrVar = new wvr(this, fcxyVar);
            }
        }
        Object obj2 = wvrVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = wvrVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            ekgb ekgbVar = (ekgb) obj;
            LinkedHashMap linkedHashMap = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(ekgbVar, 10)), 16));
            for (Object obj3 : ekgbVar) {
                linkedHashMap.put(((ResolvedRecipient) obj3).F(), obj3);
            }
            wvrVar.b = 1;
            if (fdpmVar.fO(linkedHashMap, wvrVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj2);
        }
        return fctx.a;
    }
}
