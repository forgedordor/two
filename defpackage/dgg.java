package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class dgg implements der {
    private final int a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dgg() {
        this((byte[]) null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: a(Ldib;)Ldiw; */
    @Override // defpackage.ddz
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final djb a(dib dibVar) {
        return new djj(this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        return (obj instanceof dgg) && ((dgg) obj).a == this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public dgg(int i) {
        this.a = i;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0001: CONSTRUCTOR (0 int) A[MD:(int):void (m)] (LINE:3) call: dgg.<init>(int):void type: THIS */
    public /* synthetic */ dgg(byte[] bArr) {
        this(0);
    }
}
