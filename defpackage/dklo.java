package defpackage;

import com.google.android.apps.messaging.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dklo {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final juo a(String str, boolean z, long j) {
        jul julVar = new jul((byte[]) null);
        if (z) {
            int iA = julVar.a(new jxx(j, 0L, null, null, null, null, null, 0L, null, null, null, 0L, khl.b, null, 61438));
            try {
                julVar.f(str);
            } finally {
                julVar.h(iA);
            }
        } else {
            julVar.f(str);
        }
        return julVar.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(final dkly dklyVar, dklt dkltVar, hml hmlVar, final int i, final int i2) {
        int i3;
        final dklt dkltVar2;
        int iA;
        hmw hmwVar;
        fdat fdatVar;
        dklt dkltVar3;
        hpx hpxVarL;
        int i4 = i2 & 1;
        hml hmlVarC = hmlVar.c(752022960);
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (true != hmlVarC.D(dklyVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 == 0) {
            if ((i & 48) == 0) {
                dkltVar2 = dkltVar;
                i3 |= true != hmlVarC.D(dkltVar2) ? 16 : 32;
            }
            if ((i3 & 19) == 18 || !hmlVarC.I()) {
                final dklt dkltVar4 = i5 == 0 ? new dklt(null) : dkltVar2;
                if (!dklyVar.b().isEmpty()) {
                    hpx hpxVarL2 = hmlVarC.L();
                    if (hpxVarL2 != null) {
                        hpxVarL2.d = new fdat() { // from class: dklc
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdat
                            public final Object a(Object obj, Object obj2) {
                                ((Integer) obj2).intValue();
                                dkly dklyVar2 = dklyVar;
                                int i6 = i;
                                dklo.b(dklyVar2, dkltVar4, (hml) obj, hpy.a(i6 | 1), i2);
                                return fctx.a;
                            }
                        };
                        return;
                    }
                    return;
                }
                ico icoVar = ics.e;
                ics icsVarA = joj.a(efy.j(icoVar, true != (((dkky) fcva.N(dklyVar.b())) instanceof dklq) ? 16.0f : 0.0f, 0.0f, 16.0f, 0.0f, 10), "metatext");
                if (dklyVar.a().a) {
                    List listB = dklyVar.b();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listB) {
                        if (obj instanceof dklv) {
                            arrayList.add(obj);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            if (((dklv) it.next()).d) {
                                hmlVarC.v(967571009);
                                ixm ixmVarA = egk.a(ecr.a, ibw.n, hmlVarC, 48);
                                iA = dkkz.a(hmg.b(hmlVarC));
                                hmwVar = (hmw) hmlVarC;
                                hxi hxiVarAk = hmwVar.ak();
                                ics icsVarB = icj.b(hmlVarC, icsVarA);
                                fdae fdaeVar = jbb.a;
                                hmlVarC.x();
                                if (hmwVar.z) {
                                    hmlVarC.z();
                                } else {
                                    hmlVarC.j(fdaeVar);
                                }
                                hsk.b(hmlVarC, ixmVarA, jbb.e);
                                hsk.b(hmlVarC, hxiVarAk, jbb.d);
                                fdatVar = jbb.f;
                                if (!hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA))) {
                                    Integer numValueOf = Integer.valueOf(iA);
                                    hmwVar.af(numValueOf);
                                    hmlVarC.h(numValueOf, fdatVar);
                                }
                                hsk.b(hmlVarC, icsVarB, jbb.c);
                                dkltVar3 = dkltVar4;
                                d(dklyVar.b(), null, egp.a.a(icoVar, 1.0f, false), dkltVar3, dklyVar.a(), hmlVarC, (i3 << 6) & 7168, 2);
                                hmlVarC = hmlVarC;
                                hmlVarC.n();
                                hmwVar.ab();
                                dkltVar2 = dkltVar3;
                            }
                        }
                    }
                    hmlVarC.v(967239464);
                    eeq.b(icsVarA, ecr.b, ecr.e, null, 0, 0, hxe.d(715771481, new dklk(dklyVar, dkltVar4), hmlVarC), hmlVarC, 1573296, 56);
                    ((hmw) hmlVarC).ab();
                    dkltVar3 = dkltVar4;
                    dkltVar2 = dkltVar3;
                } else {
                    hmlVarC.v(967571009);
                    ixm ixmVarA2 = egk.a(ecr.a, ibw.n, hmlVarC, 48);
                    iA = dkkz.a(hmg.b(hmlVarC));
                    hmwVar = (hmw) hmlVarC;
                    hxi hxiVarAk2 = hmwVar.ak();
                    ics icsVarB2 = icj.b(hmlVarC, icsVarA);
                    fdae fdaeVar2 = jbb.a;
                    hmlVarC.x();
                    if (hmwVar.z) {
                    }
                    hsk.b(hmlVarC, ixmVarA2, jbb.e);
                    hsk.b(hmlVarC, hxiVarAk2, jbb.d);
                    fdatVar = jbb.f;
                    if (!hmwVar.z) {
                        Integer numValueOf2 = Integer.valueOf(iA);
                        hmwVar.af(numValueOf2);
                        hmlVarC.h(numValueOf2, fdatVar);
                        hsk.b(hmlVarC, icsVarB2, jbb.c);
                        dkltVar3 = dkltVar4;
                        d(dklyVar.b(), null, egp.a.a(icoVar, 1.0f, false), dkltVar3, dklyVar.a(), hmlVarC, (i3 << 6) & 7168, 2);
                        hmlVarC = hmlVarC;
                        hmlVarC.n();
                        hmwVar.ab();
                        dkltVar2 = dkltVar3;
                    }
                }
            } else {
                hmlVarC.s();
            }
            hpxVarL = hmlVarC.L();
            if (hpxVarL == null) {
                hpxVarL.d = new fdat() { // from class: dkld
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdat
                    public final Object a(Object obj2, Object obj3) {
                        ((Integer) obj3).intValue();
                        dkly dklyVar2 = dklyVar;
                        int i6 = i;
                        dklo.b(dklyVar2, dkltVar2, (hml) obj2, hpy.a(i6 | 1), i2);
                        return fctx.a;
                    }
                };
                return;
            }
            return;
        }
        i3 |= 48;
        dkltVar2 = dkltVar;
        if ((i3 & 19) == 18) {
            if (i5 == 0) {
            }
            if (!dklyVar.b().isEmpty()) {
            }
        }
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void c(final dkkx dkkxVar, final dklt dkltVar, final ics icsVar, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-687559478);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(dkkxVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(dkltVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.D(icsVar) ? 128 : 256;
        }
        if ((i2 & 147) == 146 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            ije ijeVar = (ije) dkltVar.b.a(hmlVarC, 0);
            ije ijeVar2 = (ije) dkltVar.a.a(dkkxVar.b, hmlVarC, 0);
            hmlVarC.v(680313519);
            long j = ijeVar2 != null ? ijeVar2.i : (dkkxVar.a != djrr.ee || ijeVar == null) ? glz.a(hmlVarC).s : ijeVar.i;
            ((hmw) hmlVarC).ab();
            djrr djrrVar = dkkxVar.a;
            i(djrrVar, j, joj.a(icsVar, djrrVar.name()), hmlVarC, 0);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dklj
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    dkkx dkkxVar2 = dkkxVar;
                    dklt dkltVar2 = dkltVar;
                    int i4 = i;
                    dklo.c(dkkxVar2, dkltVar2, icsVar, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(final List list, ics icsVar, ics icsVar2, final dklt dkltVar, final dklx dklxVar, hml hmlVar, final int i, final int i2) {
        int i3;
        ics icsVar3;
        int i4;
        ics icsVar4;
        Iterator it;
        final ics icsVar5;
        final ics icsVar6;
        hpx hpxVarL;
        int i5 = i2 & 1;
        hml hmlVarC = hmlVar.c(-1542432639);
        if (i5 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (true != hmlVarC.F(list) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                icsVar3 = icsVar;
                i3 |= true != hmlVarC.D(icsVar3) ? 16 : 32;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    icsVar4 = icsVar2;
                    i3 |= true != hmlVarC.D(icsVar4) ? 128 : 256;
                }
                dklt dkltVar2 = dkltVar;
                if ((i & 3072) == 0) {
                    i3 |= true != hmlVarC.D(dkltVar2) ? 1024 : 2048;
                }
                if ((i & 24576) == 0) {
                    i3 |= true != hmlVarC.D(dklxVar) ? 8192 : 16384;
                }
                if ((i3 & 9363) == 9362 && hmlVarC.I()) {
                    hmlVarC.s();
                    icsVar5 = icsVar3;
                    icsVar6 = icsVar4;
                } else {
                    ics icsVar7 = i6 == 0 ? ics.e : icsVar3;
                    ics icsVar8 = i4 == 0 ? ics.e : icsVar4;
                    it = list.iterator();
                    int i7 = 0;
                    while (it.hasNext()) {
                        int i8 = i7 + 1;
                        dkky dkkyVar = (dkky) it.next();
                        boolean z = dkkyVar != fcva.S(list);
                        ics icsVar9 = icsVar7;
                        g(dkkyVar, icsVar9, icsVar8, dkltVar2, !z && dklxVar.c, hmlVarC, i3 & 8176);
                        hmlVarC.v(-514032301);
                        if (z) {
                            dkky dkkyVar2 = (dkky) list.get(i8);
                            if (!(dkkyVar instanceof dkkw) && !(dkkyVar2 instanceof dkkw)) {
                                egt.a(egq.o(ics.e, 4.0f), hmlVarC);
                            }
                        }
                        ((hmw) hmlVarC).ab();
                        dkltVar2 = dkltVar;
                        icsVar7 = icsVar9;
                        i7 = i8;
                    }
                    icsVar5 = icsVar7;
                    icsVar6 = icsVar8;
                }
                hpxVarL = hmlVarC.L();
                if (hpxVarL != null) {
                    hpxVarL.d = new fdat() { // from class: dkle
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj, Object obj2) {
                            ((Integer) obj2).intValue();
                            List list2 = list;
                            ics icsVar10 = icsVar5;
                            ics icsVar11 = icsVar6;
                            dklt dkltVar3 = dkltVar;
                            dklo.d(list2, icsVar10, icsVar11, dkltVar3, dklxVar, (hml) obj, hpy.a(i | 1), i2);
                            return fctx.a;
                        }
                    };
                    return;
                }
                return;
            }
            i3 |= 384;
            icsVar4 = icsVar2;
            dklt dkltVar22 = dkltVar;
            if ((i & 3072) == 0) {
            }
            if ((i & 24576) == 0) {
            }
            if ((i3 & 9363) == 9362) {
                if (i6 == 0) {
                }
                if (i4 == 0) {
                }
                it = list.iterator();
                int i72 = 0;
                while (it.hasNext()) {
                }
                icsVar5 = icsVar7;
                icsVar6 = icsVar8;
            }
            hpxVarL = hmlVarC.L();
            if (hpxVarL != null) {
            }
        }
        icsVar3 = icsVar;
        i4 = i2 & 4;
        if (i4 != 0) {
        }
        icsVar4 = icsVar2;
        dklt dkltVar222 = dkltVar;
        if ((i & 3072) == 0) {
        }
        if ((i & 24576) == 0) {
        }
        if ((i3 & 9363) == 9362) {
        }
        hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void e(final long j, hml hmlVar, final int i) {
        int i2;
        hml hmlVar2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-1267301627);
        if (i3 == 0) {
            i2 = i | (true != hmlVarC.C(j) ? 2 : 4);
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && hmlVarC.I()) {
            hmlVarC.s();
            hmlVar2 = hmlVarC;
        } else {
            hmlVar2 = hmlVarC;
            dthx.b(jqu.b(R.string.metatext_separator, hmlVarC), null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, glz.d(hmlVarC).l, hmlVar2, (i2 << 6) & 896, 0, 65530);
        }
        hpx hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dklb
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int i4 = i;
                    dklo.e(j, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(final dklv dklvVar, final long j, final ics icsVar, final dklt dkltVar, final boolean z, hml hmlVar, final int i) {
        int i2;
        ics icsVar2;
        final dklv dklvVar2;
        hmw hmwVar;
        hml hmlVar2;
        hpx hpxVarL;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(90140395);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(dklvVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.C(j) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            icsVar2 = icsVar;
            i2 |= true != hmlVarC.D(icsVar2) ? 128 : 256;
        } else {
            icsVar2 = icsVar;
        }
        if ((i & 3072) == 0) {
            i2 |= true != hmlVarC.D(dkltVar) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i2 |= true != hmlVarC.E(z) ? 8192 : 16384;
        }
        int i4 = i2;
        if ((i4 & 9363) == 9362 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            hmlVarC.v(5004770);
            int i5 = i4 & 14;
            hmw hmwVar2 = (hmw) hmlVarC;
            Object objS = hmwVar2.S();
            if (i5 == 4 || objS == hmk.a) {
                objS = new dkll(dklvVar, null);
                hmwVar2.af(objS);
            }
            hmwVar2.ab();
            hob.g(dklvVar, (fdat) objS, hmlVarC);
            final fdae fdaeVar = dklvVar.b;
            boolean z2 = fdaeVar != null;
            fdau fdauVar = dkltVar.c;
            if (!dklvVar.d || fdauVar == null) {
                boolean z3 = z2;
                int i6 = (i4 << 3) & 896;
                if (dklvVar.h && z) {
                    hmlVarC.v(1018985327);
                    hmlVarC.v(725608143);
                    ics icsVarE = ics.e;
                    if (fdaeVar != null) {
                        hmlVarC.v(5004770);
                        boolean zD = hmlVarC.D(fdaeVar);
                        Object objS2 = hmwVar2.S();
                        if (zD || objS2 == hmk.a) {
                            objS2 = new fdae() { // from class: dklg
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    fdaeVar.invoke();
                                    return fctx.a;
                                }
                            };
                            hmwVar2.af(objS2);
                        }
                        hmwVar2.ab();
                        icsVarE = dli.e(icsVarE, false, null, (fdae) objS2, 15);
                    }
                    hmwVar2.ab();
                    hmlVar2 = hmlVarC;
                    dthx.a(a(dklvVar.a, z3, j), icsVarE, j, 0L, 0L, null, 0L, 2, false, 1, null, null, h(dklvVar, hmlVarC), hmlVar2, i6, 3120, 55288);
                    hmwVar2.ab();
                } else {
                    hmlVarC.v(1019283020);
                    hmlVarC.v(725617806);
                    ics icsVarE2 = ics.e;
                    if (z3) {
                        hmlVarC.v(5004770);
                        Object objS3 = hmwVar2.S();
                        if (i5 == 4 || objS3 == hmk.a) {
                            dklvVar2 = dklvVar;
                            objS3 = new fdae() { // from class: dklh
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    fdae fdaeVar2 = dklvVar2.b;
                                    if (fdaeVar2 != null) {
                                        fdaeVar2.invoke();
                                    }
                                    return fctx.a;
                                }
                            };
                            hmwVar = hmwVar2;
                            hmwVar.af(objS3);
                        } else {
                            dklvVar2 = dklvVar;
                            hmwVar = hmwVar2;
                        }
                        hmwVar.ab();
                        icsVarE2 = dli.e(icsVarE2, false, null, (fdae) objS3, 15);
                    } else {
                        dklvVar2 = dklvVar;
                        hmwVar = hmwVar2;
                    }
                    hmwVar.ab();
                    hmlVar2 = hmlVarC;
                    dthx.a(a(dklvVar2.a, z3, j), icsVarE2, j, 0L, 0L, null, 0L, 0, false, 0, null, null, h(dklvVar2, hmlVarC), hmlVar2, i6, 0, 65528);
                    hmwVar.ab();
                }
                hpxVarL = hmlVar2.L();
                if (hpxVarL == null) {
                    hpxVarL.d = new fdat() { // from class: dkli
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj, Object obj2) {
                            ((Integer) obj2).intValue();
                            dklv dklvVar3 = dklvVar;
                            long j2 = j;
                            ics icsVar3 = icsVar;
                            dklt dkltVar2 = dkltVar;
                            dklo.f(dklvVar3, j2, icsVar3, dkltVar2, z, (hml) obj, hpy.a(i | 1));
                            return fctx.a;
                        }
                    };
                    return;
                }
                return;
            }
            hmlVarC.v(1018353919);
            edj.a(icsVar2, null, hxe.d(419702300, new dkln(fdauVar, dklvVar, z2, j), hmlVarC), hmlVarC, ((i4 >> 6) & 14) | 3072, 6);
            hmwVar2.ab();
        }
        hmlVar2 = hmlVarC;
        hpxVarL = hmlVar2.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void g(final dkky dkkyVar, final ics icsVar, final ics icsVar2, dklt dkltVar, final boolean z, hml hmlVar, final int i) {
        int i2;
        ics icsVar3;
        boolean z2;
        long jD;
        final dklt dkltVar2 = dkltVar;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-1265597804);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(dkkyVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(icsVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            icsVar3 = icsVar2;
            i2 |= true != hmlVarC.D(icsVar3) ? 128 : 256;
        } else {
            icsVar3 = icsVar2;
        }
        if ((i & 3072) == 0) {
            i2 |= true != hmlVarC.D(dkltVar2) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            z2 = z;
            i2 |= true != hmlVarC.E(z2) ? 8192 : 16384;
        } else {
            z2 = z;
        }
        if ((i2 & 9363) == 9362 && hmlVarC.I()) {
            hmlVarC.s();
        } else if (dkkyVar instanceof dkkx) {
            hmlVarC.v(2093963381);
            c((dkkx) dkkyVar, dkltVar2, icsVar, hmlVarC, ((i2 << 3) & 896) | ((i2 >> 6) & 112));
            ((hmw) hmlVarC).ab();
        } else if (dkkyVar instanceof dklv) {
            hmlVarC.v(2094062550);
            int i4 = i2;
            dklv dklvVar = (dklv) dkkyVar;
            Integer num = dklvVar.f;
            hmlVarC.v(-763731720);
            if (num != null) {
                jD = ijg.d(num.intValue() | 4278190080L);
            } else {
                ije ijeVar = (ije) dkltVar2.a.a(dklvVar.e, hmlVarC, 0);
                jD = ijeVar == null ? glz.a(hmlVarC).s : ijeVar.i;
            }
            hmw hmwVar = (hmw) hmlVarC;
            hmwVar.ab();
            f(dklvVar, jD, icsVar3, dkltVar2, z2, hmlVarC, i4 & 65408);
            dkltVar2 = dkltVar2;
            hmwVar.ab();
        } else if (dkkyVar instanceof dklq) {
            hmlVarC.v(2094436224);
            dkqr.h(((dklq) dkkyVar).a, egq.k(efy.i(ics.e, 4.0f, 0.0f, 2), r3.b.a), hmlVarC, 0);
            ((hmw) hmlVarC).ab();
        } else {
            if (!(dkkyVar instanceof dkkw)) {
                hmlVarC.v(-763737473);
                ((hmw) hmlVarC).ab();
                throw new fctg();
            }
            hmlVarC.v(2094649287);
            ije ijeVar2 = (ije) dkltVar2.a.a(null, hmlVarC, 0);
            hmlVarC.v(-763713590);
            long j = ijeVar2 == null ? glz.a(hmlVarC).s : ijeVar2.i;
            hmw hmwVar2 = (hmw) hmlVarC;
            hmwVar2.ab();
            e(j, hmlVarC, 0);
            hmwVar2.ab();
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dkla
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    dkky dkkyVar2 = dkkyVar;
                    ics icsVar4 = icsVar;
                    ics icsVar5 = icsVar2;
                    dklt dkltVar3 = dkltVar2;
                    dklo.g(dkkyVar2, icsVar4, icsVar5, dkltVar3, z, (hml) obj, hpy.a(i | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final jyq h(dklv dklvVar, hml hmlVar) {
        jyq jyqVar;
        hmlVar.v(-148707491);
        if (dklvVar.g) {
            hmlVar.v(-1173974488);
            jyqVar = glz.d(hmlVar).n;
        } else {
            hmlVar.v(-1173973146);
            jyqVar = glz.d(hmlVar).l;
        }
        hmlVar.o();
        hmlVar.o();
        return jyqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void i(final djrr djrrVar, final long j, final ics icsVar, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-1461900272);
        if (i3 == 0) {
            i2 = (true != hmlVarC.B(djrrVar.ordinal()) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(null) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.C(j) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != hmlVarC.D(icsVar) ? 1024 : 2048;
        }
        if ((i2 & 1171) == 1170 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            int i4 = i2 & 112;
            int i5 = (i2 << 3) & 7168;
            if (djrrVar == djrr.eg || djrrVar == djrr.ef || djrrVar == djrr.ee || djrrVar == djrr.dZ) {
                hmlVarC.v(-502436113);
                ics icsVarO = egq.o(ics.e, 23.0f);
                ixm ixmVarA = ecz.a(ibw.d, false);
                int iA = dkkz.a(hmg.b(hmlVarC));
                hmw hmwVar = (hmw) hmlVarC;
                hxi hxiVarAk = hmwVar.ak();
                ics icsVarB = icj.b(hmlVarC, icsVarO);
                fdae fdaeVar = jbb.a;
                hmlVarC.x();
                if (hmwVar.z) {
                    hmlVarC.j(fdaeVar);
                } else {
                    hmlVarC.z();
                }
                hsk.b(hmlVarC, ixmVarA, jbb.e);
                hsk.b(hmlVarC, hxiVarAk, jbb.d);
                fdat fdatVar = jbb.f;
                if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA))) {
                    Integer numValueOf = Integer.valueOf(iA);
                    hmwVar.af(numValueOf);
                    hmlVarC.h(numValueOf, fdatVar);
                }
                hsk.b(hmlVarC, icsVarB, jbb.c);
                dtfn.a(djrs.b(djrrVar, hmlVarC), null, icsVar, j, hmlVarC, ((i2 >> 3) & 896) | i4 | i5, 0);
                hmlVarC.n();
                hmwVar.ab();
            } else {
                hmlVarC.v(-502053232);
                dtfn.a(djrs.b(djrrVar, hmlVarC), null, egq.k(icsVar, 12.0f), j, hmlVarC, i4 | i5, 0);
                ((hmw) hmlVarC).ab();
            }
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dklf
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    djrr djrrVar2 = djrrVar;
                    long j2 = j;
                    dklo.i(djrrVar2, j2, icsVar, (hml) obj, hpy.a(i | 1));
                    return fctx.a;
                }
            };
        }
    }
}
