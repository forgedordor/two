package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class ffpv {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static void a(byte[] bArr, ffil ffilVar) {
        ffilVar.e(bArr, 0, bArr.length);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static void b(short s, ffil ffilVar) {
        ffilVar.d((byte) (s >>> 8));
        ffilVar.d((byte) s);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static void c(int i, ffil ffilVar) {
        ffilVar.d((byte) (i >> 24));
        ffilVar.d((byte) (i >>> 16));
        ffilVar.d((byte) (i >>> 8));
        ffilVar.d((byte) i);
    }
}
