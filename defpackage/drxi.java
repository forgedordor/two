package defpackage;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: PG */
/* loaded from: classes4.dex */
public abstract class drxi implements AutoCloseable {
    public static final ekrg a = ekrg.c("com/google/android/libraries/inputmethod/restrictionmanagers/FlagRestrictionManager");
    public final ejwi b;
    private final drxj e;
    public final AtomicReference d = new AtomicReference(null);
    private final int f = 3;
    public final boolean c = true;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public drxi(ejwi ejwiVar, drxj drxjVar) {
        this.b = ejwiVar;
        this.e = drxjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean b(String str) {
        return str.length() == 1 && str.charAt(0) == '-';
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean d(String str) {
        return str.length() == 1 && str.charAt(0) == '*';
    }

    public abstract Object a(String str);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(String str) {
        drxh drxhVar;
        List<String> listI = this.e.b.i(str);
        if (listI.isEmpty()) {
            drxhVar = drxh.b;
        } else if (listI.size() == 1) {
            String str2 = (String) ekis.l(listI);
            if (d(str2)) {
                drxhVar = drxh.a;
            } else if (b(str2)) {
                drxhVar = drxh.b;
            } else {
                ekhv ekhvVar = new ekhv();
                ekhv ekhvVar2 = new ekhv();
                for (String strSubstring : listI) {
                    if (!d(strSubstring) && !b(strSubstring)) {
                        boolean z = false;
                        if (strSubstring.charAt(0) == '-') {
                            strSubstring = strSubstring.substring(1);
                        } else {
                            z = true;
                        }
                        try {
                            (true != z ? ekhvVar2 : ekhvVar).c(a(strSubstring));
                        } catch (Exception e) {
                            ((ekrd) ((ekrd) ((ekrd) a.i()).g(e)).h("com/google/android/libraries/inputmethod/restrictionmanagers/FlagRestrictionManager", "processFlag", 267, "FlagRestrictionManager.java")).t("failed to parse %s", strSubstring);
                        }
                    } else if (drxl.a) {
                        ((ekrd) ((ekrd) a.i()).h("com/google/android/libraries/inputmethod/restrictionmanagers/FlagRestrictionManager", "processFlag", 255, "FlagRestrictionManager.java")).D("Dropped invalid item '%s' from '%s'", strSubstring, str);
                    }
                }
                ekhx ekhxVarG = ekhvVar.g();
                ekhx ekhxVarG2 = ekhvVar2.g();
                if (drxl.a) {
                    if (ekhxVarG.isEmpty() && ekhxVarG2.isEmpty()) {
                        ((ekrd) ((ekrd) a.i()).h("com/google/android/libraries/inputmethod/restrictionmanagers/FlagRestrictionManager", "processFlag", 274, "FlagRestrictionManager.java")).t("All items are invalid in '%s'", str);
                    } else if (!ekhxVarG.isEmpty() && !ekhxVarG2.isEmpty()) {
                        ((ekrd) ((ekrd) a.g()).h("com/google/android/libraries/inputmethod/restrictionmanagers/FlagRestrictionManager", "processFlag", 276, "FlagRestrictionManager.java")).D("Allowlisted and blocklisted items can be reduced to only allowlisted: '%s' -> '%s'", str, ejwc.d(',').b(ekhxVarG));
                    }
                }
                drxhVar = new drxh();
            }
        }
        this.d.set(drxhVar);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
