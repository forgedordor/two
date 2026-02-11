package defpackage;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class kru extends ksg {
    ksa a;
    private krz[] aB;
    private int aC;
    private int aD;
    private int aE;
    private int aF;
    private int aG;
    private boolean[][] aH;
    private int[][] aI;
    private int[][] aJ;
    public float c;
    public float d;
    public String e;
    public String f;
    public String g;
    public String h;
    public int i;
    public int k;
    public boolean b = false;
    Set j = new HashSet();
    private int aK = 0;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public kru() {
        boolean z;
        int[][] iArrAt;
        int[][] iArrAt2;
        boolean[][] zArr;
        this.aG = 0;
        aq();
        int[][] iArr = this.aI;
        if (iArr != null) {
            if (iArr.length != this.aM || (zArr = this.aH) == null) {
                z = false;
            } else if (zArr.length == this.aC && zArr[0].length == this.aE) {
                z = true;
            }
        }
        if (!z) {
            ap();
        }
        if (z) {
            for (int i = 0; i < this.aH.length; i++) {
                int i2 = 0;
                while (true) {
                    boolean[][] zArr2 = this.aH;
                    if (i2 < zArr2[0].length) {
                        zArr2[i][i2] = true;
                        i2++;
                    }
                }
            }
            for (int i3 = 0; i3 < this.aI.length; i3++) {
                int i4 = 0;
                while (true) {
                    int[][] iArr2 = this.aI;
                    if (i4 < iArr2[0].length) {
                        iArr2[i3][i4] = -1;
                        i4++;
                    }
                }
            }
        }
        this.aG = 0;
        String str = this.h;
        if (str != null && !str.trim().isEmpty() && (iArrAt2 = at(this.h, false)) != null) {
            an(iArrAt2);
        }
        String str2 = this.g;
        if (str2 == null || str2.trim().isEmpty() || (iArrAt = at(this.g, true)) == null) {
            return;
        }
        ao(iArrAt);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int ae(int i) {
        return this.i == 1 ? i / this.aC : i % this.aE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int al(int i) {
        return this.i == 1 ? i % this.aC : i / this.aE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void am(krz krzVar, int i, int i2, int i3, int i4) {
        krzVar.T.l(this.aB[i2].T, 0);
        krzVar.U.l(this.aB[i].U, 0);
        krzVar.V.l(this.aB[(i2 + i4) - 1].V, 0);
        krzVar.W.l(this.aB[(i + i3) - 1].W, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void an(int[][] iArr) {
        for (int[] iArr2 : iArr) {
            if (!ar(al(iArr2[0]), ae(iArr2[0]), iArr2[1], iArr2[2])) {
                return;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void ao(int[][] iArr) {
        if (!as()) {
            for (int i = 0; i < iArr.length; i++) {
                int iAl = al(iArr[i][0]);
                int iAe = ae(iArr[i][0]);
                int[] iArr2 = iArr[i];
                if (!ar(iAl, iAe, iArr2[1], iArr2[2])) {
                    break;
                }
                krz krzVar = this.aL[i];
                int[] iArr3 = iArr[i];
                am(krzVar, iAl, iAe, iArr3[1], iArr3[2]);
                this.j.add(this.aL[i].v);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void ap() {
        boolean[][] zArr = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, this.aC, this.aE);
        this.aH = zArr;
        for (boolean[] zArr2 : zArr) {
            Arrays.fill(zArr2, true);
        }
        int i = this.aM;
        if (i > 0) {
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i, 4);
            this.aI = iArr;
            for (int[] iArr2 : iArr) {
                Arrays.fill(iArr2, -1);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void aq() {
        int i;
        int i2 = this.aD;
        if (i2 != 0 && (i = this.aF) != 0) {
            this.aC = i2;
            this.aE = i;
            return;
        }
        int i3 = this.aF;
        if (i3 > 0) {
            this.aE = i3;
            this.aC = ((this.aM + i3) - 1) / i3;
        } else if (i2 > 0) {
            this.aC = i2;
            this.aE = ((this.aM + i2) - 1) / i2;
        } else {
            int iSqrt = (int) (Math.sqrt(this.aM) + 1.5d);
            this.aC = iSqrt;
            this.aE = ((this.aM + iSqrt) - 1) / iSqrt;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean ar(int i, int i2, int i3, int i4) {
        for (int i5 = i; i5 < i + i3; i5++) {
            for (int i6 = i2; i6 < i2 + i4; i6++) {
                boolean[][] zArr = this.aH;
                if (i5 < zArr.length && i6 < zArr[0].length) {
                    boolean[] zArr2 = zArr[i5];
                    if (zArr2[i6]) {
                        zArr2[i6] = false;
                    }
                }
                return false;
            }
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean as() {
        return (this.k & 2) > 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int[][] at(String str, boolean z) {
        try {
            String[] strArrSplit = str.split(",");
            Arrays.sort(strArrSplit, new Comparator() { // from class: krt
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return Integer.parseInt(((String) obj).split(":")[0]) - Integer.parseInt(((String) obj2).split(":")[0]);
                }
            });
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, strArrSplit.length, 3);
            if (this.aC != 1 && this.aE != 1) {
                for (int i = 0; i < strArrSplit.length; i++) {
                    String[] strArrSplit2 = strArrSplit[i].trim().split(":");
                    String[] strArrSplit3 = strArrSplit2[1].split("x");
                    iArr[i][0] = Integer.parseInt(strArrSplit2[0]);
                    if ((this.k & 1) > 0) {
                        iArr[i][1] = Integer.parseInt(strArrSplit3[1]);
                        iArr[i][2] = Integer.parseInt(strArrSplit3[0]);
                    } else {
                        iArr[i][1] = Integer.parseInt(strArrSplit3[0]);
                        iArr[i][2] = Integer.parseInt(strArrSplit3[1]);
                    }
                }
                return iArr;
            }
            int i2 = 0;
            int i3 = 0;
            for (int i4 = 0; i4 < strArrSplit.length; i4++) {
                String[] strArrSplit4 = strArrSplit[i4].trim().split(":");
                iArr[i4][0] = Integer.parseInt(strArrSplit4[0]);
                int[] iArr2 = iArr[i4];
                iArr2[1] = 1;
                iArr2[2] = 1;
                if (this.aE == 1) {
                    iArr2[1] = Integer.parseInt(strArrSplit4[1]);
                    i2 += iArr[i4][1];
                    if (z) {
                        i2--;
                    }
                }
                if (this.aC == 1) {
                    iArr[i4][2] = Integer.parseInt(strArrSplit4[1]);
                    i3 += iArr[i4][2];
                    if (z) {
                        i3--;
                    }
                }
            }
            if (i2 != 0 && !this.b) {
                d(this.aC + i2);
            }
            if (i3 != 0 && !this.b) {
                c(this.aE + i3);
            }
            this.b = true;
            return iArr;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void au(krz krzVar) {
        krzVar.E(-1.0f);
        krzVar.T.e();
        krzVar.V.e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void av(krz krzVar) {
        krzVar.M(-1.0f);
        krzVar.U.e();
        krzVar.W.e();
        krzVar.X.e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final krz aw() {
        krz krzVar = new krz();
        int[] iArr = krzVar.aA;
        iArr[0] = 3;
        iArr[1] = 3;
        krzVar.v = String.valueOf(krzVar.hashCode());
        return krzVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final float[] ax(int i, String str) {
        if (str == null || str.trim().isEmpty()) {
            return null;
        }
        String[] strArrSplit = str.split(",");
        float[] fArr = new float[i];
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 < strArrSplit.length) {
                try {
                    fArr[i2] = Float.parseFloat(strArrSplit[i2]);
                } catch (Exception e) {
                    System.err.println("Error parsing `" + strArrSplit[i2] + "`: " + e.getMessage());
                    fArr[i2] = 1.0f;
                }
            } else {
                fArr[i2] = 1.0f;
            }
        }
        return fArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01ba  */
    @Override // defpackage.krz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(kqe kqeVar, boolean z) {
        int i;
        int i2;
        int[][] iArr;
        int i3;
        super.a(kqeVar, z);
        int iMax = Math.max(this.aC, this.aE);
        krz krzVar = this.aB[0];
        float[] fArrAx = ax(this.aC, this.e);
        if (this.aC == 1) {
            av(krzVar);
            krzVar.U.l(this.U, 0);
            krzVar.W.l(this.W, 0);
        } else {
            int i4 = 0;
            while (true) {
                i = this.aC;
                if (i4 >= i) {
                    break;
                }
                krz krzVar2 = this.aB[i4];
                av(krzVar2);
                if (fArrAx != null) {
                    krzVar2.M(fArrAx[i4]);
                }
                if (i4 > 0) {
                    krzVar2.U.l(this.aB[i4 - 1].W, 0);
                } else {
                    krzVar2.U.l(this.U, 0);
                }
                if (i4 < this.aC - 1) {
                    krzVar2.W.l(this.aB[i4 + 1].U, 0);
                } else {
                    krzVar2.W.l(this.W, 0);
                }
                if (i4 > 0) {
                    krzVar2.U.f = (int) this.d;
                }
                i4++;
            }
            while (i < iMax) {
                krz krzVar3 = this.aB[i];
                av(krzVar3);
                krzVar3.U.l(this.U, 0);
                krzVar3.W.l(this.W, 0);
                i++;
            }
        }
        int iMax2 = Math.max(this.aC, this.aE);
        krz krzVar4 = this.aB[0];
        float[] fArrAx2 = ax(this.aE, this.f);
        if (this.aE == 1) {
            au(krzVar4);
            krzVar4.T.l(this.T, 0);
            krzVar4.V.l(this.V, 0);
        } else {
            int i5 = 0;
            while (true) {
                i2 = this.aE;
                if (i5 >= i2) {
                    break;
                }
                krz krzVar5 = this.aB[i5];
                au(krzVar5);
                if (fArrAx2 != null) {
                    krzVar5.E(fArrAx2[i5]);
                }
                if (i5 > 0) {
                    krzVar5.T.l(this.aB[i5 - 1].V, 0);
                } else {
                    krzVar5.T.l(this.T, 0);
                }
                if (i5 < this.aE - 1) {
                    krzVar5.V.l(this.aB[i5 + 1].T, 0);
                } else {
                    krzVar5.V.l(this.V, 0);
                }
                if (i5 > 0) {
                    krzVar5.T.f = (int) this.c;
                }
                i5++;
            }
            while (i2 < iMax2) {
                krz krzVar6 = this.aB[i2];
                au(krzVar6);
                krzVar6.T.l(this.T, 0);
                krzVar6.V.l(this.V, 0);
                i2++;
            }
        }
        for (int i6 = 0; i6 < this.aM; i6++) {
            if (!this.j.contains(this.aL[i6].v)) {
                boolean z2 = false;
                int i7 = 0;
                while (true) {
                    if (z2) {
                        break;
                    }
                    i7 = this.aG;
                    if (i7 >= this.aC * this.aE) {
                        i7 = -1;
                        break;
                    }
                    int iAl = al(i7);
                    int iAe = ae(this.aG);
                    boolean[] zArr = this.aH[iAl];
                    if (zArr[iAe]) {
                        zArr[iAe] = false;
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.aG++;
                }
                int iAl2 = al(i7);
                int iAe2 = ae(i7);
                if (i7 == -1) {
                    return;
                }
                if (!as() || (iArr = this.aJ) == null || (i3 = this.aK) >= iArr.length) {
                    am(this.aL[i6], iAl2, iAe2, 1, 1);
                } else {
                    int[] iArr2 = iArr[i3];
                    if (iArr2[0] == i7) {
                        this.aH[iAl2][iAe2] = true;
                        if (ar(iAl2, iAe2, iArr2[1], iArr2[2])) {
                            krz krzVar7 = this.aL[i6];
                            int[] iArr3 = this.aJ[this.aK];
                            am(krzVar7, iAl2, iAe2, iArr3[1], iArr3[2]);
                            this.aK++;
                        }
                    }
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ksg
    public final void b(int i, int i2, int i3, int i4) {
        int[][] iArrAt;
        this.a = (ksa) this.ae;
        if (this.aC > 0 && this.aE > 0) {
            this.aG = 0;
            String str = this.h;
            if (str != null && !str.trim().isEmpty() && (iArrAt = at(this.h, false)) != null) {
                an(iArrAt);
            }
            String str2 = this.g;
            if (str2 != null && !str2.trim().isEmpty()) {
                this.aJ = at(this.g, true);
            }
            int iMax = Math.max(this.aC, this.aE);
            krz[] krzVarArr = this.aB;
            if (krzVarArr == null) {
                this.aB = new krz[iMax];
                int i5 = 0;
                while (true) {
                    krz[] krzVarArr2 = this.aB;
                    if (i5 >= krzVarArr2.length) {
                        break;
                    }
                    krzVarArr2[i5] = aw();
                    i5++;
                }
            } else if (iMax != krzVarArr.length) {
                krz[] krzVarArr3 = new krz[iMax];
                for (int i6 = 0; i6 < iMax; i6++) {
                    krz[] krzVarArr4 = this.aB;
                    if (i6 < krzVarArr4.length) {
                        krzVarArr3[i6] = krzVarArr4[i6];
                    } else {
                        krzVarArr3[i6] = aw();
                    }
                }
                while (true) {
                    krz[] krzVarArr5 = this.aB;
                    if (iMax >= krzVarArr5.length) {
                        break;
                    }
                    this.a.an(krzVarArr5[iMax]);
                    iMax++;
                }
                this.aB = krzVarArr3;
            }
            int[][] iArr = this.aJ;
            if (iArr != null) {
                ao(iArr);
            }
        }
        ksa ksaVar = this.a;
        for (krz krzVar : this.aB) {
            ksaVar.am(krzVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Possible override for method krz.c(I)Z */
    public final void c(int i) {
        if (i <= 50 && this.aF != i) {
            this.aF = i;
            aq();
            ap();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(int i) {
        if (i <= 50 && this.aD != i) {
            this.aD = i;
            aq();
            ap();
        }
    }
}
