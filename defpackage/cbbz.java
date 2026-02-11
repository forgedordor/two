package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cbbz implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ cbcf b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cbbz(fdpm fdpmVar, cbcf cbcfVar) {
        this.a = fdpmVar;
        this.b = cbcfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        cbby cbbyVar;
        if (fcxyVar instanceof cbby) {
            cbbyVar = (cbby) fcxyVar;
            int i = cbbyVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbbyVar.b = i - Integer.MIN_VALUE;
            } else {
                cbbyVar = new cbby(this, fcxyVar);
            }
        }
        Object obj2 = cbbyVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cbbyVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            evtg evtgVar = ((cbcl) obj).b;
            evtgVar.getClass();
            cbcf cbcfVar = this.b;
            Set setAv = fcva.av(evtgVar);
            ekpf ekpfVarB = ekpg.b(((Map) cbcfVar.b.b()).keySet(), setAv);
            ArrayList arrayList = new ArrayList(fcva.p(ekpfVarB, 10));
            ekqg it = ((ekoz) ekpfVarB).iterator();
            while (it.hasNext()) {
                arrayList.add(new fcti((String) it.next(), cbbk.a));
            }
            ArrayList arrayList2 = new ArrayList(fcva.p(setAv, 10));
            Iterator it2 = setAv.iterator();
            while (it2.hasNext()) {
                arrayList2.add(new fcti((String) it2.next(), cbbk.b));
            }
            Map mapK = fcwa.k(fcva.ah(arrayList2, arrayList));
            cbbyVar.b = 1;
            if (fdpmVar.fO(mapK, cbbyVar) == fcylVar) {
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
