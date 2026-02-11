package defpackage;

import com.google.android.apps.messaging.startchat.chip.ChipData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ctse implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ ctsy b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctse(fdpm fdpmVar, ctsy ctsyVar) {
        this.a = fdpmVar;
        this.b = ctsyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        ctsd ctsdVar;
        if (fcxyVar instanceof ctsd) {
            ctsdVar = (ctsd) fcxyVar;
            int i = ctsdVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                ctsdVar.b = i - Integer.MIN_VALUE;
            } else {
                ctsdVar = new ctsd(this, fcxyVar);
            }
        }
        Object obj2 = ctsdVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ctsdVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            List list = ((cudx) obj).a;
            ArrayList arrayList = new ArrayList(fcva.p(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((uds) this.b.m.b()).a((ChipData) it.next()));
            }
            dkrj dkrjVar = new dkrj(arrayList, 0, 0.0f, null, 59);
            ctsdVar.b = 1;
            if (fdpmVar.fO(dkrjVar, ctsdVar) == fcylVar) {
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
