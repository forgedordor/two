package defpackage;

import android.content.res.Resources;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class acj {
    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0007: CONSTRUCTOR 
      (r2v0 int)
      (r3v0 int)
      (wrap:fdap:0x0002: CONSTRUCTOR  A[MD:():void (m), WRAPPED] (LINE:3) call: aci.<init>():void type: CONSTRUCTOR)
     A[MD:(int, int, fdap):void (m)] (LINE:8) call: ack.<init>(int, int, fdap):void type: CONSTRUCTOR */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ ack a(int i, int i2) {
        return new ack(i, i2, new fdap() { // from class: aci
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                Resources resources = (Resources) obj;
                resources.getClass();
                return Boolean.valueOf((resources.getConfiguration().uiMode & 48) == 32);
            }
        });
    }
}
