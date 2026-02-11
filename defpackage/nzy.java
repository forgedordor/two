package defpackage;

import android.util.Pair;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class nzy implements nnr {
    private nnu a;
    private nox b;
    private nzw e;
    private int c = 0;
    private long d = -1;
    private int f = -1;
    private long g = -1;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0168, code lost:
    
        if (r1 != 65534) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:58:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0192  */
    @Override // defpackage.nnr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(nns nnsVar, non nonVar) throws mby {
        byte[] bArr;
        int i;
        mee.g(this.b);
        String str = mgb.a;
        int i2 = this.c;
        int iN = 4;
        if (i2 == 0) {
            nni nniVar = (nni) nnsVar;
            mee.c(nniVar.b == 0);
            int i3 = this.f;
            if (i3 != -1) {
                nnsVar.l(i3);
                this.c = 4;
            } else {
                if (!oab.b(nnsVar)) {
                    throw new mby("Unsupported or unrecognized wav file type.", null, true, 1);
                }
                nnsVar.l((int) (nnsVar.e() - nniVar.b));
                this.c = 1;
            }
            return 0;
        }
        long jO = -1;
        if (i2 == 1) {
            mfr mfrVar = new mfr(8);
            oaa oaaVarA = oaa.a(nnsVar, mfrVar);
            if (oaaVarA.a != 1685272116) {
                nnsVar.k();
            } else {
                nnsVar.g(8);
                mfrVar.K(0);
                nnsVar.i(mfrVar.a, 0, 8);
                jO = mfrVar.o();
                nnsVar.l(((int) oaaVarA.b) + 8);
            }
            this.d = jO;
            this.c = 2;
            return 0;
        }
        if (i2 != 2) {
            if (i2 != 3) {
                mee.c(this.g != -1);
                long j = this.g - ((nni) nnsVar).b;
                nzw nzwVar = this.e;
                mee.f(nzwVar);
                return nzwVar.c(nnsVar, j) ? -1 : 0;
            }
            nnsVar.k();
            oaa oaaVarA2 = oab.a(1684108385, nnsVar, new mfr(8));
            nnsVar.l(8);
            nni nniVar2 = (nni) nnsVar;
            Pair pairCreate = Pair.create(Long.valueOf(nniVar2.b), Long.valueOf(oaaVarA2.b));
            this.f = ((Long) pairCreate.first).intValue();
            long jLongValue = ((Long) pairCreate.second).longValue();
            long j2 = this.d;
            if (j2 != -1 && jLongValue == 4294967295L) {
                jLongValue = j2;
            }
            long j3 = this.f + jLongValue;
            this.g = j3;
            long j4 = nniVar2.a;
            if (j4 != -1 && j3 > j4) {
                mff.f("WavExtractor", a.F(j4, j3, "Data exceeds input length: ", ", "));
                this.g = j4;
            }
            nzw nzwVar2 = this.e;
            mee.f(nzwVar2);
            nzwVar2.a(this.f, this.g);
            this.c = 4;
            return 0;
        }
        mfr mfrVar2 = new mfr(16);
        long j5 = oab.a(1718449184, nnsVar, mfrVar2).b;
        mee.c(j5 >= 16);
        nnsVar.i(mfrVar2.a, 0, 16);
        mfrVar2.K(0);
        int iH = mfrVar2.h();
        int iH2 = mfrVar2.h();
        int iG = mfrVar2.g();
        mfrVar2.g();
        int iH3 = mfrVar2.h();
        int iH4 = mfrVar2.h();
        int i4 = ((int) j5) - 16;
        if (i4 > 0) {
            bArr = new byte[i4];
            nnsVar.i(bArr, 0, i4);
        } else {
            bArr = mgb.b;
        }
        nnsVar.l((int) (nnsVar.e() - ((nni) nnsVar).b));
        nzz nzzVar = new nzz(iH, iH2, iG, iH3, iH4, bArr);
        int i5 = nzzVar.a;
        if (i5 == 17) {
            this.e = new nzv(this.a, this.b, nzzVar);
        } else if (i5 == 6) {
            this.e = new nzx(this.a, this.b, nzzVar, "audio/g711-alaw", -1);
        } else if (i5 == 7) {
            this.e = new nzx(this.a, this.b, nzzVar, "audio/g711-mlaw", -1);
        } else {
            int i6 = nzzVar.e;
            if (i5 == 1) {
                iN = mgb.n(i6);
                i = iN;
                if (i == 0) {
                    throw new mby(a.g(i5, "Unsupported WAV format type: "), null, false, 1);
                }
                this.e = new nzx(this.a, this.b, nzzVar, "audio/raw", i);
            } else {
                if (i5 == 3) {
                    if (i6 == 32) {
                        i = iN;
                    }
                    if (i == 0) {
                    }
                }
                i = 0;
                if (i == 0) {
                }
            }
        }
        this.c = 3;
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nnr
    public final void c(nnu nnuVar) {
        this.a = nnuVar;
        this.b = nnuVar.p(0, 1);
        nnuVar.r();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nnr
    public final void e(long j, long j2) {
        this.c = j == 0 ? 0 : 4;
        nzw nzwVar = this.e;
        if (nzwVar != null) {
            nzwVar.b(j2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nnr
    public final boolean f(nns nnsVar) {
        return oab.b(nnsVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nnr
    public final /* synthetic */ List x() {
        int i = ekgb.d;
        return ekoe.a;
    }

    @Override // defpackage.nnr
    public final void d() {
    }

    @Override // defpackage.nnr
    public final /* synthetic */ void g() {
    }
}
