package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ehof extends ehok {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ehof(ea eaVar, boolean z) {
        super(eaVar, z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehok
    protected final void a(ea eaVar) {
        super.a(eaVar);
        Class<?> cls = eaVar.getClass();
        eg egVarG = eaVar.G();
        cls.getSimpleName();
        egVarG.getClass();
        ejwl.r(eaVar.G() instanceof ehnq, "TikTok Fragment, %s cannot be attached to a non-TikTok Activity, %s", eaVar.getClass().getSimpleName(), eaVar.G().getClass().getSimpleName());
    }
}
