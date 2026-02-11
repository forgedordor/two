package defpackage;

import android.net.Uri;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dzxt {
    private final cvw a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dzxt(cvw cvwVar) {
        this.a = cvwVar;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: STR_CONCAT 
      (r3v0 java.lang.String)
      (wrap:java.lang.String:0x0000: INVOKE (r2v0 dzzh) VIRTUAL call: dzzh.d():java.lang.String A[MD:():java.lang.String (m), WRAPPED] (LINE:1))
      (": ")
      (wrap:java.lang.String:0x0004: INVOKE (r1v0 java.lang.Object) STATIC call: java.lang.String.valueOf(java.lang.Object):java.lang.String A[MD:(java.lang.Object):java.lang.String (c), WRAPPED] (LINE:5))
     A[MD:():java.lang.String (c), SYNTHETIC] (LINE:28) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static /* synthetic */ String b(Object obj, dzzh dzzhVar, String str) {
        return str + dzzhVar.d() + ": " + String.valueOf(obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0016 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String a(Uri uri, String str, String str2, String str3) {
        cvw cvwVar;
        if (uri == null) {
            if (str == null) {
                cvwVar = null;
            }
            if (cvwVar != null) {
                return null;
            }
            if (str2 != null) {
                str3 = str2.concat(String.valueOf(str3));
            }
            return (String) cvwVar.get(str3);
        }
        str = uri.toString();
        cvwVar = (cvw) this.a.get(str);
        if (cvwVar != null) {
        }
    }
}
