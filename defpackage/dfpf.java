package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dfpf {
    public final dfoa a;
    public final dfoa b;
    public final dfoa c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dfpf(dfpg dfpgVar) {
        this.a = dfpgVar.i("enable_send_departed_user", false);
        this.b = dfpgVar.i("enable_send_referrer", false);
        this.c = dfpgVar.i("enable_send_group_event", false);
    }
}
