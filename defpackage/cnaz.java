package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cnaz {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/tachygram/chat/GroupSyncer");
    private final eqfb b;
    private final cnbc c;
    private final cnaj d;
    private final cnam e;
    private final cnhz f;
    private final ardl g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cnaz(eqfb eqfbVar, fdjx fdjxVar, cnbc cnbcVar, cnaj cnajVar, cnam cnamVar, cnhz cnhzVar, ardl ardlVar) {
        eqfbVar.getClass();
        fdjxVar.getClass();
        cnhzVar.getClass();
        ardlVar.getClass();
        this.b = eqfbVar;
        this.c = cnbcVar;
        this.d = cnajVar;
        this.e = cnamVar;
        this.f = cnhzVar;
        this.g = ardlVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(eqdr eqdrVar, aubq aubqVar, fcxy fcxyVar) {
        cnau cnauVar;
        if (fcxyVar instanceof cnau) {
            cnauVar = (cnau) fcxyVar;
            int i = cnauVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cnauVar.c = i - Integer.MIN_VALUE;
            } else {
                cnauVar = new cnau(this, fcxyVar);
            }
        }
        Object objC = cnauVar.a;
        Object obj = fcyl.a;
        int i2 = cnauVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objC);
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "BugleTachygram");
                ekrd ekrdVar = (ekrd) ekrwVarH;
                ekrdVar.X(cqnc.N, eqdrVar.a.c);
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/tachygram/chat/GroupSyncer", "sync", 88, "GroupSyncer.kt")).q("Running RCS group sync");
                eqfb eqfbVar = this.b;
                cnauVar.d = eqdrVar;
                cnauVar.e = aubqVar;
                cnauVar.c = 1;
                objC = eqfbVar.c(eqdrVar, cnauVar);
                if (objC != obj) {
                }
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objC);
                return objC;
            }
            aubqVar = cnauVar.e;
            eqdrVar = cnauVar.d;
            fctl.b(objC);
            eqds eqdsVar = (eqds) objC;
            cnauVar.d = null;
            cnauVar.e = null;
            cnauVar.c = 2;
            Object objD = d(aubqVar, eqdsVar, cnauVar);
            return objD == obj ? obj : objD;
        } catch (eqgc e) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleTachygram");
            ekrd ekrdVar2 = (ekrd) ((ekrd) ekrwVarJ).g(e);
            ekrdVar2.X(cqnc.N, eqdrVar.a.c);
            ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/tachygram/chat/GroupSyncer", "sync", 97, "GroupSyncer.kt")).q("Exception thrown while attempting to retrieve GroupInfo from the server.");
            eqcr eqcrVar = e.a.c;
            return (eqcrVar == eqcr.a || eqcrVar == eqcr.f) ? cnar.c : cnar.b;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, aubq aubqVar, fcxy fcxyVar) throws Throwable {
        cnat cnatVar;
        if (fcxyVar instanceof cnat) {
            cnatVar = (cnat) fcxyVar;
            int i = cnatVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cnatVar.c = i - Integer.MIN_VALUE;
            } else {
                cnatVar = new cnat(this, fcxyVar);
            }
        }
        Object objC = cnatVar.a;
        Object obj = fcyl.a;
        int i2 = cnatVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarB = this.f.b(str);
            cnatVar.d = aubqVar;
            cnatVar.c = 1;
            objC = fdxs.c(eijuVarB, cnatVar);
            if (objC != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            return objC;
        }
        aubqVar = cnatVar.d;
        fctl.b(objC);
        ezol ezolVar = (ezol) objC;
        ezolVar.getClass();
        eqdr eqdrVar = new eqdr(ezolVar, null, 2);
        cnatVar.d = null;
        cnatVar.c = 2;
        Object objA = a(eqdrVar, aubqVar, cnatVar);
        return objA == obj ? obj : objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r12v20, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r13v2, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00ef, code lost:
    
        if (r0 == r3) goto L72;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0116 -> B:51:0x01e1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0145 -> B:51:0x01e1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x0188 -> B:29:0x00fe). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x01d5 -> B:50:0x01d8). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(aubq aubqVar, fcxy fcxyVar) throws Throwable {
        cnav cnavVar;
        aubq aubqVar2;
        List arrayList;
        Iterator it;
        int size;
        int size2;
        eqds eqdsVar;
        int i;
        boolean z;
        int i2;
        Iterator it2;
        aubk aubkVarB;
        int i3;
        List list;
        int i4;
        int i5;
        int i6;
        Iterator it3;
        aubk aubkVarB2;
        Iterator it4;
        if (fcxyVar instanceof cnav) {
            cnavVar = (cnav) fcxyVar;
            int i7 = cnavVar.h;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                cnavVar.h = i7 - Integer.MIN_VALUE;
            } else {
                cnavVar = new cnav(this, fcxyVar);
            }
        }
        Object objE = cnavVar.f;
        fcyl fcylVar = fcyl.a;
        boolean z2 = true;
        try {
            switch (cnavVar.h) {
                case 0:
                    fctl.b(objE);
                    ekrw ekrwVarH = a.h();
                    ekrwVarH.X(eksq.a, "BugleTachygram");
                    ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/tachygram/chat/GroupSyncer", "syncAllGroups", 162, "GroupSyncer.kt")).q("Syncing all RCS groups");
                    eqfb eqfbVar = this.b;
                    aubqVar2 = aubqVar;
                    cnavVar.a = aubqVar2;
                    cnavVar.h = 1;
                    objE = eqfbVar.e(cnavVar);
                    if (objE != fcylVar) {
                        Iterable iterable = (Iterable) objE;
                        ekrw ekrwVarH2 = a.h();
                        ekrwVarH2.X(eksq.a, "BugleTachygram");
                        ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/tachygram/chat/GroupSyncer", "syncAllGroups", 166, "GroupSyncer.kt")).r("Fetched %d groupIds from the server", ekis.b(iterable));
                        eqfb eqfbVar2 = this.b;
                        cnavVar.a = aubqVar2;
                        cnavVar.h = 2;
                        objE = eqfbVar2.d(iterable, cnavVar);
                        break;
                    }
                    return fcylVar;
                case 1:
                    aubqVar2 = (aubq) cnavVar.a;
                    fctl.b(objE);
                    Iterable iterable2 = (Iterable) objE;
                    ekrw ekrwVarH22 = a.h();
                    ekrwVarH22.X(eksq.a, "BugleTachygram");
                    ((ekrd) ekrwVarH22.h("com/google/android/apps/messaging/shared/tachygram/chat/GroupSyncer", "syncAllGroups", 166, "GroupSyncer.kt")).r("Fetched %d groupIds from the server", ekis.b(iterable2));
                    eqfb eqfbVar22 = this.b;
                    cnavVar.a = aubqVar2;
                    cnavVar.h = 2;
                    objE = eqfbVar22.d(iterable2, cnavVar);
                    break;
                case 2:
                    aubqVar2 = (aubq) cnavVar.a;
                    fctl.b(objE);
                    Iterable iterable3 = (Iterable) objE;
                    arrayList = new ArrayList();
                    it = iterable3.iterator();
                    size = 0;
                    size2 = 0;
                    if (!it.hasNext()) {
                        eqds eqdsVar2 = (eqds) it.next();
                        eqdr eqdrVar = eqdsVar2.a;
                        z = z2;
                        if (eqdrVar.b.isEmpty()) {
                            ekrw ekrwVarJ = a.j();
                            ekrwVarJ.X(eksq.a, "BugleTachygram");
                            ekrd ekrdVar = (ekrd) ekrwVarJ;
                            ekrdVar.X(cqnc.N, eqdrVar.a.c);
                            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/tachygram/chat/GroupSyncer", "syncAllGroups", 189, "GroupSyncer.kt")).q("Tachygram fetched group information missing the conference URI.");
                            size2++;
                        } else if (this.g.a()) {
                            arrayList.add(eqdsVar2);
                        } else {
                            eiju eijuVarA = this.d.a(eqdsVar2, aubqVar2);
                            eijuVarA.getClass();
                            cnavVar.a = aubqVar2;
                            cnavVar.b = arrayList;
                            cnavVar.c = it;
                            cnavVar.i = eqdsVar2;
                            cnavVar.d = size;
                            cnavVar.e = size2;
                            cnavVar.h = 3;
                            Object objC = fdxs.c(eijuVarA, cnavVar);
                            if (objC != fcylVar) {
                                int i8 = size2;
                                it2 = it;
                                objE = objC;
                                i2 = i8;
                                i = size;
                                eqdsVar = eqdsVar2;
                                objE.getClass();
                                aubkVarB = aubk.b(((aubl) objE).c);
                                if (aubkVarB == null) {
                                    aubkVarB = aubk.UNKNOWN_STATUS;
                                }
                                if (aubkVarB != aubk.FAILED_PERMANENTLY) {
                                    ekrw ekrwVarJ2 = a.j();
                                    ekrwVarJ2.X(eksq.a, "BugleTachygram");
                                    ekrd ekrdVar2 = (ekrd) ekrwVarJ2;
                                    ekrdVar2.X(cqnc.N, eqdsVar.a.a.c);
                                    ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/tachygram/chat/GroupSyncer", "syncAllGroups", 206, "GroupSyncer.kt")).q("ChatAPI failed to sync group.");
                                    int i9 = i2 + 1;
                                    Iterator it5 = it2;
                                    size2 = i9;
                                    it = it5;
                                    z2 = z;
                                    size = i;
                                    if (!it.hasNext()) {
                                        if (this.g.a()) {
                                            cnam cnamVar = this.e;
                                            cnavVar.a = arrayList;
                                            cnavVar.b = null;
                                            cnavVar.c = null;
                                            cnavVar.i = null;
                                            cnavVar.d = size;
                                            cnavVar.e = size2;
                                            cnavVar.h = 5;
                                            objE = cnam.c(cnamVar, arrayList, aubqVar2, cnavVar);
                                            if (objE != fcylVar) {
                                                i5 = size;
                                                i6 = size2;
                                                aubkVarB2 = aubk.b(((aubl) objE).c);
                                                if (aubkVarB2 == null) {
                                                    aubkVarB2 = aubk.UNKNOWN_STATUS;
                                                }
                                                if (aubkVarB2 != aubk.FAILED_PERMANENTLY) {
                                                    ekrw ekrwVarJ3 = a.j();
                                                    ekrwVarJ3.X(eksq.a, "BugleTachygram");
                                                    ((ekrd) ekrwVarJ3.h("com/google/android/apps/messaging/shared/tachygram/chat/GroupSyncer", "syncAllGroups", 217, "GroupSyncer.kt")).q("ChatAPI failed to sync group list.");
                                                    size2 = i6 + arrayList.size();
                                                    size = i5;
                                                } else {
                                                    it4 = arrayList.iterator();
                                                    while (it4.hasNext()) {
                                                        eiju eijuVarA2 = this.c.a((eqds) it4.next());
                                                        eijuVarA2.getClass();
                                                        cnavVar.a = arrayList;
                                                        cnavVar.b = it4;
                                                        cnavVar.d = i5;
                                                        cnavVar.e = i6;
                                                        cnavVar.h = 6;
                                                        if (fdxs.c(eijuVarA2, cnavVar) == fcylVar) {
                                                        }
                                                    }
                                                    size = i5 + arrayList.size();
                                                    size2 = i6;
                                                }
                                            }
                                        }
                                        ekrw ekrwVarH3 = a.h();
                                        ekrwVarH3.X(eksq.a, "BugleTachygram");
                                        ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/shared/tachygram/chat/GroupSyncer", "syncAllGroups", 228, "GroupSyncer.kt")).u("Group sync: %d groups failed, %d groups succeeded ", size2, size);
                                        return cnar.a;
                                    }
                                } else {
                                    eiju eijuVarA3 = this.c.a(eqdsVar);
                                    eijuVarA3.getClass();
                                    cnavVar.a = aubqVar2;
                                    cnavVar.b = arrayList;
                                    cnavVar.c = it2;
                                    cnavVar.i = null;
                                    cnavVar.d = i;
                                    cnavVar.e = i2;
                                    cnavVar.h = 4;
                                    objE = fdxs.c(eijuVarA3, cnavVar);
                                    if (objE != fcylVar) {
                                        i3 = i2;
                                        list = arrayList;
                                        i4 = i;
                                        it3 = it2;
                                        int i10 = i4 + 1;
                                        int i11 = i3;
                                        size = i10;
                                        it = it3;
                                        size2 = i11;
                                        arrayList = list;
                                    }
                                }
                            }
                        }
                        z2 = z;
                        if (!it.hasNext()) {
                        }
                    }
                    return fcylVar;
                case 3:
                    int i12 = cnavVar.e;
                    int i13 = cnavVar.d;
                    eqdsVar = cnavVar.i;
                    Object obj = cnavVar.c;
                    List list2 = (List) cnavVar.b;
                    aubq aubqVar3 = (aubq) cnavVar.a;
                    fctl.b(objE);
                    i = i13;
                    arrayList = list2;
                    z = true;
                    i2 = i12;
                    aubqVar2 = aubqVar3;
                    it2 = obj;
                    objE.getClass();
                    aubkVarB = aubk.b(((aubl) objE).c);
                    if (aubkVarB == null) {
                    }
                    if (aubkVarB != aubk.FAILED_PERMANENTLY) {
                    }
                    break;
                case 4:
                    int i14 = cnavVar.e;
                    i4 = cnavVar.d;
                    Object obj2 = cnavVar.c;
                    List list3 = (List) cnavVar.b;
                    aubq aubqVar4 = (aubq) cnavVar.a;
                    fctl.b(objE);
                    z = true;
                    list = list3;
                    it3 = obj2;
                    i3 = i14;
                    aubqVar2 = aubqVar4;
                    int i102 = i4 + 1;
                    int i112 = i3;
                    size = i102;
                    it = it3;
                    size2 = i112;
                    arrayList = list;
                    z2 = z;
                    if (!it.hasNext()) {
                    }
                    return fcylVar;
                case 5:
                    i6 = cnavVar.e;
                    i5 = cnavVar.d;
                    List list4 = (List) cnavVar.a;
                    fctl.b(objE);
                    arrayList = list4;
                    aubkVarB2 = aubk.b(((aubl) objE).c);
                    if (aubkVarB2 == null) {
                    }
                    if (aubkVarB2 != aubk.FAILED_PERMANENTLY) {
                    }
                    break;
                case 6:
                    i6 = cnavVar.e;
                    i5 = cnavVar.d;
                    it4 = (Iterator) cnavVar.b;
                    arrayList = (List) cnavVar.a;
                    fctl.b(objE);
                    while (it4.hasNext()) {
                    }
                    size = i5 + arrayList.size();
                    size2 = i6;
                    ekrw ekrwVarH32 = a.h();
                    ekrwVarH32.X(eksq.a, "BugleTachygram");
                    ((ekrd) ekrwVarH32.h("com/google/android/apps/messaging/shared/tachygram/chat/GroupSyncer", "syncAllGroups", 228, "GroupSyncer.kt")).u("Group sync: %d groups failed, %d groups succeeded ", size2, size);
                    return cnar.a;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (eqgc e) {
            ekrw ekrwVarJ4 = a.j();
            ekrwVarJ4.X(eksq.a, "BugleTachygram");
            ((ekrd) ((ekrd) ekrwVarJ4).g(e).h("com/google/android/apps/messaging/shared/tachygram/chat/GroupSyncer", "syncAllGroups", 172, "GroupSyncer.kt")).q("Exception thrown while attempting to retrieve RCS groups from the server.");
            return e.a.c == eqcr.a ? cnar.c : cnar.b;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0084, code lost:
    
        if (r9 == r1) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x009b, code lost:
    
        if (r9 == r1) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c6, code lost:
    
        if (r9 != r1) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(aubq aubqVar, eqds eqdsVar, fcxy fcxyVar) throws Throwable {
        cnaw cnawVar;
        aubl aublVar;
        if (fcxyVar instanceof cnaw) {
            cnawVar = (cnaw) fcxyVar;
            int i = cnawVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cnawVar.c = i - Integer.MIN_VALUE;
            } else {
                cnawVar = new cnaw(this, fcxyVar);
            }
        }
        Object objC = cnawVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cnawVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            if (eqdsVar.a.b.isEmpty()) {
                ekrw ekrwVarJ = a.j();
                ekrwVarJ.X(eksq.a, "BugleTachygram");
                ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/tachygram/chat/GroupSyncer", "syncFromGroupInfo", 128, "GroupSyncer.kt")).q("Tachygram fetched group information missing the conference URI.");
                return cnar.c;
            }
            if (this.g.a()) {
                cnam cnamVar = this.e;
                cnawVar.d = eqdsVar;
                cnawVar.c = 1;
                objC = cnamVar.a(eqdsVar, aubqVar, cnawVar);
            } else {
                eiju eijuVarA = this.d.a(eqdsVar, aubqVar);
                eijuVarA.getClass();
                cnawVar.d = eqdsVar;
                cnawVar.c = 2;
                objC = fdxs.c(eijuVarA, cnawVar);
            }
            return fcylVar;
        }
        if (i2 == 1) {
            eqdsVar = cnawVar.d;
            fctl.b(objC);
            aublVar = (aubl) objC;
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objC);
                return cnar.a;
            }
            eqdsVar = cnawVar.d;
            fctl.b(objC);
            objC.getClass();
            aublVar = (aubl) objC;
        }
        aubk aubkVarB = aubk.b(aublVar.c);
        if (aubkVarB == null) {
            aubkVarB = aubk.UNKNOWN_STATUS;
        }
        if (aubkVarB == aubk.FAILED_PERMANENTLY) {
            return cnar.c;
        }
        eiju eijuVarA2 = this.c.a(eqdsVar);
        eijuVarA2.getClass();
        cnawVar.d = null;
        cnawVar.c = 3;
        objC = fdxs.c(eijuVarA2, cnawVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r12v8, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(aubq aubqVar, Iterable iterable, fcxy fcxyVar) throws Throwable {
        cnax cnaxVar;
        Set setAv;
        if (fcxyVar instanceof cnax) {
            cnaxVar = (cnax) fcxyVar;
            int i = cnaxVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cnaxVar.d = i - Integer.MIN_VALUE;
            } else {
                cnaxVar = new cnax(this, fcxyVar);
            }
        }
        Object objD = cnaxVar.b;
        Object obj = fcyl.a;
        int i2 = cnaxVar.d;
        try {
            if (i2 == 0) {
                fctl.b(objD);
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "BugleTachygram");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/tachygram/chat/GroupSyncer", "syncGroups", 251, "GroupSyncer.kt")).r("Syncing %d RCS groups", ekis.b(iterable));
                setAv = fcva.av(iterable);
                eqfb eqfbVar = this.b;
                cnaxVar.e = aubqVar;
                cnaxVar.a = setAv;
                cnaxVar.d = 1;
                objD = eqfbVar.d(setAv, cnaxVar);
                if (objD == obj) {
                }
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objD);
                return objD;
            }
            Object obj2 = cnaxVar.a;
            aubq aubqVar2 = cnaxVar.e;
            fctl.b(objD);
            setAv = obj2;
            aubqVar = aubqVar2;
            Iterable iterable2 = (Iterable) objD;
            cnaxVar.e = null;
            cnaxVar.a = null;
            cnaxVar.d = 2;
            Object objF = f(aubqVar, setAv, iterable2, cnaxVar);
            return objF == obj ? obj : objF;
        } catch (eqgc e) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleTachygram");
            ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/shared/tachygram/chat/GroupSyncer", "syncGroups", 260, "GroupSyncer.kt")).q("Exception thrown while attempting to retrieve RCS groups from the server.");
            return e.a.c == eqcr.a ? cnar.c : cnar.b;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c9, code lost:
    
        if (r15 != r1) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(aubq aubqVar, Set set, Iterable iterable, fcxy fcxyVar) throws Throwable {
        cnay cnayVar;
        Iterator it;
        if (fcxyVar instanceof cnay) {
            cnayVar = (cnay) fcxyVar;
            int i = cnayVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cnayVar.d = i - Integer.MIN_VALUE;
            } else {
                cnayVar = new cnay(this, fcxyVar);
            }
        }
        Object objB = cnayVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cnayVar.d;
        if (i2 == 0) {
            fctl.b(objB);
            ArrayList arrayList = new ArrayList(fcva.p(iterable, 10));
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                arrayList.add(((eqds) it2.next()).a.a.c);
            }
            Set setAv = fcva.av(arrayList);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : set) {
                if (!setAv.contains(((eqdr) obj).a.c)) {
                    arrayList2.add(obj);
                }
            }
            if (!arrayList2.isEmpty()) {
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "BugleTachygram");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/tachygram/chat/GroupSyncer", "syncGroupsFromGroupInfos", 296, "GroupSyncer.kt")).r("Removing user from %d RCS groups", arrayList2.size());
            }
            cnam cnamVar = this.e;
            List listAo = fcva.ao(iterable);
            cnayVar.a = iterable;
            cnayVar.d = 1;
            objB = cnamVar.b(listAo, aubqVar, arrayList2, cnayVar);
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) cnayVar.a;
                fctl.b(objB);
                while (it.hasNext()) {
                    eiju eijuVarA = this.c.a((eqds) it.next());
                    eijuVarA.getClass();
                    cnayVar.a = it;
                    cnayVar.d = 2;
                    if (fdxs.c(eijuVarA, cnayVar) == fcylVar) {
                        return fcylVar;
                    }
                }
                ekrw ekrwVarH2 = a.h();
                ekrwVarH2.X(eksq.a, "BugleTachygram");
                ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/tachygram/chat/GroupSyncer", "syncGroupsFromGroupInfos", 311, "GroupSyncer.kt")).q("Group sync succeeded ");
                return cnar.a;
            }
            iterable = (Iterable) cnayVar.a;
            fctl.b(objB);
        }
        aubk aubkVarB = aubk.b(((aubl) objB).c);
        if (aubkVarB == null) {
            aubkVarB = aubk.UNKNOWN_STATUS;
        }
        if (aubkVarB == aubk.FAILED_PERMANENTLY) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleTachygram");
            ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/tachygram/chat/GroupSyncer", "syncGroupsFromGroupInfos", 305, "GroupSyncer.kt")).q("ChatAPI failed to sync group list.");
            return cnar.c;
        }
        it = iterable.iterator();
        while (it.hasNext()) {
        }
        ekrw ekrwVarH22 = a.h();
        ekrwVarH22.X(eksq.a, "BugleTachygram");
        ((ekrd) ekrwVarH22.h("com/google/android/apps/messaging/shared/tachygram/chat/GroupSyncer", "syncGroupsFromGroupInfos", 311, "GroupSyncer.kt")).q("Group sync succeeded ");
        return cnar.a;
    }
}
