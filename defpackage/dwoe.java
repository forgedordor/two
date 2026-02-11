package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dwoe extends dwsb {
    public dwsa a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwsb
    public final dwsc a() {
        dwsa dwsaVar = this.a;
        if (dwsaVar != null) {
            return new dwof(dwsaVar);
        }
        throw new IllegalStateException("Missing required properties: content");
    }
}
