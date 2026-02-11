package defpackage;

import com.google.android.ims.rcsservice.businessinfo.BasePaymentResult;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dsgu extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ dsgy c;
    final /* synthetic */ ethh d;
    final /* synthetic */ String e;
    final /* synthetic */ evje f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dsgu(dsgy dsgyVar, ethh ethhVar, String str, evje evjeVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = dsgyVar;
        this.d = ethhVar;
        this.e = str;
        this.f = evjeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dsgu) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00a0, code lost:
    
        if (r1 != r0) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ae  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        String strSubstring;
        dsgu dsguVar;
        Object obj2;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            dsgy dsgyVar = this.c;
            ethh ethhVar = this.d;
            String str = this.e;
            evje evjeVar = this.f;
            this.b = 1;
            obj = dsgyVar.c(ethhVar, str, evjeVar, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i != 2) {
                Object obj3 = this.a;
                fctl.b(obj);
                return obj3;
            }
            obj2 = this.a;
            fctl.b(obj);
            dsguVar = this;
            dsgy dsgyVar2 = dsguVar.c;
            String str2 = dsguVar.e;
            evje evjeVar2 = dsguVar.f;
            if (obj2 instanceof dxfx) {
                ethn ethnVar = (ethn) ((dxfx) obj2).a;
                ((dxtx) dsgyVar2.c.b()).j(dsgyVar2.b, "OK", dxuz.a(str2), evjeVar2.name());
                dsah dsahVar = dsgyVar2.d;
                int iA = dsba.a(evjeVar2);
                evtg evtgVar = ethnVar.b;
                evtgVar.getClass();
                ArrayList arrayList = new ArrayList(fcva.p(evtgVar, 10));
                Iterator<E> it = evtgVar.iterator();
                while (it.hasNext()) {
                    etht ethtVar = ((ethk) it.next()).c;
                    if (ethtVar == null) {
                        ethtVar = etht.a;
                    }
                    arrayList.add(String.valueOf(ethtVar.b));
                }
                dsguVar.a = obj2;
                dsguVar.b = 3;
                if (dsahVar.p(str2, iA, true, null, null, arrayList, dsguVar) == fcylVar) {
                    return fcylVar;
                }
            }
            return obj2;
        }
        fctl.b(obj);
        dsgy dsgyVar3 = this.c;
        String str3 = this.e;
        evje evjeVar3 = this.f;
        dxft dxftVar = (dxft) obj;
        if (dxftVar instanceof dxfo) {
            Throwable thA = ((dxfo) dxftVar).a();
            ((dxtx) dsgyVar3.c.b()).j(dsgyVar3.b, "ERROR", dxuz.a(str3), evjeVar3.name());
            ((eksl) ((eksl) dsgy.a.j()).g(thA)).q("getPromos failed in the GrowthKitGnpApiWrapper");
            String message = thA.getMessage();
            if (message != null) {
                strSubstring = message.substring(0, Math.min(message.length(), BasePaymentResult.ERROR_REQUEST_FAILED));
                strSubstring.getClass();
            } else {
                strSubstring = null;
            }
            dsah dsahVar2 = dsgyVar3.d;
            int iA2 = dsba.a(evjeVar3);
            String simpleName = thA.getClass().getSimpleName();
            fcvo fcvoVar = fcvo.a;
            this.a = dxftVar;
            this.b = 2;
            Object objP = dsahVar2.p(str3, iA2, false, simpleName, strSubstring, fcvoVar, this);
            dsguVar = this;
        } else {
            dsguVar = this;
        }
        obj2 = dxftVar;
        dsgy dsgyVar22 = dsguVar.c;
        String str22 = dsguVar.e;
        evje evjeVar22 = dsguVar.f;
        if (obj2 instanceof dxfx) {
        }
        return obj2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dsgu(this.c, this.d, this.e, this.f, fcxyVar);
    }
}
