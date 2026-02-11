package defpackage;

import j$.time.Duration;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class vyx extends fcyz implements fdaw {
    /* synthetic */ Object a;
    /* synthetic */ Object b;
    /* synthetic */ Object c;
    /* synthetic */ Object d;
    final /* synthetic */ fdci e;
    final /* synthetic */ vzk f;
    final /* synthetic */ arwb g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vyx(fdci fdciVar, vzk vzkVar, arwb arwbVar, fcxy fcxyVar) {
        super(5, fcxyVar);
        this.e = fdciVar;
        this.f = vzkVar;
        this.g = arwbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdaw
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        vyx vyxVar = new vyx(this.e, this.f, this.g, (fcxy) obj5);
        vyxVar.a = (vws) obj;
        vyxVar.b = (vxg) obj2;
        vyxVar.c = (vzz) obj3;
        vyxVar.d = (vzx) obj4;
        return vyxVar.b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v4, resolved type: ekrd */
    /* JADX DEBUG: Multi-variable search result rejected for r2v8, resolved type: ekrd */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0045  */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, vxg] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        Duration durationH;
        fctl.b(obj);
        vws vwsVar = (vws) this.a;
        long j = vwsVar.a;
        int i = vwsVar.b;
        boolean z = vwsVar.c;
        fdci fdciVar = this.e;
        ?? r10 = this.b;
        Object obj3 = this.c;
        Object obj4 = this.d;
        vxg vxgVar = (vxg) fdciVar.a;
        if (vxgVar != null && (r10 instanceof vxe) && (vxgVar instanceof vxe)) {
            vxe vxeVar = (vxe) r10;
            vxeVar.getClass();
            waa waaVar = new waa(0, 0);
            if (fdbq.f(vxe.i((vxe) vxgVar, waaVar), vxe.i(vxeVar, waaVar))) {
                obj2 = obj3;
            }
        } else {
            vzz vzzVar = (vzz) obj3;
            vzy vzyVar = vzzVar.d;
            if (vzyVar != null) {
                ekrw ekrwVarE = vzk.a.e();
                obj2 = obj3;
                ekrwVarE.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/api/transportcapability/MapiTransportCapabilityResolver$transportCapabilityDataFlow$1$2$2", "invokeSuspend", 614, "MapiTransportCapabilityResolver.kt")).I("Transport Capability: %s w/ disabled send icon %s due to %s", r10, vzzVar.a, vzyVar);
            } else {
                obj2 = obj3;
                ekrw ekrwVarE2 = vzk.a.e();
                ekrwVarE2.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarE2.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/api/transportcapability/MapiTransportCapabilityResolver$transportCapabilityDataFlow$1$2$2", "invokeSuspend", 623, "MapiTransportCapabilityResolver.kt")).D("Transport Capability: %s w/ enabled send icon %s", r10, vzzVar.a);
            }
        }
        fdciVar.a = r10;
        r10.getClass();
        if (r10 instanceof vxa) {
            Object objE = bxmw.f.e();
            objE.getClass();
            double dLongValue = (8 * j) / ((Number) objE).longValue();
            Object objE2 = bxmw.c.e();
            objE2.getClass();
            durationH = eoob.h((long) (dLongValue * ((Number) objE2).doubleValue()));
        } else {
            durationH = ((r10 instanceof vwy) || (r10 instanceof vxe)) ? wag.a : wag.b;
        }
        return new vxh(j, durationH, i, z, (vzz) obj2, (vzx) obj4, r10, this.g);
    }
}
