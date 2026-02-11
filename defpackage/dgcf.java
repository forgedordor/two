package defpackage;

import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dgcf {
    public final dgcg a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dgcf(dgcg dgcgVar) {
        this.a = dgcgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized String a() {
        String string;
        string = UUID.randomUUID().toString();
        this.a.d.e(string);
        return string;
    }
}
