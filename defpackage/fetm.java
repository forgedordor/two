package defpackage;

import com.android.vcard.VCardConstants;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fetm extends feno {
    private static final long serialVersionUID = 287348849443687499L;
    private final femr b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fetm(String str) {
        femr femrVar = new femr(fexb.e(str));
        int i = feop.a;
        super(VCardConstants.PROPERTY_MEMBER);
        this.b = femrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fenc
    public final String a() {
        return this.b.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.feno
    protected final boolean b() {
        return false;
    }
}
