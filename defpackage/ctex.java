package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ctex extends ctey {
    private final String a;
    private final String b;
    private final Runnable c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctex(String str, String str2, Runnable runnable) {
        if (str == null) {
            throw new NullPointerException("Null message");
        }
        this.a = str;
        if (str2 == null) {
            throw new NullPointerException("Null actionLabel");
        }
        this.b = str2;
        this.c = runnable;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ctey
    public final Runnable a() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ctey
    public final String b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ctey
    public final String c() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ctey) {
            ctey cteyVar = (ctey) obj;
            if (this.a.equals(cteyVar.c()) && this.b.equals(cteyVar.b()) && this.c.equals(cteyVar.a())) {
                cteyVar.d();
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ 1237;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "SnackbarEvent{message=" + this.a + ", actionLabel=" + this.b + ", action=" + this.c.toString() + ", runRunnableInA11y=false}";
    }

    @Override // defpackage.ctey
    public final void d() {
    }
}
