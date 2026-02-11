package defpackage;

import java.nio.ByteBuffer;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class elcl extends elck {
    final elcm a;
    final /* synthetic */ elcn b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public elcl(elcn elcnVar, int i) {
        this.b = elcnVar;
        this.a = new elcm(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.elcv
    public final void c(byte b) {
        this.a.write(b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.elck, defpackage.elcv
    public final void f(ByteBuffer byteBuffer) {
        this.a.b(byteBuffer);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.elck, defpackage.elcv
    public final void g(byte[] bArr, int i) {
        this.a.write(bArr, 0, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.elcv
    public final elct r() {
        elcm elcmVar = this.a;
        return this.b.e(elcmVar.c(), elcmVar.a());
    }
}
