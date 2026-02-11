package defpackage;

import android.support.v7.widget.RecyclerView;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class vk {
    public final /* synthetic */ RecyclerView a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vk(RecyclerView recyclerView) {
        this.a = recyclerView;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(wv wvVar, vu vuVar, vu vuVar2) {
        wvVar.n(false);
        RecyclerView recyclerView = this.a;
        if (recyclerView.E.n(wvVar, vuVar, vuVar2)) {
            recyclerView.Z();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(wv wvVar, vu vuVar, vu vuVar2) {
        RecyclerView recyclerView = this.a;
        recyclerView.e.o(wvVar);
        recyclerView.u(wvVar);
        wvVar.n(false);
        if (recyclerView.E.p(wvVar, vuVar, vuVar2)) {
            recyclerView.Z();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(wv wvVar) {
        RecyclerView recyclerView = this.a;
        recyclerView.o.aY(wvVar.a, recyclerView.e);
    }
}
