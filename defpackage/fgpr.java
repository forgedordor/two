package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fgpr implements fgqf, fgqd {
    public static final fgpr a;
    static final int b;
    static final int c;
    private static final List d;
    private static final Map e;
    private static final List f;
    private static final /* synthetic */ fgpr[] g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        fgpr fgprVar = new fgpr();
        a = fgprVar;
        g = new fgpr[]{fgprVar};
        f = new ArrayList();
        ArrayList<String> arrayList = new ArrayList(fgmz.b);
        d = arrayList;
        Collections.sort(arrayList);
        e = new HashMap();
        int iMax = 0;
        int iMax2 = 0;
        for (String str : arrayList) {
            int iIndexOf = str.indexOf(47);
            if (iIndexOf >= 0) {
                iIndexOf = iIndexOf < str.length() ? iIndexOf + 1 : iIndexOf;
                iMax2 = Math.max(iMax2, iIndexOf);
                String strSubstring = str.substring(0, iIndexOf + 1);
                String strSubstring2 = str.substring(iIndexOf);
                Map map = e;
                if (!map.containsKey(strSubstring)) {
                    map.put(strSubstring, new ArrayList());
                }
                ((List) map.get(strSubstring)).add(strSubstring2);
            } else {
                f.add(str);
            }
            iMax = Math.max(iMax, str.length());
        }
        b = iMax;
        c = iMax2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private fgpr() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static fgpr[] values() {
        return (fgpr[]) g.clone();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgqd
    public final int a() {
        return b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgqf
    public final int b() {
        return b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0053, code lost:
    
        r3 = 0;
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0059, code lost:
    
        if (r3 >= r0.size()) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005b, code lost:
    
        r5 = (java.lang.String) r0.get(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0065, code lost:
    
        if (defpackage.fgpw.c(r11, r2, r5) == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0067, code lost:
    
        if (r4 == null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0071, code lost:
    
        if (r5.length() <= r4.length()) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0073, code lost:
    
        r4 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0074, code lost:
    
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0077, code lost:
    
        if (r4 == null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0079, code lost:
    
        r10.f(defpackage.fgmz.i(java.lang.String.valueOf(r1).concat(r4)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x008d, code lost:
    
        return r2 + r4.length();
     */
    @Override // defpackage.fgqd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int c(fgpz fgpzVar, CharSequence charSequence, int i) {
        String str;
        int length;
        String str2;
        List list = f;
        int length2 = charSequence.length();
        int iMin = Math.min(length2, c + i);
        int i2 = i;
        while (true) {
            if (i2 >= iMin) {
                str = "";
                length = i;
                break;
            }
            int i3 = i2 + 1;
            if (charSequence.charAt(i2) == '/') {
                String string = charSequence.subSequence(i, i3).toString();
                length = string.length() + i;
                if (i2 < length2 - 1) {
                    str2 = string + charSequence.charAt(i3);
                } else {
                    str2 = string;
                }
                List list2 = (List) e.get(str2);
                if (list2 != null) {
                    str = string;
                    list = list2;
                }
            } else {
                i2 = i3;
            }
        }
        return ~i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgqf
    public final void d(Appendable appendable, long j, fgmq fgmqVar, int i, fgmz fgmzVar, Locale locale) throws IOException {
        appendable.append(fgmzVar != null ? fgmzVar.c : "");
    }
}
