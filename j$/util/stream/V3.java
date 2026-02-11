package j$.util.stream;

import java.util.function.Predicate;

/* loaded from: classes9.dex */
public final class V3 extends U1 implements c4 {
    public long b;
    public boolean c;
    public final /* synthetic */ Predicate d;
    public final /* synthetic */ boolean e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V3(InterfaceC0128p2 interfaceC0128p2, Predicate predicate, boolean z) {
        super(interfaceC0128p2);
        this.d = predicate;
        this.e = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0013  */
    @Override // java.util.function.Consumer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        boolean z;
        if (!this.c) {
            boolean zTest = this.d.test(obj);
            this.c = !zTest;
            z = !zTest;
        }
        boolean z2 = this.e;
        if (z2 && !z) {
            this.b++;
        }
        if (z2 || z) {
            ((InterfaceC0128p2) this.a).accept((InterfaceC0128p2) obj);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j$.util.stream.c4
    public final long s() {
        return this.b;
    }
}
