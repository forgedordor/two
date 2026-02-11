package defpackage;

import android.view.View;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class jkb implements fdjx {
    public final View a;
    public final key b;
    public final fdjx c;
    public final AtomicReference d = new AtomicReference(null);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public jkb(View view, key keyVar, fdjx fdjxVar) {
        this.a = view;
        this.b = keyVar;
        this.c = fdjxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(jnv jnvVar, fcxy fcxyVar) throws Throwable {
        jjw jjwVar;
        if (fcxyVar instanceof jjw) {
            jjwVar = (jjw) fcxyVar;
            int i = jjwVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                jjwVar.c = i - Integer.MIN_VALUE;
            } else {
                jjwVar = new jjw(this, fcxyVar);
            }
        }
        Object obj = jjwVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = jjwVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            AtomicReference atomicReference = this.d;
            jjy jjyVar = new jjy(jnvVar, this);
            jka jkaVar = new jka(this, null);
            jjwVar.c = 1;
            if (ida.b(atomicReference, jjyVar, jkaVar, jjwVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
        }
        throw new fcta();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdjx
    public final fcyh hE() {
        return this.c.hE();
    }
}
