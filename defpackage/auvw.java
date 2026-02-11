package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.CancellationException;
import java.util.logging.Level;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class auvw {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final eiju a(fdkf fdkfVar) {
        eiju eijuVarG = eiju.g(fdxs.a(fdkfVar));
        eijuVarG.getClass();
        return eijuVarG;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final eiju b(fdap fdapVar, fdjx fdjxVar) {
        fcyi fcyiVar = fcyi.a;
        return a(fdin.b(fdjxVar, eicg.a(fcyiVar), fdjz.a, new auvn(null, fdapVar)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final eiju c(fdjx fdjxVar, fcyh fcyhVar, fdjz fdjzVar, fdat fdatVar) {
        fdjxVar.getClass();
        fdjzVar.getClass();
        if (fdjzVar != fdjz.b) {
            return a(fdin.b(fdjxVar, eicg.a(fcyhVar), fdjzVar, new auvo(fdatVar, null)));
        }
        throw new IllegalArgumentException("CoroutineStart.LAZY is not supported for asyncFuture(). Split into separate async {} and asFuture() calls.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Object d(ListenableFuture listenableFuture, fcxy fcxyVar) {
        return fdxs.c(listenableFuture, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final fdkf e(ListenableFuture listenableFuture) {
        listenableFuture.getClass();
        return fdxs.e(listenableFuture);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final fdpl f(eiju eijuVar) {
        return new fdui(new auvm(eijuVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final fdpl g(fdae fdaeVar) {
        return new fdui(new auvq(fdaeVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ eiju i(fdjx fdjxVar, fdat fdatVar) {
        fcyi fcyiVar = fcyi.a;
        fdjz fdjzVar = fdjz.a;
        fdjzVar.getClass();
        if (fdjzVar != fdjz.b) {
            return a(fdin.b(fdjxVar, eicg.a(fcyiVar), fdjzVar, new auvp(fdatVar, null))).h(new ejvr() { // from class: auvj
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj) {
                    return null;
                }
            }, eoqg.a);
        }
        throw new IllegalArgumentException("CoroutineStart.LAZY is not supported for asyncFuture(). Split into separate async {} and asFuture() calls.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ eopy j(fdjx fdjxVar, fdat fdatVar) {
        fcyi fcyiVar = fcyi.a;
        fdjz fdjzVar = fdjz.a;
        fdjzVar.getClass();
        return new eopy(c(fdjxVar, fcyiVar, fdjzVar, fdatVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ fdlr k(fdjx fdjxVar, fcyh fcyhVar, fdjz fdjzVar, fdat fdatVar, int i) {
        if ((i & 1) != 0) {
            fcyhVar = fcyi.a;
        }
        if ((i & 2) != 0) {
            fdjzVar = fdjz.a;
        }
        fdjxVar.getClass();
        fcyhVar.getClass();
        fdjzVar.getClass();
        fdatVar.getClass();
        return o(fdjxVar, auvs.a, fcyhVar, fdjzVar, fdatVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ fdlr l(fdjx fdjxVar, fdat fdatVar) {
        fcyi fcyiVar = fcyi.a;
        fdjz fdjzVar = fdjz.a;
        fdjzVar.getClass();
        return o(fdjxVar, new fdaw() { // from class: auvl
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdaw
            public final Object a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                fdjx fdjxVar2 = (fdjx) obj;
                fcyh fcyhVar = (fcyh) obj3;
                fdjz fdjzVar2 = (fdjz) obj4;
                fdjxVar2.getClass();
                ((eieg) obj2).getClass();
                fcyhVar.getClass();
                fdjzVar2.getClass();
                return fdin.c(fdjxVar2, fcyhVar, fdjzVar2, new eich((fdat) obj5, null));
            }
        }, fcyiVar, fdjzVar, fdatVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ fdlr m(fdjx fdjxVar, fcyh fcyhVar, fdat fdatVar, int i) {
        if ((i & 1) != 0) {
            fcyhVar = fcyi.a;
        }
        fdjz fdjzVar = fdjz.a;
        fdjxVar.getClass();
        fcyhVar.getClass();
        fdjzVar.getClass();
        return o(fdjxVar, auvu.a, fcyhVar, fdjzVar, fdatVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ void n(eiju eijuVar) {
        Level level = Level.WARNING;
        level.getClass();
        eijuVar.k(new auvv(level), eoqg.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final fdlr o(fdjx fdjxVar, fdaw fdawVar, fcyh fcyhVar, fdjz fdjzVar, fdat fdatVar) {
        final auws auwsVar = new auws();
        fdlr fdlrVar = (fdlr) fdawVar.a(fdjxVar, eieg.a, fcyhVar, fdjzVar, fdatVar);
        fdlrVar.hK(new fdap() { // from class: auvi
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                Throwable th = (Throwable) obj;
                if (th != null && !(th instanceof CancellationException)) {
                    final Throwable thInitCause = auwsVar.initCause(th);
                    thInitCause.getClass();
                    ecem.a().post(new Runnable() { // from class: auvk
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.lang.Runnable
                        public final void run() throws Throwable {
                            throw thInitCause;
                        }
                    });
                }
                return fctx.a;
            }
        });
        return fdlrVar;
    }
}
