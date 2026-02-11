package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class owj extends ouh {
    public final List a = new ArrayList();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ouh
    public final void a(int i, int i2) {
        List list = this.a;
        list.add(0);
        list.add(Integer.valueOf(i));
        list.add(Integer.valueOf(i2));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ouh
    public final void b(int i, int i2) {
        List list = this.a;
        list.add(1);
        list.add(Integer.valueOf(i));
        list.add(Integer.valueOf(i2));
    }
}
