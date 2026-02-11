package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class daqd extends fcyz implements fdat {
    int a;
    final /* synthetic */ aeum b;
    final /* synthetic */ daql c;
    Object d;
    Object e;
    private /* synthetic */ Object f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public daqd(fcxy fcxyVar, aeum aeumVar, daql daqlVar) {
        super(2, fcxyVar);
        this.b = aeumVar;
        this.c = daqlVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((daqd) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0038  */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.Collection] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x005d -> B:11:0x005e). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Iterator it;
        ArrayList arrayList;
        fcyl fcylVar = fcyl.a;
        if (this.a != 0) {
            ?? r1 = this.e;
            ?? r2 = this.d;
            ?? r3 = (Collection) this.f;
            fctl.b(obj);
            ArrayList arrayList2 = r1;
            Iterator it2 = r2;
            arrayList2.add((cszp) obj);
            arrayList = r3;
            it = it2;
            if (it.hasNext()) {
                adtz adtzVar = (adtz) it.next();
                daql daqlVar = this.c;
                eksp ekspVar = daql.a;
                acyx acyxVarAj = acyx.aj(adtzVar, (cogw) daqlVar.b.b());
                this.f = arrayList;
                this.d = it;
                this.e = arrayList;
                this.a = 1;
                obj = daqlVar.d(acyxVarAj, this);
                if (obj == fcylVar) {
                    return fcylVar;
                }
                r3 = arrayList;
                arrayList2 = arrayList;
                it2 = it;
                arrayList2.add((cszp) obj);
                arrayList = r3;
                it = it2;
                if (it.hasNext()) {
                    return arrayList;
                }
            }
        } else {
            fctl.b(obj);
            ekgb ekgbVarZ = this.b.z();
            ekgbVarZ.getClass();
            ArrayList arrayList3 = new ArrayList(fcva.p(ekgbVarZ, 10));
            it = ekgbVarZ.iterator();
            arrayList = arrayList3;
            if (it.hasNext()) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        daqd daqdVar = new daqd(fcxyVar, this.b, this.c);
        daqdVar.f = obj;
        return daqdVar;
    }
}
