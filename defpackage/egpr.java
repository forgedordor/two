package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes5.dex */
public abstract class egpr {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(egpq egpqVar, egps egpsVar) {
        i(egpqVar.a, null, egpsVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h(egpq egpqVar, egpo egpoVar, egps egpsVar) {
        i(egpqVar.a, egpoVar.a, egpsVar);
    }

    protected abstract void i(ListenableFuture listenableFuture, Object obj, egps egpsVar);

    public abstract void j(egps egpsVar);

    public abstract void k(egpq egpqVar, egpo egpoVar, egps egpsVar);
}
