package defpackage;

import java.util.ListIterator;

/* compiled from: PG */
/* loaded from: classes.dex */
final class jbs implements ListIterator, fdcn {
    final /* synthetic */ jbu a;
    private int b;
    private final int c;
    private final int d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public jbs(jbu jbuVar, int i, int i2, int i3) {
        this.a = jbuVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.b < this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.b > this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.ListIterator, java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        int i = this.b;
        this.b = i + 1;
        Object objL = this.a.a.l(i);
        objL.getClass();
        return (icr) objL;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.b - this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ Object previous() {
        int i = this.b - 1;
        this.b = i;
        Object objL = this.a.a.l(i);
        objL.getClass();
        return (icr) objL;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.ListIterator
    public final int previousIndex() {
        return (this.b - this.c) - 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x000a: CONSTRUCTOR 
      (r3v0 jbu)
      (wrap:int:?: TERNARY null = ((1 int) == (wrap:int:0x0001: ARITH (r5v0 int) & (1 int) A[WRAPPED])) ? (0 int) : (r4v0 int))
      (0 int)
      (wrap:int:0x0006: INVOKE (r3v0 jbu) VIRTUAL call: jbu.a():int A[MD:():int (m), WRAPPED] (LINE:2))
     A[MD:(jbu, int, int, int):void (m)] (LINE:2) call: jbs.<init>(jbu, int, int, int):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ jbs(jbu jbuVar, int i, int i2) {
        this(jbuVar, 1 == (i2 & 1) ? 0 : i, 0, jbuVar.a());
    }
}
