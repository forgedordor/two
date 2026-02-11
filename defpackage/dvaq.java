package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dvaq extends eoqx {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private dvaq(ListenableFuture listenableFuture) {
        super(listenableFuture);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dvaq e(ListenableFuture listenableFuture) {
        return listenableFuture instanceof dvaq ? (dvaq) listenableFuture : new dvaq(listenableFuture);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dvaq c(Class cls, ejvr ejvrVar, Executor executor) {
        return new dvaq(eika.e(this.b, cls, ejvrVar, executor));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dvaq d(Class cls, eooz eoozVar, Executor executor) {
        return new dvaq(eika.f(this.b, cls, eoozVar, executor));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dvaq f(ejvr ejvrVar, Executor executor) {
        return new dvaq(eika.j(this.b, ejvrVar, executor));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dvaq g(eooz eoozVar, Executor executor) {
        return new dvaq(eika.k(this.b, eoozVar, executor));
    }
}
