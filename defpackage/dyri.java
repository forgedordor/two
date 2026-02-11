package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public abstract class dyri {
    public abstract dxyj a();

    public abstract dyrj b();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dyrj c() {
        boolean z = true;
        if (a() == null && d() == null) {
            z = false;
        }
        ejwl.m(z, "Either setAvatarRetriever or setAvatarImageLoader have to be called.");
        return b();
    }

    public abstract dyvi d();
}
