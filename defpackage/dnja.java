package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
final /* synthetic */ class dnja extends fdbo implements fdat {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dnja(Object obj) {
        super(2, obj, dnjd.class, "onEmojiRemoved", "onEmojiRemoved(Ljava/util/List;Lcom/google/android/libraries/compose/emoji/data/usage/EmojiUsage;)V", 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        List list = (List) obj;
        dnnp dnnpVar = (dnnp) obj2;
        list.getClass();
        dnnpVar.getClass();
        ((dnjd) this.g).c(list, dnnpVar);
        return fctx.a;
    }
}
