package defpackage;

import java.util.Set;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ebtv implements Runnable {
    final /* synthetic */ ebtu a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ebtv(ebtu ebtuVar) {
        this.a = ebtuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        Set set = ebtw.a;
        ebtu ebtuVar = this.a;
        set.add(ebtuVar);
        int i = ebtw.b;
        if (i != -1) {
            ebtuVar.b(i);
        }
    }
}
