package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ajcj extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    Object d;
    int e;
    int f;
    int g;
    final /* synthetic */ ajck h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ajcj(ajck ajckVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.h = ajckVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ajcj) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:70:0x00f0 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:74:0x00f0 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v16, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r4v12, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r4v14, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objC;
        Object obj2;
        Object objC2;
        int iIntValue;
        int iA;
        ArrayList arrayList;
        Object objB;
        Object obj3;
        int i;
        Object obj4;
        Object objB2;
        int i2;
        int i3;
        ArrayList arrayList2;
        Map map;
        int i4;
        Map map2;
        fcyl fcylVar = fcyl.a;
        int i5 = this.g;
        if (i5 == 0) {
            fctl.b(obj);
            ajck ajckVar = this.h;
            ListenableFuture listenableFutureC = ajckVar.b.c((efwo) ajckVar.a.b());
            this.g = 1;
            objC = fdxs.c(listenableFutureC, this);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i5 != 1) {
                if (i5 == 2) {
                    obj2 = this.a;
                    fctl.b(obj);
                    objC2 = obj;
                    iIntValue = ((Number) objC2).intValue();
                    ajck ajckVar2 = this.h;
                    iA = ajckVar2.e.a();
                    if (iA > iIntValue) {
                        int i6 = iA - 3;
                        if (i6 > iIntValue) {
                            iIntValue = i6;
                        }
                        int i7 = iA - iIntValue;
                        Boolean[] boolArr = new Boolean[i7];
                        for (int i8 = 0; i8 < i7; i8++) {
                            boolArr[i8] = false;
                        }
                        arrayList = new ArrayList();
                        this.a = obj2;
                        this.b = boolArr;
                        this.c = arrayList;
                        this.e = iIntValue;
                        this.f = iA;
                        this.g = 3;
                        objB = ajckVar2.b(this);
                        if (objB == fcylVar) {
                            return fcylVar;
                        }
                        obj3 = obj2;
                        i = iA;
                        obj4 = boolArr;
                        ajck ajckVar3 = this.h;
                        Map map3 = (Map) objB;
                        this.a = obj3;
                        this.b = obj4;
                        this.c = arrayList;
                        this.d = map3;
                        this.e = iIntValue;
                        this.f = i;
                        this.g = 4;
                        objB2 = ajckVar3.c.b(this);
                        if (objB2 != fcylVar) {
                        }
                    }
                    return fctx.a;
                }
                if (i5 == 3) {
                    i = this.f;
                    int i9 = this.e;
                    Object obj5 = this.c;
                    obj4 = this.b;
                    obj3 = this.a;
                    fctl.b(obj);
                    arrayList = obj5;
                    iIntValue = i9;
                    objB = obj;
                    ajck ajckVar32 = this.h;
                    Map map32 = (Map) objB;
                    this.a = obj3;
                    this.b = obj4;
                    this.c = arrayList;
                    this.d = map32;
                    this.e = iIntValue;
                    this.f = i;
                    this.g = 4;
                    objB2 = ajckVar32.c.b(this);
                    if (objB2 != fcylVar) {
                        return fcylVar;
                    }
                    i2 = i;
                    i3 = iIntValue;
                    arrayList2 = arrayList;
                    map = map32;
                    while (r8.hasNext()) {
                    }
                    ajck ajckVar4 = this.h;
                    arrayList2.getClass();
                    ajdy ajdyVar = ajckVar4.c;
                    ejaa.a(fdjy.b(eicg.a(ajdyVar.b.hE())), ajdyVar.c, new ajcy(null, ajdyVar, arrayList2));
                    return fctx.a;
                }
                i2 = this.f;
                i3 = this.e;
                Object obj6 = this.d;
                Object obj7 = this.c;
                obj4 = this.b;
                obj3 = this.a;
                fctl.b(obj);
                objB2 = obj;
                map = obj6;
                arrayList2 = obj7;
                for (Map.Entry entry : ((Map) objB2).entrySet()) {
                    int iIntValue2 = ((Number) entry.getKey()).intValue();
                    ajcn ajcnVar = (ajcn) entry.getValue();
                    if (map.get(new Integer(iIntValue2)) == null) {
                        for (Integer num : DesugarCollections.unmodifiableMap(ajcnVar.c).keySet()) {
                            num.getClass();
                            int iIntValue3 = num.intValue();
                            if (i3 <= iIntValue3 && iIntValue3 < i2) {
                                ((Boolean[]) obj4)[num.intValue() - i3] = true;
                            }
                        }
                        arrayList2.add(new Integer(iIntValue2));
                    } else {
                        ajck ajckVar5 = this.h;
                        if (iIntValue2 == ((efwo) ajckVar5.a.b()).a()) {
                            Map mapUnmodifiableMap = DesugarCollections.unmodifiableMap(ajcnVar.c);
                            mapUnmodifiableMap.getClass();
                            map = map;
                            for (Map.Entry entry2 : mapUnmodifiableMap.entrySet()) {
                                Integer num2 = (Integer) entry2.getKey();
                                ajcp ajcpVar = (ajcp) entry2.getValue();
                                num2.getClass();
                                int iIntValue4 = num2.intValue();
                                if (i3 > iIntValue4 || iIntValue4 >= i2) {
                                    i4 = i3;
                                    map2 = map;
                                } else {
                                    ajch ajchVar = ajckVar5.d;
                                    i4 = i3;
                                    int iIntValue5 = num2.intValue();
                                    ajcpVar.getClass();
                                    map2 = map;
                                    ajchVar.a(iIntValue5, (String) obj3, ajcnVar, ajcpVar);
                                    ((Boolean[]) obj4)[num2.intValue() - i4] = true;
                                }
                                i3 = i4;
                                map = map2;
                            }
                            ajckVar5.c.e(iIntValue2, i2);
                            i3 = i3;
                        } else if (ajcnVar.f < ajckVar5.e.a() - 30) {
                            arrayList2.add(new Integer(iIntValue2));
                        }
                    }
                }
                ajck ajckVar42 = this.h;
                arrayList2.getClass();
                ajdy ajdyVar2 = ajckVar42.c;
                ejaa.a(fdjy.b(eicg.a(ajdyVar2.b.hE())), ajdyVar2.c, new ajcy(null, ajdyVar2, arrayList2));
                return fctx.a;
            }
            fctl.b(obj);
            objC = obj;
        }
        obj2 = ((egbe) objC).b().c;
        obj2.getClass();
        if (!fdbq.f(obj2, "pseudonymous")) {
            ajck ajckVar6 = this.h;
            this.a = obj2;
            this.g = 2;
            objC2 = ajckVar6.c.c(this);
            if (objC2 == fcylVar) {
                return fcylVar;
            }
            iIntValue = ((Number) objC2).intValue();
            ajck ajckVar22 = this.h;
            iA = ajckVar22.e.a();
            if (iA > iIntValue) {
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new ajcj(this.h, fcxyVar);
    }
}
