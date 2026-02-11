package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fghz extends fgmg {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ac  */
    @Override // defpackage.fgmj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fgmk a(fgml fgmlVar, fgil fgilVar) {
        int i;
        boolean z;
        int i2;
        List list = fgilVar.a().a;
        if (list.size() == 1 && fgmp.a('|', ((fgly) list.get(0)).a, 0) != -1) {
            fgin fginVar = (fgin) fgmlVar;
            fgly fglyVar = fginVar.c;
            CharSequence charSequence = fglyVar.a(fginVar.d, fglyVar.a.length()).a;
            ArrayList arrayList = new ArrayList();
            int i3 = 0;
            boolean z2 = false;
            int i4 = 0;
            while (true) {
                if (i3 >= charSequence.length()) {
                    if (!z2) {
                        break;
                    }
                } else {
                    char cCharAt = charSequence.charAt(i3);
                    if (cCharAt == '\t' || cCharAt == ' ') {
                        i3++;
                    } else if (cCharAt == '-' || cCharAt == ':') {
                        if (i4 == 0 && !arrayList.isEmpty()) {
                            break;
                        }
                        if (cCharAt == ':') {
                            i3++;
                            i = 1;
                        } else {
                            i = 0;
                        }
                        int i5 = i;
                        boolean z3 = false;
                        while (i3 < charSequence.length() && charSequence.charAt(i3) == '-') {
                            i3++;
                            i++;
                            z3 = true;
                        }
                        if (!z3) {
                            break;
                        }
                        if (i3 >= charSequence.length() || charSequence.charAt(i3) != ':') {
                            z = false;
                        } else {
                            i3++;
                            i++;
                            z = true;
                        }
                        if (i5 == 0) {
                            i2 = i5 == 0 ? 1 : z ? 3 : 0;
                            arrayList.add(new fgia(i2, i));
                            i4 = 0;
                        } else if (z) {
                            i2 = 2;
                            arrayList.add(new fgia(i2, i));
                            i4 = 0;
                        } else {
                            z = false;
                            if (i5 == 0) {
                            }
                            arrayList.add(new fgia(i2, i));
                            i4 = 0;
                        }
                    } else {
                        if (cCharAt != '|') {
                            break;
                        }
                        i3++;
                        i4++;
                        if (i4 > 1) {
                            break;
                        }
                        z2 = true;
                    }
                }
            }
            arrayList = null;
            if (arrayList != null && !arrayList.isEmpty()) {
                fgly fglyVar2 = (fgly) list.get(0);
                if (arrayList.size() >= fgib.a(fglyVar2).size()) {
                    fgig fgigVar = new fgig(new fgib(arrayList, fglyVar2));
                    fgigVar.b = fginVar.d;
                    fgigVar.a();
                    return fgigVar;
                }
            }
        }
        return null;
    }
}
