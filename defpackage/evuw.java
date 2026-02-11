package defpackage;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class evuw implements Iterator {
    private final ArrayDeque a;
    private evqp b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public evuw(evqs evqsVar) {
        if (!(evqsVar instanceof evuy)) {
            this.a = null;
            this.b = (evqp) evqsVar;
            return;
        }
        evuy evuyVar = (evuy) evqsVar;
        ArrayDeque arrayDeque = new ArrayDeque(evuyVar.g);
        this.a = arrayDeque;
        arrayDeque.push(evuyVar);
        this.b = b(evuyVar.e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final evqp b(evqs evqsVar) {
        while (evqsVar instanceof evuy) {
            evuy evuyVar = (evuy) evqsVar;
            this.a.push(evuyVar);
            int i = evuy.h;
            evqsVar = evuyVar.e;
        }
        return (evqp) evqsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: next()Ljava/lang/Object; */
    @Override // java.util.Iterator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final evqp next() {
        evqp evqpVarB;
        evqp evqpVar = this.b;
        if (evqpVar == null) {
            throw new NoSuchElementException();
        }
        do {
            ArrayDeque arrayDeque = this.a;
            evqpVarB = null;
            if (arrayDeque == null || arrayDeque.isEmpty()) {
                break;
            }
            evuy evuyVar = (evuy) arrayDeque.pop();
            int i = evuy.h;
            evqpVarB = b(evuyVar.f);
        } while (evqpVarB.H());
        this.b = evqpVarB;
        return evqpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b != null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
