package defpackage;

import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fdes implements fdev {
    public final fdev a;
    public final fdap b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdes(fdev fdevVar, fdap fdapVar) {
        this.a = fdevVar;
        this.b = fdapVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdev
    public final Iterator a() {
        return new fder(this);
    }
}
