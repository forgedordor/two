package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class akzh extends dqyp {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqyp
    public final /* synthetic */ dqyj a() {
        return new akzg(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(Iterable iterable) {
        int iIntValue = akzi.c().intValue();
        if (iIntValue < 10007) {
            dqru.x("conv_type", iIntValue);
        }
        ap(new dqpm("conversations.conv_type", 3, as(iterable), true));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(int i) {
        ap(new dqty("conversations.participant_count", 9, Integer.valueOf(i)));
    }
}
