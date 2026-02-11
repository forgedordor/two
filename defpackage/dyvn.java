package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import java.io.InputStream;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dyvn extends rsp {
    final /* synthetic */ dyyv a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dyvn(dyyv dyyvVar) {
        this.a = dyyvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.rsp
    public final void d(Context context, raw rawVar, rbn rbnVar) {
        rbnVar.g(dyvv.class, Bitmap.class, new dyvo(context, this.a));
        rbnVar.g(dyvv.class, Bitmap.class, new dyvq(new dyvt(context)));
        rbnVar.g(dyvv.class, InputStream.class, new dyvp());
    }
}
