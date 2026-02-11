package defpackage;

import androidx.car.app.model.Alert;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fdxh extends fdum implements fdvc {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdxh(int i) {
        super(1, Alert.DURATION_SHOW_INDEFINITELY, 2);
        h(Integer.valueOf(i));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Possible override for method fdum.c()I */
    @Override // defpackage.fdvc
    public final /* bridge */ /* synthetic */ Object c() {
        Integer numValueOf;
        synchronized (this) {
            numValueOf = Integer.valueOf(((Number) i()).intValue());
        }
        return numValueOf;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void p(int i) {
        synchronized (this) {
            h(Integer.valueOf(((Number) i()).intValue() + i));
        }
    }
}
