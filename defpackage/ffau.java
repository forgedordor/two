package defpackage;

import java.io.IOException;
import java.net.ProtocolException;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ffau implements feyr {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:59:0x011e A[Catch: IOException -> 0x0163, TryCatch #1 {IOException -> 0x0163, blocks: (B:43:0x0098, B:44:0x009f, B:52:0x00c3, B:53:0x00de, B:55:0x0102, B:57:0x0114, B:65:0x012a, B:67:0x012e, B:72:0x013c, B:73:0x015d, B:59:0x011e, B:75:0x015f, B:76:0x0162, B:54:0x00e3), top: B:86:0x0098, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x012a A[Catch: IOException -> 0x0163, PHI: r11
      0x012a: PHI (r11v4 int) = (r11v3 int), (r11v5 int) binds: [B:61:0x0123, B:64:0x0129] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {IOException -> 0x0163, blocks: (B:43:0x0098, B:44:0x009f, B:52:0x00c3, B:53:0x00de, B:55:0x0102, B:57:0x0114, B:65:0x012a, B:67:0x012e, B:72:0x013c, B:73:0x015d, B:59:0x011e, B:75:0x015f, B:76:0x0162, B:54:0x00e3), top: B:86:0x0098, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x012e A[Catch: IOException -> 0x0163, TryCatch #1 {IOException -> 0x0163, blocks: (B:43:0x0098, B:44:0x009f, B:52:0x00c3, B:53:0x00de, B:55:0x0102, B:57:0x0114, B:65:0x012a, B:67:0x012e, B:72:0x013c, B:73:0x015d, B:59:0x011e, B:75:0x015f, B:76:0x0162, B:54:0x00e3), top: B:86:0x0098, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x013c A[Catch: IOException -> 0x0163, TryCatch #1 {IOException -> 0x0163, blocks: (B:43:0x0098, B:44:0x009f, B:52:0x00c3, B:53:0x00de, B:55:0x0102, B:57:0x0114, B:65:0x012a, B:67:0x012e, B:72:0x013c, B:73:0x015d, B:59:0x011e, B:75:0x015f, B:76:0x0162, B:54:0x00e3), top: B:86:0x0098, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0098 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.feyr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fezh a(ffba ffbaVar) throws IOException {
        fezg fezgVarA;
        fezh fezhVarA;
        int i;
        fezh fezhVarA2;
        fezk fezkVar;
        fezf fezfVar;
        ffae ffaeVar = ffbaVar.b;
        ffaeVar.getClass();
        fezb fezbVar = ffbaVar.c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        IOException e = null;
        try {
            try {
                ffaeVar.c.i(fezbVar);
            } catch (IOException e2) {
                ffaeVar.d(e2);
                throw e2;
            }
        } catch (IOException e3) {
            fezgVarA = null;
            e = e3;
        }
        try {
            if (!ffaz.a(fezbVar.b) || (fezfVar = fezbVar.d) == null) {
                ffaeVar.c();
                fezgVarA = null;
            } else {
                if (fdgn.j("100-continue", fezbVar.a("Expect"), true)) {
                    try {
                        ffaeVar.c.h();
                        fezgVarA = ffaeVar.a(true);
                    } catch (IOException e4) {
                        ffaeVar.d(e4);
                        throw e4;
                    }
                } else {
                    fezgVarA = null;
                }
                if (fezgVarA == null) {
                    fezf fezfVar2 = fezbVar.d;
                    fezfVar2.getClass();
                    long jA = fezfVar2.a();
                    fffa fffaVarA = fffl.a(new ffac(ffaeVar, ffaeVar.c.d(fezbVar, jA), jA));
                    fezfVar.c(fffaVarA);
                    fffaVarA.close();
                } else {
                    ffaeVar.c();
                    if (!ffaeVar.e.i()) {
                        ffaeVar.b();
                    }
                }
            }
        } catch (IOException e5) {
            e = e5;
            if ((e instanceof ffbo) || !ffaeVar.d) {
                throw e;
            }
            if (fezgVarA == null) {
            }
            fezgVarA.a = fezbVar;
            ffam ffamVar = ffaeVar.e;
            fezgVarA.d = ffamVar.d;
            fezgVarA.j = jCurrentTimeMillis;
            fezgVarA.k = System.currentTimeMillis();
            fezhVarA = fezgVarA.a();
            i = fezhVarA.d;
            if (i != 100) {
            }
            fezg fezgVarA2 = ffaeVar.a(false);
            fezgVarA2.getClass();
            fezgVarA2.a = fezbVar;
            fezgVarA2.d = ffamVar.d;
            fezgVarA2.j = jCurrentTimeMillis;
            fezgVarA2.k = System.currentTimeMillis();
            fezhVarA = fezgVarA2.a();
            i = fezhVarA.d;
            fezg fezgVar = new fezg(fezhVarA);
            try {
                String strB = fezh.b(fezhVarA, ffho.a);
                ffax ffaxVar = ffaeVar.c;
                long jA2 = ffaxVar.a(fezhVarA);
                fezgVar.f = new ffbb(strB, jA2, new fffv(new ffad(ffaeVar, ffaxVar.e(fezhVarA), jA2)));
                fezhVarA2 = fezgVar.a();
                if (!fdgn.j("close", fezhVarA2.a.a("Connection"), true)) {
                    ffaeVar.b();
                }
                if (i == 204) {
                }
                return fezhVarA2;
            } catch (IOException e6) {
                ffaeVar.d(e6);
                throw e6;
            }
        }
        try {
            ffaeVar.c.g();
            if (fezgVarA == null) {
                try {
                    fezgVarA = ffaeVar.a(false);
                    fezgVarA.getClass();
                } catch (IOException e7) {
                    if (e == null) {
                        throw e7;
                    }
                    fcsw.a(e, e7);
                    throw e;
                }
            }
            fezgVarA.a = fezbVar;
            ffam ffamVar2 = ffaeVar.e;
            fezgVarA.d = ffamVar2.d;
            fezgVarA.j = jCurrentTimeMillis;
            fezgVarA.k = System.currentTimeMillis();
            fezhVarA = fezgVarA.a();
            i = fezhVarA.d;
            if (i != 100 || (i >= 102 && i < 200)) {
                fezg fezgVarA22 = ffaeVar.a(false);
                fezgVarA22.getClass();
                fezgVarA22.a = fezbVar;
                fezgVarA22.d = ffamVar2.d;
                fezgVarA22.j = jCurrentTimeMillis;
                fezgVarA22.k = System.currentTimeMillis();
                fezhVarA = fezgVarA22.a();
                i = fezhVarA.d;
            }
            fezg fezgVar2 = new fezg(fezhVarA);
            String strB2 = fezh.b(fezhVarA, ffho.a);
            ffax ffaxVar2 = ffaeVar.c;
            long jA22 = ffaxVar2.a(fezhVarA);
            fezgVar2.f = new ffbb(strB2, jA22, new fffv(new ffad(ffaeVar, ffaxVar2.e(fezhVarA), jA22)));
            fezhVarA2 = fezgVar2.a();
            if (!fdgn.j("close", fezhVarA2.a.a("Connection"), true) || fdgn.j("close", fezh.b(fezhVarA2, "Connection"), true)) {
                ffaeVar.b();
            }
            if (i == 204) {
                fezkVar = fezhVarA2.g;
                if ((fezkVar == null ? fezkVar.a() : -1L) > 0) {
                    throw new ProtocolException("HTTP " + i + " had non-zero Content-Length: " + Long.valueOf(fezkVar.a()));
                }
            } else if (i == 205) {
                i = 205;
                fezkVar = fezhVarA2.g;
                if ((fezkVar == null ? fezkVar.a() : -1L) > 0) {
                }
            }
            return fezhVarA2;
        } catch (IOException e8) {
            ffaeVar.d(e8);
            throw e8;
        }
    }
}
