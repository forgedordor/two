package defpackage;

import android.os.Build;
import androidx.compose.foundation.MagnifierElement;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class dnr {
    public static final jtn a = new jtn("MagnifierPositionInRoot");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ boolean a() {
        return Build.VERSION.SDK_INT >= 28;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: ?: TERNARY null = ((wrap:boolean:0x0000: INVOKE  STATIC call: dnr.a():boolean A[MD:():boolean (m), WRAPPED] (LINE:1)) != false) ? (wrap:androidx.compose.foundation.MagnifierElement:0x0008: CONSTRUCTOR (r2v0 fdap), (r3v0 fdap), (r4v0 dot) A[MD:(fdap, fdap, dot):void (m), WRAPPED] (LINE:9) call: androidx.compose.foundation.MagnifierElement.<init>(fdap, fdap, dot):void type: CONSTRUCTOR) : (r1v0 ics) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ ics b(ics icsVar, fdap fdapVar, fdap fdapVar2, dot dotVar) {
        return a() ? new MagnifierElement(fdapVar, fdapVar2, dotVar) : icsVar;
    }
}
