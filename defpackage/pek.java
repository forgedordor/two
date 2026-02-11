package defpackage;

import java.util.concurrent.Callable;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class pek extends pfl {
    private final Callable j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public pek(pex pexVar, pdq pdqVar, String[] strArr, Callable callable) {
        super(pexVar, pdqVar, strArr);
        this.j = callable;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pfl
    public final Object b() {
        return ((qjz) this.j).call();
    }
}
