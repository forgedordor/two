package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import com.google.protobuf.contrib.android.ProtoParsers;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class egpq {
    public final ListenableFuture a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public egpq(ListenableFuture listenableFuture) {
        this.a = listenableFuture;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static egpq a(ListenableFuture listenableFuture) {
        return new egpq(eooq.f(listenableFuture, new ejvr() { // from class: egpp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return new ProtoParsers.InternalDontUse(null, (evuh) obj);
            }
        }, eoqg.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static egpq b(ListenableFuture listenableFuture) {
        return new egpq(eooq.f(listenableFuture, new ejvt(null), eoqg.a));
    }
}
