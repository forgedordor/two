package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class drpi implements eora {
    final /* synthetic */ ekgb a;
    final /* synthetic */ drpl b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public drpi(drpl drplVar, ekgb ekgbVar) {
        this.a = ekgbVar;
        this.b = drplVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eora
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        this.b.g.l(this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eora
    public final void hi(Throwable th) {
        ((ekrd) ((ekrd) drpl.a.h()).h("com/google/android/libraries/inputmethod/emoji/picker/EmojiListController$3", "onFailure", 221, "EmojiListController.java")).q("Emoji variant loading failed.");
        this.b.g.l(this.a);
    }
}
