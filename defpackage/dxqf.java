package defpackage;

import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dxqf {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0032, code lost:
    
        r0.c(r6);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ekhx a(String str) throws NumberFormatException {
        Iterable iterableG = ejxk.d(",").g(str);
        ekhv ekhvVar = new ekhv();
        Iterator it = iterableG.iterator();
        while (it.hasNext()) {
            int i = Integer.parseInt((String) it.next());
            dxwd[] dxwdVarArrValues = dxwd.values();
            int length = dxwdVarArrValues.length;
            for (int i2 = 0; i2 < length; i2++) {
                dxwd dxwdVar = dxwdVarArrValues[i2];
                if (dxwdVar.c == i) {
                    break;
                }
            }
            throw new IllegalArgumentException(String.format("Notification channel %d is not supported.", Integer.valueOf(i)));
        }
        return ekhvVar.g();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String b(ekhx ekhxVar) {
        StringBuilder sb = new StringBuilder();
        ekgb ekgbVarG = ekhxVar.g();
        for (int i = 0; i < ekgbVarG.size(); i++) {
            sb.append(((dxwd) ekgbVarG.get(i)).c);
            if (i < ekhxVar.size() - 1) {
                sb.append(",");
            }
        }
        return sb.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final int c(int i) {
        int[] iArrA = dxhg.a();
        for (int i2 = 0; i2 < 5; i2++) {
            int i3 = iArrA[i2];
            if (i3 == 0) {
                throw null;
            }
            if (i3 == i) {
                return i3;
            }
        }
        throw new IllegalArgumentException(String.format("Account type %d is not supported.", Integer.valueOf(i)));
    }
}
