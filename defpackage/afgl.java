package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class afgl extends afhh {
    public boolean a;
    public boolean b;
    public boolean c;
    public byte d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afhh
    public final void a(boolean z) {
        this.b = z;
        this.d = (byte) (this.d | 2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afhh
    public final void b(boolean z) {
        this.a = z;
        this.d = (byte) (this.d | 1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afhh
    public final void c(boolean z) {
        this.c = z;
        this.d = (byte) (this.d | 4);
    }
}
