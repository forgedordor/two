package j$.util.stream;

import java.util.function.IntPredicate;

/* loaded from: classes9.dex */
public final class Z3 extends AbstractC0103k2 implements c4 {
    public long b;
    public boolean c;
    public final /* synthetic */ IntPredicate d;
    public final /* synthetic */ boolean e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z3(InterfaceC0128p2 interfaceC0128p2, IntPredicate intPredicate, boolean z) {
        super(interfaceC0128p2);
        this.d = intPredicate;
        this.e = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0013  */
    @Override // j$.util.stream.InterfaceC0118n2, j$.util.stream.InterfaceC0128p2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(int i) {
        boolean z;
        if (!this.c) {
            boolean zTest = this.d.test(i);
            this.c = !zTest;
            z = !zTest;
        }
        boolean z2 = this.e;
        if (z2 && !z) {
            this.b++;
        }
        if (z2 || z) {
            this.a.accept(i);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j$.util.stream.c4
    public final long s() {
        return this.b;
    }
}
