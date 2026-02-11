package defpackage;

import j$.util.Map;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bzgt {
    private static final cqce k = cqce.g("BugleCms", "CmsBatchInsertionController");
    public final dqsn a;
    public final fcyh b;
    public final String c;
    public final bzba d;
    public final bzbb e;
    public final bzbe f;
    public final bzce g;
    public final fcsu h;
    public final fcsu i;
    public final eksp j = eksp.c("BugleCms");
    private final apon l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bzgt(dqsn dqsnVar, fcyh fcyhVar, apon aponVar, String str, bzba bzbaVar, bzbb bzbbVar, bzbe bzbeVar, bzce bzceVar, fcsu fcsuVar, fcsu fcsuVar2) {
        this.a = dqsnVar;
        this.b = fcyhVar;
        this.l = aponVar;
        this.c = str;
        this.d = bzbaVar;
        this.e = bzbbVar;
        this.f = bzbeVar;
        this.g = bzceVar;
        this.h = fcsuVar;
        this.i = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00dd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Map map, bnar bnarVar, final bzbz bzbzVar, Optional optional, fcxy fcxyVar) throws Throwable {
        bzfz bzfzVar;
        Map map2;
        bzbz bzbzVar2;
        Optional optional2;
        if (fcxyVar instanceof bzfz) {
            bzfzVar = (bzfz) fcxyVar;
            int i = bzfzVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bzfzVar.c = i - Integer.MIN_VALUE;
            } else {
                bzfzVar = new bzfz(this, fcxyVar);
            }
        }
        Object objD = bzfzVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bzfzVar.c;
        if (i2 == 0) {
            fctl.b(objD);
            final fdap fdapVar = new fdap() { // from class: bzfr
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    carg cargVar = (carg) obj;
                    cargVar.getClass();
                    int i3 = bzbzVar.b.e;
                    long jA = cargVar.a.a();
                    carf carfVarA = cargVar.a(i3);
                    if (carfVarA != null) {
                        carfVarA.c = jA;
                    }
                    cargVar.c = care.a(i3);
                    return fctx.a;
                }
            };
            optional.ifPresent(new Consumer() { // from class: bzfs
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj) {
                    fdapVar.invoke(obj);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            LinkedHashMap linkedHashMap = new LinkedHashMap(fcwa.a(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), new fctk(entry.getValue()));
            }
            bzgg bzggVar = new bzgg(this, bnarVar, null);
            bzfzVar.d = bzbzVar;
            bzfzVar.e = optional;
            bzfzVar.c = 1;
            objD = bzfl.d(linkedHashMap, new bzfh(bzggVar, null), bzfzVar);
            if (objD != fcylVar) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objD);
                return objD;
            }
            optional2 = bzfzVar.e;
            bzbzVar2 = bzfzVar.d;
            fctl.b(objD);
            map2 = (Map) objD;
            optional = optional2;
            bzbzVar = bzbzVar2;
            fdap fdapVar2 = new fdap() { // from class: bzfu
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    ((String) obj).getClass();
                    return new bzdk();
                }
            };
            bzge bzgeVar = new bzge(optional, this, bzbzVar, null);
            bzfzVar.d = null;
            bzfzVar.e = null;
            bzfzVar.c = 3;
            Object objA = bzfl.a(map2, fdapVar2, bzgeVar, bzfzVar);
            return objA == fcylVar ? fcylVar : objA;
        }
        optional = bzfzVar.e;
        bzbzVar = bzfzVar.d;
        fctl.b(objD);
        map2 = (Map) objD;
        if (!this.l.a() || map2.size() <= 1) {
            fdap fdapVar22 = new fdap() { // from class: bzfu
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    ((String) obj).getClass();
                    return new bzdk();
                }
            };
            bzge bzgeVar2 = new bzge(optional, this, bzbzVar, null);
            bzfzVar.d = null;
            bzfzVar.e = null;
            bzfzVar.c = 3;
            Object objA2 = bzfl.a(map2, fdapVar22, bzgeVar2, bzfzVar);
            if (objA2 == fcylVar) {
            }
        } else {
            fdap fdapVar3 = new fdap() { // from class: bzft
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    String str = (String) obj;
                    str.getClass();
                    return new bzav(str);
                }
            };
            bzgf bzgfVar = new bzgf(this, null);
            bzfzVar.d = bzbzVar;
            bzfzVar.e = optional;
            bzfzVar.c = 2;
            objD = bzfl.a(map2, fdapVar3, bzgfVar, bzfzVar);
            if (objD != fcylVar) {
                bzbzVar2 = bzbzVar;
                optional2 = optional;
                map2 = (Map) objD;
                optional = optional2;
                bzbzVar = bzbzVar2;
                fdap fdapVar222 = new fdap() { // from class: bzfu
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj) {
                        ((String) obj).getClass();
                        return new bzdk();
                    }
                };
                bzge bzgeVar22 = new bzge(optional, this, bzbzVar, null);
                bzfzVar.d = null;
                bzfzVar.e = null;
                bzfzVar.c = 3;
                Object objA22 = bzfl.a(map2, fdapVar222, bzgeVar22, bzfzVar);
                if (objA22 == fcylVar) {
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v12, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r9v8, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b8 A[LOOP:0: B:23:0x00b2->B:25:0x00b8, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x010a A[LOOP:1: B:27:0x0104->B:29:0x010a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Map map, bnar bnarVar, bzbz bzbzVar, Optional optional, fcxy fcxyVar) {
        bzgn bzgnVar;
        bzgt bzgtVar;
        bnar bnarVar2;
        bzbz bzbzVar2;
        Map map2;
        Map map3;
        Map map4;
        if (fcxyVar instanceof bzgn) {
            bzgnVar = (bzgn) fcxyVar;
            int i = bzgnVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                bzgnVar.e = i - Integer.MIN_VALUE;
            } else {
                bzgnVar = new bzgn(this, fcxyVar);
            }
        }
        bzgn bzgnVar2 = bzgnVar;
        Object objA = bzgnVar2.c;
        fcyl fcylVar = fcyl.a;
        int i2 = bzgnVar2.e;
        if (i2 == 0) {
            fctl.b(objA);
            Object orDefault = Map.EL.getOrDefault(map, bzaw.class, fcvp.a);
            orDefault.getClass();
            bzgnVar2.a = map;
            bzgnVar2.b = bnarVar;
            bzgnVar2.f = bzbzVar;
            bzgnVar2.e = 1;
            bzgtVar = this;
            objA = bzgtVar.a((java.util.Map) orDefault, bnarVar, bzbzVar, optional, bzgnVar2);
            if (objA != fcylVar) {
                bnarVar2 = bnarVar;
                bzbzVar2 = bzbzVar;
                map2 = map;
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            map4 = (java.util.Map) bzgnVar2.b;
            Object obj = bzgnVar2.a;
            fctl.b(objA);
            bzgtVar = this;
            map3 = obj;
            java.util.Map map5 = (java.util.Map) objA;
            fcvp fcvpVar = fcvp.a;
            Object orDefault2 = Map.EL.getOrDefault(map3, bzaz.class, fcvpVar);
            orDefault2.getClass();
            java.util.Map map6 = (java.util.Map) orDefault2;
            LinkedHashMap linkedHashMap = new LinkedHashMap(fcwa.a(map6.size()));
            for (Map.Entry entry : map6.entrySet()) {
                linkedHashMap.put(entry.getKey(), new fctk(fctl.a(new bzde(bzgtVar.c, (String) entry.getKey(), ((bzaz) entry.getValue()).a))));
            }
            Object orDefault3 = Map.EL.getOrDefault(map3, bzax.class, fcvpVar);
            orDefault3.getClass();
            java.util.Map map7 = (java.util.Map) orDefault3;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(fcwa.a(map7.size()));
            for (Map.Entry entry2 : map7.entrySet()) {
                linkedHashMap2.put(entry2.getKey(), new fctk(fctl.a(((bzax) entry2.getValue()).a)));
            }
            return fcwa.j(fcwa.j(fcwa.j(map4, map5), linkedHashMap), linkedHashMap2);
        }
        bzbzVar2 = bzgnVar2.f;
        bnarVar2 = (bnar) bzgnVar2.b;
        Object obj2 = bzgnVar2.a;
        fctl.b(objA);
        bzgtVar = this;
        map2 = obj2;
        java.util.Map map8 = (java.util.Map) objA;
        Object orDefault4 = Map.EL.getOrDefault(map2, bzay.class, fcvp.a);
        orDefault4.getClass();
        bzgnVar2.a = map2;
        bzgnVar2.b = map8;
        bzgnVar2.f = null;
        bzgnVar2.e = 2;
        objA = c((java.util.Map) orDefault4, bnarVar2, bzbzVar2, bzgnVar2);
        if (objA != fcylVar) {
            map3 = map2;
            map4 = map8;
            java.util.Map map52 = (java.util.Map) objA;
            fcvp fcvpVar2 = fcvp.a;
            Object orDefault22 = Map.EL.getOrDefault(map3, bzaz.class, fcvpVar2);
            orDefault22.getClass();
            java.util.Map map62 = (java.util.Map) orDefault22;
            LinkedHashMap linkedHashMap3 = new LinkedHashMap(fcwa.a(map62.size()));
            while (r11.hasNext()) {
            }
            Object orDefault32 = Map.EL.getOrDefault(map3, bzax.class, fcvpVar2);
            orDefault32.getClass();
            java.util.Map map72 = (java.util.Map) orDefault32;
            LinkedHashMap linkedHashMap22 = new LinkedHashMap(fcwa.a(map72.size()));
            while (r10.hasNext()) {
            }
            return fcwa.j(fcwa.j(fcwa.j(map4, map52), linkedHashMap3), linkedHashMap22);
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(java.util.Map map, bnar bnarVar, bzbz bzbzVar, fcxy fcxyVar) throws Throwable {
        bzgp bzgpVar;
        if (fcxyVar instanceof bzgp) {
            bzgpVar = (bzgp) fcxyVar;
            int i = bzgpVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bzgpVar.c = i - Integer.MIN_VALUE;
            } else {
                bzgpVar = new bzgp(this, fcxyVar);
            }
        }
        Object objD = bzgpVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bzgpVar.c;
        if (i2 == 0) {
            fctl.b(objD);
            LinkedHashMap linkedHashMap = new LinkedHashMap(fcwa.a(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), new fctk(entry.getValue()));
            }
            bzgr bzgrVar = new bzgr(this, bnarVar, bzbzVar, null);
            bzgpVar.c = 1;
            objD = bzfl.d(linkedHashMap, new bzfh(bzgrVar, null), bzgpVar);
            if (objD == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objD);
        }
        return bzfl.b((java.util.Map) objD, new fdat() { // from class: bzfp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdat
            public final Object a(Object obj, Object obj2) {
                bzcd bzcdVar = (bzcd) obj2;
                ((String) obj).getClass();
                bzcdVar.getClass();
                return new bzcc(bzcdVar.a, true);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object d(String str, fdae fdaeVar, fcxy fcxyVar) {
        return fdin.a(eicg.a(this.b), new bzgs(null, this, str, fdaeVar), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:31:0x0023 */
    /* JADX DEBUG: Multi-variable search result rejected for r11v3, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006c, code lost:
    
        if (r0 != r1) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Collection collection, int i, bnar bnarVar, bzbz bzbzVar, Optional optional, fcxy fcxyVar) throws Throwable {
        bzgh bzghVar;
        if (fcxyVar instanceof bzgh) {
            bzghVar = (bzgh) fcxyVar;
            int i2 = bzghVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bzghVar.d = i2 - Integer.MIN_VALUE;
            } else {
                bzghVar = new bzgh(this, fcxyVar);
            }
        }
        bzgh bzghVar2 = bzghVar;
        Object objG = bzghVar2.b;
        Object obj = fcyl.a;
        int i3 = bzghVar2.d;
        try {
        } catch (Throwable th) {
            k.o("Unexpected exception during batch create", th);
            bzghVar2.a = null;
            bzghVar2.e = 0;
            bzghVar2.d = 2;
            objG = g(collection, i, th, bzghVar2);
        }
        if (i3 == 0) {
            fctl.b(objG);
            bzghVar2.a = collection;
            bzghVar2.e = i;
            bzghVar2.d = 1;
            objG = f(collection, i, bnarVar, bzbzVar, optional, bzghVar2);
            collection = collection;
            if (objG == obj) {
                return obj;
            }
        } else {
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objG);
                return (java.util.Map) objG;
            }
            i = bzghVar2.e;
            Object obj2 = bzghVar2.a;
            fctl.b(objG);
            collection = obj2;
        }
        return (java.util.Map) objG;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00f1, code lost:
    
        if (r3 != r5) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(Collection collection, int i, bnar bnarVar, bzbz bzbzVar, Optional optional, fcxy fcxyVar) throws Throwable {
        bzgi bzgiVar;
        Object obj;
        final int i2;
        Optional optional2;
        final bzbz bzbzVar2 = bzbzVar;
        if (fcxyVar instanceof bzgi) {
            bzgiVar = (bzgi) fcxyVar;
            int i3 = bzgiVar.d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bzgiVar.d = i3 - Integer.MIN_VALUE;
            } else {
                bzgiVar = new bzgi(this, fcxyVar);
            }
        }
        Object objA = bzgiVar.b;
        Object obj2 = fcyl.a;
        int i4 = bzgiVar.d;
        if (i4 == 0) {
            fctl.b(objA);
            final fdap fdapVar = new fdap() { // from class: bzfv
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj3) {
                    carg cargVar = (carg) obj3;
                    cargVar.getClass();
                    int i5 = bzbzVar2.b.e;
                    long jA = cargVar.a.a();
                    carf carfVarA = cargVar.a(i5);
                    if (carfVarA != null) {
                        carfVarA.b = jA;
                    }
                    return fctx.a;
                }
            };
            optional.ifPresent(new Consumer() { // from class: bzfw
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj3) {
                    fdapVar.invoke(obj3);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            LinkedHashMap linkedHashMap = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(collection, 10)), 16));
            for (Object obj3 : collection) {
                linkedHashMap.put(obj3, new fctk(true));
            }
            fdap fdapVar2 = new fdap() { // from class: bzfx
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj4) {
                    String str = (String) obj4;
                    str.getClass();
                    bzgt bzgtVar = this.a;
                    return ((appk) bzgtVar.i.b()).a() ? new bzdd(str, bzgtVar.h) : new bzdd(str);
                }
            };
            bzgl bzglVar = new bzgl(this, i, null);
            bzgiVar.g = i;
            obj = bnarVar;
            bzgiVar.a = obj;
            bzgiVar.e = bzbzVar2;
            bzgiVar.f = optional;
            bzgiVar.d = 1;
            objA = bzfl.a(linkedHashMap, fdapVar2, bzglVar, bzgiVar);
            if (objA != obj2) {
                i2 = i;
                optional2 = optional;
            }
            return obj2;
        }
        if (i4 == 1) {
            optional2 = bzgiVar.f;
            bzbz bzbzVar3 = bzgiVar.e;
            Object obj4 = bzgiVar.a;
            int i5 = bzgiVar.g;
            fctl.b(objA);
            obj = obj4;
            bzbzVar2 = bzbzVar3;
            i2 = i5;
        } else {
            if (i4 != 2) {
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objA);
                return (java.util.Map) objA;
            }
            int i6 = bzgiVar.g;
            fctl.b(objA);
            i2 = i6;
            final java.util.Map map = (java.util.Map) objA;
            bzgiVar.g = 0;
            bzgiVar.d = 3;
            objA = d("Save results from BatchInsert", new fdae() { // from class: bzfn
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    final bzgt bzgtVar = this;
                    final int i7 = i2;
                    java.util.Map mapB = bzfl.b(map, new fdat() { // from class: bzfq
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj5, Object obj6) {
                            String str = (String) obj5;
                            bzff bzffVar = (bzff) obj6;
                            str.getClass();
                            bzffVar.getClass();
                            cpyi cpyiVarC = cpyi.c(i7, 3);
                            cpyiVarC.getClass();
                            bzgtVar.e.a(str, bzffVar.a.a, cpyiVarC);
                            return bzffVar;
                        }
                    });
                    Set setEntrySet = mapB.entrySet();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj5 : setEntrySet) {
                        if (((fctk) ((Map.Entry) obj5).getValue()).a instanceof fctj) {
                            arrayList.add(obj5);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj6 : arrayList) {
                        if (!(fctk.c(((fctk) ((Map.Entry) obj6).getValue()).a) instanceof bzfm)) {
                            arrayList2.add(obj6);
                        }
                    }
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj7 : arrayList2) {
                        if (fctk.c(((fctk) ((Map.Entry) obj7).getValue()).a) instanceof bzde) {
                            arrayList3.add(obj7);
                        } else {
                            arrayList4.add(obj7);
                        }
                    }
                    fcti fctiVar = new fcti(arrayList3, arrayList4);
                    List list = (List) fctiVar.a;
                    List list2 = (List) fctiVar.b;
                    if (fcva.ay(list2)) {
                        ArrayList arrayList5 = new ArrayList(fcva.p(list2, 10));
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            arrayList5.add((String) ((Map.Entry) it.next()).getKey());
                        }
                        bzgtVar.h(arrayList5, i7, 4);
                    }
                    if (fcva.ay(list)) {
                        bzbb bzbbVar = bzgtVar.e;
                        ArrayList arrayList6 = new ArrayList(fcva.p(list, 10));
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            arrayList6.add((String) ((Map.Entry) it2.next()).getKey());
                        }
                        cpyi cpyiVarC = cpyi.c(i7, 5);
                        cpyiVarC.getClass();
                        bzbbVar.b(arrayList6, cpyiVarC);
                    }
                    return mapB;
                }
            }, bzgiVar);
        }
        fdap fdapVar3 = new fdap() { // from class: bzfy
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj5) {
                ((String) obj5).getClass();
                return new IllegalStateException("CMS Backup Delegate returned incomplete results");
            }
        };
        bzgm bzgmVar = new bzgm(this, bzbzVar2, (bnar) obj, optional2, null);
        bzgiVar.g = i2;
        bzgiVar.a = null;
        bzgiVar.e = null;
        bzgiVar.f = null;
        bzgiVar.d = 2;
        objA = bzfl.a((java.util.Map) objA, fdapVar3, bzgmVar, bzgiVar);
        if (objA != obj2) {
            final java.util.Map map2 = (java.util.Map) objA;
            bzgiVar.g = 0;
            bzgiVar.d = 3;
            objA = d("Save results from BatchInsert", new fdae() { // from class: bzfn
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    final bzgt bzgtVar = this;
                    final int i7 = i2;
                    java.util.Map mapB = bzfl.b(map2, new fdat() { // from class: bzfq
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj5, Object obj6) {
                            String str = (String) obj5;
                            bzff bzffVar = (bzff) obj6;
                            str.getClass();
                            bzffVar.getClass();
                            cpyi cpyiVarC = cpyi.c(i7, 3);
                            cpyiVarC.getClass();
                            bzgtVar.e.a(str, bzffVar.a.a, cpyiVarC);
                            return bzffVar;
                        }
                    });
                    Set setEntrySet = mapB.entrySet();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj5 : setEntrySet) {
                        if (((fctk) ((Map.Entry) obj5).getValue()).a instanceof fctj) {
                            arrayList.add(obj5);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj6 : arrayList) {
                        if (!(fctk.c(((fctk) ((Map.Entry) obj6).getValue()).a) instanceof bzfm)) {
                            arrayList2.add(obj6);
                        }
                    }
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj7 : arrayList2) {
                        if (fctk.c(((fctk) ((Map.Entry) obj7).getValue()).a) instanceof bzde) {
                            arrayList3.add(obj7);
                        } else {
                            arrayList4.add(obj7);
                        }
                    }
                    fcti fctiVar = new fcti(arrayList3, arrayList4);
                    List list = (List) fctiVar.a;
                    List list2 = (List) fctiVar.b;
                    if (fcva.ay(list2)) {
                        ArrayList arrayList5 = new ArrayList(fcva.p(list2, 10));
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            arrayList5.add((String) ((Map.Entry) it.next()).getKey());
                        }
                        bzgtVar.h(arrayList5, i7, 4);
                    }
                    if (fcva.ay(list)) {
                        bzbb bzbbVar = bzgtVar.e;
                        ArrayList arrayList6 = new ArrayList(fcva.p(list, 10));
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            arrayList6.add((String) ((Map.Entry) it2.next()).getKey());
                        }
                        cpyi cpyiVarC = cpyi.c(i7, 5);
                        cpyiVarC.getClass();
                        bzbbVar.b(arrayList6, cpyiVarC);
                    }
                    return mapB;
                }
            }, bzgiVar);
        }
        return obj2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v4, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(final Collection collection, final int i, Throwable th, fcxy fcxyVar) throws Throwable {
        bzgo bzgoVar;
        Object obj;
        Collection collection2;
        if (fcxyVar instanceof bzgo) {
            bzgoVar = (bzgo) fcxyVar;
            int i2 = bzgoVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bzgoVar.e = i2 - Integer.MIN_VALUE;
            } else {
                bzgoVar = new bzgo(this, fcxyVar);
            }
        }
        Object obj2 = bzgoVar.c;
        Object obj3 = fcyl.a;
        int i3 = bzgoVar.e;
        if (i3 == 0) {
            fctl.b(obj2);
            fdae fdaeVar = new fdae() { // from class: bzfo
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    this.a.h(collection, i, 4);
                    return fctx.a;
                }
            };
            bzgoVar.a = collection;
            bzgoVar.b = th;
            bzgoVar.e = 1;
            collection2 = collection;
            obj = th;
            if (d("Mark all batch insertion rows as failed", fdaeVar, bzgoVar) == obj3) {
                return obj3;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj4 = bzgoVar.b;
            Object obj5 = bzgoVar.a;
            fctl.b(obj2);
            collection2 = obj5;
            obj = obj4;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(collection2, 10)), 16));
        for (Object obj6 : collection2) {
            linkedHashMap.put(obj6, new fctk(fctl.a((Throwable) obj)));
        }
        return linkedHashMap;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h(Collection collection, int i, int i2) {
        try {
            bzbb bzbbVar = this.e;
            cpyi cpyiVarC = cpyi.c(i, i2);
            cpyiVarC.getClass();
            bzbbVar.b(collection, cpyiVarC);
        } catch (cpyr e) {
            cqce cqceVar = k;
            StringBuilder sb = new StringBuilder("Could not save ");
            sb.append((Object) (i2 != 2 ? i2 != 3 ? "FAILED" : "SUCCEED" : "EXECUTING"));
            sb.append(" status to all ids");
            cqceVar.s(sb.toString(), e);
        }
    }
}
