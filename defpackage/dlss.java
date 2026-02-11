package defpackage;

import android.content.res.Resources;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dlss {
    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x000c: CAST (int) (wrap:float:0x000b: ARITH (r1v0 int) * (wrap:float:0x0008: IGET 
      (wrap:android.util.DisplayMetrics:0x0004: INVOKE 
      (wrap:android.content.res.Resources:0x0000: INVOKE  STATIC call: android.content.res.Resources.getSystem():android.content.res.Resources A[MD:():android.content.res.Resources (c), WRAPPED] (LINE:1))
     VIRTUAL call: android.content.res.Resources.getDisplayMetrics():android.util.DisplayMetrics A[MD:():android.util.DisplayMetrics (c), WRAPPED] (LINE:5))
     A[WRAPPED] (LINE:9) android.util.DisplayMetrics.density float) A[WRAPPED] (LINE:12)) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ int a(int i) {
        return (int) (i * Resources.getSystem().getDisplayMetrics().density);
    }
}
