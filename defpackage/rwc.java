package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.xml.sax.SAXException;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class rwc {
    private final rvx a;
    private boolean b = false;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public rwc(rvx rvxVar) {
        this.a = rvxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static List b(rvw rvwVar) throws SAXException {
        ArrayList arrayList = new ArrayList();
        while (!rvwVar.o()) {
            try {
                arrayList.add((rvx) Enum.valueOf(rvx.class, rvwVar.k(',')));
                if (!rvwVar.q()) {
                    break;
                }
            } catch (IllegalArgumentException unused) {
                throw new SAXException("Invalid @media type list");
            }
        }
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean c(List list, rvx rvxVar) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            rvx rvxVar2 = (rvx) it.next();
            if (rvxVar2 == rvx.all || rvxVar2 == rvxVar) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean d(rwa rwaVar, int i, List list, int i2, rxq rxqVar) {
        rwb rwbVarB = rwaVar.b(i);
        if (!e(rwbVarB, list, i2, rxqVar)) {
            return false;
        }
        int i3 = rwbVarB.d;
        if (i3 != 1) {
            if (i3 == 2) {
                return g(rwaVar, i - 1, list, i2);
            }
            int iF = f(list, i2, rxqVar);
            if (iF <= 0) {
                return false;
            }
            return d(rwaVar, i - 1, list, i2, (rxq) rxqVar.u.n().get(iF - 1));
        }
        if (i == 0) {
            return true;
        }
        while (i2 >= 0) {
            if (g(rwaVar, i - 1, list, i2)) {
                return true;
            }
            i2--;
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean e(rwb rwbVar, List list, int i, rxq rxqVar) {
        List list2;
        String str = rwbVar.a;
        if (str != null) {
            if (str.equalsIgnoreCase("G")) {
                if (!(rxqVar instanceof rwr)) {
                    return false;
                }
            } else if (!str.equals(rxqVar.getClass().getSimpleName().toLowerCase(Locale.US))) {
                return false;
            }
        }
        List<rvv> list3 = rwbVar.b;
        if (list3 != null) {
            for (rvv rvvVar : list3) {
                String str2 = rvvVar.a;
                if (str2 == "id") {
                    if (!rvvVar.b.equals(rxqVar.o)) {
                        return false;
                    }
                } else if (str2 != "class" || (list2 = rxqVar.s) == null || !list2.contains(rvvVar.b)) {
                    return false;
                }
            }
        }
        List list4 = rwbVar.c;
        if (list4 == null) {
            return true;
        }
        Iterator it = list4.iterator();
        while (it.hasNext()) {
            if (!((String) it.next()).equals("first-child") || f(list, i, rxqVar) != 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int f(List list, int i, rxq rxqVar) {
        if (i < 0) {
            return -1;
        }
        Object obj = list.get(i);
        rxo rxoVar = rxqVar.u;
        if (obj != rxoVar) {
            return -1;
        }
        Iterator it = rxoVar.n().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (((rxs) it.next()) == rxqVar) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean g(rwa rwaVar, int i, List list, int i2) {
        rwb rwbVarB = rwaVar.b(i);
        rxq rxqVar = (rxq) list.get(i2);
        if (!e(rwbVarB, list, i2, rxqVar)) {
            return false;
        }
        int i3 = rwbVarB.d;
        if (i3 != 1) {
            if (i3 == 2) {
                return g(rwaVar, i - 1, list, i2 - 1);
            }
            int iF = f(list, i2, rxqVar);
            if (iF <= 0) {
                return false;
            }
            return d(rwaVar, i - 1, list, i2, (rxq) rxqVar.u.n().get(iF - 1));
        }
        if (i == 0) {
            return true;
        }
        while (i2 > 0) {
            i2--;
            if (g(rwaVar, i - 1, list, i2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:263:0x024f */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:270:0x012d */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:271:? */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:75:0x013b */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x024f, code lost:
    
        if (r7 == 0) goto L258;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0253, code lost:
    
        if (r11.a != null) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0255, code lost:
    
        r11.a = new java.util.ArrayList();
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x025c, code lost:
    
        r11.a.add(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0265, code lost:
    
        if (r19.q() == false) goto L262;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0267, code lost:
    
        r3.add(r11);
        r11 = new defpackage.rwa();
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x026f, code lost:
    
        r7 = r16;
        r8 = 0;
        r10 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0277, code lost:
    
        r19.b = r12;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:187:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0375 A[EDGE_INSN: B:235:0x0375->B:213:0x0375 BREAK  A[LOOP:1: B:161:0x029b->B:244:?, LOOP_LABEL: LOOP:0: B:3:0x0009->B:238:0x0009], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:263:0x024f A[EDGE_INSN: B:263:0x024f->B:142:0x024f BREAK  A[LOOP:6: B:71:0x012d->B:268:0x012d], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:274:0x00a6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:275:0x00a3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0133  */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v15, types: [rwb] */
    /* JADX WARN: Type inference failed for: r7v16, types: [rwb] */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18, types: [rwb] */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v40 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rvz a(rvw rvwVar) throws SAXException {
        ArrayList arrayList;
        int i;
        int i2;
        ?? rwbVar;
        String str;
        String strI;
        String strSubstring;
        rvz rvzVar = new rvz();
        loop0: while (!rvwVar.o()) {
            if (!rvwVar.n("<!--") && !rvwVar.n("-->")) {
                int i3 = 1;
                int i4 = 0;
                if (!rvwVar.m('@')) {
                    String str2 = null;
                    if (rvwVar.o()) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList(1);
                        rwa rwaVar = new rwa();
                        while (!rvwVar.o() && !rvwVar.o()) {
                            int i5 = rvwVar.b;
                            int i6 = 2;
                            if (!rwaVar.d()) {
                                if (rvwVar.m('>')) {
                                    rvwVar.l();
                                    i = i3;
                                    i2 = 2;
                                } else if (rvwVar.m('+')) {
                                    rvwVar.l();
                                    i = i3;
                                    i2 = 3;
                                }
                                if (rvwVar.m('*')) {
                                    String strA = rvwVar.a();
                                    if (strA != null) {
                                        rwb rwbVar2 = new rwb(i2, strA);
                                        rwaVar.b++;
                                        rwbVar = rwbVar2;
                                    } else {
                                        rwbVar = str2;
                                    }
                                } else {
                                    rwbVar = new rwb(i2, str2);
                                }
                                while (true) {
                                    if (rvwVar.o()) {
                                        break;
                                    }
                                    if (rvwVar.m('.')) {
                                        if (rwbVar == 0) {
                                            rwbVar = new rwb(i2, str2);
                                        }
                                        String strA2 = rvwVar.a();
                                        if (strA2 == null) {
                                            throw new SAXException("Invalid \".class\" selector in <style> element");
                                        }
                                        rwbVar.a("class", i6, strA2);
                                        rwaVar.c();
                                    } else {
                                        rwb rwbVar3 = rwbVar;
                                        rwbVar = rwbVar;
                                        if (rvwVar.m('#')) {
                                            if (rwbVar == 0) {
                                                rwbVar3 = new rwb(i2, str2);
                                            }
                                            String strA3 = rvwVar.a();
                                            if (strA3 == null) {
                                                throw new SAXException("Invalid \"#id\" selector in <style> element");
                                            }
                                            rwbVar3.a("id", i6, strA3);
                                            rwaVar.b += 10000;
                                            rwbVar = rwbVar3;
                                        }
                                        if (rwbVar == 0) {
                                            break;
                                        }
                                        if (rvwVar.m('[')) {
                                            rvwVar.l();
                                            String strA4 = rvwVar.a();
                                            if (strA4 == null) {
                                                throw new SAXException("Invalid attribute selector in <style> element");
                                            }
                                            rvwVar.l();
                                            int i7 = rvwVar.m('=') ? i6 : rvwVar.n("~=") ? 3 : rvwVar.n("|=") ? 4 : 0;
                                            if (i7 != 0) {
                                                rvwVar.l();
                                                if (rvwVar.o()) {
                                                    strI = null;
                                                } else {
                                                    strI = rvwVar.i();
                                                    if (strI == null) {
                                                        strI = rvwVar.a();
                                                    }
                                                }
                                                if (strI == null) {
                                                    throw new SAXException("Invalid attribute selector in <style> element");
                                                }
                                                rvwVar.l();
                                                str = strI;
                                            } else {
                                                i7 = 0;
                                                str = null;
                                            }
                                            if (!rvwVar.m(']')) {
                                                throw new SAXException("Invalid attribute selector in <style> element");
                                            }
                                            if (i7 == 0) {
                                                i7 = i;
                                            }
                                            rwbVar.a(strA4, i7, str);
                                            rwaVar.c();
                                            str2 = null;
                                            i6 = 2;
                                        } else if (rvwVar.m(':')) {
                                            int i8 = rvwVar.b;
                                            if (rvwVar.a() != null) {
                                                if (rvwVar.m('(')) {
                                                    rvwVar.l();
                                                    if (rvwVar.a() != null) {
                                                        rvwVar.l();
                                                        if (!rvwVar.m(')')) {
                                                            rvwVar.b = i8 - 1;
                                                        }
                                                    }
                                                }
                                                String strSubstring2 = rvwVar.a.substring(i8, rvwVar.b);
                                                if (rwbVar.c == null) {
                                                    rwbVar.c = new ArrayList();
                                                }
                                                rwbVar.c.add(strSubstring2);
                                                rwaVar.c();
                                            }
                                        }
                                    }
                                }
                            }
                            i = i3;
                            i2 = i4;
                            if (rvwVar.m('*')) {
                            }
                            while (true) {
                                if (rvwVar.o()) {
                                }
                            }
                        }
                        if (!rwaVar.d()) {
                            arrayList.add(rwaVar);
                        }
                    }
                    if (arrayList == null || arrayList.isEmpty()) {
                        break;
                    }
                    if (!rvwVar.m('{')) {
                        throw new SAXException("Malformed rule block in <style> element: missing '{'");
                    }
                    rvwVar.l();
                    rxj rxjVar = new rxj();
                    do {
                        String strA5 = rvwVar.a();
                        rvwVar.l();
                        if (!rvwVar.m(':')) {
                            break loop0;
                        }
                        rvwVar.l();
                        if (!rvwVar.o()) {
                            int i9 = rvwVar.b;
                            String str3 = rvwVar.a;
                            int iCharAt = str3.charAt(i9);
                            int i10 = i9;
                            while (iCharAt != -1 && iCharAt != 59 && iCharAt != 125 && iCharAt != 33 && iCharAt != 10 && iCharAt != 13) {
                                if (!rvw.s(iCharAt)) {
                                    i10 = rvwVar.b + 1;
                                }
                                iCharAt = rvwVar.e();
                            }
                            if (rvwVar.b > i9) {
                                strSubstring = str3.substring(i9, i10);
                                if (strSubstring != null) {
                                    break loop0;
                                }
                                rvwVar.l();
                                if (rvwVar.m('!')) {
                                    rvwVar.l();
                                    if (!rvwVar.n("important")) {
                                        throw new SAXException("Malformed rule set in <style> element: found unexpected '!'");
                                    }
                                    rvwVar.l();
                                }
                                rvwVar.m(';');
                                rze.c(rxjVar, strA5, strSubstring);
                                rvwVar.l();
                                if (rvwVar.m('}')) {
                                    rvwVar.l();
                                    Iterator it = arrayList.iterator();
                                    while (it.hasNext()) {
                                        rvy rvyVar = new rvy((rwa) it.next(), rxjVar);
                                        if (rvzVar.a == null) {
                                            rvzVar.a = new ArrayList();
                                        }
                                        int i11 = 0;
                                        while (true) {
                                            if (i11 >= rvzVar.a.size()) {
                                                rvzVar.a.add(rvyVar);
                                                break;
                                            }
                                            if (((rvy) rvzVar.a.get(i11)).a.b > rvyVar.a.b) {
                                                rvzVar.a.add(i11, rvyVar);
                                                break;
                                            }
                                            i11++;
                                        }
                                    }
                                }
                            } else {
                                rvwVar.b = i9;
                            }
                        }
                        strSubstring = null;
                        if (strSubstring != null) {
                        }
                    } while (!rvwVar.o());
                    throw new SAXException("Malformed rule set in <style> element");
                }
                String strA6 = rvwVar.a();
                rvwVar.l();
                if (strA6 == null) {
                    throw new SAXException("Invalid '@' rule in <style> element");
                }
                if (this.b || !strA6.equals("media")) {
                    Log.w("AndroidSVG CSSParser", String.format("Ignoring @%s rule", strA6));
                    while (!rvwVar.o()) {
                        int iIntValue = rvwVar.h().intValue();
                        if (iIntValue == 59) {
                            if (i4 == 0) {
                                break;
                            }
                            iIntValue = 59;
                            if (iIntValue == 123) {
                            }
                        } else if (iIntValue == 123) {
                            if (iIntValue == 125 && i4 > 0 && i4 - 1 == 0) {
                                break;
                            }
                        } else {
                            i4++;
                        }
                    }
                } else {
                    List listB = b(rvwVar);
                    if (!rvwVar.m('{')) {
                        throw new SAXException("Invalid @media rule: missing rule set");
                    }
                    rvwVar.l();
                    if (c(listB, this.a)) {
                        this.b = true;
                        rvzVar.a(a(rvwVar));
                        this.b = false;
                    } else {
                        a(rvwVar);
                    }
                    if (!rvwVar.m('}')) {
                        throw new SAXException("Invalid @media rule: expected '}' at end of rule set");
                    }
                }
                rvwVar.l();
            }
        }
        return rvzVar;
    }
}
