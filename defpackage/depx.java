package defpackage;

import com.google.android.gms.wearable.Channel;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class depx implements denh {
    private final deni a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public depx(deni deniVar) {
        this.a = deniVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.a.equals(((depx) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: com.google.android.gms.wearable.Channel */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.denh
    public final void m(Channel channel) {
        depy.b(channel);
        ((deor) this.a).a.i(channel);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.denh
    public final void n(Channel channel) {
        depy.b(channel);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.denh
    public final void o(Channel channel) {
        depy.b(channel);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: com.google.android.gms.wearable.Channel */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.denh
    public final void p(Channel channel) {
        depy.b(channel);
        ((deor) this.a).a.l(channel);
    }
}
