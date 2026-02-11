package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
final /* synthetic */ class wei implements dmvc, fdbl {
    final /* synthetic */ dnhq a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wei(dnhq dnhqVar) {
        this.a = dnhqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dmvc
    public final /* bridge */ /* synthetic */ Object a(dojv dojvVar, dnhn dnhnVar, fcxy fcxyVar) {
        Object objB = this.a.b(dojvVar, dnhnVar, fcxyVar);
        return objB == fcyl.a ? objB : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdbl
    public final fcsy b() {
        return new fdbb(3, this.a, dnhq.class, "addAttachment", "addAttachment(Lcom/google/android/libraries/compose/attachments/Attachment;Lcom/google/android/libraries/compose/draft/attachments/AttachmentAnalyticsPacket;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 8);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if ((obj instanceof dmvc) && (obj instanceof fdbl)) {
            return fdbq.f(b(), ((fdbl) obj).b());
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return b().hashCode();
    }
}
