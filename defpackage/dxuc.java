package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dxuc extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    Object d;
    Object e;
    int f;
    final /* synthetic */ dxud g;
    final /* synthetic */ List h;
    final /* synthetic */ dxha i;
    final /* synthetic */ Map j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dxuc(dxud dxudVar, List list, dxha dxhaVar, Map map, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.g = dxudVar;
        this.h = list;
        this.i = dxhaVar;
        this.j = map;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dxuc) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v6, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r1v6, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r1v7, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r5v5, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r6v6, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d4 A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:6:0x000f, B:31:0x00ce, B:33:0x00d4, B:34:0x00e8, B:36:0x00ee, B:38:0x00f6, B:39:0x00f9, B:40:0x0115, B:41:0x011b, B:43:0x011f, B:46:0x0125, B:47:0x012a, B:15:0x0047, B:17:0x004d, B:18:0x0056, B:19:0x005f, B:21:0x0065, B:23:0x0072, B:24:0x0076, B:25:0x0083, B:27:0x0089, B:28:0x00af), top: B:51:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x011b A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:6:0x000f, B:31:0x00ce, B:33:0x00d4, B:34:0x00e8, B:36:0x00ee, B:38:0x00f6, B:39:0x00f9, B:40:0x0115, B:41:0x011b, B:43:0x011f, B:46:0x0125, B:47:0x012a, B:15:0x0047, B:17:0x004d, B:18:0x0056, B:19:0x005f, B:21:0x0065, B:23:0x0072, B:24:0x0076, B:25:0x0083, B:27:0x0089, B:28:0x00af), top: B:51:0x0007 }] */
    /* JADX WARN: Type inference failed for: r1v0, types: [feav, int] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        feav feavVar;
        List list;
        Object obj3;
        Map map;
        ArrayList arrayList;
        Object dxfxVar;
        feav feavVar2;
        feav feavVar3;
        dxft dxftVar;
        fcyl fcylVar = fcyl.a;
        ?? r1 = this.f;
        try {
            if (r1 == 0) {
                fctl.b(obj);
                dxud dxudVar = this.g;
                List list2 = this.h;
                dxha dxhaVar = this.i;
                Map map2 = this.j;
                feav feavVar4 = dxudVar.b;
                this.a = feavVar4;
                this.b = list2;
                this.c = dxudVar;
                this.d = dxhaVar;
                this.e = map2;
                this.f = 1;
                if (feavVar4.b(this) != fcylVar) {
                    obj2 = dxhaVar;
                    map = map2;
                    obj3 = dxudVar;
                    list = list2;
                    feavVar = feavVar4;
                }
                return fcylVar;
            }
            if (r1 != 1) {
                Object obj4 = this.b;
                Object obj5 = this.a;
                fctl.b(obj);
                arrayList = obj4;
                feavVar3 = obj5;
                dxftVar = (dxft) obj;
                if (!(dxftVar instanceof dxfx)) {
                    List list3 = (List) ((dxfx) dxftVar).a;
                    ArrayList arrayList2 = new ArrayList(fcva.p(arrayList, 10));
                    int i = 0;
                    for (Object obj6 : arrayList) {
                        int i2 = i + 1;
                        if (i < 0) {
                            fcva.m();
                        }
                        dxhd dxhdVarH = ((dxhe) obj6).h();
                        dxhdVarH.e(((Number) list3.get(i)).longValue());
                        arrayList2.add(dxhdVarH.a());
                        i = i2;
                    }
                    dxfxVar = new dxfx(arrayList2);
                    feavVar2 = feavVar3;
                } else {
                    if (!(dxftVar instanceof dxfo)) {
                        throw new fctg();
                    }
                    dxfxVar = (dxfo) dxftVar;
                    feavVar2 = feavVar3;
                }
                feavVar2.d();
                return dxfxVar;
            }
            Object obj7 = this.e;
            obj2 = this.d;
            Object obj8 = this.c;
            Object obj9 = this.b;
            Object obj10 = this.a;
            fctl.b(obj);
            map = obj7;
            obj3 = obj8;
            list = obj9;
            feavVar = obj10;
            Map map3 = map;
            feav feavVar5 = feavVar;
            if (list.isEmpty()) {
                dxfxVar = new dxfx(fcvo.a);
                feavVar2 = feavVar5;
                feavVar2.d();
                return dxfxVar;
            }
            ArrayList<dxvi> arrayList3 = new ArrayList();
            for (Object obj11 : list) {
                if (map3.get((dxvi) obj11) != null) {
                    arrayList3.add(obj11);
                }
            }
            ArrayList arrayList4 = new ArrayList(fcva.p(arrayList3, 10));
            for (dxvi dxviVar : arrayList3) {
                dxvg dxvgVar = (dxvg) fcwa.e(map3, dxviVar);
                dxhd dxhdVarR = dxhe.r();
                dxhdVarR.l(dxviVar);
                ((dxhb) dxhdVarR).e = ekfv.f(dxvgVar.a);
                arrayList4.add(dxhdVarR.a());
            }
            dxrk dxrkVarA = ((dxud) obj3).c.a((dxha) obj2);
            this.a = feavVar5;
            this.b = arrayList4;
            this.c = null;
            this.d = null;
            this.e = null;
            this.f = 2;
            obj = dxrkVarA.d(arrayList4, this);
            if (obj != fcylVar) {
                arrayList = arrayList4;
                feavVar3 = feavVar5;
                dxftVar = (dxft) obj;
                if (!(dxftVar instanceof dxfx)) {
                }
                feavVar2.d();
                return dxfxVar;
            }
            return fcylVar;
        } catch (Throwable th) {
            r1.d();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dxuc(this.g, this.h, this.i, this.j, fcxyVar);
    }
}
