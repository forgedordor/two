package defpackage;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ertm implements eqsz {
    private final List a;
    private final eqsz b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ertm(List list, eqsz eqszVar) {
        this.a = list;
        this.b = eqszVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eqsz
    public final InputStream a(InputStream inputStream, byte[] bArr) {
        return new ersy(this.a, inputStream, bArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eqsz
    public final OutputStream b(OutputStream outputStream, byte[] bArr) {
        return this.b.b(outputStream, bArr);
    }
}
