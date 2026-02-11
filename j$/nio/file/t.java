package j$.nio.file;

import j$.util.C0047p;
import j$.util.function.Consumer$CC;
import j$.util.stream.AbstractC0171y1;
import j$.util.stream.InterfaceC0128p2;
import java.util.Map;
import java.util.function.Consumer;

/* loaded from: classes9.dex */
public final /* synthetic */ class t implements Consumer, InterfaceC0128p2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Consumer b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ t(Consumer consumer, int i) {
        this.a = i;
        this.b = consumer;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j$.util.stream.InterfaceC0128p2
    public /* synthetic */ void accept(double d) {
        AbstractC0171y1.d();
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        switch (this.a) {
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j$.util.stream.InterfaceC0128p2
    public /* synthetic */ boolean q() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // j$.util.stream.InterfaceC0128p2
    public /* synthetic */ void accept(int i) {
        AbstractC0171y1.k();
        throw null;
    }

    @Override // j$.util.stream.InterfaceC0128p2
    public /* synthetic */ void accept(long j) {
        AbstractC0171y1.l();
        throw null;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                this.b.accept(C.b(obj));
                break;
            case 1:
                this.b.accept(C.b(obj));
                break;
            case 2:
                this.b.accept(new C0047p((Map.Entry) obj));
                break;
            default:
                this.b.accept(obj);
                break;
        }
    }

    @Override // j$.util.stream.InterfaceC0128p2
    public /* synthetic */ void k(long j) {
    }

    @Override // j$.util.stream.InterfaceC0128p2
    public /* synthetic */ void end() {
    }
}
