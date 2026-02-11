package defpackage;

import android.view.ContentInfo;
import android.view.OnReceiveContentListener;
import android.view.View;

/* compiled from: PG */
/* loaded from: classes.dex */
final class lev implements OnReceiveContentListener {
    private final ldo a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public lev(ldo ldoVar) {
        this.a = ldoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ContentInfo onReceiveContent(View view, ContentInfo contentInfo) {
        ldo ldoVar = this.a;
        lcw lcwVarF = lcw.f(contentInfo);
        lcw lcwVarA = ldoVar.a(view, lcwVarF);
        if (lcwVarA == null) {
            return null;
        }
        return lcwVarA == lcwVarF ? contentInfo : lcwVarA.e();
    }
}
