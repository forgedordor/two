package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final /* synthetic */ class ycx extends fdbo implements fdap {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ycx(Object obj) {
        super(1, obj, yek.class, "onBottomReached", "onBottomReached(Lcom/google/android/apps/messaging/conversation2/messagelist/message/BugleMessageUiData;)V", 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0044  */
    @Override // defpackage.fdap
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        yis yisVar = (yis) obj;
        yek yekVar = (yek) this.g;
        ekrg ekrgVar = yek.a;
        ((ekrd) ekrgVar.h().h("com/google/android/apps/messaging/conversation2/messagelist/PagedMessageListUiAdapterImpl", "onBottomReached", 557, "PagedMessageListUiAdapterImpl.kt")).q("Bottom reached, maybe marking messages as read");
        if (yisVar != null) {
            if (yisVar instanceof yki) {
                yki ykiVar = (yki) yisVar;
                if (ykiVar.c.C() == 1) {
                    ((ekrd) ekrgVar.f().h("com/google/android/apps/messaging/conversation2/messagelist/PagedMessageListUiAdapterImpl", "onBottomReached", 571, "PagedMessageListUiAdapterImpl.kt")).t("Skipped marking as read: waiting until %s is interactable", ykiVar.f);
                } else {
                    auvw.k(yekVar.m, null, null, new ydi(yekVar, null), 3);
                }
            }
        }
        return fctx.a;
    }
}
