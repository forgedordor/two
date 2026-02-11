package defpackage;

import android.support.v7.widget.GridLayoutManager;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class edfj extends ub {
    final /* synthetic */ GridLayoutManager c;
    final /* synthetic */ edfl d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public edfj(edfl edflVar, GridLayoutManager gridLayoutManager) {
        this.c = gridLayoutManager;
        this.d = edflVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ub
    public final int b(int i) {
        if (this.d.a.G(i)) {
            return this.c.b;
        }
        return 1;
    }
}
