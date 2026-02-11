package defpackage;

import java.io.Serializable;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ekht implements Serializable {
    private final ekgb a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ekht(ekgb ekgbVar) {
        this.a = ekgbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    Object readResolve() {
        ekgb ekgbVar = this.a;
        return ekgbVar.isEmpty() ? ekhu.a : ekjz.h(ekgbVar, ekgb.r(eknz.a)) ? ekhu.b : new ekhu(ekgbVar);
    }
}
