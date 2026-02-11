package defpackage;

import android.content.Context;
import android.view.OrientationEventListener;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dmsq {
    public final fduf a;
    public final fdvc b;
    private final Context c;
    private final OrientationEventListener d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dmsq(Context context) {
        context.getClass();
        this.c = context;
        fduf fdufVarA = fdvf.a(dmso.a);
        this.a = fdufVarA;
        this.b = new fduh(fdufVarA);
        this.d = new dmsp(this, context);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a() {
        this.d.enable();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        this.d.disable();
    }
}
