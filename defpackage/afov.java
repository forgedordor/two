package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class afov extends fcyz implements fdau {
    int a;
    /* synthetic */ Object b;
    final /* synthetic */ afpe c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public afov(fcxy fcxyVar, afpe afpeVar) {
        super(3, fcxyVar);
        this.c = afpeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdau
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        afov afovVar = new afov((fcxy) obj3, this.c);
        afovVar.d = (fdpm) obj;
        afovVar.b = obj2;
        return afovVar.b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0074  */
    /* JADX WARN: Type inference failed for: r10v2, types: [fdpm, java.lang.Object] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdpl afpdVar;
        fdpl fdplVarA;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            ?? r10 = this.d;
            List<vvs> list = (List) this.b;
            if (list.isEmpty()) {
                afpdVar = new fdpu(afpe.b);
            } else {
                ArrayList arrayList = new ArrayList();
                for (vvs vvsVar : list) {
                    afpe afpeVar = this.c;
                    dlti dltiVar = vvsVar instanceof vvr ? ((vvr) vvsVar).a : vvsVar instanceof vvn ? ((vvn) vvsVar).b : null;
                    if (dltiVar instanceof dlto) {
                        dlto dltoVar = (dlto) dltiVar;
                        if (le.y(dltoVar.a.a())) {
                            Map map = afpeVar.f;
                            String str = dltoVar.b;
                            Object objA = map.get(str);
                            if (objA == null) {
                                objA = afpeVar.e.a(vvsVar);
                                map.put(str, objA);
                            }
                            fdplVarA = (fdpl) objA;
                        } else {
                            fdplVarA = afpeVar.e.a(vvsVar);
                        }
                    }
                    arrayList.add(fdplVarA);
                }
                afpdVar = new afpd((fdpl[]) fcva.ao(arrayList).toArray(new fdpl[0]), this.c, list);
            }
            this.a = 1;
            if (fdpy.c(r10, afpdVar, this) == fcylVar) {
                return fcylVar;
            }
        }
        return fctx.a;
    }
}
