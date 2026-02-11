package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class auyp {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final auyl a(final fdvc fdvcVar) {
        fdvcVar.getClass();
        return fdvcVar instanceof auxs ? new auxq(new fdae() { // from class: auyo
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return ((auxs) fdvcVar).b();
            }
        }) : new auyr(fdvcVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final auyl b(fdpl fdplVar, Object obj) {
        fdplVar.getClass();
        return new auyn(fdplVar, obj);
    }
}
