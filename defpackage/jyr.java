package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class jyr {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:10:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final jyq a(jyq jyqVar, jyq jyqVar2, float f) {
        khs khsVarB;
        jvr jvrVar;
        jxx jxxVar = jyqVar.b;
        khs khsVar = jxxVar.a;
        jxx jxxVar2 = jyqVar2.b;
        khs khsVar2 = jxxVar2.a;
        long j = jxz.a;
        if (!(khsVar instanceof kgx)) {
            khsVarB = !(khsVar2 instanceof kgx) ? khq.a(ijg.i(khsVar.b(), khsVar2.b(), f)) : (khs) jxz.c(khsVar, khsVar2, f);
        } else if (khsVar2 instanceof kgx) {
            kgx kgxVar = (kgx) khsVar;
            kgx kgxVar2 = (kgx) khsVar2;
            khsVarB = khq.b((iiy) jxz.c(kgxVar.a, kgxVar2.a, f), kjx.b(kgxVar.b, kgxVar2.b, f));
        }
        khs khsVar3 = khsVarB;
        kbj kbjVar = (kbj) jxz.c(jxxVar.f, jxxVar2.f, f);
        long jA = jxz.a(jxxVar.b, jxxVar2.b, f);
        kcc kccVar = jxxVar.c;
        if (kccVar == null) {
            kccVar = kcc.e;
        }
        kcc kccVar2 = jxxVar2.c;
        if (kccVar2 == null) {
            kccVar2 = kcc.e;
        }
        kcc kccVar3 = new kcc(fddu.i(kjx.c(kccVar.i, kccVar2.i, f), 1, 1000));
        kbw kbwVar = (kbw) jxz.c(jxxVar.d, jxxVar2.d, f);
        kbx kbxVar = (kbx) jxz.c(jxxVar.e, jxxVar2.e, f);
        String str = (String) jxz.c(jxxVar.g, jxxVar2.g, f);
        long jA2 = jxz.a(jxxVar.h, jxxVar2.h, f);
        kgw kgwVar = jxxVar.i;
        float f2 = kgwVar != null ? kgwVar.a : 0.0f;
        kgw kgwVar2 = jxxVar2.i;
        float fB = kjx.b(f2, kgwVar2 != null ? kgwVar2.a : 0.0f, f);
        kht khtVar = jxxVar.j;
        if (khtVar == null) {
            khtVar = kht.a;
        }
        kht khtVar2 = jxxVar2.j;
        if (khtVar2 == null) {
            khtVar2 = kht.a;
        }
        kht khtVar3 = new kht(kjx.b(khtVar.b, khtVar2.b, f), kjx.b(khtVar.c, khtVar2.c, f));
        kfu kfuVar = (kfu) jxz.c(jxxVar.k, jxxVar2.k, f);
        long jI = ijg.i(jxxVar.l, jxxVar2.l, f);
        Object objC = jxz.c(jxxVar.m, jxxVar2.m, f);
        iko ikoVar = jxxVar.n;
        khl khlVar = (khl) objC;
        if (ikoVar == null) {
            ikoVar = new iko();
        }
        iko ikoVar2 = jxxVar2.n;
        if (ikoVar2 == null) {
            ikoVar2 = new iko();
        }
        long jI2 = ijg.i(ikoVar.b, ikoVar2.b, f);
        long j2 = ikoVar.c;
        long j3 = ikoVar2.c;
        float fB2 = kjx.b(Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j3 >> 32)), f);
        float fB3 = kjx.b(Float.intBitsToFloat((int) (j2 & 4294967295L)), Float.intBitsToFloat((int) (j3 & 4294967295L)), f);
        iko ikoVar3 = new iko(jI2, (Float.floatToRawIntBits(fB2) << 32) | (Float.floatToRawIntBits(fB3) & 4294967295L), kjx.b(ikoVar.d, ikoVar2.d, f));
        jvs jvsVar = jxxVar.o;
        jvs jvsVar2 = jxxVar2.o;
        if (jvsVar == null && jvsVar2 == null) {
            jvsVar = null;
        } else if (jvsVar == null) {
            jvsVar = jvs.a;
        }
        jxx jxxVar3 = new jxx(khsVar3, jA, kccVar3, kbwVar, kbxVar, kbjVar, str, jA2, new kgw(fB), khtVar3, kfuVar, jI, khlVar, ikoVar3, jvsVar, (ina) jxz.c(jxxVar.p, jxxVar2.p, f));
        jvn jvnVar = jyqVar.c;
        jvn jvnVar2 = jyqVar2.c;
        int i = jvnVar.a;
        long j4 = jvo.a;
        int i2 = ((khk) jxz.c(new khk(i), new khk(jvnVar2.a), f)).a;
        int i3 = ((khm) jxz.c(new khm(jvnVar.b), new khm(jvnVar2.b), f)).a;
        long jA3 = jxz.a(jvnVar.c, jvnVar2.c, f);
        khu khuVar = jvnVar.d;
        if (khuVar == null) {
            khuVar = khu.a;
        }
        khu khuVar2 = jvnVar2.d;
        if (khuVar2 == null) {
            khuVar2 = khu.a;
        }
        khu khuVar3 = new khu(jxz.a(khuVar.b, khuVar2.b, f), jxz.a(khuVar.c, khuVar2.c, f));
        jvr jvrVar2 = jvnVar.e;
        jvr jvrVar3 = jvnVar2.e;
        if (jvrVar2 == null && jvrVar3 == null) {
            jvrVar = null;
        } else {
            if (jvrVar2 == null) {
                jvrVar2 = jvr.a;
            }
            if (jvrVar3 == null) {
                jvrVar3 = jvr.a;
            }
            boolean z = jvrVar2.b;
            boolean z2 = jvrVar3.b;
            if (z != z2) {
                juv juvVar = new juv();
                int i4 = jvrVar3.c;
                int i5 = ((juv) jxz.c(juvVar, new juv(), f)).a;
                jvrVar2 = new jvr(((Boolean) jxz.c(Boolean.valueOf(z), Boolean.valueOf(z2), f)).booleanValue());
            }
            jvrVar = jvrVar2;
        }
        return new jyq(jxxVar3, new jvn(i2, i3, jA3, khuVar3, jvrVar, (khi) jxz.c(jvnVar.f, jvnVar2.f, f), ((khd) jxz.c(new khd(jvnVar.g), new khd(jvnVar2.g), f)).a, ((kgz) jxz.c(new kgz(jvnVar.h), new kgz(jvnVar2.h), f)).a, (khw) jxz.c(jvnVar.i, jvnVar2.i, f)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final jyq b(jyq jyqVar, kji kjiVar) {
        long j;
        int i;
        khu khuVar;
        int i2;
        jxx jxxVar = jyqVar.b;
        khs khsVar = jxxVar.a;
        long j2 = jxz.a;
        khs khsVarE = khsVar.e(new fdae() { // from class: jxy
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return jxz.d;
            }
        });
        long j3 = jxxVar.b;
        if (kjl.b(j3) == 0) {
            j3 = jxz.a;
        }
        long j4 = j3;
        kcc kccVar = jxxVar.c;
        if (kccVar == null) {
            kccVar = kcc.e;
        }
        kcc kccVar2 = kccVar;
        kbw kbwVar = jxxVar.d;
        kbw kbwVar2 = new kbw(kbwVar != null ? kbwVar.a : 0);
        kbx kbxVar = jxxVar.e;
        kbx kbxVar2 = new kbx(kbxVar != null ? kbxVar.a : 65535);
        kbj kbjVar = jxxVar.f;
        if (kbjVar == null) {
            kbjVar = kbj.a;
        }
        kbj kbjVar2 = kbjVar;
        String str = jxxVar.g;
        long j5 = jxxVar.h;
        if (kjl.b(j5) == 0) {
            j5 = jxz.b;
        }
        long j6 = j5;
        kgw kgwVar = jxxVar.i;
        kgw kgwVar2 = new kgw(kgwVar != null ? kgwVar.a : 0.0f);
        kht khtVar = jxxVar.j;
        if (khtVar == null) {
            khtVar = kht.a;
        }
        kht khtVar2 = khtVar;
        kfu kfuVarA = jxxVar.k;
        if (kfuVarA == null) {
            kfu kfuVar = kfu.a;
            kfuVarA = kft.a();
        }
        kfu kfuVar2 = kfuVarA;
        long j7 = jxxVar.l;
        if (j7 == 16) {
            j7 = jxz.c;
        }
        long j8 = j7;
        khl khlVar = jxxVar.m;
        if (khlVar == null) {
            khlVar = khl.a;
        }
        khl khlVar2 = khlVar;
        iko ikoVar = jxxVar.n;
        if (ikoVar == null) {
            ikoVar = iko.a;
        }
        iko ikoVar2 = ikoVar;
        jvs jvsVar = jxxVar.o;
        ina inaVar = jxxVar.p;
        if (inaVar == null) {
            inaVar = inc.a;
        }
        ina inaVar2 = inaVar;
        if (str == null) {
            str = "";
        }
        jxx jxxVar2 = new jxx(khsVarE, j4, kccVar2, kbwVar2, kbxVar2, kbjVar2, str, j6, kgwVar2, khtVar2, kfuVar2, j8, khlVar2, ikoVar2, jvsVar, inaVar2);
        jvn jvnVar = jyqVar.c;
        int i3 = jvnVar.a;
        long j9 = jvo.a;
        int i4 = jvnVar.b;
        if (khm.b(i4, 3)) {
            int iOrdinal = kjiVar.ordinal();
            if (iOrdinal == 0) {
                i4 = 4;
            } else {
                if (iOrdinal != 1) {
                    throw new fctg();
                }
                i4 = 5;
            }
        } else if (khm.b(i4, Integer.MIN_VALUE)) {
            int iOrdinal2 = kjiVar.ordinal();
            if (iOrdinal2 == 0) {
                i4 = 1;
            } else {
                if (iOrdinal2 != 1) {
                    throw new fctg();
                }
                i4 = 2;
            }
        }
        long j10 = jvnVar.c;
        if (kjl.b(j10) == 0) {
            j10 = jvo.a;
        }
        khu khuVar2 = jvnVar.d;
        if (khuVar2 == null) {
            khuVar2 = khu.a;
        }
        long j11 = j10;
        jvr jvrVar = jvnVar.e;
        khi khiVar = jvnVar.f;
        int i5 = jvnVar.g;
        if (true == khd.b(i5, 0)) {
            i5 = 66305;
        }
        int i6 = jvnVar.h;
        boolean zB = kgz.b(i6, Integer.MIN_VALUE);
        khw khwVar = jvnVar.i;
        if (khwVar == null) {
            khwVar = khw.a;
        }
        if (true == zB) {
            i6 = 1;
        }
        if (true == khk.b(i3, Integer.MIN_VALUE)) {
            j = j11;
            i = i5;
            khuVar = khuVar2;
            i2 = 5;
        } else {
            j = j11;
            i = i5;
            khuVar = khuVar2;
            i2 = i3;
        }
        return new jyq(jxxVar2, new jvn(i2, i4, j, khuVar, jvrVar, khiVar, i, i6, khwVar), jyqVar.d);
    }
}
