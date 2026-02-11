package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ibn extends RuntimeException {
    private final List a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ibn(List list) {
        this.a = list;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v3, resolved type: java.util.List */
    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: java.util.List */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Throwable
    public final String getMessage() {
        StringBuilder sb = new StringBuilder("Composition stack when thrown:\n");
        fcww fcwwVar = new fcww((byte[]) null);
        List listD = fcva.D(this.a);
        if (((fcub) listD).a() > 0) {
            throw null;
        }
        List listD2 = fcva.D(fcva.a(fcwwVar));
        int iA = ((fcub) listD2).a();
        for (int i = 0; i < iA; i++) {
            sb.append("\tat ".concat(String.valueOf((String) listD2.get(i))));
            sb.append('\n');
        }
        return sb.toString();
    }
}
