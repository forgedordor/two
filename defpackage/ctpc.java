package defpackage;

import java.util.ArrayList;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ctpc implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ ctph b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctpc(fdpm fdpmVar, ctph ctphVar) {
        this.a = fdpmVar;
        this.b = ctphVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v3, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        ctpb ctpbVar;
        Object obj2;
        if (fcxyVar instanceof ctpb) {
            ctpbVar = (ctpb) fcxyVar;
            int i = ctpbVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                ctpbVar.b = i - Integer.MIN_VALUE;
            } else {
                ctpbVar = new ctpb(this, fcxyVar);
            }
        }
        Object obj3 = ctpbVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ctpbVar.b;
        if (i2 == 0) {
            fctl.b(obj3);
            fdpm fdpmVar = this.a;
            ajou ajouVar = (ajou) obj;
            ctph ctphVar = this.b;
            cudx cudxVarE = ctphVar.c.e();
            if (ajouVar == null) {
                obj2 = fcvo.a;
            } else {
                ekgb ekgbVarB = ajouVar.b();
                ArrayList arrayList = new ArrayList(fcva.p(ekgbVarB, 10));
                ekqh it = ekgbVarB.iterator();
                while (it.hasNext()) {
                    ajpk ajpkVar = (ajpk) it.next();
                    alqm alqmVar = ajpkVar.a;
                    String strC = cssf.c(alqmVar.G(true).toString());
                    arrayList.add(new ctoz(ajpkVar.a() + " " + strC, cudxVarE.b(alqmVar), new ctpg(ctphVar, ajouVar, ajpkVar, cudxVarE)));
                }
                obj2 = arrayList;
            }
            ctpbVar.b = 1;
            if (fdpmVar.fO(obj2, ctpbVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj3);
        }
        return fctx.a;
    }
}
