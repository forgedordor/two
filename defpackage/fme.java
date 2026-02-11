package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class fme extends fhw {
    private final kew e;
    private final fda f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fme(kew kewVar, kel kelVar, fda fdaVar, fno fnoVar) {
        super(kewVar.b, kewVar.c, fdaVar != null ? fdaVar.a : null, kelVar, fnoVar);
        this.e = kewVar;
        this.f = fdaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int B(fda fdaVar, int i) {
        ihu ihuVarO;
        ivy ivyVar = fdaVar.b;
        if (ivyVar == null) {
            ihuVarO = ihu.a;
        } else {
            ivy ivyVar2 = fdaVar.c;
            ihuVarO = ivyVar2 != null ? ivyVar2.o(ivyVar, true) : null;
            if (ihuVarO == null) {
            }
        }
        kel kelVar = this.a;
        int iA = jyo.a(this.e.c);
        jyi jyiVar = fdaVar.a;
        ihu ihuVarN = jyiVar.n(kelVar.a(iA));
        return kelVar.b(jyiVar.k((Float.floatToRawIntBits(ihuVarN.b) << 32) | (Float.floatToRawIntBits(ihuVarN.c + (Float.intBitsToFloat((int) (ihuVarO.b() & 4294967295L)) * i)) & 4294967295L)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void A() {
        fda fdaVar;
        if (f().length() <= 0 || (fdaVar = this.f) == null) {
            return;
        }
        int iB = B(fdaVar, -1);
        g(iB, iB);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final kew x() {
        return kew.b(this.e, this.d, this.c, 4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final List y(fdap fdapVar) {
        if (!jyo.i(this.c)) {
            return fcva.g(new kde("", 0), new ket(jyo.d(this.c), jyo.d(this.c)));
        }
        kdm kdmVar = (kdm) fdapVar.invoke(this);
        if (kdmVar == null) {
            return null;
        }
        return fcva.b(kdmVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Possible override for method fhw.z()I */
    public final void z() {
        fda fdaVar;
        if (f().length() <= 0 || (fdaVar = this.f) == null) {
            return;
        }
        int iB = B(fdaVar, 1);
        g(iB, iB);
    }
}
