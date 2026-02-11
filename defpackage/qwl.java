package defpackage;

import java.io.IOException;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class qwl {
    final String[] a;
    final fffn b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private qwl(String[] strArr, fffn fffnVar) {
        this.a = strArr;
        this.b = fffnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003a A[Catch: IOException -> 0x006b, TryCatch #0 {IOException -> 0x006b, blocks: (B:2:0x0000, B:3:0x000a, B:5:0x000d, B:7:0x001e, B:9:0x0026, B:19:0x003a, B:20:0x003d, B:21:0x0042, B:23:0x0047, B:24:0x004a, B:25:0x0059), top: B:30:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static qwl a(String... strArr) {
        String str;
        try {
            fffd[] fffdVarArr = new fffd[strArr.length];
            ffez ffezVar = new ffez();
            for (int i = 0; i < strArr.length; i++) {
                String str2 = strArr[i];
                String[] strArr2 = qwn.a;
                ffezVar.P(34);
                int length = str2.length();
                int i2 = 0;
                for (int i3 = 0; i3 < length; i3++) {
                    char cCharAt = str2.charAt(i3);
                    if (cCharAt < 128) {
                        str = strArr2[cCharAt];
                        if (str != null) {
                            if (i2 < i3) {
                                ffezVar.V(str2, i2, i3);
                            }
                            ffezVar.ac(str);
                            i2 = i3 + 1;
                        }
                    } else {
                        if (cCharAt == 8232) {
                            str = "\\u2028";
                        } else if (cCharAt == 8233) {
                            str = "\\u2029";
                        }
                        if (i2 < i3) {
                        }
                        ffezVar.ac(str);
                        i2 = i3 + 1;
                    }
                }
                if (i2 < length) {
                    ffezVar.V(str2, i2, length);
                }
                ffezVar.P(34);
                ffezVar.d();
                fffdVarArr[i] = ffezVar.u();
            }
            return new qwl((String[]) strArr.clone(), fffn.a.a(fffdVarArr));
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: STR_CONCAT 
      (r3v0 java.lang.String)
      (wrap:java.lang.String:0x0004: INVOKE (wrap:int:0x0000: INVOKE (r2v0 qwo) VIRTUAL call: qwo.q():int A[MD:():int (m), WRAPPED] (LINE:1)) STATIC call: qwm.a(int):java.lang.String A[MD:(int):java.lang.String (m), WRAPPED] (LINE:5))
      (" at path ")
      (wrap:java.lang.String:0x0008: INVOKE (r2v0 qwo) VIRTUAL call: qwn.e():java.lang.String A[MD:():java.lang.String (m), WRAPPED] (LINE:9))
     A[MD:():java.lang.String (c), SYNTHETIC] (LINE:32) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static /* synthetic */ String b(qwo qwoVar, String str) {
        return str + qwm.a(qwoVar.q()) + " at path " + qwoVar.e();
    }
}
