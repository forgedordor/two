package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dtxj extends dtyk {
    public String a;
    public String b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dtyk
    public final dtyl a() {
        String str = this.a;
        if (str != null) {
            return new dtxm(str, this.b);
        }
        throw new IllegalStateException("Missing required properties: action");
    }
}
