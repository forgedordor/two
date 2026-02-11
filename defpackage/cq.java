package defpackage;

import android.content.Context;

/* compiled from: PG */
/* loaded from: classes.dex */
final class cq extends ct {
    private final boolean b;
    private boolean c;
    private eh d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cq(hi hiVar, boolean z) {
        super(hiVar);
        hiVar.getClass();
        this.b = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eh a(Context context) {
        if (this.c) {
            return this.d;
        }
        hi hiVar = this.a;
        eh ehVarA = ej.a(context, hiVar.a, hiVar.h == 2, this.b);
        this.d = ehVarA;
        this.c = true;
        return ehVarA;
    }
}
