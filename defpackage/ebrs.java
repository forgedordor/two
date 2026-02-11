package defpackage;

import j$.util.Optional;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ebrs {
    public final ebrw a;
    public final long b = System.nanoTime();
    private final Throwable c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ebrs(ebrw ebrwVar, Throwable th) {
        this.a = ebrwVar;
        this.c = th;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ebrs a(ebrw ebrwVar, Throwable th) {
        th.getClass();
        return new ebrs(ebrwVar, th);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Optional b() {
        return Optional.ofNullable(this.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean c() {
        return this.c == null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        Locale locale = Locale.US;
        ebrw ebrwVar = this.a;
        return String.format(locale, "StateTransition<%s>(state: %s, isValid: %s, transitionTimeNanos: %d, failureCause: %s)", ebrwVar.getClass().getName(), ebrwVar, Boolean.valueOf(c()), Long.valueOf(this.b), b().orElse(null));
    }
}
