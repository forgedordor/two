package defpackage;

import java.util.Collection;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class pip {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final String a(Collection collection) {
        return !collection.isEmpty() ? fdey.m(fdey.j(new fdhb(fcva.aF(collection, ",\n", "\n", "\n", null, 56)), new fdap() { // from class: fdgp
            public final /* synthetic */ String a = "    ";

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                String str = (String) obj;
                str.getClass();
                boolean zH = fdgn.H(str);
                String str2 = this.a;
                return zH ? str.length() >= str2.length() ? str : str2 : str2.concat(str);
            }
        }), "\n", 62).concat("},") : " }";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final String b(pim pimVar) {
        StringBuilder sb = new StringBuilder("\n            |TableInfo {\n            |    name = '");
        sb.append(pimVar.a);
        sb.append("',\n            |    columns = {");
        sb.append(a(fcva.al(pimVar.b.values(), new pin())));
        sb.append("\n            |    foreignKeys = {");
        sb.append(a(pimVar.c));
        sb.append("\n            |    indices = {");
        Set set = pimVar.d;
        sb.append(a(set != null ? fcva.al(set, new pio()) : fcvo.a));
        sb.append("\n            |}\n        ");
        return fdgn.c(sb.toString(), "|");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void c(Collection collection) {
        fdey.m(fdey.j(new fdhb(fcva.aF(collection, ",", null, null, null, 62)), new fdap() { // from class: fdgp
            public final /* synthetic */ String a = "    ";

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                String str = (String) obj;
                str.getClass();
                boolean zH = fdgn.H(str);
                String str2 = this.a;
                return zH ? str.length() >= str2.length() ? str : str2 : str2.concat(str);
            }
        }), "\n", 62);
        fdey.m(fdey.j(new fdhb(" }"), new fdap() { // from class: fdgp
            public final /* synthetic */ String a = "    ";

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                String str = (String) obj;
                str.getClass();
                boolean zH = fdgn.H(str);
                String str2 = this.a;
                return zH ? str.length() >= str2.length() ? str : str2 : str2.concat(str);
            }
        }), "\n", 62);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void d(Collection collection) {
        fdey.m(fdey.j(new fdhb(fcva.aF(collection, ",", null, null, null, 62)), new fdap() { // from class: fdgp
            public final /* synthetic */ String a = "    ";

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                String str = (String) obj;
                str.getClass();
                boolean zH = fdgn.H(str);
                String str2 = this.a;
                return zH ? str.length() >= str2.length() ? str : str2 : str2.concat(str);
            }
        }), "\n", 62);
        fdey.m(fdey.j(new fdhb("},"), new fdap() { // from class: fdgp
            public final /* synthetic */ String a = "    ";

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                String str = (String) obj;
                str.getClass();
                boolean zH = fdgn.H(str);
                String str2 = this.a;
                return zH ? str.length() >= str2.length() ? str : str2 : str2.concat(str);
            }
        }), "\n", 62);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean e(String str, String str2) {
        if (fdbq.f(str, str2)) {
            return true;
        }
        if (str.length() != 0) {
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i < str.length()) {
                    char cCharAt = str.charAt(i);
                    int i4 = i3 + 1;
                    if (i3 == 0) {
                        if (cCharAt != '(') {
                            break;
                        }
                        i3 = 0;
                        cCharAt = '(';
                        if (cCharAt != '(') {
                        }
                        i++;
                        i3 = i4;
                    } else {
                        if (cCharAt != '(') {
                            i2++;
                        } else if (cCharAt == ')' && i2 - 1 == 0 && i3 != str.length() - 1) {
                            break;
                        }
                        i++;
                        i3 = i4;
                    }
                } else if (i2 == 0) {
                    String strSubstring = str.substring(1, str.length() - 1);
                    strSubstring.getClass();
                    return fdbq.f(fdgn.x(strSubstring).toString(), str2);
                }
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean f(pim pimVar, Object obj) {
        Set set;
        if (pimVar == obj) {
            return true;
        }
        if (!(obj instanceof pim)) {
            return false;
        }
        pim pimVar2 = (pim) obj;
        if (!fdbq.f(pimVar.a, pimVar2.a) || !fdbq.f(pimVar.b, pimVar2.b) || !fdbq.f(pimVar.c, pimVar2.c)) {
            return false;
        }
        Set set2 = pimVar.d;
        if (set2 == null || (set = pimVar2.d) == null) {
            return true;
        }
        return fdbq.f(set2, set);
    }
}
