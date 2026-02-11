package defpackage;

import android.text.TextUtils;
import io.grpc.Status;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bzda implements bzce {
    private static final ekrg c = ekrg.c("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/backup/conversations/CmsConversationsUpdater");
    public final cpmc a;
    public final fcyh b;
    private final aqfr d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bzda(cpmc cpmcVar, aqfr aqfrVar, fcyh fcyhVar) {
        cpmcVar.getClass();
        aqfrVar.getClass();
        fcyhVar.getClass();
        this.a = cpmcVar;
        this.d = aqfrVar;
        this.b = fcyhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:67:0x0022 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:77:0x0163 */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0121, code lost:
    
        if (r12 != r1) goto L14;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r10v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v0, types: [bzbz] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r9v0, types: [bzda] */
    @Override // defpackage.bzce
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Map map, bzbz bzbzVar, fcxy fcxyVar) throws Throwable {
        bzcs bzcsVar;
        Exception e;
        List list;
        List listA;
        Map linkedHashMap;
        Map map2;
        List list2;
        if (fcxyVar instanceof bzcs) {
            bzcsVar = (bzcs) fcxyVar;
            int i = bzcsVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                bzcsVar.e = i - Integer.MIN_VALUE;
            } else {
                bzcsVar = new bzcs(this, fcxyVar);
            }
        }
        Object objD = bzcsVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = bzcsVar.e;
        try {
            if (i2 == 0) {
                fctl.b(objD);
                try {
                    List listAo = fcva.ao(map.entrySet());
                    ArrayList arrayList = new ArrayList(fcva.p(listAo, 10));
                    Iterator it = listAo.iterator();
                    while (it.hasNext()) {
                        arrayList.add((eqjv) ((Map.Entry) it.next()).getValue());
                    }
                    eiju eijuVarA = this.a.a(arrayList, cpxz.b(bzbzVar.c));
                    bzcsVar.a = map;
                    bzcsVar.b = listAo;
                    bzcsVar.e = 1;
                    Object objC = fdxs.c(eijuVarA, bzcsVar);
                    if (objC != fcylVar) {
                        bzbzVar = map;
                        list = listAo;
                        objD = objC;
                    }
                    return fcylVar;
                } catch (Exception e2) {
                    e = e2;
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(fcwa.a(map.size()));
                    Iterator it2 = map.entrySet().iterator();
                    while (it2.hasNext()) {
                        linkedHashMap2.put(((Map.Entry) it2.next()).getKey(), new fctk(fctl.a(e)));
                    }
                    return linkedHashMap2;
                }
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ?? r10 = bzcsVar.b;
                ?? r11 = bzcsVar.a;
                fctl.b(objD);
                list2 = r10;
                map2 = r11;
                Map map3 = map2;
                List list3 = list2;
                map = map3;
                linkedHashMap = (Map) objD;
                bzbzVar = map;
                listA = list3;
                return bzhg.b(listA, linkedHashMap);
            }
            ?? r102 = bzcsVar.b;
            Object obj = bzcsVar.a;
            fctl.b(objD);
            list = r102;
            bzbzVar = obj;
            eqic eqicVar = (eqic) objD;
            ArrayList arrayList2 = new ArrayList(fcva.p(list, 10));
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                arrayList2.add((String) ((Map.Entry) it3.next()).getKey());
            }
            evtg evtgVar = eqicVar.b;
            evtgVar.getClass();
            evtg evtgVar2 = eqicVar.c;
            evtgVar2.getClass();
            listA = bzhg.a(arrayList2, evtgVar, evtgVar2, new fdap() { // from class: bzcq
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj2) {
                    eqjv eqjvVar = (eqjv) obj2;
                    eqjvVar.getClass();
                    String str = eqjvVar.c;
                    str.getClass();
                    return str;
                }
            });
            if (!this.d.a()) {
                linkedHashMap = new LinkedHashMap(fcwa.a(bzbzVar.size()));
                for (Map.Entry entry : bzbzVar.entrySet()) {
                    linkedHashMap.put(entry.getKey(), new fctk(((eqjv) entry.getValue()).c));
                }
                return bzhg.b(listA, linkedHashMap);
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : listA) {
                if (((bzgw) obj2).c.getCode() == Status.Code.ALREADY_EXISTS) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList arrayList4 = new ArrayList(fcva.p(arrayList3, 10));
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                arrayList4.add(((bzgw) it4.next()).a);
            }
            bzcsVar.a = bzbzVar;
            bzcsVar.b = listA;
            bzcsVar.e = 2;
            objD = d(arrayList4, bzcsVar);
            list2 = listA;
            map2 = bzbzVar;
        } catch (Exception e3) {
            Map map4 = bzbzVar;
            e = e3;
            map = map4;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.bzce
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, bzbz bzbzVar, fcxy fcxyVar) {
        bzct bzctVar;
        if (fcxyVar instanceof bzct) {
            bzctVar = (bzct) fcxyVar;
            int i = bzctVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bzctVar.c = i - Integer.MIN_VALUE;
            } else {
                bzctVar = new bzct(this, fcxyVar);
            }
        }
        Object objC = bzctVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bzctVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objC);
                eiju eijuVarAd = this.a.ad(str, cpxz.b(bzbzVar.c));
                bzctVar.d = str;
                bzctVar.c = 1;
                objC = fdxs.c(eijuVarAd, bzctVar);
                if (objC == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = bzctVar.d;
                fctl.b(objC);
            }
            return new bzcb(str, !((Boolean) objC).booleanValue());
        } catch (Throwable th) {
            return fctl.a(th);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(Collection collection, fcxy fcxyVar) throws Throwable {
        bzcu bzcuVar;
        if (fcxyVar instanceof bzcu) {
            bzcuVar = (bzcu) fcxyVar;
            int i = bzcuVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bzcuVar.c = i - Integer.MIN_VALUE;
            } else {
                bzcuVar = new bzcu(this, fcxyVar);
            }
        }
        Object objA = bzcuVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bzcuVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            LinkedHashMap linkedHashMap = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(collection, 10)), 16));
            for (Object obj : collection) {
                linkedHashMap.put(obj, new fctk(true));
            }
            fdap fdapVar = new fdap() { // from class: bzcp
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj2) {
                    String str = (String) obj2;
                    str.getClass();
                    return new bzdf(str);
                }
            };
            bzcv bzcvVar = new bzcv(this, null);
            bzcuVar.c = 1;
            objA = bzfl.a(linkedHashMap, fdapVar, bzcvVar, bzcuVar);
            if (objA != fcylVar) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
            return objA;
        }
        fctl.b(objA);
        bzcw bzcwVar = new bzcw(this, null);
        bzcuVar.c = 2;
        Object objD = bzfl.d((Map) objA, new bzfh(bzcwVar, null), bzcuVar);
        return objD == fcylVar ? fcylVar : objD;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: c(Ljava/lang/Object;Lbzbz;Ljava/util/EnumSet;Lfcxy;)Ljava/lang/Object; */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // defpackage.bzce
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(eqjv eqjvVar, bzbz bzbzVar, EnumSet enumSet, fcxy fcxyVar) {
        bzcz bzczVar;
        fbtf e;
        eqjv eqjvVar2;
        bzda bzdaVar;
        if (fcxyVar instanceof bzcz) {
            bzczVar = (bzcz) fcxyVar;
            int i = bzczVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bzczVar.c = i - Integer.MIN_VALUE;
            } else {
                bzczVar = new bzcz(this, fcxyVar);
            }
        }
        Object objC = bzczVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bzczVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objC);
                evrv evrvVar = (evrv) evrw.a.createBuilder();
                evrvVar.getClass();
                evrx.b(evrvVar);
                evrvVar.a("opaque_data_entries");
                if (enumSet.contains(bzcg.b)) {
                    evrx.b(evrvVar);
                    evrvVar.a("conversation_snippet");
                    evrx.b(evrvVar);
                    evrvVar.a("interaction_state");
                }
                if (enumSet.contains(bzcg.a)) {
                    evrx.b(evrvVar);
                    evrvVar.a("extended_detail");
                }
                if (this.d.a() && !TextUtils.isEmpty(eqjvVar.d)) {
                    evrx.b(evrvVar);
                    evrvVar.a("correlation_id");
                }
                try {
                    eiju eijuVarT = this.a.T(eqjvVar, evrx.a(evrvVar), cpxz.b(bzbzVar.c));
                    bzczVar.d = eqjvVar;
                    bzczVar.e = bzbzVar;
                    bzczVar.f = this;
                    bzczVar.c = 1;
                    objC = fdxs.c(eijuVarT, bzczVar);
                    if (objC == fcylVar) {
                        return fcylVar;
                    }
                    eqjvVar2 = eqjvVar;
                    bzdaVar = this;
                } catch (fbtf e2) {
                    e = e2;
                    eqjvVar2 = eqjvVar;
                    bzdaVar = this;
                    if (bzdaVar.d.a() || e.a.getCode() != Status.h.getCode()) {
                        throw e;
                    }
                    ekrw ekrwVarJ = c.j();
                    ekrwVarJ.X(eksq.a, "BugleCms");
                    ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/backup/conversations/CmsConversationsUpdater", "update-BWLJW6A", 72, "CmsConversationsUpdater.kt")).I("Update conversation hit ALREADY_EXISTS error, correlation_id = %s, cms_id = %s, bugle_id = %s", eqjvVar2.d, eqjvVar2.c, bzbzVar.a);
                    throw new bzcr();
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bzdaVar = bzczVar.f;
                bzbzVar = bzczVar.e;
                eqjvVar2 = bzczVar.d;
                try {
                    fctl.b(objC);
                } catch (fbtf e3) {
                    e = e3;
                    if (bzdaVar.d.a()) {
                    }
                    throw e;
                }
            }
            String str = ((eqjv) objC).c;
            str.getClass();
            return new bzcd(str);
        } catch (Throwable th) {
            return fctl.a(th);
        }
    }
}
