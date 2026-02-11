package defpackage;

import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes4.dex */
final /* synthetic */ class dnit extends fdbo implements fdap {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dnit(Object obj) {
        super(1, obj, dniu.class, "onEmojiRemoved", "onEmojiRemoved(Lcom/google/android/libraries/compose/emoji/data/usage/EmojiUsage;)V", 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        dnnp dnnpVar = (dnnp) obj;
        dnnpVar.getClass();
        Iterator it = ((dniu) this.g).c.iterator();
        while (it.hasNext()) {
            ((dnhm) it.next()).c(dnnpVar);
        }
        return fctx.a;
    }
}
