package defpackage;

import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fdeq implements fdev {
    public final fdev a;
    public final boolean b;
    public final fdap c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdeq(fdev fdevVar, boolean z, fdap fdapVar) {
        this.a = fdevVar;
        this.b = z;
        this.c = fdapVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdev
    public final Iterator a() {
        return new fdep(this);
    }
}
