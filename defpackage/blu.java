package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class blu implements bll {
    private final lbz a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public blu(lbz lbzVar) {
        this.a = lbzVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bll
    public final void a(Throwable th) {
        bbs.d("ObserverToConsumerAdapter", "Unexpected error in Observable", th);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bll
    public final void b(Object obj) {
        this.a.accept(obj);
    }
}
