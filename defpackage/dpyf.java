package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dpyf extends mo {
    final /* synthetic */ dpyi a;
    final /* synthetic */ List b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dpyf(dpyi dpyiVar, List list) {
        this.a = dpyiVar;
        this.b = list;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mo
    public final int a() {
        return this.b.size();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mo
    public final int b() {
        return this.a.d.size();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mo
    public final boolean d(int i, int i2) {
        return dlth.a((dlti) this.a.d.get(i), (dlti) this.b.get(i2));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mo
    public final boolean e(int i, int i2) {
        return dlth.a((dlti) this.a.d.get(i), (dlti) this.b.get(i2));
    }
}
