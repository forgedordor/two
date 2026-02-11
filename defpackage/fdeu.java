package defpackage;

import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fdeu implements fdev {
    public final fdae a;
    public final fdap b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdeu(fdae fdaeVar, fdap fdapVar) {
        this.a = fdaeVar;
        this.b = fdapVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdev
    public final Iterator a() {
        return new fdet(this);
    }
}
