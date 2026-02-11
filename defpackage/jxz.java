package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class jxz {
    public static final long a = kjm.c(14);
    public static final long b = kjm.c(0);
    public static final long c = ije.g;
    public static final khs d = khq.a(ije.a);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final long a(long j, long j2, float f) {
        if (kjl.b(j) == 0 || kjl.b(j2) == 0) {
            return ((kjl) c(new kjl(j), new kjl(j2), f)).b;
        }
        if (kjl.b(j) == 0 || kjl.b(j2) == 0) {
            kiz.a("Cannot perform operation for Unspecified type.");
        }
        if (!kjn.b(kjl.c(j), kjl.c(j2))) {
            kiz.a("Cannot perform operation for " + ((Object) kjn.a(kjl.c(j))) + " and " + ((Object) kjn.a(kjl.c(j2))));
        }
        return kjm.d(kjl.b(j), kjx.b(kjl.a(j), kjl.a(j2), f));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0045 A[PHI: r10
      0x0045: PHI (r10v4 long) = (r10v0 long), (r10v5 long) binds: [B:6:0x002d, B:12:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0092 A[PHI: r25
      0x0092: PHI (r25v4 long) = (r25v2 long), (r25v5 long), (r25v5 long), (r25v5 long), (r25v5 long), (r25v5 long), (r25v5 long) binds: [B:32:0x0090, B:39:0x00ab, B:51:0x00d3, B:48:0x00c9, B:45:0x00bf, B:42:0x00b5, B:37:0x009f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x015e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final jxx b(jxx jxxVar, long j, iiy iiyVar, float f, long j2, kcc kccVar, kbw kbwVar, kbx kbxVar, kbj kbjVar, String str, long j3, kgw kgwVar, kht khtVar, kfu kfuVar, long j4, khl khlVar, iko ikoVar, jvs jvsVar, ina inaVar) {
        long j5;
        long j6;
        kht khtVar2;
        long j7;
        jvs jvsVar2;
        long j8;
        long j9;
        long j10 = j;
        kbw kbwVar2 = kbwVar;
        kbx kbxVar2 = kbxVar;
        String str2 = str;
        kgw kgwVar2 = kgwVar;
        khl khlVar2 = khlVar;
        iko ikoVar2 = ikoVar;
        if (kjl.b(j2) != 0) {
            j5 = j2;
            if (!kjl.e(j5, jxxVar.b)) {
                khtVar2 = khtVar;
                j6 = j4;
                j7 = j10;
            }
            khs khsVarD = jxxVar.a.d(iiyVar != null ? khq.b(iiyVar, f) : khq.a(j7));
            kbj kbjVar2 = kbjVar == null ? jxxVar.f : kbjVar;
            if (kjl.b(j5) == 0) {
                j5 = jxxVar.b;
            }
            kcc kccVar2 = kccVar == null ? jxxVar.c : kccVar;
            if (kbwVar2 == null) {
                kbwVar2 = jxxVar.d;
            }
            if (kbxVar2 == null) {
                kbxVar2 = jxxVar.e;
            }
            if (str2 == null) {
                str2 = jxxVar.g;
            }
            long j11 = kjl.b(j3) == 0 ? jxxVar.h : j3;
            if (kgwVar2 == null) {
                kgwVar2 = jxxVar.i;
            }
            kht khtVar3 = khtVar2 == null ? jxxVar.j : khtVar2;
            kfu kfuVar2 = kfuVar == null ? jxxVar.k : kfuVar;
            long j12 = j11;
            if (j6 == 16) {
                j6 = jxxVar.l;
            }
            if (khlVar2 == null) {
                khlVar2 = jxxVar.m;
            }
            if (ikoVar2 == null) {
                ikoVar2 = jxxVar.n;
            }
            jvsVar2 = jxxVar.o;
            if (jvsVar2 == null) {
                jvsVar2 = jvsVar;
            }
            return new jxx(khsVarD, j5, kccVar2, kbwVar2, kbxVar2, kbjVar2, str2, j12, kgwVar2, khtVar3, kfuVar2, j6, khlVar2, ikoVar2, jvsVar2, inaVar == null ? jxxVar.p : inaVar);
        }
        j5 = j2;
        if (iiyVar == null) {
            if (j10 != 16) {
                long jB = jxxVar.a.b();
                long j13 = ije.a;
                if (fcts.a(j10, jB)) {
                }
                khs khsVarD2 = jxxVar.a.d(iiyVar != null ? khq.b(iiyVar, f) : khq.a(j7));
                if (kbjVar == null) {
                }
                if (kjl.b(j5) == 0) {
                }
                if (kccVar == null) {
                }
                if (kbwVar2 == null) {
                }
                if (kbxVar2 == null) {
                }
                if (str2 == null) {
                }
                if (kjl.b(j3) == 0) {
                }
                if (kgwVar2 == null) {
                }
                if (khtVar2 == null) {
                }
                if (kfuVar == null) {
                }
                long j122 = j11;
                if (j6 == 16) {
                }
                if (khlVar2 == null) {
                }
                if (ikoVar2 == null) {
                }
                jvsVar2 = jxxVar.o;
                if (jvsVar2 == null) {
                }
                return new jxx(khsVarD2, j5, kccVar2, kbwVar2, kbxVar2, kbjVar2, str2, j122, kgwVar2, khtVar3, kfuVar2, j6, khlVar2, ikoVar2, jvsVar2, inaVar == null ? jxxVar.p : inaVar);
            }
            j10 = 16;
        }
        if ((kbwVar2 == null || fdbq.f(kbwVar2, jxxVar.d)) && ((kccVar == null || fdbq.f(kccVar, jxxVar.c)) && (kbjVar == null || kbjVar == jxxVar.f))) {
            if (kjl.b(j3) != 0) {
                j8 = j10;
                if (!kjl.e(j3, jxxVar.h)) {
                    khtVar2 = khtVar;
                    j9 = j4;
                }
                khs khsVarD22 = jxxVar.a.d(iiyVar != null ? khq.b(iiyVar, f) : khq.a(j7));
                if (kbjVar == null) {
                }
                if (kjl.b(j5) == 0) {
                }
                if (kccVar == null) {
                }
                if (kbwVar2 == null) {
                }
                if (kbxVar2 == null) {
                }
                if (str2 == null) {
                }
                if (kjl.b(j3) == 0) {
                }
                if (kgwVar2 == null) {
                }
                if (khtVar2 == null) {
                }
                if (kfuVar == null) {
                }
                long j1222 = j11;
                if (j6 == 16) {
                }
                if (khlVar2 == null) {
                }
                if (ikoVar2 == null) {
                }
                jvsVar2 = jxxVar.o;
                if (jvsVar2 == null) {
                }
                return new jxx(khsVarD22, j5, kccVar2, kbwVar2, kbxVar2, kbjVar2, str2, j1222, kgwVar2, khtVar3, kfuVar2, j6, khlVar2, ikoVar2, jvsVar2, inaVar == null ? jxxVar.p : inaVar);
            }
            j8 = j10;
            if (khlVar2 == null || fdbq.f(khlVar2, jxxVar.m)) {
                khs khsVar = jxxVar.a;
                if (fdbq.f(iiyVar, khsVar.c()) && ((iiyVar == null || f == khsVar.a()) && ((kbxVar2 == null || fdbq.f(kbxVar2, jxxVar.e)) && ((str2 == null || fdbq.f(str2, jxxVar.g)) && (kgwVar2 == null || fdbq.f(kgwVar2, jxxVar.i)))))) {
                    if (khtVar != null) {
                        khtVar2 = khtVar;
                        if (fdbq.f(khtVar2, jxxVar.j)) {
                        }
                    } else {
                        khtVar2 = khtVar;
                    }
                    if (kfuVar == null || fdbq.f(kfuVar, jxxVar.k)) {
                        if (j4 != 16) {
                            long j14 = jxxVar.l;
                            long j15 = ije.a;
                            j9 = j4;
                            if (fcts.a(j9, j14)) {
                            }
                            j6 = j9;
                            j7 = j8;
                        } else {
                            j9 = 16;
                        }
                        if ((ikoVar2 == null || fdbq.f(ikoVar2, jxxVar.n)) && (jvsVar == null || fdbq.f(jvsVar, jxxVar.o))) {
                            if (inaVar == null || fdbq.f(inaVar, jxxVar.p)) {
                                return jxxVar;
                            }
                        }
                        j6 = j9;
                        j7 = j8;
                    }
                }
                j9 = j4;
            }
            khs khsVarD222 = jxxVar.a.d(iiyVar != null ? khq.b(iiyVar, f) : khq.a(j7));
            if (kbjVar == null) {
            }
            if (kjl.b(j5) == 0) {
            }
            if (kccVar == null) {
            }
            if (kbwVar2 == null) {
            }
            if (kbxVar2 == null) {
            }
            if (str2 == null) {
            }
            if (kjl.b(j3) == 0) {
            }
            if (kgwVar2 == null) {
            }
            if (khtVar2 == null) {
            }
            if (kfuVar == null) {
            }
            long j12222 = j11;
            if (j6 == 16) {
            }
            if (khlVar2 == null) {
            }
            if (ikoVar2 == null) {
            }
            jvsVar2 = jxxVar.o;
            if (jvsVar2 == null) {
            }
            return new jxx(khsVarD222, j5, kccVar2, kbwVar2, kbxVar2, kbjVar2, str2, j12222, kgwVar2, khtVar3, kfuVar2, j6, khlVar2, ikoVar2, jvsVar2, inaVar == null ? jxxVar.p : inaVar);
        }
        khtVar2 = khtVar;
        j9 = j4;
        j8 = j10;
        j6 = j9;
        j7 = j8;
        khs khsVarD2222 = jxxVar.a.d(iiyVar != null ? khq.b(iiyVar, f) : khq.a(j7));
        if (kbjVar == null) {
        }
        if (kjl.b(j5) == 0) {
        }
        if (kccVar == null) {
        }
        if (kbwVar2 == null) {
        }
        if (kbxVar2 == null) {
        }
        if (str2 == null) {
        }
        if (kjl.b(j3) == 0) {
        }
        if (kgwVar2 == null) {
        }
        if (khtVar2 == null) {
        }
        if (kfuVar == null) {
        }
        long j122222 = j11;
        if (j6 == 16) {
        }
        if (khlVar2 == null) {
        }
        if (ikoVar2 == null) {
        }
        jvsVar2 = jxxVar.o;
        if (jvsVar2 == null) {
        }
        return new jxx(khsVarD2222, j5, kccVar2, kbwVar2, kbxVar2, kbjVar2, str2, j122222, kgwVar2, khtVar3, kfuVar2, j6, khlVar2, ikoVar2, jvsVar2, inaVar == null ? jxxVar.p : inaVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Object c(Object obj, Object obj2, float f) {
        return ((double) f) < 0.5d ? obj : obj2;
    }
}
