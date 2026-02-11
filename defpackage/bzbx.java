package defpackage;

import j$.util.Optional;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bzbx implements bypt {
    public final fcsu a;
    public final aipo b;
    public final fcyh c;
    public final String d;
    public final bzbe e;
    public final bzce f;
    public final int g;
    public final bzgt h;
    public final bzhe i;
    private final ains j;
    private final fdjx k;
    private final fcsu l;
    private final fcsu m;
    private final bzba n;
    private final bzbb o;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bzbx(bzgu bzguVar, bzhf bzhfVar, fcsu fcsuVar, ains ainsVar, aipo aipoVar, fdjx fdjxVar, fcyh fcyhVar, fcsu fcsuVar2, fcsu fcsuVar3, String str, bzba bzbaVar, bzbb bzbbVar, bzbe bzbeVar, bzce bzceVar, int i) {
        this.a = fcsuVar;
        this.j = ainsVar;
        this.b = aipoVar;
        this.k = fdjxVar;
        this.c = fcyhVar;
        this.l = fcsuVar2;
        this.m = fcsuVar3;
        this.d = str;
        this.n = bzbaVar;
        this.o = bzbbVar;
        this.e = bzbeVar;
        this.f = bzceVar;
        this.g = i;
        dqsn dqsnVar = (dqsn) bzguVar.a.b();
        dqsnVar.getClass();
        fcyh fcyhVar2 = (fcyh) bzguVar.b.b();
        fcyhVar2.getClass();
        apon aponVar = (apon) bzguVar.c.b();
        aponVar.getClass();
        this.h = new bzgt(dqsnVar, fcyhVar2, aponVar, str, bzbaVar, bzbbVar, bzbeVar, bzceVar, fcsuVar2, fcsuVar3);
        ains ainsVar2 = (ains) bzhfVar.a.b();
        ainsVar2.getClass();
        cden cdenVar = (cden) bzhfVar.b.b();
        cdenVar.getClass();
        apqc apqcVar = (apqc) bzhfVar.c.b();
        apqcVar.getClass();
        fdjx fdjxVar2 = (fdjx) bzhfVar.d.b();
        fdjxVar2.getClass();
        ((fdjx) bzhfVar.e.b()).getClass();
        aukz aukzVar = (aukz) bzhfVar.f.b();
        aukzVar.getClass();
        this.i = new bzhe(ainsVar2, cdenVar, apqcVar, fdjxVar2, aukzVar, str, bzbaVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bypt
    public final eiju a(ekgb ekgbVar, Optional optional) {
        ekgbVar.getClass();
        return auvw.c(this.k, fcyi.a, fdjz.a, new bzbg(this, ekgbVar, optional, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bypt
    public final eiju b(String str, String str2, int i, boolean z) {
        str2.getClass();
        return auvw.c(this.k, fcyi.a, fdjz.a, new bzbt(this, z, str2, str, i, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bypt
    public final eiju c(String str, String str2, int i) {
        str.getClass();
        str2.getClass();
        return auvw.c(this.k, fcyi.a, fdjz.a, new bzbm(this, str2, str, i, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final bzbz d() {
        return new bzbz("(batch)", 3, new bzch("unknown", 0, 0, this.g));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Type inference failed for r5v1. Raw type applied. Possible types: java.util.Iterator<E>, java.util.Iterator */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ef A[LOOP:0: B:33:0x00e9->B:35:0x00ef, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0137 A[LOOP:1: B:37:0x0131->B:39:0x0137, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r14v3, types: [byqu] */
    /* JADX WARN: Type inference failed for: r25v0, types: [bzbx] */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(ekgb ekgbVar, Optional optional, fcxy fcxyVar) throws Throwable {
        bzbh bzbhVar;
        ekgb ekgbVar2;
        Optional optional2;
        Object objK;
        Object obj;
        bzbz bzbzVar;
        Map map;
        bzbz bzbzVar2;
        ?? r3;
        bzhh bzhhVar;
        Object next;
        Object obj2;
        if (fcxyVar instanceof bzbh) {
            bzbhVar = (bzbh) fcxyVar;
            int i = bzbhVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                bzbhVar.e = i - Integer.MIN_VALUE;
            } else {
                bzbhVar = new bzbh(this, fcxyVar);
            }
        }
        bzbh bzbhVar2 = bzbhVar;
        Object objD = bzbhVar2.c;
        fcyl fcylVar = fcyl.a;
        int i2 = bzbhVar2.e;
        Throwable th = null;
        if (i2 == 0) {
            fctl.b(objD);
            ekgbVar2 = ekgbVar;
            bzbhVar2.a = ekgbVar2;
            optional2 = optional;
            bzbhVar2.b = optional2;
            bzbhVar2.e = 1;
            objK = k(bzbhVar2);
            if (objK != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                bzbzVar = (bzbz) bzbhVar2.b;
                obj = bzbhVar2.a;
                fctl.b(objD);
                map = (Map) objD;
                if (map.size() == ((ekgb) obj).size()) {
                    throw new IllegalStateException("BatchInsertionController did not return results for every batch item");
                }
                bzbi bzbiVar = new bzbi(this, bzbzVar, null);
                bzbhVar2.a = obj;
                bzbhVar2.b = bzbzVar;
                bzbhVar2.e = 3;
                objD = bzfl.d(map, bzbiVar, bzbhVar2);
                if (objD != fcylVar) {
                    bzbzVar2 = bzbzVar;
                    r3 = obj;
                    bzhe bzheVar = this.i;
                    int i3 = this.g;
                    Map map2 = (Map) objD;
                    LinkedHashMap linkedHashMap = new LinkedHashMap(fddu.f(fcwa.a(fcva.p((Iterable) r3, 10)), 16));
                    while (r3.hasNext()) {
                    }
                    Throwable th2 = th;
                    bzbzVar2.getClass();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(fcwa.a(linkedHashMap.size()));
                    while (r0.hasNext()) {
                    }
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    while (r2.hasNext()) {
                    }
                    List listAo = fcva.ao(linkedHashMap3.keySet());
                    LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                    while (r6.hasNext()) {
                    }
                    List listAo2 = fcva.ao(linkedHashMap4.keySet());
                    LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                    while (r8.hasNext()) {
                    }
                    List listAo3 = fcva.ao(linkedHashMap5.keySet());
                    eksp ekspVar = bzhe.a;
                    eksl ekslVar = (eksl) ekspVar.h();
                    Integer numValueOf = Integer.valueOf(linkedHashMap2.size());
                    String str = bzheVar.e;
                    ekslVar.K("Inserted %d %s rows in a batch. %d successful, %d failed, %d skipped", numValueOf, str, Integer.valueOf(listAo.size()), Integer.valueOf(listAo3.size()), Integer.valueOf(listAo2.size()));
                    ains ainsVar = bzheVar.b;
                    bzhhVar = bzhh.d;
                    if (bzhhVar.ordinal() == 3) {
                    }
                }
                return fcylVar;
            }
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bzbzVar2 = (bzbz) bzbhVar2.b;
            Object obj3 = bzbhVar2.a;
            fctl.b(objD);
            r3 = obj3;
            bzhe bzheVar2 = this.i;
            int i32 = this.g;
            Map map22 = (Map) objD;
            LinkedHashMap linkedHashMap6 = new LinkedHashMap(fddu.f(fcwa.a(fcva.p((Iterable) r3, 10)), 16));
            for (byiv byivVar : r3) {
                String str2 = byivVar.e;
                str2.getClass();
                Object obj4 = map22.get(str2);
                obj4.getClass();
                Throwable th3 = th;
                Object obj5 = ((fctk) obj4).a;
                byivVar.getClass();
                linkedHashMap6.put(str2, new bzhb(obj5, byivVar));
                th = th3;
            }
            Throwable th22 = th;
            bzbzVar2.getClass();
            LinkedHashMap linkedHashMap22 = new LinkedHashMap(fcwa.a(linkedHashMap6.size()));
            for (Map.Entry entry : linkedHashMap6.entrySet()) {
                Object key = entry.getKey();
                Object obj6 = ((bzhb) entry.getValue()).a;
                String str3 = (String) entry.getKey();
                bzch bzchVar = bzbzVar2.b;
                linkedHashMap22.put(key, new bzha(obj6, bzbz.a(bzbzVar2, str3, new bzch(bzchVar.a, ((bzhb) entry.getValue()).b.f, ((bzhb) entry.getValue()).b.h, bzchVar.e), 2)));
            }
            LinkedHashMap linkedHashMap32 = new LinkedHashMap();
            for (Map.Entry entry2 : linkedHashMap22.entrySet()) {
                if (fctk.d(((bzha) entry2.getValue()).a)) {
                    linkedHashMap32.put(entry2.getKey(), entry2.getValue());
                }
            }
            List listAo4 = fcva.ao(linkedHashMap32.keySet());
            LinkedHashMap linkedHashMap42 = new LinkedHashMap();
            for (Map.Entry entry3 : linkedHashMap22.entrySet()) {
                if (((bzha) entry3.getValue()).a instanceof fctj) {
                    Throwable thC = fctk.c(((bzha) entry3.getValue()).a);
                    thC.getClass();
                    if (bzgz.b(thC)) {
                        linkedHashMap42.put(entry3.getKey(), entry3.getValue());
                    }
                }
            }
            List listAo22 = fcva.ao(linkedHashMap42.keySet());
            LinkedHashMap linkedHashMap52 = new LinkedHashMap();
            for (Map.Entry entry4 : linkedHashMap22.entrySet()) {
                if (((bzha) entry4.getValue()).a instanceof fctj) {
                    Throwable thC2 = fctk.c(((bzha) entry4.getValue()).a);
                    thC2.getClass();
                    if (!bzgz.b(thC2)) {
                        linkedHashMap52.put(entry4.getKey(), entry4.getValue());
                    }
                }
            }
            List listAo32 = fcva.ao(linkedHashMap52.keySet());
            eksp ekspVar2 = bzhe.a;
            eksl ekslVar2 = (eksl) ekspVar2.h();
            Integer numValueOf2 = Integer.valueOf(linkedHashMap22.size());
            String str4 = bzheVar2.e;
            ekslVar2.K("Inserted %d %s rows in a batch. %d successful, %d failed, %d skipped", numValueOf2, str4, Integer.valueOf(listAo4.size()), Integer.valueOf(listAo32.size()), Integer.valueOf(listAo22.size()));
            ains ainsVar2 = bzheVar2.b;
            bzhhVar = bzhh.d;
            if (bzhhVar.ordinal() == 3) {
                throw th22;
            }
            ainsVar2.e(bzhhVar.a(str4).concat(".BatchSize"), linkedHashMap22.size());
            if (bzhhVar.ordinal() != 3) {
                throw th22;
            }
            ainsVar2.e(bzhhVar.a(str4).concat(".SuccessPercent"), (listAo4.size() * 100) / linkedHashMap22.size());
            bzheVar2.f.f(listAo4, ((bzha) fcva.M(linkedHashMap22.values())).b);
            ainsVar2.f(bzhhVar.c(str4), 22, listAo4.size());
            LinkedHashMap linkedHashMap7 = new LinkedHashMap(fcwa.a(linkedHashMap22.size()));
            for (Map.Entry entry5 : linkedHashMap22.entrySet()) {
                Object key2 = entry5.getKey();
                Object obj7 = linkedHashMap22.get(entry5.getKey());
                obj7.getClass();
                bzbz bzbzVar3 = ((bzha) obj7).b;
                Object obj8 = linkedHashMap22.get(entry5.getKey());
                obj8.getClass();
                Object obj9 = ((bzha) obj8).a;
                if (true == (obj9 instanceof fctj)) {
                    obj9 = th22;
                }
                bzff bzffVar = (bzff) obj9;
                Object objB = bzheVar2.b(((bzha) entry5.getValue()).a, avbk.CMS_EVENT_TYPE_CREATE_TRIGGERED, bzbzVar3, (bzffVar == null || (obj2 = bzffVar.b) == null) ? Optional.empty() : Optional.of(obj2));
                if (objB instanceof fctj) {
                    Throwable thC3 = fctk.c(objB);
                    thC3.getClass();
                    bzheVar2.c(bzhhVar, thC3);
                }
                bzheVar2.e(objB, bzbzVar3);
                bzheVar2.d(objB, bzbzVar3);
                Throwable thC4 = fctk.c(objB);
                if (thC4 != null) {
                    ((eksl) ((eksl) ekspVar2.j()).g(thC4)).t("Could not backup %s row", str4);
                }
                if (fctk.d(objB)) {
                    objB = new byqt();
                }
                Throwable thC5 = fctk.c(objB);
                if (thC5 != null) {
                    try {
                        objB = byqp.a(thC5, ((bzha) entry5.getValue()).b.b.b);
                    } catch (Throwable th4) {
                        objB = fctl.a(th4);
                    }
                }
                fctl.b(objB);
                linkedHashMap7.put(key2, (byqv) objB);
            }
            Iterator it = linkedHashMap7.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = th22;
                    break;
                }
                next = it.next();
                if (((byqv) next) instanceof byqu) {
                    break;
                }
            }
            ?? r14 = next instanceof byqu ? (byqu) next : th22;
            Collection collectionValues = linkedHashMap6.values();
            LinkedHashMap linkedHashMap8 = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(collectionValues, 10)), 16));
            Iterator it2 = collectionValues.iterator();
            while (it2.hasNext()) {
                byiv byivVar2 = ((bzhb) it2.next()).b;
                Object obj10 = linkedHashMap7.get(byivVar2.e);
                obj10.getClass();
                linkedHashMap8.put(byivVar2, (byqv) obj10);
            }
            return new byhd(i32, linkedHashMap8, r14);
        }
        optional2 = (Optional) bzbhVar2.b;
        ?? r4 = bzbhVar2.a;
        fctl.b(objD);
        objK = objD;
        ekgbVar2 = r4;
        Optional optional3 = optional2;
        bnar bnarVar = (bnar) objK;
        bzbz bzbzVarD = d();
        bzgt bzgtVar = this.h;
        ArrayList arrayList = new ArrayList(fcva.p(ekgbVar2, 10));
        Iterator it3 = ekgbVar2.iterator();
        while (it3.hasNext()) {
            String str5 = ((byiv) it3.next()).e;
            str5.getClass();
            arrayList.add(str5);
        }
        bzbhVar2.a = ekgbVar2;
        bzbhVar2.b = bzbzVarD;
        bzbhVar2.e = 2;
        Object objE = bzgtVar.e(arrayList, 3, bnarVar, bzbzVarD, optional3, bzbhVar2);
        if (objE != fcylVar) {
            obj = ekgbVar2;
            objD = objE;
            bzbzVar = bzbzVarD;
            map = (Map) objD;
            if (map.size() == ((ekgb) obj).size()) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(String str, bzbz bzbzVar, fcxy fcxyVar) {
        bzbn bzbnVar;
        if (fcxyVar instanceof bzbn) {
            bzbnVar = (bzbn) fcxyVar;
            int i = bzbnVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bzbnVar.c = i - Integer.MIN_VALUE;
            } else {
                bzbnVar = new bzbn(this, fcxyVar);
            }
        }
        Object objA = bzbnVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bzbnVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            String strB = bzhh.b.b(this.d);
            aipo aipoVar = this.b;
            bzbo bzboVar = new bzbo(this, str, bzbzVar, null);
            bzbnVar.c = 1;
            objA = aipq.a(aipoVar, strB, bzboVar, bzbnVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        return ((fctk) objA).a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(boolean z, String str, String str2, int i, fcxy fcxyVar) {
        bzbp bzbpVar;
        if (fcxyVar instanceof bzbp) {
            bzbpVar = (bzbp) fcxyVar;
            int i2 = bzbpVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bzbpVar.c = i2 - Integer.MIN_VALUE;
            } else {
                bzbpVar = new bzbp(this, fcxyVar);
            }
        }
        Object obj = bzbpVar.a;
        Object obj2 = fcyl.a;
        int i3 = bzbpVar.c;
        if (i3 != 0) {
            if (i3 != 1 && i3 != 2 && i3 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return ((fctk) obj).a;
        }
        fctl.b(obj);
        bzbz bzbzVar = new bzbz(str, true != z ? 1 : 2, new bzch(str2, i, 0, this.g));
        if ((bzas.a(9) & i) == bzas.a(9)) {
            bzbpVar.c = 1;
            Object objF = f(str, bzbzVar, bzbpVar);
            if (objF != obj2) {
                return objF;
            }
        } else if (bypr.a(i)) {
            bzbpVar.c = 2;
            Object objJ = j(str, bzbzVar, bzbpVar);
            if (objJ != obj2) {
                return objJ;
            }
        } else {
            bzbpVar.c = 3;
            Object objH = h(str, bzbzVar, bzbpVar);
            if (objH != obj2) {
                return objH;
            }
        }
        return obj2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(String str, bzbz bzbzVar, fcxy fcxyVar) {
        bzbq bzbqVar;
        if (fcxyVar instanceof bzbq) {
            bzbqVar = (bzbq) fcxyVar;
            int i = bzbqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bzbqVar.c = i - Integer.MIN_VALUE;
            } else {
                bzbqVar = new bzbq(this, fcxyVar);
            }
        }
        Object objA = bzbqVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bzbqVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            String strB = bzhh.c.b(this.d);
            aipo aipoVar = this.b;
            bzbr bzbrVar = new bzbr(this, str, bzbzVar, null);
            bzbqVar.c = 1;
            objA = aipq.a(aipoVar, strB, bzbrVar, bzbqVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        return ((fctk) objA).a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0096 A[Catch: all -> 0x00a9, TryCatch #1 {all -> 0x00a9, blocks: (B:14:0x002f, B:36:0x008c, B:38:0x0096, B:40:0x009e, B:41:0x00a5, B:19:0x003f, B:52:0x00c9, B:22:0x004d, B:31:0x006d, B:33:0x0070, B:48:0x00b1, B:27:0x005b), top: B:57:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009e A[Catch: all -> 0x00a9, TryCatch #1 {all -> 0x00a9, blocks: (B:14:0x002f, B:36:0x008c, B:38:0x0096, B:40:0x009e, B:41:0x00a5, B:19:0x003f, B:52:0x00c9, B:22:0x004d, B:31:0x006d, B:33:0x0070, B:48:0x00b1, B:27:0x005b), top: B:57:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(String str, bzbz bzbzVar, fcxy fcxyVar) {
        bzbs bzbsVar;
        Exception exc;
        bzbz bzbzVar2;
        String str2;
        bzbx bzbxVar;
        bzgt bzgtVar;
        List listB;
        int i;
        String str3;
        fctk fctkVar;
        if (fcxyVar instanceof bzbs) {
            bzbsVar = (bzbs) fcxyVar;
            int i2 = bzbsVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bzbsVar.d = i2 - Integer.MIN_VALUE;
            } else {
                bzbsVar = new bzbs(this, fcxyVar);
            }
        }
        bzbs bzbsVar2 = bzbsVar;
        Object objK = bzbsVar2.b;
        fcyl fcylVar = fcyl.a;
        int i3 = bzbsVar2.d;
        try {
            if (i3 == 0) {
                fctl.b(objK);
                try {
                    bzbsVar2.a = str;
                    bzbsVar2.e = bzbzVar;
                    bzbsVar2.f = this;
                    bzbsVar2.d = 1;
                    objK = k(bzbsVar2);
                    if (objK != fcylVar) {
                        bzbzVar2 = bzbzVar;
                        str2 = str;
                        bzbxVar = this;
                        bnar bnarVar = (bnar) objK;
                        bzgt bzgtVar2 = bzbxVar.h;
                        List listB2 = fcva.b(str2);
                        int i4 = bzbzVar2.c;
                        Optional optionalEmpty = Optional.empty();
                        bzbsVar2.a = str2;
                        bzbsVar2.e = null;
                        bzbsVar2.f = null;
                        bzbsVar2.d = 3;
                        objK = bzgtVar2.e(listB2, i4, bnarVar, bzbzVar2, optionalEmpty, bzbsVar2);
                        if (objK != fcylVar) {
                        }
                    }
                } catch (Exception e) {
                    exc = e;
                    bzbzVar2 = bzbzVar;
                    str2 = str;
                    bzbxVar = this;
                    bzgtVar = bzbxVar.h;
                    listB = fcva.b(str2);
                    i = bzbzVar2.c;
                    bzbsVar2.a = exc;
                    bzbsVar2.e = null;
                    bzbsVar2.f = null;
                    bzbsVar2.d = 2;
                    if (bzgtVar.g(listB, i, exc, bzbsVar2) != fcylVar) {
                        throw exc;
                    }
                    return fcylVar;
                }
            } else {
                if (i3 != 1) {
                    if (i3 == 2) {
                        Exception exc2 = (Exception) bzbsVar2.a;
                        fctl.b(objK);
                        throw exc2;
                    }
                    if (i3 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str3 = (String) bzbsVar2.a;
                    fctl.b(objK);
                    fctkVar = (fctk) ((Map) objK).get(str3);
                    if (fctkVar != null) {
                        throw new IllegalStateException("Batch returned incomplete results.");
                    }
                    Object obj = fctkVar.a;
                    fctl.b(obj);
                    return (bzff) obj;
                }
                bzbxVar = bzbsVar2.f;
                bzbz bzbzVar3 = bzbsVar2.e;
                String str4 = (String) bzbsVar2.a;
                try {
                    fctl.b(objK);
                    bzbzVar2 = bzbzVar3;
                    str2 = str4;
                    try {
                        bnar bnarVar2 = (bnar) objK;
                        bzgt bzgtVar22 = bzbxVar.h;
                        List listB22 = fcva.b(str2);
                        int i42 = bzbzVar2.c;
                        Optional optionalEmpty2 = Optional.empty();
                        bzbsVar2.a = str2;
                        bzbsVar2.e = null;
                        bzbsVar2.f = null;
                        bzbsVar2.d = 3;
                        objK = bzgtVar22.e(listB22, i42, bnarVar2, bzbzVar2, optionalEmpty2, bzbsVar2);
                        if (objK != fcylVar) {
                            str3 = str2;
                            fctkVar = (fctk) ((Map) objK).get(str3);
                            if (fctkVar != null) {
                            }
                        }
                    } catch (Exception e2) {
                        exc = e2;
                        bzgtVar = bzbxVar.h;
                        listB = fcva.b(str2);
                        i = bzbzVar2.c;
                        bzbsVar2.a = exc;
                        bzbsVar2.e = null;
                        bzbsVar2.f = null;
                        bzbsVar2.d = 2;
                        if (bzgtVar.g(listB, i, exc, bzbsVar2) != fcylVar) {
                        }
                        return fcylVar;
                    }
                } catch (Exception e3) {
                    exc = e3;
                    bzbzVar2 = bzbzVar3;
                    str2 = str4;
                    bzgtVar = bzbxVar.h;
                    listB = fcva.b(str2);
                    i = bzbzVar2.c;
                    bzbsVar2.a = exc;
                    bzbsVar2.e = null;
                    bzbsVar2.f = null;
                    bzbsVar2.d = 2;
                    if (bzgtVar.g(listB, i, exc, bzbsVar2) != fcylVar) {
                    }
                    return fcylVar;
                }
            }
            return fcylVar;
        } catch (Throwable th) {
            return fctl.a(th);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(String str, bzbz bzbzVar, fcxy fcxyVar) {
        bzbu bzbuVar;
        if (fcxyVar instanceof bzbu) {
            bzbuVar = (bzbu) fcxyVar;
            int i = bzbuVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bzbuVar.c = i - Integer.MIN_VALUE;
            } else {
                bzbuVar = new bzbu(this, fcxyVar);
            }
        }
        Object objA = bzbuVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bzbuVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            String strB = bzhh.a.b(this.d);
            aipo aipoVar = this.b;
            bzbw bzbwVar = new bzbw(this, bzbzVar, str, null);
            bzbuVar.c = 1;
            objA = aipq.a(aipoVar, strB, bzbwVar, bzbuVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        return ((fctk) objA).a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object k(fcxy fcxyVar) {
        return fdin.a(eicg.a(this.c), new bzbk(null, this, new cpyt()), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(bzff bzffVar, String str, fcxy fcxyVar) throws Throwable {
        bzbj bzbjVar;
        if (fcxyVar instanceof bzbj) {
            bzbjVar = (bzbj) fcxyVar;
            int i = bzbjVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bzbjVar.c = i - Integer.MIN_VALUE;
            } else {
                bzbjVar = new bzbj(this, fcxyVar);
            }
        }
        Object objC = bzbjVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bzbjVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            bzba bzbaVar = this.n;
            String str2 = bzffVar.a.a;
            bzbjVar.d = bzffVar;
            bzbjVar.e = str;
            bzbjVar.c = 1;
            objC = bzbaVar.c(str, str2);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = bzbjVar.e;
            bzffVar = bzbjVar.d;
            fctl.b(objC);
        }
        ains ainsVar = this.j;
        String str3 = this.d;
        bzau bzauVar = (bzau) objC;
        bzhh bzhhVar = bzhh.c;
        if (bzhhVar.ordinal() != 2) {
            throw null;
        }
        String strA = bzhhVar.a(str3);
        ainsVar.e(strA.concat(".AlreadyExists"), bzauVar.c);
        cpyi cpyiVar = cpyi.UNKNOWN;
        int iOrdinal = bzauVar.ordinal();
        if (iOrdinal == 0) {
            return bzffVar;
        }
        if (iOrdinal != 1) {
            throw new fctg();
        }
        throw new bzdg(str3, str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(Object obj, String str, fcxy fcxyVar) {
        bzbl bzblVar;
        if (fcxyVar instanceof bzbl) {
            bzblVar = (bzbl) fcxyVar;
            int i = bzblVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bzblVar.c = i - Integer.MIN_VALUE;
            } else {
                bzblVar = new bzbl(this, fcxyVar);
            }
        }
        Object objL = bzblVar.a;
        Object obj2 = fcyl.a;
        int i2 = bzblVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objL);
                if (!fctk.d(obj)) {
                    return obj;
                }
                bzff bzffVar = (bzff) obj;
                if (!bzffVar.a.b) {
                    return bzffVar;
                }
                bzblVar.c = 1;
                objL = l(bzffVar, str, bzblVar);
                if (objL == obj2) {
                    return obj2;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objL);
            }
            return (bzff) objL;
        } catch (Throwable th) {
            return fctl.a(th);
        }
    }
}
