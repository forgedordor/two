package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class etet extends etev {
    public final byte[] a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public etet(byte[] bArr) {
        this.a = bArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.etev
    public final int a() {
        return this.a.length;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.etev
    public final etes b() {
        return new etes(this);
    }
}
