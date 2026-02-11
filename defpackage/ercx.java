package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ercx implements eqsf {
    private final eqsf a;
    private final byte[] b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ercx(eqsf eqsfVar, byte[] bArr) {
        this.a = eqsfVar;
        this.b = bArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eqsf
    public final byte[] a(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = this.b;
        return bArr3.length == 0 ? this.a.a(bArr, bArr2) : erup.b(bArr3, this.a.a(bArr, bArr2));
    }
}
