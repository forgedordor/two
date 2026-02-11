package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dikb {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void a(final String str, final List list, hml hmlVar, final int i) {
        int i2;
        list.getClass();
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-1455226064);
        if (i3 == 0) {
            i2 = i | (true != hmlVarC.D(str) ? 2 : 4);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.F(list) ? 16 : 32;
        }
        if ((i2 & 19) == 18 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            ico icoVar = ics.e;
            ics icsVarC = dihi.c(efy.d(dpc.c(icoVar, dpc.a(0, hmlVarC, 6, 0), false, true, false), 16.0f));
            ixm ixmVarA = ecz.a(ibw.a, false);
            int iA = dijx.a(hmg.b(hmlVarC));
            hmw hmwVar = (hmw) hmlVarC;
            hxi hxiVarAk = hmwVar.ak();
            ics icsVarB = icj.b(hmlVarC, icsVarC);
            fdae fdaeVar = jbb.a;
            hmlVarC.x();
            if (hmwVar.z) {
                hmlVarC.j(fdaeVar);
            } else {
                hmlVarC.z();
            }
            fdat fdatVar = jbb.e;
            hsk.b(hmlVarC, ixmVarA, fdatVar);
            fdat fdatVar2 = jbb.d;
            hsk.b(hmlVarC, hxiVarAk, fdatVar2);
            fdat fdatVar3 = jbb.f;
            if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA))) {
                Integer numValueOf = Integer.valueOf(iA);
                hmwVar.af(numValueOf);
                hmlVarC.h(numValueOf, fdatVar3);
            }
            fdat fdatVar4 = jbb.c;
            hsk.b(hmlVarC, icsVarB, fdatVar4);
            eve eveVar = glz.c(hmlVarC).a;
            int i4 = i2;
            ics icsVarB2 = efm.b(dkr.c(iex.a(icoVar, eveVar), 1.0f, glz.a(hmlVarC).s, eveVar), 2);
            ixm ixmVarA2 = edl.a(ecr.c, ibw.j, hmlVarC, 0);
            int iA2 = dijx.a(hmg.b(hmlVarC));
            hxi hxiVarAk2 = hmwVar.ak();
            ics icsVarB3 = icj.b(hmlVarC, icsVarB2);
            hmlVarC.x();
            if (hmwVar.z) {
                hmlVarC.j(fdaeVar);
            } else {
                hmlVarC.z();
            }
            hsk.b(hmlVarC, ixmVarA2, fdatVar);
            hsk.b(hmlVarC, hxiVarAk2, fdatVar2);
            if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA2))) {
                Integer numValueOf2 = Integer.valueOf(iA2);
                hmwVar.af(numValueOf2);
                hmlVarC.h(numValueOf2, fdatVar3);
            }
            hsk.b(hmlVarC, icsVarB3, fdatVar4);
            b(str, list, hmlVarC, i4 & 14);
            hmlVarC.n();
            hmlVarC.n();
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dijy
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    String str2 = str;
                    int i5 = i;
                    dikb.a(str2, list, (hml) obj, hpy.a(i5 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0376, code lost:
    
        r0 = r5;
        r20 = r9;
        r33 = r10;
        r31 = 0;
        r35 = 1;
        r0.ab();
     */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x017e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(final String str, final List list, hml hmlVar, final int i) {
        ListIterator listIterator;
        hml hmlVar2;
        int i2;
        dijs dijsVar;
        long j;
        ListIterator listIterator2;
        dijs dijsVar2;
        hmw hmwVar;
        hml hmlVar3;
        Object obj;
        int i3;
        Object obj2;
        dijs dijsVar3;
        fdat fdatVar;
        fdat fdatVar2;
        fdat fdatVar3;
        dijs dijsVar4;
        dijs dijsVar5;
        ico icoVar;
        int i4;
        final String str2 = str;
        int i5 = i & 6;
        hml hmlVarC = hmlVar.c(-567634903);
        int i6 = 2;
        int i7 = 1;
        int i8 = i5 == 0 ? (true != hmlVarC.D(str2) ? 2 : 4) | i : i;
        if ((i & 48) == 0) {
            i8 |= true != hmlVarC.F(list) ? 16 : 32;
        }
        if ((i8 & 19) == 18 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            if (list.isEmpty()) {
                hpx hpxVarL = hmlVarC.L();
                if (hpxVarL != null) {
                    hpxVarL.d = new fdat() { // from class: dijz
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj3, Object obj4) {
                            ((Integer) obj4).intValue();
                            String str3 = str2;
                            int i9 = i;
                            dikb.b(str3, list, (hml) obj3, hpy.a(i9 | 1));
                            return fctx.a;
                        }
                    };
                    return;
                }
                return;
            }
            ListIterator listIterator3 = list.listIterator();
            Object next = listIterator3.next();
            int i9 = 0;
            int i10 = 1;
            int i11 = 0;
            while (listIterator3.hasNext()) {
                hmlVarC.v(-1124769929);
                if (next instanceof diin) {
                    dijs dijsVar6 = ((diin) next).a;
                    if (dijsVar6 == dijs.n) {
                        listIterator = listIterator3;
                        hmlVar2 = hmlVarC;
                        i11 = i7;
                        i2 = i11;
                    } else {
                        dijs dijsVar7 = dijs.o;
                        if (dijsVar6 == dijsVar7) {
                            listIterator = listIterator3;
                            hmlVar2 = hmlVarC;
                            i2 = i7;
                            i11 = i9;
                            i4 = i11;
                            next = listIterator.next();
                            ((hmw) hmlVar2).ab();
                            str2 = str;
                            hmlVarC = hmlVar2;
                            listIterator3 = listIterator;
                            i9 = i4;
                            i7 = i2;
                            i6 = 2;
                        } else {
                            dijs dijsVar8 = dijs.p;
                            if (dijsVar6 == dijsVar8) {
                                hmlVarC.v(-36275641);
                                if (i10 == 0) {
                                    dijsVar = dijsVar8;
                                    dtev.a(egq.d(ics.e, 1.0f), 1.0f, glz.a(hmlVarC).s, hmlVarC, 54, 0);
                                } else {
                                    dijsVar = dijsVar8;
                                }
                                hmw hmwVar2 = (hmw) hmlVarC;
                                hmwVar2.ab();
                                ico icoVar2 = ics.e;
                                if (i11 != 0) {
                                    hmlVarC.v(-1124257747);
                                    j = glz.a(hmlVarC).F;
                                    hmwVar2.ab();
                                } else {
                                    hmlVarC.v(-1124176682);
                                    j = glz.a(hmlVarC).p;
                                    hmwVar2.ab();
                                }
                                ics icsVarA = efm.a(dkl.a(icoVar2, j, ikj.a), i6);
                                ixm ixmVarA = egk.a(ecr.a, ibw.m, hmlVarC, i9);
                                int iA = dijx.a(hmg.b(hmlVarC));
                                hxi hxiVarAk = hmwVar2.ak();
                                ics icsVarB = icj.b(hmlVarC, icsVarA);
                                fdae fdaeVar = jbb.a;
                                hmlVarC.x();
                                if (hmwVar2.z) {
                                    hmlVarC.j(fdaeVar);
                                } else {
                                    hmlVarC.z();
                                }
                                fdat fdatVar4 = jbb.e;
                                hsk.b(hmlVarC, ixmVarA, fdatVar4);
                                fdat fdatVar5 = jbb.d;
                                hsk.b(hmlVarC, hxiVarAk, fdatVar5);
                                fdat fdatVar6 = jbb.f;
                                if (hmwVar2.z) {
                                    listIterator2 = listIterator3;
                                } else {
                                    listIterator2 = listIterator3;
                                    if (!fdbq.f(hmwVar2.S(), Integer.valueOf(iA))) {
                                    }
                                    fdat fdatVar7 = jbb.c;
                                    hsk.b(hmlVarC, icsVarB, fdatVar7);
                                    hmlVarC.v(-161125874);
                                    int i12 = 1;
                                    while (true) {
                                        hmlVarC.v(-699932749);
                                        Object next2 = listIterator2.next();
                                        diin diinVar = !(next2 instanceof diin) ? (diin) next2 : null;
                                        dijsVar2 = diinVar == null ? diinVar.a : null;
                                        if (dijsVar2 == dijsVar || dijsVar2 == dijsVar7) {
                                            break;
                                        }
                                        int i13 = i12;
                                        if (dijsVar2 != dijs.q) {
                                            hmwVar2.ab();
                                            hmwVar = hmwVar2;
                                            icoVar = icoVar2;
                                            fdatVar = fdatVar5;
                                            hmlVar3 = hmlVarC;
                                            obj = next2;
                                            fdatVar2 = fdatVar6;
                                            fdatVar3 = fdatVar4;
                                            dijsVar4 = dijsVar;
                                            dijsVar5 = dijsVar7;
                                            i12 = i13;
                                            i3 = 0;
                                            i2 = 1;
                                        } else {
                                            hmlVarC.v(-161118687);
                                            if (i13 == 0) {
                                                dijsVar3 = dijsVar;
                                                obj2 = next2;
                                                dtev.b(egq.o(egq.b(icoVar2, 1.0f), 1.0f), glz.a(hmlVarC).s, hmlVarC, 54);
                                            } else {
                                                obj2 = next2;
                                                dijsVar3 = dijsVar;
                                            }
                                            hmwVar2.ab();
                                            int iNextIndex = listIterator2.nextIndex();
                                            while (iNextIndex < list.size()) {
                                                diip diipVar = (diip) list.get(iNextIndex);
                                                int iB = diipVar.b();
                                                int i14 = ((diin) obj2).c;
                                                if (iB >= i14 && diipVar.a() > i14) {
                                                    break;
                                                } else {
                                                    iNextIndex++;
                                                }
                                            }
                                            diin diinVar2 = (diin) obj2;
                                            String strSubstring = str2.substring(diinVar2.b, diinVar2.c);
                                            strSubstring.getClass();
                                            fdci fdciVar = new fdci();
                                            dijs dijsVar9 = dijsVar7;
                                            ArrayList arrayList = new ArrayList(fcva.p(list.subList(listIterator2.nextIndex(), iNextIndex), 10));
                                            for (Iterator it = r7.iterator(); it.hasNext(); it = it) {
                                                diip diipVar2 = (diip) it.next();
                                                diip diipVar3 = (diip) obj2;
                                                arrayList.add(diipVar2.c(diipVar2.b() - diipVar3.b(), diipVar2.a() - diipVar3.b()));
                                            }
                                            fdciVar.a = arrayList;
                                            if (i11 != 0 && strSubstring.length() > 0) {
                                                fdciVar.a = fcva.aq((Collection) fdciVar.a);
                                                ((List) fdciVar.a).add(new diin(dijs.d, 0, strSubstring.length(), (fdap) null, 24));
                                            }
                                            ics icsVarD = efy.d(egq.o(icoVar2, 100.0f), 8.0f);
                                            ixm ixmVarA2 = ecz.a(ibw.a, false);
                                            int iA2 = dijx.a(hmg.b(hmlVarC));
                                            hxi hxiVarAk2 = hmwVar2.ak();
                                            ics icsVarB2 = icj.b(hmlVarC, icsVarD);
                                            hmlVarC.x();
                                            ico icoVar3 = icoVar2;
                                            if (hmwVar2.z) {
                                                hmlVarC.j(fdaeVar);
                                            } else {
                                                hmlVarC.z();
                                            }
                                            hsk.b(hmlVarC, ixmVarA2, fdatVar4);
                                            hsk.b(hmlVarC, hxiVarAk2, fdatVar5);
                                            if (hmwVar2.z || !fdbq.f(hmwVar2.S(), Integer.valueOf(iA2))) {
                                                Integer numValueOf = Integer.valueOf(iA2);
                                                hmwVar2.af(numValueOf);
                                                hmlVarC.h(numValueOf, fdatVar6);
                                            }
                                            hsk.b(hmlVarC, icsVarB2, fdatVar7);
                                            hmlVarC.v(331662046);
                                            if (strSubstring.length() <= 0 && ((Collection) fdciVar.a).isEmpty()) {
                                                hmwVar = hmwVar2;
                                                fdatVar = fdatVar5;
                                                fdatVar2 = fdatVar6;
                                                fdatVar3 = fdatVar4;
                                                dijsVar4 = dijsVar3;
                                                obj = obj2;
                                                dijsVar5 = dijsVar9;
                                                icoVar = icoVar3;
                                                i3 = 0;
                                                i2 = 1;
                                                hmlVar3 = hmlVarC;
                                            } else {
                                                hmwVar = hmwVar2;
                                                hmlVar3 = hmlVarC;
                                                fdatVar3 = fdatVar4;
                                                fdatVar = fdatVar5;
                                                dijsVar5 = dijsVar9;
                                                fdatVar2 = fdatVar6;
                                                i3 = 0;
                                                dijsVar4 = dijsVar3;
                                                obj = obj2;
                                                icoVar = icoVar3;
                                                i2 = 1;
                                                dijr.f(new diju(strSubstring, (List) fdciVar.a, 4), null, null, 0L, null, null, 0L, null, false, null, null, null, null, hmlVar3, 100663296, 0, 7934);
                                            }
                                            hmwVar.ab();
                                            hmlVar3.n();
                                            hmwVar.ab();
                                            i12 = i3;
                                        }
                                        if (!listIterator2.hasNext()) {
                                            break;
                                        }
                                        hmwVar2 = hmwVar;
                                        hmlVarC = hmlVar3;
                                        fdatVar4 = fdatVar3;
                                        fdatVar5 = fdatVar;
                                        dijsVar7 = dijsVar5;
                                        fdatVar6 = fdatVar2;
                                        dijsVar = dijsVar4;
                                        icoVar2 = icoVar;
                                        str2 = str;
                                    }
                                    hmwVar.ab();
                                    hmlVar3.n();
                                    hmwVar.ab();
                                    str2 = str;
                                    hmlVarC = hmlVar3;
                                    listIterator3 = listIterator2;
                                    i10 = i3;
                                    i9 = i10;
                                    next = obj;
                                    i7 = i2;
                                    i6 = 2;
                                }
                                Integer numValueOf2 = Integer.valueOf(iA);
                                hmwVar2.af(numValueOf2);
                                hmlVarC.h(numValueOf2, fdatVar6);
                                fdat fdatVar72 = jbb.c;
                                hsk.b(hmlVarC, icsVarB, fdatVar72);
                                hmlVarC.v(-161125874);
                                int i122 = 1;
                                while (true) {
                                    hmlVarC.v(-699932749);
                                    Object next22 = listIterator2.next();
                                    if (!(next22 instanceof diin)) {
                                    }
                                    if (diinVar == null) {
                                    }
                                    if (dijsVar2 == dijsVar) {
                                        break;
                                    }
                                    break;
                                    break;
                                    hmwVar2 = hmwVar;
                                    hmlVarC = hmlVar3;
                                    fdatVar4 = fdatVar3;
                                    fdatVar5 = fdatVar;
                                    dijsVar7 = dijsVar5;
                                    fdatVar6 = fdatVar2;
                                    dijsVar = dijsVar4;
                                    icoVar2 = icoVar;
                                    str2 = str;
                                }
                                hmwVar.ab();
                                hmlVar3.n();
                                hmwVar.ab();
                                str2 = str;
                                hmlVarC = hmlVar3;
                                listIterator3 = listIterator2;
                                i10 = i3;
                                i9 = i10;
                                next = obj;
                                i7 = i2;
                                i6 = 2;
                            } else {
                                listIterator = listIterator3;
                                hmlVar2 = hmlVarC;
                                i2 = i7;
                            }
                        }
                    }
                    i4 = i9;
                    next = listIterator.next();
                    ((hmw) hmlVar2).ab();
                    str2 = str;
                    hmlVarC = hmlVar2;
                    listIterator3 = listIterator;
                    i9 = i4;
                    i7 = i2;
                    i6 = 2;
                } else {
                    next = listIterator3.next();
                    ((hmw) hmlVarC).ab();
                }
            }
        }
        hpx hpxVarL2 = hmlVarC.L();
        if (hpxVarL2 != null) {
            hpxVarL2.d = new fdat() { // from class: dika
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj3, Object obj4) {
                    ((Integer) obj4).intValue();
                    String str3 = str;
                    int i15 = i;
                    dikb.b(str3, list, (hml) obj3, hpy.a(i15 | 1));
                    return fctx.a;
                }
            };
        }
    }
}
