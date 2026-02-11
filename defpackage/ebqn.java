package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ebqn implements dfpw {
    final /* synthetic */ List a;
    private ebqo b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ebqn(List list) {
        this.a = list;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfpw
    public final void a() {
        this.b = new ebqo();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfpw
    public final void b(byte[] bArr) {
        ebqo ebqoVar = this.b;
        if (ebqoVar != null) {
            ebqoVar.a = bArr;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfpw
    public final void c() {
        ebqo ebqoVar = this.b;
        if (ebqoVar != null) {
            this.a.add(ebqoVar);
        }
        this.b = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfpw
    public final void d(dfpx dfpxVar) {
        ebqo ebqoVar = this.b;
        if (ebqoVar == null) {
            throw new IllegalStateException("Part is null");
        }
        if (dfpxVar.a.equalsIgnoreCase(ffho.a)) {
            ebqoVar.b = dfpxVar.b;
            return;
        }
        if (dfpxVar.a.equalsIgnoreCase("Content-ID")) {
            ebqoVar.d = dfpxVar.b.substring(1, r4.length() - 1);
        } else if (dfpxVar.a.equalsIgnoreCase(ffho.c)) {
            ebqoVar.c = dfpxVar.b;
        }
    }
}
