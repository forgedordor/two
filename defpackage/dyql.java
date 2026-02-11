package defpackage;

import java.util.concurrent.ThreadFactory;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dyql {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ThreadFactory a() {
        eosw eoswVar = new eosw();
        eoswVar.d("OneGoogle #%d");
        eoswVar.c(false);
        eoswVar.e(5);
        eoswVar.a = new ThreadFactory() { // from class: dyqk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return new Thread(runnable);
            }
        };
        return eosw.b(eoswVar);
    }
}
