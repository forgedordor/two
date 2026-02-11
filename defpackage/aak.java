package defpackage;

import android.support.v7.widget.RecyclerView;

/* compiled from: PG */
/* loaded from: classes.dex */
public abstract class aak extends aag {
    public final int a;
    public final int b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aak(int i, int i2) {
        this.a = i2;
        this.b = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aag
    public int e(RecyclerView recyclerView, wv wvVar) {
        return g(this.b, q(recyclerView, wvVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int q(RecyclerView recyclerView, wv wvVar) {
        return this.a;
    }
}
