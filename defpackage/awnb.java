package defpackage;

import android.net.Uri;
import j$.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class awnb {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/core/group/GroupEventConverter");
    private final awzf b;
    private final awjh c;
    private final cigc d;
    private final cogw e;
    private final ardo f;
    private final arel g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public awnb(awzf awzfVar, awjh awjhVar, cigc cigcVar, cogw cogwVar, ardo ardoVar, arel arelVar) {
        awzfVar.getClass();
        awjhVar.getClass();
        cogwVar.getClass();
        ardoVar.getClass();
        this.b = awzfVar;
        this.c = awjhVar;
        this.d = cigcVar;
        this.e = cogwVar;
        this.f = ardoVar;
        this.g = arelVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final awmu f(awnn awnnVar) {
        return awnnVar.a().isEmpty() ? awmu.d : awmu.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(awpx awpxVar, awmm awmmVar, Map map, fcxy fcxyVar) throws Throwable {
        awmw awmwVar;
        if (fcxyVar instanceof awmw) {
            awmwVar = (awmw) fcxyVar;
            int i = awmwVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                awmwVar.c = i - Integer.MIN_VALUE;
            } else {
                awmwVar = new awmw(this, fcxyVar);
            }
        }
        Object objD = awmwVar.a;
        Object obj = fcyl.a;
        int i2 = awmwVar.c;
        if (i2 == 0) {
            fctl.b(objD);
            Set set = awmmVar.c;
            awmwVar.d = awpxVar;
            awmwVar.e = awmmVar;
            awmwVar.c = 1;
            objD = d(set, map, awmwVar);
            if (objD == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            awmmVar = awmwVar.e;
            awpxVar = awmwVar.d;
            fctl.b(objD);
        }
        awnn awnnVar = (awnn) objD;
        return new awmp(awpxVar, awmmVar.a, awnnVar, new awmt(awmmVar.b, f(awnnVar), null, null, null, awmmVar.d, null, null, null, 192));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01c7 A[LOOP:0: B:85:0x01c1->B:87:0x01c7, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(audk audkVar, Map map, fcxy fcxyVar) throws Throwable {
        awmx awmxVar;
        awpx awpxVarA;
        Object obj;
        Map map2;
        awpx awpxVar;
        Map map3;
        awnc awncVar;
        audk audkVar2;
        awnb awnbVar;
        awnc awncVar2;
        awpx awpxVar2;
        audk audkVar3;
        awnn awnnVar;
        aubq aubqVar;
        String str;
        auet auetVar;
        audo audoVar;
        String str2;
        Uri uri;
        auid auidVar;
        Iterator<T> it;
        audk audkVar4 = audkVar;
        if (fcxyVar instanceof awmx) {
            awmxVar = (awmx) fcxyVar;
            int i = awmxVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                awmxVar.e = i - Integer.MIN_VALUE;
            } else {
                awmxVar = new awmx(this, fcxyVar);
            }
        }
        Object objD = awmxVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = awmxVar.e;
        if (i2 == 0) {
            fctl.b(objD);
            awso awsoVar = audkVar4.e;
            if (awsoVar == null) {
                awsoVar = awso.a;
            }
            awsoVar.getClass();
            awjh awjhVar = this.c;
            awpxVarA = awou.a(awsoVar);
            awjl awjlVarA = awjg.a(awpxVarA);
            awmxVar.f = audkVar4;
            awmxVar.a = map;
            awmxVar.b = awpxVarA;
            awmxVar.e = 1;
            Object objE = awjhVar.e(awjlVarA, awmxVar);
            if (objE != fcylVar) {
                obj = objE;
                map2 = map;
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                awnbVar = awmxVar.h;
                awncVar = awmxVar.g;
                awpxVar = (awpx) awmxVar.b;
                map3 = (Map) awmxVar.a;
                audkVar2 = awmxVar.f;
                fctl.b(objD);
                awmxVar.f = audkVar2;
                awmxVar.a = awpxVar;
                awmxVar.b = awncVar;
                awmxVar.g = null;
                awmxVar.h = null;
                awmxVar.e = 3;
                objD = awnbVar.d((Set) objD, map3, awmxVar);
                if (objD != fcylVar) {
                    awncVar2 = awncVar;
                    awpxVar2 = awpxVar;
                    audkVar3 = audkVar2;
                    awnnVar = (awnn) objD;
                    if (awnnVar.a().isEmpty()) {
                    }
                    aubqVar = audkVar3.f;
                    if (aubqVar == null) {
                    }
                    str = aubqVar.d;
                    str.getClass();
                    if (str.length() <= 0) {
                    }
                    if (str == null) {
                    }
                    awmu awmuVarF = f(awnnVar);
                    auetVar = audkVar3.i;
                    if (auetVar == null) {
                    }
                    String str3 = auetVar.c;
                    if (str3.length() != 0) {
                    }
                    audoVar = audkVar3.j;
                    if (audoVar == null) {
                    }
                    str2 = audoVar.c;
                    if (str2.length() == 0) {
                    }
                    if (str2 == null) {
                    }
                    if (this.f.a()) {
                    }
                    auidVar = audkVar3.o;
                    if (auidVar == null) {
                    }
                    evqs evqsVar = auidVar.c;
                    evqsVar.getClass();
                    if (true == evwm.b(evqsVar)) {
                    }
                    evsz evszVar = new evsz(audkVar3.g, audk.a);
                    cifz cifzVar = new cifz(0L);
                    it = evszVar.iterator();
                    while (it.hasNext()) {
                    }
                    cigb cigbVarA = cifzVar.a();
                    Instant instantF = this.e.f();
                    instantF.getClass();
                    return new awmp(awpxVar2, awncVar2, awnnVar, new awmt(awmlVar, awmuVarF, str, uri, evqsVar, cigbVarA, instantF, null, uri, 128));
                }
                return fcylVar;
            }
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            awncVar2 = (awnc) awmxVar.b;
            awpxVar2 = (awpx) awmxVar.a;
            audkVar3 = awmxVar.f;
            fctl.b(objD);
            awnnVar = (awnn) objD;
            if (awnnVar.a().isEmpty()) {
                ekrw ekrwVarJ = a.j();
                ekrwVarJ.X(eksq.a, "BugleCME");
                ekrd ekrdVar = (ekrd) ekrwVarJ;
                ekrdVar.X(cqnc.ah, awpxVar2);
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/core/group/GroupEventConverter", "createGroup$third_party_java_src_android_app_bugle_shared_java_com_google_android_apps_messaging_shared_core_group_group_event_converter_AUTO_DEPS_ORIGINAL", 58, "GroupEventConverter.kt")).q("Group created by GroupFullState has no self members");
            }
            aubqVar = audkVar3.f;
            if (aubqVar == null) {
                aubqVar = aubq.a;
            }
            str = aubqVar.d;
            str.getClass();
            if (str.length() <= 0) {
                str = null;
            }
            awml awmlVar = str == null ? new awml(str) : null;
            awmu awmuVarF2 = f(awnnVar);
            auetVar = audkVar3.i;
            if (auetVar == null) {
                auetVar = auet.a;
            }
            String str32 = auetVar.c;
            String str4 = str32.length() != 0 ? null : str32;
            audoVar = audkVar3.j;
            if (audoVar == null) {
                audoVar = audo.a;
            }
            str2 = audoVar.c;
            if (str2.length() == 0) {
                str2 = null;
            }
            Uri uri2 = str2 == null ? Uri.parse(str2) : null;
            if (this.f.a()) {
                audw audwVar = audkVar3.k;
                if (audwVar == null) {
                    audwVar = audw.a;
                }
                String str5 = audwVar.c;
                if (str5.length() == 0) {
                    str5 = null;
                }
                if (str5 != null) {
                    uri = Uri.parse(str5);
                }
            } else {
                uri = null;
            }
            auidVar = audkVar3.o;
            if (auidVar == null) {
                auidVar = auid.a;
            }
            evqs evqsVar2 = auidVar.c;
            evqsVar2.getClass();
            evqs evqsVar3 = true == evwm.b(evqsVar2) ? null : evqsVar2;
            evsz evszVar2 = new evsz(audkVar3.g, audk.a);
            cifz cifzVar2 = new cifz(0L);
            it = evszVar2.iterator();
            while (it.hasNext()) {
                cifzVar2.c((ciga) this.d.fM((aucp) it.next()));
            }
            cigb cigbVarA2 = cifzVar2.a();
            Instant instantF2 = this.e.f();
            instantF2.getClass();
            return new awmp(awpxVar2, awncVar2, awnnVar, new awmt(awmlVar, awmuVarF2, str4, uri2, evqsVar3, cigbVarA2, instantF2, null, uri, 128));
        }
        awpx awpxVar3 = (awpx) awmxVar.b;
        map2 = (Map) awmxVar.a;
        audk audkVar5 = awmxVar.f;
        fctl.b(objD);
        awpxVarA = awpxVar3;
        audkVar4 = audkVar5;
        obj = objD;
        awnc awncVar3 = new awnc(((awjb) obj).c);
        evtg evtgVar = audkVar4.h;
        evtgVar.getClass();
        ArrayList arrayList = new ArrayList(fcva.p(evtgVar, 10));
        Iterator<E> it2 = evtgVar.iterator();
        while (it2.hasNext()) {
            aubq aubqVar2 = ((auek) it2.next()).c;
            if (aubqVar2 == null) {
                aubqVar2 = aubq.a;
            }
            arrayList.add(aubqVar2);
        }
        awmxVar.f = audkVar4;
        awmxVar.a = map2;
        awmxVar.b = awpxVarA;
        awmxVar.g = awncVar3;
        awmxVar.h = this;
        awmxVar.e = 2;
        Object objC = c(arrayList, awmxVar);
        if (objC != fcylVar) {
            awpxVar = awpxVarA;
            objD = objC;
            map3 = map2;
            awncVar = awncVar3;
            audkVar2 = audkVar4;
            awnbVar = this;
            awmxVar.f = audkVar2;
            awmxVar.a = awpxVar;
            awmxVar.b = awncVar;
            awmxVar.g = null;
            awmxVar.h = null;
            awmxVar.e = 3;
            objD = awnbVar.d((Set) objD, map3, awmxVar);
            if (objD != fcylVar) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0065 -> B:20:0x0066). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(List list, fcxy fcxyVar) throws Throwable {
        awmy awmyVar;
        Iterator it;
        ArrayList arrayList;
        if (fcxyVar instanceof awmy) {
            awmyVar = (awmy) fcxyVar;
            int i = awmyVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                awmyVar.f = i - Integer.MIN_VALUE;
            } else {
                awmyVar = new awmy(this, fcxyVar);
            }
        }
        Object objC = awmyVar.d;
        fcyl fcylVar = fcyl.a;
        int i2 = awmyVar.f;
        if (i2 == 0) {
            fctl.b(objC);
            ArrayList arrayList2 = new ArrayList(fcva.p(list, 10));
            it = list.iterator();
            arrayList = arrayList2;
            if (it.hasNext()) {
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ?? r7 = awmyVar.c;
            ?? r2 = awmyVar.b;
            ?? r4 = awmyVar.a;
            fctl.b(objC);
            Iterator it2 = r2;
            ArrayList arrayList3 = r7;
            arrayList3.add(new awnk((awjl) objC));
            arrayList = r4;
            it = it2;
            if (it.hasNext()) {
                aubq aubqVar = (aubq) it.next();
                awjh awjhVar = this.c;
                awmyVar.a = arrayList;
                awmyVar.b = it;
                awmyVar.c = arrayList;
                awmyVar.f = 1;
                objC = awjhVar.c(aubqVar, awmyVar);
                if (objC == fcylVar) {
                    return fcylVar;
                }
                r4 = arrayList;
                it2 = it;
                arrayList3 = arrayList;
                arrayList3.add(new awnk((awjl) objC));
                arrayList = r4;
                it = it2;
                if (it.hasNext()) {
                    return fcva.av(arrayList);
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v15, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r10v18, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v13, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r3v10, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r5v5, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r9v7, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0083, code lost:
    
        if (r10 != r1) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00d9 -> B:36:0x00dd). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(Set set, Map map, fcxy fcxyVar) throws Throwable {
        awmz awmzVar;
        ArrayList arrayList;
        Object objE;
        ArrayList arrayList2;
        Iterator it;
        ArrayList arrayList3;
        if (fcxyVar instanceof awmz) {
            awmzVar = (awmz) fcxyVar;
            int i = awmzVar.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                awmzVar.g = i - Integer.MIN_VALUE;
            } else {
                awmzVar = new awmz(this, fcxyVar);
            }
        }
        Object obj = awmzVar.e;
        fcyl fcylVar = fcyl.a;
        int i2 = awmzVar.g;
        if (i2 == 0) {
            fctl.b(obj);
            arrayList = new ArrayList(fcva.p(set, 10));
            Iterator it2 = set.iterator();
            while (it2.hasNext()) {
                arrayList.add(((awnk) it2.next()).a);
            }
            if (!this.g.a()) {
                awzf awzfVar = this.b;
                awmzVar.a = set;
                awmzVar.b = arrayList;
                awmzVar.g = 1;
                objE = awzfVar.e(awmzVar);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            while (r10.hasNext()) {
            }
            return new awnn(set, linkedHashMap);
        }
        if (i2 == 1) {
            Object obj2 = awmzVar.b;
            Object obj3 = awmzVar.a;
            fctl.b(obj);
            arrayList = obj2;
            set = obj3;
            objE = obj;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            axcm axcmVar = awmzVar.h;
            Object obj4 = awmzVar.d;
            Object obj5 = awmzVar.c;
            Object obj6 = awmzVar.b;
            Object obj7 = awmzVar.a;
            fctl.b(obj);
            ArrayList arrayList4 = obj5;
            ArrayList arrayList5 = obj6;
            Set set2 = obj7;
            Iterator it3 = obj4;
            awjl awjlVar = (awjl) obj;
            fcti fctiVar = awjlVar == null ? new fcti(axcmVar, awjlVar) : null;
            if (fctiVar != null) {
                arrayList4.add(fctiVar);
            }
            set = set2;
            arrayList2 = arrayList4;
            arrayList3 = arrayList5;
            it = it3;
            if (it.hasNext()) {
                axcm axcmVar2 = (axcm) it.next();
                awjh awjhVar = this.c;
                axcmVar2.getClass();
                awmzVar.a = set;
                awmzVar.b = arrayList3;
                awmzVar.c = arrayList2;
                awmzVar.d = it;
                awmzVar.h = axcmVar2;
                awmzVar.g = 2;
                Object objD = awjhVar.d(axcmVar2, awmzVar);
                if (objD != fcylVar) {
                    set2 = set;
                    axcmVar = axcmVar2;
                    obj = objD;
                    arrayList4 = arrayList2;
                    arrayList5 = arrayList3;
                    it3 = it;
                    awjl awjlVar2 = (awjl) obj;
                    if (awjlVar2 == null) {
                    }
                    if (fctiVar != null) {
                    }
                    set = set2;
                    arrayList2 = arrayList4;
                    arrayList3 = arrayList5;
                    it = it3;
                    if (it.hasNext()) {
                        map = fcwa.k(arrayList2);
                        arrayList = arrayList3;
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        for (Map.Entry entry : map.entrySet()) {
                            if (arrayList.contains(entry.getValue())) {
                                linkedHashMap2.put(entry.getKey(), entry.getValue());
                            }
                        }
                        return new awnn(set, linkedHashMap2);
                    }
                }
                return fcylVar;
            }
        }
        Iterable iterable = (Iterable) objE;
        ArrayList arrayList6 = new ArrayList(fcva.p(iterable, 10));
        Iterator it4 = iterable.iterator();
        while (it4.hasNext()) {
            arrayList6.add(((awxn) it4.next()).b());
        }
        ArrayList arrayList7 = new ArrayList();
        Iterator it5 = arrayList6.iterator();
        arrayList2 = arrayList7;
        it = it5;
        arrayList3 = arrayList;
        if (it.hasNext()) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v98, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0167 A[LOOP:2: B:40:0x0161->B:42:0x0167, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x021e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0228  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(awmp awmpVar, audc audcVar, Map map, fcxy fcxyVar) throws Throwable {
        awna awnaVar;
        awmv awmvVar;
        Object objC;
        awmp awmpVar2;
        Map map2;
        Map map3;
        Set set;
        audc audcVar2;
        awmv awmvVar2;
        awmp awmpVar3;
        awmv awmvVar3;
        audc audcVar3;
        awmp awmpVar4;
        Iterator<T> it;
        Iterator<T> it2;
        Iterator it3;
        aubq aubqVar;
        String str;
        awml awmlVar;
        aufb aufbVar;
        boolean z;
        String str2;
        String str3;
        aufb aufbVar2;
        Instant instantD;
        Uri uri;
        Uri uri2;
        Uri uri3;
        Uri uri4;
        auid auidVar;
        auid auidVar2;
        evqs evqsVar;
        aucv aucvVar;
        aucu aucuVarB;
        audc audcVar4 = audcVar;
        if (fcxyVar instanceof awna) {
            awnaVar = (awna) fcxyVar;
            int i = awnaVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                awnaVar.e = i - Integer.MIN_VALUE;
            } else {
                awnaVar = new awna(this, fcxyVar);
            }
        }
        Object objD = awnaVar.c;
        Object obj = fcyl.a;
        int i2 = awnaVar.e;
        if (i2 == 0) {
            fctl.b(objD);
            awmvVar = awmpVar.d;
            List list = audcVar4.h;
            list.getClass();
            awnaVar.f = awmpVar;
            awnaVar.g = audcVar4;
            awnaVar.a = map;
            awnaVar.h = (awmt) awmvVar;
            awnaVar.e = 1;
            objC = c(list, awnaVar);
            if (objC != obj) {
                awmpVar2 = awmpVar;
                map2 = map;
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                Object obj2 = awnaVar.b;
                awmvVar2 = awnaVar.h;
                map3 = (Map) awnaVar.a;
                audcVar2 = awnaVar.g;
                awmpVar3 = awnaVar.f;
                fctl.b(objD);
                set = obj2;
                Set setG = fcwm.g(fcwm.e(awmpVar3.c.b, set), (Set) objD);
                awnaVar.f = awmpVar3;
                awnaVar.g = audcVar2;
                awnaVar.a = awmvVar2;
                awnaVar.h = null;
                awnaVar.b = null;
                awnaVar.e = 3;
                objD = d(setG, map3, awnaVar);
                if (objD != obj) {
                    awmvVar3 = awmvVar2;
                    audcVar3 = audcVar2;
                    awmpVar4 = awmpVar3;
                    awnn awnnVar = (awnn) objD;
                    awmt awmtVar = (awmt) awmvVar3;
                    ekgb ekgbVarC = awmtVar.g.c();
                    ekgbVarC.getClass();
                    Set setAv = fcva.av(ekgbVarC);
                    evsz evszVar = new evsz(audcVar3.i, audc.a);
                    ArrayList arrayList = new ArrayList();
                    it = evszVar.iterator();
                    while (it.hasNext()) {
                    }
                    Set setG2 = fcwm.g(setAv, fcva.av(arrayList));
                    evsz evszVar2 = new evsz(audcVar3.j, audc.b);
                    ArrayList arrayList2 = new ArrayList();
                    it2 = evszVar2.iterator();
                    while (it2.hasNext()) {
                    }
                    Set setE = fcwm.e(setG2, fcva.av(arrayList2));
                    cifz cifzVar = new cifz(0L);
                    it3 = setE.iterator();
                    while (it3.hasNext()) {
                    }
                    cigb cigbVarA = cifzVar.a();
                    aubqVar = audcVar3.q;
                    if (aubqVar == null) {
                    }
                    str = aubqVar.d;
                    str.getClass();
                    if (str.length() <= 0) {
                    }
                    awml awmlVar2 = awmlVar;
                    aufbVar = audcVar3.r;
                    if (aufbVar == null) {
                    }
                    z = false;
                    if ((aufbVar.b & 2) != 0) {
                    }
                    if (!z) {
                    }
                    str3 = str2;
                    aufbVar2 = audcVar3.r;
                    if (aufbVar2 == null) {
                    }
                    if (!audcVar3.k) {
                    }
                    if (aufbVar2 == null) {
                    }
                    Instant instant = instantD;
                    if (audcVar3.m) {
                    }
                    if (!this.f.a()) {
                    }
                    auidVar = audcVar3.u;
                    if (auidVar == null) {
                    }
                    if (1 == (auidVar.b & 1)) {
                    }
                    if (auidVar2 == null) {
                    }
                    evqs evqsVar2 = evqsVar;
                    aucvVar = audcVar3.s;
                    if (aucvVar == null) {
                    }
                    aucuVarB = aucu.b(aucvVar.c);
                    if (aucuVarB == null) {
                    }
                    return awmp.c(awmpVar4, awnnVar, awmt.a(awmtVar, awmlVar2, aucuVarB == aucu.CAUSE_GROUP_NOT_FOUND ? awmu.e : f(awnnVar), str3, uri2, evqsVar2, cigbVarA, null, instant, uri4, 64), 3);
                }
                return obj;
            }
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            awmvVar3 = (awmt) awnaVar.a;
            audcVar3 = awnaVar.g;
            awmpVar4 = awnaVar.f;
            fctl.b(objD);
            awnn awnnVar2 = (awnn) objD;
            awmt awmtVar2 = (awmt) awmvVar3;
            ekgb ekgbVarC2 = awmtVar2.g.c();
            ekgbVarC2.getClass();
            Set setAv2 = fcva.av(ekgbVarC2);
            evsz evszVar3 = new evsz(audcVar3.i, audc.a);
            ArrayList arrayList3 = new ArrayList();
            it = evszVar3.iterator();
            while (it.hasNext()) {
                ciga cigaVar = (ciga) this.d.fM((aucp) it.next());
                if (cigaVar != null) {
                    arrayList3.add(cigaVar);
                }
            }
            Set setG22 = fcwm.g(setAv2, fcva.av(arrayList3));
            evsz evszVar22 = new evsz(audcVar3.j, audc.b);
            ArrayList arrayList22 = new ArrayList();
            it2 = evszVar22.iterator();
            while (it2.hasNext()) {
                ciga cigaVar2 = (ciga) this.d.fM((aucp) it2.next());
                if (cigaVar2 != null) {
                    arrayList22.add(cigaVar2);
                }
            }
            Set setE2 = fcwm.e(setG22, fcva.av(arrayList22));
            cifz cifzVar2 = new cifz(0L);
            it3 = setE2.iterator();
            while (it3.hasNext()) {
                cifzVar2.c((ciga) it3.next());
            }
            cigb cigbVarA2 = cifzVar2.a();
            aubqVar = audcVar3.q;
            if (aubqVar == null) {
                aubqVar = aubq.a;
            }
            str = aubqVar.d;
            str.getClass();
            if (str.length() <= 0) {
                aubq aubqVar2 = audcVar3.q;
                if (aubqVar2 == null) {
                    aubqVar2 = aubq.a;
                }
                String str4 = aubqVar2.d;
                str4.getClass();
                awmlVar = new awml(str4);
            } else {
                awmlVar = awmtVar2.b;
            }
            awml awmlVar22 = awmlVar;
            aufbVar = audcVar3.r;
            if (aufbVar == null) {
                aufbVar = aufb.a;
            }
            z = false;
            if ((aufbVar.b & 2) != 0) {
                aufb aufbVar3 = audcVar3.r;
                if (aufbVar3 == null) {
                    aufbVar3 = aufb.a;
                }
                evvp evvpVar = aufbVar3.d;
                if (evvpVar == null) {
                    evvpVar = evvp.a;
                }
                evvpVar.getClass();
                if (evxd.d(evvpVar).compareTo(awmtVar2.i) < 0) {
                    z = true;
                }
            }
            if (!z) {
                ekrw ekrwVarJ = a.j();
                ekrwVarJ.X(eksq.a, "BugleCME");
                ekrd ekrdVar = (ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/core/group/GroupEventConverter", "updateGroup$third_party_java_src_android_app_bugle_shared_java_com_google_android_apps_messaging_shared_core_group_group_event_converter_AUTO_DEPS_ORIGINAL", 127, "GroupEventConverter.kt");
                Instant instant2 = awmtVar2.i;
                aufb aufbVar4 = audcVar3.r;
                if (aufbVar4 == null) {
                    aufbVar4 = aufb.a;
                }
                evvp evvpVar2 = aufbVar4.d;
                if (evvpVar2 == null) {
                    evvpVar2 = evvp.a;
                }
                evvpVar2.getClass();
                ekrdVar.D("Ignoring stale name change, lastTimestamp=%s currentTimestamp=%s", instant2, evxd.d(evvpVar2));
                str2 = awmtVar2.d;
            } else {
                if (audcVar3.k) {
                    str3 = null;
                    aufbVar2 = audcVar3.r;
                    if (aufbVar2 == null) {
                        aufbVar2 = aufb.a;
                    }
                    if ((!audcVar3.k && (audcVar3.d & 16) == 0) || z || (aufbVar2.b & 2) == 0) {
                    }
                    if (aufbVar2 == null) {
                        instantD = awmtVar2.i;
                    } else {
                        evvp evvpVar3 = aufbVar2.d;
                        if (evvpVar3 == null) {
                            evvpVar3 = evvp.a;
                        }
                        if (evvpVar3 != null) {
                            instantD = evxd.d(evvpVar3);
                        }
                    }
                    Instant instant3 = instantD;
                    if (audcVar3.m) {
                        uri2 = null;
                    } else {
                        if ((audcVar3.d & 64) != 0) {
                            String str5 = audcVar3.n;
                            if (str5.length() == 0) {
                                str5 = null;
                            }
                            if (str5 != null) {
                                uri = Uri.parse(str5);
                            }
                            uri2 = null;
                        } else {
                            uri = awmtVar2.e;
                        }
                        uri2 = uri;
                    }
                    if (!this.f.a() && !audcVar3.o) {
                        if ((audcVar3.d & 256) == 0) {
                            String str6 = audcVar3.p;
                            if (str6.length() == 0) {
                                str6 = null;
                            }
                            if (str6 != null) {
                                uri3 = Uri.parse(str6);
                            }
                            uri4 = null;
                        } else {
                            uri3 = awmtVar2.j;
                        }
                        uri4 = uri3;
                    } else {
                        uri4 = null;
                    }
                    auidVar = audcVar3.u;
                    if (auidVar == null) {
                        auidVar = auid.a;
                    }
                    auidVar2 = 1 == (auidVar.b & 1) ? auidVar : null;
                    if (auidVar2 == null || (evqsVar = auidVar2.c) == null) {
                        evqsVar = awmtVar2.f;
                    }
                    evqs evqsVar22 = evqsVar;
                    aucvVar = audcVar3.s;
                    if (aucvVar == null) {
                        aucvVar = aucv.a;
                    }
                    aucuVarB = aucu.b(aucvVar.c);
                    if (aucuVarB == null) {
                        aucuVarB = aucu.CAUSE_UNSPECIFIED;
                    }
                    return awmp.c(awmpVar4, awnnVar2, awmt.a(awmtVar2, awmlVar22, aucuVarB == aucu.CAUSE_GROUP_NOT_FOUND ? awmu.e : f(awnnVar2), str3, uri2, evqsVar22, cigbVarA2, null, instant3, uri4, 64), 3);
                }
                str2 = (audcVar3.d & 16) != 0 ? audcVar3.l : awmtVar2.d;
            }
            str3 = str2;
            aufbVar2 = audcVar3.r;
            if (aufbVar2 == null) {
            }
            aufbVar2 = !audcVar3.k ? null : null;
            if (aufbVar2 == null) {
            }
            Instant instant32 = instantD;
            if (audcVar3.m) {
            }
            if (!this.f.a()) {
                if ((audcVar3.d & 256) == 0) {
                }
                uri4 = uri3;
            }
            auidVar = audcVar3.u;
            if (auidVar == null) {
            }
            if (1 == (auidVar.b & 1)) {
            }
            if (auidVar2 == null) {
                evqsVar = awmtVar2.f;
            }
            evqs evqsVar222 = evqsVar;
            aucvVar = audcVar3.s;
            if (aucvVar == null) {
            }
            aucuVarB = aucu.b(aucvVar.c);
            if (aucuVarB == null) {
            }
            return awmp.c(awmpVar4, awnnVar2, awmt.a(awmtVar2, awmlVar22, aucuVarB == aucu.CAUSE_GROUP_NOT_FOUND ? awmu.e : f(awnnVar2), str3, uri2, evqsVar222, cigbVarA2, null, instant32, uri4, 64), 3);
        }
        awmt awmtVar3 = awnaVar.h;
        Map map4 = (Map) awnaVar.a;
        audc audcVar5 = awnaVar.g;
        awmpVar2 = awnaVar.f;
        fctl.b(objD);
        awmvVar = awmtVar3;
        map2 = map4;
        audcVar4 = audcVar5;
        objC = objD;
        Set set2 = (Set) objC;
        List list2 = audcVar4.g;
        list2.getClass();
        awnaVar.f = awmpVar2;
        awnaVar.g = audcVar4;
        awnaVar.a = map2;
        awnaVar.h = (awmt) awmvVar;
        awnaVar.b = set2;
        awnaVar.e = 2;
        Object objC2 = c(list2, awnaVar);
        if (objC2 != obj) {
            map3 = map2;
            set = set2;
            awmp awmpVar5 = awmpVar2;
            audcVar2 = audcVar4;
            awmvVar2 = awmvVar;
            objD = objC2;
            awmpVar3 = awmpVar5;
            Set setG3 = fcwm.g(fcwm.e(awmpVar3.c.b, set), (Set) objD);
            awnaVar.f = awmpVar3;
            awnaVar.g = audcVar2;
            awnaVar.a = awmvVar2;
            awnaVar.h = null;
            awnaVar.b = null;
            awnaVar.e = 3;
            objD = d(setG3, map3, awnaVar);
            if (objD != obj) {
            }
        }
        return obj;
    }
}
