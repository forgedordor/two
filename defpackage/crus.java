package defpackage;

import j$.util.Map;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class crus {
    private static final Map a = fcwa.g(new fcti(eykc.UNKNOWN_SPAM_VERDICT_ENFORCEMENT_ACTION, 0), new fcti(eykc.SKIPPED, 1), new fcti(eykc.DO_NOTHING, 2), new fcti(eykc.SHOW_WARNING, 3), new fcti(eykc.MOVE_TO_SPAM_FOLDER, 4), new fcti(eykc.ALLOW, 5));
    private final cruu b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public crus(cruu cruuVar) {
        cruuVar.getClass();
        this.b = cruuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean e(List list, Object obj) {
        return (list.isEmpty() || list.contains(obj)) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final int f(eykc eykcVar) {
        return ((Number) Map.EL.getOrDefault(a, eykcVar, 0)).intValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r12v17, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00d4, code lost:
    
        if (r15 == r1) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0112, code lost:
    
        if (r15 != r1) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0121, code lost:
    
        return r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00d4 -> B:45:0x00d7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x0112 -> B:57:0x0114). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(csev csevVar, crvi crviVar, java.util.Map map, fcxy fcxyVar) throws Throwable {
        crup crupVar;
        csev csevVar2;
        Iterator it;
        crvi crviVar2;
        Iterator it2;
        if (fcxyVar instanceof crup) {
            crupVar = (crup) fcxyVar;
            int i = crupVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                crupVar.e = i - Integer.MIN_VALUE;
            } else {
                crupVar = new crup(this, fcxyVar);
            }
        }
        Object objB = crupVar.c;
        Object obj = fcyl.a;
        int i2 = crupVar.e;
        if (i2 == 0) {
            fctl.b(objB);
            for (crul crulVar : crviVar.b) {
                csdl csdlVar = csdl.a;
                int iA = cruk.a(crulVar.b);
                if (iA == 0) {
                    iA = 1;
                }
                csdl csdlVarB = csdk.b(iA);
                if (csdlVarB == csdl.a || !map.containsKey(csdlVarB)) {
                    return false;
                }
                Object obj2 = map.get(csdlVarB);
                obj2.getClass();
                cruo cruoVar = (cruo) obj2;
                eoff eoffVar = cruoVar.b;
                eoff eoffVarB = eoff.b(crulVar.d);
                if (eoffVarB == null) {
                    eoffVarB = eoff.UNRECOGNIZED;
                }
                if (eoffVar == eoffVarB && cruoVar.a.compareTo(new csdo(crulVar.c)) >= 0) {
                }
                return false;
            }
            Iterator it3 = crviVar.e.iterator();
            csevVar2 = csevVar;
            it = it3;
            crviVar2 = crviVar;
            if (it.hasNext()) {
            }
        } else if (i2 == 1) {
            Object obj3 = crupVar.b;
            crvi crviVar3 = (crvi) crupVar.a;
            csev csevVar3 = crupVar.f;
            fctl.b(objB);
            crviVar2 = crviVar3;
            csevVar2 = csevVar3;
            Iterator it4 = obj3;
            it = it4;
            if (((Boolean) objB).booleanValue()) {
                return false;
            }
            if (it.hasNext()) {
                evtg evtgVar = crviVar2.d;
                evtgVar.getClass();
                if (evtgVar.isEmpty()) {
                    return true;
                }
                it2 = crviVar2.d.iterator();
                if (it2.hasNext()) {
                }
            } else {
                crtk crtkVar = (crtk) it.next();
                crtkVar.getClass();
                crupVar.f = csevVar2;
                crupVar.a = crviVar2;
                crupVar.b = it;
                crupVar.e = 1;
                objB = b(csevVar2, crtkVar, crupVar);
                it4 = it;
            }
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it2 = (Iterator) crupVar.a;
            csevVar2 = crupVar.f;
            fctl.b(objB);
            if (((Boolean) objB).booleanValue()) {
                return true;
            }
            if (it2.hasNext()) {
                return false;
            }
            crtk crtkVar2 = (crtk) it2.next();
            crtkVar2.getClass();
            crupVar.f = csevVar2;
            crupVar.a = it2;
            crupVar.b = null;
            crupVar.e = 2;
            objB = b(csevVar2, crtkVar2, crupVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r13v34, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r13v35, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(csev csevVar, crtk crtkVar, fcxy fcxyVar) throws Throwable {
        cruq cruqVar;
        csev csevVar2;
        ArrayList arrayList;
        crtk crtkVar2;
        crus crusVar;
        String lowerCase;
        ArrayList arrayList2;
        csev csevVar3;
        crus crusVar2;
        String str;
        String lowerCase2;
        List evszVar;
        crus crusVar3;
        csoc csocVar;
        if (fcxyVar instanceof cruq) {
            cruqVar = (cruq) fcxyVar;
            int i = cruqVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                cruqVar.f = i - Integer.MIN_VALUE;
            } else {
                cruqVar = new cruq(this, fcxyVar);
            }
        }
        Object objA = cruqVar.d;
        fcyl fcylVar = fcyl.a;
        int i2 = cruqVar.f;
        eofj eofjVarD = null;
        if (i2 == 0) {
            fctl.b(objA);
            evtg<String> evtgVar = crtkVar.d;
            evtgVar.getClass();
            ArrayList arrayList3 = new ArrayList(fcva.p(evtgVar, 10));
            for (String str2 : evtgVar) {
                str2.getClass();
                String lowerCase3 = str2.toLowerCase(Locale.ROOT);
                lowerCase3.getClass();
                arrayList3.add(lowerCase3);
            }
            csch cschVar = csevVar.a;
            cruqVar.a = csevVar;
            cruqVar.b = crtkVar;
            cruqVar.g = this;
            cruqVar.c = arrayList3;
            cruqVar.f = 1;
            objA = cschVar.a(cruqVar);
            if (objA != fcylVar) {
                csevVar2 = csevVar;
                arrayList = arrayList3;
                crtkVar2 = crtkVar;
                crusVar = this;
            }
            return fcylVar;
        }
        if (i2 == 1) {
            Object obj = cruqVar.c;
            crus crusVar4 = cruqVar.g;
            crtkVar2 = (crtk) cruqVar.b;
            csevVar2 = (csev) cruqVar.a;
            fctl.b(objA);
            arrayList = obj;
            crusVar = crusVar4;
        } else {
            if (i2 == 2) {
                Object obj2 = cruqVar.c;
                crus crusVar5 = cruqVar.g;
                crtkVar2 = (crtk) cruqVar.b;
                csevVar3 = (csev) cruqVar.a;
                fctl.b(objA);
                arrayList2 = obj2;
                crusVar2 = crusVar5;
                str = (String) objA;
                if (str == null) {
                    lowerCase2 = str.toLowerCase(Locale.ROOT);
                    lowerCase2.getClass();
                } else {
                    lowerCase2 = null;
                }
                if (!crusVar2.e(arrayList2, lowerCase2)) {
                    return false;
                }
                evsx evsxVar = crtkVar2.f;
                evsy evsyVar = crtk.a;
                if (new evsz(evsxVar, evsyVar).contains(eoer.UNKNOWN_CONVERSATION_PROTOCOL)) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                if (new evsz(crtkVar2.f, evsyVar).contains(eoer.RBM)) {
                    throw new IllegalArgumentException("Appears as RCS ");
                }
                if (new evsz(crtkVar2.f, evsyVar).contains(eoer.LIGHTER)) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                if (e(new evsz(crtkVar2.f, evsyVar), crxu.a(csevVar3.i))) {
                    return false;
                }
                evsx evsxVar2 = crtkVar2.g;
                evsy evsyVar2 = crtk.b;
                if (new evsz(evsxVar2, evsyVar2).contains(eofj.UNKNOWN_DESTINATION_TYPE)) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                evszVar = new evsz(crtkVar2.g, evsyVar2);
                if (csds.a().booleanValue()) {
                    fdkf fdkfVar = csevVar3.a.c;
                    cruqVar.a = this;
                    cruqVar.b = evszVar;
                    cruqVar.g = null;
                    cruqVar.c = null;
                    cruqVar.f = 3;
                    objA = fdkfVar.c(cruqVar);
                    if (objA != fcylVar) {
                        crusVar3 = this;
                        csocVar = (csoc) objA;
                        if (csocVar != null) {
                        }
                        if (crusVar3.e(evszVar, eofjVarD)) {
                        }
                    }
                } else {
                    fdkf fdkfVar2 = csevVar3.a.d;
                    cruqVar.a = this;
                    cruqVar.b = evszVar;
                    cruqVar.g = null;
                    cruqVar.c = null;
                    cruqVar.f = 4;
                    objA = fdkfVar2.c(cruqVar);
                    if (objA != fcylVar) {
                        crusVar3 = this;
                        eofjVarD = (eofj) objA;
                        if (crusVar3.e(evszVar, eofjVarD)) {
                        }
                    }
                }
                return fcylVar;
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                evszVar = (List) cruqVar.b;
                crusVar3 = (crus) cruqVar.a;
                fctl.b(objA);
                eofjVarD = (eofj) objA;
                return crusVar3.e(evszVar, eofjVarD);
            }
            evszVar = (List) cruqVar.b;
            crusVar3 = (crus) cruqVar.a;
            fctl.b(objA);
            csocVar = (csoc) objA;
            if (csocVar != null) {
                eofjVarD = csocVar.d();
            }
            if (crusVar3.e(evszVar, eofjVarD)) {
            }
        }
        String str3 = (String) objA;
        if (str3 != null) {
            lowerCase = str3.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        } else {
            lowerCase = null;
        }
        if (crusVar.e(arrayList, lowerCase)) {
            return false;
        }
        evtg<String> evtgVar2 = crtkVar2.e;
        evtgVar2.getClass();
        ArrayList arrayList4 = new ArrayList(fcva.p(evtgVar2, 10));
        for (String str4 : evtgVar2) {
            str4.getClass();
            String lowerCase4 = str4.toLowerCase(Locale.ROOT);
            lowerCase4.getClass();
            arrayList4.add(lowerCase4);
        }
        csch cschVar2 = csevVar2.a;
        cruqVar.a = csevVar2;
        cruqVar.b = crtkVar2;
        cruqVar.g = this;
        cruqVar.c = arrayList4;
        cruqVar.f = 2;
        objA = cschVar2.b(cruqVar);
        if (objA != fcylVar) {
            arrayList2 = arrayList4;
            csevVar3 = csevVar2;
            crusVar2 = this;
            str = (String) objA;
            if (str == null) {
            }
            if (!crusVar2.e(arrayList2, lowerCase2)) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:76:0x00f2 */
    /* JADX DEBUG: Multi-variable search result rejected for r12v14, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v10, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r6v11, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0113, code lost:
    
        if (r13 == r1) goto L40;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00b6 -> B:26:0x00ba). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00ce -> B:17:0x0060). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0113 -> B:41:0x0116). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(csev csevVar, Collection collection, fcxy fcxyVar) throws Throwable {
        crur crurVar;
        Iterator it;
        LinkedHashMap linkedHashMap;
        eykc eykcVar;
        Iterator it2;
        csev csevVar2;
        LinkedHashMap linkedHashMap2;
        Set linkedHashSet;
        if (fcxyVar instanceof crur) {
            crurVar = (crur) fcxyVar;
            int i = crurVar.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                crurVar.g = i - Integer.MIN_VALUE;
            } else {
                crurVar = new crur(this, fcxyVar);
            }
        }
        Object objA = crurVar.e;
        Object obj = fcyl.a;
        int i2 = crurVar.g;
        if (i2 == 0) {
            fctl.b(objA);
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            it = collection.iterator();
            linkedHashMap = linkedHashMap3;
            if (!it.hasNext()) {
            }
        } else if (i2 == 1) {
            csnw csnwVar = (csnw) crurVar.c;
            it = (Iterator) crurVar.b;
            Object obj2 = crurVar.a;
            csev csevVar3 = crurVar.h;
            fctl.b(objA);
            LinkedHashMap linkedHashMap4 = obj2;
            alqm alqmVar = (alqm) objA;
            if (alqmVar == null && (alqmVar.C() || alqmVar.s())) {
                csevVar = csevVar3;
                linkedHashMap = linkedHashMap4;
                if (!it.hasNext()) {
                }
            } else {
                csnw csnwVar2 = csnwVar;
                csevVar = csevVar3;
                LinkedHashMap linkedHashMap5 = linkedHashMap4;
                linkedHashMap5.put(csnwVar2.a, new cruo(csnwVar2.b, csnwVar2.c));
                linkedHashMap = linkedHashMap5;
                if (!it.hasNext()) {
                    csnwVar2 = (csnw) it.next();
                    Object objE = ((cczi) crtr.v.get()).e();
                    objE.getClass();
                    linkedHashMap5 = linkedHashMap;
                    if (((Boolean) objE).booleanValue()) {
                        linkedHashMap5 = linkedHashMap;
                        if (fcwm.d(csdl.g, csdl.h, csdl.j, csdl.e).contains(csnwVar2.a)) {
                            crurVar.h = csevVar;
                            crurVar.a = linkedHashMap;
                            crurVar.b = it;
                            crurVar.c = csnwVar2;
                            crurVar.g = 1;
                            Object objD = csevVar.a.d(crurVar);
                            if (objD != obj) {
                                csevVar3 = csevVar;
                                csnwVar = csnwVar2;
                                objA = objD;
                                linkedHashMap4 = linkedHashMap;
                                alqm alqmVar2 = (alqm) objA;
                                if (alqmVar2 == null) {
                                }
                                csnw csnwVar22 = csnwVar;
                                csevVar = csevVar3;
                                LinkedHashMap linkedHashMap52 = linkedHashMap4;
                            }
                            return obj;
                        }
                    }
                    linkedHashMap52.put(csnwVar22.a, new cruo(csnwVar22.b, csnwVar22.c));
                    linkedHashMap = linkedHashMap52;
                    if (!it.hasNext()) {
                        eykc eykcVar2 = eykc.UNKNOWN_SPAM_VERDICT_ENFORCEMENT_ACTION;
                        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                        eykcVar = eykcVar2;
                        it2 = this.b.c.iterator();
                        csevVar2 = csevVar;
                        linkedHashMap2 = linkedHashMap;
                        linkedHashSet = linkedHashSet2;
                        if (it2.hasNext()) {
                        }
                    }
                }
            }
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            crvi crviVar = crurVar.i;
            Object obj3 = crurVar.d;
            linkedHashSet = (Set) crurVar.c;
            eykcVar = (eykc) crurVar.b;
            Object obj4 = crurVar.a;
            csevVar2 = crurVar.h;
            fctl.b(objA);
            linkedHashMap2 = obj4;
            it2 = obj3;
            if (((Boolean) objA).booleanValue()) {
                eykc eykcVarB = eykc.b(crviVar.c);
                if (eykcVarB == null) {
                    eykcVarB = eykc.UNRECOGNIZED;
                }
                eykcVarB.getClass();
                if (f(eykcVarB) > f(eykcVar)) {
                    eykc eykcVarB2 = eykc.b(crviVar.c);
                    if (eykcVarB2 == null) {
                        eykcVarB2 = eykc.UNRECOGNIZED;
                    }
                    eykcVarB2.getClass();
                    linkedHashSet = new LinkedHashSet();
                    eykcVar = eykcVarB2;
                }
                eykc eykcVarB3 = eykc.b(crviVar.c);
                if (eykcVarB3 == null) {
                    eykcVarB3 = eykc.UNRECOGNIZED;
                }
                eykcVarB3.getClass();
                if (f(eykcVarB3) >= f(eykcVar)) {
                    for (crul crulVar : crviVar.b) {
                        csdl csdlVar = csdl.a;
                        int iA = cruk.a(crulVar.b);
                        if (iA == 0) {
                            iA = 1;
                        }
                        csdl csdlVarB = csdk.b(iA);
                        if (csdlVarB != csdl.a) {
                            linkedHashSet.add(csdlVarB);
                        }
                    }
                }
            }
            if (it2.hasNext()) {
                if (eykcVar != eykc.UNKNOWN_SPAM_VERDICT_ENFORCEMENT_ACTION) {
                    linkedHashSet.getClass();
                    csdn csdnVar = new csdn(fcva.av(linkedHashSet));
                    String str = this.b.d;
                    str.getClass();
                    return new crun(eykcVar, csdnVar, str);
                }
                cruu cruuVar = this.b;
                eykc eykcVarB4 = eykc.b(cruuVar.b);
                if (eykcVarB4 == null) {
                    eykcVarB4 = eykc.UNRECOGNIZED;
                }
                eykcVarB4.getClass();
                csdn csdnVar2 = new csdn();
                String str2 = cruuVar.d;
                str2.getClass();
                return new crun(eykcVarB4, csdnVar2, str2);
            }
            crviVar = (crvi) it2.next();
            crviVar.getClass();
            crurVar.h = csevVar2;
            crurVar.a = linkedHashMap2;
            crurVar.b = eykcVar;
            crurVar.c = linkedHashSet;
            crurVar.d = it2;
            crurVar.i = crviVar;
            crurVar.g = 2;
            objA = a(csevVar2, crviVar, linkedHashMap2, crurVar);
            linkedHashMap2 = linkedHashMap2;
            it2 = it2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String d() {
        String str = this.b.d;
        str.getClass();
        return str;
    }
}
