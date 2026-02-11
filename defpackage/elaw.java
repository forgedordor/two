package defpackage;

import j$.util.function.Consumer$CC;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class elaw implements Serializable {
    public static final double a;
    private static final long serialVersionUID = 1;
    protected final elaa b;
    protected final List c;
    public volatile boolean d;
    private List e;
    private int f;
    private final List g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        double d = ekxv.a + 4.996003610813204E-16d;
        a = d + d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public elaw() {
        elaa elaaVar = new elaa();
        int i = ekgb.d;
        this.e = ekoe.a;
        this.f = 0;
        this.g = new ArrayList();
        this.d = true;
        this.b = elaaVar;
        this.c = new ArrayList();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static final List b(int i) {
        return i < 256 ? new elav(i) : new elau(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:143:0x035a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static void e(ekyi ekyiVar, List list, ekzy ekzyVar) {
        int i;
        ekzz ekzzVar;
        elat elagVar;
        elat elaeVar;
        elat elalVar;
        ekxf ekxfVar;
        int i2;
        ekyi ekyiVar2 = ekyiVar;
        if (list.isEmpty() && ekzyVar.b.e == 0) {
            return;
        }
        int size = list.size();
        elaa elaaVar = ekzyVar.a;
        int i3 = elaaVar.a;
        if (size > 10) {
            double d = elaaVar.b;
            int size2 = list.size();
            ekzz ekzzVar2 = ekzyVar.b;
            int iMax = Math.max(10, (int) ((size2 + ekzzVar2.e) * 0.2d));
            Iterator it = list.iterator();
            int i4 = 0;
            while (it.hasNext()) {
                i4 += ekyiVar2.f < ((ekzv) it.next()).a.c ? 1 : 0;
                if (i4 > iMax) {
                    int size3 = list.size();
                    List listB = b(size3);
                    List listB2 = b(size3);
                    List listB3 = b(size3);
                    List listB4 = b(size3);
                    ekgb ekgbVarU = ekgb.u(listB, listB2, listB3, listB4);
                    int i5 = ekzyVar.d.a;
                    ekxf ekxfVarA = ekyiVar2.a();
                    int i6 = 0;
                    while (i6 < size3) {
                        ekzv ekzvVar = (ekzv) list.get(i6);
                        ekxf ekxfVar2 = ekzvVar.b;
                        ekxe ekxeVar = ekxfVar2.a;
                        int i7 = size3;
                        ekxe ekxeVar2 = ekxfVarA.a;
                        ekgb ekgbVar = ekgbVarU;
                        int i8 = i5;
                        if (ekxeVar.b <= ekxeVar2.a) {
                            i(ekzvVar, ekxfVarA.b, listB, listB2, ekzyVar.d);
                        } else {
                            double d2 = ekxeVar.a;
                            double d3 = ekxeVar2.b;
                            if (d2 >= d3) {
                                i(ekzvVar, ekxfVarA.b, listB3, listB4, ekzyVar.d);
                            } else {
                                ekxe ekxeVar3 = ekxfVar2.b;
                                ekxe ekxeVar4 = ekxfVarA.b;
                                ekxfVar = ekxfVarA;
                                i2 = i6;
                                if (ekxeVar3.b <= ekxeVar4.a) {
                                    listB.add(f(ekzvVar, true, d3, ekzyVar.d));
                                    listB3.add(f(ekzvVar, false, ekxeVar2.a, ekzyVar.d));
                                } else if (ekxeVar3.a >= ekxeVar4.b) {
                                    listB2.add(f(ekzvVar, true, d3, ekzyVar.d));
                                    listB4.add(f(ekzvVar, false, ekxeVar2.a, ekzyVar.d));
                                } else {
                                    i(f(ekzvVar, true, d3, ekzyVar.d), ekxeVar4, listB, listB2, ekzyVar.d);
                                    i(f(ekzvVar, false, ekxeVar2.a, ekzyVar.d), ekxeVar4, listB3, listB4, ekzyVar.d);
                                }
                                i6 = i2 + 1;
                                size3 = i7;
                                ekgbVarU = ekgbVar;
                                i5 = i8;
                                ekxfVarA = ekxfVar;
                            }
                        }
                        ekxfVar = ekxfVarA;
                        i2 = i6;
                        i6 = i2 + 1;
                        size3 = i7;
                        ekgbVarU = ekgbVar;
                        i5 = i8;
                        ekxfVarA = ekxfVar;
                    }
                    ekgb ekgbVar2 = ekgbVarU;
                    int i9 = i5;
                    int i10 = 0;
                    while (i10 < 4) {
                        int i11 = ekyiVar2.e;
                        ekgb ekgbVar3 = ekgbVar2;
                        List list2 = (List) ekgbVar3.get(ekxm.a(i11, i10));
                        if (!list2.isEmpty() || ekzzVar2.e > 0) {
                            int iA = ekxm.a(i11, i10);
                            e(new ekyi(ekyiVar2, i10, iA >> 1, iA & 1), list2, ekzyVar);
                        }
                        i10++;
                        ekgbVar2 = ekgbVar3;
                    }
                    ekzyVar.d.a = i9;
                    return;
                }
            }
        }
        ekzz ekzzVar3 = ekzyVar.b;
        int i12 = 2;
        if (ekzzVar3.a && !list.isEmpty()) {
            ekxp ekxpVar = ekyiVar2.a;
            if (ekxpVar.y().d != ekzzVar3.c.d) {
                int i13 = ekyiVar2.c;
                int i14 = ekyiVar2.d;
                if ((ekyiVar2.e & 2) != 0) {
                    int iG = ekxp.g(ekyiVar2.f);
                    i13 += iG;
                    i14 += iG;
                }
                long j = i14;
                long j2 = i13;
                ekzzVar3.b = ekyj.m(ekzf.h(ekxpVar.b(), j2 + j2, j + j));
            }
            int i15 = ekyiVar2.f;
            int i16 = ekyiVar2.c;
            int i17 = ekyiVar2.d;
            int iB = ekxpVar.b();
            long j3 = i17;
            long j4 = i16;
            long jG = ekxp.g(i15);
            ekzzVar3.a(ekyj.m(ekzf.h(iB, j4 + j4 + jG, j3 + j3 + jG)));
            k(list, ekzyVar);
        }
        ekxp ekxpVar2 = ekyiVar2.a;
        int size4 = list.size();
        int size5 = ekzyVar.e.size();
        ekxp ekxpVar3 = ekxpVar2;
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        while (true) {
            if (i20 >= size4 && i18 >= ekzzVar3.e) {
                break;
            }
            int i21 = i20 < size4 ? ((ekzv) list.get(i20)).a.a : size5;
            int i22 = i18 < ekzzVar3.e ? ekzzVar3.d[i18] : size5;
            if (i22 < i21) {
                i18++;
                elaeVar = ekxpVar3 != null ? new elab(i22, ekxpVar3.d) : new elac(i22);
                ekzzVar = ekzzVar3;
                i = size4;
            } else {
                int i23 = i20;
                while (i23 < size4 && ((ekzv) list.get(i23)).a.a == i21) {
                    i23++;
                }
                int i24 = i23 - i20;
                if (i24 == 1) {
                    int i25 = ((ekzv) list.get(i20)).a.b;
                    i = size4;
                    if (ekxpVar3 != null) {
                        long j5 = ekxpVar3.d;
                        elaeVar = i22 == i21 ? new elao(i21, i25, j5) : new elap(i21, i25, j5);
                        ekzzVar = ekzzVar3;
                        if (i22 == i21) {
                            i18++;
                        }
                        i20 = i23;
                    } else {
                        elagVar = i22 == i21 ? new elaq(i21, i25) : new elar(i21, i25);
                        ekzzVar = ekzzVar3;
                        elaeVar = elagVar;
                        if (i22 == i21) {
                        }
                        i20 = i23;
                    }
                } else {
                    i = size4;
                    int i26 = ((ekzv) list.get(i20)).a.b;
                    int i27 = 1;
                    while (true) {
                        if (i27 < i24) {
                            ekzzVar = ekzzVar3;
                            if (i26 + i27 != ((ekzv) list.get(i20 + i27)).a.b) {
                                int[] iArr = new int[i24];
                                for (int i28 = 0; i28 < i24; i28++) {
                                    iArr[i28] = ((ekzv) list.get(i28 + i20)).a.b;
                                }
                                if (ekxpVar3 != null) {
                                    long j6 = ekxpVar3.d;
                                    elalVar = i22 == i21 ? new elaj(i21, iArr, j6) : new elak(i21, iArr, j6);
                                } else {
                                    elalVar = i22 == i21 ? new elal(i21, iArr) : new elam(i21, iArr);
                                }
                                elaeVar = elalVar;
                            } else {
                                i27++;
                                ekzzVar3 = ekzzVar;
                            }
                        } else {
                            ekzzVar = ekzzVar3;
                            if (ekxpVar3 != null) {
                                long j7 = ekxpVar3.d;
                                elaeVar = i22 == i21 ? new elae(i21, i26, i24, j7) : new elaf(i21, i26, i24, j7);
                            } else {
                                elagVar = i22 == i21 ? new elag(i21, i26, i24) : new elah(i21, i26, i24);
                            }
                        }
                    }
                    if (i22 == i21) {
                    }
                    i20 = i23;
                }
            }
            ekzyVar.c[i19] = elaeVar;
            ekxpVar3 = null;
            ekyiVar2 = ekyiVar;
            i19++;
            size4 = i;
            ekzzVar3 = ekzzVar;
            i12 = 2;
        }
        Consumer consumer = ekzyVar.f;
        elat[] elatVarArr = ekzyVar.c;
        consumer.z(i19 != 1 ? i19 != i12 ? new ekzt((elat[]) Arrays.copyOf(elatVarArr, i19)) : new ekzs(elatVarArr[0], elatVarArr[1]) : elatVarArr[0]);
        if (!ekzzVar3.a || list.isEmpty()) {
            return;
        }
        int i29 = ekyiVar2.c;
        int i30 = ekyiVar2.d;
        int i31 = ekyiVar2.f;
        int i32 = ekyiVar2.e;
        int iG2 = ekxp.g(i31);
        if (i32 == 0 || i32 == 3) {
            i29 += iG2;
        } else {
            i30 += iG2;
        }
        long j8 = i30;
        long j9 = i29;
        ekzzVar3.a(ekyj.m(ekzf.h(ekxpVar2.b(), j9 + j9, j8 + j8)));
        k(list, ekzyVar);
        ekzzVar3.c = ekxpVar2.x().v();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static ekzv f(ekzv ekzvVar, boolean z, double d, ekzw ekzwVar) {
        if (z ? ekzvVar.b.a.b <= d : ekzvVar.b.a.a >= d) {
            return ekzvVar;
        }
        ekzx ekzxVar = ekzvVar.a;
        ekxe ekxeVar = ekzvVar.b.b;
        double d2 = ekzxVar.d;
        double d3 = ekzxVar.f;
        double d4 = ekzxVar.e;
        double d5 = ekzxVar.g;
        return h(ekzvVar, z, d, (((d2 > d3 ? 1 : (d2 == d3 ? 0 : -1)) > 0) != ((d4 > d5 ? 1 : (d4 == d5 ? 0 : -1)) > 0)) ^ z, ekxeVar.a(ekxv.b(d, d2, d3, d4, d5)), ekzwVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static ekzv g(ekzv ekzvVar, boolean z, double d, ekzw ekzwVar) {
        if (z ? ekzvVar.b.b.b <= d : ekzvVar.b.b.a >= d) {
            return ekzvVar;
        }
        ekzx ekzxVar = ekzvVar.a;
        ekxe ekxeVar = ekzvVar.b.a;
        double d2 = ekzxVar.e;
        double d3 = ekzxVar.g;
        double d4 = ekzxVar.d;
        double d5 = ekzxVar.f;
        return h(ekzvVar, (((d4 > d5 ? 1 : (d4 == d5 ? 0 : -1)) > 0) != ((d2 > d3 ? 1 : (d2 == d3 ? 0 : -1)) > 0)) ^ z, ekxeVar.a(ekxv.b(d, d2, d3, d4, d5)), z, d, ekzwVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static ekzv h(ekzv ekzvVar, boolean z, double d, boolean z2, double d2, ekzw ekzwVar) {
        List list = ekzwVar.b;
        if (ekzwVar.a == list.size()) {
            list.add(new ekzv());
        }
        int i = ekzwVar.a;
        ekzwVar.a = i + 1;
        ekzv ekzvVar2 = (ekzv) list.get(i);
        ekzvVar2.a = ekzvVar.a;
        if (z) {
            ekzvVar2.b.a.e(ekzvVar.b.a.a, d);
        } else {
            ekzvVar2.b.a.e(d, ekzvVar.b.a.b);
        }
        if (z2) {
            ekzvVar2.b.b.e(ekzvVar.b.b.a, d2);
            return ekzvVar2;
        }
        ekzvVar2.b.b.e(d2, ekzvVar.b.b.b);
        return ekzvVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void i(ekzv ekzvVar, ekxe ekxeVar, List list, List list2, ekzw ekzwVar) {
        ekxe ekxeVar2 = ekzvVar.b.b;
        if (ekxeVar2.b <= ekxeVar.a) {
            list.add(ekzvVar);
            return;
        }
        double d = ekxeVar2.a;
        double d2 = ekxeVar.b;
        if (d >= d2) {
            list2.add(ekzvVar);
        } else {
            list.add(g(ekzvVar, true, d2, ekzwVar));
            list2.add(g(ekzvVar, false, ekxeVar.a, ekzwVar));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void j(ekxp ekxpVar, ekxp ekxpVar2, ekzy ekzyVar) {
        if (ekzyVar.b.e > 0) {
            ekxq ekxqVar = new ekxq();
            ekxqVar.a.clear();
            while (ekxpVar.compareTo(ekxpVar2) < 0) {
                long j = ekxpVar.d;
                long jN = j;
                while (!ekxp.F(jN) && ekxp.p(ekxp.n(jN)) == j && ekxp.M(ekxp.o(ekxp.n(jN)), ekxpVar2.d)) {
                    jN = ekxp.n(jN);
                }
                ekxp ekxpVar3 = new ekxp(jN);
                ekxqVar.a.add(ekxpVar3);
                ekxpVar = ekxpVar3.x().v();
            }
            int i = ekgb.d;
            ekgb ekgbVar = ekoe.a;
            for (int i2 = 0; i2 < ekxqVar.b(); i2++) {
                e(new ekyi((ekxp) ekxqVar.a.get(i2), a), ekgbVar, ekzyVar);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void k(List list, ekzy ekzyVar) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ekzx ekzxVar = ((ekzv) it.next()).a;
            List list2 = ekzyVar.e;
            int i = ekzxVar.a;
            ((ekzq) list2.get(i)).p();
            ekzyVar.b.b(i, ekzxVar.h, ekzxVar.i);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Duplicate block (B:48:0x0151) to fix multi-entry loop: BACK_EDGE: B:48:0x0151 -> B:49:0x0153 */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0155 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0122 A[Catch: all -> 0x0167, TryCatch #1 {all -> 0x0167, blocks: (B:25:0x0082, B:28:0x0096, B:30:0x00ac, B:32:0x00c4, B:34:0x00de, B:36:0x00e8, B:38:0x00f2, B:40:0x00fc, B:50:0x0155, B:44:0x0122, B:46:0x0138, B:48:0x0151, B:51:0x015f, B:56:0x0171, B:57:0x0183, B:63:0x01a0, B:100:0x0329, B:69:0x01b8, B:75:0x0211, B:99:0x0326, B:78:0x0220, B:91:0x0273, B:93:0x02e0, B:96:0x02f5, B:98:0x02ff, B:94:0x02e3, B:86:0x023f, B:88:0x025b, B:95:0x02f2, B:101:0x0338), top: B:113:0x0082 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01c3 A[Catch: all -> 0x0349, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0349, blocks: (B:59:0x0189, B:65:0x01ac, B:72:0x01c3, B:80:0x0228, B:82:0x0232, B:84:0x023a), top: B:115:0x0189 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0220 A[Catch: all -> 0x0167, TRY_LEAVE, TryCatch #1 {all -> 0x0167, blocks: (B:25:0x0082, B:28:0x0096, B:30:0x00ac, B:32:0x00c4, B:34:0x00de, B:36:0x00e8, B:38:0x00f2, B:40:0x00fc, B:50:0x0155, B:44:0x0122, B:46:0x0138, B:48:0x0151, B:51:0x015f, B:56:0x0171, B:57:0x0183, B:63:0x01a0, B:100:0x0329, B:69:0x01b8, B:75:0x0211, B:99:0x0326, B:78:0x0220, B:91:0x0273, B:93:0x02e0, B:96:0x02f5, B:98:0x02ff, B:94:0x02e3, B:86:0x023f, B:88:0x025b, B:95:0x02f2, B:101:0x0338), top: B:113:0x0082 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02e0 A[Catch: all -> 0x0167, TryCatch #1 {all -> 0x0167, blocks: (B:25:0x0082, B:28:0x0096, B:30:0x00ac, B:32:0x00c4, B:34:0x00de, B:36:0x00e8, B:38:0x00f2, B:40:0x00fc, B:50:0x0155, B:44:0x0122, B:46:0x0138, B:48:0x0151, B:51:0x015f, B:56:0x0171, B:57:0x0183, B:63:0x01a0, B:100:0x0329, B:69:0x01b8, B:75:0x0211, B:99:0x0326, B:78:0x0220, B:91:0x0273, B:93:0x02e0, B:96:0x02f5, B:98:0x02ff, B:94:0x02e3, B:86:0x023f, B:88:0x025b, B:95:0x02f2, B:101:0x0338), top: B:113:0x0082 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02e3 A[Catch: all -> 0x0167, TryCatch #1 {all -> 0x0167, blocks: (B:25:0x0082, B:28:0x0096, B:30:0x00ac, B:32:0x00c4, B:34:0x00de, B:36:0x00e8, B:38:0x00f2, B:40:0x00fc, B:50:0x0155, B:44:0x0122, B:46:0x0138, B:48:0x0151, B:51:0x015f, B:56:0x0171, B:57:0x0183, B:63:0x01a0, B:100:0x0329, B:69:0x01b8, B:75:0x0211, B:99:0x0326, B:78:0x0220, B:91:0x0273, B:93:0x02e0, B:96:0x02f5, B:98:0x02ff, B:94:0x02e3, B:86:0x023f, B:88:0x025b, B:95:0x02f2, B:101:0x0338), top: B:113:0x0082 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02ff A[Catch: all -> 0x0167, TryCatch #1 {all -> 0x0167, blocks: (B:25:0x0082, B:28:0x0096, B:30:0x00ac, B:32:0x00c4, B:34:0x00de, B:36:0x00e8, B:38:0x00f2, B:40:0x00fc, B:50:0x0155, B:44:0x0122, B:46:0x0138, B:48:0x0151, B:51:0x015f, B:56:0x0171, B:57:0x0183, B:63:0x01a0, B:100:0x0329, B:69:0x01b8, B:75:0x0211, B:99:0x0326, B:78:0x0220, B:91:0x0273, B:93:0x02e0, B:96:0x02f5, B:98:0x02ff, B:94:0x02e3, B:86:0x023f, B:88:0x025b, B:95:0x02f2, B:101:0x0338), top: B:113:0x0082 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ekya a() throws Throwable {
        List list;
        boolean z;
        int i;
        List list2;
        int i2;
        ekzz ekzzVar;
        boolean z2;
        ekxp ekxpVar;
        ekxp ekxpVarW;
        int i3;
        ekzp ekzpVar;
        int i4;
        int i5;
        int i6;
        elaw elawVar = this;
        if (!elawVar.d) {
            synchronized (this) {
                try {
                } catch (Throwable th) {
                    th = th;
                }
                if (!elawVar.d) {
                    ejwl.m(elawVar.e.isEmpty(), "Incremental updates not supported yet");
                    int i7 = elawVar.f;
                    int i8 = 0;
                    int iC = 0;
                    while (true) {
                        list = elawVar.c;
                        if (i7 >= list.size()) {
                            break;
                        }
                        iC += ((ekzq) list.get(i7)).c();
                        i7++;
                    }
                    elaa elaaVar = elawVar.b;
                    elawVar.e = b(((iC * 3) / 10) / 4);
                    int i9 = 6;
                    List listB = b(6);
                    for (int i10 = 0; i10 < 6; i10++) {
                        listB.add(b(iC));
                    }
                    ekzy ekzyVar = new ekzy();
                    int size = list.size() - elawVar.f;
                    ekzz ekzzVar2 = ekzyVar.b;
                    int[] iArr = ekzzVar2.d;
                    if (size > iArr.length) {
                        ekzzVar2.d = Arrays.copyOf(iArr, size);
                    }
                    ekzzVar2.a = false;
                    ekzzVar2.e = 0;
                    if (size > ekzyVar.c.length) {
                        ekzyVar.c = new elat[size];
                    }
                    int i11 = elawVar.f;
                    while (true) {
                        z = true;
                        if (i11 >= list.size()) {
                            break;
                        }
                        try {
                            ekzq ekzqVar = (ekzq) list.get(i11);
                            ekzqVar.p();
                            ekzzVar2.a = true;
                            if (ekzqVar.j()) {
                                ekzzVar2.c(i11);
                            }
                            int iC2 = ekzqVar.c();
                            ekzp ekzpVar2 = new ekzp();
                            ekxg ekxgVar = new ekxg();
                            ekxg ekxgVar2 = new ekxg();
                            int i12 = i8;
                            while (i12 < iC2) {
                                ekzqVar.e(i12, ekzpVar2);
                                ekzzVar2.b(i11, ekzpVar2.a, ekzpVar2.b);
                                int iF = ekzf.f(ekzpVar2.a);
                                if (iF == ekzf.f(ekzpVar2.b)) {
                                    ekzf.o(iF, ekzpVar2.a, ekxgVar);
                                    ekzf.o(iF, ekzpVar2.b, ekxgVar2);
                                    double d = 1.0d - a;
                                    if (Math.abs(ekxgVar.a) > d || Math.abs(ekxgVar.b) > d || Math.abs(ekxgVar2.a) > d || Math.abs(ekxgVar2.b) > d) {
                                        i3 = iC2;
                                        ekzpVar = ekzpVar2;
                                        i4 = i12;
                                        i6 = 0;
                                        i5 = 6;
                                        if (i6 < i5) {
                                            ekxg ekxgVar3 = ekxgVar2;
                                            ekxg ekxgVar4 = ekxgVar;
                                            int i13 = i6;
                                            boolean zD = ekxv.d(ekzpVar.a, ekzpVar.b, i13, a, ekxgVar4, ekxgVar3);
                                            ekxgVar = ekxgVar4;
                                            ekxgVar2 = ekxgVar3;
                                            if (zD) {
                                                ((List) listB.get(i13)).add(new ekzx(i11, i4, ekzpVar.a, ekzpVar.b, ekxgVar, ekxgVar2));
                                                i6 = i13 + 1;
                                            } else {
                                                i6 = i13 + 1;
                                            }
                                            i5 = 6;
                                            if (i6 < i5) {
                                                i12 = i4 + 1;
                                                iC2 = i3;
                                                ekzpVar2 = ekzpVar;
                                                i9 = 6;
                                            }
                                        }
                                    } else {
                                        List list3 = (List) listB.get(iF);
                                        i3 = iC2;
                                        int i14 = i12;
                                        ekyj ekyjVar = ekzpVar2.a;
                                        ekyj ekyjVar2 = ekzpVar2.b;
                                        ekzp ekzpVar3 = ekzpVar2;
                                        i4 = i14;
                                        ekzpVar = ekzpVar3;
                                        list3.add(new ekzx(i11, i4, ekyjVar, ekyjVar2, ekxgVar, ekxgVar2));
                                        i12 = i4 + 1;
                                        iC2 = i3;
                                        ekzpVar2 = ekzpVar;
                                        i9 = 6;
                                    }
                                } else {
                                    i3 = iC2;
                                    ekzpVar = ekzpVar2;
                                    i4 = i12;
                                    i5 = i9;
                                    i6 = 0;
                                    if (i6 < i5) {
                                    }
                                }
                            }
                            i11++;
                            i9 = 6;
                            i8 = 0;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                        th = th2;
                        throw th;
                    }
                    int i15 = 0;
                    int iMax = 0;
                    for (int i16 = i9; i15 < i16; i16 = 6) {
                        iMax = Math.max(iMax, ((List) listB.get(i15)).size());
                        i15++;
                    }
                    ekzyVar.a = elaaVar;
                    ekzyVar.e = list;
                    elaw elawVar2 = this;
                    try {
                        final List list4 = elawVar2.e;
                        list4.getClass();
                        ekzyVar.f = new Consumer() { // from class: ekzr
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Consumer
                            /* renamed from: accept */
                            public final void z(Object obj) {
                                list4.add((ekzu) obj);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                return Consumer$CC.$default$andThen(this, consumer);
                            }
                        };
                        ekzyVar.d = new ekzw(iMax);
                        int i17 = 0;
                        while (i17 < 6) {
                            List list5 = (List) listB.get(i17);
                            int size2 = list5.size();
                            if (size2 != 0) {
                                List listB2 = b(size2);
                                ekxf ekxfVarA = ekxf.a();
                                i = 0;
                                while (i < size2) {
                                }
                                list2 = list;
                                i2 = size2;
                                ekzzVar = ekzzVar2;
                                z2 = z;
                                List list6 = listB2;
                                ekxp ekxpVarR = ekxp.r(i17);
                                double d2 = a;
                                ekyi ekyiVar = new ekyi(ekxpVarR, d2);
                                if (i2 <= 0) {
                                }
                                e(ekyiVar, list6, ekzyVar);
                            } else if (ekzzVar2.e == 0) {
                                list2 = list;
                                ekzzVar = ekzzVar2;
                                z2 = z;
                            } else {
                                size2 = 0;
                                List listB22 = b(size2);
                                ekxf ekxfVarA2 = ekxf.a();
                                i = 0;
                                while (i < size2) {
                                    ekzx ekzxVar = (ekzx) list5.get(i);
                                    ekzv ekzvVar = new ekzv();
                                    ekzvVar.a = ekzxVar;
                                    ekxf ekxfVar = ekzvVar.b;
                                    ekxe ekxeVar = ekxfVar.a;
                                    boolean z3 = z;
                                    List list7 = listB22;
                                    List list8 = list;
                                    List list9 = list5;
                                    ekxeVar.d(ekzxVar.d, ekzxVar.f);
                                    ekxe ekxeVar2 = ekxfVar.b;
                                    int i18 = size2;
                                    ekzz ekzzVar3 = ekzzVar2;
                                    ekxeVar2.d(ekzxVar.e, ekzxVar.g);
                                    list7.add(ekzvVar);
                                    ekxfVarA2.a.f(ekxeVar);
                                    ekxfVarA2.b.f(ekxeVar2);
                                    i++;
                                    ekzzVar2 = ekzzVar3;
                                    listB22 = list7;
                                    size2 = i18;
                                    z = z3;
                                    list = list8;
                                    list5 = list9;
                                }
                                list2 = list;
                                i2 = size2;
                                ekzzVar = ekzzVar2;
                                z2 = z;
                                List list62 = listB22;
                                ekxp ekxpVarR2 = ekxp.r(i17);
                                double d22 = a;
                                ekyi ekyiVar2 = new ekyi(ekxpVarR2, d22);
                                if (i2 <= 0) {
                                    int i19 = ekyiVar2.f;
                                    int iG = ekxp.g(i19);
                                    if (i19 == 0) {
                                        if (ekxfVarA2.a.g(0.0d) || ekxfVarA2.b.g(0.0d)) {
                                            ekxpVarW = ekyiVar2.a;
                                            ekxpVar = ekxpVarR2;
                                        } else {
                                            ekxf ekxfVarB = ekxfVarA2.b(ekyiVar2.b + 3.3306690738754696E-16d);
                                            int i20 = ekyiVar2.c;
                                            ekxe ekxeVar3 = ekxfVarB.a;
                                            ekxpVar = ekxpVarR2;
                                            int iMax2 = Math.max(i20, ekzf.e(ekzf.d(ekxeVar3.a)));
                                            int i21 = ekyiVar2.d;
                                            ekxe ekxeVar4 = ekxfVarB.b;
                                            int iMax3 = Math.max(i21, ekzf.e(ekzf.d(ekxeVar4.a)));
                                            int iMin = (Math.min((i21 + iG) - 1, ekzf.e(ekzf.d(ekxeVar4.b))) ^ iMax3) | (iMax2 ^ Math.min((i20 + iG) - 1, ekzf.e(ekzf.d(ekxeVar3.b))));
                                            int iNumberOfLeadingZeros = 30 - (63 - Long.numberOfLeadingZeros((iMin + iMin) + 1));
                                            ekxpVarW = iNumberOfLeadingZeros > i19 ? ekyiVar2.a : ekxp.s(ekyiVar2.a.b(), iMax2, iMax3).w(iNumberOfLeadingZeros);
                                        }
                                        if (ekxpVarW.d != ekyiVar2.a.d) {
                                            j(ekxpVar.y(), ekxpVarW.y(), ekzyVar);
                                            e(new ekyi(ekxpVarW, d22), list62, ekzyVar);
                                            j(ekxpVarW.x().v(), ekxpVar.x().v(), ekzyVar);
                                        }
                                    } else {
                                        ekxe ekxeVar5 = ekxfVarA2.a;
                                        long j = ekyiVar2.c;
                                        long j2 = iG;
                                        if (!ekxeVar5.g(ekzf.c(ekzf.b(j + j + j2)))) {
                                            ekxe ekxeVar6 = ekxfVarA2.b;
                                            long j3 = ekyiVar2.d;
                                            if (ekxeVar6.g(ekzf.c(ekzf.b(j3 + j3 + j2)))) {
                                            }
                                            ekxf ekxfVarB2 = ekxfVarA2.b(ekyiVar2.b + 3.3306690738754696E-16d);
                                            int i202 = ekyiVar2.c;
                                            ekxe ekxeVar32 = ekxfVarB2.a;
                                            ekxpVar = ekxpVarR2;
                                            int iMax22 = Math.max(i202, ekzf.e(ekzf.d(ekxeVar32.a)));
                                            int i212 = ekyiVar2.d;
                                            ekxe ekxeVar42 = ekxfVarB2.b;
                                            int iMax32 = Math.max(i212, ekzf.e(ekzf.d(ekxeVar42.a)));
                                            int iMin2 = (Math.min((i212 + iG) - 1, ekzf.e(ekzf.d(ekxeVar42.b))) ^ iMax32) | (iMax22 ^ Math.min((i202 + iG) - 1, ekzf.e(ekzf.d(ekxeVar32.b))));
                                            int iNumberOfLeadingZeros2 = 30 - (63 - Long.numberOfLeadingZeros((iMin2 + iMin2) + 1));
                                            if (iNumberOfLeadingZeros2 > i19) {
                                            }
                                            if (ekxpVarW.d != ekyiVar2.a.d) {
                                            }
                                        }
                                        ekxpVar = ekxpVarR2;
                                        ekxpVarW = ekyiVar2.a;
                                        if (ekxpVarW.d != ekyiVar2.a.d) {
                                        }
                                    }
                                }
                                e(ekyiVar2, list62, ekzyVar);
                            }
                            listB.set(i17, null);
                            i17++;
                            elawVar2 = this;
                            ekzzVar2 = ekzzVar;
                            z = z2;
                            list = list2;
                        }
                        boolean z4 = z;
                        elawVar = this;
                        elawVar.f = list.size();
                        elawVar.d = z4;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
            }
        }
        return new ekya(elawVar.e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(ekzq ekzqVar) {
        this.c.add(ekzqVar);
        this.d = false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d() {
        int i = ekgb.d;
        this.e = ekoe.a;
        this.g.clear();
        this.c.clear();
        this.d = false;
        this.f = 0;
    }
}
