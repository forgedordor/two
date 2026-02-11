package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import j$.time.Duration;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cqnx {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eiju a(eiju eijuVar) {
        return eijuVar.h(new ejvr() { // from class: cqnu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return null;
            }
        }, eoqg.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eiju b(eiju eijuVar, final ejxr ejxrVar, ScheduledExecutorService scheduledExecutorService, Duration duration) {
        return eijuVar.j(duration.toMillis(), TimeUnit.MILLISECONDS, scheduledExecutorService).f(TimeoutException.class, new eooz() { // from class: cqnv
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                return (ListenableFuture) ejxrVar.get();
            }
        }, scheduledExecutorService);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public static void c(ListenableFuture listenableFuture, String str, String str2) {
        eika.l(listenableFuture, new cqnw(str, str2), eoqg.a);
    }
}
