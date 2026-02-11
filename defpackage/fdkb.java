package defpackage;

import java.util.concurrent.atomic.AtomicLong;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fdkb {
    public static final boolean a;
    public static final boolean b;
    public static final AtomicLong c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0036, code lost:
    
        if (r0.equals("on") != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003f, code lost:
    
        if (r0.equals("") != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0041, code lost:
    
        r0 = true;
     */
    static {
        boolean z;
        String strA = fdzk.a("kotlinx.coroutines.debug");
        if (strA == null) {
            z = false;
        } else {
            int iHashCode = strA.hashCode();
            if (iHashCode != 0) {
                if (iHashCode != 3551) {
                    if (iHashCode == 109935) {
                    }
                }
                throw new IllegalStateException(a.a(strA, "System property 'kotlinx.coroutines.debug' has unrecognized value '", "'"));
            }
        }
        a = z;
        b = z && fdzl.c("kotlinx.coroutines.stacktrace.recovery", true);
        c = new AtomicLong(0L);
    }
}
