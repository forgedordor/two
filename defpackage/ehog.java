package defpackage;

import android.os.Bundle;
import com.google.protobuf.contrib.android.ProtoParsers;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ehog extends eyhj {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ehog(ea eaVar) {
        super(eaVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void a(ea eaVar, evuh evuhVar) {
        eyhj.e(eaVar);
        Bundle bundle = eaVar.m;
        evuhVar.getClass();
        ProtoParsers.j(bundle, "TIKTOK_FRAGMENT_ARGUMENT", evuhVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(ea eaVar, String str) {
        eyhj.e(eaVar);
        Bundle bundle = eaVar.m;
        str.getClass();
        bundle.putString("TIKTOK_FRAGMENT_ARGUMENT", str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eyhj
    protected final void c(ea eaVar) {
        Class<?> cls = eaVar.getClass();
        eg egVarG = eaVar.G();
        cls.getSimpleName();
        egVarG.getClass();
        ejwl.r(eaVar.G() instanceof ehnq, "TikTok Fragment, %s cannot be attached to a non-TikTok Activity, %s", eaVar.getClass().getSimpleName(), eaVar.G().getClass().getSimpleName());
    }
}
