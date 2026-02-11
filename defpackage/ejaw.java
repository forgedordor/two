package defpackage;

import java.util.concurrent.Callable;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ejaw implements Callable {
    final /* synthetic */ ejbe a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ejaw(ejbe ejbeVar) {
        this.a = ejbeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Object call() {
        return ejba.a(this.a.c(), ejbe.e);
    }
}
