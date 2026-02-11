package defpackage;

import android.view.KeyEvent;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class iqm extends icr implements iql {
    public fdap a;
    public fdap b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public iqm(fdap fdapVar, fdap fdapVar2) {
        this.a = fdapVar;
        this.b = fdapVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.iql
    public final boolean w(KeyEvent keyEvent) {
        fdap fdapVar = this.a;
        if (fdapVar != null) {
            return ((Boolean) fdapVar.invoke(new iqh(keyEvent))).booleanValue();
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.iql
    public final boolean x(KeyEvent keyEvent) {
        fdap fdapVar = this.b;
        if (fdapVar != null) {
            return ((Boolean) fdapVar.invoke(new iqh(keyEvent))).booleanValue();
        }
        return false;
    }
}
