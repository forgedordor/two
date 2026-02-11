package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final /* synthetic */ class fdnx extends fdbo implements fdat {
    public static final fdnx a = new fdnx();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdnx() {
        super(2, fdny.class, "createSegment", "createSegment(JLkotlinx/coroutines/channels/ChannelSegment;)Lkotlinx/coroutines/channels/ChannelSegment;", 1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* synthetic */ Object a(Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        fdoh fdohVar = (fdoh) obj2;
        fdoh fdohVar2 = fdny.a;
        return new fdoh(jLongValue, fdohVar, fdohVar.f(), 0);
    }
}
