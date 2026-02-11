package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fgio extends fgmg {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004d  */
    @Override // defpackage.fgmj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fgmk a(fgml fgmlVar, fgil fgilVar) {
        fgip fgipVar;
        fgin fginVar = (fgin) fgmlVar;
        int i = fginVar.g;
        if (i >= 4) {
            return null;
        }
        int i2 = fginVar.f;
        CharSequence charSequence = fginVar.c.a;
        int length = charSequence.length();
        int i3 = 0;
        int i4 = 0;
        for (int i5 = i2; i5 < length; i5++) {
            char cCharAt = charSequence.charAt(i5);
            if (cCharAt == '`') {
                i3++;
            } else {
                if (cCharAt != '~') {
                    break;
                }
                i4++;
            }
        }
        if (i3 < 3 || i4 != 0) {
            fgipVar = (i4 < 3 || i3 != 0) ? null : new fgip('~', i4, i);
        } else if (fgmp.a('`', charSequence, i2 + i3) == -1) {
            fgipVar = new fgip('`', i3, i);
        }
        if (fgipVar == null) {
            return null;
        }
        fgig fgigVar = new fgig(fgipVar);
        fgigVar.b = i2 + fgipVar.a.a.intValue();
        return fgigVar;
    }
}
