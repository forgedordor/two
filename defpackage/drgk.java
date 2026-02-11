package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class drgk {
    private static final AtomicBoolean a = new AtomicBoolean(false);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void a() {
        if (a.compareAndSet(false, true)) {
            evrr evrrVarA = evrr.a();
            evrr evrrVar = fcrj.a;
            evrrVarA.getClass();
            fcrj.a = evrrVarA;
        }
    }
}
