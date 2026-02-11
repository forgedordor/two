package defpackage;

import android.R;
import android.content.Context;

/* compiled from: PG */
/* loaded from: classes3.dex */
public abstract class cuoo {
    protected final Context a;
    protected String b;
    protected CharSequence[] c;
    protected int d;
    protected int e = -1;
    protected iv f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected cuoo(Context context) {
        this.a = context;
    }

    protected abstract void b(int i);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected void c() {
        if (this.f != null) {
            d();
        }
        eeji eejiVar = new eeji(this.a);
        eejiVar.t(this.c, this.d, new cuom(this));
        eejiVar.v(this.b);
        eejiVar.m(R.string.cancel, null);
        iv ivVarCreate = eejiVar.create();
        this.f = ivVarCreate;
        ivVarCreate.setOnShowListener(new cuon(this));
        this.f.show();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final void d() {
        iv ivVar = this.f;
        if (ivVar != null) {
            ivVar.dismiss();
            this.f = null;
        }
    }
}
