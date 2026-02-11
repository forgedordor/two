package defpackage;

import java.util.concurrent.Executor;
import java.util.function.BiConsumer;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class damw extends aivg {
    public static final /* synthetic */ int a = 0;
    private static final cczi b = cdag.h(cdag.b, "disable_logging_bugle_clearcut_federated_learning", false);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public damw(fcsu fcsuVar, Executor executor) {
        super(fcsuVar, new damp(), executor);
        fcsuVar.getClass();
        executor.getClass();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aivg
    public final BiConsumer a() {
        return new damv(damu.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(final fdap fdapVar) {
        if (((Boolean) b.e()).booleanValue()) {
            return;
        }
        k(new Supplier() { // from class: damq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Supplier
            public final Object get() {
                int i = damw.a;
                elli elliVar = (elli) ellj.a.createBuilder();
                elliVar.getClass();
                elgs elgsVar = new elgs(elliVar);
                fdapVar.invoke(elgsVar);
                evsn evsnVarBuild = elgsVar.a.build();
                evsnVarBuild.getClass();
                return (ellj) evsnVarBuild;
            }
        });
    }
}
