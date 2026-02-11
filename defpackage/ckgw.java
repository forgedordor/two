package defpackage;

import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class ckgw {
    public final cqbm a;
    private final dgrs b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ckgw(dgrs dgrsVar, cqbm cqbmVar) {
        this.b = dgrsVar;
        this.a = cqbmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dgid a(String str) {
        return new dgid(((chza) this.a.a()).e(str));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Optional b(String str) {
        return this.b.j(str);
    }
}
