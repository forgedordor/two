package defpackage;

import io.grpc.StatusException;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chnp implements chng {
    public static final evrw b;
    public static final exvs c;
    public final dvdf d;
    private final eucy g;
    private final eygg h;
    private static final chnh e = new chnh();
    private static final eksp f = eksp.c("BugleProfiles");
    public static final String a = new String();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        evrv evrvVar = (evrv) evrw.a.createBuilder();
        evrvVar.getClass();
        evrx.b(evrvVar);
        evrvVar.a("person.name");
        evrx.b(evrvVar);
        evrvVar.a("person.photo");
        evrx.b(evrvVar);
        evrvVar.a("person.metadata");
        evrx.b(evrvVar);
        evrvVar.a("person.metadata.best_display_name");
        b = evrx.a(evrvVar);
        exvr exvrVar = (exvr) exvs.a.createBuilder();
        exvrVar.getClass();
        exvrVar.copyOnWrite();
        ((exvs) exvrVar.instance).b = 2;
        evsn evsnVarBuild = exvrVar.build();
        evsnVarBuild.getClass();
        c = (exvs) evsnVarBuild;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public chnp(dvdf dvdfVar, eucy eucyVar, eygg eyggVar) {
        dvdfVar.getClass();
        eucyVar.getClass();
        eyggVar.getClass();
        this.d = dvdfVar;
        this.g = eucyVar;
        this.h = eyggVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x010d, code lost:
    
        if (r12 != r1) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0150, code lost:
    
        if (r12 != r1) goto L41;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v0, types: [chnp] */
    /* JADX WARN: Type inference failed for: r11v32, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v26, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v30, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v19, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v21, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v18, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00ca -> B:24:0x00ce). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x010d -> B:33:0x010f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x0150 -> B:41:0x0152). Please report as a decompilation issue!!! */
    @Override // defpackage.chng
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(List list, fcxy fcxyVar) throws Throwable {
        chni chniVar;
        Iterator it;
        ArrayList arrayList;
        Iterator it2;
        List list2;
        Object obj;
        Collection collection;
        List list3;
        Object obj2;
        ArrayList arrayList2;
        Iterator it3;
        ?? r6;
        List list4;
        Collection collection2;
        Object next;
        List list5;
        fcww fcwwVar;
        Object objF;
        Object obj3;
        List list6;
        List list7;
        Object next2;
        Object obj4;
        List list8;
        fcww fcwwVar2;
        Object objD;
        chni chniVar2;
        Object obj5;
        List list9;
        ?? r5;
        fcww fcwwVar3;
        Object objC;
        fcww fcwwVar4;
        fcww fcwwVar5;
        if (fcxyVar instanceof chni) {
            chniVar = (chni) fcxyVar;
            int i = chniVar.h;
            if ((i & Integer.MIN_VALUE) != 0) {
                chniVar.h = i - Integer.MIN_VALUE;
            } else {
                chniVar = new chni(this, fcxyVar);
            }
        }
        Object objC2 = chniVar.f;
        fcyl fcylVar = fcyl.a;
        switch (chniVar.h) {
            case 0:
                fctl.b(objC2);
                ArrayList arrayList3 = new ArrayList();
                it = list.iterator();
                arrayList = arrayList3;
                if (it.hasNext()) {
                    Object next3 = it.next();
                    chnt chntVar = (chnt) this.h.b();
                    chniVar.a = list;
                    chniVar.b = arrayList;
                    chniVar.c = it;
                    chniVar.d = next3;
                    chniVar.h = 1;
                    Object objB = chntVar.b((chpo) next3, chniVar);
                    if (objB != fcylVar) {
                        list3 = list;
                        obj2 = next3;
                        objC2 = objB;
                        arrayList2 = arrayList;
                        if (!((Boolean) objC2).booleanValue()) {
                            arrayList2.add(obj2);
                        }
                        list = list3;
                        arrayList = arrayList2;
                        if (it.hasNext()) {
                            ArrayList arrayList4 = new ArrayList();
                            it2 = list.iterator();
                            list2 = list;
                            obj = arrayList;
                            collection = arrayList4;
                            if (!it2.hasNext()) {
                                next = it2.next();
                                chnt chntVar2 = (chnt) this.h.b();
                                chniVar.a = list2;
                                chniVar.b = obj;
                                chniVar.c = collection;
                                chniVar.d = it2;
                                chniVar.e = next;
                                chniVar.h = 2;
                                objC2 = chntVar2.c((chpo) next, chniVar);
                                list5 = list2;
                                break;
                            } else {
                                ArrayList arrayList5 = new ArrayList();
                                it3 = list2.iterator();
                                r6 = obj;
                                list4 = (List) collection;
                                collection2 = arrayList5;
                                if (!it3.hasNext()) {
                                    next2 = it3.next();
                                    chnt chntVar3 = (chnt) this.h.b();
                                    chniVar.a = r6;
                                    chniVar.b = list4;
                                    chniVar.c = collection2;
                                    chniVar.d = it3;
                                    chniVar.e = next2;
                                    chniVar.h = 3;
                                    objC2 = chntVar3.d((chpo) next2, chniVar);
                                    list8 = list4;
                                    obj4 = r6;
                                    break;
                                } else {
                                    List list10 = (List) collection2;
                                    ((eksl) f.h()).I("getOtherProfiles: notInCacheList=%s, inCacheAndFresh=%s, inCacheButStaleList=%s", new Integer(r6.size()), new Integer(list4.size()), new Integer(list10.size()));
                                    fcwwVar = new fcww((byte[]) null);
                                    chniVar.a = r6;
                                    chniVar.b = list10;
                                    chniVar.c = fcwwVar;
                                    chniVar.d = fcwwVar;
                                    chniVar.e = fcwwVar;
                                    chniVar.h = 4;
                                    objF = f(list4, chniVar);
                                    if (objF != fcylVar) {
                                        fcww fcwwVar6 = fcwwVar;
                                        obj3 = r6;
                                        list6 = list10;
                                        list7 = fcwwVar6;
                                        fcwwVar2 = fcwwVar6;
                                        list7.addAll((Collection) objF);
                                        chniVar.a = obj3;
                                        chniVar.b = fcwwVar2;
                                        chniVar.c = fcwwVar;
                                        chniVar.d = fcwwVar;
                                        chniVar.e = null;
                                        chniVar.h = 5;
                                        objD = d(list6, chniVar);
                                        if (objD != fcylVar) {
                                            chniVar2 = chniVar;
                                            obj5 = objD;
                                            list9 = fcwwVar;
                                            fcwwVar3 = fcwwVar2;
                                            r5 = obj3;
                                            list9.addAll((Collection) obj5);
                                            chniVar2.a = fcwwVar3;
                                            chniVar2.b = fcwwVar;
                                            chniVar2.c = null;
                                            chniVar2.d = null;
                                            chniVar2.h = 6;
                                            objC = c(r5, chniVar2);
                                            if (objC != fcylVar) {
                                                fcww fcwwVar7 = fcwwVar;
                                                objC2 = objC;
                                                fcwwVar4 = fcwwVar7;
                                                fcwwVar5 = fcwwVar3;
                                                fcwwVar4.addAll((Collection) objC2);
                                                return fcva.a(fcwwVar5);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return fcylVar;
                }
            case 1:
                obj2 = chniVar.d;
                it = (Iterator) chniVar.c;
                ?? r4 = chniVar.b;
                ?? r52 = chniVar.a;
                fctl.b(objC2);
                arrayList2 = r4;
                list3 = r52;
                if (!((Boolean) objC2).booleanValue()) {
                }
                list = list3;
                arrayList = arrayList2;
                if (it.hasNext()) {
                }
                break;
            case 2:
                next = chniVar.e;
                it2 = (Iterator) chniVar.d;
                collection = (Collection) chniVar.c;
                obj = chniVar.b;
                ?? r62 = chniVar.a;
                fctl.b(objC2);
                list5 = r62;
                list2 = list5;
                if (((Boolean) objC2).booleanValue()) {
                    collection.add(next);
                    list2 = list5;
                }
                if (!it2.hasNext()) {
                }
                break;
            case 3:
                next2 = chniVar.e;
                it3 = (Iterator) chniVar.d;
                collection2 = (Collection) chniVar.c;
                ?? r53 = chniVar.b;
                Object obj6 = chniVar.a;
                fctl.b(objC2);
                list8 = r53;
                obj4 = obj6;
                list4 = list8;
                r6 = obj4;
                if (((Boolean) objC2).booleanValue()) {
                    collection2.add(next2);
                    list4 = list8;
                    r6 = obj4;
                }
                if (!it3.hasNext()) {
                }
                return fcylVar;
            case 4:
                list7 = (List) chniVar.e;
                ?? r2 = (List) chniVar.d;
                ?? r42 = (List) chniVar.c;
                ?? r54 = chniVar.b;
                Object obj7 = chniVar.a;
                fctl.b(objC2);
                objF = objC2;
                fcwwVar = r2;
                list6 = r54;
                obj3 = obj7;
                fcwwVar2 = r42;
                list7.addAll((Collection) objF);
                chniVar.a = obj3;
                chniVar.b = fcwwVar2;
                chniVar.c = fcwwVar;
                chniVar.d = fcwwVar;
                chniVar.e = null;
                chniVar.h = 5;
                objD = d(list6, chniVar);
                if (objD != fcylVar) {
                }
                return fcylVar;
            case 5:
                list9 = (List) chniVar.d;
                ?? r22 = (List) chniVar.c;
                ?? r43 = chniVar.b;
                Object obj8 = chniVar.a;
                fctl.b(objC2);
                chni chniVar3 = chniVar;
                obj5 = objC2;
                fcwwVar = r22;
                chniVar2 = chniVar3;
                fcwwVar3 = r43;
                r5 = obj8;
                list9.addAll((Collection) obj5);
                chniVar2.a = fcwwVar3;
                chniVar2.b = fcwwVar;
                chniVar2.c = null;
                chniVar2.d = null;
                chniVar2.h = 6;
                objC = c(r5, chniVar2);
                if (objC != fcylVar) {
                }
                return fcylVar;
            case 6:
                ?? r11 = chniVar.b;
                ?? r0 = chniVar.a;
                fctl.b(objC2);
                fcwwVar5 = r0;
                fcwwVar4 = r11;
                fcwwVar4.addAll((Collection) objC2);
                return fcva.a(fcwwVar5);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.chng
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, boolean z, fcxy fcxyVar) throws Throwable {
        chnn chnnVar;
        if (fcxyVar instanceof chnn) {
            chnnVar = (chnn) fcxyVar;
            int i = chnnVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chnnVar.c = i - Integer.MIN_VALUE;
            } else {
                chnnVar = new chnn(this, fcxyVar);
            }
        }
        Object objB = chnnVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = chnnVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objB);
                eucy eucyVar = this.g;
                eucj eucjVar = (eucj) euck.a.createBuilder();
                eucjVar.getClass();
                str.getClass();
                eucjVar.copyOnWrite();
                ((euck) eucjVar.instance).b = str;
                eucjVar.copyOnWrite();
                ((euck) eucjVar.instance).c = z;
                evsn evsnVarBuild = eucjVar.build();
                evsnVarBuild.getClass();
                chnnVar.c = 1;
                objB = eucyVar.b((euck) evsnVarBuild, new fbrg(), chnnVar);
                if (objB == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objB);
            }
            eucq eucqVar = (eucq) objB;
            int i3 = eucqVar.b;
            if (i3 != 2) {
                return (i3 == 1 ? (eucp) eucqVar.c : eucp.a).b;
            }
            ((eksl) f.j()).q("current Gaia account is not eligible for profile sharing");
            return a;
        } catch (ehun e2) {
            ((eksl) ((eksl) f.j()).g(e2)).q("getSelfProfileAccessToken encountered a grpc exception. Returning null.");
            return null;
        } catch (Exception e3) {
            ((eksl) ((eksl) f.j()).g(e3)).q("getSelfProfileAccessToken encountered a generic exception. Returning null.");
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(List list, fcxy fcxyVar) throws Throwable {
        chnj chnjVar;
        if (fcxyVar instanceof chnj) {
            chnjVar = (chnj) fcxyVar;
            int i = chnjVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chnjVar.c = i - Integer.MIN_VALUE;
            } else {
                chnjVar = new chnj(this, fcxyVar);
            }
        }
        Object objE = chnjVar.a;
        Object obj = fcyl.a;
        int i2 = chnjVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objE);
                if (list.isEmpty()) {
                    return fcvo.a;
                }
                ((eksl) f.h()).q("getProfileFromApiAndUpdateCache: starting");
                chnjVar.c = 1;
                objE = e(list, chnjVar);
                if (objE == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objE);
            }
            return (List) objE;
        } catch (ehun e2) {
            ((eksl) ((eksl) f.j()).g(e2)).q("getProfileFromApiAndUpdateCache encountered a grpc exception. Returning emptyList.");
            return fcvo.a;
        } catch (StatusException e3) {
            ((eksl) ((eksl) f.j()).g(e3)).q("getProfileFromApiAndUpdateCache encountered a status exception. Returning emptyList.");
            return fcvo.a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:44:0x0022 */
    /* JADX DEBUG: Multi-variable search result rejected for r8v7, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(List list, fcxy fcxyVar) throws Throwable {
        chnk chnkVar;
        if (fcxyVar instanceof chnk) {
            chnkVar = (chnk) fcxyVar;
            int i = chnkVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                chnkVar.d = i - Integer.MIN_VALUE;
            } else {
                chnkVar = new chnk(this, fcxyVar);
            }
        }
        Object objE = chnkVar.b;
        Object obj = fcyl.a;
        int i2 = chnkVar.d;
        try {
        } catch (ehun e2) {
            ((eksl) ((eksl) f.j()).g(e2)).q("getProfileFromApiWithCacheFallback encountered a grpc exception. Falling back to cache.");
            chnkVar.a = null;
            chnkVar.d = 2;
            Object objF = f(list, chnkVar);
            if (objF != obj) {
                return objF;
            }
        } catch (StatusException e3) {
            ((eksl) ((eksl) f.j()).g(e3)).q("getProfileFromApiWithCacheFallback encountered a status exception. Falling back to cache.");
            chnkVar.a = null;
            chnkVar.d = 3;
            Object objF2 = f(list, chnkVar);
            if (objF2 != obj) {
                return objF2;
            }
        }
        if (i2 == 0) {
            fctl.b(objE);
            if (list.isEmpty()) {
                return fcvo.a;
            }
            ((eksl) f.h()).q("getProfileFromApiWithCacheFallback: starting");
            chnkVar.a = list;
            chnkVar.d = 1;
            objE = e(list, chnkVar);
            list = list;
            if (objE == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    fctl.b(objE);
                    return objE;
                }
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objE);
                return objE;
            }
            Object obj2 = chnkVar.a;
            fctl.b(objE);
            list = obj2;
        }
        return (List) objE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v33, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0315  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(List list, fcxy fcxyVar) throws Throwable {
        chnl chnlVar;
        boolean z;
        String str;
        String str2;
        String str3;
        String str4;
        if (fcxyVar instanceof chnl) {
            chnlVar = (chnl) fcxyVar;
            int i = chnlVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                chnlVar.d = i - Integer.MIN_VALUE;
            } else {
                chnlVar = new chnl(this, fcxyVar);
            }
        }
        Object objC = chnlVar.b;
        Object obj = fcyl.a;
        int i2 = chnlVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            eucy eucyVar = this.g;
            chnh chnhVar = e;
            list.getClass();
            eucr eucrVar = (eucr) eucs.a.createBuilder();
            eucrVar.getClass();
            DesugarCollections.unmodifiableList(((eucs) eucrVar.instance).c).getClass();
            ArrayList arrayList = new ArrayList(fcva.p(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str5 = ((chpo) it.next()).c;
                str5.getClass();
                arrayList.add(str5);
            }
            eucrVar.copyOnWrite();
            eucs eucsVar = (eucs) eucrVar.instance;
            evtg evtgVar = eucsVar.c;
            if (!evtgVar.c()) {
                eucsVar.c = evsn.mutableCopy(evtgVar);
            }
            evpz.addAll(arrayList, eucsVar.c);
            eucf eucfVar = (eucf) eucg.a.createBuilder();
            eucfVar.getClass();
            exvt exvtVar = (exvt) exvu.a.createBuilder();
            exvtVar.getClass();
            DesugarCollections.unmodifiableList(((exvu) exvtVar.instance).b).getClass();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                String str6 = ((chpo) obj2).f;
                if (str6 != null && str6.length() != 0) {
                    arrayList2.add(obj2);
                }
            }
            ArrayList arrayList3 = new ArrayList(fcva.p(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                String str7 = ((chpo) it2.next()).f;
                str7.getClass();
                arrayList3.add(str7);
            }
            exvtVar.copyOnWrite();
            exvu exvuVar = (exvu) exvtVar.instance;
            evtg evtgVar2 = exvuVar.b;
            if (!evtgVar2.c()) {
                exvuVar.b = evsn.mutableCopy(evtgVar2);
            }
            evpz.addAll(arrayList3, exvuVar.b);
            evsn evsnVarBuild = exvtVar.build();
            evsnVarBuild.getClass();
            eucfVar.copyOnWrite();
            eucg eucgVar = (eucg) eucfVar.instance;
            eucgVar.c = (exvu) evsnVarBuild;
            eucgVar.b |= 8;
            evsn evsnVarBuild2 = eucfVar.build();
            evsnVarBuild2.getClass();
            eucrVar.copyOnWrite();
            eucs eucsVar2 = (eucs) eucrVar.instance;
            eucsVar2.e = (eucg) evsnVarBuild2;
            eucsVar2.b |= 16;
            eucd eucdVar = (eucd) euce.a.createBuilder();
            eucdVar.getClass();
            eucdVar.copyOnWrite();
            ((euce) eucdVar.instance).b = 1;
            evsn evsnVarBuild3 = eucdVar.build();
            evsnVarBuild3.getClass();
            eucrVar.copyOnWrite();
            eucs eucsVar3 = (eucs) eucrVar.instance;
            eucsVar3.f = (euce) evsnVarBuild3;
            eucsVar3.b |= 128;
            eude eudeVar = (eude) eudf.b.createBuilder();
            eudeVar.getClass();
            evrw evrwVar = b;
            evrwVar.getClass();
            eudeVar.copyOnWrite();
            eudf eudfVar = (eudf) eudeVar.instance;
            eudfVar.d = evrwVar;
            eudfVar.c |= 1;
            new evsz(eudfVar.e, eudf.a);
            List listG = fcva.g(eudg.PROFILE, eudg.DOMAIN_PROFILE);
            eudeVar.copyOnWrite();
            eudf eudfVar2 = (eudf) eudeVar.instance;
            evsx evsxVar = eudfVar2.e;
            if (!evsxVar.c()) {
                eudfVar2.e = evsn.mutableCopy(evsxVar);
            }
            Iterator it3 = listG.iterator();
            while (it3.hasNext()) {
                eudfVar2.e.h(((eudg) it3.next()).a());
            }
            evsn evsnVarBuild4 = eudeVar.build();
            evsnVarBuild4.getClass();
            eucrVar.copyOnWrite();
            eucs eucsVar4 = (eucs) eucrVar.instance;
            eucsVar4.d = (eudf) evsnVarBuild4;
            eucsVar4.b |= 2;
            evsn evsnVarBuild5 = eucrVar.build();
            evsnVarBuild5.getClass();
            chnlVar.a = chnhVar;
            chnlVar.d = 1;
            objC = eucyVar.c((eucs) evsnVarBuild5, new fbrg(), chnlVar);
            if (objC != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            List list2 = (List) chnlVar.a;
            fctl.b(objC);
            return list2;
        }
        fctl.b(objC);
        eucu eucuVar = (eucu) objC;
        eucuVar.getClass();
        evtg<euda> evtgVar3 = eucuVar.b;
        evtgVar3.getClass();
        List arrayList4 = new ArrayList(fcva.p(evtgVar3, 10));
        for (euda eudaVar : evtgVar3) {
            efvz efvzVar = eudaVar.c;
            if (efvzVar == null) {
                efvzVar = efvz.a;
            }
            efvzVar.getClass();
            exmy exmyVar = eudaVar.b;
            if (exmyVar == null) {
                exmyVar = exmy.a;
            }
            evtg evtgVar4 = exmyVar.d;
            evtgVar4.getClass();
            if (evtgVar4.isEmpty()) {
                z = false;
            } else {
                Iterator<E> it4 = evtgVar4.iterator();
                while (it4.hasNext()) {
                    if (((evqe) it4.next()).c.equals(c.toByteString())) {
                        z = true;
                        break;
                    }
                }
                z = false;
            }
            chpj chpjVar = (chpj) chpk.a.createBuilder();
            chpjVar.getClass();
            String str8 = efvzVar.c;
            str8.getClass();
            chpl.b(str8.length() > 0, chpjVar);
            chpd chpdVar = (chpd) chpe.a.createBuilder();
            chpdVar.getClass();
            evtg evtgVar5 = efvzVar.g;
            evtgVar5.getClass();
            efvx efvxVar = (efvx) fcva.P(evtgVar5);
            if (efvxVar == null || (str = efvxVar.d) == null) {
                str = a;
            }
            chpf.c(str, chpdVar);
            evtg evtgVar6 = efvzVar.g;
            evtgVar6.getClass();
            efvx efvxVar2 = (efvx) fcva.P(evtgVar6);
            if (efvxVar2 == null || (str2 = efvxVar2.e) == null) {
                str2 = a;
            }
            chpf.d(str2, chpdVar);
            evtg evtgVar7 = efvzVar.g;
            evtgVar7.getClass();
            efvx efvxVar3 = (efvx) fcva.P(evtgVar7);
            if (efvxVar3 == null || (str3 = efvxVar3.c) == null) {
                str3 = a;
            }
            chpf.b(str3, chpdVar);
            chpq chpqVar = chpq.PROFILE_PEOPLE_SHARING_SOURCE;
            chpf.e(chpqVar, chpdVar);
            chpl.e(chpf.a(chpdVar), chpjVar);
            chpg chpgVar = (chpg) chph.a.createBuilder();
            chpgVar.getClass();
            if (efvzVar.h.size() > 0) {
                evtg evtgVar8 = efvzVar.h;
                evtgVar8.getClass();
                if (((efwh) fcva.N(evtgVar8)).e) {
                    str4 = a;
                } else {
                    str4 = ((efwh) efvzVar.h.get(0)).d;
                    str4.getClass();
                }
            }
            chpi.c(str4, chpgVar);
            chpi.b(chpqVar, chpgVar);
            chpl.f(chpi.a(chpgVar), chpjVar);
            chpn chpnVar = (chpn) chpo.a.createBuilder();
            chpnVar.getClass();
            String str9 = efvzVar.c;
            str9.getClass();
            chpp.c(str9, chpnVar);
            chpo chpoVarA = chpp.a(chpnVar);
            chpjVar.copyOnWrite();
            chpk chpkVar = (chpk) chpjVar.instance;
            chpkVar.f = chpoVarA;
            chpkVar.b |= 16;
            String str10 = efvzVar.c;
            str10.getClass();
            chpjVar.copyOnWrite();
            chpk chpkVar2 = (chpk) chpjVar.instance;
            chpkVar2.b |= 8;
            chpkVar2.e = str10;
            chpl.c(!z, chpjVar);
            efwf efwfVar = efvzVar.d;
            if (efwfVar == null) {
                efwfVar = efwf.a;
            }
            efvv efvvVar = efwfVar.b;
            if (efvvVar == null) {
                efvvVar = efvv.a;
            }
            evtg evtgVar9 = efvvVar.b;
            evtgVar9.getClass();
            efwm efwmVar = (efwm) fcva.P(evtgVar9);
            if (efwmVar != null) {
                evvp evvpVar = efwmVar.b;
                if (evvpVar == null) {
                    evvpVar = evvp.a;
                }
                if (evvpVar != null) {
                    chpl.d(evvpVar, chpjVar);
                }
            }
            arrayList4.add(chpl.a(chpjVar));
        }
        ((eksl) f.h()).r("getProfilesFromApi: fetching %s profiles from server", arrayList4.size());
        chnlVar.a = arrayList4;
        chnlVar.d = 2;
        return g(arrayList4, chnlVar) != obj ? arrayList4 : obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:28:0x0074 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v4, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r6v9, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0067 -> B:24:0x006a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(List list, fcxy fcxyVar) throws Throwable {
        chnm chnmVar;
        Iterator it;
        ArrayList arrayList;
        if (fcxyVar instanceof chnm) {
            chnmVar = (chnm) fcxyVar;
            int i = chnmVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                chnmVar.e = i - Integer.MIN_VALUE;
            } else {
                chnmVar = new chnm(this, fcxyVar);
            }
        }
        Object objA = chnmVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = chnmVar.e;
        if (i2 == 0) {
            fctl.b(objA);
            if (list.isEmpty()) {
                return fcvo.a;
            }
            ArrayList arrayList2 = new ArrayList();
            it = list.iterator();
            arrayList = arrayList2;
            if (it.hasNext()) {
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = chnmVar.b;
            Object obj2 = chnmVar.a;
            fctl.b(objA);
            arrayList = obj2;
            it = obj;
            egnd egndVar = (egnd) objA;
            chpk chpkVar = egndVar == null ? (chpk) egndVar.a : null;
            if (chpkVar != null) {
                arrayList.add(chpkVar);
            }
            if (it.hasNext()) {
                chpo chpoVar = (chpo) it.next();
                chnt chntVar = (chnt) this.h.b();
                chnmVar.a = arrayList;
                chnmVar.b = it;
                chnmVar.e = 1;
                objA = chntVar.a(chpoVar, chnmVar);
                arrayList = arrayList;
                it = it;
                if (objA == fcylVar) {
                    return fcylVar;
                }
                egnd egndVar2 = (egnd) objA;
                if (egndVar2 == null) {
                }
                if (chpkVar != null) {
                }
                if (it.hasNext()) {
                    ((eksl) f.h()).r("getProfilesFromCache: fetching %s profiles from cache", arrayList.size());
                    return arrayList;
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0074 -> B:23:0x0075). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(List list, fcxy fcxyVar) throws Throwable {
        chno chnoVar;
        Iterator it;
        ArrayList arrayList;
        if (fcxyVar instanceof chno) {
            chnoVar = (chno) fcxyVar;
            int i = chnoVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                chnoVar.f = i - Integer.MIN_VALUE;
            } else {
                chnoVar = new chno(this, fcxyVar);
            }
        }
        Object obj = chnoVar.d;
        fcyl fcylVar = fcyl.a;
        int i2 = chnoVar.f;
        if (i2 == 0) {
            fctl.b(obj);
            ArrayList arrayList2 = new ArrayList(fcva.p(list, 10));
            it = list.iterator();
            arrayList = arrayList2;
            if (it.hasNext()) {
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ?? r7 = chnoVar.c;
            ?? r2 = chnoVar.b;
            ?? r4 = chnoVar.a;
            fctl.b(obj);
            Iterator it2 = r2;
            ArrayList arrayList3 = r7;
            arrayList3.add(fctx.a);
            arrayList = r4;
            it = it2;
            if (it.hasNext()) {
                chpk chpkVar = (chpk) it.next();
                chnt chntVar = (chnt) this.h.b();
                chpo chpoVar = chpkVar.f;
                if (chpoVar == null) {
                    chpoVar = chpo.a;
                }
                chpoVar.getClass();
                chnoVar.a = arrayList;
                chnoVar.b = it;
                chnoVar.c = arrayList;
                chnoVar.f = 1;
                if (chntVar.e(chpoVar, chpkVar, chnoVar) == fcylVar) {
                    return fcylVar;
                }
                r4 = arrayList;
                it2 = it;
                arrayList3 = arrayList;
                arrayList3.add(fctx.a);
                arrayList = r4;
                it = it2;
                if (it.hasNext()) {
                    return fctx.a;
                }
            }
        }
    }
}
