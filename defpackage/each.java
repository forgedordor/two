package defpackage;

import com.google.android.gms.phenotype.ExperimentTokens;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class each implements eacb {
    private final AtomicBoolean e = new AtomicBoolean(false);
    public final ConcurrentMap a = new ConcurrentHashMap();
    public final ConcurrentMap b = new ConcurrentHashMap();
    public final ConcurrentMap c = new ConcurrentHashMap();
    public final ConcurrentMap d = new ConcurrentHashMap();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ad A[EDGE_INSN: B:164:0x00ad->B:33:0x00ad BREAK  A[LOOP:2: B:25:0x0089->B:165:?]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x019e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(dbzs dbzsVar, ejxr ejxrVar, ejvr ejvrVar) {
        boolean z;
        int[] iArr;
        int[] iArr2;
        boolean z2;
        byte[][] bArr;
        byte[][] bArr2;
        byte[] bArr3;
        boolean z3;
        int[] iArr3;
        ArrayList arrayList;
        int[] iArr4;
        boolean z4;
        byte[][] bArr4;
        byte[][] bArr5;
        byte[][] bArr6;
        ExperimentTokens experimentTokens;
        byte[][] bArr7;
        int[] iArr5;
        byte[][] bArr8;
        int[] iArr6;
        ArrayList<ExperimentTokens> arrayList2 = new ArrayList();
        HashSet hashSet = new HashSet();
        dbyd dbydVar = (dbyd) dbzsVar;
        if (!dbydVar.k.isEmpty()) {
            for (eaca eacaVar : (Set) ejxrVar.get()) {
                arrayList2.add(eacaVar.a);
                hashSet.add(eacaVar.b);
            }
        }
        ArrayList<String> arrayList3 = dbydVar.f;
        if (arrayList3 != null) {
            for (String str : arrayList3) {
                eaca eacaVar2 = (eaca) ejvrVar.apply(str);
                if (eacaVar2 != null) {
                    arrayList2.add(eacaVar2.a);
                    hashSet.add(str);
                }
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        int i = 0;
        if (arrayList2.size() == 1) {
            experimentTokens = (ExperimentTokens) arrayList2.get(0);
        } else if (arrayList2.isEmpty()) {
            String str2 = arrayList2.isEmpty() ? ((ExperimentTokens) arrayList2.get(0)).b : "";
            byte[][] bArrA = ExperimentTokens.a(arrayList2, new ddyk() { // from class: ddyg
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ddyk
                public final byte[][] a(ExperimentTokens experimentTokens2) {
                    return experimentTokens2.d;
                }
            });
            byte[][] bArrA2 = ExperimentTokens.a(arrayList2, new ddyk() { // from class: ddyh
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ddyk
                public final byte[][] a(ExperimentTokens experimentTokens2) {
                    return experimentTokens2.e;
                }
            });
            byte[][] bArrA3 = ExperimentTokens.a(arrayList2, new ddyk() { // from class: ddyi
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ddyk
                public final byte[][] a(ExperimentTokens experimentTokens2) {
                    return experimentTokens2.f;
                }
            });
            byte[][] bArrA4 = ExperimentTokens.a(arrayList2, new ddyk() { // from class: ddyj
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ddyk
                public final byte[][] a(ExperimentTokens experimentTokens2) {
                    return experimentTokens2.g;
                }
            });
            z = true;
            int length = 0;
            for (ExperimentTokens experimentTokens2 : arrayList2) {
                if (experimentTokens2 != null && (iArr6 = experimentTokens2.h) != null) {
                    length += iArr6.length;
                    z = false;
                }
            }
            if (z) {
                iArr = new int[length];
                int i2 = 0;
                for (ExperimentTokens experimentTokens3 : arrayList2) {
                    if (experimentTokens3 != null && (iArr2 = experimentTokens3.h) != null) {
                        int i3 = i;
                        while (i3 < iArr2.length) {
                            iArr[i2] = iArr2[i3];
                            i3++;
                            i2++;
                        }
                    }
                    i = 0;
                }
            } else {
                iArr = null;
            }
            z2 = true;
            int length2 = 0;
            for (ExperimentTokens experimentTokens4 : arrayList2) {
                if (experimentTokens4 != null && experimentTokens4.c != null) {
                    length2++;
                    z2 = false;
                }
                if (experimentTokens4 != null && (bArr8 = experimentTokens4.i) != null) {
                    length2 += bArr8.length;
                    z2 = false;
                }
            }
            if (z2) {
                byte[][] bArr9 = new byte[length2][];
                int i4 = 0;
                for (ExperimentTokens experimentTokens5 : arrayList2) {
                    if (experimentTokens5 != null && (bArr3 = experimentTokens5.c) != null) {
                        bArr9[i4] = bArr3;
                        i4++;
                    }
                    if (experimentTokens5 != null && (bArr2 = experimentTokens5.i) != null) {
                        int i5 = 0;
                        while (i5 < bArr2.length) {
                            bArr9[i4] = bArr2[i5];
                            i5++;
                            i4++;
                        }
                    }
                }
                bArr = bArr9;
            } else {
                bArr = null;
            }
            z3 = true;
            int length3 = 0;
            for (ExperimentTokens experimentTokens6 : arrayList2) {
                if (experimentTokens6 != null && (iArr5 = experimentTokens6.j) != null) {
                    length3 += iArr5.length;
                    z3 = false;
                }
            }
            if (z3) {
                iArr3 = new int[length3];
                int i6 = 0;
                for (ExperimentTokens experimentTokens7 : arrayList2) {
                    if (experimentTokens7 == null || (iArr4 = experimentTokens7.j) == null) {
                        arrayList = arrayList2;
                    } else {
                        arrayList = arrayList2;
                        int i7 = 0;
                        while (i7 < iArr4.length) {
                            iArr3[i6] = iArr4[i7];
                            i7++;
                            i6++;
                        }
                    }
                    arrayList2 = arrayList;
                }
            } else {
                iArr3 = null;
            }
            ArrayList<ExperimentTokens> arrayList4 = arrayList2;
            z4 = true;
            int length4 = 0;
            for (ExperimentTokens experimentTokens8 : arrayList4) {
                if (experimentTokens8 != null && (bArr7 = experimentTokens8.k) != null) {
                    length4 += bArr7.length;
                    z4 = false;
                }
            }
            if (z4) {
                byte[][] bArr10 = new byte[length4][];
                int i8 = 0;
                for (ExperimentTokens experimentTokens9 : arrayList4) {
                    if (experimentTokens9 == null || (bArr6 = experimentTokens9.k) == null) {
                        bArr5 = bArr10;
                    } else {
                        bArr5 = bArr10;
                        for (byte[] bArr11 : bArr6) {
                            if (bArr11 != null) {
                                bArr5[i8] = bArr11;
                                i8++;
                            }
                        }
                    }
                    bArr10 = bArr5;
                }
                bArr4 = bArr10;
            } else {
                bArr4 = null;
            }
            experimentTokens = new ExperimentTokens(str2, null, bArrA, bArrA2, bArrA3, bArrA4, iArr, bArr, iArr3, bArr4);
        } else {
            String str3 = ((ExperimentTokens) arrayList2.get(0)).b;
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                if (!ddzo.a(str3, ((ExperimentTokens) it.next()).b)) {
                    break;
                }
            }
            if (arrayList2.isEmpty()) {
            }
            byte[][] bArrA5 = ExperimentTokens.a(arrayList2, new ddyk() { // from class: ddyg
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ddyk
                public final byte[][] a(ExperimentTokens experimentTokens22) {
                    return experimentTokens22.d;
                }
            });
            byte[][] bArrA22 = ExperimentTokens.a(arrayList2, new ddyk() { // from class: ddyh
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ddyk
                public final byte[][] a(ExperimentTokens experimentTokens22) {
                    return experimentTokens22.e;
                }
            });
            byte[][] bArrA32 = ExperimentTokens.a(arrayList2, new ddyk() { // from class: ddyi
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ddyk
                public final byte[][] a(ExperimentTokens experimentTokens22) {
                    return experimentTokens22.f;
                }
            });
            byte[][] bArrA42 = ExperimentTokens.a(arrayList2, new ddyk() { // from class: ddyj
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ddyk
                public final byte[][] a(ExperimentTokens experimentTokens22) {
                    return experimentTokens22.g;
                }
            });
            z = true;
            int length5 = 0;
            while (r11.hasNext()) {
            }
            if (z) {
            }
            z2 = true;
            int length22 = 0;
            while (r4.hasNext()) {
            }
            if (z2) {
            }
            z3 = true;
            int length32 = 0;
            while (r4.hasNext()) {
            }
            if (z3) {
            }
            ArrayList<ExperimentTokens> arrayList42 = arrayList2;
            z4 = true;
            int length42 = 0;
            while (r0.hasNext()) {
            }
            if (z4) {
            }
            experimentTokens = new ExperimentTokens(str2, null, bArrA5, bArrA22, bArrA32, bArrA42, iArr, bArr, iArr3, bArr4);
        }
        dbya dbyaVar = dbydVar.a;
        if (dbyaVar.e()) {
            throw new IllegalArgumentException("addExperimentTokens forbidden on deidentified logger");
        }
        if (dbydVar.i == null) {
            dbydVar.i = new HashSet();
        }
        dbydVar.i.addAll(hashSet);
        if (dbyaVar.e()) {
            throw new IllegalArgumentException("addExperimentTokens forbidden on deidentified logger");
        }
        if (experimentTokens == null) {
            return;
        }
        if (dbydVar.h == null) {
            dbydVar.h = new ArrayList();
        }
        dbydVar.h.add(experimentTokens);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void c(eaca eacaVar, Object obj, ConcurrentMap concurrentMap, boolean z) {
        Set<eaca> set = (Set) concurrentMap.putIfAbsent(obj, new ekph(eacaVar));
        if (set != null) {
            ekhv ekhvVar = new ekhv();
            if (z) {
                HashSet hashSet = new HashSet();
                for (eaca eacaVar2 : set) {
                    if (!eacaVar2.b.equals(eacaVar.b)) {
                        hashSet.add(eacaVar2);
                    }
                }
                ekhvVar.j(hashSet);
            } else {
                ekhvVar.j(set);
            }
            ekhvVar.c(eacaVar);
            concurrentMap.put(obj, ekhvVar.g());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(evqs evqsVar, Set set, String str, String str2, boolean z, boolean z2) {
        if (!set.isEmpty() && !this.e.getAndSet(true)) {
            dcac.a().b(new eacg(this));
        }
        byte[] bArrI = evqsVar.I();
        byte[][] bArr = ExperimentTokens.a;
        eaca eacaVar = new eaca(new ExperimentTokens(str, bArrI, bArr, bArr, bArr, bArr, null, null, null, null), str2);
        if (z) {
            this.a.put(new ejwj(str2, str), eacaVar);
        } else {
            this.b.put(str2, eacaVar);
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str3 = (String) it.next();
            if (z) {
                c(eacaVar, new ejwj(str3, str), this.c, z2);
            } else {
                c(eacaVar, str3, this.d, z2);
            }
        }
    }
}
