package defpackage;

import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fgis extends fgmg {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004e A[SYNTHETIC] */
    @Override // defpackage.fgmj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fgmk a(fgml fgmlVar, fgil fgilVar) {
        Pattern pattern;
        fgin fginVar = (fgin) fgmlVar;
        int i = fginVar.f;
        CharSequence charSequence = fginVar.c.a;
        if (fginVar.g >= 4 || charSequence.charAt(i) != '<') {
            return null;
        }
        int i2 = 1;
        while (true) {
            int i3 = 7;
            if (i2 > 7) {
                return null;
            }
            if (i2 != 7) {
                Pattern[] patternArr = fgit.a[i2];
                pattern = patternArr[0];
                Pattern pattern2 = patternArr[1];
                if (!pattern.matcher(charSequence.subSequence(i, charSequence.length())).find()) {
                    fgig fgigVar = new fgig(new fgit(pattern2));
                    fgigVar.b = fginVar.d;
                    return fgigVar;
                }
                i3 = i2;
            } else if (!(fgilVar.a.b() instanceof fglj) && !fgmlVar.a().f()) {
                i2 = 7;
                Pattern[] patternArr2 = fgit.a[i2];
                pattern = patternArr2[0];
                Pattern pattern22 = patternArr2[1];
                if (!pattern.matcher(charSequence.subSequence(i, charSequence.length())).find()) {
                }
            }
            i2 = i3 + 1;
        }
    }
}
