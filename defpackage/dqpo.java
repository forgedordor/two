package defpackage;

import defpackage.dqpo;
import java.util.List;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes4.dex */
public abstract class dqpo<R2 extends dqpo<R2>> implements dqxe {
    public final dqpt a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dqpo(dqpt dqptVar) {
        this.a = dqptVar;
    }

    protected abstract dqwl a();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqxe
    public final String ai(dqxp dqxpVar) {
        return ((dqoh) this.a).a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqxe
    public final String aj(dqxp dqxpVar, List list) {
        return ((dqoh) this.a).a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqxe
    public final void ak(dqpu dqpuVar) {
        String[] strArrSplit = ((dqoh) this.a).a.split("\\.", 2);
        dqpuVar.a(strArrSplit[0], strArrSplit[1]);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dqpo c() {
        Supplier supplier = ((dqoh) this.a).g;
        if (supplier == null) {
            return null;
        }
        return (dqpo) supplier.get();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String d() {
        String[] strArrSplit = ((dqoh) this.a).a.split("\\.", 2);
        if (strArrSplit.length > 1) {
            return strArrSplit[1];
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String e() {
        return ((dqoh) this.a).a.split("\\.", 2)[0];
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean g() {
        return ((dqoh) this.a).b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean h() {
        return ((dqoh) this.a).c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return ((dqoh) this.a).a;
    }
}
