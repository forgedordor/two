package defpackage;

import java.util.ArrayDeque;
import java.util.List;
import java.util.PriorityQueue;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class mhc {
    private final mhb c;
    private mha f;
    private final ArrayDeque d = new ArrayDeque();
    private final ArrayDeque e = new ArrayDeque();
    public final PriorityQueue a = new PriorityQueue();
    public int b = -1;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public mhc(mhb mhbVar) {
        this.c = mhbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void d(int i) {
        List list;
        while (true) {
            PriorityQueue priorityQueue = this.a;
            if (priorityQueue.size() <= i) {
                return;
            }
            mha mhaVar = (mha) priorityQueue.poll();
            String str = mgb.a;
            int i2 = 0;
            while (true) {
                list = mhaVar.a;
                if (i2 >= list.size()) {
                    break;
                }
                this.c.a(mhaVar.b, (mfr) list.get(i2));
                this.d.push((mfr) list.get(i2));
                i2++;
            }
            list.clear();
            mha mhaVar2 = this.f;
            if (mhaVar2 != null && mhaVar2.b == mhaVar.b) {
                this.f = null;
            }
            this.e.push(mhaVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
    
        if (r7 < r0.b) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, mfr mfrVar) {
        int i = this.b;
        if (i != 0) {
            if (i != -1) {
                PriorityQueue priorityQueue = this.a;
                if (priorityQueue.size() >= this.b) {
                    mha mhaVar = (mha) priorityQueue.peek();
                    String str = mgb.a;
                }
            }
            ArrayDeque arrayDeque = this.d;
            mfr mfrVar2 = arrayDeque.isEmpty() ? new mfr() : (mfr) arrayDeque.pop();
            mfrVar2.G(mfrVar.a());
            System.arraycopy(mfrVar.a, mfrVar.b, mfrVar2.a, 0, mfrVar2.a());
            mha mhaVar2 = this.f;
            if (mhaVar2 != null && j == mhaVar2.b) {
                mhaVar2.a.add(mfrVar2);
                return;
            }
            ArrayDeque arrayDeque2 = this.e;
            mha mhaVar3 = arrayDeque2.isEmpty() ? new mha() : (mha) arrayDeque2.pop();
            mee.a(j != -9223372036854775807L);
            List list = mhaVar3.a;
            mee.c(list.isEmpty());
            mhaVar3.b = j;
            list.add(mfrVar2);
            this.a.add(mhaVar3);
            this.f = mhaVar3;
            int i2 = this.b;
            if (i2 != -1) {
                d(i2);
                return;
            }
            return;
        }
        this.c.a(j, mfrVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        d(0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(int i) {
        mee.c(i >= 0);
        this.b = i;
        d(i);
    }
}
