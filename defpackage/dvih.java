package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dvih extends dvis {
    public int a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dvis
    public final dvit a() {
        int i = this.a;
        if (i != 0) {
            return new dvii(i);
        }
        throw new IllegalStateException("Missing required properties: status");
    }
}
