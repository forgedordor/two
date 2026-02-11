package defpackage;

import java.io.Serializable;

/* compiled from: PG */
/* loaded from: classes6.dex */
public class fgnn extends fgnk implements Serializable, fgnh {
    private static final long serialVersionUID = 2581698638990L;
    private volatile long a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected fgnn(long j) {
        this.a = j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgnh
    public long getMillis() {
        return this.a;
    }
}
