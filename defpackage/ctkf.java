package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
final /* synthetic */ class ctkf extends fdbo implements fdap {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctkf(Object obj) {
        super(1, obj, ctma.class, "onContactsLoaded", "onContactsLoaded(Ljava/util/List;)V", 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        List list = (List) obj;
        list.getClass();
        ((ctma) this.g).d(list);
        return fctx.a;
    }
}
