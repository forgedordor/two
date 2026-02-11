package defpackage;

import java.util.Iterator;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dlvr implements fdae {
    final /* synthetic */ ekhx a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dlvr(ekhx ekhxVar) {
        this.a = ekhxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdae
    public final /* synthetic */ Object invoke() {
        ekhx ekhxVar = this.a;
        Set setG = fcvq.a;
        Iterator<E> it = ekhxVar.iterator();
        while (it.hasNext()) {
            setG = fcwm.g(setG, ((dlvm) it.next()).j);
        }
        return new dlvn(dlvt.b(setG));
    }
}
