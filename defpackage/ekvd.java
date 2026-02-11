package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ekvd extends ektx {
    public static final ektx a = new ekvd();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private ekvd() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ektx
    public final ekrq a(Class<?> cls, int i) {
        StackTraceElement stackTraceElementA = ekwq.a(cls, i + 1);
        return stackTraceElementA != null ? new eksj(stackTraceElementA) : ekrq.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ektx
    public final String b(Class<? extends ekqs<?>> cls) {
        StackTraceElement stackTraceElementA = ekwq.a(cls, 1);
        if (stackTraceElementA != null) {
            return stackTraceElementA.getClassName();
        }
        throw new IllegalStateException("no caller found on the stack for: ".concat(String.valueOf(cls.getName())));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Default stack-based caller finder";
    }
}
