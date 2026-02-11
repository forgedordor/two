package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class nux {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(nva nvaVar, nvm nvmVar, meo meoVar) {
        int i;
        boolean z;
        long j = nvmVar.b;
        if (j == -9223372036854775807L) {
            i = 0;
        } else {
            int iB = nvaVar.b(j);
            if (iB == -1) {
                iB = nvaVar.a();
            }
            if (iB > 0) {
                int i2 = iB - 1;
                i = nvaVar.c(i2) == j ? i2 : iB;
            }
        }
        if (j == -9223372036854775807L || i >= nvaVar.a()) {
            z = false;
        } else {
            List listE = nvaVar.e(j);
            long jC = nvaVar.c(i);
            if (!listE.isEmpty() && j < jC) {
                meoVar.a(new nut(listE, j, jC - j));
                z = true;
            }
        }
        for (int i3 = i; i3 < nvaVar.a(); i3++) {
            b(nvaVar, i3, meoVar);
        }
        if (nvmVar.c) {
            if (z) {
                i--;
            }
            for (int i4 = 0; i4 < i; i4++) {
                b(nvaVar, i4, meoVar);
            }
            if (z) {
                meoVar.a(new nut(nvaVar.e(j), nvaVar.c(i), j - nvaVar.c(i)));
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void b(nva nvaVar, int i, meo meoVar) {
        long jC = nvaVar.c(i);
        List listE = nvaVar.e(jC);
        if (listE.isEmpty()) {
            return;
        }
        if (i == nvaVar.a() - 1) {
            throw new IllegalStateException();
        }
        long jC2 = nvaVar.c(i + 1) - nvaVar.c(i);
        if (jC2 > 0) {
            meoVar.a(new nut(listE, jC, jC2));
        }
    }
}
