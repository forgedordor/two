package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class nza extends nne {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public nza(mfy mfyVar, long j, long j2) {
        super(new nmz(), new nyz(mfyVar), j, j + 1, 0L, j2, 188L, 1000);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int g(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }
}
