package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class abbg {
    public final float[] a;
    public double b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private abbg(float[] fArr) {
        this.a = fArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static abbg a() {
        return new abbg(new float[3]);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(float[] fArr) {
        for (int i = 0; i < 3; i++) {
            this.a[i] = fArr[i];
        }
        float[] fArr2 = this.a;
        float f = fArr2[0];
        float f2 = fArr2[1];
        float f3 = fArr2[2];
        this.b = Math.sqrt((f * f) + (f2 * f2) + (f3 * f3));
    }
}
