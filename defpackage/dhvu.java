package defpackage;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dhvu implements dhwa {
    private static final ekrg a = ekrg.c("com/google/android/libraries/abuse/hades/moirai/protections/DefaultProtectionLoader");
    private final Set b;
    private final Set c;
    private final dhwc d;
    private final Set e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dhvu(Set set, Set set2, dhwc dhwcVar, Set set3) {
        set3.getClass();
        this.b = set;
        this.c = set2;
        this.d = dhwcVar;
        this.e = set3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ Object c(dhvu dhvuVar, fdap fdapVar, List list, List list2, evqs evqsVar, Closeable closeable, fcxy fcxyVar, int i) {
        if ((i & 16) != 0) {
            closeable = null;
        }
        return dhvuVar.b(fdapVar, list, list2, evqsVar, closeable, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(dhvy dhvyVar, fcxy fcxyVar) throws Throwable {
        dhvt dhvtVar;
        if (fcxyVar instanceof dhvt) {
            dhvtVar = (dhvt) fcxyVar;
            int i = dhvtVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dhvtVar.c = i - Integer.MIN_VALUE;
            } else {
                dhvtVar = new dhvt(this, fcxyVar);
            }
        }
        dhvt dhvtVar2 = dhvtVar;
        Object objA = dhvtVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dhvtVar2.c;
        if (i2 == 0) {
            fctl.b(objA);
            dhwc dhwcVar = this.d;
            dhvtVar2.c = 1;
            objA = dhwcVar.a(dhvyVar, dhvtVar2);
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
        dhvl dhvlVar = (dhvl) objA;
        if (dhvlVar == null) {
            return new dhwb(null);
        }
        dhvtVar2.c = 2;
        Object objC = c(this, dhvlVar.b, dhvlVar.a, dhvlVar.c, dhvlVar.e, dhvlVar.d, dhvtVar2, 32);
        return objC == fcylVar ? fcylVar : objC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v11, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v10, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r3v5, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r4v8, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r5v7, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r7v6, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r9v17, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0099 -> B:24:0x009c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fdap fdapVar, List list, List list2, evqs evqsVar, Closeable closeable, fcxy fcxyVar) throws Throwable {
        dhvs dhvsVar;
        List list3;
        Object obj;
        Closeable closeable2;
        Iterator it;
        dhvs dhvsVar2;
        fdap fdapVar2;
        List list4;
        List list5;
        final dhyr dhyrVar;
        List<etqv> list6;
        Object obj2;
        Closeable closeable3;
        List<dhuk> list7;
        dhty dhtyVar;
        List list8;
        if (fcxyVar instanceof dhvs) {
            dhvsVar = (dhvs) fcxyVar;
            int i = dhvsVar.h;
            if ((i & Integer.MIN_VALUE) != 0) {
                dhvsVar.h = i - Integer.MIN_VALUE;
            } else {
                dhvsVar = new dhvs(this, fcxyVar);
            }
        }
        Object obj3 = dhvsVar.f;
        fcyl fcylVar = fcyl.a;
        int i2 = dhvsVar.h;
        if (i2 == 0) {
            fctl.b(obj3);
            list3 = list2;
            obj = evqsVar;
            closeable2 = closeable;
            it = this.e.iterator();
            dhvsVar2 = dhvsVar;
            fdapVar2 = fdapVar;
            list4 = list;
            if (it.hasNext()) {
            }
        } else {
            if (i2 == 1) {
                Object obj4 = dhvsVar.d;
                obj2 = dhvsVar.c;
                Object obj5 = dhvsVar.b;
                Object obj6 = dhvsVar.a;
                fctl.b(obj3);
                dhyrVar = (dhyr) obj3;
                dhyrVar.getClass();
                list7 = obj6;
                closeable3 = obj4;
                list6 = obj5;
                ArrayList arrayList = new ArrayList();
                while (r2.hasNext()) {
                }
                ArrayList arrayList2 = new ArrayList();
                while (r5.hasNext()) {
                }
                return new dhwb(arrayList, dhyrVar, arrayList2, closeable3, (evqs) obj2);
            }
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj7 = dhvsVar.e;
            Object obj8 = dhvsVar.d;
            Object obj9 = dhvsVar.c;
            Object obj10 = dhvsVar.b;
            Object obj11 = dhvsVar.a;
            fdap fdapVar3 = dhvsVar.i;
            fctl.b(obj3);
            dhvsVar2 = dhvsVar;
            List list9 = obj11;
            it = obj7;
            list3 = obj10;
            closeable2 = obj8;
            obj = obj9;
            dhyrVar = (dhyr) obj3;
            if (dhyrVar == null) {
                list5 = list3;
                list8 = list9;
                obj2 = obj;
                closeable3 = closeable2;
                list7 = list8;
                list6 = list5;
                ArrayList arrayList3 = new ArrayList();
                for (final dhuk dhukVar : list7) {
                    dhoz dhozVar = (dhoz) fdey.f(fdey.k(fcva.ax(this.b), new fdap() { // from class: dhvr
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj12) {
                            dhpc dhpcVar = (dhpc) obj12;
                            dhpcVar.getClass();
                            return dhpcVar.a(dhukVar);
                        }
                    }));
                    dhpe dhpeVar = dhozVar != null ? new dhpe(new dhpd(dhukVar.b, dhukVar.c), dhozVar) : null;
                    if (dhpeVar == null) {
                        ((ekrd) a.j().h("com/google/android/libraries/abuse/hades/moirai/protections/DefaultProtectionLoader", "loadClassifier", 98, "DefaultProtectionLoader.kt")).t("Classifier not produced for model: %s", dhukVar.b);
                    }
                    if (dhpeVar != null) {
                        arrayList3.add(dhpeVar);
                    }
                }
                ArrayList arrayList22 = new ArrayList();
                for (final etqv etqvVar : list6) {
                    dhts dhtsVar = (dhts) fdey.f(fdey.k(fcva.ax(this.c), new fdap() { // from class: dhvq
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj12) {
                            ((dhox) obj12).getClass();
                            dhyr dhyrVar2 = dhyrVar;
                            dhtx dhtxVarA = dhyrVar2 != null ? dhyrVar2.a() : dhtv.a;
                            etqv etqvVar2 = etqvVar;
                            etqvVar2.getClass();
                            if (dhtxVarA.a) {
                                etrb etrbVarB = etrb.b(etqvVar2.c);
                                if (etrbVarB == null) {
                                    etrbVarB = etrb.UNRECOGNIZED;
                                }
                                if ((etrbVarB == etrb.TYPE_BLM_BLOCK_LIST ? etqvVar2 : null) != null) {
                                    return new dhtw(new fdap() { // from class: dhow
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdap
                                        public final Object invoke(Object obj13) {
                                            dhuu dhuuVar = (dhuu) obj13;
                                            dhuuVar.getClass();
                                            sdo sdoVar = dhuuVar.a().e;
                                            if (sdoVar == null) {
                                                sdoVar = sdo.a;
                                            }
                                            sdc sdcVar = sdoVar.c;
                                            if (sdcVar == null) {
                                                sdcVar = sdc.a;
                                            }
                                            if (1 != (sdcVar.b & 1)) {
                                                sdcVar = null;
                                            }
                                            String str = sdcVar != null ? sdcVar.c : null;
                                            if (str == null || str.length() == 0) {
                                                return null;
                                            }
                                            return str;
                                        }
                                    }, new dhoy(etqvVar2));
                                }
                            }
                            return null;
                        }
                    }));
                    if (dhtsVar != null) {
                        etrb etrbVarB = etrb.b(etqvVar.c);
                        if (etrbVarB == null) {
                            etrbVarB = etrb.UNRECOGNIZED;
                        }
                        etrbVarB.getClass();
                        int i3 = etqvVar.d;
                        dhtyVar = new dhty(dhtsVar);
                    } else {
                        dhtyVar = null;
                    }
                    if (dhtyVar != null) {
                        arrayList22.add(dhtyVar);
                    }
                }
                return new dhwb(arrayList3, dhyrVar, arrayList22, closeable3, (evqs) obj2);
            }
            fdapVar2 = fdapVar3;
            list4 = list9;
            if (it.hasNext()) {
                list5 = list3;
                dhyrVar = null;
                list8 = list4;
                obj2 = obj;
                closeable3 = closeable2;
                list7 = list8;
                list6 = list5;
                ArrayList arrayList32 = new ArrayList();
                while (r2.hasNext()) {
                }
                ArrayList arrayList222 = new ArrayList();
                while (r5.hasNext()) {
                }
                return new dhwb(arrayList32, dhyrVar, arrayList222, closeable3, (evqs) obj2);
            }
            dhys dhysVar = (dhys) it.next();
            dhvsVar2.i = (dhye) fdapVar2;
            dhvsVar2.a = list4;
            dhvsVar2.b = list3;
            dhvsVar2.c = obj;
            dhvsVar2.d = closeable2;
            dhvsVar2.e = it;
            dhvsVar2.h = 2;
            Object objA = dhysVar.a(fdapVar2, list3);
            if (objA == fcylVar) {
                return fcylVar;
            }
            fdapVar3 = fdapVar2;
            obj3 = objA;
            list9 = list4;
            dhyrVar = (dhyr) obj3;
            if (dhyrVar == null) {
            }
        }
    }
}
