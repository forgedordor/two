package defpackage;

import android.text.TextUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dxpi extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    Object d;
    Object e;
    Object f;
    Object g;
    Object h;
    Object i;
    int j;
    final /* synthetic */ dxpk k;
    final /* synthetic */ dxha l;
    final /* synthetic */ List m;
    final /* synthetic */ evjz n;
    final /* synthetic */ String o;
    final /* synthetic */ Map p;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dxpi(dxpk dxpkVar, dxha dxhaVar, List list, evjz evjzVar, String str, Map map, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.k = dxpkVar;
        this.l = dxhaVar;
        this.m = list;
        this.n = evjzVar;
        this.o = str;
        this.p = map;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dxpi) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Type inference failed for r0v13. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r0v17. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r15v6. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r1v13. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r3v1. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r3v7. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0207  */
    /* JADX WARN: Type inference failed for: r0v32, types: [dxpk] */
    /* JADX WARN: Type inference failed for: r0v41, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16, types: [dxvw, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v21, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r8v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v15, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x01dc -> B:41:0x01de). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objA;
        Object obj2;
        List list;
        char c;
        ?? r17;
        char c2;
        Map map;
        evga evgaVar;
        Object obj3;
        boolean z;
        dxpk dxpkVar;
        dxha dxhaVar;
        Object obj4;
        ?? r3;
        evga evgaVar2;
        dxpk dxpkVar2;
        dxha dxhaVar2;
        Map map2;
        Iterator it;
        dxpi dxpiVar = this;
        fcyl fcylVar = fcyl.a;
        int i = dxpiVar.j;
        if (i == 0) {
            fctl.b(obj);
            dxpk dxpkVar3 = dxpiVar.k;
            eksp ekspVar = dxpk.a;
            if (TextUtils.isEmpty(((dxgw) dxpkVar3.b).a)) {
                throw new IllegalStateException("Chime client id was not provided, see go/gk-gnp-inapp-android-integration for instructions.");
            }
            ejwi ejwiVar = dxpkVar3.d;
            ejwi ejwiVar2 = dxpkVar3.c;
            dxha dxhaVar3 = dxpiVar.l;
            dxvw dxvwVarA = dxpr.a(ejwiVar, ejwiVar2, dxhaVar3, dxpkVar3.i);
            fcyh fcyhVar = fbdf.a.get().d() ? dxpkVar3.f : fcyi.a;
            dxph dxphVar = new dxph(dxpkVar3, dxhaVar3, dxpiVar.m, null);
            dxpiVar.a = dxvwVarA;
            dxpiVar.j = 1;
            objA = fdin.a(fcyhVar, dxphVar, dxpiVar);
            if (objA != fcylVar) {
                obj2 = dxvwVarA;
            }
            return fcylVar;
        }
        if (i == 1) {
            Object obj5 = dxpiVar.a;
            fctl.b(obj);
            obj2 = obj5;
            objA = obj;
        } else {
            if (i != 2) {
                ?? r0 = dxpiVar.i;
                Object obj6 = dxpiVar.h;
                ?? r2 = dxpiVar.g;
                ?? r32 = dxpiVar.f;
                Object obj7 = dxpiVar.e;
                ?? r8 = dxpiVar.d;
                ?? r9 = dxpiVar.c;
                ?? r10 = dxpiVar.b;
                Object obj8 = dxpiVar.a;
                fctl.b(obj);
                dxhaVar2 = r9;
                dxpkVar2 = r10;
                it = r2;
                evga evgaVar3 = r32;
                obj4 = obj7;
                Object obj9 = obj8;
                map2 = r8;
                evgaVar2 = r0;
                Object objB = obj;
                evfx evfxVar = (evfx) objB;
                obj6.getClass();
                evfxVar.getClass();
                evfv evfvVar = evgaVar2.a;
                evfvVar.copyOnWrite();
                evfy evfyVar = (evfy) evfvVar.instance;
                evfy evfyVar2 = evfy.a;
                evfyVar.a();
                evfyVar.f.add(evfxVar);
                dxpiVar = this;
                evgaVar2 = evgaVar3;
                r3 = obj9;
                if (!it.hasNext()) {
                    return new dxfx(((evga) obj4).a());
                }
                Object obj10 = map2.get((dxvi) it.next());
                if (obj10 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                dxhe dxheVar = (dxhe) obj10;
                evwn evwnVarB = evgaVar2.b();
                ekhx ekhxVarI = dxheVar.i();
                if (ekhxVarI == null) {
                    ekhxVarI = ekon.a;
                    ekhxVarI.getClass();
                }
                ekhx ekhxVar = ekhxVarI;
                dxpiVar.a = r3;
                dxpiVar.b = dxpkVar2;
                dxpiVar.c = dxhaVar2;
                dxpiVar.d = map2;
                dxpiVar.e = obj4;
                dxpiVar.f = evgaVar2;
                dxpiVar.g = it;
                dxpiVar.h = evwnVarB;
                dxpiVar.i = evgaVar2;
                dxpiVar.j = 3;
                eksp ekspVar2 = dxpk.a;
                objB = dxpkVar2.b(dxheVar, ekhxVar, r3, dxhaVar2, dxpiVar);
                if (objB != fcylVar) {
                    evgaVar3 = evgaVar2;
                    obj6 = evwnVarB;
                    obj9 = r3;
                    evfx evfxVar2 = (evfx) objB;
                    obj6.getClass();
                    evfxVar2.getClass();
                    evfv evfvVar2 = evgaVar2.a;
                    evfvVar2.copyOnWrite();
                    evfy evfyVar3 = (evfy) evfvVar2.instance;
                    evfy evfyVar22 = evfy.a;
                    evfyVar3.a();
                    evfyVar3.f.add(evfxVar2);
                    dxpiVar = this;
                    evgaVar2 = evgaVar3;
                    r3 = obj9;
                    if (!it.hasNext()) {
                    }
                }
                return fcylVar;
            }
            evgaVar = (evga) dxpiVar.g;
            obj3 = dxpiVar.f;
            map = (Map) dxpiVar.e;
            list = (List) dxpiVar.d;
            ?? r11 = dxpiVar.c;
            ?? r12 = dxpiVar.b;
            obj2 = dxpiVar.a;
            fctl.b(obj);
            evfj evfjVar = (evfj) obj;
            if (evfjVar != null) {
                evfv evfvVar3 = evgaVar.a;
                evfvVar3.copyOnWrite();
                evfy evfyVar4 = (evfy) evfvVar3.instance;
                evfy evfyVar5 = evfy.a;
                evfyVar4.g = evfjVar;
                evfyVar4.b |= 8;
                c = 2;
                z = true;
                c2 = 1;
            } else {
                c = 2;
                c2 = 1;
                z = false;
            }
            r17 = 0;
            dxhaVar = r11;
            dxpkVar = r12;
            eksp ekspVar3 = dxpk.a;
            dxpk dxpkVar4 = dxpkVar;
            dxtx dxtxVar = dxpkVar4.h;
            String packageName = dxpkVar4.g.getPackageName();
            ejxr ejxrVar = dxtxVar.f;
            String strName = dxhaVar.name();
            ecoe ecoeVar = (ecoe) ejxrVar.get();
            Boolean boolValueOf = Boolean.valueOf((boolean) r17);
            Boolean boolValueOf2 = Boolean.valueOf(z);
            Object[] objArr = new Object[4];
            objArr[r17] = packageName;
            objArr[c2] = boolValueOf;
            objArr[c] = boolValueOf2;
            objArr[3] = strName;
            ecoeVar.a(objArr);
            Iterator it2 = list.iterator();
            obj4 = obj3;
            r3 = obj2;
            evgaVar2 = evgaVar;
            dxpkVar2 = dxpkVar;
            dxhaVar2 = dxhaVar;
            map2 = map;
            it = it2;
            if (!it.hasNext()) {
            }
        }
        dxft dxftVar = (dxft) objA;
        if (!(dxftVar instanceof dxfx)) {
            ((eksl) ((eksl) dxpk.a.j()).g(dxftVar.f())).q("Failed creating delivery address");
            dxftVar.getClass();
            return (dxfo) dxftVar;
        }
        evff evffVar = (evff) ((dxfx) dxftVar).a;
        dxpk dxpkVar5 = dxpiVar.k;
        evjz evjzVar = dxpiVar.n;
        String str = dxpiVar.o;
        dxha dxhaVar4 = dxpiVar.l;
        list = dxpiVar.m;
        Map map3 = dxpiVar.p;
        evga evgaVarA = evfz.a((evfv) evfy.a.createBuilder());
        eksp ekspVar4 = dxpk.a;
        c = 2;
        evfv evfvVar4 = evgaVarA.a;
        evfvVar4.copyOnWrite();
        r17 = 0;
        evfy evfyVar6 = (evfy) evfvVar4.instance;
        c2 = 1;
        evfyVar6.b |= 1;
        evfyVar6.c = ((dxgw) dxpkVar5.b).a;
        evhl evhlVarA = evhk.a((evhi) evhj.a.createBuilder());
        evhlVarA.c();
        evhlVarA.b(evffVar);
        evhj evhjVarA = evhlVarA.a();
        evfvVar4.copyOnWrite();
        evfy evfyVar7 = (evfy) evfvVar4.instance;
        evfyVar7.d = evhjVarA;
        evfyVar7.b |= 2;
        evjzVar.getClass();
        evfvVar4.copyOnWrite();
        evfy evfyVar8 = (evfy) evfvVar4.instance;
        evfyVar8.e = evjzVar.p;
        evfyVar8.b |= 4;
        if (str != null && str.length() != 0) {
            evfvVar4.copyOnWrite();
            evfy evfyVar9 = (evfy) evfvVar4.instance;
            evfyVar9.b |= 16;
            evfyVar9.h = str;
        }
        dxhaVar4.a();
        map = map3;
        evgaVar = evgaVarA;
        obj3 = evgaVar;
        z = false;
        dxhaVar = dxhaVar4;
        dxpkVar = dxpkVar5;
        eksp ekspVar32 = dxpk.a;
        dxpk dxpkVar42 = dxpkVar;
        dxtx dxtxVar2 = dxpkVar42.h;
        String packageName2 = dxpkVar42.g.getPackageName();
        ejxr ejxrVar2 = dxtxVar2.f;
        String strName2 = dxhaVar.name();
        ecoe ecoeVar2 = (ecoe) ejxrVar2.get();
        Boolean boolValueOf3 = Boolean.valueOf((boolean) r17);
        Boolean boolValueOf22 = Boolean.valueOf(z);
        Object[] objArr2 = new Object[4];
        objArr2[r17] = packageName2;
        objArr2[c2] = boolValueOf3;
        objArr2[c] = boolValueOf22;
        objArr2[3] = strName2;
        ecoeVar2.a(objArr2);
        Iterator it22 = list.iterator();
        obj4 = obj3;
        r3 = obj2;
        evgaVar2 = evgaVar;
        dxpkVar2 = dxpkVar;
        dxhaVar2 = dxhaVar;
        map2 = map;
        it = it22;
        if (!it.hasNext()) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dxpi(this.k, this.l, this.m, this.n, this.o, this.p, fcxyVar);
    }
}
