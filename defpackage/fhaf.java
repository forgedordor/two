package defpackage;

import com.android.vcard.VCardConstants;
import java.util.HashMap;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fhaf extends fgyj {
    public final HashMap f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fhaf() {
        super("Type", 2);
        f(VCardConstants.PARAM_TYPE);
        this.f = new HashMap();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgyj
    public final void a(int i) {
        fhag.b(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(int i, String str, fgzh fgzhVar) {
        super.d(i, str);
        this.f.put(fgyj.b(i), fgzhVar);
    }
}
