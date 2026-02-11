package defpackage;

import j$.util.List;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import java.util.function.UnaryOperator;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class diig {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:102:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x015e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final Object obj, final diih diihVar, dap dapVar, dar darVar, String str, final fdau fdauVar, hml hmlVar, final int i, final int i2) {
        int i3;
        dap dapVarA;
        int i4;
        dar darVar2;
        int i5;
        String str2;
        int i6;
        long j;
        hmw hmwVar;
        Object objS;
        Object obj2;
        jfw jfwVar;
        fdau fdauVar2;
        Object objS2;
        final dar darVar3;
        final String str3;
        hpx hpxVarL;
        fdauVar.getClass();
        int i7 = i2 & 1;
        hml hmlVarC = hmlVar.c(1077578615);
        if (i7 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (true != ((i & 8) == 0 ? hmlVarC.D(obj) : hmlVarC.F(obj)) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= true != hmlVarC.F(diihVar) ? 16 : 32;
        }
        int i8 = i2 & 4;
        if (i8 != 0) {
            i3 |= 384;
        } else {
            if ((i & 384) == 0) {
                dapVarA = dapVar;
                i3 |= true != hmlVarC.D(dapVarA) ? 128 : 256;
            }
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else {
                if ((i & 3072) == 0) {
                    darVar2 = darVar;
                    i3 |= true != hmlVarC.D(darVar2) ? 1024 : 2048;
                }
                i5 = i2 & 16;
                if (i5 == 0) {
                    if ((i & 24576) == 0) {
                        str2 = str;
                        i3 |= true != hmlVarC.D(str2) ? 8192 : 16384;
                    }
                    if ((i & 196608) == 0) {
                        i3 |= true != hmlVarC.F(fdauVar) ? 65536 : 131072;
                    }
                    if ((74899 & i3) == 74898 || !hmlVarC.I()) {
                        if (i8 == 0) {
                            i6 = i4;
                            j = 0;
                            dapVarA = dae.l(null, 3).a(dae.n(null, 0.0f, 0L, 7));
                        } else {
                            i6 = i4;
                            j = 0;
                        }
                        dar darVarA = i6 == 0 ? dae.m(null, 3).a(dae.o(null, 0.0f, j, 7)) : darVar2;
                        String str4 = i5 == 0 ? "AnimatedVisibilityAfterInitialComposition" : str2;
                        hmlVarC.v(1849434622);
                        hmwVar = (hmw) hmlVarC;
                        objS = hmwVar.S();
                        obj2 = hmk.a;
                        if (objS == obj2) {
                            objS = new jfw();
                            hmwVar.af(objS);
                        }
                        jfwVar = (jfw) objS;
                        hmwVar.ab();
                        hmlVarC.v(465942903);
                        if (diihVar != null && jfwVar.a == null) {
                            if (obj != null) {
                                fdauVar.a(obj, hmlVarC, Integer.valueOf((i3 & 14) | ((i3 >> 12) & 112)));
                            }
                            hmwVar.ab();
                            hpx hpxVarL2 = hmlVarC.L();
                            if (hpxVarL2 != null) {
                                final dap dapVar2 = dapVarA;
                                final dar darVar4 = darVarA;
                                final String str5 = str4;
                                hpxVarL2.d = new fdat() { // from class: diib
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdat
                                    public final Object a(Object obj3, Object obj4) {
                                        ((Integer) obj4).intValue();
                                        Object obj5 = obj;
                                        dap dapVar3 = dapVar2;
                                        dar darVar5 = darVar4;
                                        String str6 = str5;
                                        diig.a(obj5, null, dapVar3, darVar5, str6, fdauVar, (hml) obj3, hpy.a(i | 1), i2);
                                        return fctx.a;
                                    }
                                };
                                return;
                            }
                            return;
                        }
                        fdauVar2 = fdauVar;
                        hmwVar.ab();
                        jfwVar.a = obj != null ? jfwVar.a : obj;
                        hmlVarC.v(465949031);
                        boolean z = false;
                        boolean zContains = diihVar == null ? ((diii) hmlVarC.e(diik.a)).a.contains(diihVar) : false;
                        hmwVar.ab();
                        hmlVarC.v(1849434622);
                        objS2 = hmwVar.S();
                        if (objS2 == obj2) {
                            dfw dfwVar = new dfw(Boolean.valueOf(!zContains));
                            hmwVar.af(dfwVar);
                            objS2 = dfwVar;
                        }
                        dfw dfwVar2 = (dfw) objS2;
                        hmwVar.ab();
                        if (obj instanceof dlct) {
                            if (!(obj instanceof List) ? obj != null : !((Collection) obj).isEmpty()) {
                            }
                            dfwVar2.d(Boolean.valueOf(z));
                            cye.a(dfwVar2, null, dapVarA, darVarA, str4, hxe.d(735543711, new diif(jfwVar, fdauVar2, i3), hmlVarC), hmlVarC, (i3 & 896) | 196608 | (i3 & 7168) | (i3 & 57344), 2);
                            darVar3 = darVarA;
                            str3 = str4;
                        } else {
                            dlct dlctVar = (dlct) obj;
                            if (!dlctVar.a.isEmpty() || dlctVar.b) {
                                z = true;
                            }
                            dfwVar2.d(Boolean.valueOf(z));
                            cye.a(dfwVar2, null, dapVarA, darVarA, str4, hxe.d(735543711, new diif(jfwVar, fdauVar2, i3), hmlVarC), hmlVarC, (i3 & 896) | 196608 | (i3 & 7168) | (i3 & 57344), 2);
                            darVar3 = darVarA;
                            str3 = str4;
                        }
                    } else {
                        hmlVarC.s();
                        fdauVar2 = fdauVar;
                        darVar3 = darVar2;
                        str3 = str2;
                    }
                    final dap dapVar3 = dapVarA;
                    hpxVarL = hmlVarC.L();
                    if (hpxVarL == null) {
                        final fdau fdauVar3 = fdauVar2;
                        hpxVarL.d = new fdat() { // from class: diic
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdat
                            public final Object a(Object obj3, Object obj4) {
                                ((Integer) obj4).intValue();
                                Object obj5 = obj;
                                diih diihVar2 = diihVar;
                                dap dapVar4 = dapVar3;
                                dar darVar5 = darVar3;
                                String str6 = str3;
                                diig.a(obj5, diihVar2, dapVar4, darVar5, str6, fdauVar3, (hml) obj3, hpy.a(i | 1), i2);
                                return fctx.a;
                            }
                        };
                        return;
                    }
                    return;
                }
                i3 |= 24576;
                str2 = str;
                if ((i & 196608) == 0) {
                }
                if ((74899 & i3) == 74898) {
                    if (i8 == 0) {
                    }
                    if (i6 == 0) {
                    }
                    if (i5 == 0) {
                    }
                    hmlVarC.v(1849434622);
                    hmwVar = (hmw) hmlVarC;
                    objS = hmwVar.S();
                    obj2 = hmk.a;
                    if (objS == obj2) {
                    }
                    jfwVar = (jfw) objS;
                    hmwVar.ab();
                    hmlVarC.v(465942903);
                    if (diihVar != null) {
                    }
                    fdauVar2 = fdauVar;
                    hmwVar.ab();
                    jfwVar.a = obj != null ? jfwVar.a : obj;
                    hmlVarC.v(465949031);
                    boolean z2 = false;
                    if (diihVar == null) {
                    }
                    hmwVar.ab();
                    hmlVarC.v(1849434622);
                    objS2 = hmwVar.S();
                    if (objS2 == obj2) {
                    }
                    dfw dfwVar22 = (dfw) objS2;
                    hmwVar.ab();
                    if (obj instanceof dlct) {
                    }
                }
                final dap dapVar32 = dapVarA;
                hpxVarL = hmlVarC.L();
                if (hpxVarL == null) {
                }
            }
            darVar2 = darVar;
            i5 = i2 & 16;
            if (i5 == 0) {
            }
            str2 = str;
            if ((i & 196608) == 0) {
            }
            if ((74899 & i3) == 74898) {
            }
            final dap dapVar322 = dapVarA;
            hpxVarL = hmlVarC.L();
            if (hpxVarL == null) {
            }
        }
        dapVarA = dapVar;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        darVar2 = darVar;
        i5 = i2 & 16;
        if (i5 == 0) {
        }
        str2 = str;
        if ((i & 196608) == 0) {
        }
        if ((74899 & i3) == 74898) {
        }
        final dap dapVar3222 = dapVarA;
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:73:0x010c */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.util.ArrayList] */
    public static final void b(final List list, final diih diihVar, final fdap fdapVar, final fdap fdapVar2, String str, final fdau fdauVar, hml hmlVar, final int i) {
        fdau fdauVar2;
        ?? arrayList;
        final String str2;
        fdauVar.getClass();
        hml hmlVarC = hmlVar.c(1852995754);
        int i2 = (i & 6) == 0 ? (true != hmlVarC.F(list) ? 2 : 4) | i : i;
        diih diihVar2 = diihVar;
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.F(diihVar2) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.F(fdapVar) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != hmlVarC.F(fdapVar2) ? 1024 : 2048;
        }
        int i3 = i2 | 24576;
        if ((196608 & i) == 0) {
            fdauVar2 = fdauVar;
            i3 |= true != hmlVarC.F(fdauVar2) ? 65536 : 131072;
        } else {
            fdauVar2 = fdauVar;
        }
        if ((74899 & i3) == 74898 && hmlVarC.I()) {
            hmlVarC.s();
            str2 = str;
        } else {
            hmlVarC.v(1849434622);
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            Object obj = hmk.a;
            if (objS == obj) {
                objS = new jfw();
                hmwVar.af(objS);
            }
            jfw jfwVar = (jfw) objS;
            hmwVar.ab();
            List list2 = (List) jfwVar.a;
            hmlVarC.v(-1682488105);
            int i4 = 0;
            if (list2 == null || list.size() >= list2.size()) {
                arrayList = list;
            } else if (list.isEmpty()) {
                int size = list2.size();
                arrayList = new ArrayList(size);
                for (int i5 = 0; i5 < size; i5++) {
                    arrayList.add(null);
                }
            } else {
                List listAq = fcva.aq(list2);
                final Set setAv = fcva.av(fcva.af(list2, fcva.av(list)));
                hmlVarC.v(5004770);
                boolean zF = hmlVarC.F(setAv);
                Object objS2 = hmwVar.S();
                if (zF || objS2 == obj) {
                    objS2 = new UnaryOperator() { // from class: diid
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj2) {
                            if (fcva.az(setAv, obj2)) {
                                return null;
                            }
                            return obj2;
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    };
                    hmwVar.af(objS2);
                }
                UnaryOperator unaryOperatorM181m = aky$$ExternalSyntheticApiModelOutline0.m181m(objS2);
                hmwVar.ab();
                List.EL.replaceAll(listAq, unaryOperatorM181m);
                arrayList = listAq;
            }
            hmwVar.ab();
            for (Object obj2 : arrayList) {
                int i6 = i4 + 1;
                Integer numValueOf = Integer.valueOf(i4);
                a(obj2, diihVar2, (dap) fdapVar.invoke(numValueOf), (dar) fdapVar2.invoke(numValueOf), "AnimatedListItemVisibilityAfterInitialComposition", fdauVar2, hmlVarC, 516208 & i3, 0);
                diihVar2 = diihVar;
                fdauVar2 = fdauVar;
                i4 = i6;
            }
            jfwVar.a = list;
            str2 = "AnimatedListItemVisibilityAfterInitialComposition";
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: diie
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj3, Object obj4) {
                    ((Integer) obj4).intValue();
                    java.util.List list3 = list;
                    diih diihVar3 = diihVar;
                    fdap fdapVar3 = fdapVar;
                    fdap fdapVar4 = fdapVar2;
                    String str3 = str2;
                    diig.b(list3, diihVar3, fdapVar3, fdapVar4, str3, fdauVar, (hml) obj3, hpy.a(i | 1));
                    return fctx.a;
                }
            };
        }
    }
}
