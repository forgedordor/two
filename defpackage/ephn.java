package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ephn extends ephf {
    public etfp a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ephn(etfp etfpVar) {
        this.a = etfpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ephf
    public final int a() {
        return this.a.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ephf
    public final long b() {
        return this.a.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ephf
    public final String c() {
        return this.a.h;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ephf
    public final void d(long j) {
        etfm etfmVar = (etfm) etfp.a.createBuilder(this.a);
        etfmVar.copyOnWrite();
        etfp etfpVar = (etfp) etfmVar.instance;
        etfpVar.b |= 2;
        etfpVar.d = j;
        this.a = (etfp) etfmVar.build();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ephf
    public final boolean e() {
        return (this.a.b & 1) != 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ephf
    public final boolean f() {
        return (this.a.b & 64) != 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0064  */
    @Override // defpackage.ephf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int g() {
        char c;
        int iA = etfo.a(this.a.i);
        if (iA == 0) {
            iA = 1;
        }
        String str = iA != 1 ? iA != 2 ? iA != 6 ? iA != 11 ? iA != 21 ? "null" : "FROM_DEFAULT_COUNTRY" : "FROM_NUMBER_WITHOUT_PLUS_SIGN" : "FROM_NUMBER_WITH_IDD" : "FROM_NUMBER_WITH_PLUS_SIGN" : "UNSPECIFIED";
        switch (str.hashCode()) {
            case -1655163414:
                if (!str.equals("FROM_NUMBER_WITH_PLUS_SIGN")) {
                    c = 65535;
                    break;
                } else {
                    c = 1;
                    break;
                }
            case -702235158:
                if (str.equals("FROM_NUMBER_WITHOUT_PLUS_SIGN")) {
                    c = 3;
                    break;
                }
                break;
            case 526786327:
                if (str.equals("UNSPECIFIED")) {
                    c = 0;
                    break;
                }
                break;
            case 1308390705:
                if (str.equals("FROM_NUMBER_WITH_IDD")) {
                    c = 2;
                    break;
                }
                break;
            case 1337199811:
                if (str.equals("FROM_DEFAULT_COUNTRY")) {
                    c = 4;
                    break;
                }
                break;
        }
        if (c == 0) {
            return 1;
        }
        if (c == 1) {
            return 2;
        }
        if (c == 2) {
            return 3;
        }
        if (c == 3) {
            return 4;
        }
        if (c == 4) {
            return 5;
        }
        throw new IllegalArgumentException();
    }
}
