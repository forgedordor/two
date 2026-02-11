package defpackage;

import android.view.ViewGroup;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class lfg implements fdev {
    final /* synthetic */ ViewGroup a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public lfg(ViewGroup viewGroup) {
        this.a = viewGroup;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdev
    public final Iterator a() {
        return new lec(new lfd(this.a).a(), lfe.a);
    }
}
