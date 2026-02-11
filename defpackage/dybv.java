package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dybv extends mo {
    final /* synthetic */ List a;
    final /* synthetic */ List b;
    final /* synthetic */ dybw c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dybv(dybw dybwVar, List list, List list2) {
        this.a = list;
        this.b = list2;
        this.c = dybwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mo
    public final int a() {
        return this.b.size();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mo
    public final int b() {
        return this.a.size();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mo
    public final boolean d(int i, int i2) {
        Object obj = this.a.get(i);
        Object obj2 = this.b.get(i2);
        dxxk dxxkVar = this.c.a;
        return dxxu.b(obj, dxxkVar).equals(dxxu.b(obj2, dxxkVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mo
    public final boolean e(int i, int i2) {
        dxxk dxxkVar = this.c.a;
        return dxxkVar.b(this.a.get(i)).equals(dxxkVar.b(this.b.get(i2)));
    }
}
