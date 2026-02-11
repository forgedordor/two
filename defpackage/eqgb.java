package defpackage;

import j$.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Vector;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eqgb implements eqfk {
    public static final eqcn a;
    private final eqhs b;
    private final eqei c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        eqcg eqcgVar = new eqcg();
        eqcgVar.f("tachygram");
        eqcgVar.e("multipart");
        a = eqcgVar.g();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eqgb(eqhs eqhsVar, eqei eqeiVar) {
        eqeiVar.getClass();
        this.b = eqhsVar;
        this.c = eqeiVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eqfk
    public final Iterable a() {
        return fcva.b(ezji.TACHYGRAM_MESSAGE);
    }

    /* JADX DEBUG: Class process forced to load method for inline: exzc.a(exzn):exzo */
    /* JADX DEBUG: Class process forced to load method for inline: exzv.a(exzp):exzr */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:26:0x001f */
    /* JADX DEBUG: Multi-variable search result rejected for r7v0, resolved type: ezjj */
    /* JADX DEBUG: Multi-variable search result rejected for r7v1, resolved type: ezjj */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r7v9, types: [fctx, java.lang.Object] */
    @Override // defpackage.eqfk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ezjj ezjjVar, fcxy fcxyVar) throws Throwable {
        eqfz eqfzVar;
        if (fcxyVar instanceof eqfz) {
            eqfzVar = (eqfz) fcxyVar;
            int i = eqfzVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                eqfzVar.c = i - Integer.MIN_VALUE;
            } else {
                eqfzVar = new eqfz(this, fcxyVar);
            }
        }
        Object obj = eqfzVar.a;
        Object obj2 = fcyl.a;
        int i2 = eqfzVar.c;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                eqei eqeiVar = this.c;
                exzn exznVar = (exzn) exzo.a.createBuilder();
                exznVar.getClass();
                exzp exzpVar = (exzp) exzr.a.createBuilder();
                exzpVar.getClass();
                exzv.f(7, exzpVar);
                String str = ezjjVar.c;
                str.getClass();
                exzv.c(str, exzpVar);
                exzc.d(exzv.a(exzpVar), exznVar);
                eqeiVar.a(exzc.a(exznVar));
                eqfzVar.d = ezjjVar;
                eqfzVar.c = 1;
                if (c(ezjjVar, eqfzVar) == obj2) {
                    return obj2;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ezjj ezjjVar2 = eqfzVar.d;
                fctl.b(obj);
            }
            ezjjVar = fctx.a;
            return ezjjVar;
        } catch (eqcx e) {
            eqei eqeiVar2 = this.c;
            exzn exznVar2 = (exzn) exzo.a.createBuilder();
            exznVar2.getClass();
            exzp exzpVar2 = (exzp) exzr.a.createBuilder();
            exzpVar2.getClass();
            String str2 = ezjjVar.c;
            str2.getClass();
            exzv.c(str2, exzpVar2);
            exzv.f(6, exzpVar2);
            exzv.e(eqcw.a(e.a), exzpVar2);
            exzc.d(exzv.a(exzpVar2), exznVar2);
            eqeiVar2.a(exzc.a(exznVar2));
            throw e;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:119:0x0028 */
    /* JADX DEBUG: Type inference failed for r6v7. Raw type applied. Possible types: java.util.Iterator<E>, java.util.Iterator */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v1, types: [evsn] */
    /* JADX WARN: Type inference failed for: r3v11, types: [evsn] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(ezjj ezjjVar, fcxy fcxyVar) throws Throwable {
        eqga eqgaVar;
        String string;
        fcyl fcylVar;
        Iterator it;
        Map linkedHashMap;
        String str;
        ?? r3 = "Error parsing content type.";
        if (fcxyVar instanceof eqga) {
            eqgaVar = (eqga) fcxyVar;
            int i = eqgaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                eqgaVar.c = i - Integer.MIN_VALUE;
            } else {
                eqgaVar = new eqga(this, fcxyVar);
            }
        }
        Object obj = eqgaVar.a;
        fcyl fcylVar2 = fcyl.a;
        int i2 = eqgaVar.c;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                int i3 = ezjjVar.d;
                ezji ezjiVarB = ezji.b(i3);
                if (ezjiVarB == null) {
                    ezjiVarB = ezji.UNRECOGNIZED;
                }
                if (ezjiVarB != ezji.TACHYGRAM_MESSAGE) {
                    ezji ezjiVarB2 = ezji.b(i3);
                    if (ezjiVarB2 == null) {
                        ezjiVarB2 = ezji.UNRECOGNIZED;
                    }
                    ezjiVarB2.getClass();
                    throw new eqht("Expected TACHYGRAM_MESSAGE, but received: {unexpectedType.name}");
                }
                try {
                    evqs evqsVar = ezjjVar.e;
                    evrr evrrVar = evrr.a;
                    evuq evuqVar = evuq.a;
                    ezui ezuiVar = (ezui) evsn.parseFrom(ezui.a, evqsVar, evrr.a);
                    ezuiVar.getClass();
                    evtg<ezuf> evtgVar = ezuiVar.c;
                    evtgVar.getClass();
                    String str2 = ezjjVar.c;
                    str2.getClass();
                    if (str2.length() > 0) {
                        ezol ezolVar = ezjjVar.g;
                        if (ezolVar == null) {
                            ezolVar = ezol.a;
                        }
                        String str3 = ezolVar.c;
                        str3.getClass();
                        if (str3.length() > 0) {
                            ezol ezolVar2 = ezjjVar.i;
                            if (ezolVar2 == null) {
                                ezolVar2 = ezol.a;
                            }
                            String str4 = ezolVar2.c;
                            str4.getClass();
                            if (str4.length() > 0) {
                                eqen eqenVarA = eqeo.a();
                                String str5 = ezjjVar.c;
                                str5.getClass();
                                eqenVarA.d(str5);
                                ezol ezolVar3 = ezjjVar.g;
                                if (ezolVar3 == null) {
                                    ezolVar3 = ezol.a;
                                }
                                ezolVar3.getClass();
                                eqenVarA.g(ezolVar3);
                                ezol ezolVar4 = ezjjVar.i;
                                if (ezolVar4 == null) {
                                    ezolVar4 = ezol.a;
                                }
                                ezolVar4.getClass();
                                eqenVarA.f(ezolVar4);
                                ArrayList arrayList = new ArrayList(fcva.p(evtgVar, 10));
                                for (ezuf ezufVar : evtgVar) {
                                    String str6 = ezufVar.b;
                                    str6.getClass();
                                    String str7 = ezufVar.c;
                                    str7.getClass();
                                    String str8 = ezufVar.d;
                                    str8.getClass();
                                    arrayList.add(new eqem(str6, str7, str8));
                                }
                                eqenVarA.i(arrayList);
                                if ((ezjjVar.b & 4) != 0) {
                                    ezol ezolVar5 = ezjjVar.j;
                                    if (ezolVar5 == null) {
                                        ezolVar5 = ezol.a;
                                    }
                                    ezolVar5.getClass();
                                    eqenVarA.c(ezolVar5);
                                }
                                eqeq eqeqVarB = eqenVarA.b();
                                Instant instantB = eonw.b(ezjjVar.f);
                                instantB.getClass();
                                evtg evtgVar2 = ezuiVar.b;
                                evtgVar2.getClass();
                                ArrayList arrayList2 = new ArrayList(fcva.p(evtgVar2, 10));
                                Iterator it2 = evtgVar2.iterator();
                                while (it2.hasNext()) {
                                    ezuh ezuhVar = (ezuh) it2.next();
                                    ezuhVar.getClass();
                                    String str9 = ezuhVar.b;
                                    str9.getClass();
                                    try {
                                        ebpt ebptVarA = ebpy.a(a.a(str9, "Content-Type: ", "\n"));
                                        if (ebptVarA == null) {
                                            throw new eqez(str9, "Could not create a parser for this content type.");
                                        }
                                        ebnv ebnvVar = (ebnv) ebptVarA.b();
                                        String strE = ebnvVar.e();
                                        String strB = ebnvVar.b();
                                        if (strE == null || strB == null) {
                                            throw new eqez(str9, "Error parsing content type.");
                                        }
                                        ebmk ebmkVar = ebnvVar.e;
                                        if (ebmkVar != null) {
                                            Vector vector = new Vector();
                                            fcylVar = fcylVar2;
                                            it = it2;
                                            int i4 = 0;
                                            while (true) {
                                                Vector vector2 = ebmkVar.a;
                                                ebmk ebmkVar2 = ebmkVar;
                                                if (i4 >= vector2.size()) {
                                                    break;
                                                }
                                                ebmj ebmjVar = (ebmj) vector2.elementAt(i4);
                                                if (ebmjVar != null && (str = ebmjVar.d) != null) {
                                                    vector.addElement(str);
                                                }
                                                i4++;
                                                ebmkVar = ebmkVar2;
                                            }
                                            linkedHashMap = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(vector, 10)), 16));
                                            for (Object obj2 : vector) {
                                                String strI = ebnvVar.i((String) obj2);
                                                if (strI == null) {
                                                    strI = "";
                                                }
                                                linkedHashMap.put(obj2, strI);
                                            }
                                        } else {
                                            fcylVar = fcylVar2;
                                            it = it2;
                                            linkedHashMap = fcvp.a;
                                        }
                                        eqcg eqcgVar = new eqcg();
                                        eqcgVar.f(strE);
                                        eqcgVar.e(strB);
                                        eqcgVar.h(linkedHashMap);
                                        eqcn eqcnVarG = eqcgVar.g();
                                        eqci eqciVar = new eqci();
                                        eqciVar.c(eqcnVarG);
                                        evqs evqsVar2 = ezuhVar.c;
                                        evqsVar2.getClass();
                                        eqciVar.b(evqsVar2);
                                        arrayList2.add(eqciVar.a());
                                        it2 = it;
                                        fcylVar2 = fcylVar;
                                    } catch (ebml e) {
                                        throw new eqez(str9, "Error parsing content type.", e);
                                    }
                                }
                                fcyl fcylVar3 = fcylVar2;
                                exzp exzpVar = (exzp) exzr.a.createBuilder();
                                exzpVar.getClass();
                                exzv.c(eqeqVarB.a, exzpVar);
                                evtg evtgVar3 = ezuiVar.b;
                                evtgVar3.getClass();
                                ezuh ezuhVar2 = (ezuh) fcva.Y(evtgVar3);
                                if (ezuhVar2 == null || (string = ezuhVar2.b) == null) {
                                    string = a.toString();
                                }
                                exzv.b(string, exzpVar);
                                Iterator it3 = arrayList2.iterator();
                                int iD = 0;
                                while (it3.hasNext()) {
                                    iD += ((eqdb) it3.next()).b().d();
                                }
                                exzv.d(iD, exzpVar);
                                exzr exzrVarA = exzv.a(exzpVar);
                                eqhs eqhsVar = this.b;
                                eqgaVar.d = exzrVarA;
                                eqgaVar.c = 1;
                                r3 = exzrVarA;
                                if (eqhsVar.a(arrayList2, eqeqVarB, instantB, eqgaVar) == fcylVar3) {
                                    return fcylVar3;
                                }
                            }
                        }
                    }
                    throw new eqfn();
                } catch (evtj e2) {
                    throw new eqcx("Error parsing TachygramMessage proto from InboxMessage's message field.", e2);
                }
            }
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            exzr exzrVar = eqgaVar.d;
            fctl.b(obj);
            r3 = exzrVar;
            eqei eqeiVar = this.c;
            exzn exznVar = (exzn) exzo.a.createBuilder();
            exznVar.getClass();
            exzp exzpVar2 = (exzp) r3.toBuilder();
            exzpVar2.getClass();
            exzv.f(4, exzpVar2);
            exzc.d(exzv.a(exzpVar2), exznVar);
            eqeiVar.a(exzc.a(exznVar));
            return fctx.a;
        } catch (Throwable th) {
            eqei eqeiVar2 = this.c;
            exzn exznVar2 = (exzn) exzo.a.createBuilder();
            exznVar2.getClass();
            exzp exzpVar3 = (exzp) r3.toBuilder();
            exzpVar3.getClass();
            exzv.f(6, exzpVar3);
            exzc.d(exzv.a(exzpVar3), exznVar2);
            eqeiVar2.a(exzc.a(exznVar2));
            throw th;
        }
    }
}
