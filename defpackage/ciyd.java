package defpackage;

import java.util.concurrent.TimeoutException;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class ciyd {
    public static final cqce a = cqce.g("BugleRcs", "MessagingServiceResponseReceiver");
    private final eosc b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ciyd(eosc eoscVar) {
        this.b = eoscVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final eiju a(eiju eijuVar, final String str) {
        ejvr ejvrVar = new ejvr() { // from class: cixy
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                cqbd cqbdVarE = ciyd.a.e();
                cqbdVarE.I("MessagingServiceException when connecting to MessagingService");
                cqbdVarE.A("methodName", str);
                cqbdVarE.s((effg) obj);
                return null;
            }
        };
        eosc eoscVar = this.b;
        return eijuVar.e(effg.class, ejvrVar, eoscVar).e(IllegalArgumentException.class, new ejvr() { // from class: cixz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                cqbd cqbdVarE = ciyd.a.e();
                cqbdVarE.I("IllegalArgumentException when connecting to MessagingService");
                cqbdVarE.A("methodName", str);
                cqbdVarE.s((IllegalArgumentException) obj);
                return null;
            }
        }, eoscVar).e(SecurityException.class, new ejvr() { // from class: ciya
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                cqbd cqbdVarE = ciyd.a.e();
                cqbdVarE.I("SecurityException when connecting to MessagingService");
                cqbdVarE.A("methodName", str);
                cqbdVarE.s((SecurityException) obj);
                return null;
            }
        }, eoscVar).e(TimeoutException.class, new ejvr() { // from class: ciyb
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                cqbd cqbdVarE = ciyd.a.e();
                cqbdVarE.I("Timeout when initializing connection to MessagingService");
                cqbdVarE.A("methodName", str);
                cqbdVarE.s((TimeoutException) obj);
                return null;
            }
        }, eoscVar).e(crsk.class, new ejvr() { // from class: ciyc
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                cqbd cqbdVarE = ciyd.a.e();
                cqbdVarE.I("RcsServiceConnectionException when connecting to MessagingService");
                cqbdVarE.A("methodName", str);
                cqbdVarE.s((crsk) obj);
                return null;
            }
        }, eoscVar);
    }
}
