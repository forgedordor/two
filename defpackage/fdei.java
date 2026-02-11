package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fdei implements fdev {
    private final AtomicReference a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdei(fdev fdevVar) {
        this.a = new AtomicReference(fdevVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdev
    public final Iterator a() {
        fdev fdevVar = (fdev) this.a.getAndSet(null);
        if (fdevVar != null) {
            return fdevVar.a();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
