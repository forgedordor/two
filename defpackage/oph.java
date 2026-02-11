package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class oph {
    public final fdpl a;
    private final fduf b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public oph() {
        this(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(Object obj) {
        fduf fdufVar = this.b;
        fdufVar.f(new fcti(Integer.valueOf(((Number) ((fcti) fdufVar.c()).a).intValue() + 1), obj));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ oph(byte[] bArr) {
        fduf fdufVarA = fdvf.a(new fcti(Integer.MIN_VALUE, null));
        this.b = fdufVarA;
        this.a = new opg(fdufVarA);
    }
}
