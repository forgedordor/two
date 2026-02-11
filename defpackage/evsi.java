package defpackage;

import defpackage.evsh;
import defpackage.evsi;

/* compiled from: PG */
/* loaded from: classes5.dex */
public abstract class evsi<MessageType extends evsi<MessageType, BuilderType>, BuilderType extends evsh<MessageType, BuilderType>> extends evsn<MessageType, BuilderType> implements evsj<MessageType, BuilderType> {
    public evry r = evry.a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final evry a() {
        evry evryVar = this.r;
        if (evryVar.c) {
            this.r = evryVar.clone();
        }
        return this.r;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evsj
    public final Object b(evrp evrpVar) {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evsj
    public final boolean c(evrp evrpVar) {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(evsl evslVar) {
        if (evslVar.a != getDefaultInstanceForType()) {
            throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
        }
    }
}
