package defpackage;

import android.util.Range;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class bbr extends bcp {
    public final Range a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bbr(List list, bdu bduVar, List list2, Range range) {
        super(list, bduVar, list2);
        range.getClass();
        this.a = range;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0005: CONSTRUCTOR 
      (r4v0 java.util.List)
      (null bdu)
      (wrap:fcvo:0x0000: SGET  A[WRAPPED] (LINE:3) fcvo.a fcvo)
      (wrap:android.util.Range:0x0002: SGET  A[WRAPPED] bms.h android.util.Range)
     A[MD:(java.util.List, bdu, java.util.List, android.util.Range):void (m)] (LINE:4) call: bbr.<init>(java.util.List, bdu, java.util.List, android.util.Range):void type: THIS */
    public /* synthetic */ bbr(List list) {
        this(list, null, fcvo.a, bms.h);
    }
}
