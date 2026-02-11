package defpackage;

import androidx.car.app.model.Alert;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dzvu {
    private final diep a;
    private final boolean b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dzvu(diep diepVar, ejwi ejwiVar) {
        this.a = diepVar;
        this.b = ejwiVar.g();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dzvr a(fcsu fcsuVar) {
        if (this.b) {
            fcsuVar = new fcsu() { // from class: dzvt
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fcsu
                public final Object b() {
                    return Integer.valueOf(Alert.DURATION_SHOW_INDEFINITELY);
                }
            };
        }
        return new dzvr(fcsuVar, this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dzvr b(final int i) {
        return a(new fcsu() { // from class: dzvs
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fcsu
            public final Object b() {
                return Integer.valueOf(i);
            }
        });
    }
}
