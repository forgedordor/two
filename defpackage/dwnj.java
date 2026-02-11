package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dwnj extends dwqe {
    private byte[] a;
    private int b;
    private int c;
    private ejwi d = ejud.a;
    private String e;
    private byte f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwqe
    public final dwqf a() {
        if (this.f == 3 && this.a != null && this.e != null) {
            return new dwnk(this.a, this.b, this.c, this.d, this.e);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" icon");
        }
        if ((this.f & 1) == 0) {
            sb.append(" width");
        }
        if ((this.f & 2) == 0) {
            sb.append(" height");
        }
        if (this.e == null) {
            sb.append(" talkBackDescription");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwqe
    public final void b(int i) {
        this.d = ejwi.j(Integer.valueOf(i));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwqe
    public final void c(int i) {
        this.c = i;
        this.f = (byte) (this.f | 2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwqe
    public final void d(byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("Null icon");
        }
        this.a = bArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwqe
    public final void e(String str) {
        if (str == null) {
            throw new NullPointerException("Null talkBackDescription");
        }
        this.e = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwqe
    public final void f(int i) {
        this.b = i;
        this.f = (byte) (this.f | 1);
    }
}
