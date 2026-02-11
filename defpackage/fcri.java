package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fcri implements fbqz {
    private final evuh a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fcri(evuh evuhVar) {
        this.a = evuhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbqz
    public final /* bridge */ /* synthetic */ Object a(byte[] bArr) {
        try {
            return this.a.getParserForType().l(bArr, fcrj.a);
        } catch (evtj e) {
            throw new IllegalArgumentException(e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbqz
    public final /* bridge */ /* synthetic */ byte[] b(Object obj) {
        return ((evuh) obj).toByteArray();
    }
}
