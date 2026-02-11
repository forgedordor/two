package defpackage;

import java.net.URI;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class feue extends feou {
    private static final long serialVersionUID = 8430929418723298803L;
    private URI c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public feue() {
        super("ATTENDEE");
        fera feraVar = fera.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fenc
    public final String a() {
        String strF = fexb.f(this.c);
        int i = fexd.a;
        return strF;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.feou
    public final void c(String str) {
        this.c = fexd.b(str);
    }
}
