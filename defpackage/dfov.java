package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dfov {
    public final dfoa a;
    public final dfoa b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dfov(dfow dfowVar) {
        this.a = dfowVar.i("enable_rbm_vodafone_platform", false);
        this.b = dfowVar.h("vodafone_platform_bot_regex", "@.+[.]vodafone[.]com$");
    }
}
