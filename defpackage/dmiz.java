package defpackage;

import android.view.View;

/* compiled from: PG */
/* loaded from: classes4.dex */
public abstract class dmiz extends wv {
    public static final /* synthetic */ fdeh[] s;
    public final fdcz t;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        fdbv fdbvVar = new fdbv(dmiz.class, "size", "getSize()Landroid/util/Size;", 0);
        int i = fdcj.a;
        s = new fdeh[]{fdbvVar};
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dmiz(View view) {
        super(view);
        this.t = new dmiy(this);
    }

    public abstract Object C(fcxy fcxyVar);

    public abstract void D(dmiu dmiuVar);

    public abstract Object E();
}
