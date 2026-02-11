package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes.dex */
public abstract class mhf implements mhl {
    private final boolean a;
    private final ArrayList b = new ArrayList(1);
    private int c;
    private mht d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected mhf(boolean z) {
        this.a = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mhl
    public /* synthetic */ Map e() {
        return Collections.EMPTY_MAP;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mhl
    public final void f(min minVar) {
        mee.f(minVar);
        ArrayList arrayList = this.b;
        if (arrayList.contains(minVar)) {
            return;
        }
        arrayList.add(minVar);
        this.c++;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final void g(int i) {
        mht mhtVar = this.d;
        String str = mgb.a;
        for (int i2 = 0; i2 < this.c; i2++) {
            ((min) this.b.get(i2)).a(mhtVar, this.a, i);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final void h() {
        mht mhtVar = this.d;
        String str = mgb.a;
        for (int i = 0; i < this.c; i++) {
            ((min) this.b.get(i)).b(mhtVar, this.a);
        }
        this.d = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final void i(mht mhtVar) {
        this.d = mhtVar;
        for (int i = 0; i < this.c; i++) {
            ((min) this.b.get(i)).d(mhtVar, this.a);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final void j() {
        for (int i = 0; i < this.c; i++) {
            ((min) this.b.get(i)).c();
        }
    }
}
