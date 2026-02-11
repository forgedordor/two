package defpackage;

import java.util.NoSuchElementException;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class evuu extends evql {
    final evuw a;
    evqn b = b();
    final /* synthetic */ evuy c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public evuu(evuy evuyVar) {
        this.c = evuyVar;
        this.a = new evuw(evuyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final evqn b() {
        evuw evuwVar = this.a;
        if (evuwVar.hasNext()) {
            return evuwVar.next().iterator();
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evqn
    public final byte a() {
        evqn evqnVar = this.b;
        if (evqnVar == null) {
            throw new NoSuchElementException();
        }
        byte bA = evqnVar.a();
        if (!this.b.hasNext()) {
            this.b = b();
        }
        return bA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b != null;
    }
}
