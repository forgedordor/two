package defpackage;

import android.content.Context;
import android.os.ConditionVariable;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ecal implements Runnable {
    final /* synthetic */ Context a;
    final /* synthetic */ String[] b;
    final /* synthetic */ ConditionVariable c;
    final /* synthetic */ ecam d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ecal(ecam ecamVar, Context context, String[] strArr, ConditionVariable conditionVariable) {
        this.a = context;
        this.b = strArr;
        this.c = conditionVariable;
        this.d = ecamVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        try {
            try {
                ecam ecamVar = this.d;
                ecamVar.c = ecamVar.a(this.a, this.b);
            } catch (RuntimeException e) {
                this.d.d = e;
            }
        } finally {
            this.c.open();
        }
    }
}
