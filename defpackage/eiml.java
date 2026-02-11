package defpackage;

import android.util.SparseArray;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class eiml {
    public final eiii e;
    public final float f;
    public eies j;
    public eies k;
    private final SparseArray l;
    private final long[] m;
    private final boolean[] n;
    public final Map a = new HashMap();
    public final Set b = new HashSet();
    public final Map c = new HashMap();
    public final fegb d = (fegb) fegm.a.createBuilder();
    public long g = 0;
    public long h = Long.MAX_VALUE;
    public long i = Long.MIN_VALUE;
    private long o = 1;
    private long p = 2;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eiml(eiii eiiiVar, SparseArray sparseArray, float f) {
        this.e = eiiiVar;
        this.l = sparseArray;
        this.f = f;
        this.n = new boolean[eiiiVar.e.size()];
        this.m = new long[eiiiVar.e.size()];
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final long c(long j, evrj evrjVar, String str) {
        long j2 = this.o;
        this.o = 1 + j2;
        fegv fegvVar = (fegv) fegw.a.createBuilder();
        fegvVar.copyOnWrite();
        fegw fegwVar = (fegw) fegvVar.instance;
        fegwVar.b |= 2;
        fegwVar.d = j;
        fegvVar.copyOnWrite();
        fegw fegwVar2 = (fegw) fegvVar.instance;
        fegwVar2.b |= 1;
        fegwVar2.c = str;
        n(j2, evrjVar, (fegw) fegvVar.build());
        feje fejeVarM = m(j2);
        fejeVarM.copyOnWrite();
        fejf fejfVar = (fejf) fejeVarM.instance;
        fejf fejfVar2 = fejf.a;
        fejfVar.b |= 16;
        fejfVar.g = true;
        return j2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final long d(int i) {
        long[] jArr = this.m;
        long j = jArr[i];
        if (j != 0) {
            return j;
        }
        long j2 = this.o;
        this.o = 1 + j2;
        jArr[i] = j2;
        return j2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final long e(eies eiesVar) {
        return d(eiesVar.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static long f(eies eiesVar) {
        return ((eiesVar.f + eiesVar.h) * 1000000) + eiesVar.g + eiesVar.i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static long g(eies eiesVar) {
        return (eiesVar.f * 1000000) + eiesVar.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v4, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r5v2, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final eimk h(eies eiesVar) {
        boolean z;
        int i = eiesVar.e;
        if (i == -1) {
            return new eilv(0L, ejud.a);
        }
        boolean z2 = eiesVar.m;
        evtg evtgVar = this.e.e;
        do {
            if (i == -1) {
                break;
            }
            eies eiesVar2 = (eies) evtgVar.get(i);
            int iA = eier.a(eiesVar2.l);
            if (iA == 0) {
                iA = 1;
            }
            int i2 = iA - 1;
            if (i2 == 1) {
                z = true;
            } else {
                if (i2 != 2) {
                    if (i2 == 3) {
                        throw new AssertionError("Markers are not expected to be ancestors.");
                    }
                    throw new AssertionError("Invalid span kind for span: " + eiesVar2.d);
                }
                z2 = eiesVar2.m & z2;
                i = eiesVar2.e;
                z = false;
            }
        } while (!z);
        ejyb.a(((long) i) != -1);
        eies eiesVar3 = (eies) evtgVar.get(i);
        long jG = g(eiesVar3);
        long jG2 = g(eiesVar);
        if (jG <= jG2) {
            long jF = f(eiesVar3);
            if (jG2 <= jF) {
                int iA2 = eier.a(eiesVar.l);
                if (iA2 != 0 && iA2 == 2) {
                    long jF2 = f(eiesVar);
                    if (jG <= jF2 && jF2 <= jF) {
                        if (z2) {
                            return new eilv(e(eiesVar3), ejud.a);
                        }
                    }
                }
            }
        }
        evrj evrjVarJ = j(eiesVar);
        evrj evrjVarI = i(eiesVar3);
        if (evwy.a(evrjVarJ, evrjVarI) >= 0) {
            evrjVarJ = evrjVarI;
        }
        long jC = c(e(eiesVar3), evrjVarJ, String.valueOf(eiesVar.c).concat("-dispatch"));
        long jE = e(eiesVar3);
        evwy.h(evrjVarJ);
        return new eilv(jE, ejwi.j(new eilw(jC, eolp.b(eolp.c(evrjVarJ.b, 1000000000L), evrjVarJ.c))));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static evrj i(eies eiesVar) {
        return evwy.e(f(eiesVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static evrj j(eies eiesVar) {
        return k(eiesVar, 0L);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static evrj k(eies eiesVar, long j) {
        return evwy.e(g(eiesVar) + j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final fegw l(eies eiesVar, long j) {
        fegv fegvVar = (fegv) fegw.a.createBuilder();
        String str = eiesVar.c;
        fegvVar.copyOnWrite();
        fegw fegwVar = (fegw) fegvVar.instance;
        str.getClass();
        fegwVar.b |= 1;
        fegwVar.c = str;
        fegvVar.copyOnWrite();
        fegw fegwVar2 = (fegw) fegvVar.instance;
        fegwVar2.b |= 2;
        fegwVar2.d = j;
        ekhx ekhxVarA = eigw.a((eiez) this.l.get(eiesVar.d, eiey.a));
        if (ekhxVarA != null) {
            fegvVar.copyOnWrite();
            fegw fegwVar3 = (fegw) fegvVar.instance;
            evta evtaVar = fegwVar3.e;
            if (!evtaVar.c()) {
                fegwVar3.e = evsn.mutableCopy(evtaVar);
            }
            evpz.addAll(ekhxVarA, fegwVar3.e);
        }
        return (fegw) fegvVar.build();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final feje m(long j) {
        Map map = this.a;
        Long lValueOf = Long.valueOf(j);
        feje fejeVar = (feje) map.get(lValueOf);
        if (fejeVar != null) {
            return fejeVar;
        }
        feje fejeVar2 = (feje) fejf.a.createBuilder();
        fejeVar2.copyOnWrite();
        fejf fejfVar = (fejf) fejeVar2.instance;
        fejfVar.b |= 1;
        fejfVar.c = j;
        map.put(lValueOf, fejeVar2);
        return fejeVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void n(long j, evrj evrjVar, fegw fegwVar) {
        fegn fegnVar = (fegn) fegx.a.createBuilder();
        fegnVar.copyOnWrite();
        fegx fegxVar = (fegx) fegnVar.instance;
        fegxVar.b |= 1;
        fegxVar.e = j;
        fegnVar.copyOnWrite();
        fegx fegxVar2 = (fegx) fegnVar.instance;
        evrjVar.getClass();
        fegxVar2.f = evrjVar;
        fegxVar2.b |= 2;
        fego fegoVar = (fego) fegp.a.createBuilder();
        fegoVar.copyOnWrite();
        fegp fegpVar = (fegp) fegoVar.instance;
        fegwVar.getClass();
        fegpVar.c = fegwVar;
        fegpVar.b |= 1;
        fegnVar.copyOnWrite();
        fegx fegxVar3 = (fegx) fegnVar.instance;
        fegp fegpVar2 = (fegp) fegoVar.build();
        fegpVar2.getClass();
        fegxVar3.d = fegpVar2;
        fegxVar3.c = 5;
        this.d.a(fegnVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void o(eies eiesVar, long j, long j2, long j3, String str, long j4) {
        long jE = e(eiesVar);
        evrj evrjVarK = k(eiesVar, j4);
        fegq fegqVar = (fegq) fegs.a.createBuilder();
        fegw fegwVarL = l(eiesVar, j);
        fegqVar.copyOnWrite();
        fegs fegsVar = (fegs) fegqVar.instance;
        fegwVarL.getClass();
        fegsVar.c = fegwVarL;
        fegsVar.b |= 1;
        if (j2 != 0) {
            fegqVar.copyOnWrite();
            fegs fegsVar2 = (fegs) fegqVar.instance;
            fegsVar2.b |= 2;
            fegsVar2.d = j2;
        }
        if (j3 != 0 && str != null) {
            fegqVar.copyOnWrite();
            fegs fegsVar3 = (fegs) fegqVar.instance;
            fegsVar3.b |= 8;
            fegsVar3.e = str;
            fegqVar.copyOnWrite();
            fegs fegsVar4 = (fegs) fegqVar.instance;
            fegsVar4.b |= 32;
            fegsVar4.g = 1L;
            fegqVar.copyOnWrite();
            fegs fegsVar5 = (fegs) fegqVar.instance;
            fegsVar5.f = 3;
            fegsVar5.b |= 16;
        }
        fegb fegbVar = this.d;
        fegx fegxVar = fegx.a;
        fegn fegnVar = (fegn) fegxVar.createBuilder();
        fegnVar.copyOnWrite();
        fegx fegxVar2 = (fegx) fegnVar.instance;
        fegxVar2.b |= 1;
        fegxVar2.e = jE;
        fegnVar.copyOnWrite();
        fegx fegxVar3 = (fegx) fegnVar.instance;
        evrjVarK.getClass();
        fegxVar3.f = evrjVarK;
        fegxVar3.b |= 2;
        fegnVar.copyOnWrite();
        fegx fegxVar4 = (fegx) fegnVar.instance;
        fegs fegsVar6 = (fegs) fegqVar.build();
        fegsVar6.getClass();
        fegxVar4.d = fegsVar6;
        fegxVar4.c = 3;
        fegbVar.a(fegnVar);
        if ((eiesVar.b & 32) != 0) {
            if (eiesVar.h > 0 || eiesVar.i > 0) {
                evrjVarK = i(eiesVar);
            }
            fegt fegtVar = (fegt) fegu.a.createBuilder();
            if ((eiesVar.b & 128) != 0) {
                evrj evrjVarD = evwy.d(eiesVar.j);
                fegtVar.copyOnWrite();
                fegu feguVar = (fegu) fegtVar.instance;
                evrjVarD.getClass();
                feguVar.c = evrjVarD;
                feguVar.b |= 1;
            }
            fegn fegnVar2 = (fegn) fegxVar.createBuilder();
            fegnVar2.copyOnWrite();
            fegx fegxVar5 = (fegx) fegnVar2.instance;
            fegxVar5.b |= 1;
            fegxVar5.e = jE;
            fegnVar2.copyOnWrite();
            fegx fegxVar6 = (fegx) fegnVar2.instance;
            evrjVarK.getClass();
            fegxVar6.f = evrjVarK;
            fegxVar6.b |= 2;
            fegnVar2.copyOnWrite();
            fegx fegxVar7 = (fegx) fegnVar2.instance;
            fegu feguVar2 = (fegu) fegtVar.build();
            feguVar2.getClass();
            fegxVar7.d = feguVar2;
            fegxVar7.c = 4;
            fegbVar.a(fegnVar2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ejwi a(eies eiesVar) {
        eiev eievVarJ = eiez.j(eimf.a, (eiez) this.l.get(eiesVar.d, eiey.a));
        return eievVarJ.b() ? ((eime) eievVarJ.a()).a() : ejud.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v69, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0179  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(eies eiesVar) {
        long j;
        int iA;
        int iA2;
        long j2;
        long j3;
        ejwi ejwiVar;
        long j4;
        long j5;
        int i;
        int i2;
        boolean[] zArr = this.n;
        int i3 = eiesVar.d;
        if (zArr[i3]) {
            return;
        }
        int i4 = eiesVar.e;
        if (i4 > i3) {
            b((eies) this.e.e.get(i4));
        }
        int i5 = eiesVar.l;
        int iA3 = eier.a(i5);
        if (iA3 == 0) {
            iA3 = 1;
        }
        int i6 = iA3 - 1;
        boolean z = false;
        if (i6 == 1) {
            j = -1;
            int iA4 = eier.a(i5);
            ejwl.l((iA4 == 0 && iA4 == 2) || ((iA = eier.a(i5)) != 0 && iA == 4));
            iA2 = eier.a(eiesVar.l);
            if (iA2 != 0 && iA2 == 2) {
                z = true;
            }
            eilv eilvVar = (eilv) h(eiesVar);
            long j6 = eilvVar.a;
            if (eiesVar.k) {
                j3 = 1;
                j2 = 1;
            } else if (eiesVar.e == -1) {
                j3 = this.p;
                j2 = 1;
                this.p = j3 + 1;
            } else {
                j2 = 1;
                if (eilvVar.b.g()) {
                    j3 = this.p;
                    this.p = j3 + 1;
                } else {
                    j3 = 0;
                }
            }
            ejwiVar = eilvVar.b;
            if (ejwiVar.g()) {
                eilw eilwVar = (eilw) ejwiVar.c();
                long j7 = eilwVar.a;
                if (g(eiesVar) == eilwVar.b) {
                    j4 = j7;
                    z = true;
                    j5 = j2;
                    i = eiesVar.e;
                    i2 = 4;
                    if (i != -1) {
                        long jD = d(i);
                        if (jD != j4) {
                            feje fejeVarM = m(e(eiesVar));
                            fejeVarM.copyOnWrite();
                            fejf fejfVar = (fejf) fejeVarM.instance;
                            fejf fejfVar2 = fejf.a;
                            fejfVar.b |= 32;
                            fejfVar.h = jD;
                        }
                    }
                    if (z) {
                        n(e(eiesVar), j(eiesVar), l(eiesVar, j4));
                    } else {
                        o(eiesVar, j4, j3, 0L, null, j5);
                    }
                } else {
                    j4 = j7;
                    z = true;
                }
            } else {
                j4 = j6;
            }
            j5 = 0;
            i = eiesVar.e;
            i2 = 4;
            if (i != -1) {
            }
            if (z) {
            }
        } else if (i6 != 2) {
            if (i6 != 3) {
                throw new AssertionError("Invalid span kind for span: " + eiesVar.d);
            }
            j = -1;
            int iA42 = eier.a(i5);
            if (iA42 == 0) {
                ejwl.l((iA42 == 0 && iA42 == 2) || ((iA = eier.a(i5)) != 0 && iA == 4));
                iA2 = eier.a(eiesVar.l);
                if (iA2 != 0) {
                    z = true;
                }
                eilv eilvVar2 = (eilv) h(eiesVar);
                long j62 = eilvVar2.a;
                if (eiesVar.k) {
                }
                ejwiVar = eilvVar2.b;
                if (ejwiVar.g()) {
                }
                j5 = 0;
                i = eiesVar.e;
                i2 = 4;
                if (i != -1) {
                }
                if (z) {
                }
            } else {
                ejwl.l((iA42 == 0 && iA42 == 2) || ((iA = eier.a(i5)) != 0 && iA == 4));
                iA2 = eier.a(eiesVar.l);
                if (iA2 != 0) {
                }
                eilv eilvVar22 = (eilv) h(eiesVar);
                long j622 = eilvVar22.a;
                if (eiesVar.k) {
                }
                ejwiVar = eilvVar22.b;
                if (ejwiVar.g()) {
                }
                j5 = 0;
                i = eiesVar.e;
                i2 = 4;
                if (i != -1) {
                }
                if (z) {
                }
            }
        } else {
            int iA5 = eier.a(i5);
            if (iA5 != 0 && iA5 == 3) {
                z = true;
            }
            ejwl.l(z);
            eilv eilvVar3 = (eilv) h(eiesVar);
            ejwi ejwiVar2 = eilvVar3.b;
            long jC = ejwiVar2.g() ? ((eilw) ejwiVar2.c()).a : c(eilvVar3.a, j(eiesVar), String.valueOf(eiesVar.c).concat("-start"));
            feje fejeVarM2 = m(e(eiesVar));
            long jD2 = d(eiesVar.e);
            fejeVarM2.copyOnWrite();
            fejf fejfVar3 = (fejf) fejeVarM2.instance;
            fejf fejfVar4 = fejf.a;
            fejfVar3.b |= 32;
            fejfVar3.h = jD2;
            long j8 = this.p;
            this.p = 1 + j8;
            j = -1;
            o(eiesVar, jC, j8, 1L, "Intervals", 0L);
            i2 = 4;
        }
        ejwi ejwiVarA = a(eiesVar);
        if (ejwiVarA.g()) {
            feje fejeVarM3 = m(e(eiesVar));
            feeg feegVar = (feeg) ejwiVarA.c();
            fejeVarM3.copyOnWrite();
            fejf fejfVar5 = (fejf) fejeVarM3.instance;
            fejf fejfVar6 = fejf.a;
            fejfVar5.d = feegVar;
            fejfVar5.b |= 2;
        }
        if (eiesVar.e == j) {
            this.j = eiesVar;
        } else if (this.k == null) {
            eiev eievVarJ = eiez.j(eimf.a, (eiez) this.l.get(eiesVar.d, eiey.a));
            if (eievVarJ.b() && ((eime) eievVarJ.a()).b()) {
                this.k = eiesVar;
                feje fejeVarM4 = m(e(eiesVar));
                fejeVarM4.copyOnWrite();
                fejf fejfVar7 = (fejf) fejeVarM4.instance;
                fejf fejfVar8 = fejf.a;
                fejfVar7.b |= i2;
                fejfVar7.e = true;
            }
        }
        if ((eiesVar.b & 256) != 0) {
            feje fejeVarM5 = m(e(eiesVar));
            boolean z2 = eiesVar.k;
            fejeVarM5.copyOnWrite();
            fejf fejfVar9 = (fejf) fejeVarM5.instance;
            fejf fejfVar10 = fejf.a;
            fejfVar9.b |= 8;
            fejfVar9.f = z2;
        }
        long jG = g(eiesVar);
        long jF = f(eiesVar);
        if (jG < this.h) {
            this.h = jG;
        }
        if (jF > this.i) {
            this.i = jF;
        }
        long j9 = eiesVar.f + eiesVar.h;
        if (j9 > this.g) {
            this.g = j9;
        }
        SparseArray sparseArray = this.l;
        eiew eiewVar = dzeg.a;
        int i7 = eiesVar.d;
        eiez eiezVar = eiey.a;
        eiev eievVarJ2 = eiez.j(eiewVar, (eiez) sparseArray.get(i7, eiezVar));
        if (eievVarJ2.b()) {
            this.b.add((Long) eievVarJ2.a());
        }
        eiev eievVarJ3 = eiez.j(dzeg.b, (eiez) sparseArray.get(eiesVar.d, eiezVar));
        if (eievVarJ3.b()) {
            this.c.put(Long.valueOf(e(eiesVar)), (Long) eievVarJ3.a());
        }
        zArr[eiesVar.d] = true;
    }
}
