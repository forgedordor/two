package defpackage;

import j$.util.DesugarCollections;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.List;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class eiuz implements eith {
    final List a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eiuz(List list) {
        this.a = DesugarCollections.unmodifiableList(list);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eith
    public final evvl a(Object obj) {
        final evvj evvjVar = (evvj) evvl.a.createBuilder();
        for (final eirl eirlVar : this.a) {
            ((Optional) eirlVar.c().apply(obj)).ifPresent(new Consumer() { // from class: eiuy
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj2) {
                    evvjVar.a(eirlVar.b(), (evwg) obj2);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
        }
        return (evvl) evvjVar.build();
    }
}
