package defpackage;

import java.util.ArrayList;
import java.util.Collection;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bvwc extends fcyz implements fdat {
    final /* synthetic */ bvwd a;
    final /* synthetic */ bvwb b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bvwc(bvwd bvwdVar, bvwb bvwbVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.a = bvwdVar;
        this.b = bvwbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((bvwc) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0040  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        evqs evqsVar;
        fctl.b(obj);
        bvwb bvwbVar = this.b;
        if (!bvwbVar.e) {
            evtg evtgVar = bvwbVar.b;
            evtgVar.getClass();
            evtg evtgVar2 = bvwbVar.c;
            evtgVar2.getClass();
            evqs evqsVar2 = (evqs) fcva.Y(evtgVar);
            if (evqsVar2 != null) {
                if (true == evqsVar2.H()) {
                    evqsVar2 = null;
                }
                if (evqsVar2 != null && (evqsVar = (evqs) fcva.Y(evtgVar2)) != null) {
                    evqs evqsVar3 = true != evqsVar.H() ? evqsVar : null;
                    if (evqsVar3 != null && !fdbq.f(evqsVar2, evqsVar3)) {
                        bvwd bvwdVar = this.a;
                        fcsu fcsuVar = bvwdVar.a;
                        ((ains) fcsuVar.b()).e("Bugle.Etouffee.MonitoredNonExceptionalStates", bwby.a(4));
                        String str = bvwbVar.d;
                        str.getClass();
                        fcsu fcsuVar2 = bvwdVar.b;
                        ekhx ekhxVarD = ((bakt) fcsuVar2.b()).D(str);
                        ekhxVarD.getClass();
                        Collection collectionValues = ((bakt) fcsuVar2.b()).C(ekfv.a(ekhxVarD)).values();
                        collectionValues.getClass();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : collectionValues) {
                            if (((bojh) obj2).m() == 1) {
                                arrayList.add(obj2);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            ((ains) fcsuVar.b()).e("Bugle.Etouffee.RemoteUserIdentityKeyChange.ImpactedConversations.Count", arrayList.size());
                        }
                    }
                }
            }
        }
        return cbcw.i();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new bvwc(this.a, this.b, fcxyVar);
    }
}
