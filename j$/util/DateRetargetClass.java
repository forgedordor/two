package j$.util;

import j$.time.Instant;
import java.util.Date;

/* loaded from: classes9.dex */
public final /* synthetic */ class DateRetargetClass {
    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: ?: TERNARY null = ((wrap:boolean:0x0000: INSTANCE_OF (r1v0 java.util.Date) A[WRAPPED] j$.util.DateRetargetInterface) != false) ? (wrap:j$.time.Instant:0x0006: INVOKE (wrap:j$.util.DateRetargetInterface:0x0004: CHECK_CAST (j$.util.DateRetargetInterface) (r1v0 java.util.Date)) INTERFACE call: j$.util.DateRetargetInterface.toInstant():j$.time.Instant A[MD:():j$.time.Instant (m), WRAPPED]) : (wrap:j$.time.Instant:0x000b: INVOKE (r1v0 java.util.Date) STATIC call: j$.util.DesugarDate.toInstant(java.util.Date):j$.time.Instant A[MD:(java.util.Date):j$.time.Instant (m), WRAPPED]) */
    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.Date */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Instant toInstant(Date date) {
        return date instanceof DateRetargetInterface ? ((DateRetargetInterface) date).toInstant() : DesugarDate.toInstant(date);
    }
}
