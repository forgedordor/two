package defpackage;

import java.io.IOException;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ree extends IOException {
    private static final long serialVersionUID = 1;
    public final int a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ree(String str, int i) {
        this(str, i, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ree(String str, int i, Throwable th) {
        super(a.f(i, str, ", status code: "), th);
        this.a = i;
    }
}
