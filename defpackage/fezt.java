package defpackage;

import androidx.car.app.model.Alert;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fezt implements feyr {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r24v0, resolved type: fezh */
    /* JADX DEBUG: Multi-variable search result rejected for r24v1, resolved type: fezh */
    /* JADX DEBUG: Multi-variable search result rejected for r24v2, resolved type: fezh */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f3  */
    @Override // defpackage.feyr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fezh a(ffba ffbaVar) throws NumberFormatException {
        boolean z;
        fezh fezhVar;
        int i;
        feyn feynVar;
        String string;
        int iA;
        System.currentTimeMillis();
        fezb fezbVar = ffbaVar.c;
        fexi fexiVar = fezbVar.f;
        boolean z2 = true;
        if (fexiVar == null) {
            feyn feynVar2 = fezbVar.c;
            int i2 = fexi.j;
            int iA2 = feynVar2.a();
            boolean z3 = true;
            int i3 = 0;
            String str = null;
            boolean z4 = false;
            boolean z5 = false;
            int iH = -1;
            int iH2 = -1;
            boolean z6 = false;
            boolean z7 = false;
            boolean z8 = false;
            int iH3 = -1;
            int iH4 = -1;
            boolean z9 = false;
            boolean z10 = false;
            boolean z11 = false;
            while (i3 < iA2) {
                String strC = feynVar2.c(i3);
                String strD = feynVar2.d(i3);
                if (fdgn.j(strC, "Cache-Control", z2)) {
                    if (str == null) {
                        str = strD;
                    }
                    i = 0;
                    while (i < strD.length()) {
                        int iA3 = fexh.a(strD, "=,;", i);
                        int i4 = iA3 + 1;
                        String strSubstring = strD.substring(i, iA3);
                        strSubstring.getClass();
                        String string2 = fdgn.x(strSubstring).toString();
                        boolean z12 = z2;
                        if (iA3 != strD.length()) {
                            feynVar = feynVar2;
                            if (strD.charAt(iA3) != ',' && strD.charAt(iA3) != ';') {
                                byte[] bArr = fezr.a;
                                strD.getClass();
                                int length = i4;
                                while (true) {
                                    if (length >= strD.length()) {
                                        length = strD.length();
                                        break;
                                    }
                                    char cCharAt = strD.charAt(length);
                                    if (cCharAt != ' ' && cCharAt != '\t') {
                                        break;
                                    }
                                    length++;
                                }
                                if (length >= strD.length() || strD.charAt(length) != '\"') {
                                    iA = fexh.a(strD, ",;", length);
                                    String strSubstring2 = strD.substring(length, iA);
                                    strSubstring2.getClass();
                                    string = fdgn.x(strSubstring2).toString();
                                } else {
                                    int i5 = length + 1;
                                    int iN = fdgn.N(strD, '\"', i5, 4);
                                    string = strD.substring(i5, iN);
                                    string.getClass();
                                    iA = iN + 1;
                                }
                                i4 = iA;
                            }
                            if (!fdgn.j("no-cache", string2, z12)) {
                                z2 = z12;
                                z4 = z2;
                            } else if (fdgn.j("no-store", string2, z12)) {
                                z2 = z12;
                                z5 = z2;
                            } else {
                                if (fdgn.j("max-age", string2, z12)) {
                                    iH = fezr.h(string, -1);
                                } else if (fdgn.j("s-maxage", string2, z12)) {
                                    iH2 = fezr.h(string, -1);
                                } else if (fdgn.j("private", string2, z12)) {
                                    z2 = z12;
                                    z6 = z2;
                                } else if (fdgn.j("public", string2, z12)) {
                                    z2 = z12;
                                    z7 = z2;
                                } else if (fdgn.j("must-revalidate", string2, z12)) {
                                    z2 = z12;
                                    z8 = z2;
                                } else if (fdgn.j("max-stale", string2, z12)) {
                                    iH3 = fezr.h(string, Alert.DURATION_SHOW_INDEFINITELY);
                                } else if (fdgn.j("min-fresh", string2, z12)) {
                                    iH4 = fezr.h(string, -1);
                                } else if (fdgn.j("only-if-cached", string2, z12)) {
                                    z2 = z12;
                                    z9 = z2;
                                } else if (fdgn.j("no-transform", string2, z12)) {
                                    z2 = z12;
                                    z10 = z2;
                                } else {
                                    z2 = z12;
                                    if (fdgn.j("immutable", string2, z12)) {
                                        z11 = z2;
                                    }
                                }
                                z2 = z12;
                            }
                            i = i4;
                            feynVar2 = feynVar;
                        } else {
                            feynVar = feynVar2;
                        }
                        string = null;
                        if (!fdgn.j("no-cache", string2, z12)) {
                        }
                        i = i4;
                        feynVar2 = feynVar;
                    }
                    i3++;
                    z2 = z2;
                    feynVar2 = feynVar2;
                } else if (!fdgn.j(strC, "Pragma", z2)) {
                    i3++;
                    z2 = z2;
                    feynVar2 = feynVar2;
                }
                z3 = false;
                i = 0;
                while (i < strD.length()) {
                }
                i3++;
                z2 = z2;
                feynVar2 = feynVar2;
            }
            z = z2;
            fezhVar = 0;
            fexi fexiVar2 = new fexi(z4, z5, iH, iH2, z6, z7, z8, iH3, iH4, z9, z10, z11, z != z3 ? null : str);
            fezbVar.f = fexiVar2;
            fexiVar = fexiVar2;
        } else {
            z = true;
            fezhVar = 0;
        }
        if (z == fexiVar.i) {
            fezbVar = fezhVar;
        }
        if (fezbVar != null) {
            fezh fezhVarB = ffbaVar.b(fezbVar);
            fezg fezgVar = new fezg(fezhVarB);
            fezh fezhVarA = fezs.a(fezhVar);
            fezg.b("cacheResponse", fezhVarA);
            fezgVar.h = fezhVarA;
            fezh fezhVarA2 = fezs.a(fezhVarB);
            fezg.b("networkResponse", fezhVarA2);
            fezgVar.g = fezhVarA2;
            return fezgVar.a();
        }
        fezg fezgVar2 = new fezg();
        fezgVar2.a = ffbaVar.c;
        fezgVar2.d(feyz.b);
        fezgVar2.b = 504;
        fezgVar2.c = "Unsatisfiable Request (only-if-cached)";
        fezgVar2.f = fezr.c;
        fezgVar2.j = -1L;
        fezgVar2.k = System.currentTimeMillis();
        return fezgVar2.a();
    }
}
