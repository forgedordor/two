package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import j$.util.Optional;
import java.util.ArrayList;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class ajvp extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ ajvq c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ajvp(ajvq ajvqVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = ajvqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ajvp) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v7, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0092  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ajts ajtsVar;
        Optional optionalO;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            eiju eijuVarB = this.c.a.b();
            eijuVarB.getClass();
            this.b = 1;
            obj = fdxs.c(eijuVarB, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            Object obj2 = this.a;
            fctl.b(obj);
            ajtsVar = obj2;
            ekgb ekgbVar = (ekgb) obj;
            if (bvdi.d(ajtsVar.A())) {
                ekgbVar.getClass();
                return ekgbVar;
            }
            ekgbVar.getClass();
            ajtsVar.getClass();
            aoer aoerVarH = ajtsVar.h();
            alqm alqmVar = null;
            if (aoerVarH != null && (optionalO = aoerVarH.o()) != null) {
                alqmVar = (alqm) fdct.b(optionalO);
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : ekgbVar) {
                if (!fdbq.f(((ResolvedRecipient) obj3).g(), alqmVar)) {
                    arrayList.add(obj3);
                }
            }
            return ekfv.a(arrayList);
        }
        fctl.b(obj);
        ajts ajtsVar2 = (ajts) obj;
        eiju eijuVarB2 = this.c.b.b();
        eijuVarB2.getClass();
        this.a = ajtsVar2;
        this.b = 2;
        Object objC = fdxs.c(eijuVarB2, this);
        if (objC != fcylVar) {
            ajtsVar = ajtsVar2;
            obj = objC;
            ekgb ekgbVar2 = (ekgb) obj;
            if (bvdi.d(ajtsVar.A())) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new ajvp(this.c, fcxyVar);
    }
}
