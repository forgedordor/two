package defpackage;

import java.util.concurrent.Executor;
import java.util.function.BiConsumer;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class udk extends aivg {
    public static final /* synthetic */ int a = 0;
    private static final cczi b = cdag.h(cdag.b, "disable_logging_add_edit_contact_event", false);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public udk(fcsu fcsuVar, udg udgVar, Executor executor) {
        super(fcsuVar, udgVar, executor);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aivg
    public final BiConsumer a() {
        return new udj(udi.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(final fdap fdapVar) {
        if (((Boolean) b.e()).booleanValue()) {
            return;
        }
        k(new Supplier() { // from class: udh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Supplier
            public final Object get() {
                int i = udk.a;
                eljo eljoVar = (eljo) eljp.a.createBuilder();
                eljoVar.getClass();
                elgq elgqVar = new elgq(eljoVar);
                fdapVar.invoke(elgqVar);
                evsn evsnVarBuild = elgqVar.a.build();
                evsnVarBuild.getClass();
                return (eljp) evsnVarBuild;
            }
        });
    }
}
