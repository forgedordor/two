package defpackage;

import j$.util.DesugarCollections;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bvwj extends cayv {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/datamodel/etouffee/identitykeycontactsync/ContactKeysLoaderHandler");
    private final fdjx b;
    private final bwaj c;
    private final aqvd d;
    private final aqvc e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bvwj(fdjx fdjxVar, bwaj bwajVar, aqvd aqvdVar, aqvc aqvcVar) {
        fdjxVar.getClass();
        bwajVar.getClass();
        aqvcVar.getClass();
        this.b = fdjxVar;
        this.c = bwajVar;
        this.d = aqvdVar;
        this.e = aqvcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final eieu b() {
        return eiiy.a("IdentityKeyParameters");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final evuo d() {
        evuo parserForType = bvxd.a.getParserForType();
        parserForType.getClass();
        return parserForType;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv
    public final /* bridge */ /* synthetic */ eiju j(cayy cayyVar, evuh evuhVar) {
        bvxd bvxdVar = (bvxd) evuhVar;
        bvxdVar.getClass();
        return auvw.c(this.b, fcyi.a, fdjz.a, new bvwi(this, bvxdVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v4, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(final String str, List list, fcxy fcxyVar) throws Throwable {
        bvwf bvwfVar;
        List list2;
        if (fcxyVar instanceof bvwf) {
            bvwfVar = (bvwf) fcxyVar;
            int i = bvwfVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                bvwfVar.d = i - Integer.MIN_VALUE;
            } else {
                bvwfVar = new bvwf(this, fcxyVar);
            }
        }
        Object obj = bvwfVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = bvwfVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            bvwfVar.e = str;
            bvwfVar.a = list;
            bvwfVar.d = 1;
            bkwz bkwzVarA = bkxc.a();
            bkwzVarA.A("IdentityKeyContactSync#getIdentityKeyFromPhoneNumber");
            bkww[] bkwwVarArr = (bkww[]) new Function() { // from class: bvwq
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    return new bkww[]{((bkwv) obj2).a};
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }.apply(bkxc.c);
            int iIntValue = bkxc.c().intValue();
            for (bkww bkwwVar : bkwwVarArr) {
                if (((Integer) bkxc.b.getOrDefault(bkwwVar.toString(), -1)).intValue() > iIntValue) {
                    dqru.x("columnReference.toString()", iIntValue);
                }
            }
            bkwzVarA.m(bkwwVarArr);
            bkwzVarA.c(new Function() { // from class: bvwr
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    bkxb bkxbVar = (bkxb) obj2;
                    bkxbVar.ap(new dqpn("remote_registrations_table.identity_key", 6));
                    return bkxbVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            bkwzVarA.c(new Function() { // from class: bvws
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    bkxb bkxbVar = (bkxb) obj2;
                    bkxbVar.b(str);
                    return bkxbVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            dqqj dqqjVarP = bkwzVarA.b().p();
            try {
                bkwx bkwxVar = (bkwx) dqqjVarP;
                Object objC = bkwxVar.moveToFirst() ? bkwxVar.c() : null;
                fczl.a(dqqjVarP, null);
                if (objC == fcylVar) {
                    return fcylVar;
                }
                obj = objC;
                list2 = list;
            } finally {
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = bvwfVar.a;
            str = bvwfVar.e;
            fctl.b(obj);
            list2 = obj2;
        }
        byte[] bArr = (byte[]) obj;
        return bArr == null ? new bvwe(list2, fcvo.a, str) : new bvwe(list2, fcva.b(bArr), str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(final String str, fcxy fcxyVar) throws Throwable {
        bvwg bvwgVar;
        if (fcxyVar instanceof bvwg) {
            bvwgVar = (bvwg) fcxyVar;
            int i = bvwgVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bvwgVar.c = i - Integer.MIN_VALUE;
            } else {
                bvwgVar = new bvwg(this, fcxyVar);
            }
        }
        Object obj = bvwgVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bvwgVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            bvwgVar.d = str;
            bvwgVar.c = 1;
            bvzt bvztVarA = bvzw.a("IdentityKeyContactSync#getIdentityKeyFromPhoneNumber");
            bvztVarA.c(new Function() { // from class: bvwn
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    bvzv bvzvVar = (bvzv) obj2;
                    bvzvVar.b();
                    return bvzvVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            bvztVarA.c(new Function() { // from class: bvwo
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    bvzv bvzvVar = (bvzv) obj2;
                    bvzvVar.ap(new dqpj("remote_user_id_to_registration_id.remote_user_id", 1, String.valueOf(str)));
                    return bvzvVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            ekgb<bvxg> ekgbVarZ = bvztVarA.b().z();
            ekgbVarZ.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(ekgbVarZ, 10)), 16));
            for (bvxg bvxgVar : ekgbVarZ) {
                String strG = bvxgVar.g();
                strG.getClass();
                String strF = bvxgVar.f();
                strF.getClass();
                bwaa bwaaVar = new bwaa(strG, strF, "google_messages_v1");
                byte[] bArrH = bvxgVar.h();
                bArrH.getClass();
                fcti fctiVar = new fcti(bwaaVar, bArrH);
                linkedHashMap.put(fctiVar.a, fctiVar.b);
            }
            if (linkedHashMap == fcylVar) {
                return fcylVar;
            }
            obj = linkedHashMap;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = bvwgVar.d;
            fctl.b(obj);
        }
        Map map = (Map) obj;
        Set setKeySet = map.keySet();
        ArrayList arrayList = new ArrayList(fcva.p(setKeySet, 10));
        Iterator it = setKeySet.iterator();
        while (it.hasNext()) {
            arrayList.add(((bwaa) it.next()).b);
        }
        return new bvwe(arrayList, fcva.ao(map.values()), str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Type inference failed for r6v3. Raw type applied. Possible types: java.util.Iterator<E>, java.util.Iterator */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0115, code lost:
    
        if (r13 != r1) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0139, code lost:
    
        if (r13 != r1) goto L49;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r11v0, types: [bvwj] */
    /* JADX WARN: Type inference failed for: r12v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x0164 -> B:29:0x00a8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x0168 -> B:58:0x0177). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(bvxd bvxdVar, fcxy fcxyVar) {
        bvwh bvwhVar;
        Iterator it;
        bvwe bvweVar;
        Iterator it2;
        bvwe bvweVar2;
        List list;
        Iterator it3;
        Iterator it4;
        Iterator it5;
        if (fcxyVar instanceof bvwh) {
            bvwhVar = (bvwh) fcxyVar;
            int i = bvwhVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                bvwhVar.e = i - Integer.MIN_VALUE;
            } else {
                bvwhVar = new bvwh(this, fcxyVar);
            }
        }
        Object objK = bvwhVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = bvwhVar.e;
        if (i2 == 0) {
            fctl.b(objK);
            if (!this.d.a() && !this.e.a()) {
                return cbcw.i();
            }
            List listB = bvxdVar.e;
            listB.getClass();
            if (listB.isEmpty()) {
                bvxdVar.getClass();
                bvxb bvxbVar = (bvxb) bvxc.a.createBuilder();
                bvxbVar.getClass();
                DesugarCollections.unmodifiableList(((bvxc) bvxbVar.instance).c).getClass();
                evtg evtgVar = bvxdVar.b;
                evtgVar.getClass();
                bvxf.d(evtgVar, bvxbVar);
                bvxf.e(bvxbVar);
                evtg evtgVar2 = bvxdVar.d;
                evtgVar2.getClass();
                bvxf.c(evtgVar2, bvxbVar);
                String str = bvxdVar.c;
                str.getClass();
                bvxf.b(str, bvxbVar);
                listB = fcva.b(bvxf.a(bvxbVar));
            }
            it5 = listB.iterator();
            while (it5.hasNext()) {
            }
            return cbcw.i();
        }
        if (i2 == 1) {
            ?? r12 = bvwhVar.a;
            fctl.b(objK);
            it4 = r12;
            bvweVar = (bvwe) objK;
            it3 = it4;
            bvweVar2 = bvweVar;
            it2 = it3;
            list = bvweVar2.b;
            if (list.size() > 1) {
            }
            it5 = it2;
            if (!bvweVar2.a()) {
            }
            while (it5.hasNext()) {
            }
            return cbcw.i();
        }
        if (i2 == 2) {
            ?? r122 = bvwhVar.a;
            fctl.b(objK);
            it = r122;
            bvweVar = (bvwe) objK;
            it3 = it;
            bvweVar2 = bvweVar;
            it2 = it3;
            list = bvweVar2.b;
            if (list.size() > 1) {
            }
            it5 = it2;
            if (!bvweVar2.a()) {
            }
            while (it5.hasNext()) {
            }
            return cbcw.i();
        }
        if (i2 != 3) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ?? r123 = bvwhVar.b;
        byte[] bArr = bvwhVar.g;
        bvweVar2 = bvwhVar.f;
        ?? r7 = bvwhVar.a;
        fctl.b(objK);
        Iterator it6 = r123;
        while (it6.hasNext()) {
            String str2 = (String) it6.next();
            bwaj bwajVar = this.c;
            String str3 = bvweVar2.c;
            bvwhVar.a = r7;
            bvwhVar.f = bvweVar2;
            bvwhVar.g = bArr;
            bvwhVar.b = it6;
            bvwhVar.e = 3;
            if (bwajVar.c(bArr, str2, str3, bvwhVar) == fcylVar) {
                break;
            }
        }
        it5 = r7;
        while (it5.hasNext()) {
            bvxc bvxcVar = (bvxc) it5.next();
            String str4 = bvxcVar.b;
            str4.getClass();
            if (str4.length() != 0) {
                evtg evtgVar3 = bvxcVar.d;
                evtgVar3.getClass();
                evtg evtgVar4 = bvxcVar.c;
                evtgVar4.getClass();
                ArrayList arrayList = new ArrayList(fcva.p(evtgVar4, 10));
                Iterator it7 = evtgVar4.iterator();
                while (it7.hasNext()) {
                    arrayList.add(((evqs) it7.next()).I());
                }
                String str5 = bvxcVar.b;
                str5.getClass();
                bvwe bvweVar3 = new bvwe(evtgVar3, arrayList, str5);
                if (bvweVar3.a() && bvweVar3.a.isEmpty()) {
                    String str6 = bvweVar3.c;
                    bvwhVar.a = it5;
                    bvwhVar.f = null;
                    bvwhVar.g = null;
                    bvwhVar.b = null;
                    bvwhVar.e = 1;
                    objK = l(str6, bvwhVar);
                    it4 = it5;
                } else if (bvweVar3.a()) {
                    String str7 = bvxcVar.b;
                    str7.getClass();
                    evtg evtgVar5 = bvxcVar.d;
                    evtgVar5.getClass();
                    bvwhVar.a = it5;
                    bvwhVar.f = null;
                    bvwhVar.g = null;
                    bvwhVar.b = null;
                    bvwhVar.e = 2;
                    objK = k(str7, evtgVar5, bvwhVar);
                    it = it5;
                } else {
                    bvweVar2 = bvweVar3;
                    it2 = it5;
                    list = bvweVar2.b;
                    if (list.size() > 1) {
                        ((ekrd) a.h().h("com/google/android/apps/messaging/shared/datamodel/etouffee/identitykeycontactsync/ContactKeysLoaderHandler", "processIdentityKeyParameters", 93, "ContactKeysLoaderHandler.kt")).q("One Phone Number with multiple identity keys");
                    }
                    it5 = it2;
                    if (!bvweVar2.a()) {
                        bArr = (byte[]) fcva.N(list);
                        r7 = it2;
                        it6 = bvweVar2.a.iterator();
                        while (it6.hasNext()) {
                        }
                        it5 = r7;
                    }
                    while (it5.hasNext()) {
                    }
                }
                return fcylVar;
            }
        }
        return cbcw.i();
    }
}
